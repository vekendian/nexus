package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import org.vekendian.nexus.R;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Locale;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.AppOpsManager;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

import org.vekendian.nexus.entry.AnalyticsService;
import org.vekendian.nexus.entry.Instrumentation;
import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.FloatingWindowChecker;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.config.ToastHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.service.MainService4;
import org.vekendian.nexus.service.MainServiceHelper4;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.ui.base.FlagsThemeContext;
import org.vekendian.nexus.ui.base.HelperF;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.ui.listener.SaveClickListener;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper10;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper13;
import org.vekendian.nexus.util.ToolsHelper6;
import org.vekendian.nexus.util.ToolsHelper9;


public abstract class ServiceDialogHelper {

    public static volatile Boolean boolean2 = null;

    public static volatile boolean flag2 = false;

    public static volatile int intValue = 0;

    public static volatile boolean flag = false;

    static boolean isName() {
        Throwable th;
        boolean started;
        String serviceInfo = null;
        MainService4.flag = true;
        try {
            ComponentName serviceName = MainActivity.themedContext.startService(new Intent().setClassName(Tools.getC0(), AnalyticsService.class.getName()));
            started = serviceName != null;
            if (serviceName == null) {
                serviceInfo = null;
            } else {
                try {
                    serviceInfo = serviceName.toString() + ' ' + serviceName.toShortString();
                } catch (Throwable e) {
                    th = e;
                    WriteHelper.getL("Failed load Service", th);
                }
            }
            handleMyUid(10, serviceInfo);
        } catch (Throwable e) {
            th = e;
            started = false;
        }
        return started;
    }

    static void handleMyUid(int stage, String detail) {
        StringBuilder sb = new StringBuilder();
        sb.append("main ");
        sb.append(stage);
        sb.append(':');
        sb.append(Process.myUid());
        sb.append(": ");
        sb.append(ToolsHelper13.isFlag());
        sb.append(' ');
        sb.append(MainActivity.instance == null ? null : Boolean.valueOf(MainActivity.instance.installerMode));
        sb.append(' ');
        sb.append(ToolsHelper13.toolsHelper13);
        sb.append(' ');
        sb.append(MainService4.mainService4);
        sb.append(' ');
        sb.append(detail);
        WriteHelper.getD(sb.toString());
    }

    private static void runCreateNewFile() {
        try {
            File file = new File(Tools.getMkdirs2(), "client_exit");
            if (file.exists() || file.createNewFile()) {
                return;
            }
            LogcatChunkWriter.logDebug("AndroidService", "Failed mark client exit");
        } catch (Throwable e) {
            LogcatChunkWriter.logDebug("AndroidService", "Failed mark client exit: " + e);
        }
    }

    public static void runD() {
        MainActivity.instance.showStage(2);
        if (flag) {
            return;
        }
        flag = true;
        CollectDataToHelper.runStart();
        StringBuilder sb = new StringBuilder();
        sb.append("GG started: ");
        float f2 = 1;
        sb.append((108.9f * f2) - 7.5f);
        sb.append(" (");
        sb.append((int) (((f2 * 16916.8f) - 761.8f) + 0.5f));
        sb.append(") on ");
        sb.append(CollectDataToHelper.getMessage2());
        WriteHelper.getSubstring(sb.toString());
        new ToolsHelper10(false);
        new NumberNameHelper4(0L, 0L, 0);
        if (!MoreHelper.isFlag6()) {
            MainActivity.instance.checkPermissions();
            FloatingWindowChecker.checkOverlayAsync();
        }
        MainServiceHelper4.runC();
        ClickEditHelper.runE();
        new FixItHelper_2().runStart();
        runStart3();
        LastRunFailedHelper.runString();
        handleMyUid(5, null);
        runStart();
        runStart5();
        runStart2();
        runStart4();
        runWrongFloat();
        runSelinux();
        if (!MoreHelper.isFlag6()) {
            handleD(false);
        }
        SaveClickListener.runEndsWith();
        ToastHelper.ensureInitialized();
        SettingsListAdapter.applyLauncherIconMode(3);
    }

