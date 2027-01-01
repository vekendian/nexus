package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import android.os.Looper;
import android.widget.Toast;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.zip.GZIPOutputStream;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.config.ToastHelper;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.util.Tools;


/**
 * Crash handling: uncaught-exception handler that reports and stores crashes, native crash detection and the
 * "last run failed" dialogs (including known killer apps and their fixes) shown on the next start.
 */
public class LastRunFailedHelper implements Thread.UncaughtExceptionHandler {

    /** Separates message and trace in store_ex.txt. */
    private static final String STORE_SEPARATOR = "@#%~~%#@";

    private static volatile Throwable lastHandled = null;

    /** Set when the crash was a hardware-acceleration failure and the app should restart in software mode. */
    private static volatile boolean restartRequested = false;

    private final Thread.UncaughtExceptionHandler previousHandler;

    private LastRunFailedHelper(Thread.UncaughtExceptionHandler previousHandler) {
        this.previousHandler = previousHandler;
    }

    /** Shows "killed by {app}" for the known killer app at {@code appIndex} of {@link #getArray()}, with an optional fix. */
    private static void showKillerDialog(String details, int appIndex, DialogInterface.OnClickListener fixListener) {
        String[] killers = getArray();
        int nameIndex = appIndex * 2;
        WriteHelper.getP(killers[nameIndex] + " is reason of last fail");
        AlertDialog.Builder builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.last_run_failed)).setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.killed_by), killers[nameIndex]) + "\n\n" + details).setNeutralButton(DHelper.getF(R.string.more), new LastRunToolsClickListener_2(killers, appIndex)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null);
        if (fixListener != null) {
            builder.setPositiveButton(DHelper.getF(R.string.fix_it), fixListener);
        }
        KeyboardHelper.handleBuilder4(builder);
    }

    /** Checks for a native crash and shows the dialog for an exception stored by the previous run. */
    public static void runString() {
        checkNativeCrash();
        try {
            SharedPreferences prefs = Tools.getSharedPreferences2();
            if (prefs.contains("last_exception")) {
                showLastRunFailedDialog(prefs.getString("last_exception", "- unknown -"), prefs.getString("last_exception_trace", "- unknown -"), new LastRunCommitTask_2(prefs));
            }
        } catch (StackOverflowError e) {
            WriteHelper.getThrowable(e);
        }
        try {
            File storeFile = new File(Tools.getMkdirs2(), "store_ex.txt");
            if (!storeFile.exists()) {
                return;
            }
            try {
                BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(storeFile)));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line);
                    content.append('\n');
                }
                reader.close();
                String[] parts = content.toString().split(STORE_SEPARATOR, 2);
                showLastRunFailedDialog(parts[0], parts[1], new LastRunDeleteTask_2(storeFile));
            } catch (IOException e) {
                WriteHelper.getL("Failed load exception", e);
            }
        } catch (StackOverflowError e) {
            WriteHelper.getThrowable(e);
        }
    }

    /** Inspects client_crash.log left by the native crash spooler, reports a real native crash, then re-arms the spool file. */
    private static void checkNativeCrash() {
        String verdict = null;
        String line;
        File crashLog = new File(Tools.getMkdirs2(), "client_crash.log");
        if ((Config.ignoredPromptsMask & 64) == 0 && crashLog.exists() && crashLog.length() > 0) {
            try {
                StringBuilder content = new StringBuilder();
                boolean headerOk = false;
                try {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(crashLog)));
                    while (!Thread.interrupted() && (line = reader.readLine()) != null) {
                        if (!headerOk) {
                            String header = ExitHelper.getReplace();
                            if (line.contains(header) && !line.trim().equals(header)) {
                                headerOk = true;
                            }
                            WriteHelper.getP("Native crash check fail.");
                            break;
                        }
                        content.append(line);
                        content.append('\n');
                    }
                    reader.close();
                } catch (Throwable e) {
                    content.append(e.getMessage());
                    content.append('\n');
                    WriteHelper.getS("Native crash load fail.", e);
                }
                if (headerOk) {
                    String report = content.toString();
                    if (isFixIt(report)) {
                        WriteHelper.getP("Native crash detected: " + crashLog.length() + " bytes, known reason.");
                    } else if (report.contains(">>> " + Tools.getC0() + " <<<") && report.contains("backtrace:")) {
                        WriteHelper.getP("Native crash detected: " + crashLog.length() + " bytes.");
                        WriteHelper.getP("Native crash sended.");
                        handleI(report);
                    } else {
                        verdict = "Native crash not detected: " + crashLog.length() + " bytes spooled without a native backtrace, discarded.";
                    }
                    crashLog.delete();
                } else {
                    verdict = "Native crash not detected: " + crashLog.length() + " bytes spool failed the header check, discarded.";
                }
                WriteHelper.getD(verdict);
                crashLog.delete();
            } catch (Throwable e) {
                WriteHelper.getS("Native crash check file fail.", e);
            }
        }
        try {
            new File(Tools.getMkdirs2(), "client_exit").delete();
        } catch (Throwable e) {
            WriteHelper.getS("Native crash clear exit mark fail.", e);
        }
        try {
            crashLog.createNewFile();
        } catch (Throwable e) {
            WriteHelper.getS("Native crash create file fail.", e);
        }
    }

    /** Shows a dedicated dialog when the crash report points to a known cause; returns whether it did. */
    public static boolean isFixIt(String report) {
        String[] killers = getArray();
        if (report.contains(" Process  (") && report.contains(") has open file /")) {
            WriteHelper.getP("unmount is reason of last fail");
            KeyboardHelper.handleBuilder4(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.last_run_failed)).setMessage(DHelper.getF(R.string.unmount_kill) + "\n\n" + report).setPositiveButton(DHelper.getF(R.string.fix_it), new LastRunConfigListClickListener_2()).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            return true;
        }
        if (report.contains("CZAutoRunController")) {
            showKillerDialog(report, 3, new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25<70krz0wr0uxq0lq0skrhql{rv0jdphjxdugldq2"));
            return true;
        }
        if (report.contains(killers[8])) {
            showKillerDialog(report, 4, new LastRunOkClickListener_2(killers));
            return true;
        }
        if (!report.contains(killers[10])) {
            return false;
        }
        showKillerDialog(report, 5, null);
        return true;
    }

    /** Known apps that kill GameGuardian, as consecutive (display name, package name) pairs. */
    public static String[] getArray() {
        return new String[]{"XPrivacy", "biz.bokhorst.xprivacy", "Prevent Running", "me.piebridge.forcestopgb", "Brevent", "me.piebridge.brevent", "Security", "com.chaozhuo.permission.controller", "Whetstone", "com.miui.whetstone", "NeoSafe", "cn.nubia.security2"};
    }

    public static void runCurrentThread() {
        handleDefaultUncaughtException(Thread.currentThread());
    }

    /** Installs this handler as default handler and as handler of {@code thread}, chaining to the previous ones. */
    public static void handleDefaultUncaughtException(Thread thread) {
        Thread.UncaughtExceptionHandler defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (!(defaultHandler instanceof LastRunFailedHelper)) {
            Thread.setDefaultUncaughtExceptionHandler(new LastRunFailedHelper(defaultHandler));
        }
        Thread.UncaughtExceptionHandler threadHandler = thread.getUncaughtExceptionHandler();
        if (threadHandler instanceof LastRunFailedHelper) {
            return;
        }
        if (threadHandler == null) {
            threadHandler = thread.getThreadGroup();
        }
        thread.setUncaughtExceptionHandler(new LastRunFailedHelper(threadHandler));
    }

    /**
     * Builds and sends the report for {@code error}. When {@code fatal}, known causes (hardware acceleration,
     * suggestions, sound effects) are switched off for the next run, the crash and logcat are written to files and
     * the report is stored if it cannot be sent. Returns the message to show to the user.
     */
    public static String getConfigAcceleration(Thread thread, Throwable error, boolean fatal) {
        StringBuilder message;
        String cause;
        String userMessage = Tools.removeNewLinesChars("JJ#fudvkhg");
        String threadName = thread.getName();
        if (fatal) {
            WriteHelper.getL("Exception in thread " + threadName, error);
            WriteHelper.runC();
        }
        StringBuilder report = new StringBuilder();
        report.append("GG: ");
        float one = 1;
        report.append((110.5f * one) - 9.1f);
        report.append(" [");
        report.append((int) (((16577.3f * one) - 422.3f) + 0.5f));
        report.append("]\nAndroid: ");
        report.append(Build.VERSION.RELEASE);
        report.append("\nSDK: ");
        report.append(Build.VERSION.SDK_INT);
        report.append("\nvSpace: ");
        report.append(ServiceDialogHelper.getX2());
        report.append("\nThread: ");
        report.append(threadName);
        report.append('\n');
        String trace = WriteHelper.getWrite(error);
        boolean vSpaceStackOverflow = ((error instanceof StackOverflowError) || trace.contains("java.lang.StackOverflowError")) && trace.contains("com.lody.virtual.client.ipc.");
        report.append(trace);
        if (trace.contains("ActivityNotFoundException")) {
            Tools.handleTrim(MainActivityHelper.TEXT3, report);
        }
        report.append("\nHash: ");
        try {
            report.append(ManualInstallHelper.getCurrentTimeMillis());
        } catch (Throwable e) {
            report.append("???");
            WriteHelper.getL("dbg", e);
        }
        String reportText = report.toString();
        boolean hasContext = Tools.getContext2() != null;
        boolean renderingFailure = reportText.contains("EGL_") || reportText.contains("egl") || reportText.contains("HardwareRenderer");
        if (fatal && hasContext && renderingFailure && (Config.intValue2 & 2) != 0) {
            Config.getOption(R.id.config_acceleration).intValue6 = 0;
            Config.save();
            message = new StringBuilder();
            message.append(userMessage);
            cause = ". Hardware acceleration fail.";
        } else {
            if (fatal && renderingFailure && (Config.intValue2 & 2) == 0 && MainActivity.hardwareAccelerated) {
                String softwareHint = userMessage + ". Hardware acceleration fail. Try use 'GG (SW)' icon for start.";
                restartRequested = true;
                MainActivity.hardwareAccelerated = false;
                return softwareHint;
            }
            if (fatal && hasContext && reportText.contains("Suggestion") && (Config.intValue2 & 8) != 0) {
                Config.getOption(R.id.config_suggestions).intValue6 = 0;
                Config.save();
                message = new StringBuilder();
                message.append(userMessage);
                cause = ". Cause: suggestions.";
            } else {
                if (!fatal || !hasContext || !reportText.contains("playSoundEffect") || (Config.intValue2 & 32) == 0) {
                    try {
                        File crashFile = new File(Tools.getSubstring(), "crash.txt");
                        FileOutputStream crashStream = new FileOutputStream(crashFile, true);
                        MainActivity.writeLogcatHeader(crashStream, crashFile.getAbsolutePath(), "");
                        crashStream.write("".getBytes());
                        crashStream.write(reportText.getBytes());
                        crashStream.close();
                        userMessage = userMessage + "\nLog: " + crashFile.getAbsolutePath();
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed out crash to file", e);
                    }
                    try {
                        File logcatFile = new File(Tools.getSubstring(), "logcat.txt");
                        MainActivity.writeLogcatHeader(new FileOutputStream(logcatFile, true), logcatFile.getAbsolutePath(), "");
                        String[] logcatCommand = {"logcat", "-f", Tools.getReplace(logcatFile.getAbsolutePath()), "-d", "-v", "threadtime", "-b", "main", "-b", "system", "*:V"};
                        try {
                            if (!Tools.isBooleanValue(Tools.getProcess(logcatCommand), 15)) {
                                WriteHelper.getS("timeout fail 1: " + Arrays.toString(logcatCommand), new RuntimeException());
                            }
                        } catch (Exception e) {
                            WriteHelper.getS("exec", e);
                        }
                        userMessage = userMessage + "\nLogcat: " + logcatFile.getAbsolutePath();
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed out logcat to file", e);
                    }
                    try {
                        Config.getOption(R.id.record_logcat).intValue6 = (int) (((one * 16636.8f) - 481.8f) + 0.5f);
                        Config.save();
                        userMessage = userMessage + "\nNext run rec logcat: " + MainActivity.getLogcatFilePath();
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed enable logcat on next run", e);
                    }
                    try {
                        String[] killers = getArray();
                        if (fatal && reportText.contains(": " + killers[0])) {
                            throw new RuntimeException(killers[0] + " is cause");
                        }
                        if (vSpaceStackOverflow) {
                            WriteHelper.getD("VSpace StackOverflowError - log not sended");
                        } else if (!ToolsHelper19_2.isBooleanValue(reportText, true)) {
                            throw new RuntimeException("Failed sendLogBlocking");
                        }
                    } catch (Throwable e) {
                        WriteHelper.getS("Cannot send exception info", e);
                        if (fatal) {
                            handlePutString(reportText, threadName, WriteHelper.getWrite(error));
                        }
                    }
                    return userMessage;
                }
                Config.getOption(R.id.config_use_sound_effects).intValue6 = 0;
                Config.save();
                message = new StringBuilder();
                message.append(userMessage);
                cause = ". Cause: sound effects.";
            }
        }
        message.append(cause);
        return message.toString();
    }

    /** Sends a native crash report. */
    public static void handleI(String crashReport) {
        StringBuilder report = new StringBuilder();
        report.append("GG: ");
        float one = 1;
        report.append((112.3f * one) - 10.9f);
        report.append(" [");
        report.append((int) (((one * 16839.4f) - 684.4f) + 0.5f));
        report.append("]\nAndroid: ");
        report.append(Build.VERSION.RELEASE);
        report.append("\nSDK: ");
        report.append(Build.VERSION.SDK_INT);
        report.append("\nvSpace: ");
        report.append(ServiceDialogHelper.getX2());
        report.append('\n');
        report.append(crashReport);
        report.append("\nHash: ");
        report.append(ManualInstallHelper.getCurrentTimeMillis());
        ToolsHelper19_2.isBooleanValue(report.toString(), true);
    }

    /** Shows the dialog about the exception of the previous run; {@code onDone} clears the stored exception. */
    private static void showLastRunFailedDialog(String message, String trace, Runnable onDone) {
        AlertDialog.Builder builder;
        int negativeText;
        String[] killers = getArray();
        int killerIndex = -1;
        for (int index = 0; index < killers.length; index += 2) {
            if (message.contains(": " + killers[index])) {
                killerIndex = index;
                break;
            }
        }
        LastRunThankYouClickListener_2 listener = new LastRunThankYouClickListener_2(message, killers, killerIndex, onDone);
        if (killerIndex >= 0) {
            WriteHelper.getP(killers[killerIndex] + " is reason of last fail");
            builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.last_run_failed)).setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.killed_by), killers[killerIndex]) + "\n\n" + trace).setNeutralButton(DHelper.getF(R.string.more), listener);
            negativeText = R.string.ok;
        } else {
            builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.last_run_failed)).setMessage(DHelper.getF(R.string.unhandled_exception) + "\n\n" + message).setPositiveButton(DHelper.getF(R.string.yes), listener);
            negativeText = R.string.no;
        }
        KeyboardHelper.handleBuilder4(builder.setNegativeButton(DHelper.getF(negativeText), listener));
    }

    /** Shows {@code message} as a toast from a helper looper thread and keeps the crashing thread alive for 4 s. */
    private void showToastAndWait(String message) throws InterruptedException {
        try {
            new LastRunMakeTextThread_2(this, "showToast", message).start();
            Thread.sleep(4000L);
        } catch (Throwable unused) {
        }
    }

    /** Stores the report for the next start: in the shared preferences, or in store_ex.txt without a context. */
    public static void handlePutString(String report, String threadName, String trace) {
        if (Tools.getContext2() != null) {
            Tools.getSharedPreferences2().edit().putString("last_exception", report).putString("last_exception_trace", trace).commit();
            return;
        }
        try {
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(Tools.getMkdirs2(), "store_ex.txt"))));
            writer.write(report + STORE_SEPARATOR + trace);
            writer.close();
        } catch (IOException e) {
            WriteHelper.getL("Failed store exception", e);
        }
    }

    /** Stores the report of {@code error} without sending it. */
    public static void handleName(Thread thread, Throwable error) {
        String threadName = thread.getName();
        String trace = WriteHelper.getWrite(error);
        StringBuilder report = new StringBuilder();
        report.append("GG: ");
        float one = 1;
        report.append((107.9f * one) - 6.5f);
        report.append(" [");
        report.append((int) (((one * 16499.8f) - 344.8f) + 0.5f));
        report.append("]\nAndroid: ");
        report.append(Build.VERSION.RELEASE);
        report.append("\nSDK: ");
        report.append(Build.VERSION.SDK_INT);
        report.append("\nvSpace: ");
        report.append(ServiceDialogHelper.getX2());
        report.append("\nThread: ");
        report.append(threadName);
        report.append('\n');
        report.append(trace);
        report.append("\nHash: ");
        report.append(ManualInstallHelper.getCurrentTimeMillis());
        handlePutString(report.toString(), threadName, trace);
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        if (lastHandled != e) {
            lastHandled = e;
            if (!(e instanceof LastRunException)) {
                try {
                    showToastAndWait(getConfigAcceleration(t, e, true));
                } catch (Throwable failure) {
                    throw GgNoop.<RuntimeException>rethrow(failure);
                }
                if (restartRequested) {
                    MainActivity.restartApp();
                }
            }
        } else {
            WriteHelper.getD("uncaughtException already called for: " + e);
        }
        if (previousHandler != null) {
            previousHandler.uncaughtException(t, e);
        }
    }

    static class LastRunCommitTask_2 implements Runnable {

        final SharedPreferences sharedPreferences2;

        LastRunCommitTask_2(SharedPreferences sharedPreferences) {
            this.sharedPreferences2 = sharedPreferences;
        }

        @Override
        public void run() {
            this.sharedPreferences2.edit().remove("last_exception").commit();
        }
    }

    static class LastRunConfigListClickListener_2 implements DialogInterface.OnClickListener {
        LastRunConfigListClickListener_2() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            String filesDir;
            try {
                filesDir = Tools.getContext2().getFilesDir().getAbsolutePath();
            } catch (Throwable e) {
                WriteHelper.getS("Failed get files dir", e);
                filesDir = "error";
            }
            SettingsListAdapter.showTempPathConfig(filesDir);
        }
    }

    static class LastRunDeleteTask_2 implements Runnable {

        final File file2;

        LastRunDeleteTask_2(File file) {
            this.file2 = file;
        }

        @Override
        public void run() {
            this.file2.delete();
        }
    }

    static class LastRunMakeTextThread_2 extends Thread {

        final String text;

        final LastRunFailedHelper n0Var2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        LastRunMakeTextThread_2(LastRunFailedHelper helper, String name, String message) {
            super(name);
            this.n0Var2 = helper;
            this.text = message;
        }

        @Override
        public void run() {
            try {
                Looper.prepare();
                org.vekendian.nexus.modules.NexusToast.showText(ToastHelper.getToastContext(), this.text, 1);
                Looper.loop();
            } catch (Throwable unused) {
            }
        }
    }

    static class LastRunOkClickListener_2 implements DialogInterface.OnClickListener {

        final String[] strArr2;

        LastRunOkClickListener_2(String[] fixEntry) {
            this.strArr2 = fixEntry;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            try {
                GgNoopHelper.getN("exec setprop persist.sys.whetstone.level 0", 15);
                Tools.handleJ1(DHelper.getG(this.strArr2[8] + ": " + DHelper.getF(R.string.ok)));
            } catch (Throwable unused) {
                WriteHelper.getP("Failed fix " + this.strArr2[8]);
                Tools.handleJ1(DHelper.getG(this.strArr2[8] + ": " + DHelper.getF(R.string.patch_failed)));
            }
        }
    }

    static class LastRunThankYouClickListener_2 implements DialogInterface.OnClickListener {

        final String text;

        final String[] strArr2;

        final int intValue;

        final Runnable runnable2;

        LastRunThankYouClickListener_2(String reportId, String[] fixEntries, int entryIndex, Runnable onDone) {
            this.text = reportId;
            this.strArr2 = fixEntries;
            this.intValue = entryIndex;
            this.runnable2 = onDone;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which == -1) {
                ToolsHelper19_2.isC(this.text);
                Tools.handleH1(R.string.thank_you);
            }
            if (which == -3) {
                Tools.isFromParts(this.strArr2[this.intValue + 1]);
            }
            this.runnable2.run();
        }
    }

    static class LastRunToolsClickListener_2 implements DialogInterface.OnClickListener {

        final String[] strArr2;

        final int intValue;

        LastRunToolsClickListener_2(String[] fixEntries, int entryIndex) {
            this.strArr2 = fixEntries;
            this.intValue = entryIndex;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Tools.isFromParts(this.strArr2[(this.intValue * 2) + 1]);
        }
    }

    /** Sends logs / usage statistics (gzip + base64) to the GameGuardian server. */
    public static abstract class ToolsHelper19_2 {
        public static byte[] getEncode(byte[] data) throws IOException {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream(data.length);
            GZIPOutputStream gzip = new GZIPOutputStream(buffer);
            gzip.write(data);
            gzip.close();
            byte[] compressed = buffer.toByteArray();
            buffer.close();
            return Base64.encode(compressed, 0);
        }

        static boolean isInputStream(byte[] data) {
            try {
                URLConnection connection = new URL(Tools.removeNewLinesChars("kwws=22jdphjxdugldq1qhw2JJborjv2xvdjh1sks")).openConnection();
                connection.setDoOutput(true);
                OutputStream out = connection.getOutputStream();
                byte[] payload = getEncode(data);
                out.write(payload);
                out.close();
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                while (true) {
                    String line = reader.readLine();
                    if (line == null) {
                        boolean sent = "OK".equals(response.toString());
                        WriteHelper.getD("UsageStats compress from " + data.length + " to " + payload.length + ", sended: " + sent);
                        return sent;
                    }
                    response.append(line);
                }
            } catch (Exception e) {
                WriteHelper.getG("UsageStats send fail", e);
                return false;
            }
        }

        public static boolean isC(String log) {
            return isBooleanValue(log, false);
        }

        public static boolean isBooleanValue(String log, boolean wait) {
            if (Boolean.TRUE.equals(ServiceDialogHelper.boolean2)) {
                WriteHelper.getD("NLV - log not sended");
                return true;
            }
            if (!wait) {
                new DaemonThread(new ToolsHelperBytesTask_2(log), "sendLog").start();
                return true;
            }
            try {
                return ((Boolean) Executors.newSingleThreadExecutor().submit(new ToolsHelperBytesCallable_2(log)).get()).booleanValue();
            } catch (Throwable e) {
                WriteHelper.getS("sendLog", e);
                return false;
            }
        }

        static class ToolsHelperBytesCallable_2 implements Callable {

            final String text;

            ToolsHelperBytesCallable_2(String log) {
                this.text = log;
            }

            @Override
            public Boolean call() {
                return Boolean.valueOf(ToolsHelper19_2.isInputStream(this.text.getBytes()));
            }
        }

        static class ToolsHelperBytesTask_2 implements Runnable {

            final String text;

            ToolsHelperBytesTask_2(String log) {
                this.text = log;
            }

            @Override
            public void run() {
                synchronized (this) {
                    try {
                        ToolsHelper19_2.isInputStream(this.text.getBytes());
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
        }

    }

}
