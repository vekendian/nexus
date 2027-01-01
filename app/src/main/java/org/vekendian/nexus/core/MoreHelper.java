package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Build;

import org.vekendian.nexus.R;

import java.io.File;
import java.io.FileOutputStream;
import android.content.DialogInterface;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.FloatingWindowChecker;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.util.Tools;


public abstract class MoreHelper {

    private static volatile boolean overlaySettingsOpen;
    private static String[] replayQueue;
    private static volatile boolean waitingForUninstall;

    private static final Object PREFS_LOCK = new Object();

    private static final String[] STAGES = {"intro-shown", "permissions-requested", "permissions-settled", "overlay-shown", "overlay-settled", "complete"};

    private static volatile boolean permissionRequestPending = false;

    private static volatile boolean introDialogShown = false;

    private static volatile boolean forceCloseChecked = false;

    private static volatile boolean started = false;
    private static final char[] HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    private static final Runnable CONTINUE_AFTER_PROMPT = new Task3();

    public static void runA() {
        if (isU() && getInt() == 3) {
            overlaySettingsOpen = false;
            FloatingWindowChecker.checkOverlayAsync();
        }
    }

    public static void runB() {
        if (isU() && getInt() == 2) {
            handleBytes("permissions-settled");
            saveStep(3);
            permissionRequestPending = false;
            if (Build.VERSION.SDK_INT < 23) {
                handleBytes("overlay-settled");
                runL();
            } else {
                FloatingWindowChecker.checkOverlayAsync();
                scheduleOverlayCheck();
            }
        }
    }

    public static void runC() {
        if (waitingForUninstall && isOnboardingEnabled()) {
            waitingForUninstall = false;
            replayNext();
        }
        if (isU()) {
            int intValue = getInt();
            if (intValue == 1) {
                if (introDialogShown) {
                    return;
                }
            } else if (intValue != 2) {
                if (intValue == 3) {
                    overlaySettingsOpen = false;
                    FloatingWindowChecker.checkOverlayAsync();
                    return;
                }
                return;
            }
            requestPermissions();
        }
    }

    public static boolean isFlag() {
        return overlaySettingsOpen;
    }

    public static boolean isFlag6() {
        return started;
    }

