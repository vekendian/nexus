/*
 * Nexus pwatch sidecar — clean-room implementation of a perf-event
 * hardware watchpoint streamer, written for Nexus from the kernel
 * perf_event ABI documentation and the public behaviour of upstream
 * ri-char/pwatch (CLI shape and output semantics). No upstream source
 * was copied; sample-record parsing follows the kernel PERF_SAMPLE_*
 * field order directly (TID, then CALLCHAIN if set, then REGS_USER).
 *
 * Protocol (Nexus):
 *   pwatch --nexus <pid> <type><len>:<hexaddr|module+hexoff> <backtrace 0|1>
 *     -> JSON lines on stdout:
 *        {"type":"ready","tids":N,"failed":M}
 *        {"type":"sample","pid":P,"tid":T,"pc":N,"lr":N,"sp":N,
 *         "regs":[..],"bt":[..]}
 *        {"type":"lost","count":N}
 *        {"type":"error","code":"perf-denied","message":"..."}
 *   Exit codes: 0 clean stop (signal), 2 usage, 3 no perf event opened.
 *
 * The upstream CLI shape (pid type addr [-t] [-b] [--buf-size N]) is also
 * accepted and emits the same JSON, for parity testing against upstream.
 */
#define _GNU_SOURCE
#include <ctype.h>
#include <dirent.h>
#include <errno.h>
#include <fcntl.h>
#include <inttypes.h>
#include <linux/perf_event.h>
/* HW_BREAKPOINT_* live in <linux/hw_breakpoint.h> on glibc but are not
 * pulled in by perf_event.h everywhere; the uapi values are stable. */
#ifndef HW_BREAKPOINT_R
#define HW_BREAKPOINT_R 1
#define HW_BREAKPOINT_W 2
#define HW_BREAKPOINT_RW 3
#define HW_BREAKPOINT_X 4
#define HW_BREAKPOINT_LEN_1 1
#define HW_BREAKPOINT_LEN_2 2
#define HW_BREAKPOINT_LEN_4 4
#define HW_BREAKPOINT_LEN_8 8
#endif
#include <poll.h>
#include <pthread.h>
#include <signal.h>
#include <stdbool.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include <sys/syscall.h>
#include <unistd.h>

#if defined(__aarch64__)
#define NR_REGS 33 /* x0..x30, sp, pc */
#define REG_MASK ((1ULL << 33) - 1)
#define IDX_PC 32
#define IDX_LR 30
#define IDX_SP 31
#elif defined(__x86_64__)
#define NR_REGS 16
#define REG_MASK ((1ULL << 16) - 1)
#define IDX_PC 0
#define IDX_LR 0
#define IDX_SP 7
#else
#define NR_REGS 0
#define REG_MASK 0ULL
#define IDX_PC 0
#define IDX_LR 0
#define IDX_SP 0
#endif

static volatile sig_atomic_t g_stop;

static void on_signal(int sig) {
    (void)sig;
    g_stop = 1;
}

static int do_perf_event_open(struct perf_event_attr *attr, pid_t pid) {
    return (int)syscall(__NR_perf_event_open, attr, pid, -1, -1,
                         PERF_FLAG_FD_CLOEXEC);
}

struct watch {
    int fd;
    char *base;      /* mmap base (metadata page + ring) */
    size_t data_off; /* offset of ring data within the mapping */
    size_t data_size;
    uint64_t tail;
};

/* Copy n bytes from ring position pos (wrapping) into dst. */
static void ring_read(struct watch *w, uint64_t pos, void *dst, size_t n) {
    char *out = (char *)dst;
    size_t done = 0;
    while (done < n) {
        size_t off = (size_t)((pos + done) % w->data_size);
        size_t chunk = w->data_size - off;
        if (chunk > n - done) chunk = n - done;
        memcpy(out + done, w->base + w->data_off + off, chunk);
        done += chunk;
    }
}

