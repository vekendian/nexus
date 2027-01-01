package org.vekendian.nexus.core;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.service.MainService;


/** Logging facade of the app (tag "AndroidService"): debug/info/warn/error helpers, log file flushing and stack trace text. */
public abstract class WriteHelper {

    static volatile boolean flag = false;

    static volatile BufferedWriter bufferedWriter;

    private static long lastFlushTime;

    static final Runnable RUNNABLE = new LogFlushTask();

    static String text = "/last_run.log";

    public static String text2 = "- none -";

    static StringBuilder stringBuilder = null;

    public static int getThrowable(Throwable tr) {
        return getS("Bad implementation", tr);
    }

    public static void runB() {
        LooperHelper.handleRunnable(new CloseTask());
    }

    public static void runC() {
        LooperHelper.handleRunnable(new LogCloseRequestTask());
    }

    public static int getD(String message) {
        return getE("AndroidService", message);
    }

    public static int getE(String tag, String message) {
        return LogcatChunkWriter.logDebug(tag, message);
    }

    public static int getF(String tag, String message, Throwable tr) {
        return LogcatChunkWriter.logDebug(tag, message, tr);
    }

    public static int getG(String message, Throwable tr) {
        return getF("AndroidService", message, tr);
    }

    /** Logs a long message in chunks of 1003 characters (logcat truncates longer lines). */
    public static int getSubstring(String message) {
        int length = message.length();
        int beginIndex = 0;
        while (beginIndex < length) {
            int chunkEnd = beginIndex + 1003;
            getD(message.substring(beginIndex, chunkEnd < length ? chunkEnd : length));
            beginIndex = chunkEnd;
        }
        return 0;
    }

    public static int getI(String message) {
        return getJ("AndroidService", message);
    }

    public static int getJ(String tag, String message) {
        return LogcatChunkWriter.logError(tag, message);
    }

    public static int getK(String tag, String message, Throwable tr) {
        return LogcatChunkWriter.logError(tag, message, tr);
    }

    public static int getL(String message, Throwable tr) {
        return getK("AndroidService", message, tr);
    }

    public static boolean isCurrentTimeMillis(boolean force) {
        if (bufferedWriter == null) {
            return false;
        }
        try {
            long now = System.currentTimeMillis();
            if (now - lastFlushTime > 5000 || force) {
                try {
                    bufferedWriter.flush();
                } catch (NullPointerException ignored) {
                    // the writer was closed concurrently
                }
                lastFlushTime = now;
                return true;
            }
        } catch (IOException e) {
            LogcatChunkWriter.logDebug("AndroidService", "Log write: I/O", e);
        }
        return false;
    }

