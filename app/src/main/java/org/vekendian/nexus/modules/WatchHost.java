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
 * target's threads and streams JSON lines on stdout. It ships inside the
 * APK as a pinned raw resource ({@code ydw_pwatch_<abi>}, built by
 * {@code build-native.sh}) and is extracted to {@code filesDir/native/
 * pwatch} on first use — the same filesDir-exec pattern GG's own daemon
 * uses. Launches go through GG's root helper ({@code android.ext.e2.r})
 * so the su GG already negotiated runs the binary as root; a plain
 * {@code su -c} and finally a direct exec are the fallbacks. When no
 * binary can be provided for the device ABI, starts still fail honestly
 * with {@code engine-unavailable} instead of pretending to watch.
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
        /** Sequence number of events.get(0), or of the next event when empty. */
        long baseSeq;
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

        /** Events from absolute sequence number {@code since} onward. */
        synchronized List<String> eventsSince(long since) {
            int from = (int) Math.min(Math.max(since - this.baseSeq, 0L), events.size());
            return new ArrayList<String>(events.subList(from, events.size()));
        }

        synchronized long cursor() {
            return this.baseSeq + events.size();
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
        String t = WatchSpec.validateType(type);
        int effectiveLen = WatchSpec.validateLen(len, t);
        String m = WatchSpec.validateMode(mode);
        WatchSpec.validateTarget(address, module, offset);
        String mod = module == null ? "" : module.trim();
        Spec spec;
        synchronized (lock) {
            spec = new Spec(nextId++, address, mod, offset, t, effectiveLen,
                    backtrace, m);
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

    /** The absolute cursor to poll from next. */
    public static long cursor(Spec spec) {
        return spec == null ? 0L : spec.cursor();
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
        ensureInstalled();
        File binary = binaryPath();
        if (binary == null || !binary.isFile()) {
            spec.status = "unavailable";
            spec.error = "engine-unavailable: no sidecar binary";
            return spec;
        }
        String typePrefix = "x".equals(spec.type) ? "x" : spec.type + spec.len;
        String specArg = spec.module.length() > 0
                ? typePrefix + ":" + spec.module + "+0x" + Long.toHexString(spec.offset)
                : typePrefix + ":0x" + Long.toHexString(spec.address);
        try {
            final Process process = launchSidecar(binary,
                    "--nexus", String.valueOf(pid), specArg,
                    spec.backtrace ? "1" : "0");
            if (process == null) {
                spec.status = "error";
                spec.error = "engine-unavailable: could not launch sidecar (root required)";
                return spec;
            }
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
                spec.baseSeq++;
                spec.lost++;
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
        ensureInstalled();
        File binary = binaryPath();
        return binary != null && binary.isFile();
    }

    public static File binaryFile() {
        ensureInstalled();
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

    // ------------------------------------------------------- provisioning ---

    private static volatile boolean installAttempted;

    /**
     * Extract the ABI-matching sidecar from the APK's pinned raw resource
     * to {@code filesDir/native/pwatch} (once per process, and again when
     * the on-disk size no longer matches the shipped binary). The raw
     * resource ids are resolved by name, so this file needs no R class.
     */
    public static void ensureInstalled() {
        android.content.Context context = null;
        try {
            context = NexusHost.app();
        } catch (Throwable ignored) {
        }
        if (context == null || installAttempted) {
            return;
        }
        installAttempted = true;
        try {
            String rawName = rawNameForAbi();
            if (rawName == null) {
                return;
            }
            int rawId = NexusHost.resourceId(context, rawName, "raw");
            if (rawId == 0) {
                return;
            }
            File dir = new File(context.getFilesDir(), "native");
            File out = new File(dir, "pwatch");
            long want = -1;
            try {
                android.content.res.AssetFileDescriptor afd =
                        context.getResources().openRawResourceFd(rawId);
                try {
                    want = afd.getLength();
                } finally {
                    afd.close();
                }
            } catch (Throwable ignored) {
            }
            if (out.isFile() && want > 0 && out.length() == want) {
                chmod755(out);
                return;
            }
            if (!dir.isDirectory() && !dir.mkdirs()) {
                return;
            }
            File tmp = new File(dir, "pwatch.tmp");
            java.io.InputStream in = context.getResources().openRawResource(rawId);
            try {
                java.io.FileOutputStream fos = new java.io.FileOutputStream(tmp);
                try {
                    byte[] buf = new byte[65536];
                    int read;
                    while ((read = in.read(buf)) > 0) {
                        fos.write(buf, 0, read);
                    }
                } finally {
                    fos.close();
                }
            } finally {
                in.close();
            }
            chmod755(tmp);
            if (out.isFile()) {
                out.delete();
            }
            if (!tmp.renameTo(out)) {
                return;
            }
            chmod755(out);
        } catch (Throwable t) {
            NexusHost.log("pwatch extract failed: " + ModuleLoader.describe(t));
        }
    }

    private static String rawNameForAbi() {
        String abi = android.os.Build.SUPPORTED_ABIS.length > 0
                ? android.os.Build.SUPPORTED_ABIS[0] : null;
        if ("arm64-v8a".equals(abi)) {
            return "ydw_pwatch_arm64";
        }
        if ("x86_64".equals(abi)) {
            return "ydw_pwatch_x86_64";
        }
        return null;
    }

    private static void chmod755(File file) {
        try {
            Class<?> os = Class.forName("android.system.Os");
            os.getMethod("chmod", String.class, Integer.TYPE)
                    .invoke(null, file.getAbsolutePath(), 493);
            return;
        } catch (Throwable ignored) {
        }
        file.setExecutable(true, false);
        file.setReadable(true, false);
    }

    // ------------------------------------------------------------ launching ---

    /**
     * Launch the sidecar as root and return its process (stdout carries
     * the JSON-lines protocol). Preferred path is GG's own root helper
     * ({@code e2.r}), which starts the negotiated su and replaces its
     * shell with the sidecar; fallbacks are {@code su -c} and a direct
     * exec (useful on already-rooted shells and in tests).
     */
    public static Process launchSidecar(File binary, String... args) {
        if (binary == null) {
            return null;
        }
        StringBuilder cmd = new StringBuilder("exec '");
        cmd.append(binary.getAbsolutePath()).append('\'');
        for (String arg : args) {
            cmd.append(' ').append(arg);
        }
        try {
            Method r = Class.forName("org.vekendian.nexus.core.GgNoopHelper")
                    .getMethod("getContains", String.class, String.class, Boolean.TYPE);
            Object process = r.invoke(null, cmd.toString(), null, Boolean.FALSE);
            if (process instanceof Process) {
                return (Process) process;
            }
        } catch (Throwable ignored) {
            // Fall through to su -c.
        }
        try {
            ProcessBuilder builder = new ProcessBuilder("su", "-c", cmd.toString());
            builder.redirectErrorStream(false);
            return builder.start();
        } catch (Throwable ignored) {
            // Fall through to a direct exec.
        }
        try {
            String[] argv = new String[args.length + 1];
            argv[0] = binary.getAbsolutePath();
            System.arraycopy(args, 0, argv, 1, args.length);
            ProcessBuilder builder = new ProcessBuilder(argv);
            builder.redirectErrorStream(false);
            return builder.start();
        } catch (Throwable ignored) {
            return null;
        }
    }



    /** The attached package via the same reflection seam LinkLua uses. */
    public static String targetPackage() {
        try {
            Method lua = Class.forName("org.vekendian.nexus.script.Script")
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
            Method method = Class.forName("org.vekendian.nexus.script.Script")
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
