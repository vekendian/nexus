package org.vekendian.nexus.link;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Locale;
import java.util.Map;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;

/**
 * The listener: local (loopback) by default, wireless (Wi-Fi) on request.
 *
 * <p>Small on purpose. It exists so an agent beside Nexus can run a Lua chunk
 * without a Lua library or an extension jar, which means the surface is one
 * authenticated POST and a few GETs. Anything larger would be a second API
 * to keep in step with {@code gg.*}.
 *
 * <p>Two transports, one route handler. Local mode is the original loopback
 * listener. Wireless mode binds the phone's Wi-Fi address (see
 * {@link LinkLan}) behind TLS (see {@link LinkTls}): the same handler, but
 * every connection is encrypted, the certificate is pinned by the client,
 * and the peer and Host filters below tighten further. There is no plain
 * HTTP mode on a network address and no fallback to one.
 *
 * <p>Hardening is the part that is not obvious:
 * <ul>
 *   <li>local mode is bound to {@link #LOOPBACK}, so it cannot be
 *       reached from the network even by accident; wireless mode is bound
 *       to one specific Wi-Fi address and serves TLS only;</li>
 *   <li>on wireless mode a public source address is dropped after the
 *       handshake, and five failed token attempts from one address lock
 *       that address out for a minute;</li>
 *   <li>an {@code Origin} header is refused, because a browser on the device
 *       could otherwise POST here from a page the user is looking at;</li>
 *   <li>{@code Transfer-Encoding} is refused and {@code Content-Length} is
 *       required, so the body length is never a guess;</li>
 *   <li>the body cap and the header cap are both enforced before allocation;</li>
 *   <li>the token is compared in constant time, and only {@code /v1/health} is
 *       open, so a probe cannot be turned into a run.</li>
 * </ul>
 */
public final class LinkServer {

    public static final int VERSION = 1;

    private static final int MAX_BODY = 65536;
    private static final int MAX_HEAD = 8192;
    private static final int TIMEOUT_MS = 15000;

    /** The address local mode binds. Wireless mode binds a Wi-Fi address. */
    public static final String LOOPBACK = "127.0.0.1";

    // Wireless brute-force brake: failures are counted per source address.
    private static final int AUTH_MAX_FAILS = 5;
    private static final long AUTH_WINDOW_MS = 60000L;
    private static final long AUTH_LOCK_MS = 60000L;
    private static final int BACKLOG = 8;

    private static final String HINT_TOKEN =
            "Send Authorization: Bearer <token>. The token is in "
            + "Nexus > Settings > Nexus Link > Server.";
    private static final String HINT_BUSY =
            "Ask the user to stop the running script, then retry.";
    private static final String HINT_STUCK =
            "The previous agent run ignored the interrupt. Stop it from "
            + "GameGuardian, then retry.";

    private final String token;
    private final boolean wireless;
    private final InetAddress bindAddress;
    private final SSLServerSocketFactory tlsFactory;
    private final String fingerprint;
    private final LinkLua lua = new LinkLua();
    // [windowStartMs, failCount, lockedUntilMs] per source address.
    private final Map<String, long[]> authFails = new ConcurrentHashMap<String, long[]>();

