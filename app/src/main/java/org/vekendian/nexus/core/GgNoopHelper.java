package org.vekendian.nexus.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;


import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;


public abstract class GgNoopHelper {

    public static String text = "";

    private static boolean flag = false;

    private static String text2 = "su";

    private static final String[] STRING_ARRAY;

    static volatile int intValue;

    private static final Object OBJECT;

    private static boolean flag2;
    private static int intValue2;
    private static boolean flag3;
    private static GgNoopCallback e2_c2;

    static {
        SharedPreferences preferences = Tools.getSharedPreferences2();
        text2 = preferences.getString("su", "su");
        flag = preferences.getBoolean("sh", false);
        STRING_ARRAY = new String[]{"/debug_ramdisk", "/sbin", "/su/bin", "/magisk/.core/bin", "/magisk/phh/bin", "/system/xbin", "/system/bin", "/system/sbin", "/vendor/bin", "/odm/bin"};
        intValue = 0;
        OBJECT = new Object();
        flag2 = false;
        intValue2 = 0;
        flag3 = false;
    }

    private static String getB() {
        return getReplace(new String[]{"/debug_ramdisk", "/vendor/bin", "/system/bin", "/bin", "/data/local", "/data/local/bin", "/system/sd/bin", "/system/bin/failsafe", "/system/bin/bstk", "/su/bin", "/magisk/.core/bin", "/magisk/phh/bin"});
    }

    private static String getReplace(String[] directories) {
        ArrayList entries = new ArrayList(directories.length * 3);
        for (String directory : directories) {
            entries.add(directory);
            if (directory.contains("/bin")) {
                entries.add(directory.replace("/bin", "/xbin"));
                entries.add(directory.replace("/bin", "/sbin"));
            }
        }
        return TextUtils.join(":", entries);
    }

    static void handleD(int result) {
        GgNoopCallback callback;
        synchronized (OBJECT) {
            try {
                intValue2 = result;
                flag2 = true;
                flag3 = false;
                callback = e2_c2;
                e2_c2 = null;
            } catch (Throwable e) {
                throw e;
            }
        }
        if (callback != null) {
            callback.handleA(result);
        }
    }

    private static String getAvailable(String label, InputStream inputStream) {
        byte[] buffer;
        int readCount;
        StringBuilder sb = new StringBuilder();
        sb.append(label);
        sb.append(": ");
        try {
            int available = inputStream.available();
            if (available > 0 && (readCount = inputStream.read((buffer = new byte[available]))) > 0) {
                sb.append(new String(Arrays.copyOf(buffer, readCount)));
            }
        } catch (IOException e) {
            sb.append(e.toString());
        }
        sb.append('\n');
        return sb.toString();
    }

    private static String[] getEntrySet(boolean suFirst) {
        StringBuilder sb;
        Map<String, String> environment = System.getenv();
        int size = environment.size();
        String path = environment.get("PATH");
        if (path == null) {
            size++;
        }
        String[] entries = new String[size];
        int index = 0;
        for (Map.Entry<String, String> entry : environment.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if ("PATH".equals(key)) {
                if (suFirst) {
                    sb = new StringBuilder();
                    sb.append(getM());
                    sb.append(':');
                    sb.append(getB());
                    sb.append(':');
                } else {
                    sb = new StringBuilder();
                    sb.append(value);
                    sb.append(':');
                    value = getB();
                }
                sb.append(value);
                value = sb.toString();
            }
            entries[index] = key + '=' + value;
            index++;
        }
        if (path == null) {
            entries[index] = "PATH=" + (suFirst ? getM() + ':' + getB() : getB());
        }
        return entries;
    }

    public static String getExitValue(Process process) {
        StringBuilder sb = new StringBuilder();
        if (process != null) {
            sb.append(getAvailable("stdout", process.getInputStream()));
            sb.append(getAvailable("stderr", process.getErrorStream()));
            sb.append("exit value: ");
            try {
                sb.append(process.exitValue());
            } catch (IllegalThreadStateException unused) {
                sb.append("already run");
            }
            sb.append('\n');
        } else {
            sb.append("process is null\n");
        }
        return sb.toString();
    }

    static String getH(String suCommand) {
        if (Config.inVirtualSpace) {
            return "sh";
        }
        return suCommand != null ? suCommand : text2;
    }

    /** Forget the cached root verdict so the next probe asks su again. */
    public static void resetProbe() {
        synchronized (OBJECT) {
            flag2 = false;
            flag3 = false;
            intValue2 = 0;
            e2_c2 = null;
            text = "";
        }
    }

