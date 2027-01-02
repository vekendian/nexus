package org.vekendian.nexus.ui.activity;

import android.animation.ValueAnimator;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import android.net.Uri;
import java.io.InputStream;

import org.vekendian.nexus.entry.ActivityMain;
import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.ConfigOption;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.config.FloatingWindowChecker;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.CollectDataToHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoopCallback;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.MainActivityHelper;
import org.vekendian.nexus.core.ManualInstallHelper;
import org.vekendian.nexus.core.ManualInstallReadStringParcel;
import org.vekendian.nexus.core.MoreHelper;
import org.vekendian.nexus.core.ServiceDialogHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.CurrentThreadKeyboardView;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.base.ToolsActivity;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper10;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelper9;


/**
 * Base launcher activity: detects the storage/virtual-space environment, runs the root probe and work-mode
 * choice, drives the installer/starter screen and forwards lifecycle state to {@link MainService}.
 */
public abstract class MainActivity extends ToolsActivity implements View.OnClickListener {
    public static volatile boolean daemonErrorShown = false;
    public static volatile boolean hardwareAccelerated = true;
    public static volatile boolean removeInstaller = false;
    public static volatile org.vekendian.nexus.ui.activity.MainActivity instance = null;
    public static volatile Context themedAppContext = null;
    public static volatile Context themedContext = null;
    public static volatile boolean exitOnDestroy = true;
    private static volatile boolean adoptedStorageDetected;

    public volatile boolean installerMode = true;
    private boolean overlayPermissionPrompted = false;

    private volatile boolean inForeground = false;

    WeakReference rootViewRef = new WeakReference(null);

    private WeakReference frontTextRef = new WeakReference(null);
    private WeakReference frontTextCache = new WeakReference(null);
    private StringBuilder environmentLog = new StringBuilder();
    Runnable pendingStartTask;

    static {
        WriteHelper.getD("BaseActivity clinit");
        MainActivityHelper.runA();
        LastRunFailedHelper.runCurrentThread();
        adoptedStorageDetected = false;
    }

    public MainActivity() {
        boolean isEntryActivity = this instanceof org.vekendian.nexus.entry.MainActivity;
        if (isEntryActivity || instance == null) {
            instance = this;
        }
        if (isEntryActivity || themedContext == null) {
            themedContext = this;
        }
        hardwareAccelerated = !isEntryActivity;
        WriteHelper.getD("BaseActivity init: " + this);
        LastRunFailedHelper.runCurrentThread();
    }

    private void populateFrontText() {
        TextView textView = (TextView) this.frontTextRef.get();
        if (textView == null) {
            return;
        }
        CharSequence cachedText = (CharSequence) this.frontTextCache.get();
        if (cachedText != null) {
            textView.setText(cachedText);
            return;
        }
        String introText = DHelper.getF(R.string.download) + "https://github.com/vekendian/nexus/releases" + "\n\n" + DHelper.getF(R.string.front_text) + "\n\n";
        String faqText = DHelper.getG("     32. __help_faq_32_q__\r\n        __help_faq_32_b__\r\n\r\n__rtfm__");
        Tools.handleTextView2(textView, introText + faqText + ("\n\n" + DHelper.getF(R.string.help_front)));
        Tools.getPointerExecutable(textView.getText());
        Tools.getIndexOf(textView.getText(), faqText, Tools.getD0(R.color.alert));
        this.frontTextCache = new WeakReference(textView.getText());
    }

    void onRootProbeVerdict(Bundle savedInstanceState, int rootVerdict) {
        if (rootVerdict == 1) {
            new ToolsHelper7().putInt("root-ok", (int) (((1 * 23979.6f) - 7824.6f) + 0.5f)).commit();
            chooseWorkModeOrStart(savedInstanceState, true);
            return;
        }
        if (Config.vSpaceReal || Config.inVirtualSpace) {
            chooseWorkModeOrStart(savedInstanceState, true);
            return;
        }
        // No confirmed root: always let the user pick root / virtual space / exit
        // instead of silently continuing without privileges.
        chooseWorkModeOrStart(savedInstanceState, false);
    }

    boolean isLiveMainActivity() {
        return this == instance && !isFinishing() && !isDestroyed();
    }