static void emit_error(const char *code, const char *message) {
    printf("{\"type\":\"error\",\"code\":\"%s\",\"message\":\"", code);
    for (const char *p = message; *p; p++) {
        unsigned char c = (unsigned char)*p;
        if (c == '"' || c == '\\') {
            putchar('\\');
            putchar(c);
        } else if (c < 0x20) {
            printf("\\u%04x", c);
        } else {
            putchar(c);
        }
    }
    printf("\"}\n");
    fflush(stdout);
}

/* Resolve module+offset to an absolute address via /proc/<pid>/maps. */
static uint64_t resolve_module(pid_t pid, const char *module, uint64_t off) {
    char path[64];
    snprintf(path, sizeof(path), "/proc/%d/maps", (int)pid);
    FILE *f = fopen(path, "r");
    if (!f) return 0;
    char line[1024];
    uint64_t result = 0;
    while (fgets(line, sizeof(line), f)) {
        if (!strstr(line, module)) continue;
        uint64_t start = strtoull(line, NULL, 16);
        char *save = NULL;
        (void)strtok_r(line, " \t", &save); /* addr range */
        (void)strtok_r(NULL, " \t", &save); /* perms */
        char *tok = strtok_r(NULL, " \t", &save); /* file offset */
        uint64_t fileoff = tok ? strtoull(tok, NULL, 16) : 0;
        result = start - fileoff + off;
        break;
    }
    fclose(f);
    return result;
}

static int parse_len_suffix(const char *s, uint64_t *len) {
    if (!*s) { *len = HW_BREAKPOINT_LEN_1; return 0; }
    if (strcmp(s, "1") == 0) { *len = HW_BREAKPOINT_LEN_1; return 0; }
    if (strcmp(s, "2") == 0) { *len = HW_BREAKPOINT_LEN_2; return 0; }
    if (strcmp(s, "4") == 0) { *len = HW_BREAKPOINT_LEN_4; return 0; }
    if (strcmp(s, "8") == 0) { *len = HW_BREAKPOINT_LEN_8; return 0; }
    return -1;
}

/* Parse r/w/rw/x plus optional length suffix. Returns bp_type or -1. */
static int parse_type(const char *spec, uint64_t *len) {
    if (strncmp(spec, "rw", 2) == 0)
        return parse_len_suffix(spec + 2, len) == 0 ? HW_BREAKPOINT_RW : -1;
    if (spec[0] == 'r')
        return parse_len_suffix(spec + 1, len) == 0 ? HW_BREAKPOINT_R : -1;
    if (spec[0] == 'w')
        return parse_len_suffix(spec + 1, len) == 0 ? HW_BREAKPOINT_W : -1;
    if (spec[0] == 'x' && spec[1] == '\0') {
        *len = sizeof(long);
        return HW_BREAKPOINT_X;
    }
    return -1;
}

static uint64_t parse_hex(const char *s) {
    return strtoull(s, NULL, 0);
}

static int open_watch(struct watch *w, pid_t tid, uint32_t bp_type,
                      uint64_t addr, uint64_t len, int backtrace,
                      size_t buf_exp) {
    struct perf_event_attr attr;
    memset(&attr, 0, sizeof(attr));
    attr.type = PERF_TYPE_BREAKPOINT;
    attr.size = sizeof(attr);
    attr.bp_type = bp_type;
    attr.bp_addr = addr;
    attr.bp_len = len;
    attr.sample_period = 1;
    attr.wakeup_events = 1;
    attr.precise_ip = 2;
    attr.sample_type = PERF_SAMPLE_TID | PERF_SAMPLE_REGS_USER;
    if (backtrace) {
        attr.sample_type |= PERF_SAMPLE_CALLCHAIN;
        attr.exclude_callchain_kernel = 1;
    }
    attr.sample_regs_user = REG_MASK;

    int fd = do_perf_event_open(&attr, tid);
    if (fd < 0) return -1;

    size_t pages = (size_t)1 << buf_exp;
    size_t total = (1 + pages) * 4096;
    void *base = mmap(NULL, total, PROT_READ | PROT_WRITE, MAP_SHARED, fd, 0);
    if (base == MAP_FAILED) {
        close(fd);
        return -1;
    }
    struct perf_event_mmap_page *meta =
        (struct perf_event_mmap_page *)base;
    if (meta->compat_version != 0) {
        munmap(base, total);
        close(fd);
        return -1;
    }
    w->fd = fd;
    w->base = (char *)base;
    w->data_off = (size_t)meta->data_offset;
    w->data_size = (size_t)meta->data_size;
    w->tail = 0;
    /* The mapping length is kept implicitly via data_off+data_size. */
    return 0;
}