    // Bounded connection pool: thread-per-connection let any local client
    // spawn unbounded handler threads. Jobs run on their own single
    // thread so runs stay serialized exactly like the sync path.
    private final ExecutorService httpPool = new ThreadPoolExecutor(
            2, 4, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(16),
            new java.util.concurrent.ThreadFactory() {
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r, "nexus-link-http");
                    thread.setDaemon(true);
                    return thread;
                }
            });
    private final ExecutorService jobPool =
            Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r, "nexus-link-job");
                    thread.setDaemon(true);
                    return thread;
                }
            });
    private final Map<String, Job> jobs = new ConcurrentHashMap<String, Job>();
    private final AtomicLong jobSeq = new AtomicLong(1);

    private volatile ServerSocket socket;
    private volatile boolean running;

    /** Local mode: plain HTTP on loopback, exactly as before wireless existed. */
    public LinkServer(String token) {
        this(token, null, null, null);
    }

    /**
     * Wireless mode: TLS on {@code bindAddress} (one Wi-Fi IPv4 address,
     * never a wildcard). {@code fingerprint} is the SHA-256 of the server
     * certificate, reported by /v1/health and shown in the dialog so the
     * client can pin it.
     */
    public LinkServer(String token, InetAddress bindAddress,
                      SSLServerSocketFactory tlsFactory, String fingerprint) {
        this.token = token;
        this.bindAddress = bindAddress;
        this.tlsFactory = tlsFactory;
        this.fingerprint = fingerprint;
        this.wireless = tlsFactory != null;
    }

    public boolean wireless() {
        return wireless;
    }

    /** The pinned-certificate fingerprint in wireless mode, else null. */
    public String fingerprint() {
        return fingerprint;
    }

    /** Bind and start accepting. Port 0 lets the OS choose. */
    public void start(int port) throws IOException {
        ServerSocket bound;
        if (tlsFactory != null) {
            // Wireless: TLS only, on the one Wi-Fi address chosen for us.
            SSLServerSocket ssl = (SSLServerSocket) tlsFactory.createServerSocket();
            ssl.setReuseAddress(true);
            ssl.bind(new InetSocketAddress(bindAddress, port), BACKLOG);
            try {
                ssl.setEnabledProtocols(new String[]{"TLSv1.2", "TLSv1.3"});
            } catch (IllegalArgumentException unsupported) {
                // Older TLS stacks reject the TLSv1.3 name outright; 1.2 is
                // the floor either way and never negotiates below it.
                ssl.setEnabledProtocols(new String[]{"TLSv1.2"});
            }
            ssl.setNeedClientAuth(false);
            bound = ssl;
        } else {
            bound = new ServerSocket();
            bound.setReuseAddress(true);
            // The IPv4 literal, not getLoopbackAddress(): that can resolve to ::1
            // on a dual-stack device, and then the dialog's "127.0.0.1" is a lie
            // and an agent dialling IPv4 finds nothing listening.
            bound.bind(new InetSocketAddress(InetAddress.getByName(LOOPBACK), port), BACKLOG);
        }
        socket = bound;
        running = true;
        Thread acceptor = new Thread(new Runnable() {
            public void run() {
                accept();
            }
        }, "nexus-link-accept");
        acceptor.setDaemon(true);
        acceptor.start();
    }

    public int port() {
        ServerSocket bound = socket;
        return bound == null ? 0 : bound.getLocalPort();
    }

    /** The address actually bound, so the dialog cannot print another one. */
    public String address() {
        ServerSocket bound = socket;
        if (bound == null) {
            return LOOPBACK;
        }
        InetAddress address = bound.getInetAddress();
        return address == null ? LOOPBACK : address.getHostAddress();
    }

    public boolean running() {
        return running;
    }

    public void stop() {
        running = false;
        ServerSocket bound = socket;
        socket = null;
        if (bound != null) {
            try {
                bound.close();
            } catch (IOException ignored) {
                // closing is how the accept loop is told to stop; a failure here
                // means it is already gone.
            }
        }
        lua.stop();
        httpPool.shutdownNow();
        jobPool.shutdownNow();
    }

    private void accept() {
        while (running) {
            ServerSocket bound = socket;
            if (bound == null) {
                return;
            }
            try {
                final Socket client = bound.accept();
                try {
                    httpPool.execute(new Runnable() {
                        public void run() {
                            serve(client);
                        }
                    });
                } catch (RejectedExecutionException rejected) {
                    try {
                        client.close();
                    } catch (IOException ignored) {
                    }
                }
            } catch (IOException e) {
                if (!running) {
                    return;
                }
                // A failed accept on a live socket is transient (fd pressure,
                // a reset before the handshake). Keep listening.
            }
        }
    }

    // ------------------------------------------------------------ one call ---

    private void serve(Socket client) {
        try {
            client.setSoTimeout(TIMEOUT_MS);
            InetAddress peer = client.getInetAddress();
            String peerIp = peer == null ? "" : peer.getHostAddress();
            if (wireless && !LinkLan.isPrivateOrLocal(peer)) {
                // A public source on a Wi-Fi listener is not a client the
                // user invited; drop it before spending a handshake on it.
                return;
            }
            if (client instanceof SSLSocket) {
                // Bounded by the socket timeout set above: a silent peer
                // cannot hold a pool thread in the handshake forever.
                ((SSLSocket) client).startHandshake();
            }
            InputStream in = client.getInputStream();
            OutputStream out = client.getOutputStream();
            String request = readLine(in, MAX_HEAD);
            if (request == null) {
                return;
            }
            Map<String, String> headers = new HashMap<String, String>();
            int seen = request.length();
            while (true) {
                String line = readLine(in, MAX_HEAD);
                if (line == null) {
                    return;
                }
                seen += line.length();
                if (seen > MAX_HEAD) {
                    send(out, 400, "{\"ok\":false,\"error\":\"headers-too-large\"}", null);
                    return;
                }
                if (line.length() == 0) {
                    break;
                }
                int colon = line.indexOf(':');
                if (colon > 0) {
                    headers.put(line.substring(0, colon).trim().toLowerCase(Locale.US),
                            line.substring(colon + 1).trim());
                }
            }
            route(request, headers, in, out, peerIp);
        } catch (Throwable t) {
            // A connection that dies mid-request is the client's problem, not
            // the listener's: never let it stop the accept loop.
        } finally {
            try {
                client.close();
            } catch (IOException ignored) {
                // already closed
            }
        }
    }

    private void route(String request, Map<String, String> headers,
                       InputStream in, OutputStream out, String peerIp) throws IOException {
        String[] parts = request.split(" ");
        if (parts.length < 2) {
            send(out, 400, "{\"ok\":false,\"error\":\"malformed-request\"}", null);
            return;
        }
        String method = parts[0].toUpperCase(Locale.US);
        String path = parts[1];
        Map<String, String> params = new HashMap<String, String>();
        int query = path.indexOf('?');
        if (query >= 0) {
            String qs = path.substring(query + 1);
            path = path.substring(0, query);
            for (String pair : qs.split("&")) {
                int eq = pair.indexOf('=');
                if (eq > 0) {
                    params.put(pair.substring(0, eq), pair.substring(eq + 1));
                } else if (pair.length() > 0) {
                    params.put(pair, "");
                }
            }
        }
        String requestId = headers.get("x-request-id");
        if (requestId == null) requestId = "";
        if (!hostAllowed(headers.get("host"))) {
            send(out, 400, "{\"ok\":false,\"error\":\"host-not-allowed\"}", null);
            return;
        }
        if (headers.containsKey("origin")) {
            send(out, 403, "{\"ok\":false,\"error\":\"origin-not-allowed\"}", null);
            return;
        }
        if (headers.containsKey("transfer-encoding")) {
            send(out, 400, "{\"ok\":false,\"error\":\"content-length-required\"}", null);
            return;
        }
        if ("/v1/health".equals(path)) {
            if (!"GET".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            String transport = wireless
                    ? ",\"transport\":\"tls\",\"wireless\":true,\"fingerprint\":" + quote(fingerprint)
                    : ",\"transport\":\"http\",\"wireless\":false";
            send(out, 200, "{\"ok\":true,\"link\":\"nexus\",\"version\":" + VERSION
                    + ",\"help\":\"/v1/help\",\"rules\":\"/v1/rules\""
                    + ",\"auth\":\"bearer\",\"features\":[\"run\",\"run-file\",\"cancel\",\"runs\",\"watch\"]"
                    + transport + "}", null);
            return;
        }
        if (wireless && authLocked(peerIp)) {
            send(out, 429, "{\"ok\":false,\"error\":\"too-many-attempts\",\"hint\":\"Too many failed token attempts from this address. Wait a minute, then retry.\"}", null);
            return;
        }
        if (!authorised(headers)) {
            if (wireless) {
                authFailed(peerIp);
            }
            send(out, 401, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\""
                    + HINT_TOKEN + "\"}", "Bearer");
            return;
        }
        if (wireless) {
            authSucceeded(peerIp);
        }
        if ("/v1/help".equals(path) || "/v1/rules".equals(path)) {
            if (!"GET".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            String text = "/v1/help".equals(path)
                    ? LinkHelp.render(address(), port(), wireless) : LinkRules.render();
            send(out, 200, text, null, "text/plain; charset=utf-8");
            return;
        }
        if ("/v1/run".equals(path) || "/v1/run-file".equals(path)) {
            if (!"POST".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            run(headers, in, out, "/v1/run-file".equals(path), params, requestId);
            return;
        }
        if ("/v1/cancel".equals(path)) {
            if (!"POST".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            cancel(out);
            return;
        }
        if ("/v1/runs".equals(path) || path.startsWith("/v1/runs/")) {
            runs(method, path, headers, in, out, params, requestId);
            return;
        }
        if ("/v1/watch".equals(path) || path.startsWith("/v1/watch/")) {
            watch(method, path, headers, in, out, params);
            return;
        }
        send(out, 404, "{\"ok\":false,\"error\":\"not-found\"}", null);
    }

    /**
     * One run request. For {@code /v1/run} the body is the chunk; for
     * {@code /v1/run-file} it is a device path the listener opens itself,
     * so the file's bytes never cross this socket at all.
     *
     * <p>Options: {@code ?timeout_ms=} (or {@code X-Nexus-Timeout-Ms})
     * bounds the run — expiry interrupts the worker and answers 504
     * instead of leaving the handler thread joined forever; {@code
     * ?format=json} wraps a {@code /v1/run} chunk so its return value
     * comes back as a JSON document (see {@link #wrapJsonSource(String)});
     * {@code X-Request-Id} is echoed and recorded in Activity.
     */
    private void run(Map<String, String> headers, InputStream in, OutputStream out,
                     boolean file, Map<String, String> params, String requestId)
            throws IOException {
        String source = readBodyText(headers, in, out);
        if (source == null) {
            return;
        }
        long timeoutMs = timeoutMs(params, headers);
        if (timeoutMs < 0) {
            send(out, 400, "{\"ok\":false,\"error\":\"timeout-invalid\"}", null);
            return;
        }
        boolean json = "json".equals(params.get("format"));
        if (json && file) {
            send(out, 400, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}",
                    null);
            return;
        }
        String chunk = json ? wrapJsonSource(source) : source;
        long started = System.currentTimeMillis();
        try {
            String result = file ? lua.runFile(source, timeoutMs, requestId)
                    : lua.run(chunk, timeoutMs, requestId);
            send(out, 200, "{\"ok\":true,\"result\":" + resultJson(result, json)
                    + ",\"ms\":" + (System.currentTimeMillis() - started) + "}", null);
        } catch (LinkLua.LinkTimeout timeout) {
            send(out, 504, "{\"ok\":false,\"error\":\"timeout\",\"hint\":\""
                    + "The run exceeded its deadline and was interrupted.\"}", null);
        } catch (LinkBusy busy) {
            if (LinkBusy.STUCK.equals(busy.kind)) {
                send(out, 409, "{\"error\":\"stuck\",\"hint\":\"" + HINT_STUCK + "\"}", null);
            } else {
                send(out, 409, "{\"error\":\"script-running\",\"script\":" + quote(busy.label)
                        + ",\"hint\":\"" + HINT_BUSY + "\"}", null);
            }
        } catch (Throwable t) {
            send(out, 500, "{\"ok\":false,\"error\":" + quote(message(t)) + "}", null);
        }
    }

    /** Read a Content-Length body as UTF-8 text, or null after answering. */
    private String readBodyText(Map<String, String> headers, InputStream in,
                                OutputStream out) throws IOException {
        String raw = headers.get("content-length");
        if (raw == null) {
            send(out, 400, "{\"ok\":false,\"error\":\"content-length-required\"}", null);
            return null;
        }
        int length;
        try {
            length = Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            send(out, 400, "{\"ok\":false,\"error\":\"content-length-invalid\"}", null);
            return null;
        }
        if (length < 0 || length > MAX_BODY) {
            send(out, 400, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":"
                    + MAX_BODY + "}", null);
            return null;
        }
        byte[] body = readBody(in, length);
        if (body == null) {
            send(out, 400, "{\"ok\":false,\"error\":\"body-truncated\"}", null);
            return null;
        }
        try {
            return new String(body, "UTF-8");
        } catch (IOException e) {
            return new String(body);
        }
    }

    /** Deadline from query first, then header; -1 when invalid. */
    private static long timeoutMs(Map<String, String> params,
                                  Map<String, String> headers) {
        String raw = params.get("timeout_ms");
        if (raw == null) {
            raw = headers.get("x-nexus-timeout-ms");
        }
        if (raw == null || raw.length() == 0) {
            return 0L;
        }
        try {
            long value = Long.parseLong(raw.trim());
            return (value < 0 || value > 600000L) ? -1L : value;
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    /** Embed a JSON-format result raw; quote everything else (v1 shape). */
    private static String resultJson(String result, boolean json) {
        if (json && result != null) {
            String trimmed = result.trim();
            if (trimmed.length() > 0) {
                char first = trimmed.charAt(0);
                if (first == '{' || first == '[' || first == '"' || first == '-'
                        || (first >= '0' && first <= '9')
                        || trimmed.startsWith("true")
                        || trimmed.startsWith("false")
                        || trimmed.startsWith("null")) {
                    return trimmed;
                }
            }
        }
        return quote(result);
    }

    /**
     * Wrap a chunk so its return value is JSON-encoded in Lua. The chunk
     * runs as a function body (its {@code return} becomes the function's),
     * then a small encoder walks the value: depth-capped, cycle-guarded,
     * integer-looking numbers emitted raw (addresses survive intact in
     * LuaLong tostring form), strings escaped.
     */
    static String wrapJsonSource(String source) {
        String encoder = "local __seen={}\nlocal function __esc(s) local o='\"' for i=1,#s do local c=string.byte(s,i) if c==34 then o=o..'\\\\\"' elseif c==92 then o=o..'\\\\\\\\' elseif c==10 then o=o..'\\\\n' elseif c==13 then o=o..'\\\\r' elseif c==9 then o=o..'\\\\t' elseif c<32 then o=o..string.format('\\\\u%04x',c) else o=o..string.char(c) end end return o..'\"' end\nlocal __enc\n__enc=function(v,d)\n local t=type(v)\n if t=='nil' then return 'null' end\n if t=='boolean' then return v and 'true' or 'false' end\n if t=='number' then local s=tostring(v) if string.match(s,'^-?%d+$') then return s end local f=string.format('%.17g',v) if string.match(f,'^[%-%d%.eE+]+$') then return f end return s end\n if t=='string' then return __esc(v) end\n if t=='table' then\n  if d>=6 then return '\"...\"' end\n  if __seen[v] then return '\"<cycle>\"' end\n  __seen[v]=true\n  local n=#v local cnt=0 local isarr=true\n  for k in pairs(v) do cnt=cnt+1 if type(k)~='number' or k<1 or k>n or math.floor(k)~=k then isarr=false end end\n  local parts={}\n  if isarr and cnt==n and n>0 then for i=1,n do parts[#parts+1]=__enc(v[i],d+1) end __seen[v]=nil return '['..table.concat(parts,',')..']' end\n  local keys={} for k in pairs(v) do keys[#keys+1]=k end\n  table.sort(keys,function(a,b) return tostring(a)<tostring(b) end)\n  for _,k in ipairs(keys) do parts[#parts+1]=__esc(tostring(k))..':'..__enc(v[k],d+1) end\n  __seen[v]=nil return '{'..table.concat(parts,',')..'}'\n end\n return __esc(tostring(v))\nend\nreturn __enc(__r,0)\n";
        return "local __r=(function()\n" + source + "\nend)()\n" + encoder;
    }

    private void cancel(OutputStream out) throws IOException {
        if (lua.cancelCurrent()) {
            send(out, 200, "{\"ok\":true,\"interrupted\":true}", null);
            return;
        }
        String label = lua.busyLabel();
        if (label != null) {
            send(out, 409, "{\"error\":\"script-running\",\"script\":"
                    + quote(label) + ",\"hint\":\"" + HINT_BUSY + "\"}", null);
            return;
        }
        send(out, 200, "{\"ok\":true,\"interrupted\":false,\"reason\":\"idle\"}", null);
    }

    // ------------------------------------------------------------- jobs ---

    private static final class Job {
        final String id;
        final String kind;
        volatile String status = "queued";
        volatile String result = "";
        volatile String error = "";
        volatile long ms;
        volatile boolean json;
        String source = "";
        long timeoutMs;
        String requestId = "";
        java.util.concurrent.Future<?> future;

        Job(String id, String kind) {
            this.id = id;
            this.kind = kind;
        }
    }

    private void runs(String method, String path, Map<String, String> headers,
                      InputStream in, OutputStream out, Map<String, String> params,
                      String requestId) throws IOException {
        if ("/v1/runs".equals(path)) {
            if ("POST".equals(method)) {
                String source = readBodyText(headers, in, out);
                if (source == null) return;
                long timeoutMs = timeoutMs(params, headers);
                if (timeoutMs < 0) {
                    send(out, 400, "{\"ok\":false,\"error\":\"timeout-invalid\"}", null);
                    return;
                }
                boolean file = "file".equals(params.get("kind"));
                boolean json = "json".equals(params.get("format"));
                if (json && file) {
                    send(out, 400,
                            "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}",
                            null);
                    return;
                }
                final Job job = new Job("run-" + jobSeq.getAndIncrement(),
                        file ? "run-file" : "run");
                job.source = source;
                job.timeoutMs = timeoutMs;
                job.requestId = requestId;
                job.json = json;
                jobs.put(job.id, job);
                trimJobs();
                try {
                    job.future = jobPool.submit(new Runnable() {
                        public void run() {
                            executeJob(job);
                        }
                    });
                } catch (RejectedExecutionException rejected) {
                    job.status = "error";
                    job.error = "queue-full";
                }
                send(out, 202, "{\"ok\":true,\"id\":" + quote(job.id)
                        + ",\"status\":" + quote(job.status) + "}", null);
                return;
            }
            if ("GET".equals(method)) {
                List<Job> all = new ArrayList<Job>(jobs.values());
                Collections.sort(all, new java.util.Comparator<Job>() {
                    public int compare(Job a, Job b) {
                        return b.id.compareTo(a.id);
                    }
                });
                StringBuilder body = new StringBuilder("{\"ok\":true,\"runs\":[");
                int shown = 0;
                for (Job job : all) {
                    if (shown++ > 0) body.append(',');
                    body.append(jobJson(job, false));
                    if (shown >= 50) break;
                }
                body.append("]}");
                send(out, 200, body.toString(), null);
                return;
            }
            send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
            return;
        }
        String rest = path.substring("/v1/runs/".length());
        boolean resultRoute = rest.endsWith("/result");
        String id = resultRoute
                ? rest.substring(0, rest.length() - "/result".length()) : rest;
        Job job = jobs.get(id);
        if (job == null) {
            send(out, 404, "{\"ok\":false,\"error\":\"unknown-run\"}", null);
            return;
        }
        if ("DELETE".equals(method) && !resultRoute) {
            cancelJob(job);
            send(out, 200, "{\"ok\":true,\"id\":" + quote(job.id)
                    + ",\"status\":" + quote(job.status) + "}", null);
            return;
        }
        if (!"GET".equals(method)) {
            send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
            return;
        }
        if (resultRoute) {
            if ("running".equals(job.status) || "queued".equals(job.status)) {
                send(out, 409, "{\"ok\":false,\"error\":\"not-ready\",\"status\":"
                        + quote(job.status) + "}", null);
            } else if ("ok".equals(job.status)) {
                send(out, 200, "{\"ok\":true,\"id\":" + quote(job.id)
                        + ",\"result\":" + resultJson(job.result, job.json)
                        + ",\"ms\":" + job.ms + "}", null);
            } else {
                send(out, 500, "{\"ok\":false,\"id\":" + quote(job.id)
                        + ",\"status\":" + quote(job.status) + ",\"error\":"
                        + quote(job.error) + ",\"ms\":" + job.ms + "}", null);
            }
            return;
        }
        send(out, 200, jobJson(job, true), null);
    }

    private void trimJobs() {
        while (jobs.size() > 128) {
            String oldest = null;
            for (Map.Entry<String, Job> e : jobs.entrySet()) {
                String status = e.getValue().status;
                if ("running".equals(status) || "queued".equals(status)) continue;
                if (oldest == null || e.getKey().compareTo(oldest) < 0) {
                    oldest = e.getKey();
                }
            }
            if (oldest == null) return;
            jobs.remove(oldest);
        }
    }

    private void cancelJob(Job job) {
        if ("queued".equals(job.status) && job.future != null) {
            job.future.cancel(false);
            job.status = "cancelled";
        } else if ("running".equals(job.status)) {
            lua.cancelCurrent();
            job.status = "interrupted";
        }
    }

    private void executeJob(Job job) {
        job.status = "running";
        long started = System.currentTimeMillis();
        boolean file = "run-file".equals(job.kind);
        String chunk = job.json ? wrapJsonSource(job.source) : job.source;
        try {
            job.result = file ? lua.runFile(job.source, job.timeoutMs, job.requestId)
                    : lua.run(chunk, job.timeoutMs, job.requestId);
            job.status = "ok";
        } catch (LinkLua.LinkTimeout timeout) {
            job.status = "timeout";
            job.error = "timeout after " + job.timeoutMs + " ms";
        } catch (LinkBusy busy) {
            job.status = LinkBusy.STUCK.equals(busy.kind) ? "stuck" : "busy";
            job.error = busy.kind + (busy.label.length() > 0 ? ": " + busy.label : "");
        } catch (Throwable t) {
            String text = message(t);
            job.error = text;
            job.status = "agent run interrupted".equals(text) ? "interrupted" : "error";
        } finally {
            job.ms = System.currentTimeMillis() - started;
        }
    }

    private static String jobJson(Job job, boolean withResult) {
        StringBuilder body = new StringBuilder();
        body.append("{\"ok\":true,\"id\":").append(quote(job.id));
        body.append(",\"status\":").append(quote(job.status));
        body.append(",\"kind\":").append(quote(job.kind));
        body.append(",\"ms\":").append(job.ms);
        if (withResult) {
            if ("ok".equals(job.status)) {
                body.append(",\"result\":").append(resultJson(job.result, job.json));
            } else if (job.error.length() > 0) {
                body.append(",\"error\":").append(quote(job.error));
            }
        }
        body.append('}');
        return body.toString();
    }

    // ------------------------------------------------------------ watch ---

    private void watch(String method, String path, Map<String, String> headers,
                       InputStream in, OutputStream out, Map<String, String> params)
            throws IOException {
        org.vekendian.nexus.modules.WatchHost host =
                org.vekendian.nexus.modules.WatchHost.get();
        if ("/v1/watch".equals(path)) {
            if ("POST".equals(method)) {
                String body = readBodyText(headers, in, out);
                if (body == null) return;
                Map<String, String> kv = parseKv(body);
                org.vekendian.nexus.modules.WatchHost.Spec spec;
                try {
                    org.vekendian.nexus.modules.WatchSpec.Parsed parsed =
                            org.vekendian.nexus.modules.WatchSpec.parseFields(
                                    kv.get("address"),
                                    kvGet(kv, "module", ""),
                                    kvGet(kv, "offset", "0x0"),
                                    kvGet(kv, "type", "w"),
                                    kvGet(kv, "len", "4"),
                                    "true".equals(kv.get("backtrace"))
                                            || "1".equals(kv.get("backtrace")),
                                    kvGet(kv, "mode", "sampled"));
                    spec = host.create(parsed.address, parsed.module,
                            parsed.offset, parsed.type, parsed.len,
                            parsed.backtrace, parsed.mode);
                } catch (IllegalArgumentException bad) {
                    send(out, 400, "{\"ok\":false,\"error\":"
                            + quote(bad.getMessage()) + "}", null);
                    return;
                }
                spec = host.start(spec.id);
                int code = "running".equals(spec.status) ? 201
                        : "unavailable".equals(spec.status) ? 503 : 400;
                send(out, code, "{\"ok\":" + (code == 201) + ",\"watch\":"
                        + watchJson(spec) + "}", null);
                return;
            }
            if ("GET".equals(method)) {
                StringBuilder body = new StringBuilder("{\"ok\":true,\"watches\":[");
                boolean first = true;
                for (org.vekendian.nexus.modules.WatchHost.Spec spec : host.list()) {
                    if (!first) body.append(',');
                    first = false;
                    body.append(watchJson(spec));
                }
                body.append("]}");
                send(out, 200, body.toString(), null);
                return;
            }
            send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
            return;
        }
        String rest = path.substring("/v1/watch/".length());
        boolean eventsRoute = rest.endsWith("/events");
        String idText = eventsRoute
                ? rest.substring(0, rest.length() - "/events".length()) : rest;
        long id;
        try {
            id = Long.parseLong(idText);
        } catch (NumberFormatException bad) {
            send(out, 400, "{\"ok\":false,\"error\":\"bad-watch-id\"}", null);
            return;
        }
        org.vekendian.nexus.modules.WatchHost.Spec spec = host.find(id);
        if (spec == null) {
            send(out, 404, "{\"ok\":false,\"error\":\"unknown-watch\"}", null);
            return;
        }
        if ("DELETE".equals(method) && !eventsRoute) {
            host.clear(id);
            send(out, 200, "{\"ok\":true,\"cleared\":true}", null);
            return;
        }
        if (!"GET".equals(method)) {
            send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
            return;
        }
        if (eventsRoute) {
            long since = parseDecLenient(kvGet(params, "since", "0"), 0);
            // WatchHost exposes events via the spec snapshot helpers below.
            List<String> events = watchEvents(spec, since);
            StringBuilder body = new StringBuilder(
                    "{\"ok\":true,\"id\":" + spec.id + ",\"events\":[");
            boolean first = true;
            for (String event : events) {
                if (!first) body.append(',');
                first = false;
                body.append(event);
            }
            body.append("],\"cursor\":")
                    .append(org.vekendian.nexus.modules.WatchHost.cursor(spec));
            body.append(",\"hits\":").append(spec.hits);
            body.append(",\"lost\":").append(spec.lost);
            body.append(",\"status\":").append(quote(spec.status));
            body.append('}');
            send(out, 200, body.toString(), null);
            return;
        }
        send(out, 200, "{\"ok\":true,\"watch\":" + watchJson(spec) + "}", null);
    }

    private static List<String> watchEvents(
            org.vekendian.nexus.modules.WatchHost.Spec spec, long since) {
        return org.vekendian.nexus.modules.WatchHost.eventsSince(spec, since);
    }

    private static String watchJson(org.vekendian.nexus.modules.WatchHost.Spec spec) {
        StringBuilder body = new StringBuilder();
        body.append("{\"id\":").append(spec.id);
        body.append(",\"address\":").append(spec.address);
        if (spec.module.length() > 0) {
            body.append(",\"module\":").append(quote(spec.module));
            body.append(",\"offset\":").append(spec.offset);
        }
        body.append(",\"type\":").append(quote(spec.type));
        body.append(",\"len\":").append(spec.len);
        body.append(",\"backtrace\":").append(spec.backtrace);
        body.append(",\"mode\":").append(quote(spec.mode));
        body.append(",\"status\":").append(quote(spec.status));
        body.append(",\"hits\":").append(spec.hits);
        body.append(",\"lost\":").append(spec.lost);
        body.append(",\"pid\":").append(spec.pid);
        if (spec.error.length() > 0) {
            body.append(",\"error\":").append(quote(spec.error));
        }
        body.append('}');
        return body.toString();
    }

    private static String kvGet(Map<String, String> map, String key, String fallback) {
        String value = map.get(key);
        return value == null ? fallback : value;
    }

    private static Map<String, String> parseKv(String body) {
        Map<String, String> kv = new HashMap<String, String>();
        for (String pair : body.split("[&\\n]")) {
            int eq = pair.indexOf('=');
            if (eq > 0) {
                kv.put(pair.substring(0, eq).trim(),
                        pair.substring(eq + 1).trim());
            }
        }
        return kv;
    }

    private static long parseDecLenient(String value, long fallback) {
        if (value == null) return fallback;
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    /**
     * Host allowlist: DNS-rebinding defence in depth. Loopback names are
     * always allowed; in wireless mode the bound Wi-Fi literal is allowed
     * too (that is the address clients dial), and nothing else is.
     */
    private boolean hostAllowed(String host) {
        if (host == null || host.length() == 0) {
            return true; // HTTP/1.0 clients may omit Host; Origin+auth gate.
        }
        String value = host.trim().toLowerCase(Locale.US);
        String name = value;
        if (name.startsWith("[")) {
            int end = name.indexOf(']');
            name = end > 0 ? name.substring(0, end + 1) : name;
        } else {
            int colon = name.indexOf(':');
            if (colon > 0) name = name.substring(0, colon);
        }
        if ("127.0.0.1".equals(name) || "localhost".equals(name)
                || "[::1]".equals(name) || "::1".equals(name)) {
            return true;
        }
        return wireless && bindAddress != null
                && bindAddress.getHostAddress().equals(name);
    }

    // ------------------------------------------------- auth rate limit ---

    private boolean authLocked(String peerIp) {
        long[] entry = authFails.get(peerIp);
        return entry != null && System.currentTimeMillis() < entry[2];
    }

    private void authFailed(String peerIp) {
        long now = System.currentTimeMillis();
        long[] entry = authFails.get(peerIp);
        if (entry == null || now - entry[0] > AUTH_WINDOW_MS) {
            entry = new long[]{now, 0L, 0L};
            authFails.put(peerIp, entry);
        }
        entry[1]++;
        if (entry[1] >= AUTH_MAX_FAILS) {
            entry[2] = now + AUTH_LOCK_MS;
            entry[1] = 0L;
            entry[0] = now;
        }
    }

    private void authSucceeded(String peerIp) {
        authFails.remove(peerIp);
    }

    private boolean authorised(Map<String, String> headers) {
        if (token == null || token.length() == 0) {
            return false;
        }
        String given = headers.get("authorization");
        if (given == null) {
            return false;
        }
        String prefix = "Bearer ";
        if (!given.regionMatches(true, 0, prefix, 0, prefix.length())) {
            return false;
        }
        return constantTimeEquals(token, given.substring(prefix.length()).trim());
    }

    /** Length-independent compare, so a wrong token leaks nothing by timing. */
    private static boolean constantTimeEquals(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            diff |= a.charAt(i) ^ b.charAt(i);
        }
        return diff == 0;
    }

    private static String message(Throwable t) {
        String text = t.getMessage();
        return text == null || text.length() == 0 ? t.getClass().getName() : text;
    }

    // ------------------------------------------------------------ plumbing ---

    /**
     * A JSON string literal.
     *
     * <p>Hand-rolled because org.json is not on the compile classpath here and
     * the payload is one string plus one number. Control characters become
     * \\u00XX, which is what keeps a Lua error containing a newline from
     * breaking the document.
     */
    public static String quote(String value) {
        if (value == null) {
            return "null";
        }
        StringBuilder out = new StringBuilder(value.length() + 16);
        out.append('"');
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"':
                    out.append("\\\"");
                    break;
                case '\\':
                    out.append("\\\\");
                    break;
                case '\n':
                    out.append("\\n");
                    break;
                case '\r':
                    out.append("\\r");
                    break;
                case '\t':
                    out.append("\\t");
                    break;
                default:
                    if (c < 0x20) {
                        String hex = Integer.toHexString(c);
                        out.append("\\u");
                        for (int pad = hex.length(); pad < 4; pad++) {
                            out.append('0');
                        }
                        out.append(hex);
                    } else {
                        out.append(c);
                    }
            }
        }
        out.append('"');
        return out.toString();
    }

    private void send(OutputStream out, int status, String body, String challenge)
            throws IOException {
        send(out, status, body, challenge, "application/json; charset=utf-8");
    }

    private void send(OutputStream out, int status, String body, String challenge,
                      String contentType) throws IOException {
        byte[] bytes = body.getBytes("UTF-8");
        StringBuilder head = new StringBuilder(160);
        head.append("HTTP/1.1 ").append(status).append(' ').append(reason(status)).append("\r\n");
        head.append("Content-Type: ").append(contentType).append("\r\n");
        head.append("Content-Length: ").append(bytes.length).append("\r\n");
        head.append("Connection: close\r\n");
        head.append("Cache-Control: no-store\r\n");
        if (challenge != null) {
            head.append("WWW-Authenticate: ").append(challenge).append("\r\n");
        }
        head.append("\r\n");
        out.write(head.toString().getBytes("UTF-8"));
        out.write(bytes);
        out.flush();
    }

    private static String reason(int status) {
        switch (status) {
            case 200:
                return "OK";
            case 400:
                return "Bad Request";
            case 401:
                return "Unauthorized";
            case 403:
                return "Forbidden";
            case 404:
                return "Not Found";
            case 405:
                return "Method Not Allowed";
            case 202:
                return "Accepted";
            case 409:
                return "Conflict";
            case 429:
                return "Too Many Requests";
            case 504:
                return "Gateway Timeout";
            default:
                return "Internal Server Error";
        }
    }

    /**
     * One header or request line, read as bytes.
     *
     * <p>Byte level on purpose: a BufferedReader would read ahead into the body
     * and the Content-Length bytes would then be short by however much it
     * buffered. Latin-1 keeps the header text intact without a decoder guess.
     */
    private static String readLine(InputStream in, int limit) throws IOException {
        ByteArrayOutputStream line = new ByteArrayOutputStream(80);
        int c;
        while ((c = in.read()) != -1) {
            if (c == '\n') {
                byte[] bytes = line.toByteArray();
                int end = bytes.length;
                if (end > 0 && bytes[end - 1] == '\r') {
                    end--;
                }
                return new String(bytes, 0, end, "ISO-8859-1");
            }
            if (line.size() >= limit) {
                return null;
            }
            line.write(c);
        }
        return line.size() == 0 ? null : new String(line.toByteArray(), "ISO-8859-1");
    }

    private static byte[] readBody(InputStream in, int length) throws IOException {
        byte[] body = new byte[length];
        int read = 0;
        while (read < length) {
            int n = in.read(body, read, length - read);
            if (n < 0) {
                return null;
            }
            read += n;
        }
        return body;
    }
}