    static void showRecordLogcatDialog() {
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(themedContext).setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.record_logcat_info), getLogcatFilePath())).setPositiveButton(DHelper.getF(R.string.ok), new ArmLogcatRecordingClickListener()).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
    }

    public static void restartApp() {
        try {
            ServiceDialogHelper.intValue = 2;
            ServiceDialogHelper.runDelete();
        } catch (Throwable e) {
            throw new RuntimeException("Failed restart", e);
        }
    }

    public static void scheduleRelaunch(Context context, long delayMs) {
        if (context == null) {
            return;
        }
        try {
            Tools.handlePackageName(200, new ComponentName(Tools.getC0(), getLaunchActivityClassName()), 1);
            PendingIntent launchIntent = PendingIntent.getActivity(context, 123456, Tools.getLaunchIntentFor(context, Tools.getC0(), getLaunchActivityClassName()), 268435456);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.set(1, System.currentTimeMillis() + delayMs, launchIntent);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static void restoreLaunchState(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("reminst")) {
            WriteHelper.getD("removeInstaller: from bundle");
            removeInstaller = true;
        }
        if (bundle.containsKey("hw")) {
            hardwareAccelerated = bundle.getBoolean("hw");
        }
        if (bundle.containsKey("uid")) {
            int savedUid = bundle.getInt("uid");
            int myUid = Process.myUid();
            if (!bundle.getBoolean("vspace") || myUid == savedUid) {
                return;
            }
            WriteHelper.getD("Kill by diff uids: " + myUid + " != " + savedUid);
            ServiceDialogHelper.runMyPid();
        }
    }

    private void handleVirtualSpace(String filesPath) {
        String hostPackage;
        String layoutMarker;
        StringBuilder log = this.environmentLog;
        if (filesPath.startsWith("/mnt/expand/")) {
            filesPath = filesPath.replace("/mnt/expand/" + filesPath.split("/", -1)[3], "/data");
            adoptedStorageDetected = true;
            log.append("1\n");
        }
        if (filesPath.startsWith("/data/data/")) {
            hostPackage = filesPath.split("/", -1)[3];
            layoutMarker = "2\n";
        } else if (filesPath.startsWith("/data/user/")) {
            hostPackage = filesPath.split("/", -1)[4];
            layoutMarker = "3\n";
        } else {
            hostPackage = null;
            layoutMarker = null;
        }
        if (layoutMarker != null) {
            log.append(layoutMarker);
        }
        Config.vSpaceHostLabel = "";
        if (hostPackage != null) {
            log.append(hostPackage);
            log.append("\n4\n");
            Config.inVirtualSpace = !hostPackage.startsWith(MainActivityHelper.TEXT3);
            Config.vSpaceHostPackage = hostPackage;
            Config.isVmosHost = hostPackage.contains("vmos");
            try {
                Config.vSpaceHostLabel = Tools.getApplicationLabel(Tools.getRethrow(hostPackage));
            } catch (Throwable e) {
                WriteHelper.getS("Failed get vSpace name for " + hostPackage, e);
            }
        }
        if (Config.vSpaceHostLabel.length() == 0) {
            Config.vSpaceHostLabel = DHelper.getF(R.string.virtual_space);
        }
        log.append(Config.inVirtualSpace);
        log.append('\n');
    }

    static void showDebugInfo() {
        StringBuilder sb = new StringBuilder();
        appendSection(sb, 1);
        try {
            sb.append(instance.getFilesDir());
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 2);
        int myUid = Process.myUid();
        try {
            sb.append(myUid);
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 3);
        try {
            sb.append(Arrays.toString(instance.getPackageManager().getPackagesForUid(myUid)));
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 4);
        try {
            sb.append(Arrays.toString(instance.getPackageManager().getPackageGids(instance.getPackageName())));
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 5);
        try {
            sb.append(instance.getPackageManager().getPackageUid(instance.getPackageName(), 0));
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 6);
        try {
            sb.append(instance.checkCallingOrSelfPermission(Tools.removeNewLinesChars("dqgurlg1shuplvvlrq1UHDGbVPV")));
        } catch (Throwable e) {
            sb.append(e);
        }
        sb.append(' ');
        sb.append(Tools.getSharedPreferences2().getInt("odd-vspace", 0));
        appendSection(sb, 7);
        try {
            sb.append(Build.VERSION.SDK_INT);
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 8);
        try {
            String tempFileName = Tools.RANDOM.nextInt() + ".txt";
            File file = new File(instance.getFilesDir(), tempFileName);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(new byte[4096]);
                fileOutputStream.flush();
                File fdLink = new File("/proc/self/fd/" + org.vekendian.nexus.system.process.GgNoopHelper.getDeclaredField(fileOutputStream.getFD()));
                sb.append(fdLink.getPath());
                sb.append(" -> ");
                sb.append(fdLink.getCanonicalPath());
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    MappedByteBuffer mappedBuffer = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, 4096L);
                    appendMappedPaths(sb, tempFileName);
                    mappedBuffer.capacity();
                    fileInputStream.close();
                } catch (Throwable e) {
                    sb.append('\n');
                    sb.append(e);
                }
                sb.append("\nN: '");
                sb.append(Tools.getCapacity(file.getAbsolutePath()));
                sb.append('\'');
                fileOutputStream.close();
                file.delete();
            } catch (Throwable e) {
                file.delete();
                throw e;
            }
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 9);
        try {
            appendMappedPaths(sb, instance.getPackageName());
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 10);
        try {
            sb.append(SettingsListAdapter.is64BitProcess());
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 11);
        try {
            File exeLink = new File("/proc/self/exe");
            sb.append(exeLink.getPath());
            sb.append(" -> ");
            sb.append(exeLink.getCanonicalPath());
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 12);
        try {
            sb.append(Process.myPid());
        } catch (Throwable e) {
            sb.append(e);
        }
        appendSection(sb, 13);
        try {
            FileInputStream statusStream = new FileInputStream("/proc/self/status");
            byte[] bytes = new byte[65536];
            int length = statusStream.read(bytes);
            sb.append(length);
            sb.append(" -> ");
            if (length > 0) {
                sb.append(new String(bytes, 0, length));
            }
            statusStream.close();
        } catch (Throwable e) {
            sb.append(e);
        }
        WriteHelper.getD("FIN");
        Tools.handleH(sb.toString().trim(), 0);
    }

    private AlertDialog buildFixItDialog(Context context) {
        AlertDialog.Builder builder = KeyboardHelper.getBuilder2(context).setCustomTitle(Tools.getView2(R.string.fix_it));
        String[] items = new String[15];
        items[0] = DHelper.getF(FloatWindowParams.floatingWindowsEnabled ? R.string.disable_floating_windows : R.string.enable_floating_windows);
        items[1] = DHelper.getF((Config.intValue & 4) != 0 ? R.string.work_without_selinux : R.string.work_with_selinux);
        items[2] = DHelper.getF(R.string.change_float_type);
        items[3] = DHelper.getF(R.string.reset_float_type);
        items[4] = Config.getOption(R.id.config_use_notification).toString();
        items[5] = Config.getOption(R.id.config_hot_key).toString();
        items[6] = Config.getOption(R.id.config_context_source).toString();
        items[7] = DHelper.getF(R.string.reset_ignore);
        items[8] = DHelper.getF(R.string.su_command);
        items[9] = DHelper.getF(R.string.record_logcat);
        items[10] = DHelper.getF(R.string.show_debug_info);
        items[11] = Config.getOption(R.id.config_prevent_unload).toString();
        items[12] = Config.getOption(R.id.config_acceleration).toString();
        items[13] = Config.getOption(R.id.config_vspace_root).toString();
        items[14] = Config.getOption(R.id.config_number_locale).toString();
        return builder.setItems(items, new FixItDialogClickListener(this)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
    }

    private void startRootProbe(Bundle savedInstanceState) {
        org.vekendian.nexus.core.GgNoopHelper.handleStart(new RootProbeCallback(this, savedInstanceState));
    }

    private static void postStartHotkeyDetection() {
        LooperHelper.getHandler4().post(new StartHotkeyDetectionTask());
    }

    public static void writeLogcatHeader(OutputStream outputStream, String logPath, String environmentInfo) {
        try {
            outputStream.write(("\n\n" + new GregorianCalendar().getTime().toString() + '\n' + logPath + '\n' + CollectDataToHelper.getC() + '\n' + ServiceDialogHelper.getX2() + '\n' + Tools.getContext2().getFilesDir().getAbsolutePath() + '\n' + environmentInfo + "\n\n").getBytes());
            outputStream.flush();
        } catch (Throwable e) {
            WriteHelper.getS("Fail write logcat header", e);
        }
    }

    private static void schedulePermissionRestart(Context context) {
        try {
            context.getSharedPreferences(MainService.TEXT, 0).edit().putBoolean("perm-restart", true).commit();
            scheduleRelaunch(context, 3000L);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    static void cancelPermissionRestart() {
        try {
            if (Tools.getSharedPreferences2().contains("perm-restart")) {
                WriteHelper.getD("cancelPermissionRestart");
                Tools.getSharedPreferences2().edit().remove("perm-restart").commit();
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            Context context = Tools.getContext2();
            if (context == null) {
                return;
            }
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager == null) {
                return;
            }
            alarmManager.cancel(PendingIntent.getActivity(context, 123456, Tools.getLaunchIntentFor(context, Tools.getC0(), getLaunchActivityClassName()), 268435456));
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    static void showAdoptedStorageWarning() {
        if (adoptedStorageDetected) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(themedContext).setMessage(DHelper.getF(R.string.mnt_expand)).setNeutralButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).setPositiveButton(DHelper.getF(R.string.fix_it), new AdoptedStorageHelpClickListener()));
        }
    }

    private static void appendMappedPaths(StringBuilder sb, String name) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return;
            }
            int nameIndex = line.indexOf(name);
            if (nameIndex >= 0) {
                int pathStart = nameIndex;
                while (pathStart > 0 && line.charAt(pathStart) > ' ') {
                    pathStart--;
                }
                if (pathStart < nameIndex) {
                    sb.append("\n'");
                    sb.append(line.substring(pathStart, line.length()).trim());
                    sb.append('\'');
                }
            }
        }
    }

    private void clearFrontText() {
        TextView textView = (TextView) this.frontTextRef.get();
        if (textView != null) {
            textView.setText("");
        }
        attachStarter(false);
    }

    public static boolean consumePermissionRestart(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(MainService.TEXT, 0);
            if (!sharedPreferences.getBoolean("perm-restart", false)) {
                return false;
            }
            sharedPreferences.edit().remove("perm-restart").commit();
            WriteHelper.getD("consumePermissionRestart");
            return true;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    private static void appendSection(StringBuilder sb, int section) {
        WriteHelper.getD("START: " + section);
        sb.append('\n');
        sb.append(section);
        sb.append(": ");
    }

    private void detectFilesLocation() {
        StringBuilder log = this.environmentLog;
        try {
            File filesDir = getFilesDir();
            String absolutePath = filesDir.getAbsolutePath();
            log.append(absolutePath);
            log.append('\n');
            String packageName = MainActivityHelper.TEXT3;
            log.append(packageName);
            log.append('\n');
            handleVirtualSpace(absolutePath);
            if (!Config.inVirtualSpace && (instance.checkCallingOrSelfPermission(Tools.removeNewLinesChars("dqgurlg1shuplvvlrq1UHDGbVPV")) == 0 || !new File("/proc/self/exe").getCanonicalPath().startsWith("/system/"))) {
                log.append("? ");
                String tempFileName = Tools.RANDOM.nextInt() + ".txt";
                File file = new File(filesDir, tempFileName);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(new byte[4096]);
                fileOutputStream.flush();
                fileOutputStream.close();
                String realFilesPath = Tools.getCapacity(file.getAbsolutePath()).replace('/' + tempFileName, "");
                file.delete();
                log.append(realFilesPath);
                log.append('\n');
                handleVirtualSpace(realFilesPath);
                if (Config.inVirtualSpace) {
                    String target = '/' + filesDir.getName();
                    String realDataPath = realFilesPath.replace(target, "");
                    String dataPath = absolutePath.replace(target, "");
                    String message = "F2R: [" + realDataPath.length() + "] " + dataPath + " -> " + realDataPath;
                    WriteHelper.getP(message);
                    log.append(message);
                    log.append('\n');
                    Tools.stringArray = new String[]{dataPath, realDataPath};
                } else {
                    String message = "Odd vSpace: " + absolutePath + "; " + realFilesPath;
                    WriteHelper.getP(message);
                    log.append(message);
                    log.append('\n');
                    int oddVspaceChoice = Tools.getSharedPreferences2().getInt("odd-vspace", 0);
                    log.append(oddVspaceChoice);
                    log.append('\n');
                    if (oddVspaceChoice == 1) {
                        Config.inVirtualSpace = true;
                    } else if (oddVspaceChoice == 0) {
                        OddVirtualSpaceClickListener listener = new OddVirtualSpaceClickListener(this);
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(themedContext).setMessage(DHelper.getF(R.string.odd_vspace)).setCancelable(false).setPositiveButton(DHelper.getF(R.string.yes), listener).setNegativeButton(DHelper.getF(R.string.no), listener));
                    }
                }
            }
            String filesMessage = "Files: " + absolutePath + ' ' + packageName;
            WriteHelper.getD(filesMessage);
            log.append(filesMessage);
            log.append('\n');
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            log.append(e.toString());
            log.append('\n');
        }
        Config.vSpaceReal = Config.inVirtualSpace;
        if (Config.inVirtualSpace && (Config.intValue2 & 512) != 0) {
            Config.inVirtualSpace = false;
        }
    }

    private static void fixAnimatorDurationScale() {
        try {
            Field durationScaleField = ValueAnimator.class.getDeclaredField("sDurationScale");
            durationScaleField.setAccessible(true);
            Object durationScale = durationScaleField.get(null);
            if ((durationScale instanceof Float) && Float.valueOf(0.0f).equals(durationScale)) {
                durationScaleField.set(null, Float.valueOf(1.0f));
                WriteHelper.getD("Fix sDurationScale");
            }
        } catch (Throwable e) {
            WriteHelper.getS("failed fix sDurationScale", e);
        }
    }

    public static String getLaunchActivityClassName() {
        return (hardwareAccelerated ? ActivityMain.class : org.vekendian.nexus.entry.MainActivity.class).getName();
    }

    public static Bundle createLaunchStateBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("hw", hardwareAccelerated);
        bundle.putInt("uid", Process.myUid());
        bundle.putBoolean("vspace", Config.inVirtualSpace);
        if (removeInstaller) {
            WriteHelper.getD("removeInstaller: to bundle");
            bundle.putBoolean("reminst", true);
        }
        return bundle;
    }

    public static String getLogcatFilePath() {
        String modeMarker;
        String logDir = Tools.getSubstring();
        StringBuilder sb = new StringBuilder();
        sb.append("GG_logcat_");
        if (Config.inVirtualSpace) {
            modeMarker = "v";
        } else {
            modeMarker = Config.vSpaceReal ? "R" : "r";
        }
        sb.append(modeMarker);
        float unit = 1;
        sb.append((115.700005f * unit) - 14.3f);
        sb.append('_');
        sb.append((int) (((unit * 16480.3f) - 325.3f) + 0.5f));
        sb.append('_');
        sb.append(Build.VERSION.RELEASE);
        sb.append('_');
        sb.append(Build.VERSION.SDK_INT);
        sb.append(".log");
        return new File(logDir, sb.toString()).getAbsolutePath();
    }

    private String takeEnvironmentLog() {
        StringBuilder log = this.environmentLog;
        this.environmentLog = null;
        return log == null ? "" : log.toString();
    }

    private void attachStarter(boolean attach) {
        View rootView = (View) this.rootViewRef.get();
        if (rootView == null) {
            return;
        }
        View starterView = rootView.findViewById(R.id.starter);
        if (!attach) {
            if (starterView == null) {
                return;
            }
            TextView textView = (TextView) this.frontTextRef.get();
            if (textView != null) {
                Tools.handleViewTreeObserver(textView);
                Tools.getParent3(textView);
            }
            Tools.getParent3(starterView);
            return;
        }
        if (starterView == null) {
            ((ViewGroup) rootView).addView(Tools.getParent3(((ViewGroup) TabIndicatorHoloInflater.getInflate(R.layout.main, null)).findViewById(R.id.starter)));
        }
        TextView frontText = (TextView) rootView.findViewById(R.id.front_text);
        this.frontTextRef = new WeakReference(frontText);
        int[] buttonIds = {R.id.btn_stop_service, R.id.btn_start_usage, R.id.check, R.id.fix_it, R.id.language, R.id.help,
                R.id.nexus_tab_home, R.id.nexus_tab_extensions, R.id.nexus_tab_settings,
                R.id.nexus_shortcut_start, R.id.nexus_shortcut_exit,
                R.id.nexus_row_check, R.id.nexus_row_language, R.id.nexus_row_help, R.id.nexus_row_fix,
                R.id.nexus_extensions_add, R.id.nexus_row_accent, R.id.nexus_row_theme};
        for (int i = 0; i < buttonIds.length; i++) {
            View button = rootView.findViewById(buttonIds[i]);
            if (button == null) {
                continue;
            }
            if (button instanceof TextView) {
                TextView buttonText = (TextView) button;
                buttonText.setText(DHelper.getG(buttonText.getText().toString()));
            }
            button.setOnClickListener(this);
        }
        Tools.handleView3(frontText);
    }

    private void setupContentView() {
        fixAnimatorDurationScale();
        setContentView(R.layout.main);
        View rootView = findViewById(R.id.root);
        this.rootViewRef = new WeakReference(rootView);
        TextView installingText = (TextView) rootView.findViewById(R.id.installing);
        installingText.setText(DHelper.getF(R.string.installing));
        ManualInstallHelper.weakReference2 = new WeakReference((ProgressBar) rootView.findViewById(R.id.progress_bar));
        ManualInstallHelper.weakReference3 = new WeakReference((TextView) rootView.findViewById(R.id.progress_bar_text));
        ManualInstallHelper.weakReference4 = new WeakReference(installingText);
        ManualInstallHelper.weakReference = new WeakReference((android.widget.Button) rootView.findViewById(R.id.abort_button));
        showStage(0);
        attachStarter(true);
    }

    void continueStartup(Bundle savedInstanceState) {
        boolean onboardingActive = MoreHelper.isU();
        MoreHelper.runD();
        if (!onboardingActive) {
            checkRootThenStart(savedInstanceState, MoreHelper.isFlag6());
        } else if (MoreHelper.getInt() < 2) {
            this.pendingStartTask = new DeferredRootCheckTask(this, savedInstanceState);
        } else {
            checkRootThenStart(savedInstanceState, true);
        }
    }

    void checkRootThenStart(Bundle savedInstanceState, boolean skipRootProbe) {
        if (skipRootProbe || Config.vSpaceReal || Config.inVirtualSpace || ManualInstallHelper.isExists()) {
            chooseWorkModeOrStart(savedInstanceState, true);
            return;
        }
        try {
            org.vekendian.nexus.core.GgNoopHelper.resetProbe();
            startRootProbe(savedInstanceState);
        } catch (Throwable e) {
            WriteHelper.getL("Failed start root probe", e);
            chooseWorkModeOrStart(savedInstanceState, false);
        }
    }

    void chooseWorkModeOrStart(Bundle savedInstanceState, boolean skipWorkModeDialog) {
        if (skipWorkModeDialog) {
            startServiceOrInstaller(savedInstanceState);
        } else {
            StartAfterWorkModeTask continueTask = new StartAfterWorkModeTask(this, savedInstanceState);
            KeyboardHelper.handlePostDelayed(KeyboardHelper.getBuilder2(themedContext).setTitle(DHelper.getF(R.string.work_mode)).setCancelable(false).setItems(new String[]{DHelper.getF(R.string.root), DHelper.getF(R.string.no_root), DHelper.getF(R.string.exit)}, new WorkModeClickListener(this, continueTask)).create(), continueTask, false);
        }
    }

    void startServiceOrInstaller(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            Parcelable installerState = savedInstanceState.getParcelable("installer-state");
            if (installerState instanceof ManualInstallReadStringParcel) {
                ManualInstallHelper.setManualInstallReadStringParcel((ManualInstallReadStringParcel) installerState);
            }
        }
        if (ServiceDialogHelper.flag) {
            showStage(2);
        } else {
            ServiceDialogHelper.runK();
        }
        MoreHelper.runC();
    }

    public void showStage(int stage) {
        LooperHelper.handleRunnable3(new ShowStageTask(this, stage));
    }

    public void setInForeground(boolean foreground) {
        boolean wasForeground = this.inForeground;
        this.inForeground = foreground;
        if (wasForeground != foreground && MainService.instance != null) {
            MainService.instance.runL1();
        }
    }

    void startLogcatRecordingIfArmed() {
        String environmentInfo = takeEnvironmentLog();
        if (Config.getOption(R.id.record_logcat).intValue6 != ((int) (((1 * 16493.2f) - 338.2f) + 0.5f))) {
            return;
        }
        Config.getOption(R.id.record_logcat).intValue6 = 0;
        Config.save();
        new DaemonThread(new RecordLogcatTask(this, environmentInfo), "RecordLogcat").start();
    }

    public void editContextSource() {
        ConfigOption configClickListener = Config.getOption(R.id.config_context_source);
        configClickListener.setChangeListener(new ContextSourceChangedCallback(this, configClickListener));
        configClickListener.showDialog();
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        try {
            return super.dispatchKeyEvent(event);
        } catch (IllegalStateException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    public void checkPermissions() {
        if (!Config.vSpaceReal) {
            StringBuilder sb = new StringBuilder();
            try {
                sb.append("INTERNET: 0~");
                sb.append(Config.vSpaceReal ? '$' : '#');
                sb.append(";1~");
                Context context = Tools.getContext2();
                int internetPermission = context.checkPermission("android.permission.INTERNET", Process.myPid(), Process.myUid());
                sb.append(internetPermission);
                sb.append(";2~");
                sb.append(context.checkCallingOrSelfPermission("android.permission.INTERNET"));
                sb.append(";3~");
                sb.append(context.checkCallingPermission("android.permission.INTERNET"));
                WriteHelper.getD(sb.toString());
                if (internetPermission != 0) {
                    LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), new RuntimeException(sb.toString()), false);
                }
            } catch (Throwable e) {
                RuntimeException runtimeException = new RuntimeException(sb.toString(), e);
                WriteHelper.getThrowable(runtimeException);
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), runtimeException, false);
            }
        }
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        try {
            Context context = Tools.getContext2();
            PackageInfo packageInfo = Tools.getToolsA0(Tools.getC0(), 4096);
            if (packageInfo == null || packageInfo.requestedPermissions == null) {
                return;
            }
            ArrayList missingPermissions = new ArrayList();
            PackageManager packageManager = Tools.getPackageManager2();
            for (String permission : packageInfo.requestedPermissions) {
                if (permission != null && (context.checkSelfPermission(permission) != 0 || (Config.vSpaceReal && packageManager.checkPermission(permission, Config.vSpaceHostPackage) != 0))) {
                    missingPermissions.add(permission);
                }
            }
            if (missingPermissions.size() <= 0) {
                cancelPermissionRestart();
                MoreHelper.runB();
                return;
            }
            String[] permissionsToRequest = (String[]) missingPermissions.toArray(new String[missingPermissions.size()]);
            WriteHelper.getD("requestPermissions: " + Arrays.toString(permissionsToRequest));
            schedulePermissionRestart(context);
            MoreHelper.runY();
            requestPermissions(permissionsToRequest, 0);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onActivityResult()");
        WriteHelper.getD(sb.toString());
        if (requestCode == 0x4e58 && resultCode == RESULT_OK && data != null && data.getData() != null) {
            org.vekendian.nexus.modules.NexusHost.parkFromActivity(this, data.getData());
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (this.installerMode) {
            ManualInstallHelper.handleFailedInstall(requestCode, resultCode, data);
        } else if (MoreHelper.isU()) {
            MoreHelper.runA();
        } else {
            FloatingWindowChecker.checkOverlayAsync();
        }
    }

    @Override
    public void onBackPressed() {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onClick(View v) {
        if (org.vekendian.nexus.host.NexusMain.onClick(this, v)) {
            return;
        }
        switch (v.getId()) {
            case R.id.btn_start_usage /* 2131034133 */:
                if (FloatWindowParams.floatingWindowsEnabled) {
                    try {
                        if (!moveTaskToBack(true)) {
                            finish();
                        }
                    } catch (Throwable e) {
                        WriteHelper.getThrowable(e);
                    }
                }
                if (MainService.instance != null) {
                    MainService.instance.runE1();
                }
                break;
            case R.id.btn_stop_service /* 2131034134 */:
                WriteHelper.getD("Pushed exit");
                finish();
                new ClickListenerP0(100).onClick(null, 0);
                break;
            case R.id.check /* 2131034149 */:
                new FloatingWindowChecker(this).checkClickThroughAsync();
                break;
            case R.id.fix_it /* 2131034263 */:
                try {
                    buildFixItDialog(themedContext).show();
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                    KeyboardHelper.getAlertDialog(buildFixItDialog(Tools.getContext2()));
                    return;
                }
                break;
            case R.id.help /* 2131034277 */:
                SettingsListAdapter.showHelp();
                break;
            case R.id.language /* 2131034304 */:
                SettingsListAdapter.showLanguagePicker();
                break;
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        String modeMarker;
        super.onCreate(savedInstanceState);
        LastRunFailedHelper.runCurrentThread();
        boolean isEntryActivity = this instanceof org.vekendian.nexus.entry.MainActivity;
        if (isEntryActivity || instance == null) {
            instance = this;
        }
        if (isEntryActivity || !(themedContext instanceof FixThemeThemeContext)) {
            themedContext = FixThemeThemeContext.getContext3(this);
        }
        if (isEntryActivity || themedAppContext == null) {
            themedAppContext = FixThemeThemeContext.getContext3(getApplicationContext());
        }
        try {
            org.vekendian.nexus.widget.Button button = new org.vekendian.nexus.widget.Button(this);
            button.setText("Fix it");
            button.setId(R.id.fix_it);
            button.setOnClickListener(this);
            setContentView(button);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        detectFilesLocation();
        CurrentThreadKeyboardView.flag6 = false;
        Tools.handleApplication(this);
        Window window = getWindow();
        if (window != null) {
            if (hardwareAccelerated) {
                window.addFlags(16777216);
            } else {
                window.clearFlags(16777216);
            }
        }
        FixThemeThemeContext.handleFrom(themedContext);
        ToolsHelper9.runG();
        startLogcatRecordingIfArmed();
        StringBuilder sb = new StringBuilder();
        if (Config.inVirtualSpace) {
            modeMarker = "$";
        } else {
            modeMarker = Config.vSpaceReal ? "@" : "#";
        }
        sb.append(modeMarker);
        sb.append(' ');
        sb.append(DHelper.getF(R.string.app_name));
        sb.append(' ');
        float unit = 1;
        sb.append((105.0f * unit) - 3.6f);
        sb.append(" (");
        sb.append((int) (((unit * 17071.5f) - 916.5f) + 0.5f));
        sb.append(") ");
        sb.append(hardwareAccelerated ? "HW" : "SW");
        setTitle(sb.toString());
        setupContentView();
        Tools.runStart();
        ContinueStartupTask startTask = new ContinueStartupTask(this, savedInstanceState);
        WriteHelper.getD(startTask + ": 10");
        ManualInstallHelper.handleBooleanExtra(startTask);
        WriteHelper.getD(startTask + ": 20");
    }

    @Override
    public void onDestroy() {
        if (isFinishing()) {
            cancelPermissionRestart();
        }
        setInForeground(false);
        clearFrontText();
        super.onDestroy();
        if (!this.installerMode && exitOnDestroy) {
            WriteHelper.getD("onDestroy(exit)");
            ServiceDialogHelper.runDelete();
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(this.installerMode ? "Installer: " : "");
            sb.append("onDestroy()");
            WriteHelper.getD(sb.toString());
        }
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        try {
            return super.onKeyUp(keyCode, event);
        } catch (IllegalStateException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public void onPause() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onPause()");
        WriteHelper.getD(sb.toString());
        setInForeground(false);
        if (!this.installerMode && MainService.instance != null && !MoreHelper.isU() && FloatWindowParams.floatingWindowsEnabled
                && org.vekendian.nexus.host.NexusMain.nexusPower
                && MainService.instance.hotPoint2 != null && MainService.instance.hotPoint2.isFlag2()) {
            MainService.instance.runE1();
        }
        super.onPause();
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onPostCreate()");
        WriteHelper.getD(sb.toString());
        super.onPostCreate(savedInstanceState);
    }

    @Override
    protected void onPostResume() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onPostResume()");
        WriteHelper.getD(sb.toString());
        setInForeground(true);
        attachStarter(true);
        org.vekendian.nexus.host.NexusMain.onPostResume(this);
        super.onPostResume();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        cancelPermissionRestart();
        if (permissions != null && grantResults != null) {
            int count = Math.min(permissions.length, grantResults.length);
            for (int i = 0; i < count; i++) {
                String permission = permissions[i];
                if (permission != null) {
                    WriteHelper.getD(permission + ": " + grantResults[i]);
                }
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        MoreHelper.runB();
    }

    @Override
    protected void onRestart() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onRestart()");
        WriteHelper.getD(sb.toString());
        setInForeground(true);
        attachStarter(true);
        super.onRestart();
    }

    /** Explicitly asks for the "Display over other apps" permission when it is missing. */
    void ensureOverlayPermissionPrompt() {
        if (this.overlayPermissionPrompted || Build.VERSION.SDK_INT < 23
                || Config.vSpaceReal || Config.inVirtualSpace) {
            return;
        }
        try {
            if (android.provider.Settings.canDrawOverlays(this)) {
                return;
            }
        } catch (Throwable t) {
            return;
        }
        this.overlayPermissionPrompted = true;
        try {
            KeyboardHelper.getBuilder2(this)
                    .setTitle(DHelper.getF(R.string.nexus_str_overlay_title))
                    .setMessage(DHelper.getF(R.string.nexus_str_overlay_msg))
                    .setCancelable(false)
                    .setPositiveButton(DHelper.getF(R.string.nexus_str_overlay_open),
                            new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    try {
                                        Intent intent = new Intent(
                                                android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                                Uri.parse("package:" + getPackageName()));
                                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(intent);
                                    } catch (Throwable e) {
                                        WriteHelper.getS("Failed open overlay settings", e);
                                    }
                                }
                            })
                    .setNegativeButton(DHelper.getF(R.string.nexus_str_later),
                            (DialogInterface.OnClickListener) null)
                    .show();
        } catch (Throwable e) {
            WriteHelper.getS("Failed show overlay permission prompt", e);
        }
    }

    @Override
    public void onResume() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onResume()");
        WriteHelper.getD(sb.toString());
        ManualInstallHelper.runG0();
        setInForeground(true);
        attachStarter(true);
        super.onResume();
        org.vekendian.nexus.host.NexusMain.onResume(this);
        if (MoreHelper.getInt() != 1) {
            MoreHelper.runC();
        }
        if (!this.installerMode) {
            ensureOverlayPermissionPrompt();
        }
        if (this.installerMode || MainService.instance == null) {
            return;
        }
        if (FloatWindowParams.floatingWindowsEnabled) {
            MainService.instance.runG1();
        } else if (MainService.instance.exitDialog == null) {
            postStartHotkeyDetection();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putParcelable("installer-state", ManualInstallHelper.getManualInstallRead());
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onStart() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onStart()");
        WriteHelper.getD(sb.toString());
        setInForeground(true);
        attachStarter(true);
        populateFrontText();
        super.onStart();
    }

    @Override
    public void onStop() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.installerMode ? "Installer: " : "");
        sb.append("onStop()");
        WriteHelper.getD(sb.toString());
        setInForeground(false);
        clearFrontText();
        super.onStop();
    }

    public void runPendingStartTask() {
        Runnable pendingTask = this.pendingStartTask;
        if (pendingTask != null) {
            pendingTask.run();
        }
    }

    public boolean isInForeground() {
        return this.inForeground;
    }

    /** Handles a choice in the "Fix it" troubleshooting dialog built by {@link MainActivity}. */
    static class FixItDialogClickListener implements DialogInterface.OnClickListener {

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        FixItDialogClickListener(org.vekendian.nexus.ui.activity.MainActivity activity) {
            this.rVar2 = activity;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            switch (which) {
                case 0:
                    ToolsHelper10.handleCommit(FloatWindowParams.floatingWindowsEnabled);
                    org.vekendian.nexus.ui.activity.MainActivity.restartApp();
                    break;
                case 1:
                    Config.getOption(R.id.selinux).intValue6 = (Config.intValue & 4) != 0 ? 0 : 1;
                    Config.save();
                    org.vekendian.nexus.ui.activity.MainActivity.restartApp();
                    break;
                case 2:
                    new FloatingWindowChecker(this.rVar2).showWindowTypePicker();
                    break;
                case 3:
                    Config.getOption(R.id.config_float_type).intValue6 = -1;
                    Config.getOption(R.id.config_float_flags).intValue6 = -1;
                    Config.save();
                    org.vekendian.nexus.ui.activity.MainActivity.restartApp();
                    break;
                case 4:
                    Config.getOption(R.id.config_use_notification).intValue6 = (Config.intValue2 & 256) != 0 ? 0 : 1;
                    Config.save();
                    org.vekendian.nexus.ui.activity.MainActivity.restartApp();
                    break;
                case 5:
                    Config.getOption(R.id.config_hot_key).showDialog();
                    break;
                case 6:
                    this.rVar2.editContextSource();
                    break;
                case 7:
                    Config.ignoredPromptsMask = 0L;
                    Config.save();
                    org.vekendian.nexus.ui.activity.MainActivity.restartApp();
                    break;
                case 8:
                    SettingsListAdapter.showSuConfig();
                    break;
                case 9:
                    org.vekendian.nexus.ui.activity.MainActivity.showRecordLogcatDialog();
                    break;
                case 10:
                    org.vekendian.nexus.ui.activity.MainActivity.showDebugInfo();
                    break;
                case 11:
                    Config.getOption(R.id.config_prevent_unload).showDialog();
                    break;
                case 12:
                    Config.getOption(R.id.config_acceleration).showDialog();
                    break;
                case 13:
                    Config.getOption(R.id.config_vspace_root).showDialog();
                    break;
                case 14:
                    Config.getOption(R.id.config_number_locale).showDialog();
                    break;
                default:
                    org.vekendian.nexus.ui.activity.MainActivity.restartApp();
                    break;
            }
        }
    }

    /** Stores the user's answer to the "odd virtual space" question and opens app-name settings on "yes". */
    static class OddVirtualSpaceClickListener implements DialogInterface.OnClickListener {

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        OddVirtualSpaceClickListener(org.vekendian.nexus.ui.activity.MainActivity activity) {
            this.rVar2 = activity;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            boolean confirmed = which == DialogInterface.BUTTON_POSITIVE;
            new ToolsHelper7().putInt("odd-vspace", confirmed ? 1 : 2).commit();
            if (confirmed) {
                SettingsListAdapter.showRestartPrompt();
            }
        }
    }

    /** Switches the main screen between its loader (0), installer (1) and starter (2) panels. */
    static class ShowStageTask implements Runnable {

        final int intValue;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        ShowStageTask(org.vekendian.nexus.ui.activity.MainActivity activity, int stage) {
            this.rVar2 = activity;
            this.intValue = stage;
        }

        @Override
        public void run() {
            View rootView = (View) this.rVar2.rootViewRef.get();
            if (rootView == null) {
                return;
            }
            View loaderView = rootView.findViewById(R.id.loader);
            if (loaderView != null) {
                loaderView.setVisibility(this.intValue == 0 ? View.VISIBLE : View.GONE);
            }
            View installerView = rootView.findViewById(R.id.installer);
            if (installerView != null) {
                installerView.setVisibility(this.intValue == 1 ? View.VISIBLE : View.GONE);
            }
            View starterView = rootView.findViewById(R.id.starter);
            if (starterView != null) {
                starterView.setVisibility(this.intValue == 2 ? View.VISIBLE : View.GONE);
            }
            if (this.intValue != 2) {
                return;
            }
            // Once started, the loader and installer panels are no longer needed.
            if (loaderView != null) {
                Tools.getParent3(loaderView);
            }
            if (installerView != null) {
                Tools.getParent3(installerView);
            }
        }
    }

    /** Starts hotkey detection in the running {@link MainService}. */
    static class StartHotkeyDetectionTask implements Runnable {
        StartHotkeyDetectionTask() {
        }

        @Override
        public void run() {
            MainService.instance.runE1();
        }
    }

    /** Opens Google's help page about moving apps off adopted (/mnt/expand) storage. */
    static class AdoptedStorageHelpClickListener implements DialogInterface.OnClickListener {
        AdoptedStorageHelpClickListener() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            try {
                org.vekendian.nexus.ui.activity.MainActivity.themedContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://support.google.com/android/answer/6088895")));
            } catch (Throwable e) {
                WriteHelper.getS("Failed call activity", e);
            }
        }
    }

    /** Arms logcat recording for the next launch and restarts the app. */
    static class ArmLogcatRecordingClickListener implements DialogInterface.OnClickListener {
        ArmLogcatRecordingClickListener() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Config.getOption(R.id.record_logcat).intValue6 = (int) (((1 * 16733.4f) - 578.4f) + 0.5f);
            Config.save();
            new ClickListenerP0(1400, true).onClick(null, 0);
        }
    }

    /** Background job that writes a header and then streams {@code logcat} output into the GG log file. */
    static class RecordLogcatTask implements Runnable {

        final String text;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        RecordLogcatTask(org.vekendian.nexus.ui.activity.MainActivity activity, String environmentInfo) {
            this.rVar2 = activity;
            this.text = environmentInfo;
        }

        @Override
        public void run() {
            String statusMessage;
            try {
                String logPath = org.vekendian.nexus.ui.activity.MainActivity.getLogcatFilePath();
                File file = new File(logPath);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                org.vekendian.nexus.ui.activity.MainActivity.writeLogcatHeader(fileOutputStream, logPath, this.text);
                Tools.handleChmod(file, 420);
                String command = "chmod 0644 " + logPath + " 2>&1 ; logcat -v threadtime -b main -b system *:V 2>&1 ; exit\n";
                if (logPath.contains("/emulated/0")) {
                    command = "chmod 0644 " + logPath.replace("/emulated/0", "/emulated/legacy") + " 2>&1 ; " + command;
                }
                java.lang.Process process = org.vekendian.nexus.core.GgNoopHelper.getProcess(command);
                InputStream inputStream = process.getInputStream();
                byte[] buffer = new byte[8192];
                if (Tools.isExitValue(process)) {
                    statusMessage = DHelper.getF(R.string.record_logcat) + ": " + DHelper.getF(R.string.error);
                } else {
                    statusMessage = DHelper.getF(R.string.record_logcat) + ": " + logPath;
                }
                Tools.handleJ1(statusMessage);
                while (!Thread.interrupted()) {
                    int len = inputStream.read(buffer);
                    if (len <= 0) {
                        if (len == -1 && Tools.isExitValue(process)) {
                            break;
                        }
                    } else {
                        fileOutputStream.write(buffer, 0, len);
                        fileOutputStream.flush();
                    }
                }
                fileOutputStream.close();
                Tools.handleJ1(DHelper.getF(R.string.record_logcat) + ": " + DHelper.getF(R.string.exit));
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                Tools.handleJ1(DHelper.getF(R.string.record_logcat) + "> " + DHelper.getF(R.string.error));
            }
        }
    }

    /** One-shot continuation of startup after the work-mode choice. */
    static class StartAfterWorkModeTask implements Runnable {

        private boolean alreadyRun = false;

        final Bundle bundle2;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        StartAfterWorkModeTask(org.vekendian.nexus.ui.activity.MainActivity activity, Bundle savedInstanceState) {
            this.rVar2 = activity;
            this.bundle2 = savedInstanceState;
        }

        @Override
        public void run() {
            WriteHelper.getD(this + ": 1200");
            if (this.alreadyRun) {
                WriteHelper.getD(this + ": already");
                return;
            }
            this.alreadyRun = true;
            this.rVar2.startServiceOrInstaller(this.bundle2);
        }
    }

    /** One-shot startup continuation run once the installer check has finished. */
    static class ContinueStartupTask implements Runnable {

        private boolean alreadyRun = false;

        final Bundle bundle2;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        ContinueStartupTask(org.vekendian.nexus.ui.activity.MainActivity activity, Bundle savedInstanceState) {
            this.rVar2 = activity;
            this.bundle2 = savedInstanceState;
        }

        @Override
        public void run() {
            WriteHelper.getD(this + ": 200");
            if (this.alreadyRun) {
                WriteHelper.getD(this + ": already");
                return;
            }
            this.alreadyRun = true;
            this.rVar2.continueStartup(this.bundle2);
        }
    }

    /** Deferred startup step queued while onboarding is in progress; resumes the root check. */
    static class DeferredRootCheckTask implements Runnable {

        final Bundle bundle2;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        DeferredRootCheckTask(org.vekendian.nexus.ui.activity.MainActivity activity, Bundle savedInstanceState) {
            this.rVar2 = activity;
            this.bundle2 = savedInstanceState;
        }

        @Override
        public void run() {
            this.rVar2.pendingStartTask = null;
            this.rVar2.checkRootThenStart(this.bundle2, false);
        }
    }

    /** Receives the root probe verdict and forwards it to the UI thread. */
    static class RootProbeCallback implements GgNoopCallback {

        final Bundle bundle2;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        RootProbeCallback(org.vekendian.nexus.ui.activity.MainActivity activity, Bundle savedInstanceState) {
            this.rVar2 = activity;
            this.bundle2 = savedInstanceState;
        }

        @Override
        public void handleA(int rootVerdict) {
            LooperHelper.handleRunnable3(new ApplyRootVerdictTask(this, this.rVar2, rootVerdict));
        }

        /** Applies a root probe verdict on the UI thread if the activity is still the live main activity. */
        static class ApplyRootVerdictTask implements Runnable {

            final org.vekendian.nexus.ui.activity.MainActivity rVar2;

            final int intValue;

            final RootProbeCallback mainActivityHelper2;

            ApplyRootVerdictTask(RootProbeCallback rootProbeCallback, org.vekendian.nexus.ui.activity.MainActivity activity, int rootVerdict) {
                this.mainActivityHelper2 = rootProbeCallback;
                this.rVar2 = activity;
                this.intValue = rootVerdict;
            }

            @Override
            public void run() {
                if (this.rVar2.isLiveMainActivity()) {
                    this.rVar2.onRootProbeVerdict(this.mainActivityHelper2.bundle2, this.intValue);
                    return;
                }
                WriteHelper.getD(this.rVar2 + ": drop root probe verdict " + this.intValue);
            }
        }

    }

    /** Handles the work-mode dialog: root continues startup, no-root explains alternatives, exit quits. */
    static class WorkModeClickListener implements DialogInterface.OnClickListener {

        final Runnable runnable2;

        final org.vekendian.nexus.ui.activity.MainActivity rVar2;

        WorkModeClickListener(org.vekendian.nexus.ui.activity.MainActivity activity, Runnable continueAction) {
            this.rVar2 = activity;
            this.runnable2 = continueAction;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which == 0) {
                final WorkModeClickListener self = this;
                org.vekendian.nexus.core.GgNoopHelper.resetProbe();
                org.vekendian.nexus.core.GgNoopHelper.handleStart(
                        new org.vekendian.nexus.core.GgNoopCallback() {
                            @Override
                            public void handleA(final int rootVerdict) {
                                org.vekendian.nexus.core.LooperHelper.handleRunnable3(new Runnable() {
                                    public void run() {
                                        if (rootVerdict == 1) {
                                            new ToolsHelper7().putInt("root-ok",
                                                    (int) (((1 * 23979.6f) - 7824.6f) + 0.5f)).commit();
                                            self.runnable2.run();
                                        } else {
                                            WriteHelper.getD("root request denied: " + rootVerdict);
                                        }
                                    }
                                });
                            }
                        });
                return;
            }
            if (which != 1) {
                new ClickListenerP0(1500).onClick(null, 0);
                return;
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(org.vekendian.nexus.ui.activity.MainActivity.themedContext).setMessage(DHelper.getF(R.string.how_no_root)).setCancelable(false).setPositiveButton(DHelper.getF(R.string.ok), new NoRootForumClickListener(this)));
            org.vekendian.nexus.ui.activity.MainActivity.showAdoptedStorageWarning();
        }

        /** Opens the forum topic about running GG without root in a virtual space, then exits. */
        static class NoRootForumClickListener implements DialogInterface.OnClickListener {

            final WorkModeClickListener workModeListener;

            NoRootForumClickListener(WorkModeClickListener mainActivityHowNoClickListener) {
                this.workModeListener = mainActivityHowNoClickListener;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                try {
                    org.vekendian.nexus.ui.activity.MainActivity.themedContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://github.com/vekendian/nexus/discussions")));
                } catch (Throwable e) {
                    WriteHelper.getS("Failed call activity", e);
                }
                new ClickListenerP0(1400).onClick(null, 0);
            }
        }

    }

}
