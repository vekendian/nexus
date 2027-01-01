package org.vekendian.nexus.link;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Serialises agent runs and owns the only call into the patched
 * {@code android.ext.Script}.
 *
 * <p>Reflection, not a direct reference: {@code Script} lives in GameGuardian's
 * tree, which this package is compiled without. {@code luapatch} adds
 * {@code Script.lua(String)} and {@code Script.luaBusyLabel()} to that class;
 * everything below talks to them by name, and a build that lost the patch
 * fails here with NoSuchMethodException instead of linking against a method
 * that does not exist.
 *
 * <p>Three states, and they are the whole point of this class:
 * <ul>
 *   <li>nothing running: run;</li>
 *   <li>a user script running: refuse with {@code script}, because the user's
 *       work outranks an agent's;</li>
 *   <li>a previous agent run still alive: interrupt it, and if it will not die
 *       refuse with {@code stuck} rather than start a second Lua state.</li>
 * </ul>
 *
 * <p>A second Lua state is what this avoids. GameGuardian's globals, the
 * search results and the value cache are all process-wide singletons, so two
 * chunks running at once would interleave writes into the same tables.
 */
public final class LinkLua {

    private static final String SCRIPT = "org.vekendian.nexus.script.Script";
    private static final long JOIN_MS = 2000L;

    private static Method runMethod;
    private static Method labelMethod;

    /** The run exceeded its deadline and was interrupted (HTTP 504). */
    public static final class LinkTimeout extends RuntimeException {
        public final long timeoutMs;
        public LinkTimeout(long timeoutMs) {
            super("timeout after " + timeoutMs + " ms");
            this.timeoutMs = timeoutMs;
        }
    }

    /**
     * Guards the hand-off of {@link #worker} only.
     *
     * <p>Not the whole run: a run holds the Lua state for as long as the chunk
     * takes, and a second request has to be able to interrupt it while it is
     * still going. A synchronized run() would queue that second request behind
     * the very chunk it is supposed to replace, and the "stuck" answer could
     * never be produced.
     */
    private final Object gate = new Object();

    /** The worker currently running, or the last one to finish. */
    private volatile Thread worker;

    /** Declared by the patch; a missing one is a build error, not a runtime one. */
    private static synchronized Method method(String name, Class<?>... args)
            throws ReflectiveOperationException {
        if ("lua".equals(name)) {
            if (runMethod == null) {
                runMethod = Class.forName(SCRIPT).getMethod("lua", args);
            }
            return runMethod;
        }
        if ("luaFile".equals(name)) {
            // Not cached in a field of its own: one call per run, and the
            // reflective lookup is noise next to a script execution.
            return Class.forName(SCRIPT).getMethod("luaFile", args);
        }
        if (labelMethod == null) {
            labelMethod = Class.forName(SCRIPT).getMethod("luaBusyLabel");
        }
        return labelMethod;
    }

    /**
     * The label of the script blocking the link, or null when the link is free.
     *
     * <p>Null and empty are different answers and both matter: null means run,
     * empty means a script with no name is running and the agent still has to
     * ask the user.
     */
    public String busyLabel() {
        try {
            return (String) method("luaBusyLabel").invoke(null);
        } catch (Throwable t) {
            // No patch, no link. Refusing beats running into an unknown state.
            return "unknown";
        }
    }

    /** Run one chunk, or throw {@link LinkBusy}. */
    public String run(String source) throws LinkBusy {
        return runInternal(source, false, 0L, "");
    }

    /** Run with a deadline: 0 means no deadline (the v1 behaviour). */
    public String run(String source, long timeoutMs) throws LinkBusy {
        return runInternal(source, false, timeoutMs, "");
    }

    /** Run with a deadline and a caller request id for the activity log. */
    public String run(String source, long timeoutMs, String requestId)
            throws LinkBusy {
        return runInternal(source, false, timeoutMs, requestId);
    }

    /**
     * Run a script file already on this device, or throw {@link LinkBusy}.
     *
     * <p>The path never travels as source: the patched {@code Script.luaFile}
     * builds a real {@code Script(File)} -- the same object GG's Execute
     * dialog creates -- so compiled/binary chunks, files past the
     * {@code /v1/run} body cap, and scripts that read their own path
     * ({@code gg.getFile()}, relative requires) all behave exactly as they
     * do from the dialog.
     */
    public String runFile(String path) throws LinkBusy {
        return runInternal(path, true, 0L, "");
    }

    public String runFile(String path, long timeoutMs, String requestId)
            throws LinkBusy {
        return runInternal(path, true, timeoutMs, requestId);
    }

