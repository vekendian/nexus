package org.vekendian.nexus.modules;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Owns parallel scans: jobs over the pwatch sidecar's {@code --scan}
 * mode (thread-pooled /proc/pid/mem reads in the native worker).
 *
 * <p>This is Track 2 of the parallel-search plan — deliberately *not*
 * a Lua API: there is no {@code nexus.scan.*} and no Link endpoint.
 * Scans are launched from the Debug tab, and hits enter GG through a
 * generated {@code gg.loadResults} chunk over the existing
 * {@code Script.lua} seam, exactly like the fleet coordinator does.
 */
public final class ScanHost {

    private static final ScanHost INSTANCE = new ScanHost();

    public static ScanHost get() {
        return INSTANCE;
    }

    public static final class Job {
        public final int id;
        public final String type;
        public final String lo;
        public final String hi;
        public final int pid;
        public volatile String status = "new";
        public volatile String error = "";
        public volatile int progressDone;
        public volatile int progressTotal;
        final List<Long> hits = new ArrayList<Long>();
        Process process;

        Job(int id, String type, String lo, String hi, int pid) {
            this.id = id;
            this.type = type;
            this.lo = lo;
            this.hi = hi;
            this.pid = pid;
        }

        public int hitCount() {
            synchronized (hits) {
                return hits.size();
            }
        }
    }

    private static final Pattern ADDR_FIELD = Pattern.compile("\"addr\":(\\d+)");
    private static final Pattern INT_FIELD =
            Pattern.compile("\"(done|total)\":(\\d+)");

    private final Object lock = new Object();
    private final Map<Integer, Job> jobs = new LinkedHashMap<Integer, Job>();
    private int nextId = 1;

    private ScanHost() {
    }

    public Job startScan(String type, String lo, String hi,
                         String from, String to) {
        String pkg = null;
        try {
            pkg = WatchHost.targetPackage();
        } catch (Throwable ignored) {
        }
        int pid = pkg == null ? 0 : WatchHost.pidOfPackage(pkg);
        Job job;
        synchronized (lock) {
            job = new Job(nextId++, type, lo, hi, pid);
            jobs.put(job.id, job);
        }
        if (pid <= 0) {
            job.status = "error";
            job.error = "target-not-found";
            return job;
        }
        File binary = WatchHost.binaryFile();
        if (binary == null || !binary.isFile()) {
            job.status = "unavailable";
            job.error = "engine-unavailable: no sidecar binary";
            return job;
        }
        try {
            final Process process = WatchHost.launchSidecar(binary,
                    "--scan", String.valueOf(pid), type, lo, hi,
                    from == null || from.length() == 0 ? "0" : from,
                    to == null || to.length() == 0 ? "0" : to, "0");
            if (process == null) {
                job.status = "error";
                job.error = "engine-unavailable: could not launch sidecar (root required)";
                return job;
            }
            job.process = process;
            job.status = "running";
            final Job running = job;
            Thread reader = new Thread(new Runnable() {
                public void run() {
                    readJob(running, process);
                }
            }, "nexus-scan-read");
            reader.setDaemon(true);
            reader.start();
        } catch (Throwable t) {
            job.status = "error";
            job.error = "engine-unavailable: " + String.valueOf(t.getMessage());
        }
        return job;
    }

    private void readJob(Job job, Process process) {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), "UTF-8"));
            String line;
            while ((line = reader.readLine()) != null) {
                onLine(job, line.trim());
            }
        } catch (Throwable ignored) {
        }
        try {
            int code = process.waitFor();
            if ("running".equals(job.status)) {
                job.status = code == 0 ? "done" : "error";
                if (code != 0 && job.error.length() == 0) {
                    job.error = "scan exited " + code;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void onLine(Job job, String line) {
        if (line.contains("\"type\":\"hit\"")) {
            Matcher m = ADDR_FIELD.matcher(line);
            if (m.find()) {
                try {
                    long addr = Long.parseLong(m.group(1));
                    synchronized (job.hits) {
                        if (job.hits.size() < 200000) {
                            job.hits.add(addr);
                        }
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        } else if (line.contains("\"type\":\"progress\"")) {
            Matcher m = INT_FIELD.matcher(line);
            while (m.find()) {
                try {
                    int value = Integer.parseInt(m.group(2));
                    if ("done".equals(m.group(1))) {
                        job.progressDone = value;
                    } else {
                        job.progressTotal = value;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        } else if (line.contains("\"type\":\"error\"")) {
            job.status = "error";
            int at = line.indexOf("\"message\":\"");
            if (at >= 0) {
                int end = line.indexOf('"', at + 11);
                if (end > at) {
                    job.error = line.substring(at + 11, end);
                }
            }
        } else if (line.contains("\"type\":\"done\"")) {
            job.status = "done";
        }
    }

    public List<Job> list() {
        synchronized (lock) {
            return new ArrayList<Job>(jobs.values());
        }
    }

    public Job find(int id) {
        synchronized (lock) {
            return jobs.get(id);
        }
    }

    public boolean cancel(int id) {
        Job job = find(id);
        if (job == null || job.process == null) {
            return false;
        }
        job.process.destroy();
        job.status = "cancelled";
        return true;
    }

    /** Push a finished job's hits into GG's search results. Null on ok. */
    public String loadIntoGg(Job job) {
        if (job == null) {
            return "no such scan";
        }
        if (WatchHost.busyLabel() != null) {
            return "script-running";
        }
        List<Long> all;
        synchronized (job.hits) {
            all = new ArrayList<Long>(job.hits);
        }
        try {
            java.lang.reflect.Method lua = Class.forName("org.vekendian.nexus.script.Script")
                    .getMethod("lua", String.class);
            for (int at = 0; at < all.size(); at += 500) {
                StringBuilder chunk = new StringBuilder("return gg.loadResults({");
                int end = Math.min(at + 500, all.size());
                for (int i = at; i < end; i++) {
                    if (i > at) {
                        chunk.append(',');
                    }
                    chunk.append("{address=").append(all.get(i).longValue())
                            .append(",flags=").append(flagsFor(job.type))
                            .append('}');
                }
                chunk.append("})");
                Object result = lua.invoke(null, chunk.toString());
                String text = result == null ? "" : String.valueOf(result);
                if (!"true".equals(text.trim())) {
                    return text.length() == 0 ? "loadResults failed" : text;
                }
            }
            return null;
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    private static int flagsFor(String type) {
        // gg.TYPE_* values (Script B3 constant table).
        if ("byte".equals(type)) return 1;
        if ("word".equals(type)) return 2;
        if ("dword".equals(type)) return 4;
        if ("float".equals(type)) return 16;
        if ("qword".equals(type)) return 32;
        if ("double".equals(type)) return 64;
        return 4;
    }
}