    private static String getExists() {
        File file = new File(Tools.getMkdirs2(), "FC.txt");
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bytes = new byte[41];
                int readCount = fileInputStream.read(bytes);
                String content = readCount > 0 ? new String(bytes, 0, readCount) : null;
                fileInputStream.close();
                return content;
            } catch (Throwable e) {
                fileInputStream.close();
                throw e;
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail get FC file", e);
            return null;
        }
    }

    static void runF() {
        if (isT()) {
            return;
        }
        boolean zQ = MoreHelper.isCommit();
        String fcRecord = getExists();
        boolean hadForceClose = SubstringHelper.isC(SubstringHelper.getIndexOf(fcRecord), SubstringHelper.getIndexOf2(fcRecord), getS(), getM());
        handleD(true);
        runExists();
        if (!hadForceClose || zQ) {
            return;
        }
        MoreHelper.handleCommit2(4, "");
    }

    static boolean isRunnable(Runnable runnable) {
        return isFixIt(false, runnable);
    }

    public static void runH() {
        if (intValue == 0) {
            return;
        }
        LooperHelper.handleRunnable3(new ServiceDialogToolsTask2_2());
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0026 -> B:16:0x0029). Please report as a decompilation issue!!! */
    static void showServiceDialog() {
        Context baseContext = null;
        Context context;
        try {
            int i = Config.contextSource;
            if (i == 2) {
                baseContext = MainActivity.instance.createPackageContext(MainActivity.instance.getPackageName(), 3);
            } else if (i != 3) {
                baseContext = i != 4 ? null : MainActivity.instance.getBaseContext();
            } else {
                baseContext = MainActivity.themedAppContext;
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        WriteHelper.getD("setContext: " + Config.contextSource + ' ' + baseContext);
        if (baseContext != null) {
            try {
                ((TabIndicatorHoloInflater) HelperF.getA(LayoutInflater.from(baseContext))).inflate(R.layout.service_dialog, (ViewGroup) null);
            } catch (Throwable e) {
                WriteHelper.getS("Failed use context: " + baseContext, e);
            }
        }
        context = baseContext;
        if (context != null) {
            Tools.handleContext(context);
            MainService.context = FlagsThemeContext.getContext2(context);
            runO();
            runD();
            return;
        }
        MainService4.flag2 = true;
        if (isName()) {
            return;
        }
        Tools.handleJ1(Tools.getN1(R.string.could_not_use) + ": " + DHelper.getF(R.string.service));
        MainActivity.instance.editContextSource();
    }

    static Runnable getRunnable(Context context, String message, long hideFlag, boolean z) {
        return new ServiceDialogOkTask_2(context, message, hideFlag);
    }

    public static void runK() {
        LooperHelper.handleRunnable3(new ServiceDialogConfigTask_2());
    }

    static void runL() {
        MainActivity.instance.showStage(1);
        ManualInstallHelper.runStart();
    }

    static void runM() {
        DefaultMarkHelper_2.runCancel();
    }

    private static boolean isName2() {
        boolean stopped = false;
        try {
            Context appContext = Tools.getContext2();
            if (appContext != null) {
                stopped = appContext.stopService(new Intent().setClassName(Tools.getC0(), AnalyticsService.class.getName()));
                handleMyUid(100, " " + stopped);
            } else {
                handleMyUid(101, "");
            }
        } catch (Throwable e) {
            WriteHelper.getL("Failed unload Service", e);
        }
        return stopped;
    }

    static void runO() {
        if (Config.contextSource == 1) {
            return;
        }
        if ((Config.intValue2 & 256) != 0) {
            isName();
        } else {
            isName2();
        }
    }

    private static void handleBytes(File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(SubstringHelper.getB(getS(), getM()).getBytes());
                fileOutputStream.close();
            } catch (Throwable e) {
                fileOutputStream.close();
                throw e;
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail set FC file", e);
        }
    }

    static void runExists() {
        if (isT()) {
            return;
        }
        File file = new File(Tools.getMkdirs2(), "FC.txt");
        if (file.exists()) {
            return;
        }
        handleBytes(file);
    }

    public static void runStart() {
        new DaemonThread(new ServiceDialogFrontTextTask_2(), "checkAutoTranslation").start();
    }

    private static void runStart2() {
        new DaemonThread(new ServiceDialogKillersFoundTask_2(), "checkBadApps").start();
    }

    private static void handleD(boolean clear) {
        isFixIt(clear, null);
    }

    private static boolean isFixIt(boolean clear, Runnable runnable) {
        boolean shown = false;
        if (isT()) {
            return false;
        }
        File file = new File(Tools.getMkdirs2(), "FC.txt");
        if (clear) {
            file.delete();
            return false;
        }
        String fcRecord = getExists();
        if (SubstringHelper.isC(SubstringHelper.getIndexOf(fcRecord), SubstringHelper.getIndexOf2(fcRecord), getS(), getM())) {
            shown = true;
            boolean[] fixChosen = new boolean[1];
            AlertDialog dialog = KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.force_close_)).setPositiveButton(DHelper.getF(R.string.fix_it), new ServiceDialogConfigPreventClickListener_2(fixChosen, runnable)).setNegativeButton(DHelper.getF(R.string.skip), getOnClickListener(64L)).setNeutralButton(DHelper.getF(R.string.help), new ServiceDialogHelpForceClickListener_2()).create();
            if (runnable != null) {
                KeyboardHelper.handleOnDismissListener(dialog, new ServiceDialogDismissListener2_2(fixChosen, runnable));
            }
            KeyboardHelper.getAlertDialog(dialog);
        }
        file.delete();
        handleBytes(file);
        return shown;
    }

    static void handleConfigContextSource(byte action) {
        File file = new File(Tools.getMkdirs2(), "instr.check");
        int buildNumber = (int) (((1 * 16258.4f) - 103.4f) + 0.5f);
        if (action == 0) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(Integer.toString(buildNumber).getBytes());
                    fileOutputStream.close();
                    return;
                } catch (Throwable e) {
                    fileOutputStream.close();
                    throw e;
                }
            } catch (Throwable e) {
                WriteHelper.getL("Fail set instr file", e);
                return;
            }
        }
        if (action == 1) {
            if (!file.exists()) {
                WriteHelper.getI("No instr file: " + file);
            }
        } else {
            if (!file.exists()) {
                return;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bytes = new byte[12];
                    int readCount = fileInputStream.read(bytes);
                    if ((readCount > 0 ? Integer.parseInt(new String(bytes, 0, readCount)) : 0) == buildNumber && Config.contextSource == 0) {
                        Config.getOption(R.id.config_context_source).intValue6 = 1;
                        Config.save();
                    }
                    fileInputStream.close();
                } catch (Throwable e) {
                    fileInputStream.close();
                    throw e;
                }
            } catch (Throwable e) {
                WriteHelper.getL("Fail get instr file", e);
            }
        }
        file.delete();
    }

    private static void runWrongFloat() {
        if ((Config.ignoredPromptsMask & 128) != 0) {
            return;
        }
        try {
            String formatted = Tools.getConfigNumberLocale("%e", Float.valueOf(1.2E34f));
            if (formatted.indexOf(101) == -1 && formatted.indexOf(69) == -1 && formatted.indexOf(1077) == -1 && formatted.indexOf(1045) == -1) {
                LooperHelper.handleRunnable3(getRunnable(MainActivity.themedContext, Tools.getConfigNumberLocale(DHelper.getF(R.string.wrong_float_), Float.toString(1.2E34f), formatted), 128L, false));
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private static void runStart3() {
        // nexus_no_update_check: a newer official version is not installable
        // without losing Nexus, so keep the update flag false and never start
        // the background check thread.
        boolean2 = Boolean.FALSE;
    }

    static void runNeedAllowBackground() {
        if (Tools.isE1("com.chaozhuo.permission.controller") && (Config.ignoredPromptsMask & 4) == 0) {
            LooperHelper.handleRunnable3(getRunnable(MainActivity.themedContext, DHelper.getF(R.string.need_allow_background) + "\n\n" + Tools.removeNewLinesChars("kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25<70krz0wr0uxq0lq0skrhql{rv0jdphjxdugldq2"), 4L, true));
        }
    }

    private static void runStart4() {
        new DaemonThread(new ServiceDialogNeedRandomTask_2(), "checkRandomName").start();
    }

    private static void runSelinux() {
        File file = new File(Tools.getMkdirs2(), "sel.txt");
        try {
            if (enforcing()) {
                /* The policy of the device is enforced.  The mode "work with
                   SELinux" can not inject into a target of a privileged
                   application in that case: the daemon has to copy its helper
                   library into the directory of the target inside the system
                   partition, the partition is read only and the policy of
                   the root manager does not allow to create a directory
                   there.  The daemon answers that with the error 107 and the
                   app shows "this process does not support the speed hack".

                   The mode "work without SELinux" is the one that works on
                   such a device - the daemon turns the enforcement off while
                   it runs.  It is also the mode the daemon of the original
                   application uses there.  Switch to it instead of asking
                   the same question again, the question would only lead to
                   the same failure. */
                if (file.exists()) {
                    file.delete();
                }
                if (Config.getOption(R.id.selinux).intValue6 == 1) {
                    WriteHelper.getD("the policy is enforced: work without SELinux");
                    Config.getOption(R.id.selinux).intValue6 = 0;
                    Config.save();
                    MainActivity.restartApp();
                }
                return;
            }
            if (file.exists()) {
                if ((Config.intValue & 4) != 0) {
                    file.delete();
                } else {
                    handleD(true);
                    KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.last_run_failed)).setItems(new String[]{DHelper.getF(R.string.work_with_selinux), DHelper.getF(R.string.skip)}, new ServiceDialogSelinuxClickListener_2(file)).create());
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    /* the state of the enforcement of the policy on the device: the daemon
       needs the permission to read the memory of a target and to run a
       library inside of it, that is only possible while the enforcement is
       off or while the target is not protected by the policy */
    private static boolean enforcing() {
        /* the file of the kernel is read first, it is cheap and it does not
           need a root shell */
        try {
            FileInputStream fileInputStream = new FileInputStream("/sys/fs/selinux/enforce");
            byte[] buffer = new byte[8];
            int readCount = fileInputStream.read(buffer);
            fileInputStream.close();
            if (readCount > 0) {
                return buffer[0] == '1';
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            /* the root shell of the app runs the command, the app itself
               may not read the file of the kernel */
            String output = GgNoopHelper.getN("exec getenforce", 5);
            if (output != null && output.toLowerCase(Locale.US).contains("enforcing")) {
                return true;
            }
            if (output != null && output.toLowerCase(Locale.US).contains("permissive")) {
                return false;
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        return false;
    }

    private static void runStart5() {
        new DaemonThread(new ServiceDialogBluestacksTask_2(), "checkSlowEmulator").start();
    }

    private static long getM() {
        try {
            PackageInfo packageInfo = Tools.getToolsA0(Tools.getC0(), 0);
            if (packageInfo != null) {
                return packageInfo.lastUpdateTime;
            }
            return -1L;
        } catch (Throwable e) {
            WriteHelper.getL("Fail get package info", e);
            return -1L;
        }
    }

    public static void runMyPid() {
        runCreateNewFile();
        isName2();
        LogcatChunkWriter.logDebug("AndroidService", "Main: die");
        try {
            System.exit(0);
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 14");
        try {
            Runtime.getRuntime().halt(0);
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 15");
        try {
            Process.killProcess(Process.myPid());
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 16");
        try {
            GgNoopHelper.getN("exec kill " + Process.myPid(), 45);
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 17");
        throw new LastRunException("Failed exit from the app normally");
    }

    public static void runDelete() {
        WriteHelper.getD("Main: exit");
        boolean needWait = true;
        flag2 = true;
        try {
            if (MainService.instance != null) {
                MainService.instance.handleAddSuppressed(true);
                MainService.instance.runA0();
            }
        } catch (Throwable e) {
            WriteHelper.getS("Exception on exit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 1");
        new File(Tools.getMkdirs2(), "sel.txt").delete();
        handleD(true);
        LogcatChunkWriter.logDebug("AndroidService", "exit: 2");
        try {
            WriteHelper.runB();
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 3");
        boolean hasMainService = MainService4.mainService4 != null;
        ServiceDialogRemoveCallbacksTask_2 exitTask = new ServiceDialogRemoveCallbacksTask_2();
        LogcatChunkWriter.logDebug("AndroidService", "wait 1: " + hasMainService);
        if (hasMainService) {
            MainService4.runnable2 = exitTask;
            MainService4.mainService4.runName();
        }
        if (!isName2() && !hasMainService) {
            needWait = false;
        }
        LogcatChunkWriter.logDebug("AndroidService", "wait 2: " + needWait);
        if (!needWait) {
            runCreateNewFile2();
            return;
        }
        if (MainService4.runnable2 == null) {
            MainService4.runnable2 = exitTask;
        }
        LooperHelper.getHandler4().postDelayed(exitTask, 3000L);
    }

    static void runCreateNewFile2() {
        runCreateNewFile();
        try {
            runH();
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 4");
        try {
            LooperHelper.runQuit();
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 5");
        try {
            ToolsHelper13.runFinish();
        } catch (Throwable e) {
            LogcatChunkWriter.logError("AndroidService", "OnExit", e);
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 6");
        File file = new File(Tools.getFile(), "skipFinalization");
        LogcatChunkWriter.logDebug("AndroidService", "exit: 7");
        if (!file.exists()) {
            LogcatChunkWriter.logDebug("AndroidService", "exit: 8");
            try {
                file.createNewFile();
            } catch (Throwable e) {
                LogcatChunkWriter.logError("AndroidService", "OnExit", e);
            }
            LogcatChunkWriter.logDebug("AndroidService", "exit: 9");
            try {
                System.runFinalization();
            } catch (Throwable e) {
                LogcatChunkWriter.logError("AndroidService", "OnExit", e);
            }
            LogcatChunkWriter.logDebug("AndroidService", "exit: 10");
            try {
                file.delete();
            } catch (Throwable e) {
                LogcatChunkWriter.logError("AndroidService", "OnExit", e);
            }
        }
        LogcatChunkWriter.logDebug("AndroidService", "exit: 11");
        if (!Config.vSpaceReal) {
            try {
                GgNoopHelper.getN("exec am force-stop " + Tools.getC0(), 45);
            } catch (Throwable e) {
                LogcatChunkWriter.logError("AndroidService", "OnExit", e);
            }
            LogcatChunkWriter.logDebug("AndroidService", "exit: 12");
            try {
                GgNoopHelper.getN("exec am kill " + Tools.getC0(), 45);
            } catch (Throwable e) {
                LogcatChunkWriter.logError("AndroidService", "OnExit", e);
            }
            LogcatChunkWriter.logDebug("AndroidService", "exit: 13");
        }
        runMyPid();
    }

    public static void handleContext(Context context) {
        handleContext2(context, null);
    }

    public static void handleContext2(Context context, Runnable runnable) {
        LooperHelper.handleRunnable3(new ServiceDialogOkTask2_2(context, runnable));
    }

    private static int getS() {
        return (int) (((1 * 17371.5f) - 1216.5f) + 0.5f);
    }

    private static boolean isT() {
        return ((Config.ignoredPromptsMask & 64) == 0 && (Config.intValue2 & 8192) == 0) ? false : true;
    }

    static ComponentName getName2() {
        try {
            return new ComponentName(Tools.getC0(), Instrumentation.class.getName());
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    static String getConfiguration() {
/* gg-shared-throwable */ Throwable th = null;
        int height = 0;
        int screenWidth;
        int width = 0;
        try {
            Resources resources = Tools.getContext2().getResources();
            Configuration configuration = resources.getConfiguration();
            try {
                screenWidth = configuration.screenWidthDp;
                try {
                    height = configuration.screenHeightDp;
                    width = screenWidth;
                } catch (Throwable e) {
                    th = e;
                    try {
                        WriteHelper.getThrowable(e);
                        width = screenWidth;
                        height = 0;
                    } catch (Throwable e2) {
                        th = e2;
                        width = screenWidth;
                        height = 0;
                        WriteHelper.getThrowable(e);
                        return "" + width + 'x' + height;
                    }
                }
            } catch (Throwable e) {
                th = e;
                screenWidth = 0;
            }
            try {
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                if (width == 0 && displayMetrics != null) {
                    float density = displayMetrics.density;
                    if (density != 0.0f) {
                        width = (int) (displayMetrics.widthPixels / density);
                    }
                }
                if (height == 0 && displayMetrics != null) {
                    float density = displayMetrics.density;
                    if (density != 0.0f) {
                        height = (int) (displayMetrics.heightPixels / density);
                    }
                }
            } catch (Throwable e) {
                th = e;
                WriteHelper.getThrowable(th);
            }
        } catch (Throwable e) {
            th = e;
        }
        return "" + width + 'x' + height;
    }

    static DialogInterface.OnClickListener getOnClickListener(long hideFlag) {
        return new ServiceDialogConfigClickListener_2(hideFlag);
    }

    public static String getX2() {
        if (Config.inVirtualSpace) {
            return Config.vSpaceHostPackage;
        }
        if (!Config.vSpaceReal) {
            return GgNoopHelper.getH(null);
        }
        return GgNoopHelper.getH(null) + "@" + Config.vSpaceHostPackage;
    }

    public static boolean isY() {
        return isNeedRootMode(null, null);
    }

    public static boolean isNeedRootMode(Context context, DialogInterface.OnDismissListener dismissListener) {
        if (!Config.inVirtualSpace) {
            return true;
        }
        if (context == null) {
            context = Tools.getContext2();
        }
        AlertDialog dialog = KeyboardHelper.getBuilder2(context).setMessage(DHelper.getF(R.string.need_root_mode)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create();
        if (dismissListener != null) {
            KeyboardHelper.handleOnDismissListener(dialog, dismissListener);
        }
        KeyboardHelper.getAlertDialog(dialog);
        return false;
    }

    static class ServiceDialogBluestacksTask_2 implements Runnable {
        ServiceDialogBluestacksTask_2() {
        }

        @Override
        public void run() {
            String emulatorName;
            if ((Config.ignoredPromptsMask & 32) != 0) {
                return;
            }
            String[] bluestacksPaths = {"/system/priv-app/com.bluestacks.settings", "/system/priv-app/com.bluestacks.settings/com.bluestacks.settings.apk", "/system/priv-app/com.bluestacks.bstfolder", "/system/priv-app/com.bluestacks.bstfolder/com.bluestacks.bstfolder.apk", "/system/priv-app/com.bluestacks.BstCommandProcessor", "/system/priv-app/com.bluestacks.BstCommandProcessor/com.bluestacks.BstCommandProcessor.apk", "/boot/android/android/system/priv-app/com.bluestacks.settings", "/boot/android/android/system/priv-app/com.bluestacks.settings/com.bluestacks.settings.apk", "/boot/android/android/system/priv-app/com.bluestacks.bstfolder", "/boot/android/android/system/priv-app/com.bluestacks.bstfolder/com.bluestacks.bstfolder.apk", "/boot/android/android/system/priv-app/com.bluestacks.BstCommandProcessor", "/boot/android/android/system/priv-app/com.bluestacks.BstCommandProcessor/com.bluestacks.BstCommandProcessor.apk", "/storage/emulated/0/Android/data/com.bluestacks.settings", "/storage/emulated/0/Android/data/com.bluestacks.home", "/mnt/runtime/write/emulated/0/Android/data/com.bluestacks.settings", "/mnt/runtime/write/emulated/0/Android/data/com.bluestacks.home", "/mnt/runtime/read/emulated/0/Android/data/com.bluestacks.settings", "/mnt/runtime/read/emulated/0/Android/data/com.bluestacks.home", "/mnt/runtime/default/emulated/0/Android/data/com.bluestacks.settings", "/mnt/runtime/default/emulated/0/Android/data/com.bluestacks.home", "/data/.bluestacks.prop", "/data/misc/profiles/cur/0/com.bluestacks.settings", "/data/misc/profiles/cur/0/com.bluestacks.BstCommandProcessor", "/data/misc/profiles/cur/0/com.bluestacks.appmart", "/data/misc/profiles/cur/0/com.bluestacks.bstfolder", "/data/misc/profiles/cur/0/com.bluestacks.home", "/data/misc/profiles/cur/0/com.bluestacks.filemanager", "/data/misc/profiles/cur/0/com.bluestacks.appguidance", "/data/misc/profiles/ref/com.bluestacks.settings", "/data/misc/profiles/ref/com.bluestacks.BstCommandProcessor", "/data/misc/profiles/ref/com.bluestacks.appmart", "/data/misc/profiles/ref/com.bluestacks.bstfolder", "/data/misc/profiles/ref/com.bluestacks.home", "/data/misc/profiles/ref/com.bluestacks.filemanager", "/data/misc/profiles/ref/com.bluestacks.appguidance", "/data/media/0/Android/data/com.bluestacks.settings", "/data/media/0/Android/data/com.bluestacks.home", "/data/data/com.bluestacks.settings", "/data/data/com.bluestacks.BstCommandProcessor", "/data/data/com.bluestacks.appmart", "/data/data/com.bluestacks.bstfolder", "/data/data/com.bluestacks.home", "/data/data/com.bluestacks.filemanager", "/data/data/com.bluestacks.appguidance", "/data/downloads/com.bluestacks.appmart", "/data/downloads/com.bluestacks.home", "/data/downloads/com.bluestacks.filemanager", "/data/app-lib/com.bluestacks.settings", "/data/app-lib/com.bluestacks.BstCommandProcessor", "/data/app-lib/com.bluestacks.appmart", "/data/app-lib/com.bluestacks.bstfolder", "/data/app-lib/com.bluestacks.home", "/data/app-lib/com.bluestacks.filemanager", "/data/user_de/0/com.bluestacks.settings", "/data/user_de/0/com.bluestacks.BstCommandProcessor", "/data/user_de/0/com.bluestacks.appmart", "/data/user_de/0/com.bluestacks.bstfolder", "/data/user_de/0/com.bluestacks.home", "/data/user_de/0/com.bluestacks.filemanager", "/data/user_de/0/com.bluestacks.appguidance", "/data/dalvik-cache/x86/system@priv-app@com.bluestacks.BstCommandProcessor@com.bluestacks.BstCommandProcessor.apk@classes.dex", "/data/dalvik-cache/x86/system@priv-app@com.bluestacks.bstfolder@com.bluestacks.bstfolder.apk@classes.dex", "/data/dalvik-cache/x86/data@downloads@com.bluestacks.appmart@com.bluestacks.appmart.apk@classes.dex", "/data/dalvik-cache/x86/data@downloads@com.bluestacks.filemanager@com.bluestacks.filemanager.apk@classes.dex", "/data/dalvik-cache/x86/data@downloads@com.bluestacks.home@com.bluestacks.home.apk@classes.dex", "/data/dalvik-cache/x86/system@priv-app@com.bluestacks.settings@com.bluestacks.settings.apk@classes.dex", "/data/dalvik-cache/x86_64/system@priv-app@com.bluestacks.BstCommandProcessor@com.bluestacks.BstCommandProcessor.apk@classes.dex", "/data/dalvik-cache/x86_64/system@priv-app@com.bluestacks.bstfolder@com.bluestacks.bstfolder.apk@classes.dex", "/data/dalvik-cache/x86_64/data@downloads@com.bluestacks.appmart@com.bluestacks.appmart.apk@classes.dex", "/data/dalvik-cache/x86_64/data@downloads@com.bluestacks.filemanager@com.bluestacks.filemanager.apk@classes.dex", "/data/dalvik-cache/x86_64/data@downloads@com.bluestacks.home@com.bluestacks.home.apk@classes.dex", "/data/dalvik-cache/x86_64/system@priv-app@com.bluestacks.settings@com.bluestacks.settings.apk@classes.dex", "/system/lib64/libbstfolder_jni.so", "/system/lib64/egl/libGLES_bst.so", "/system/lib64/hw/gralloc.bst.so", "/system/lib/libbstfolder_jni.so", "/system/lib/egl/libGLES_bst.so", "/system/lib/hw/gralloc.bst.so", "/system/bin/bstsvcmgrtest", "/system/bin/bstshutdown_core", "/system/bin/bstfolderd", "/system/bin/bstfolder_ctl", "/system/bin/bstime", "/system/bin/bstsyncfs", "/system/bin/bstshutdown", "/system/xbin/bstk", "/storage/emulated/0/.bstshutdown_sync", "/mnt/runtime/write/emulated/0/.bstshutdown_sync", "/mnt/runtime/read/emulated/0/.bstshutdown_sync", "/mnt/runtime/default/emulated/0/.bstshutdown_sync", "/data/media/0/.bstshutdown_sync", "/data/downloads/.bstABI2Apps", "/sys/devices/virtual/bstsensor", "/sys/devices/virtual/misc/bst_ime", "/sys/devices/virtual/misc/bst_gps", "/sys/devices/virtual/misc/bstpgaipc", "/sys/class/bstsensor", "/sys/class/misc/bst_ime", "/sys/class/misc/bst_gps", "/sys/class/misc/bstpgaipc", "/sys/bus/pci/drivers/bstsensor", "/sys/bus/pci/drivers/bstvideo", "/sys/bus/pci/drivers/bstaudio", "/sys/bus/pci/drivers/bstcamera", "/sys/bus/pci/drivers/bstinput", "/sys/bus/pci/drivers/bstpgaipc", "/sys/module/bstsensor", "/sys/module/bstvideo", "/sys/module/bstaudio", "/sys/module/bstcamera", "/sys/module/videobuf_core/holders/bstcamera", "/sys/module/bstinput", "/sys/module/bstpgaipc", "/proc/irq/16/bstcamera", "/proc/irq/17/bstaudio", "/proc/irq/18/bstinput", "/proc/irq/22/bstpgaipc", "/proc/irq/23/bstsensor", "/proc/bstid", "/proc/asound/bstaudio", "/proc/bstfolder_exports", "/boot/android/android/system/lib64/egl/libGLES_bst.so", "/boot/android/android/system/lib64/hw/gralloc.bst.so", "/boot/android/android/system/lib/egl/libGLES_bst.so", "/boot/android/android/system/lib/hw/gralloc.bst.so", "/boot/android/android/system/bin/bstsvcmgrtest", "/boot/android/android/system/bin/bstshutdown_core", "/boot/android/android/system/bin/bstfolderd", "/boot/android/android/system/bin/bstfolder_ctl", "/boot/android/android/system/bin/bstime", "/boot/android/android/system/bin/bstsyncfs", "/boot/android/android/system/bin/bstshutdown", "/boot/android/android/system/xbin/bstk", "/boot/bstsetup.env", "/boot/bstmods", "/dev/bstpgaipc", "/dev/bst_gps", "/dev/bst_ime", "/dev/bstgyro", "/dev/bstorie", "/dev/bstmegn", "/dev/bstacce", "/dev/socket/bstfolderd"};
            int i = 0;
            while (true) {
                if (i >= 143) {
                    emulatorName = null;
                    break;
                } else {
                    if (new File(bluestacksPaths[i]).exists()) {
                        emulatorName = DHelper.getF(R.string.bluestacks);
                        break;
                    }
                    i++;
                }
            }
            if (emulatorName == null) {
                return;
            }
            LooperHelper.getHandler4().postDelayed(ServiceDialogHelper.getRunnable(null, Tools.getConfigNumberLocale(Tools.getN1(R.string.slow_emulator), emulatorName) + DHelper.getF(R.string.fast_emulators), 32L, true), 30000L);
        }
    }

    /** "Skip" button of a startup warning: stores its hide flag in Config.longValue so the warning is not shown again. */
    static class ServiceDialogConfigClickListener_2 implements DialogInterface.OnClickListener {

        final long longValue;

        ServiceDialogConfigClickListener_2(long skipFlag) {
            this.longValue = skipFlag;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Config.ignoredPromptsMask |= this.longValue;
            Config.save();
        }
    }

    /** Runs the completion callback when the force-close warning is dismissed without choosing "Fix it". */
    static class ServiceDialogDismissListener2_2 implements DialogInterface.OnDismissListener {

        final boolean[] zArr2;

        final Runnable runnable2;

        ServiceDialogDismissListener2_2(boolean[] handled, Runnable onDone) {
            this.zArr2 = handled;
            this.runnable2 = onDone;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            if (this.zArr2[0]) {
                return;
            }
            this.runnable2.run();
        }
    }

    /** "Help" button of the force-close warning: opens the help topic about force closes. */
    static class ServiceDialogHelpForceClickListener_2 implements DialogInterface.OnClickListener {
        ServiceDialogHelpForceClickListener_2() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SettingsListAdapter.showHelpTopic(R.string.help_force_close_title);
        }
    }

    /** Background check: warns about installed apps known to break GameGuardian (XPrivacy, Brevent and other background blockers). */
    static class ServiceDialogKillersFoundTask_2 implements Runnable {
        ServiceDialogKillersFoundTask_2() {
        }

        @Override
        public void run() {
            if ((Config.ignoredPromptsMask & 8) != 0) {
                return;
            }
            StringBuilder killersList = new StringBuilder();
            String[] knownKillers = LastRunFailedHelper.getArray();
            for (int i = 2; i < knownKillers.length; i += 2) {
                String appName = knownKillers[i];
                int packageIndex = i + 1;
                if (Tools.isE1(knownKillers[packageIndex])) {
                    killersList.append('\n');
                    killersList.append(appName);
                    killersList.append(" (");
                    killersList.append(knownKillers[packageIndex]);
                    killersList.append(')');
                }
            }
            if (killersList.length() == 0) {
                return;
            }
            killersList.append('\n');
            LooperHelper.handleRunnable3(ServiceDialogHelper.getRunnable(MainActivity.themedContext, Tools.getConfigNumberLocale(DHelper.getF(R.string.killers_found), killersList.toString()), 8L, false));
        }
    }

    /** Background check (virtual space only): advises installing GameGuardian under a random package name. */
    static class ServiceDialogNeedRandomTask_2 implements Runnable {
        ServiceDialogNeedRandomTask_2() {
        }

        @Override
        public void run() {
            if ((Config.ignoredPromptsMask & 16) == 0 && Config.vSpaceReal && ManualInstallHelper.isExists()) {
                LooperHelper.handleRunnable3(ServiceDialogHelper.getRunnable(MainActivity.themedContext, DHelper.getF(R.string.need_random_name), 16L, false));
            }
        }
    }

    /** Shows a startup warning with "OK" and a "Skip" button that hides it permanently. */
    static class ServiceDialogOkTask_2 implements Runnable {

        final Context context2;

        final String text;

        final long longValue;

        ServiceDialogOkTask_2(Context context, String message, long skipFlag) {
            this.context2 = context;
            this.text = message;
            this.longValue = skipFlag;
        }

        @Override
        public void run() {
            try {
                Context dialogContext = this.context2;
                if (dialogContext == null) {
                    dialogContext = Tools.getContext2();
                }
                AlertDialog warningDialog = KeyboardHelper.getBuilder2(dialogContext).setMessage(this.text).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).setNeutralButton(DHelper.getF(R.string.skip), ServiceDialogHelper.getOnClickListener(this.longValue)).create();
                KeyboardHelper.getAlertDialog(warningDialog);
                Tools.getFindViewBy(warningDialog);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
    }

    /** Final step of the app exit, run when the services stopped or after the 3 s wait. */
    static class ServiceDialogRemoveCallbacksTask_2 implements Runnable {
        ServiceDialogRemoveCallbacksTask_2() {
        }

        @Override
        public void run() {
            LogcatChunkWriter.logDebug("AndroidService", "wait 4");
            LooperHelper.getHandler4().removeCallbacks(this);
            ServiceDialogHelper.runCreateNewFile2();
        }
    }

    /** Answer to the "last run failed" SELinux question: optionally switches to the work-with-SELinux mode and restarts. */
    static class ServiceDialogSelinuxClickListener_2 implements DialogInterface.OnClickListener {

        final File file2;

        ServiceDialogSelinuxClickListener_2(File file) {
            this.file2 = file;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.file2.delete();
            if (which != 0) {
                return;
            }
            Config.getOption(R.id.selinux).intValue6 = 1;
            Config.save();
            MainActivity.restartApp();
        }
    }

    /** Restarts the app: schedules the launcher activity through AlarmManager 1 s ahead and kills the process. */
    static class ServiceDialogToolsTask2_2 implements Runnable {
        ServiceDialogToolsTask2_2() {
        }

        @Override
        public void run() {
            try {
                Context context = Tools.getContext2();
                ComponentName instrumentationName = ServiceDialogHelper.getName2();
                LogcatChunkWriter.logDebug("AndroidService", "Restart: true " + Config.contextSource + ' ' + instrumentationName);
                if (!Config.vSpaceReal && Config.contextSource == 0 && instrumentationName != null && context.startInstrumentation(instrumentationName, null, MainActivity.createLaunchStateBundle())) {
                    LogcatChunkWriter.logDebug("AndroidService", "Restart 1");
                }
                LogcatChunkWriter.logDebug("AndroidService", "Restart 2");
                String pkg = Tools.getC0();
                String cls = MainActivity.getLaunchActivityClassName();
                Tools.handlePackageName(200, new ComponentName(pkg, cls), 1);
                Intent launchIntent = Tools.getLaunchIntentFor(context, pkg, cls);
                WriteHelper.getD("Restart: " + launchIntent);
                // RTC_WAKEUP alarm with a FLAG_CANCEL_CURRENT pending intent.
                ((AlarmManager) context.getSystemService("alarm")).set(1, System.currentTimeMillis() + 1000, PendingIntent.getActivity(context, 123456, launchIntent, 268435456));
                ServiceDialogHelper.runMyPid();
            } catch (Throwable e) {
                throw new RuntimeException("Failed restart", e);
            }
        }
    }

    /** Install-mode chooser and help dialogs shown before a manual install. */
    static abstract class DefaultMarkHelper_2 {

        /** The theme's colorAccent, or a fixed blue when it is not a color. */
        private static int getAccentColor(AlertDialog dialog) {
            try {
                TypedValue typedValue = new TypedValue();
                if (!dialog.getContext().getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true)) {
                    return -7686920;
                }
                int valueType = typedValue.type;
                if (valueType < TypedValue.TYPE_FIRST_COLOR_INT || valueType > TypedValue.TYPE_LAST_COLOR_INT) {
                    return -7686920;
                }
                return typedValue.data;
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                return -7686920;
            }
        }

        static void runFinish() {
            MainActivity mainActivity = MainActivity.instance;
            if (mainActivity != null) {
                mainActivity.finish();
            }
            ServiceDialogHelper.runMyPid();
        }

        /** Shows the install-mode help; OK or cancel return to the chooser. */
        static void runInstallMode() {
            AlertDialog dialog = KeyboardHelper.getBuilder2(MainActivity.themedContext).setTitle(DHelper.getF(R.string.install_mode)).setMessage(buildInstallHelpText()).setPositiveButton(R.string.ok, new DefaultMarkClickListener3_2()).create();
            styleDialog(dialog);
            dialog.setOnCancelListener(new DefaultMarkCancelListener2_2());
            KeyboardHelper.getAlertDialog(dialog);
        }

        private static CharSequence buildInstallHelpText() {
            SpannableStringBuilder text = new SpannableStringBuilder();
            text.append((CharSequence) DHelper.getF(R.string.install_help_intro)).append((CharSequence) "\n\n");
            text.append((CharSequence) DHelper.getF(R.string.install_help_choose)).append((CharSequence) "\n\n");
            String[] options = {DHelper.getF(R.string.default_mark), DHelper.getF(R.string.for32), DHelper.getF(R.string.for64)};
            int indent = Math.max(1, (int) (MainActivity.themedContext.getResources().getDisplayMetrics().density * 12.0f));
            for (int index = 0; index < 3; index++) {
                if (index > 0) {
                    text.append('\n');
                }
                int start = text.length();
                text.append((CharSequence) "• ").append((CharSequence) options[index]);
                text.setSpan(new LeadingMarginSpan.Standard(0, indent), start, text.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            return text;
        }

        /** Shows the install-mode chooser (default / for 32-bit / for 64-bit). */
        static void runCancel() {
            AlertDialog dialog = KeyboardHelper.getBuilder2(MainActivity.themedContext).setTitle(DHelper.getF(R.string.install_mode)).setSingleChoiceItems(new String[]{DHelper.getF(R.string.default_mark), DHelper.getF(R.string.for32), DHelper.getF(R.string.for64)}, -1, new DefaultMarkDismissClickListener_2()).setNegativeButton(R.string.cancel, new DefaultMarkClickListener2_2()).setNeutralButton(R.string.more, new DefaultMarkClickListener_2()).setCancelable(true).create();
            styleDialog(dialog);
            dialog.setOnCancelListener(new DefaultMarkCancelListener_2());
            KeyboardHelper.handlePostDelayed2(dialog, new DefaultMarkTask_2(), new DefaultMarkFinishTask_2());
        }

        private static void styleDialog(AlertDialog dialog) {
            try {
                ListView listView = dialog.getListView();
                if (listView != null) {
                    StateListDrawable selector = new StateListDrawable();
                    selector.addState(new int[]{android.R.attr.state_pressed}, new ColorDrawable(872415231));
                    selector.addState(new int[]{android.R.attr.state_focused}, new ColorDrawable(587202559));
                    listView.setSelector(selector);
                    listView.setDivider(new ColorDrawable(587202559));
                    listView.setDividerHeight(Math.max(1, (int) listView.getResources().getDisplayMetrics().density));
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            KeyboardHelper.handleOnShowListener(dialog, new DefaultMarkShowListener_2(dialog));
        }

        /** Makes the dialog buttons bold and accent-colored. */
        static void handleButton(AlertDialog dialog) {
            try {
                int color = getAccentColor(dialog);
                int[] buttonIds = {DialogInterface.BUTTON_POSITIVE, DialogInterface.BUTTON_NEGATIVE, DialogInterface.BUTTON_NEUTRAL};
                for (int index = 0; index < 3; index++) {
                    Button button = dialog.getButton(buttonIds[index]);
                    if (button != null) {
                        button.setTextColor(color);
                        button.setTypeface(button.getTypeface(), Typeface.BOLD);
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }

        static class DefaultMarkCancelListener_2 implements DialogInterface.OnCancelListener {
            DefaultMarkCancelListener_2() {
            }

            @Override
            public void onCancel(DialogInterface dialog) {
                DefaultMarkHelper_2.runFinish();
            }
        }

        static class DefaultMarkCancelListener2_2 implements DialogInterface.OnCancelListener {
            DefaultMarkCancelListener2_2() {
            }

            @Override
            public void onCancel(DialogInterface dialog) {
                DefaultMarkHelper_2.runCancel();
            }
        }

        static class DefaultMarkClickListener_2 implements DialogInterface.OnClickListener {
            DefaultMarkClickListener_2() {
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                DefaultMarkHelper_2.runInstallMode();
            }
        }

        static class DefaultMarkClickListener2_2 implements DialogInterface.OnClickListener {
            DefaultMarkClickListener2_2() {
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                DefaultMarkHelper_2.runFinish();
            }
        }

        static class DefaultMarkClickListener3_2 implements DialogInterface.OnClickListener {
            DefaultMarkClickListener3_2() {
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                DefaultMarkHelper_2.runCancel();
            }
        }

        static class DefaultMarkDismissClickListener_2 implements DialogInterface.OnClickListener {
            DefaultMarkDismissClickListener_2() {
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                // which: 0 default, 1 for 32-bit, 2 for 64-bit; "default" keeps the current mode.
                if (which == 1) {
                    ManualInstallHelper.byteValue = 1;
                } else if (which == 2) {
                    ManualInstallHelper.byteValue = 2;
                }
                if (dialog instanceof AlertDialog) {
                    ((AlertDialog) dialog).dismiss();
                }
            }
        }

        static class DefaultMarkFinishTask_2 implements Runnable {
            DefaultMarkFinishTask_2() {
            }

            @Override
            public void run() {
                ManualInstallHelper.handleDiag("install-mode-unavailable");
                MainActivity mainActivity = MainActivity.instance;
                if (mainActivity != null) {
                    mainActivity.finish();
                }
                ServiceDialogHelper.runMyPid();
            }
        }

        static class DefaultMarkShowListener_2 implements DialogInterface.OnShowListener {

            final AlertDialog alertDialog2;

            DefaultMarkShowListener_2(AlertDialog alertDialog) {
                this.alertDialog2 = alertDialog;
            }

            @Override
            public void onShow(DialogInterface dialog) {
                DefaultMarkHelper_2.handleButton(this.alertDialog2);
            }
        }

        static class DefaultMarkTask_2 implements Runnable {
            DefaultMarkTask_2() {
            }

            @Override
            public void run() {
                MainActivity.instance.showStage(1);
                ManualInstallHelper.runStart();
            }
        }

    }

    public static class FixItHelper_2 {

        final Context context = MainActivity.instance;

        private StringBuilder stringBuilder = new StringBuilder();

        private int intValue = -1;

        private Map map2;

        public FixItHelper_2() {
            HashMap permissionOps = new HashMap();
            this.map2 = permissionOps;
            permissionOps.put("android.permission.SYSTEM_ALERT_WINDOW", 24);
        }

        private int getA() {
            return 134217728;
        }

        private int getApplicationInfo2(int op) {
            try {
                ApplicationInfo applicationInfo = this.context.getApplicationInfo();
                AppOpsManager appOpsManager = (AppOpsManager) this.context.getSystemService("appops");
                Class parameterTypes = Integer.TYPE;
                return ((Integer) AppOpsManager.class.getMethod("checkOp", parameterTypes, parameterTypes, String.class).invoke(appOpsManager, Integer.valueOf(op), Integer.valueOf(applicationInfo.uid), applicationInfo.packageName)).intValue();
            } catch (Throwable e) {
                WriteHelper.getG("MIUI-checkOp(" + op + ") failed", e);
                this.stringBuilder.append("\nMIUI-checkOp(" + op + ") failed:\n");
                this.stringBuilder.append(WriteHelper.getWrite(e));
                return -1;
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x006c  */
        private boolean isIntValue(String permission) {
            this.stringBuilder.append("\nMIUI-checkPermission ");
            this.stringBuilder.append(permission);
            this.stringBuilder.append(" - ");
            Integer op = (Integer) this.map2.get(permission);
            boolean granted = true;
            if (op == null) {
                this.stringBuilder.append("unknown - ");
            } else if (op.intValue() == 24 && this.intValue == 5) {
                int overlayFlag = getA();
                if ((this.context.getApplicationInfo().flags & overlayFlag) != overlayFlag) {
                    granted = false;
                }
            } else {
                try {
                    if (getApplicationInfo2(op.intValue()) != 0) {
                        granted = false;
                    }
                } catch (Throwable e) {
                    WriteHelper.getG("MIUI-checkPermission failed", e);
                    this.stringBuilder.append("failed:\n");
                    this.stringBuilder.append(WriteHelper.getWrite(e));
                    this.stringBuilder.append('\n');
                }
            }
            this.stringBuilder.append(granted);
            return granted;
        }

        private void runContains() {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Tools.getProcess(new String[]{"getprop"}).getInputStream()));
                this.stringBuilder.append("\ngetprop:\n");
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (line.contains("ro.product.device") && line.contains("_sprout")) {
                            this.intValue = -1;
                            break;
                        }
                        if (!line.contains("fpc.fp.miui.") && !line.contains("ro.ril.miui.imei")) {
                            if (line.contains("miui") || line.contains("MIUI")) {
                                WriteHelper.getD("MIUI found: " + line);
                                this.stringBuilder.append(line);
                                this.stringBuilder.append('\n');
                                if (this.intValue == -1) {
                                    this.intValue = 0;
                                }
                            }
                            if (line.contains("ro.miui.ui.version.name")) {
                                if (line.contains("V5")) {
                                    this.intValue = 5;
                                }
                                if (line.contains("V6")) {
                                    this.intValue = 6;
                                }
                            }
                        }
                    } else {
                        break;
                    }
                }
                bufferedReader.close();
            } catch (Throwable e) {
                WriteHelper.getL("MIUI-detect", e);
                this.stringBuilder.append("\nMIUI-detect failed:\n");
                this.stringBuilder.append(WriteHelper.getWrite(e));
            }
        }

        private void handleApplicationInfo(String permission) {
            this.stringBuilder.append("\nMIUI-fixPermission ");
            this.stringBuilder.append(permission);
            this.stringBuilder.append(" - ");
            Integer op = (Integer) this.map2.get(permission);
            if (op == null) {
                this.stringBuilder.append("unknown");
                return;
            }
            if (op.intValue() == 24 && this.intValue == 5) {
                try {
                    Tools.getPackageManager2().setApplicationEnabledSetting(Tools.getC0(), 134217728, getA());
                    this.stringBuilder.append("success 1");
                } catch (Throwable e) {
                    WriteHelper.getG("MIUI-fixPermission failed", e);
                    this.stringBuilder.append("failed 1:\n");
                    this.stringBuilder.append(WriteHelper.getWrite(e));
                    this.stringBuilder.append('\n');
                }
            }
            try {
                ApplicationInfo applicationInfo = this.context.getApplicationInfo();
                Class parameterTypes = Integer.TYPE;
                AppOpsManager.class.getMethod("setMode", parameterTypes, parameterTypes, String.class, parameterTypes).invoke((AppOpsManager) this.context.getSystemService("appops"), op, Integer.valueOf(applicationInfo.uid), applicationInfo.packageName, 0);
                this.stringBuilder.append("success 2");
            } catch (Throwable e) {
                WriteHelper.getG("MIUI-fixPermission failed", e);
                this.stringBuilder.append("failed 2:\n");
                this.stringBuilder.append(WriteHelper.getWrite(e));
                this.stringBuilder.append('\n');
            }
        }

        private void runApplicationInfo() {
            String details = this.stringBuilder.toString();
            StringBuilder stringBuilder = new StringBuilder();
            this.stringBuilder = stringBuilder;
            stringBuilder.append("MIUI\nGG: ");
            float one = 1;
            this.stringBuilder.append((117.200005f * one) - 15.8f);
            this.stringBuilder.append(" [");
            this.stringBuilder.append((int) (((one * 17130.1f) - 975.1f) + 0.5f));
            this.stringBuilder.append("]\nAndroid: ");
            this.stringBuilder.append(Build.VERSION.RELEASE);
            this.stringBuilder.append("\nSDK: ");
            this.stringBuilder.append(Build.VERSION.SDK_INT);
            this.stringBuilder.append("\nappInfo.flags: ");
            this.stringBuilder.append("0x" + ToolsHelper11.getToHexString3(8, this.context.getApplicationInfo().flags));
            this.stringBuilder.append("\ncheckOp(OP_SYSTEM_ALERT_WINDOW): ");
            this.stringBuilder.append(getApplicationInfo2(24));
            this.stringBuilder.append(details);
            for (String line : this.stringBuilder.toString().split("[\\r\\n]+")) {
                WriteHelper.getD(line);
            }
        }

        public void runFixIt() {
            try {
                runContains();
                if (this.intValue == -1 || (Config.ignoredPromptsMask & 2) != 0) {
                    return;
                }
                if (!isIntValue("android.permission.SYSTEM_ALERT_WINDOW")) {
                    handleApplicationInfo("android.permission.SYSTEM_ALERT_WINDOW");
                    AlertDialog.Builder builder = KeyboardHelper.getBuilder2(this.context).setNeutralButton(DHelper.getF(R.string.skip), ServiceDialogHelper.getOnClickListener(2L));
                    if (isIntValue("android.permission.SYSTEM_ALERT_WINDOW")) {
                        builder.setMessage(DHelper.getF(R.string.miui_restart)).setPositiveButton(DHelper.getF(R.string.restart), new ClickListenerP0(1200, true)).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null);
                    } else {
                        FloatingWindowChecker.setFloatFailMessage(builder);
                        builder.setPositiveButton(DHelper.getF(R.string.fix_it), new FixItToolsClickListener_2(this));
                    }
                    LooperHelper.handleRunnable3(new FixItToolsTask_2(this, builder));
                }
            } catch (Throwable e) {
                WriteHelper.getL("MIUI-check", e);
                this.stringBuilder.append("\nMIUI-check failed:\n");
                this.stringBuilder.append(WriteHelper.getWrite(e));
            }
            runApplicationInfo();
        }

        String getG() {
            return this.intValue != 6 ? "kwws=22zzz1|rxwxeh1frp2zdwfkBy@3[{m:N}:ZmT" : "kwws=22zzz1|rxwxeh1frp2zdwfkBy@k]ifLW:7SV;";
        }

        public void runStart() {
            new DaemonThread(new FixItTask_2(this), "runCheck").start();
        }

        static class FixItTask_2 implements Runnable {

            final FixItHelper_2 q1Var2;

            FixItTask_2(FixItHelper_2 fixIt) {
                this.q1Var2 = fixIt;
            }

            @Override
            public void run() {
                this.q1Var2.runFixIt();
            }
        }

        static class FixItToolsClickListener_2 implements DialogInterface.OnClickListener {

            final FixItHelper_2 q1Var2;

            FixItToolsClickListener_2(FixItHelper_2 fixIt) {
                this.q1Var2 = fixIt;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                try {
                    this.q1Var2.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Tools.removeNewLinesChars(this.q1Var2.getG()))));
                } catch (Throwable e) {
                    WriteHelper.getS("Failed call activity", e);
                }
            }
        }

        static class FixItToolsTask_2 implements Runnable {

            final AlertDialog.Builder alertDialog$Builder2;

            final FixItHelper_2 q1Var2;

            FixItToolsTask_2(FixItHelper_2 fixIt, AlertDialog.Builder builder) {
                this.q1Var2 = fixIt;
                this.alertDialog$Builder2 = builder;
            }

            @Override
            public void run() {
                try {
                    AlertDialog dialog = this.alertDialog$Builder2.create();
                    KeyboardHelper.handleShow(dialog);
                    Tools.getFindViewBy(dialog);
                } catch (Throwable e) {
                    WriteHelper.getL("Failed show miui dialog", e);
                }
            }
        }

    }

    /** "Fix it" button of the force-close warning: offers the prevent-unload and RAM options. */
    static class ServiceDialogConfigPreventClickListener_2 implements DialogInterface.OnClickListener {

        final boolean[] zArr2;

        final Runnable runnable2;

        ServiceDialogConfigPreventClickListener_2(boolean[] handled, Runnable onDone) {
            this.zArr2 = handled;
            this.runnable2 = onDone;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.zArr2[0] = true;
            AlertDialog fixItDialog = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.fix_it)).setItems(new String[]{Config.getOption(R.id.config_prevent_unload).toString(), Config.getOption(R.id.config_ram).toString()}, new Inner2(this)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
            if (this.runnable2 != null) {
                KeyboardHelper.handleOnDismissListener(fixItDialog, new ServiceDialogDismissListener_2(this));
            }
            KeyboardHelper.getAlertDialog(fixItDialog);
        }

        /** Fix-it choice: opens the prevent-unload (0) or RAM (1) configuration option. */
        static class Inner2 implements DialogInterface.OnClickListener {

            final ServiceDialogConfigPreventClickListener_2 f1_e2;

            Inner2(ServiceDialogConfigPreventClickListener_2 fixItListener) {
                this.f1_e2 = fixItListener;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                int optionId;
                if (which == 0) {
                    optionId = R.id.config_prevent_unload;
                } else if (which == 1) {
                    optionId = R.id.config_ram;
                } else {
                    return;
                }
                Config.getOption(optionId).showDialog();
            }
        }

        /** Runs the completion callback when the fix-it option chooser is dismissed. */
        static class ServiceDialogDismissListener_2 implements DialogInterface.OnDismissListener {

            final ServiceDialogConfigPreventClickListener_2 f1_e2;

            ServiceDialogDismissListener_2(ServiceDialogConfigPreventClickListener_2 fixItListener) {
                this.f1_e2 = fixItListener;
            }

            @Override
            public void onDismiss(DialogInterface dialog) {
                this.f1_e2.runnable2.run();
            }
        }

    }

    /** Startup decision on the UI thread: manual install, already started, or service start with/without instrumentation. */
    static class ServiceDialogConfigTask_2 implements Runnable {
        ServiceDialogConfigTask_2() {
        }

        @Override
        public void run() {
            ServiceDialogHelper.handleMyUid(1, null);
            boolean manualInstall = ManualInstallHelper.getManualInstallRead().flag3;
            MainActivity.instance.installerMode = manualInstall && (!Config.vSpaceReal || Config.isVmosHost);
            if (manualInstall) {
                boolean install64 = SettingsListAdapter.is64BitProcess();
                WriteHelper.getD("Install64: " + install64);
                if (install64) {
                    ServiceDialogHelper.runM();
                } else {
                    ServiceDialogHelper.runL();
                }
                return;
            }
            MainActivity.exitOnDestroy = false;
            if (ServiceDialogHelper.flag) {
                ServiceDialogHelper.handleMyUid(8, null);
                ServiceDialogHelper.runD();
                return;
            }
            boolean useInstrumentation = ToolsHelper13.isFlag();
            ServiceDialogHelper.handleConfigContextSource(useInstrumentation ? (byte) 1 : (byte) 2);
            if (!useInstrumentation) {
                WriteHelper.getD("Not instr: " + Process.myUid());
                ServiceDialogHelper.handleMyUid(2, "" + Config.contextSource);
                LooperHelper.handleRunnable3(new Inner2(this));
                ServiceDialogHelper.handleMyUid(4, null);
                return;
            }
            WriteHelper.getD("Use instr: " + Process.myUid());
            ServiceDialogHelper.handleMyUid(9, null);
            ServiceDialogHelper.runO();
            ServiceDialogHelper.runD();
        }

        /** UI-thread part of the startup without instrumentation: tries to start it, then picks the service context. */
        static class Inner2 implements Runnable {

            final ServiceDialogConfigTask_2 f1_a2;

            Inner2(ServiceDialogConfigTask_2 configTask) {
                this.f1_a2 = configTask;
            }

            @Override
            public void run() {
                boolean instrumentationStarted = false;
                try {
                    if (!Config.vSpaceReal && Config.contextSource == 0) {
                        ComponentName instrumentationName = ServiceDialogHelper.getName2();
                        if (instrumentationName != null) {
                            WriteHelper.getD("Try instr: " + Process.myUid());
                            ServiceDialogHelper.handleConfigContextSource((byte) 0);
                            try {
                                instrumentationStarted = MainActivity.themedContext.startInstrumentation(instrumentationName, null, MainActivity.createLaunchStateBundle());
                                ServiceDialogHelper.handleConfigContextSource((byte) 1);
                                WriteHelper.getD("Fail instr: " + Process.myUid());
                            } catch (Throwable e) {
                                WriteHelper.getL("Failed load Instrumentation", e);
                                ServiceDialogHelper.handleConfigContextSource((byte) 1);
                            }
                        }
                        ServiceDialogHelper.handleMyUid(3, "" + instrumentationStarted + ' ' + Config.contextSource);
                        ServiceDialogHelper.handleMyUid(6, null);
                        ServiceDialogHelper.showServiceDialog();
                    }
                    ServiceDialogHelper.runNeedAllowBackground();
                    instrumentationStarted = false;
                    ServiceDialogHelper.handleMyUid(3, "" + instrumentationStarted + ' ' + Config.contextSource);
                } catch (Throwable ignored) {
                }
                ServiceDialogHelper.handleMyUid(6, null);
                ServiceDialogHelper.showServiceDialog();
            }
        }

    }

    /** Background check: offers to improve the translation once per version/language when the UI text is auto-translated. */
    static class ServiceDialogFrontTextTask_2 implements Runnable {
        ServiceDialogFrontTextTask_2() {
        }

        @Override
        public void run() {
            try {
                SharedPreferences prefs = Tools.getSharedPreferences2();
                String shownVersion = prefs.getString("improve-translate", "");
                String currentVersion = DHelper.getF(R.string.version_number) + ':' + DHelper.getF(R.string.lang_code);
                if (currentVersion.equals(shownVersion)) {
                    return;
                }
                if (DHelper.getF(R.string.front_text).contains(DHelper.getF(R.string.improve_translation_en))) {
                    LooperHelper.handleRunnable3(new ServiceDialogImproveTranslationTask_2(this, new ServiceDialogCommitClickListener_2(this, prefs, currentVersion)));
                }
            } catch (Throwable e) {
                WriteHelper.getL("checkAutoTranslation", e);
            }
        }

        /** Answer of the improve-translation prompt: opens the translation forum topic on "site" and remembers the prompt as shown. */
        static class ServiceDialogCommitClickListener_2 implements DialogInterface.OnClickListener {

            final SharedPreferences sharedPreferences2;

            final String text;

            final ServiceDialogFrontTextTask_2 f1_g2;

            ServiceDialogCommitClickListener_2(ServiceDialogFrontTextTask_2 checkTask, SharedPreferences prefs, String currentVersion) {
                this.f1_g2 = checkTask;
                this.sharedPreferences2 = prefs;
                this.text = currentVersion;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == -1) {
                    new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf2:8770li0|rx0zdqw0wr0dgg0d0qhz0wudqvodwlrq0ru0lpsuryh0dq0h{lvwlqj2").onClick(dialog, which);
                }
                this.sharedPreferences2.edit().putString("improve-translate", this.text).commit();
            }
        }

        /** Shows the improve-translation prompt on the UI thread. */
        static class ServiceDialogImproveTranslationTask_2 implements Runnable {

            final DialogInterface.OnClickListener dialogInterface$OnClickListener2;

            final ServiceDialogFrontTextTask_2 f1_g2;

            ServiceDialogImproveTranslationTask_2(ServiceDialogFrontTextTask_2 checkTask, DialogInterface.OnClickListener answerListener) {
                this.f1_g2 = checkTask;
                this.dialogInterface$OnClickListener2 = answerListener;
            }

            @Override
            public void run() {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.improve_translation_)).setPositiveButton(DHelper.getF(R.string.site), this.dialogInterface$OnClickListener2).setNegativeButton(DHelper.getF(R.string.skip), this.dialogInterface$OnClickListener2));
            }
        }

    }

    /** Shows the FAQ dialog (questions 15-17) and runs an optional callback when it is dismissed. */
    static class ServiceDialogOkTask2_2 implements Runnable {

        final Context context2;

        final Runnable runnable2;

        ServiceDialogOkTask2_2(Context context, Runnable onDone) {
            this.context2 = context;
            this.runnable2 = onDone;
        }

        @Override
        public void run() {
            try {
                AlertDialog faqDialog = KeyboardHelper.getBuilder2(this.context2).setMessage(DHelper.getG("     15. __help_faq_15_q__\r\n        __help_faq_15_a__\r\n\r\n     16. __help_faq_16_q__\r\n        __help_faq_16_a__\r\n\r\n     17. __help_faq_17_q__\r\n        __help_faq_17_a__\r\n\r\n__rtfm__")).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create();
                if (this.runnable2 != null) {
                    KeyboardHelper.handleOnDismissListener(faqDialog, new ServiceDialogDismissListener3_2(this));
                }
                KeyboardHelper.getAlertDialog(faqDialog);
            } catch (Throwable e) {
                WriteHelper.getL("Failed faq alert", e);
            }
        }

        /** Runs the completion callback when the FAQ dialog is dismissed. */
        static class ServiceDialogDismissListener3_2 implements DialogInterface.OnDismissListener {

            final ServiceDialogOkTask2_2 f1_m2;

            ServiceDialogDismissListener3_2(ServiceDialogOkTask2_2 faqTask) {
                this.f1_m2 = faqTask;
            }

            @Override
            public void onDismiss(DialogInterface dialog) {
                this.f1_m2.runnable2.run();
            }
        }

    }

    /** Background update check: reports usage stats to the GG server, reads the latest version and changelog, offers the update. */
    static class UpdateCheckTask implements Runnable {
        UpdateCheckTask() {
        }

        @Override
        /* ------------------------------------------------------------- *
         *  .method public run()V
         *
         *  Translated from the original dex code into plain java.
         *  Every dalvik instruction becomes one java statement, the
         *  register file lives in the state object below and the
         *  control flow is a switch over the instruction index.
         * ------------------------------------------------------------- */
        public void run() {
            f1bState st = new f1bState();
            st.v12o = this;
            f1b_run(st);
        }

        @SuppressWarnings("unchecked")
        private static <T extends Throwable> void f1b_rethrow(Throwable t) throws T {
            throw (T) t;
        }

        private static final class f1bState {
            int intValue;
            int resultI;
            long resultJ;
            double resultD;
            Object resultO;
            int tmpI;
            long tmpJ;
            double tmpD;
            Object tmpO;
            Throwable throwable;
            int v0i;
            long v0j;
            Object v0o;
            double v0d;
            int v1i;
            long v1j;
            Object v1o;
            double v1d;
            int v2i;
            long v2j;
            Object v2o;
            double v2d;
            int v3i;
            long v3j;
            Object v3o;
            double v3d;
            int v4i;
            long v4j;
            Object v4o;
            double v4d;
            int v5i;
            long v5j;
            Object v5o;
            double v5d;
            int v6i;
            long v6j;
            Object v6o;
            double v6d;
            int v7i;
            long v7j;
            Object v7o;
            double v7d;
            int v8i;
            long v8j;
            Object v8o;
            double v8d;
            int v9i;
            long v9j;
            Object v9o;
            double v9d;
            int v10i;
            long v10j;
            Object v10o;
            double v10d;
            int v11i;
            long v11j;
            Object v11o;
            double v11d;
            Object v12o;
        }

        // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
        private static void f1b_run(f1bState st) {
            int pc = st.intValue;
            int tmpI = st.tmpI;
            double tmpD = st.tmpD;
            Object tmpO = st.tmpO;
            Throwable throwable = st.throwable;
            int v0i = st.v0i;
            Object v0o = st.v0o;
            int v1i = st.v1i;
            Object v1o = st.v1o;
            int v2i = st.v2i;
            Object v2o = st.v2o;
            int v3i = st.v3i;
            Object v3o = st.v3o;
            int v4i = st.v4i;
            Object v4o = st.v4o;
            double v4d = st.v4d;
            int v5i = st.v5i;
            Object v5o = st.v5o;
            int v6i = st.v6i;
            Object v6o = st.v6o;
            int v7i = st.v7i;
            Object v7o = st.v7o;
            double v7d = st.v7d;
            int v8i = st.v8i;
            Object v8o = st.v8o;
            Object v9o = st.v9o;
            int v10i = st.v10i;
            Object v10o = st.v10o;
            int v11i = st.v11i;
            Object v11o = st.v11o;
            Object v12o = st.v12o;
            while (true) {
                try {
                    while (true) {
                        switch (pc) {
                        case 0:
                            v0o = "";
                            pc = 1;
                            v1o = Boolean.FALSE;
                            pc = 2;
                            ServiceDialogHelper.boolean2 = (Boolean) v1o;
                            pc = 3;
                            pc = 4;
                            v1o = new StringBuilder();
                            pc = 5;
                            tmpO = ((StringBuilder) v1o).append((String) v0o);
                            v2i = 1121976320;
                            v3i = 1;
                            v4i = 0;
                            pc = 9;
                            v4i = v4i * v2i;
                            v2i = 1093245338;
                            pc = 11;
                            v4i = v4i - v2i;
                            pc = 12;
                            tmpO = ((StringBuilder) v1o).append(v4i);
                            pc = 13;
                            tmpO = ((StringBuilder) v1o).toString();
                            v1o = tmpO;
                            v2i = 4;
                            v4i = 0;
                            v5i = 0;
                            v5o = null;
                            pc = 18;
                            pc = 19;
                            v6o = new StringBuilder();
                            pc = 20;
                            tmpO = Tools.getSharedPreferences2();
                            v7o = tmpO;
                            v8i = 0;
                        case 23:
                            v9o = "used-";
                            pc = 24;
                            if (v8i >= v2i) {
                            pc = 55;
                            continue;
                            }
                            pc = 25;
                            pc = 26;
                            v10o = new StringBuilder();
                            pc = 27;
                            tmpO = ((StringBuilder) v10o).append((String) v9o);
                            pc = 28;
                            tmpO = ((StringBuilder) v10o).append(v8i);
                            pc = 29;
                            tmpO = ((StringBuilder) v10o).toString();
                            v9o = tmpO;
                            pc = 31;
                            tmpI = (((SharedPreferences) v7o).contains((String) v9o)) ? 1 : 0;
                            v10i = tmpI;
                            v10o = null;
                            pc = 33;
                            if (v10i != 0 || v10o != null) {
                            pc = 35;
                            continue;
                            }
                            pc = 53;
                            continue;
                        case 35:
                            pc = 35;
                            tmpO = ((SharedPreferences) v7o).getString((String) v9o, (String) v0o);
                            v9o = tmpO;
                            pc = 37;
                            tmpI = ((String) v9o).length();
                            v10i = tmpI;
                            v10o = null;
                            pc = 39;
                            if (v10i != 0 || v10o != null) {
                            pc = 41;
                            continue;
                            }
                            pc = 53;
                            continue;
                        case 41:
                            pc = 41;
                            tmpI = ((StringBuilder) v6o).length();
                            v10i = tmpI;
                            v10o = null;
                            pc = 43;
                            if (v10i == 0 && v10o == null) {
                            pc = 49;
                            continue;
                            }
                            v10i = 38;
                            pc = 45;
                            tmpO = ((StringBuilder) v6o).append((char) v10i);
                            pc = 49;
                            continue;
                        case 47:
                            pc = 47;
                            v6o = throwable;
                            pc = 74;
                            continue;
                        case 49:
                            pc = 49;
                            tmpO = ((StringBuilder) v6o).append(v8i);
                            v10i = 61;
                            pc = 51;
                            tmpO = ((StringBuilder) v6o).append((char) v10i);
                            pc = 52;
                            tmpO = ((StringBuilder) v6o).append((String) v9o);
                        case 53:
                            v8i = v8i + 1;
                            pc = 23;
                            continue;
                        case 55:
                            pc = 55;
                            tmpO = ((SharedPreferences) v7o).edit();
                            v7o = tmpO;
                            v8i = 0;
                        case 58:
                            pc = 58;
                            if (v8i >= v2i) {
                            pc = 68;
                            continue;
                            }
                            pc = 59;
                            pc = 60;
                            v10o = new StringBuilder();
                            pc = 61;
                            tmpO = ((StringBuilder) v10o).append((String) v9o);
                            pc = 62;
                            tmpO = ((StringBuilder) v10o).append(v8i);
                            pc = 63;
                            tmpO = ((StringBuilder) v10o).toString();
                            v10o = tmpO;
                            pc = 65;
                            tmpO = ((SharedPreferences.Editor) v7o).remove((String) v10o);
                            v8i = v8i + 1;
                            pc = 58;
                            continue;
                        case 68:
                            pc = 68;
                            tmpI = (((SharedPreferences.Editor) v7o).commit()) ? 1 : 0;
                            pc = 69;
                            tmpO = ((StringBuilder) v6o).toString();
                            v6o = tmpO;
                            pc = 71;
                            tmpO = ((String) v6o).getBytes();
                            v6o = tmpO;
                            v6i = 0;
                            pc = 76;
                            continue;
                        case 74:
                            pc = 74;
                            tmpI = WriteHelper.getThrowable((Throwable) v6o);
                            v6o = v5o;
                            v6i = 0;
                        case 76:
                            pc = 76;
                            pc = 77;
                            pc = 78;
                            v8o = new StringBuilder();
                            v9o = "kwws=22jdphjxdugldq1qhw2JJborjv2yhuvlrq1sksBv@(g)y@(v)o@(v)w@(v)d@(g)r@(v)x@(v";
                            pc = 80;
                            tmpO = Tools.removeNewLinesChars((String) v9o);
                            v9o = tmpO;
                            v10i = 7;
                            pc = 83;
                            v10o = new Object[v10i];
                            pc = 84;
                            v11i = Build.VERSION.SDK_INT;
                            pc = 85;
                            tmpO = Integer.valueOf(v11i);
                            v11o = tmpO;
                            pc = 87;
                            ((Object[]) v10o)[v4i] = v11o;
                            pc = 88;
                            ((Object[]) v10o)[v3i] = v1o;
                            pc = 89;
                            tmpO = ToolsHelper9.getDefault();
                            v4o = tmpO;
                            v11i = 2;
                            pc = 92;
                            ((Object[]) v10o)[v11i] = v4o;
                            v4i = 2131296732;
                            pc = 94;
                            tmpO = DHelper.getF(v4i);
                            v4o = tmpO;
                            v11i = 3;
                            pc = 97;
                            ((Object[]) v10o)[v11i] = v4o;
                            pc = 98;
                            tmpI = ToolsHelper6.getF();
                            v4i = tmpI;
                            pc = 100;
                            tmpO = Integer.valueOf(v4i);
                            v4o = tmpO;
                            pc = 102;
                            ((Object[]) v10o)[v2i] = v4o;
                            pc = 103;
                            tmpO = ServiceDialogHelper.getConfiguration();
                            v2o = tmpO;
                            v4i = 5;
                            pc = 106;
                            ((Object[]) v10o)[v4i] = v2o;
                            pc = 107;
                            tmpO = ServiceDialogHelper.getX2();
                            v2o = tmpO;
                            v4i = 6;
                            pc = 110;
                            ((Object[]) v10o)[v4i] = v2o;
                            pc = 111;
                            tmpO = Tools.getConfigNumberLocale((String) v9o, (Object[]) v10o);
                            v2o = tmpO;
                            pc = 113;
                            tmpO = ((StringBuilder) v8o).append((String) v2o);
                            pc = 114;
                            tmpO = ToolsClickListener.getCommit();
                            v2o = tmpO;
                            pc = 116;
                            tmpO = ((StringBuilder) v8o).append((String) v2o);
                            pc = 117;
                            tmpO = SettingsListAdapter.takeVisitedEntriesParam();
                            v2o = tmpO;
                            pc = 119;
                            tmpO = ((StringBuilder) v8o).append((String) v2o);
                            pc = 120;
                            tmpO = ((StringBuilder) v8o).toString();
                            v2o = tmpO;
                            pc = 122;
                            v7o = new URL((String) v2o);
                            pc = 123;
                            tmpO = ((URL) v7o).openConnection();
                            v2o = tmpO;
                            pc = 125;
                            if ((v6o == null && v6i == 0)) {
                            pc = 139;
                            continue;
                            }
                            pc = 126;
                            ((URLConnection) v2o).setDoOutput((v3i != 0));
                            pc = 127;
                            pc = 128;
                            tmpO = ((URLConnection) v2o).getOutputStream();
                            v4o = tmpO;
                            pc = 130;
                            v3o = new GZIPOutputStream((OutputStream) v4o);
                            pc = 131;
                            ((OutputStream) v3o).write((byte[]) v6o);
                            pc = 132;
                            ((OutputStream) v3o).close();
                            pc = 139;
                            continue;
                        case 134:
                            pc = 134;
                            v3o = throwable;
                            pc = 135;
                            tmpI = WriteHelper.getThrowable((Throwable) v3o);
                            pc = 139;
                            continue;
                        case 137:
                            pc = 137;
                            v0o = throwable;
                            pc = 230;
                            continue;
                        case 139:
                            pc = 139;
                            pc = 140;
                            pc = 141;
                            tmpO = ((URLConnection) v2o).getInputStream();
                            v2o = tmpO;
                            pc = 143;
                            v4o = new InputStreamReader((InputStream) v2o);
                            pc = 144;
                            v3o = new BufferedReader((Reader) v4o);
                            pc = 145;
                            pc = 146;
                            v2o = new StringBuilder();
                            pc = 147;
                            tmpI = CollectDataToHelper.getParseInt((String) v1o);
                            v1i = tmpI;
                            pc = 149;
                            v4d = MainActivityHelper.floatValue;
                            pc = 150;
                            tmpO = Float.toString((float) v4d);
                            v4o = tmpO;
                            pc = 152;
                            tmpI = CollectDataToHelper.getParseInt((String) v4o);
                            v4i = tmpI;
                            v7o = v0o;
                            v6o = v5o;
                        case 156:
                            pc = 156;
                            tmpO = ((BufferedReader) v3o).readLine();
                            v8o = tmpO;
                            v8i = 0;
                            pc = 158;
                            if ((v8o == null && v8i == 0)) {
                            pc = 198;
                            continue;
                            }
                            pc = 159;
                            if ((v5o != null || v5i != 0)) {
                            pc = 161;
                            continue;
                            }
                            v5o = v8o;
                            v5i = 0;
                        case 161:
                            pc = 161;
                            tmpI = (((String) v0o).equals(v7o)) ? 1 : 0;
                            v7i = tmpI;
                            v7o = null;
                            pc = 163;
                            if (v7i == 0 && v7o == null) {
                            pc = 169;
                            continue;
                            }
                            pc = 164;
                            tmpI = CollectDataToHelper.getParseInt((String) v8o);
                            v6i = tmpI;
                            pc = 166;
                            if (v6i > v1i) {
                            pc = 168;
                            continue;
                            }
                            pc = 198;
                            continue;
                        case 168:
                            v6o = v8o;
                        case 169:
                            pc = 169;
                            tmpO = ((StringBuilder) v2o).append((String) v8o);
                            v7i = 10;
                            pc = 171;
                            tmpO = ((StringBuilder) v2o).append((char) v7i);
                            v7o = "ARMv5";
                            pc = 173;
                            tmpI = (((String) v8o).contains((CharSequence) v7o)) ? 1 : 0;
                            v7i = tmpI;
                            v7o = null;
                            pc = 175;
                            if (v7i == 0 && v7o == null) {
                            pc = 184;
                            continue;
                            }
                            pc = 176;
                            tmpI = CollectDataToHelper.getParseInt((String) v6o);
                            v7i = tmpI;
                            pc = 178;
                            if (v7i <= v4i) {
                            pc = 184;
                            continue;
                            }
                            pc = 179;
                            tmpD = Float.parseFloat((String) v6o);
                            v7d = tmpD;
                            pc = 181;
                            MainActivityHelper.floatValue = (float) v7d;
                            pc = 182;
                            tmpI = CollectDataToHelper.getParseInt((String) v6o);
                            v4i = tmpI;
                        case 184:
                            v7o = v8o;
                            pc = 156;
                            continue;
                        case 186:
                            pc = 186;
                            v7o = throwable;
                            pc = 187;
                            pc = 188;
                            v9o = new StringBuilder();
                            v10o = "Failed parse as float '";
                            pc = 190;
                            tmpO = ((StringBuilder) v9o).append((String) v10o);
                            pc = 191;
                            tmpO = ((StringBuilder) v9o).append((String) v6o);
                            v10o = "'";
                            pc = 193;
                            tmpO = ((StringBuilder) v9o).append((String) v10o);
                            pc = 194;
                            tmpO = ((StringBuilder) v9o).toString();
                            v9o = tmpO;
                            pc = 196;
                            tmpI = WriteHelper.getS((String) v9o, (Throwable) v7o);
                            pc = 184;
                            continue;
                        case 198:
                            pc = 198;
                            ((BufferedReader) v3o).close();
                            pc = 199;
                            pc = 200;
                            v0o = new StringBuilder();
                            v3o = "Server version: ";
                            pc = 202;
                            tmpO = ((StringBuilder) v0o).append((String) v3o);
                            pc = 203;
                            if ((v5o == null && v5i == 0)) {
                            pc = 215;
                            continue;
                            }
                            pc = 204;
                            pc = 205;
                            v3o = new StringBuilder();
                            pc = 206;
                            tmpO = ((StringBuilder) v3o).append((String) v5o);
                            v4i = 32;
                            pc = 208;
                            tmpO = ((StringBuilder) v3o).append((char) v4i);
                            pc = 209;
                            tmpI = CollectDataToHelper.getParseInt((String) v5o);
                            v4i = tmpI;
                            pc = 211;
                            tmpO = ((StringBuilder) v3o).append(v4i);
                            pc = 212;
                            tmpO = ((StringBuilder) v3o).toString();
                            v3o = tmpO;
                            pc = 216;
                            continue;
                        case 215:
                            v3o = "null";
                        case 216:
                            pc = 216;
                            tmpO = ((StringBuilder) v0o).append((String) v3o);
                            pc = 217;
                            tmpO = ((StringBuilder) v0o).toString();
                            v0o = tmpO;
                            pc = 219;
                            tmpI = WriteHelper.getD((String) v0o);
                            pc = 220;
                            if ((v5o == null && v5i == 0)) {
                            pc = 232;
                            continue;
                            }
                            pc = 221;
                            tmpI = CollectDataToHelper.getParseInt((String) v5o);
                            v0i = tmpI;
                            pc = 223;
                            if (v0i <= v1i) {
                            pc = 232;
                            continue;
                            }
                            pc = 224;
                            v0o = Boolean.TRUE;
                            pc = 225;
                            ServiceDialogHelper.boolean2 = (Boolean) v0o;
                            pc = 226;
                            pc = 227;
                            v0o = new ServiceDialogMainNewTask_2((UpdateCheckTask) v12o, (StringBuilder) v2o, (String) v5o);
                            pc = 228;
                            LooperHelper.handleRunnable3((Runnable) v0o);
                            pc = 232;
                            continue;
                        case 230:
                            v1o = "checkNewVersion";
                            pc = 231;
                            tmpI = WriteHelper.getL((String) v1o, (Throwable) v0o);
                        case 232:
                            pc = 232;
                            return;
                        default:
                            throw new IllegalStateException("bad pc " + pc);
                        }
                    }
                } catch (Throwable e) {
                    int h = f1b_handler(pc, e);
                    if (h < 0) {
                        f1b_rethrow(e);
                    }
                    throwable = e;
                    pc = h;
                }
            }
        }



        private static final Class<?>[] f1b_ctypes = {
            NumberFormatException.class
        };
        private static final int[] f1b_handlers = {
            1, 15, 137, -1, 18, 22, 47, -1, 25, 73, 47, -1, 74, 125, 137, -1, 126, 133, 134, -1, 135, 178, 137, -1, 179, 184, 186, 0, 179, 184, 137, -1, 187, 229, 137, -1
        };
        private static int f1b_handler(int pc, Throwable obj) {
            for (int i = 0; i < f1b_handlers.length; i += 4) {
                if (pc < f1b_handlers[i] || pc >= f1b_handlers[i + 1]) {
                    continue;
                }
                int ti = f1b_handlers[i + 3];
                if (ti < 0 || f1b_ctypes[ti].isInstance(obj)) {
                    return f1b_handlers[i + 2];
                }
            }
            return -1;
        }

        /** Shows the "new version found" dialog with the changelog fetched by the update check. */
        static class ServiceDialogMainNewTask_2 implements Runnable {

            final StringBuilder stringBuilder;

            final String text;

            final UpdateCheckTask f1_b2;

            ServiceDialogMainNewTask_2(UpdateCheckTask updateCheckTask, StringBuilder changelog, String newVersion) {
                this.f1_b2 = updateCheckTask;
                this.stringBuilder = changelog;
                this.text = newVersion;
            }

            @Override
            public void run() {
                View dialogView = TabIndicatorHoloInflater.getInflate(R.layout.main_new_version, null);
                Tools.handleTextView2((TextView) dialogView.findViewById(R.id.changelog), this.stringBuilder.toString());
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(Tools.getConfigNumberLocale(DHelper.getF(R.string.found_new_version), this.text))).setView(dialogView).setCancelable(false).setPositiveButton(DHelper.getF(R.string.download_it), new OpenUrlClickListener(null)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            }
        }

    }

}