    private String runInternal(String source, boolean file,
                             long timeoutMs, String requestId) throws LinkBusy {
        String label = busyLabel();
        if (label != null) {
            // A refused run is activity too: the dialog should show the
            // attempt and what it was refused for, not just the runs that ran.
            LinkActivity.record(System.currentTimeMillis(), LinkActivity.BUSY,
                    file ? "run-file" : "run", requestId,
                    source, "", label.length() == 0
                            ? "script running" : "script running: " + label, 0L);
            throw new LinkBusy(LinkBusy.SCRIPT, label);
        }
        Worker work = new Worker(source, file, requestId);
        Thread next = new Thread(work, "nexus-link");
        next.setDaemon(true);
        Thread previous;
        synchronized (gate) {
            previous = worker;
            worker = next;
        }
        if (previous != null && previous.isAlive()) {
            previous.interrupt();
            joinFor(previous, JOIN_MS);
            if (previous.isAlive()) {
                // The old chunk still owns the Lua state, so the new one must
                // not start: leave the worker pointing at the one that is
                // running and let the agent ask the user.
                synchronized (gate) {
                    if (worker == next) {
                        worker = previous;
                    }
                }
                LinkActivity.record(System.currentTimeMillis(), LinkActivity.STUCK,
                        file ? "run-file" : "run", requestId,
                        source, "",
                        "previous run ignored its interrupt", 0L);
                throw new LinkBusy(LinkBusy.STUCK, "");
            }
        }
        next.start();
        if (timeoutMs > 0) {
            joinFor(next, timeoutMs);
            if (next.isAlive()) {
                next.interrupt();
                joinFor(next, 1000L);
                throw new LinkTimeout(timeoutMs);
            }
        } else {
            joinFor(next, 0L);
        }
        if (work.error != null) {
            throw rethrow(work.error);
        }
        return work.result == null ? "" : work.result;
    }

    /** join, keeping this thread's interrupt flag rather than swallowing it. */
    private static void joinFor(Thread thread, long millis) {
        try {
            thread.join(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Interrupt the currently running agent run (POST /v1/cancel, job
     * cancel). Never touches a user script — the worker gate only ever
     * holds agent threads. Returns false when nothing is running.
     */
    public boolean cancelCurrent() {
        Thread current = worker;
        if (current != null && current.isAlive()) {
            current.interrupt();
            return true;
        }
        return false;
    }

    /** Interrupt whatever is running, for {@code stop()} on the listener. */
    public void stop() {
        Thread current = worker;
        if (current != null && current.isAlive()) {
            current.interrupt();
        }
    }

    /**
     * The chunk's error, with the reflection wrapper peeled off.
     *
     * <p>An agent needs GameGuardian's message ("attempt to index a nil value"),
     * not "InvocationTargetException". The stack of the wrapper is kept because
     * it names this class, which is honest about where the call came from.
     */
    private static RuntimeException rethrow(Throwable error) {
        Throwable cause = error;
        if (cause instanceof InvocationTargetException && cause.getCause() != null) {
            cause = cause.getCause();
        }
        if (cause instanceof RuntimeException) {
            return (RuntimeException) cause;
        }
        RuntimeException out = new RuntimeException(String.valueOf(cause.getMessage()));
        out.setStackTrace(cause.getStackTrace());
        return out;
    }

    /** The unwrapped failure text, as {@link #rethrow} would surface it. */
    private static String messageOf(Throwable error) {
        Throwable cause = error;
        while (cause instanceof InvocationTargetException && cause.getCause() != null) {
            cause = cause.getCause();
        }
        String message = cause.getMessage();
        return message == null || message.length() == 0
                ? cause.getClass().getName() : message;
    }

    /**
     * True when the chain carries the interrupt: either the thread was
     * interrupted in a wait, or Script.lua() reported the agent run as
     * interrupted after forwarding it to the script thread.
     */
    private static boolean isInterrupted(Throwable error, String message) {
        for (Throwable cause = error; cause != null; cause = cause.getCause()) {
            if (cause instanceof InterruptedException) {
                return true;
            }
            if (cause.getCause() == cause) {
                break;
            }
        }
        return "agent run interrupted".equals(message);
    }

    /** One chunk, on its own thread so the HTTP handler can join it. */
    private static final class Worker implements Runnable {

        private final String source;
        private final boolean file;
        private final String requestId;
        String result;
        Throwable error;

        Worker(String source, boolean file, String requestId) {
            this.source = source;
            this.file = file;
            this.requestId = requestId == null ? "" : requestId;
        }

        public void run() {
            long started = System.currentTimeMillis();
            try {
                result = (String) method(file ? "luaFile" : "lua", String.class)
                        .invoke(null, source);
            } catch (Throwable t) {
                error = t;
            }
            long ms = System.currentTimeMillis() - started;
            // Recorded here, where every outcome is known exactly once --
            // success, Lua error, or an interrupt that reached the script
            // thread. The HTTP handler may already have gone away; the log
            // must not depend on it still being there.
            String kind = file ? "run-file" : "run";
            if (error == null) {
                LinkActivity.record(started, LinkActivity.OK, kind, requestId, source,
                        result == null ? "" : result, "", ms);
            } else {
                String message = messageOf(error);
                String status = isInterrupted(error, message)
                        ? LinkActivity.INTERRUPTED : LinkActivity.ERROR;
                LinkActivity.record(started, status, kind, requestId,
                        source, "", message, ms);
            }
        }
    }
}