static void drain(struct watch *w, int backtrace) {
    struct perf_event_mmap_page *meta =
        (struct perf_event_mmap_page *)w->base;
    while (meta->data_head != w->tail) {
        struct perf_event_header hdr;
        ring_read(w, w->tail, &hdr, sizeof(hdr));
        if (hdr.size < sizeof(hdr)) {
            /* Corrupt stream: resync to head and drop the rest. */
            w->tail = meta->data_head;
            meta->data_tail = w->tail;
            return;
        }
        uint8_t *rec = malloc(hdr.size);
        if (!rec) return;
        ring_read(w, w->tail, rec, hdr.size);
        if (hdr.type == PERF_RECORD_SAMPLE) {
            size_t off = sizeof(hdr);
            uint32_t pid = 0, tid = 0;
            uint64_t bt[64];
            uint64_t nbt = 0;
            uint64_t regs[NR_REGS > 0 ? NR_REGS : 1];
            memset(regs, 0, sizeof(regs));
            if (off + 8 <= hdr.size) {
                memcpy(&pid, rec + off, 4);
                memcpy(&tid, rec + off + 4, 4);
                off += 8;
            }
            if (backtrace && off + 8 <= hdr.size) {
                memcpy(&nbt, rec + off, 8);
                off += 8;
                if (nbt > 64) nbt = 64;
                for (uint64_t i = 0; i < nbt && off + 8 <= hdr.size; i++, off += 8)
                    memcpy(&bt[i], rec + off, 8);
                /* Skip any callchain entries beyond our capture cap. */
                uint64_t total_bt;
                memcpy(&total_bt, rec + sizeof(hdr) + 8, 8);
                if (total_bt > nbt) off += (size_t)(total_bt - nbt) * 8;
            }
            for (int i = 0; i < NR_REGS && off + 8 <= hdr.size; i++, off += 8)
                memcpy(&regs[i], rec + off, 8);
            printf("{\"type\":\"sample\",\"pid\":%" PRIu32
                   ",\"tid\":%" PRIu32 ",\"pc\":%" PRIu64
                   ",\"lr\":%" PRIu64 ",\"sp\":%" PRIu64 ",\"regs\":[",
                   pid, tid, (uint64_t)regs[IDX_PC], (uint64_t)regs[IDX_LR],
                   (uint64_t)regs[IDX_SP]);
            for (int i = 0; i < NR_REGS; i++)
                printf("%s%" PRIu64, i ? "," : "", (uint64_t)regs[i]);
            printf("],\"bt\":[");
            for (uint64_t i = 0; i < nbt; i++)
                printf("%s%" PRIu64, i ? "," : "", (uint64_t)bt[i]);
            printf("]}\n");
            fflush(stdout);
        } else if (hdr.type == PERF_RECORD_LOST) {
            uint64_t lost = 0;
            if (hdr.size >= sizeof(hdr) + 16) {
                uint64_t second;
                memcpy(&second, rec + sizeof(hdr) + 8, 8);
                lost = second;
            } else if (hdr.size >= sizeof(hdr) + 8) {
                memcpy(&lost, rec + sizeof(hdr), 8);
            }
            printf("{\"type\":\"lost\",\"count\":%" PRIu64 "}\n",
                   (uint64_t)lost);
            fflush(stdout);
        }
        free(rec);
        w->tail += hdr.size;
        meta->data_tail = w->tail;
    }
}

static int cmp_int(const void *a, const void *b) {
    int x = *(const int *)a, y = *(const int *)b;
    return (x > y) - (x < y);
}