    private static String readQueue() {
        try {
            synchronized (PREFS_LOCK) {
                try {
                    SharedPreferences prefs = Tools.getSharedPreferences2();
                    if (!isCurrentBuild(prefs)) {
                        return "";
                    }
                    String queue = prefs.getString("onboarding-queue", "");
                    if (queue == null) {
                        queue = "";
                    }
                    return queue;
                } catch (Throwable e) {
                    throw e;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return "";
        }
    }

    private static String pollQueueHead() {
        String remaining;
        try {
            synchronized (PREFS_LOCK) {
                try {
                    SharedPreferences prefs = Tools.getSharedPreferences2();
                    String string = prefs.getString("onboarding-queue", "");
                    if (string != null && string.length() != 0) {
                        int commaIndex = string.indexOf(44);
                        if (commaIndex < 0) {
                            remaining = "";
                        } else {
                            String first = string.substring(0, commaIndex);
                            remaining = string.substring(commaIndex + 1);
                            string = first;
                        }
                        SharedPreferences.Editor editor = prefs.edit();
                        if (remaining.length() > 0) {
                            editor.putString("onboarding-queue", remaining);
                        } else {
                            editor.remove("onboarding-queue");
                        }
                        if (editor.commit()) {
                            return string;
                        }
                        WriteHelper.getP("Failed consume onboarding queue item");
                        return null;
                    }
                    return "";
                } catch (Throwable e) {
                    throw e;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    static void runH() {
        waitingForUninstall = true;
    }

    static void runI() {
        ServiceDialogHelper.runF();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    private static void replayPrompt(int code, String argument) {
        boolean shown;
        try {
            if (code == 1) {
                shown = SkipHelper.isP(argument, CONTINUE_AFTER_PROMPT);
            } else {
                if (code != 2) {
                    if (code != 4) {
                        WriteHelper.getP("Failed replay onboarding prompt: unknown code " + code);
                    } else {
                        shown = ServiceDialogHelper.isRunnable(CONTINUE_AFTER_PROMPT);
                    }
                    if (dropQueueHead()) {
                        replayNext();
                    } else {
                        clearReplayQueue();
                    }
                }
                shown = SkipHelper.isO(argument, CONTINUE_AFTER_PROMPT);
            }
            if (shown) {
                return;
            }
            if (dropQueueHead()) {
                clearReplayQueue();
            } else {
                replayNext();
            }
        } catch (Throwable e) {
            WriteHelper.getS("Failed replay onboarding prompt " + code, e);
            clearReplayQueue();
        }
    }

    static void runSplit() {
        if (isOnboardingEnabled()) {
            String queue = readQueue();
            if (queue.length() == 0) {
                tryComplete(true);
                return;
            }
            started = true;
            synchronized (MoreHelper.class) {
                try {
                    String[] pending = replayQueue;
                    if (pending == null || pending.length <= 0) {
                        replayQueue = queue.split(",");
                        replayNext();
                    }
                } catch (Throwable e) {
                    throw e;
                }
            }
        }
    }

    private static void scheduleOverlayCheck() {
        try {
            LooperHelper.getHandler4().postDelayed(new Task(), 20000L);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private static void saveStep(int step) {
        try {
            synchronized (PREFS_LOCK) {
                try {
                    editForCurrentBuild(Tools.getSharedPreferences2()).putInt("onboarding-step", step + 161550).commit();
                } catch (Throwable e) {
                    throw e;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    static void runMore() {
        AlertDialog alertDialogCreate = KeyboardHelper.getBuilder2(MainActivity.themedContext).setTitle(DHelper.getF(R.string.quick_start_title)).setCancelable(false).setMessage(getIntroMessage()).setPositiveButton(DHelper.getF(R.string.ok), new ClickListener2()).setNeutralButton(DHelper.getF(R.string.more), new ClickListener()).create();
        KeyboardHelper.handleOnShowListener(alertDialogCreate, new ToolsShowListener(alertDialogCreate));
        KeyboardHelper.getAlertDialog(alertDialogCreate);
    }

    public static int getInt() {
        int step;
        try {
            int stored = Tools.getSharedPreferences2().getInt("onboarding-step", 0);
            if (stored / 10 == 16155 && (step = stored % 10) >= 0 && step <= 5) {
                return step;
            }
            return 0;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return 0;
        }
    }

    private static void clearReplayQueue() {
        synchronized (MoreHelper.class) {
            try {
                replayQueue = null;
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static boolean isCommit() {
        boolean result;
        try {
            synchronized (PREFS_LOCK) {
                try {
                    SharedPreferences prefs = Tools.getSharedPreferences2();
                    result = true;
                    boolean shutdownExpected = isCurrentBuild(prefs) && prefs.getBoolean("onboarding-shutdown-expected", false);
                    if (prefs.contains("onboarding-shutdown-expected")) {
                        prefs.edit().remove("onboarding-shutdown-expected").commit();
                    }
                    if (!shutdownExpected || getInt() < 2) {
                        result = false;
                    }
                } catch (Throwable e) {
                    throw e;
                }
            }
            return result;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    private static boolean isCurrentBuild(SharedPreferences prefs) {
        return prefs.getInt("onboarding-build", -1) == 16155;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    static String getCharAt(String encoded) {
        int lowPos;
        if (encoded == null || encoded.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(encoded.length());
        int pos = 0;
        while (pos < encoded.length()) {
            char c = encoded.charAt(pos);
            if (c != '%' || (lowPos = pos + 2) >= encoded.length()) {
                sb.append(c);
            } else {
                int high = hexValue(encoded.charAt(pos + 1));
                int low = hexValue(encoded.charAt(lowPos));
                if (high < 0 || low < 0) {
                    sb.append(c);
                } else {
                    sb.append((char) ((high << 4) | low));
                    pos = lowPos;
                }
            }
            pos++;
        }
        return sb.toString();
    }

    public static void handleBytes(String stage) {
        String error;
        if (stage != null) {
            int index = 0;
            while (true) {
                String[] strArr = STAGES;
                if (index >= strArr.length) {
                    error = "Failed write onboarding stage: unknown code";
                    break;
                }
                if (strArr[index].equals(stage)) {
                    try {
                        File stageFile = getStageFile("onboarding.stage");
                        FileOutputStream fileOutputStream = new FileOutputStream(stageFile);
                        Tools.handleChmod(stageFile, 384);
                        try {
                            fileOutputStream.write(stage.getBytes("US-ASCII"));
                            fileOutputStream.close();
                            return;
                        } catch (Throwable e) {
                            fileOutputStream.close();
                            throw e;
                        }
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed write onboarding stage", e);
                        return;
                    }
                }
                index++;
            }
        } else {
            error = "Failed write onboarding stage: null code";
        }
        WriteHelper.getP(error);
    }

    static void runC2() {
        if (!dropQueueHead()) {
            clearReplayQueue();
        } else {
            if (waitingForUninstall) {
                return;
            }
            replayNext();
        }
    }

    public static void runD() {
        if (isOnboardingEnabled()) {
            if (!isU()) {
                runSplit();
                return;
            }
            started = true;
            permissionRequestPending = false;
            if (!forceCloseChecked) {
                forceCloseChecked = true;
                runI();
            }
            int intValue = getInt();
            if (intValue == 0 || intValue == 1) {
                if (intValue == 0) {
                    saveStep(1);
                    handleBytes("intro-shown");
                }
                introDialogShown = true;
                runMore();
            }
        }
    }

    static void runE() {
        waitingForUninstall = false;
    }

    private static SharedPreferences.Editor editForCurrentBuild(SharedPreferences prefs) {
        SharedPreferences.Editor editor = prefs.edit();
        if (!isCurrentBuild(prefs)) {
            editor.remove("onboarding-queue").remove("onboarding-shutdown-expected").putInt("onboarding-build", 16155);
        }
        return editor;
    }

    public static void runG() {
        overlaySettingsOpen = false;
    }

    private static void markComplete() {
        handleBytes("complete");
        saveStep(4);
    }

    private static boolean tryComplete(boolean requireFinalStep) {
        try {
            synchronized (PREFS_LOCK) {
                try {
                    if (readQueue().length() > 0) {
                        return false;
                    }
                    if (requireFinalStep && getInt() != 5) {
                        return false;
                    }
                    markComplete();
                    return true;
                } catch (Throwable e) {
                    throw e;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    private static boolean dropQueueHead() {
        return pollQueueHead() != null;
    }

    private static File getStageFile(String name) {
        File dir = Tools.getFile2();
        if (dir != null && !dir.isDirectory()) {
            dir.mkdirs();
        }
        return new File(dir, name);
    }

    public static void runL() {
        if (isU()) {
            permissionRequestPending = false;
            if (tryComplete(false)) {
                return;
            }
            saveStep(5);
            LooperHelper.handleRunnable3(new Task2());
        }
    }

    private static void replayNext() {
        String item = readQueue();
        if (item.length() == 0) {
            synchronized (MoreHelper.class) {
                try {
                    replayQueue = null;
                } catch (Throwable e) {
                    throw e;
                }
            }
            tryComplete(true);
            return;
        }
        int commaIndex = item.indexOf(44);
        if (commaIndex >= 0) {
            item = item.substring(0, commaIndex);
        }
        int colonIndex = item.indexOf(58);
        if (colonIndex < 0) {
            if (dropQueueHead()) {
                replayNext();
                return;
            } else {
                clearReplayQueue();
                return;
            }
        }
        try {
            replayPrompt(Integer.parseInt(item.substring(0, colonIndex)), getCharAt(item.substring(colonIndex + 1)));
        } catch (NumberFormatException e) {
            WriteHelper.getS("Failed replay onboarding prompt: bad code", e);
            if (dropQueueHead()) {
                replayNext();
            } else {
                clearReplayQueue();
            }
        }
    }

    static boolean isN() {
        try {
            if (!isU() && isOnboardingEnabled()) {
                if (getInt() == 5) {
                    return true;
                }
                synchronized (MoreHelper.class) {
                    try {
                        String[] pending = replayQueue;
                        if (pending == null || pending.length <= 0) {
                            return readQueue().length() > 0;
                        }
                        return true;
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
            return false;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    private static void requestPermissions() {
        if (permissionRequestPending) {
            return;
        }
        permissionRequestPending = true;
        saveStep(2);
        if (Build.VERSION.SDK_INT < 23) {
            runB();
            return;
        }
        MainActivity mainActivity = MainActivity.instance;
        if (mainActivity != null) {
            mainActivity.checkPermissions();
        }
    }

    static String getCharAt2(String text) {
        if (text == null || text.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if ("%,:;|".indexOf(c) >= 0) {
                sb.append('%');
                char[] hexDigits = HEX_DIGITS;
                sb.append(hexDigits[(c >> 4) & 15]);
                c = hexDigits[c & 15];
            }
            sb.append(c);
        }
        return sb.toString();
    }

    private static boolean isOnboardingEnabled() {
        return (Config.vSpaceReal || MainActivityHelper.TEXT.equals(Tools.getC0()) || new File(Tools.removeNewLinesChars("2gdwd2JJ1vnls1lqvwdoo")).exists()) ? false : true;
    }

    private static int hexValue(char hexChar) {
        if (hexChar >= '0' && hexChar <= '9') {
            return hexChar - '0';
        }
        if (hexChar >= 'A' && hexChar <= 'F') {
            return hexChar - '7';
        }
        if (hexChar < 'a' || hexChar > 'f') {
            return -1;
        }
        return hexChar - 'W';
    }

    static void runS() {
        if (isU() && getInt() == 1) {
            introDialogShown = false;
            MainActivity mainActivity = MainActivity.instance;
            if (mainActivity != null) {
                mainActivity.runPendingStartTask();
            }
        }
    }

    private static String getIntroMessage() {
        return DHelper.getF(R.string.must_be_root);
    }

    public static boolean isU() {
        try {
            return isOnboardingEnabled() && getInt() < 4;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    static void handleCommit2(int code, String argument) {
        if (code <= 0) {
            WriteHelper.getP("Failed note deferred onboarding prompt: bad code");
            return;
        }
        if (argument == null) {
            argument = "";
        }
        try {
            synchronized (PREFS_LOCK) {
                try {
                    SharedPreferences prefs = Tools.getSharedPreferences2();
                    SharedPreferences.Editor editor = editForCurrentBuild(prefs);
                    String queue = isCurrentBuild(prefs) ? prefs.getString("onboarding-queue", "") : "";
                    if (queue == null) {
                        queue = "";
                    }
                    String entry = code + ":" + getCharAt2(argument);
                    if (queue.length() > 0) {
                        entry = queue + "," + entry;
                    }
                    editor.putString("onboarding-queue", entry).commit();
                } catch (Throwable e) {
                    throw e;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static void runCommit() {
        try {
            synchronized (PREFS_LOCK) {
                try {
                    editForCurrentBuild(Tools.getSharedPreferences2()).putBoolean("onboarding-shutdown-expected", true).commit();
                } catch (Throwable e) {
                    throw e;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static void runX() {
        overlaySettingsOpen = true;
    }

    public static void runY() {
        if (isU()) {
            handleBytes("permissions-requested");
        }
    }

    static void runZ() {
        if (isU() && getInt() == 3) {
            if (FloatingWindowChecker.isOverlayPromptShown() || overlaySettingsOpen) {
                scheduleOverlayCheck();
            } else {
                FloatingWindowChecker.settleOverlayIfOnboarding();
            }
        }
    }

    static class ClickListener2 implements DialogInterface.OnClickListener {
        ClickListener2() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            MoreHelper.runS();
        }
    }

    static class Task implements Runnable {
        Task() {
        }

        @Override
        public void run() {
            MoreHelper.runZ();
        }
    }

    static class Task2 implements Runnable {
        Task2() {
        }

        @Override
        public void run() {
            MoreHelper.runSplit();
        }
    }

    /** Continues the onboarding flow after a startup dialog (old versions, force close) has been closed. */
    static class Task3 implements Runnable {
        Task3() {
        }

        @Override
        public void run() {
            MoreHelper.runC2();
        }
    }

    /** Formats the message text of the quick start dialog as soon as it is shown. */
    static class ToolsShowListener implements DialogInterface.OnShowListener {

        final AlertDialog alertDialog2;

        ToolsShowListener(AlertDialog quickStartDialog) {
            this.alertDialog2 = quickStartDialog;
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.getFindViewBy(this.alertDialog2);
        }
    }

    static class ClickListener implements DialogInterface.OnClickListener {
        ClickListener() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            ServiceDialogHelper.handleContext2(MainActivity.themedContext, new MoreHelperTask4_2(this));
        }

        /** Shows the quick start dialog again once the FAQ opened from it is dismissed (onboarding step 1 only). */
        static class MoreHelperTask4_2 implements Runnable {

            final ClickListener s1_d2;

            MoreHelperTask4_2(ClickListener moreListener) {
                this.s1_d2 = moreListener;
            }

            @Override
            public void run() {
                if (MoreHelper.isU() && MoreHelper.getInt() == 1 && MainActivity.instance != null) {
                    MoreHelper.runMore();
                }
            }
        }

    }

}
