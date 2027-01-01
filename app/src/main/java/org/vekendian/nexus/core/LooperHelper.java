package org.vekendian.nexus.core;

import android.os.Handler;
import android.os.Looper;
import android.os.HandlerThread;

/** Owns the app's loopers and handlers: 0 = UI thread, 1 = "Main" worker, 2 = "Log", 3 = "Write". */
public abstract class LooperHelper {

    private static final int UI = 0;

    private static final int MAIN_WORKER = 1;

    private static final int LOG = 2;

    private static final int WRITE = 3;

    private static final Looper[] LOOPERS;

    private static final Handler[] HANDLERS;

    static {
        LooperHelperThread_2 mainThread = new LooperHelperThread_2("Main");
        mainThread.start();
        LooperHelperThread_2 logThread = new LooperHelperThread_2("Log");
        logThread.start();
        LooperHelperThread_2 writeThread = new LooperHelperThread_2("Write");
        writeThread.start();
        Looper[] loopers = {Looper.getMainLooper(), mainThread.getLooper(), logThread.getLooper(), writeThread.getLooper()};
        Handler[] handlers = {new Handler(loopers[0]), new Handler(loopers[1]), new Handler(loopers[2]), new Handler(loopers[3])};
        LOOPERS = loopers;
        HANDLERS = handlers;
    }

    /** Quits every worker looper; the UI looper is left alone. */
    public static void runQuit() {
        for (int index = 0; index < LOOPERS.length; index++) {
            if (index == UI) {
                continue;
            }
            Looper looper = LOOPERS[index];
            try {
                looper.quitSafely();
            } catch (NoSuchMethodError unused) {
                looper.quit();
            }
        }
    }

    private static Handler getHandler(int index) {
        return HANDLERS[index];
    }

    public static Handler getHandler3() {
        return getHandler(MAIN_WORKER);
    }

    public static Handler getHandler4() {
        return getHandler(UI);
    }

    public static boolean isMainLooper() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /** Runs {@code runnable} inline when already on the target looper (unless {@code alwaysPost}), otherwise posts it. */
    private static void runOnLooper(int index, Runnable runnable, boolean alwaysPost) {
        Looper[] loopers = LOOPERS;
        if (loopers == null) {
            LogcatChunkWriter.logError("AndroidService", "Bad implementation", new NullPointerException("loopers"));
            return;
        }
        if (loopers[index] == null) {
            LogcatChunkWriter.logError("AndroidService", "Bad implementation", new NullPointerException("loopers[" + index + ']'));
            return;
        }
        if (Looper.myLooper() != loopers[index] || alwaysPost) {
            HANDLERS[index].post(runnable);
            return;
        }
        runnable.run();
    }

    public static void handleRunnable(Runnable runnable) {
        try {
            runOnLooper(LOG, runnable, false);
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "Bad implementation", e);
        }
    }

    public static void handleRunnable2(Runnable runnable) {
        runOnLooper(MAIN_WORKER, runnable, false);
    }

    public static void handleRunnable3(Runnable runnable) {
        runOnLooper(UI, runnable, false);
    }

    public static void handleRunnable4(Runnable runnable) {
        runOnLooper(WRITE, runnable, false);
    }

    static class LooperHelperThread_2 extends HandlerThread {
        public LooperHelperThread_2(String name) {
            super(name);
            LastRunFailedHelper.handleDefaultUncaughtException(this);
        }
    }

}