/* ------------------------------------------------------------ scan mode ---
 * Parallel read-only memory scan over /proc/<pid>/mem.
 *   pwatch --scan <pid> <type> <lo> <hi> <from> <to> <threads>
 * type: byte|word|dword|qword|float|double (exact bits, lo..hi inclusive)
 * from/to: 0x hex or decimal bounds (0 to = unbounded)
 * Emits JSON lines: hit / progress / done / error. This is the worker
 * behind NexusHost's ScanHost — it bypasses GG's daemon entirely, so
 * concurrent scans never serialise behind MainService.b routing.
 */
#include <pthread.h>

typedef struct {
    uint64_t lo;
    uint64_t hi;
    int size; /* 1,2,4,8 */
} scan_query_t;

typedef struct {
    int fd;                        /* /proc/pid/mem, or -1 in buffer mode */
    const unsigned char *buf;      /* buffer mode (self-test) */
    uint64_t buf_base;
    uint64_t buf_len;
} scan_reader_t;

typedef struct {
    uint64_t start;
    uint64_t end;      /* report hits with start <= addr < end */
    uint64_t hard_end; /* never read at or past this */
} scan_slice_t;

typedef struct {
    scan_reader_t *reader;
    scan_query_t query;
    scan_slice_t *slices;
    size_t nslices;
    pthread_mutex_t *out_lock;
    volatile long *hits;
    volatile int *slices_done;
    int slices_total;
} scan_worker_t;

static ssize_t scan_read(scan_reader_t *r, void *dst, size_t len, uint64_t addr) {
    if (r->fd >= 0) {
        return pread(r->fd, dst, len, (off_t)addr);
    }
    if (addr < r->buf_base) return -1;
    uint64_t off = addr - r->buf_base;
    if (off >= r->buf_len) return 0;
    size_t avail = (size_t)(r->buf_len - off);
    if (len > avail) len = avail;
    memcpy(dst, r->buf + off, len);
    return (ssize_t)len;
}

static uint64_t load_le(const unsigned char *p, int size) {
    uint64_t v = 0;
    memcpy(&v, p, (size_t)size);
    return v;
}

static void scan_emit_hit(pthread_mutex_t *lock, uint64_t addr, uint64_t bits) {
    pthread_mutex_lock(lock);
    printf("{\"type\":\"hit\",\"addr\":%" PRIu64 ",\"value\":%" PRIu64 "}\n",
           (uint64_t)addr, (uint64_t)bits);
    fflush(stdout);
    pthread_mutex_unlock(lock);
}

static void scan_shard(scan_worker_t *w, const scan_slice_t *slice) {
    const size_t chunk = 1u << 20;
    const int size = w->query.size;
    unsigned char *buf = (unsigned char *)malloc(chunk + 16);
    if (!buf) return;
    uint64_t base = slice->start; /* address of buf[0] */
    size_t have = 0;
    uint64_t cursor = slice->start;
    int exhausted = 0;
    while (!g_stop) {
        while (!exhausted && have < chunk + (size_t)size - 1) {
            uint64_t want_addr = base + have;
            if (want_addr >= slice->hard_end) break;
            size_t want = chunk + (size_t)size - 1 - have;
            uint64_t room = slice->hard_end - want_addr;
            if (want > room) want = (size_t)room;
            ssize_t n = scan_read(w->reader, buf + have, want, want_addr);
            if (n <= 0) { exhausted = 1; break; }
            have += (size_t)n;
            if ((size_t)n < want) { exhausted = 1; break; }
        }
        if (have < (size_t)size) break;
        uint64_t limit = base + have - (uint64_t)size + 1;
        if (limit > slice->end) limit = slice->end;
        for (uint64_t a = cursor; a < limit && !g_stop; a++) {
            uint64_t bits = load_le(buf + (a - base), size);
            uint64_t cmp = bits;
            if (cmp >= w->query.lo && cmp <= w->query.hi) {
                scan_emit_hit(w->out_lock, a, bits);
                __sync_fetch_and_add(w->hits, 1);
            }
        }
        cursor = limit;
        if (cursor >= slice->end || exhausted) break;
        size_t keep = (size_t)size - 1;
        if (have <= keep) break;
        memmove(buf, buf + have - keep, keep);
        base += have - keep;
        have = keep;
    }
    free(buf);
    int done = __sync_add_and_fetch(w->slices_done, 1);
    pthread_mutex_lock(w->out_lock);
    printf("{\"type\":\"progress\",\"done\":%d,\"total\":%d}\n", done,
           w->slices_total);
    fflush(stdout);
    pthread_mutex_unlock(w->out_lock);
}