    public static void handleStart(GgNoopCallback callback) {
        synchronized (OBJECT) {
            try {
                if (flag2) {
                    callback.handleA(intValue2);
                    return;
                }
                e2_c2 = callback;
                if (flag3) {
                    return;
                }
                flag3 = true;
                new LastRunThread(new GgNoopTask_2(), "RootProbe").start();
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    public static GgNoopHelper2 getRethrow(String suCommand) {try {

        return getMessage2("exec id", 20, suCommand);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    /** Diagnostic sink that does not depend on logcat being readable. */
    static void diag(String msg) {
        try {
            Context ctx = MainService.context;
            if (ctx == null) {
                ctx = Tools.getContext2();
            }
            if (ctx == null) {
                Log.e("GGRoot", "diag(no ctx): " + msg);
                return;
            }
            File file = new File(ctx.getFilesDir(), "gg-diag.log");
            FileOutputStream fos = new FileOutputStream(file, true);
            fos.write((System.currentTimeMillis() + " [" + android.os.Process.myPid() + "] " + msg + "\n").getBytes("UTF-8"));
            fos.flush();
            fos.close();
        } catch (Throwable e) {
            Log.e("GGRoot", "diag failed: " + msg, e);
        }
        Log.e("GGRoot", msg);
    }

    static int getDiag(String suCommand) {
        try {
            GgNoopHelper2 result = getRethrow(suCommand);
            text = "";
            diag("probe done: started=" + result.flag2 + " timedOut=" + result.flag + " Config.C=" + Config.inVirtualSpace + " Config.E=" + Config.vSpaceHostPackage + " out=[" + result.text + "]");
            if (!result.flag2) {
                WriteHelper.getD("root probe refused: no root shell could be started");
                return -1;
            }
            if (result.flag) {
                WriteHelper.getD("root probe unanswered: bound expired after 20s");
                return 0;
            }
            WriteHelper.getD("root probe: " + result.text);
            return result.text.contains("uid=0") ? 1 : 0;
        } catch (Throwable e) {
            diag("probe threw: " + e);
            WriteHelper.getL("Failed root probe", e);
            return 0;
        }
    }

    private static String getCanExecute() {
        for (String parent : STRING_ARRAY) {
            File file = new File(parent, "su");
            if (file.isFile() && file.canExecute()) {
                WriteHelper.getD("absolute su fallback selected: " + parent);
                return file.getAbsolutePath();
            }
        }
        WriteHelper.getD("no absolute su candidate usable; falling back to bare su");
        return "su";
    }

    private static String getM() {
        return getReplace(new String[]{"/debug_ramdisk", "/su/bin", "/magisk/.core/bin", "/magisk/phh/bin", "/system/xbin", "/system/sbin", "/system/bin/failsafe", "/system/bin/bstk", "/bin"});
    }

    public static String getN(String command, int timeoutSeconds) {
        String output = getRethrow2(command, timeoutSeconds, null);
        text = "";
        return output;
    }

    public static String getRethrow2(String command, int timeoutSeconds, String suCommand) {try {

        return getMessage2(command, timeoutSeconds, suCommand).text;
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private static GgNoopHelper2 getMessage2(String command, int timeout, String suCommand) throws InterruptedException {
        StringBuilder output = new StringBuilder();
        boolean timedOut = true;
        boolean[] started = {false};
        intValue = 0;
        FutureTask futureTask = new FutureTask(new GgNoopToolsCallable_2(command, suCommand, started, output));
        new LastRunThread(futureTask, "runCmd: " + command).start();
        try {
            futureTask.get(timeout, TimeUnit.SECONDS);
            timedOut = false;
        } catch (ExecutionException e) {
            WriteHelper.getL("cmd (" + command + ") expection", e);
            output.append("expection: ");
            output.append(e.getMessage());
            timedOut = false;
        } catch (TimeoutException e) {
            WriteHelper.getG("cmd (" + command + ") exit: timeout " + timeout, e);
            output.append("timeout: ");
            output.append(timeout);
            /* the original dex keeps z == true on the timeout path (goto_84 skips
               the "const/4 v2, 0x0" at goto_83), so the caller can tell a bound
               expiry apart from a real answer */
        }
        int pid = intValue;
        if (pid > 0) {
            try {
                WriteHelper.getD("Kill: " + pid);
                android.os.Process.killProcess(pid);
                WriteHelper.getD("Kill: ok");
            } catch (Throwable e) {
                WriteHelper.getG("Failed kill", e);
            }
        }
        intValue = 0;
        return new GgNoopHelper2(output.toString(), timedOut, started[0]);
    }

    public static Process getProcess(String command) {
        return getContains(command, null, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x015b A[LOOP:1: B:37:0x0159->B:38:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0177 A[LOOP:0: B:19:0x00bd->B:42:0x0177, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x017b A[EDGE_INSN: B:50:0x017b->B:43:0x017b BREAK  A[LOOP:0: B:19:0x00bd->B:42:0x0177], SYNTHETIC] */
    public static Process getContains(String command, String suCommand, boolean saveLog) {
        Throwable th = null;
        String runBinary;
        String status = null;
        StringBuilder sb = new StringBuilder();
        WriteHelper.getD("try: " + command);
        if (!command.contains("exec") && !command.contains("exit")) {
            throw new RuntimeException("You forgot exec or exit");
        }
        if (command.contains("/emulated/0")) {
            WriteHelper.getP("Possible bugged call to /emulated/0 from root: " + command);
        }
        sb.append("try: ");
        sb.append(command);
        sb.append('\n');
        String su = getH(suCommand);
        sb.append("su: ");
        sb.append(su);
        sb.append('\n');
        if (Config.inVirtualSpace || !flag) {
            runBinary = su;
        } else {
            command = "exec " + su + '\n' + command;
            runBinary = "sh";
        }
        String[] shellCommand = {runBinary};
        WriteHelper.getD("suCmd: '" + suCommand + "'; su: '" + su + "'; runBin: '" + runBinary + '\'');
        diag("suCmd: '" + suCommand + "'; su: '" + su + "'; runBin: '" + runBinary + "'; cmd: '" + command + "'");
        Process process = null;
        for (int i = 0; i < 2; i++) {
            if (i != 0) {
                if (i != 1) {try {

                    throw new IllegalAccessException();
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
                }
                try {
                    WriteHelper.getD("exec 1 start");
                    process = Tools.getProcess2("su".equals(runBinary) ? new String[]{getCanExecute()} : shellCommand, getEntrySet("su".equals(runBinary)));
                    status = "exec 1 end: " + process;
                } catch (Throwable e) {
                    th = e;
                    for (th = th; th != null; th = th.getCause()) {
                        sb.append(th.toString());
                        sb.append('\n');
                    }
                    sb.append('\n');
                    sb.append(getExitValue(process));
                }
                while (th != null) {
                    sb.append(th.toString());
                    sb.append('\n');
                }
                sb.append('\n');
                sb.append(getExitValue(process));
                if (process != null) {
                    break;
                }
            } else {
                WriteHelper.getD("exec 0 start");
                try {
                    process = Tools.getProcess(shellCommand);
                } catch (Throwable e) {
                    Log.e("GGRoot", "exec 0 failed", e);
                    throw e;
                }
                status = "exec 0 end: " + process;
            }
            WriteHelper.getD(status);
            DataOutputStream dataOutputStream = new DataOutputStream(process.getOutputStream());try {

            dataOutputStream.writeBytes(Tools.getReplace(command) + '\n');
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}try {

            dataOutputStream.flush();
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
            sb.append("process started: " + i + '\n');
            if (process != null) {
                break;
            }
        }
        WriteHelper.getD("tryRoot end");
        if (saveLog) {
            text = sb.toString();
        }
        return process;
    }

    static class GgNoopTask_2 implements Runnable {
        GgNoopTask_2() {
        }

        @Override
        public void run() {
            GgNoopHelper.handleD(GgNoopHelper.getDiag(null));
        }
    }

    /** Runs one shell command (through su when available), collects stdout and the exit code, then kills the process. */
    static class GgNoopToolsCallable_2 implements Callable {

        final String text;

        final String text2;

        final boolean[] zArr2;

        final StringBuilder stringBuilder;

        GgNoopToolsCallable_2(String command, String suCommand, boolean[] started, StringBuilder output) {
            this.text = command;
            this.text2 = suCommand;
            this.zArr2 = started;
            this.stringBuilder = output;
        }

        @Override
        public String call() throws IOException {
            WriteHelper.getD("cmd (" + text + ") start");
            String su = text2;
            // Identity comparison with the "" literal is intentional (kept from the original code).
            if (!Config.inVirtualSpace || su != "") {
                su = GgNoopHelper.getH(text2);
            }
            WriteHelper.getD("su (" + su + ") used");
            Process process = su == "" ? Tools.getProcess(new String[]{text}) : GgNoopHelper.getContains(text, su, true);
            if (process == null) {
                WriteHelper.getI("cmd fail: " + GgNoopHelper.text);
                return "cmd fail - got null";
            }
            zArr2[0] = true;
            int pid = Tools.applyAccessible(process);
            GgNoopHelper.intValue = pid;
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    WriteHelper.getD("cmd (" + text + ") out: " + line);
                    stringBuilder.append(line);
                    stringBuilder.append('\n');
                }
            } finally {
                reader.close();
            }
            try {
                ByteArrayOutputStream stderr = new ByteArrayOutputStream();
                byte[] chunk = new byte[4096];
                int length;
                while ((length = process.getErrorStream().read(chunk)) > 0) {
                    stderr.write(chunk, 0, length);
                }
                GgNoopHelper.diag("stderr of '" + text + "': [" + stderr.toString("UTF-8") + "]");
            } catch (Throwable e) {
                GgNoopHelper.diag("stderr read failed: " + e);
            }
            stringBuilder.append("exit code: ");
            try {
                stringBuilder.append(process.waitFor());
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
            WriteHelper.getD("cmd (" + text + ") exit: " + process.exitValue());
            if (pid > 0) {
                try {
                    WriteHelper.getD("Kill at end: " + pid);
                    android.os.Process.killProcess(pid);
                    WriteHelper.getD("Kill at end: ok");
                } catch (Throwable e) {
                    WriteHelper.getG("Failed kill at end", e);
                }
            }
            GgNoopHelper.intValue = 0;
            return null;
        }
    }

}