    /** Stack trace of a throwable as text; empty for null and for network-unreachable (UnknownHostException) failures. */
    public static String getWrite(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th.printStackTrace(printWriter);
        } catch (OutOfMemoryError e) {
            printWriter.write("OutOfMemoryError 1\n");
            try {
                while (th != null) {
                    printWriter.write(th.toString());
                    printWriter.write("\n");
                    th = th.getCause();
                }
            } catch (OutOfMemoryError e2) {
                printWriter.write("OutOfMemoryError 2\n");
            }
        } catch (Throwable e) {
            printWriter.write("Exception on printStackTrace: " + e.getMessage());
        }
        printWriter.flush();
        String trace = stringWriter.toString();
        return trace == null ? "" : trace;
    }

    public static void handleStart(Process process, InputStream inputStream) {
        if (process == null) {
            return;
        }
        new DaemonErrStreamReaderThread("runLogOnProcessErrStream", inputStream, process).start();
    }

    public static int getP(String message) {
        return getQ("AndroidService", message);
    }

    public static int getQ(String tag, String message) {
        return LogcatChunkWriter.logWarn(tag, message);
    }

    public static int getR(String tag, String message, Throwable tr) {
        return LogcatChunkWriter.logWarn(tag, message, tr);
    }

    public static int getS(String message, Throwable tr) {
        return getR("AndroidService", message, tr);
    }

    /** Flushes and closes the log file writer and marks logging as closed. */
    static class CloseTask implements Runnable {
        CloseTask() {
        }

        @Override
        public void run() {
            WriteHelper.flag = true;
            if (WriteHelper.bufferedWriter == null) {
                return;
            }
            try {
                WriteHelper.bufferedWriter.flush();
                WriteHelper.bufferedWriter.close();
                WriteHelper.bufferedWriter = null;
            } catch (IOException e) {
                LogcatChunkWriter.logDebug("AndroidService", "Log close: I/O", e);
            }
        }
    }

    static class LogFlushTask implements Runnable {
        LogFlushTask() {
        }

        @Override
        public void run() {
            WriteHelper.isCurrentTimeMillis(true);
        }
    }

    static class LogCloseRequestTask implements Runnable {
        LogCloseRequestTask() {
        }

        @Override
        public void run() {
            WriteHelper.runB();
        }
    }

    static class DaemonErrStreamReaderThread extends DaemonThread {

        final InputStream inputStream2;

        final Process process2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        DaemonErrStreamReaderThread(String threadName, InputStream errorStream, Process process) {
            super(threadName);
            this.inputStream2 = errorStream;
            this.process2 = process;
        }

        /* JADX WARN: Code duplicated, block: B:109:0x013e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:110:0x0040 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:111:0x0088 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:113:0x0090 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:114:0x00cc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:116:0x004a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:117:0x00b4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:118:0x00a7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:119:0x00de A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:120:0x00d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:121:0x0132 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:123:0x009f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x0036 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:127:0x0019 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x0019 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, NumberFormatException -> 0x005b, IOException -> 0x014f, InterruptedException -> 0x0157, TryCatch #7 {NumberFormatException -> 0x005b, blocks: (B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060), top: B:98:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, NumberFormatException -> 0x005b, IOException -> 0x014f, InterruptedException -> 0x0157, TRY_LEAVE, TryCatch #7 {NumberFormatException -> 0x005b, blocks: (B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060), top: B:98:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0092 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:62:0x00e6 A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, IOException -> 0x014f, InterruptedException -> 0x0157, TryCatch #9 {NullPointerException -> 0x0028, blocks: (B:3:0x0005, B:4:0x0019, B:7:0x0021, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060, B:33:0x0068, B:86:0x0145, B:40:0x0075, B:41:0x0084, B:42:0x0088, B:46:0x0094, B:48:0x009f, B:51:0x00a8, B:53:0x00b4, B:56:0x00bc, B:57:0x00cc, B:59:0x00d4, B:60:0x00de, B:62:0x00e6, B:65:0x00f5, B:68:0x00fd, B:70:0x0105, B:72:0x010d, B:77:0x0124, B:79:0x012a, B:82:0x0134, B:83:0x013a, B:75:0x0115, B:76:0x011c, B:64:0x00ee, B:84:0x013e, B:12:0x002c), top: B:100:0x0005, inners: #10 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x00ee A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, IOException -> 0x014f, InterruptedException -> 0x0157, TryCatch #9 {NullPointerException -> 0x0028, blocks: (B:3:0x0005, B:4:0x0019, B:7:0x0021, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060, B:33:0x0068, B:86:0x0145, B:40:0x0075, B:41:0x0084, B:42:0x0088, B:46:0x0094, B:48:0x009f, B:51:0x00a8, B:53:0x00b4, B:56:0x00bc, B:57:0x00cc, B:59:0x00d4, B:60:0x00de, B:62:0x00e6, B:65:0x00f5, B:68:0x00fd, B:70:0x0105, B:72:0x010d, B:77:0x0124, B:79:0x012a, B:82:0x0134, B:83:0x013a, B:75:0x0115, B:76:0x011c, B:64:0x00ee, B:84:0x013e, B:12:0x002c), top: B:100:0x0005, inners: #10 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x00fd A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, IOException -> 0x014f, InterruptedException -> 0x0157, TRY_ENTER, TryCatch #9 {NullPointerException -> 0x0028, blocks: (B:3:0x0005, B:4:0x0019, B:7:0x0021, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060, B:33:0x0068, B:86:0x0145, B:40:0x0075, B:41:0x0084, B:42:0x0088, B:46:0x0094, B:48:0x009f, B:51:0x00a8, B:53:0x00b4, B:56:0x00bc, B:57:0x00cc, B:59:0x00d4, B:60:0x00de, B:62:0x00e6, B:65:0x00f5, B:68:0x00fd, B:70:0x0105, B:72:0x010d, B:77:0x0124, B:79:0x012a, B:82:0x0134, B:83:0x013a, B:75:0x0115, B:76:0x011c, B:64:0x00ee, B:84:0x013e, B:12:0x002c), top: B:100:0x0005, inners: #10 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0113 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:75:0x0115 A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, IOException -> 0x014f, InterruptedException -> 0x0157, TryCatch #9 {NullPointerException -> 0x0028, blocks: (B:3:0x0005, B:4:0x0019, B:7:0x0021, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060, B:33:0x0068, B:86:0x0145, B:40:0x0075, B:41:0x0084, B:42:0x0088, B:46:0x0094, B:48:0x009f, B:51:0x00a8, B:53:0x00b4, B:56:0x00bc, B:57:0x00cc, B:59:0x00d4, B:60:0x00de, B:62:0x00e6, B:65:0x00f5, B:68:0x00fd, B:70:0x0105, B:72:0x010d, B:77:0x0124, B:79:0x012a, B:82:0x0134, B:83:0x013a, B:75:0x0115, B:76:0x011c, B:64:0x00ee, B:84:0x013e, B:12:0x002c), top: B:100:0x0005, inners: #10 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x012a A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, IOException -> 0x014f, InterruptedException -> 0x0157, TryCatch #9 {NullPointerException -> 0x0028, blocks: (B:3:0x0005, B:4:0x0019, B:7:0x0021, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060, B:33:0x0068, B:86:0x0145, B:40:0x0075, B:41:0x0084, B:42:0x0088, B:46:0x0094, B:48:0x009f, B:51:0x00a8, B:53:0x00b4, B:56:0x00bc, B:57:0x00cc, B:59:0x00d4, B:60:0x00de, B:62:0x00e6, B:65:0x00f5, B:68:0x00fd, B:70:0x0105, B:72:0x010d, B:77:0x0124, B:79:0x012a, B:82:0x0134, B:83:0x013a, B:75:0x0115, B:76:0x011c, B:64:0x00ee, B:84:0x013e, B:12:0x002c), top: B:100:0x0005, inners: #10 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0134 A[Catch: NullPointerException -> 0x0028, IllegalArgumentException -> 0x0058, IOException -> 0x014f, InterruptedException -> 0x0157, TryCatch #9 {NullPointerException -> 0x0028, blocks: (B:3:0x0005, B:4:0x0019, B:7:0x0021, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:22:0x004b, B:24:0x0055, B:29:0x005d, B:31:0x0060, B:33:0x0068, B:86:0x0145, B:40:0x0075, B:41:0x0084, B:42:0x0088, B:46:0x0094, B:48:0x009f, B:51:0x00a8, B:53:0x00b4, B:56:0x00bc, B:57:0x00cc, B:59:0x00d4, B:60:0x00de, B:62:0x00e6, B:65:0x00f5, B:68:0x00fd, B:70:0x0105, B:72:0x010d, B:77:0x0124, B:79:0x012a, B:82:0x0134, B:83:0x013a, B:75:0x0115, B:76:0x011c, B:64:0x00ee, B:84:0x013e, B:12:0x002c), top: B:100:0x0005, inners: #10 }] */
        @Override
        public void run() {
    /* gg-shared-throwable */ Throwable e = null;
            String line;
            String trimmed;
            String failMessage;
            int nextKeyCount;
            int eventCode;
            StringBuilder debugLog;
            super.run();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.inputStream2), 512);
                int[] keyCodes = null;
                boolean z = false;
                int keyCount = 0;
                int errorCount = 0;
                while (!Thread.interrupted()) {
                    if (z) {
                        try {
                            this.process2.exitValue();
                            return;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            WriteHelper.getThrowable(e2);
                            z = false;
                            try {try {

                                line = bufferedReader.readLine();
    } catch (Throwable e9) {
        throw GgNoop.<RuntimeException>rethrow(e9);
    }
                                if (line != null) {
                                    trimmed = line.trim();
                                    if (trimmed.length() != 0) {
                                        if (trimmed.startsWith("KEY: ")) {
                                            try {
                                                int keyCode = Integer.parseInt(trimmed.substring(5));
                                                if (keyCodes == null) {
                                                    keyCodes = new int[512];
                                                }
                                                if (keyCount == keyCodes.length) {
                                                    keyCodes = Arrays.copyOf(keyCodes, keyCodes.length + 512);
                                                }
                                                nextKeyCount = keyCount + 1;
                                                try {
                                                    keyCodes[keyCount] = keyCode;
                                                    keyCount = nextKeyCount;
                                                }  catch (NumberFormatException e3) {
                                                    e = e3;
                                                    keyCount = nextKeyCount;
                                                    failMessage = "Failed parse: " + trimmed;
                                                    WriteHelper.getS(failMessage, e);
                                                } catch (IllegalArgumentException e3) {
                                                    e = e3;
                                                    keyCount = nextKeyCount;
                                                    WriteHelper.getThrowable(e);
                                                    errorCount++;
                                                    if (errorCount > 30) {
                                                        return;
                                                    }
                                                }
                                            } catch (NumberFormatException e3) {
                                                e = e3;
                                            }
                                        } else if (trimmed.startsWith("KEY_END")) {
                                            if (keyCodes != null) {
                                                Config.addHotKeyCodes(Arrays.copyOf(keyCodes, keyCount));
                                            }
                                            keyCodes = null;
                                            keyCount = 0;
                                        } else if (trimmed.startsWith("EVENT: ")) {
                                            try {
                                                eventCode = Integer.parseInt(trimmed.substring(7));
                                                if (MainService.instance != null) {
                                                    MainService.instance.handleD0(eventCode);
                                                }
                                            } catch (NumberFormatException e3) {
                                                e = e3;
                                                failMessage = "Failed parse: " + trimmed;
                                                WriteHelper.getS(failMessage, e);
                                            }
                                        } else if (trimmed.startsWith("BAD_KERNEL")) {
                                            LooperHelper.handleRunnable3(new WriteHelperMainServiceTask_2(this));
                                        } else {
                                            debugLog = WriteHelper.stringBuilder;
                                            if (trimmed.contains(" dbg: ")) {
                                                debugLog = new StringBuilder();
                                                WriteHelper.stringBuilder = debugLog;
                                            } else {
                                                debugLog = new StringBuilder();
                                                WriteHelper.stringBuilder = debugLog;
                                            }
                                            if (trimmed.contains(" dbg: ")) {
                                                if (debugLog == null) {
                                                    debugLog = new StringBuilder();
                                                    WriteHelper.stringBuilder = debugLog;
                                                }
                                                debugLog.append(trimmed);
                                                debugLog.append('\n');
                                            } else {
                                                if (debugLog == null) {
                                                    debugLog = new StringBuilder();
                                                    WriteHelper.stringBuilder = debugLog;
                                                }
                                                debugLog.append(trimmed);
                                                debugLog.append('\n');
                                            }
                                            if (!trimmed.contains("::searchDone:")) {
                                            }
                                            if (debugLog != null) {
                                                WriteHelper.text2 = debugLog.toString();
                                            }
                                            WriteHelper.stringBuilder = null;
                                        }
                                    }
                                } else {
                                    Thread.sleep(500L);
                                }
                            } catch (InterruptedException e3) {
                                return;
                            }
                        } catch (IllegalThreadStateException e2) {
                            z = false;try {

                            line = bufferedReader.readLine();
    } catch (Throwable e3) {
        throw GgNoop.<RuntimeException>rethrow(e3);
    }
                            if (line != null) {
                                trimmed = line.trim();
                                if (trimmed.length() != 0) {
                                    if (trimmed.startsWith("KEY: ")) {
                                        int keyCode = Integer.parseInt(trimmed.substring(5));
                                        if (keyCodes == null) {
                                            keyCodes = new int[512];
                                        }
                                        if (keyCount == keyCodes.length) {
                                            keyCodes = Arrays.copyOf(keyCodes, keyCodes.length + 512);
                                        }
                                        nextKeyCount = keyCount + 1;
                                        keyCodes[keyCount] = keyCode;
                                        keyCount = nextKeyCount;
                                    } else if (trimmed.startsWith("KEY_END")) {
                                        if (keyCodes != null) {
                                            Config.addHotKeyCodes(Arrays.copyOf(keyCodes, keyCount));
                                        }
                                        keyCodes = null;
                                        keyCount = 0;
                                    } else if (trimmed.startsWith("EVENT: ")) {
                                        eventCode = Integer.parseInt(trimmed.substring(7));
                                        if (MainService.instance != null) {
                                            MainService.instance.handleD0(eventCode);
                                        }
                                    } else if (trimmed.startsWith("BAD_KERNEL")) {
                                        LooperHelper.handleRunnable3(new WriteHelperMainServiceTask_2(this));
                                    } else {
                                        debugLog = WriteHelper.stringBuilder;
                                        if (trimmed.contains(" dbg: ")) {
                                            debugLog = new StringBuilder();
                                            WriteHelper.stringBuilder = debugLog;
                                        } else {
                                            debugLog = new StringBuilder();
                                            WriteHelper.stringBuilder = debugLog;
                                        }
                                        if (trimmed.contains(" dbg: ")) {
                                            if (debugLog == null) {
                                                debugLog = new StringBuilder();
                                                WriteHelper.stringBuilder = debugLog;
                                            }
                                            debugLog.append(trimmed);
                                            debugLog.append('\n');
                                        } else {
                                            if (debugLog == null) {
                                                debugLog = new StringBuilder();
                                                WriteHelper.stringBuilder = debugLog;
                                            }
                                            debugLog.append(trimmed);
                                            debugLog.append('\n');
                                        }
                                        if (!trimmed.contains("::searchDone:")) {
                                        }
                                        if (debugLog != null) {
                                            WriteHelper.text2 = debugLog.toString();
                                        }
                                        WriteHelper.stringBuilder = null;
                                    }
                                }
                            } else {try {

                                Thread.sleep(500L);
    } catch (Throwable e3) {
        throw GgNoop.<RuntimeException>rethrow(e3);
    }
                            }
                        }
                    }
                    try {
                        line = bufferedReader.readLine();
                        if (line != null) {
                            trimmed = line.trim();
                            if (trimmed.length() != 0) {
                                if (trimmed.startsWith("KEY: ")) {
                                    int keyCode = Integer.parseInt(trimmed.substring(5));
                                    if (keyCodes == null) {
                                        keyCodes = new int[512];
                                    }
                                    if (keyCount == keyCodes.length) {
                                        keyCodes = Arrays.copyOf(keyCodes, keyCodes.length + 512);
                                    }
                                    nextKeyCount = keyCount + 1;
                                    keyCodes[keyCount] = keyCode;
                                    keyCount = nextKeyCount;
                                } else if (trimmed.startsWith("KEY_END")) {
                                    if (keyCodes != null && keyCount > 0) {
                                        Config.addHotKeyCodes(Arrays.copyOf(keyCodes, keyCount));
                                    }
                                    keyCodes = null;
                                    keyCount = 0;
                                } else if (trimmed.startsWith("EVENT: ")) {
                                    eventCode = Integer.parseInt(trimmed.substring(7));
                                    if (MainService.instance != null) {
                                        MainService.instance.handleD0(eventCode);
                                    }
                                } else if (trimmed.startsWith("BAD_KERNEL")) {
                                    LooperHelper.handleRunnable3(new WriteHelperMainServiceTask_2(this));
                                } else {
                                    debugLog = WriteHelper.stringBuilder;
                                    if (trimmed.contains(" dbg: ") || trimmed.endsWith("Send code: 2")) {
                                        debugLog = new StringBuilder();
                                        WriteHelper.stringBuilder = debugLog;
                                    }
                                    if (trimmed.contains(" dbg: ") || trimmed.contains(" clocks: ") || trimmed.startsWith("MR[") || trimmed.contains("::searchDone:")) {
                                        if (debugLog == null) {
                                            debugLog = new StringBuilder();
                                            WriteHelper.stringBuilder = debugLog;
                                        }
                                        debugLog.append(trimmed);
                                        debugLog.append('\n');
                                    }
                                    if (!trimmed.contains("::searchDone:") || trimmed.endsWith("Send code: 3")) {
                                        if (debugLog != null) {
                                            WriteHelper.text2 = debugLog.toString();
                                        }
                                        WriteHelper.stringBuilder = null;
                                    }
                                }
                            }
                        } else {try {

                            Thread.sleep(500L);
    } catch (Throwable e2) {
        throw GgNoop.<RuntimeException>rethrow(e2);
    }
                        }
                    } catch (IOException e2) {
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                    }
                }
            } catch (NullPointerException e2) {
                WriteHelper.getS("runLogOnProcessErrStream failed", e2);
            }
        }

        /** Reports a "BAD_KERNEL" line from the daemon output to the main service (message 20) on the UI thread. */
        static class WriteHelperMainServiceTask_2 implements Runnable {

            final DaemonErrStreamReaderThread e1_d2;

            WriteHelperMainServiceTask_2(DaemonErrStreamReaderThread logReaderThread) {
                this.e1_d2 = logReaderThread;
            }

            @Override
            public void run() {
                MainService.instance.handleOk((byte) 0, 20, null);
            }
        }

    }

}