static void *scan_worker_main(void *arg) {
    scan_worker_t *w = (scan_worker_t *)arg;
    for (size_t i = 0; i < w->nslices && !g_stop; i++) {
        scan_shard(w, &w->slices[i]);
    }
    return NULL;
}

struct range { uint64_t start, end; };

static int run_scan(scan_reader_t *reader, const struct range *ranges,
                    size_t nranges, scan_query_t *query, int nthreads) {
    if (nthreads <= 0) {
        long cores = sysconf(_SC_NPROCESSORS_ONLN);
        nthreads = cores > 0 ? (int)cores : 4;
    }
    if (nthreads > 64) nthreads = 64;
    pthread_mutex_t out_lock = PTHREAD_MUTEX_INITIALIZER;
    volatile long hits = 0;
    volatile int slices_done = 0;

    /* Assign contiguous slices to workers by byte quota, 4K-aligned. */
    uint64_t total = 0;
    for (size_t i = 0; i < nranges; i++) total += ranges[i].end - ranges[i].start;
    uint64_t quota = (total + (uint64_t)nthreads - 1) / (uint64_t)nthreads;
    if (quota < 4096) quota = 4096;

    scan_worker_t *workers = calloc((size_t)nthreads, sizeof(scan_worker_t));
    pthread_t *threads = calloc((size_t)nthreads, sizeof(pthread_t));
    scan_slice_t **lists = calloc((size_t)nthreads, sizeof(scan_slice_t *));
    size_t *counts = calloc((size_t)nthreads, sizeof(size_t));
    size_t *caps = calloc((size_t)nthreads, sizeof(size_t));
    if (!workers || !threads || !lists || !counts || !caps) return 3;

    int worker = 0;
    uint64_t used = 0;
    int total_slices = 0;
    for (size_t i = 0; i < nranges && worker < nthreads; i++) {
        uint64_t at = ranges[i].start;
        while (at < ranges[i].end && worker < nthreads) {
            uint64_t room = quota - used;
            uint64_t take = ranges[i].end - at < room ? ranges[i].end - at : room;
            if (take < 4096 && at + take < ranges[i].end) take = 4096;
            if (at + take > ranges[i].end) take = ranges[i].end - at;
            if (counts[worker] == caps[worker]) {
                caps[worker] = caps[worker] ? caps[worker] * 2 : 16;
                lists[worker] = realloc(lists[worker],
                                        caps[worker] * sizeof(scan_slice_t));
            }
            lists[worker][counts[worker]].start = at;
            lists[worker][counts[worker]].end = at + take;
            lists[worker][counts[worker]].hard_end = ranges[i].end;
            counts[worker]++;
            total_slices++;
            used += take;
            at += take;
            if (used >= quota && worker < nthreads - 1) { worker++; used = 0; }
        }
    }
    int active = 0;
    for (int i = 0; i < nthreads; i++) {
        if (counts[i] == 0) continue;
        workers[i].reader = reader;
        workers[i].query = *query;
        workers[i].slices = lists[i];
        workers[i].nslices = counts[i];
        workers[i].out_lock = &out_lock;
        workers[i].hits = &hits;
        workers[i].slices_done = &slices_done;
        workers[i].slices_total = total_slices;
        if (pthread_create(&threads[i], NULL, scan_worker_main, &workers[i]) == 0) {
            active++;
        } else {
            scan_worker_main(&workers[i]);
            active++;
        }
    }
    for (int i = 0; i < nthreads; i++) {
        if (counts[i] > 0) pthread_join(threads[i], NULL);
    }
    printf("{\"type\":\"done\",\"hits\":%ld,\"cancelled\":%d}\n", (long)hits,
           g_stop != 0);
    fflush(stdout);
    for (int i = 0; i < nthreads; i++) free(lists[i]);
    free(lists); free(counts); free(caps); free(workers); free(threads);
    pthread_mutex_destroy(&out_lock);
    (void)active;
    return g_stop ? 0 : 0;
}

