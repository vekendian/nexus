package org.vekendian.nexus.modules;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Owns pwatch: watchpoint specs, the sidecar process, and the hit ring.
 *
 * <p>The sidecar is a small native binary (see {@code native/pwatch.c} in
 * the patcher repo) that installs perf-event hardware watchpoints on the
 * target's threads and streams JSON lines on stdout. This class is the
 * only thing that launches it (as root, via the binary itself being
 * root-owned/executable in its install location — see the pwatch plan
 * §5.2 spikes). When no binary is present — the common case until a
 * device spike ships one — every start fails honestly with
 * {@code engine-unavailable} instead of pretending to watch.
 *
 * <p>Threading: specs are guarded by {@code lock}; reader threads only
 * mutate volatile counters and the synchronized event list, so the UI
 * (Debug tab) and Link can poll cheaply from any thread.
 */
public final class WatchHost {

    private static final WatchHost INSTANCE = new WatchHost();

    public static WatchHost get() {
        return INSTANCE;
    }

    /** One watchpoint. Mutable status fields are volatile for polling UI. */
    public static final class Spec {
        public final long id;
        public final long address;
        public final String module;
        public final long offset;
        public final String type;
        public final int len;
        public final boolean backtrace;
        public final String mode;
        public final long createdMs;

        public volatile String status = "new";
        public volatile String error = "";
        public volatile long hits;
        public volatile long lost;
        public volatile int pid;

        final List<String> events = new ArrayList<String>();
        Process process;

        Spec(long id, long address, String module, long offset, String type,
             int len, boolean backtrace, String mode) {
            this.id = id;
            this.address = address;
            this.module = module == null ? "" : module;
            this.offset = offset;
            this.type = type;
            this.len = len;
            this.backtrace = backtrace;
            this.mode = mode;
            this.createdMs = System.currentTimeMillis();
        }

        /** Events from index {@code since} onward (stored-events cursor). */
        synchronized List<String> eventsSince(long since) {
            int from = (int) Math.min(Math.max(since, 0L), events.size());
            return new ArrayList<String>(events.subList(from, events.size()));
        }

        synchronized int storedEvents() {
            return events.size();
        }
    }

    private static final int MAX_EVENTS = 200;
    private static final Pattern LONG_FIELD =
            Pattern.compile("\"(pid|tid|pc|lr|sp|count)\":(-?\\d+)");
    private static final Pattern TYPE_FIELD =
            Pattern.compile("\"type\":\"(\\w+)\"");

    private final Object lock = new Object();
    private final Map<Long, Spec> specs = new LinkedHashMap<Long, Spec>();
    private long nextId = 1;

    private WatchHost() {
    }

    // -------------------------------------------------------------- specs ---

    public Spec create(long address, String module, long offset, String type,
                       int len, boolean backtrace, String mode) {
        String t = type == null ? "" : type.trim().toLowerCase();
        if (!"r".equals(t) && !"w".equals(t) && !"rw".equals(t) && !"x".equals(t)) {
            throw new IllegalArgumentException("bad-type");
        }
        if (!"x".equals(t) && len != 1 && len != 2 && len != 4 && len != 8) {
            throw new IllegalArgumentException("bad-len");
        }
        String m = mode == null || mode.length() == 0 ? "sampled" : mode.trim();
        if (!"count".equals(m) && !"sampled".equals(m) && !"full".equals(m)) {
            throw new IllegalArgumentException("bad-mode");
        }
        String mod = module == null ? "" : module.trim();
        if (mod.length() == 0 && address <= 0) {
            throw new IllegalArgumentException("bad-address");
        }
        Spec spec;
        synchronized (lock) {
            spec = new Spec(nextId++, address, mod, offset, t,
                    "x".equals(t) ? 8 : len, backtrace, m);
            specs.put(spec.id, spec);
        }
        return spec;
    }

    public List<Spec> list() {
        synchronized (lock) {
            return new ArrayList<Spec>(specs.values());
        }
    }

    /** Stored events for a spec from a stored-events cursor onward. */
    public static List<String> eventsSince(Spec spec, long since) {
        return spec == null ? new ArrayList<String>() : spec.eventsSince(since);
    }

    public Spec find(long id) {
        synchronized (lock) {
            return specs.get(id);
        }
    }

    public boolean clear(long id) {
        Spec spec;
        synchronized (lock) {
            spec = specs.remove(id);
        }
        if (spec == null) {
            return false;
        }
        stopProcess(spec);
        return true;
    }

    public void stopAll() {
        List<Spec> all;
        synchronized (lock) {
            all = new ArrayList<Spec>(specs.values());
        }
        for (Spec spec : all) {
            stopProcess(spec);
        }
    }

    // --------------------------------------------------------------- start ---