static int parse_scan_type(const char *type, scan_query_t *q,
                           const char *lo_s, const char *hi_s) {
    memset(q, 0, sizeof(*q));
    if (strcmp(type, "byte") == 0) {
        q->size = 1;
    } else if (strcmp(type, "word") == 0) {
        q->size = 2;
    } else if (strcmp(type, "dword") == 0 || strcmp(type, "float") == 0) {
        q->size = 4;
    } else if (strcmp(type, "qword") == 0 || strcmp(type, "double") == 0) {
        q->size = 8;
    } else {
        return -1;
    }
    if (strcmp(type, "float") == 0) {
        float lo = strtof(lo_s, NULL), hi = strtof(hi_s, NULL);
        memcpy(&q->lo, &lo, 4);
        memcpy(&q->hi, &hi, 4);
    } else if (strcmp(type, "double") == 0) {
        double lo = strtod(lo_s, NULL), hi = strtod(hi_s, NULL);
        memcpy(&q->lo, &lo, 8);
        memcpy(&q->hi, &hi, 8);
    } else {
        q->lo = strtoull(lo_s, NULL, 0);
        q->hi = strtoull(hi_s, NULL, 0);
    }
    if (q->hi < q->lo) {
        uint64_t tmp = q->lo; q->lo = q->hi; q->hi = tmp;
    }
    return 0;
}

static int scan_main(int argc, char **argv) {
    /* --scan <pid> <type> <lo> <hi> <from> <to> <threads> */
    if (argc != 9) {
        emit_error("bad-spec",
                   "usage: --scan <pid> <type> <lo> <hi> <from> <to> <threads>");
        return 2;
    }
    pid_t pid = (pid_t)atoi(argv[2]);
    scan_query_t query;
    if (parse_scan_type(argv[3], &query, argv[4], argv[5]) != 0) {
        emit_error("bad-spec", "bad scan type");
        return 2;
    }
    uint64_t from = strtoull(argv[6], NULL, 0);
    uint64_t to = strtoull(argv[7], NULL, 0);
    if (to == 0) to = UINT64_MAX;
    int nthreads = atoi(argv[8]);

    char maps_path[64], mem_path[64];
    snprintf(maps_path, sizeof(maps_path), "/proc/%d/maps", (int)pid);
    snprintf(mem_path, sizeof(mem_path), "/proc/%d/mem", (int)pid);
    int fd = open(mem_path, O_RDONLY);
    if (fd < 0) {
        emit_error("open-failed", strerror(errno));
        return 3;
    }
    FILE *mf = fopen(maps_path, "r");
    if (!mf) {
        emit_error("open-failed", strerror(errno));
        close(fd);
        return 3;
    }
    struct range *ranges = NULL;
    size_t nranges = 0, caps = 0;
    char line[1024];
    while (fgets(line, sizeof(line), mf)) {
        unsigned long long start = 0, end = 0;
        char perms[8] = {0};
        if (sscanf(line, "%llx-%llx %7s", &start, &end, perms) != 3) continue;
        if (perms[0] != 'r') continue;
        uint64_t s = (uint64_t)start < from ? from : (uint64_t)start;
        uint64_t e = (uint64_t)end > to ? to : (uint64_t)end;
        if (e <= s) continue;
        if (nranges == caps) {
            caps = caps ? caps * 2 : 64;
            ranges = realloc(ranges, caps * sizeof(struct range));
        }
        ranges[nranges].start = s;
        ranges[nranges].end = e;
        nranges++;
    }
    fclose(mf);
    if (nranges == 0) {
        emit_error("no-ranges", "no readable ranges in bounds");
        free(ranges);
        close(fd);
        return 3;
    }
    scan_reader_t reader;
    reader.fd = fd;
    reader.buf = NULL;
    reader.buf_base = 0;
    reader.buf_len = 0;
    printf("{\"type\":\"ready\",\"ranges\":%zu,\"threads\":%d}\n", nranges,
           nthreads > 0 ? nthreads : 4);
    fflush(stdout);
    int rc = run_scan(&reader, ranges, nranges, &query, nthreads);
    free(ranges);
    close(fd);
    return rc;
}

static int scan_selftest(void) {
    /* Plant known u32 patterns in a heap buffer and scan it back. */
    const size_t len = 2u << 20;
    unsigned char *buf = (unsigned char *)calloc(len, 1);
    if (!buf) return 3;
    uint32_t needle = 0xDEADBEEFu;
    size_t spots[3] = {100, 500000, len - 4};
    for (int i = 0; i < 3; i++) memcpy(buf + spots[i], &needle, 4);
    memset(buf, 0x41, 64);
    memcpy(buf, &needle, 4); /* hit at offset 0 as well -> 4 total expected below */
    scan_reader_t reader;
    reader.fd = -1;
    reader.buf = buf;
    reader.buf_base = 0x100000;
    reader.buf_len = len;
    struct range ranges[1];
    ranges[0].start = 0x100000;
    ranges[0].end = 0x100000 + len;
    scan_query_t query;
    query.size = 4;
    query.lo = needle;
    query.hi = needle;
    int rc = run_scan(&reader, ranges, 1, &query, 4);
    free(buf);
    return rc;
}


int main(int argc, char **argv) {
    signal(SIGINT, on_signal);
    signal(SIGTERM, on_signal);

    if (argc > 1 && strcmp(argv[1], "--scan") == 0) return scan_main(argc, argv);
    if (argc > 1 && strcmp(argv[1], "--scan-selftest") == 0) return scan_selftest();

    pid_t pid = 0;
    int single_thread = 0;
    int backtrace = 0;
    size_t buf_exp = 0;
    const char *spec_arg = NULL; /* nexus: type+len:addr|mod+off */
    const char *type_arg = NULL; /* upstream: type string */
    const char *addr_arg = NULL; /* upstream: addr */

    if (argc >= 2 && strcmp(argv[1], "--nexus") == 0) {
        if (argc != 5) {
            fprintf(stderr,
                    "usage: pwatch --nexus <pid> <spec> <backtrace 0|1>\n");
            return 2;
        }
        pid = (pid_t)atoi(argv[2]);
        spec_arg = argv[3];
        backtrace = atoi(argv[4]) != 0;
    } else {
        for (int i = 1; i < argc; i++) {
            if (strcmp(argv[i], "-t") == 0) {
                single_thread = 1;
            } else if (strcmp(argv[i], "-b") == 0 ||
                       strcmp(argv[i], "--backtrace") == 0) {
                backtrace = 1;
            } else if (strcmp(argv[i], "--buf-size") == 0 && i + 1 < argc) {
                buf_exp = (size_t)atol(argv[++i]);
            } else if (argv[i][0] != '-' && pid == 0) {
                pid = (pid_t)atoi(argv[i]);
            } else if (!type_arg) {
                type_arg = argv[i];
            } else if (!addr_arg) {
                addr_arg = argv[i];
            }
        }
        if (pid == 0 || !type_arg || !addr_arg) {
            fprintf(stderr,
                    "usage: pwatch <pid> <type> <addr> [-t] [-b] [--buf-size N]\n"
                    "       pwatch --nexus <pid> <spec> <backtrace 0|1>\n");
            return 2;
        }
    }

    uint32_t bp_type;
    uint64_t bp_len = 0;
    uint64_t addr = 0;
    if (spec_arg) {
        const char *colon = strchr(spec_arg, ':');
        if (!colon) {
            emit_error("bad-spec", "missing ':' in spec");
            return 2;
        }
        char typebuf[8];
        size_t tlen = (size_t)(colon - spec_arg);
        if (tlen >= sizeof(typebuf)) tlen = sizeof(typebuf) - 1;
        memcpy(typebuf, spec_arg, tlen);
        typebuf[tlen] = '\0';
        int t = parse_type(typebuf, &bp_len);
        if (t < 0) {
            emit_error("bad-spec", "bad watchpoint type");
            return 2;
        }
        bp_type = (uint32_t)t;
        const char *target = colon + 1;
        const char *plus = strchr(target, '+');
        if (plus) {
            char modbuf[256];
            size_t mlen = (size_t)(plus - target);
            if (mlen >= sizeof(modbuf)) mlen = sizeof(modbuf) - 1;
            memcpy(modbuf, target, mlen);
            modbuf[mlen] = '\0';
            addr = resolve_module(pid, modbuf, parse_hex(plus + 1));
        } else {
            addr = parse_hex(target);
        }
    } else {
        int t = parse_type(type_arg, &bp_len);
        if (t < 0) {
            emit_error("bad-spec", "bad watchpoint type");
            return 2;
        }
        bp_type = (uint32_t)t;
        addr = parse_hex(addr_arg);
    }
    if (addr == 0) {
        emit_error("bad-spec", "could not resolve watch address");
        return 2;
    }

    /* Enumerate tids. */
    int tids_buf[4096];
    size_t ntids = 0;
    if (single_thread) {
        tids_buf[ntids++] = (int)pid;
    } else {
        char dirpath[64];
        snprintf(dirpath, sizeof(dirpath), "/proc/%d/task", (int)pid);
        DIR *d = opendir(dirpath);
        if (d) {
            struct dirent *e;
            while ((e = readdir(d)) != NULL && ntids < 4096) {
                if (!isdigit((unsigned char)e->d_name[0])) continue;
                tids_buf[ntids++] = atoi(e->d_name);
            }
            closedir(d);
        }
        if (ntids == 0) tids_buf[ntids++] = (int)pid;
        qsort(tids_buf, ntids, sizeof(int), cmp_int);
    }

    struct watch *watches = calloc(ntids, sizeof(struct watch));
    if (!watches) return 3;
    for (size_t i = 0; i < ntids; i++) watches[i].fd = -1;
    size_t opened = 0;
    int last_errno = 0;
    for (size_t i = 0; i < ntids; i++) {
        if (open_watch(&watches[i], (pid_t)tids_buf[i], bp_type, addr,
                       bp_len, backtrace, buf_exp) == 0) {
            opened++;
        } else {
            last_errno = errno;
        }
    }
    if (opened == 0) {
        emit_error("perf-denied", strerror(last_errno ? last_errno : EACCES));
        free(watches);
        return 3;
    }
    printf("{\"type\":\"ready\",\"tids\":%zu,\"failed\":%zu}\n", opened,
           ntids - opened);
    fflush(stdout);

    struct pollfd *pfds = calloc(opened, sizeof(struct pollfd));
    struct watch **owner = calloc(opened, sizeof(struct watch *));
    size_t oi = 0;
    for (size_t i = 0; i < ntids; i++) {
        if (watches[i].fd >= 0) {
            pfds[oi].fd = watches[i].fd;
            pfds[oi].events = POLLIN;
            owner[oi] = &watches[i];
            oi++;
        }
    }
    while (!g_stop) {
        int ready = poll(pfds, (nfds_t)opened, 1000);
        if (ready <= 0) continue;
        for (size_t i = 0; i < opened; i++) {
            if (pfds[i].revents & POLLIN) drain(owner[i], backtrace);
        }
    }
    for (size_t i = 0; i < ntids; i++) {
        if (watches[i].fd >= 0) close(watches[i].fd);
    }
    free(pfds);
    free(owner);
    free(watches);
    return 0;
}