    /**
     * Resolve the target and launch the sidecar. Returns the spec (whose
     * status/error fields say what happened) or null for an unknown id.
     */
    public Spec start(long id) {
        Spec spec = find(id);
        if (spec == null) {
            return null;
        }
        String busy = busyLabel();
        if (busy != null) {
            spec.status = "error";
            spec.error = "script-running" + (busy.length() > 0 ? ": " + busy : "");
            return spec;
        }
        int pid = pidOverride();
        if (pid <= 0) {
            String pkg = targetPackage();
            pid = pkg == null ? 0 : pidOfPackage(pkg);
        }
        if (pid <= 0) {
            spec.status = "error";
            spec.error = "target-not-found";
            return spec;
        }
        spec.pid = pid;
        File binary = binaryPath();
        if (binary == null || !binary.isFile()) {
            spec.status = "unavailable";
            spec.error = "engine-unavailable: no sidecar binary";
            return spec;
        }
        String specArg = spec.module.length() > 0
                ? spec.type + spec.len + ":" + spec.module + "+" + Long.toHexString(spec.offset)
                : spec.type + spec.len + ":0x" + Long.toHexString(spec.address);
        try {
            ProcessBuilder builder = new ProcessBuilder(binary.getAbsolutePath(),
                    "--nexus", String.valueOf(pid), specArg,
                    spec.backtrace ? "1" : "0");
            builder.redirectErrorStream(false);
            final Process process = builder.start();
            spec.process = process;
            spec.status = "running";
            spec.error = "";
            Thread reader = new Thread(new Runnable() {
                public void run() {
                    readEvents(spec, process);
                }
            }, "nexus-watch-read");
            reader.setDaemon(true);
            reader.start();
        } catch (Throwable t) {
            spec.status = "error";
            spec.error = "engine-unavailable: " + String.valueOf(t.getMessage());
        }
        return spec;
    }

    private void stopProcess(Spec spec) {
        Process process = spec.process;
        spec.process = null;
        if (process != null) {
            process.destroy();
            try {
                if (!process.waitFor(500, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    process.destroyForcibly();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                process.destroyForcibly();
            }
        }
    }

    private void readEvents(Spec spec, Process process) {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), "UTF-8"));
            String line;
            while ((line = reader.readLine()) != null) {
                onLine(spec, line.trim());
            }
        } catch (Throwable ignored) {
            // Process ended; the exit watcher below reports it.
        }
        try {
            int code = process.waitFor();
            if ("running".equals(spec.status)) {
                spec.status = code == 0 ? "exited" : "error";
                if (code != 0 && spec.error.length() == 0) {
                    spec.error = "engine exited " + code;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void onLine(Spec spec, String line) {
        if (line.length() == 0) {
            return;
        }
        Matcher typeMatcher = TYPE_FIELD.matcher(line);
        String type = typeMatcher.find() ? typeMatcher.group(1) : "";
        if ("lost".equals(type)) {
            spec.lost += longField(line, "count");
            return;
        }
        if ("error".equals(type)) {
            spec.status = "error";
            spec.error = stringField(line, "message");
            if (spec.error.length() == 0) {
                spec.error = stringField(line, "code");
            }
            return;
        }
        if (!"sample".equals(type) && !"ready".equals(type)) {
            return;
        }
        if ("ready".equals(type)) {
            return;
        }
        spec.hits++;
        if ("count".equals(spec.mode)) {
            return;
        }
        if ("sampled".equals(spec.mode)
                && spec.hits > 10 && spec.hits % 10 != 0) {
            return;
        }
        synchronized (spec.events) {
            spec.events.add(line);
            while (spec.events.size() > MAX_EVENTS) {
                spec.events.remove(0);
            }
        }
    }

    private static long longField(String json, String key) {
        Matcher m = Pattern.compile("\"" + key + "\":(-?\\d+)").matcher(json);
        return m.find() ? Long.parseLong(m.group(1)) : 0L;
    }

    private static String stringField(String json, String key) {
        Matcher m = Pattern.compile("\"" + key + "\":\"([^\"]*)\"").matcher(json);
        return m.find() ? m.group(1) : "";
    }

    // ------------------------------------------------------------ resolving ---

    private static int pidOverride() {
        try {
            String value = System.getProperty("nexus.watch.pid");
            return value == null ? 0 : Integer.parseInt(value.trim());
        } catch (Throwable t) {
            return 0;
        }
    }

    /** True when a sidecar binary is present to launch. */
    public static boolean engineAvailable() {
        File binary = binaryPath();
        return binary != null && binary.isFile();
    }

    public static File binaryFile() {
        return binaryPath();
    }

    private static File binaryPath() {
        try {
            String override = System.getProperty("nexus.watch.binary");
            if (override != null && override.length() > 0) {
                return new File(override);
            }
        } catch (Throwable ignored) {
        }
        try {
            if (NexusHost.app() != null) {
                return new File(NexusHost.app().getFilesDir(), "native/pwatch");
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    /** The attached package via the same reflection seam LinkLua uses. */
    public static String targetPackage() {
        try {
            Method lua = Class.forName("android.ext.Script")
                    .getMethod("lua", String.class);
            Object result = lua.invoke(null, "return gg.getTargetPackage()");
            return result == null ? null : String.valueOf(result);
        } catch (Throwable t) {
            return null;
        }
    }

    /** Null means free (same contract as LinkLua.busyLabel). */
    public static String busyLabel() {
        try {
            Method method = Class.forName("android.ext.Script")
                    .getMethod("luaBusyLabel");
            Object result = method.invoke(null);
            return (String) result;
        } catch (Throwable t) {
            return "unknown";
        }
    }

    /** Pid whose /proc cmdline matches the package, or 0. */
    static int pidOfPackage(String pkg) {
        File proc = new File("/proc");
        File[] entries = proc.listFiles();
        if (entries == null) {
            return 0;
        }
        for (File entry : entries) {
            String name = entry.getName();
            if (!Character.isDigit(name.charAt(0))) {
                continue;
            }
            try {
                java.io.FileInputStream in =
                        new java.io.FileInputStream(new File(entry, "cmdline"));
                try {
                    StringBuilder cmd = new StringBuilder();
                    int c;
                    while ((c = in.read()) > 0) {
                        cmd.append((char) c);
                    }
                    if (pkg.equals(cmd.toString())) {
                        return Integer.parseInt(name);
                    }
                } finally {
                    in.close();
                }
            } catch (Throwable ignored) {
            }
        }
        return 0;
    }
}
