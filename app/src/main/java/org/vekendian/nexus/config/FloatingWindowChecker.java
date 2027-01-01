package org.vekendian.nexus.config;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.AppOpsManager;
import android.app.UiAutomation;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

import org.vekendian.nexus.R;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Random;
import android.content.Intent;
import android.net.Uri;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.MoreHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper13;


/** Floating-window diagnostics: checks overlay permission, probes window types/flags and lets the user pick a working floating window configuration. */
public class FloatingWindowChecker implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnShowListener, View.OnTouchListener {

    /** Set once the plain test view received a click (the floating window accepts touches). */
    private static volatile boolean testViewClicked = false;

    private static View[] testViews = null;

    private static AlertDialog testDialog = null;

    /** The overlay probe failed earlier; a restart is offered once drawing works again. */
    private static boolean overlayWasBlocked = false;

    private static volatile Activity promptActivity = null;

    static volatile boolean overlayPromptShown = false;
    private static volatile DialogInterface promptDialog;
    private static int currentRequestId;

    Activity activity3;

    public FloatingWindowChecker(Activity activity) {
        this.activity3 = activity;
    }

    /** Adds a 1x1 overlay on the UI thread and waits up to 10 s: 1 = works, -1 = failed, 0 = no answer. */
    private static int probeOverlay(Activity activity) {
        try {
            WindowManager.LayoutParams params = new WindowManager.LayoutParams();
            params.type = FloatWindowParams.getWindowType();
            params.width = 1;
            params.height = 1;
            params.format = -2;
            params.flags = 312;
            if (Config.vSpaceReal && !Config.isVmosHost) {
                params.packageName = Config.vSpaceHostPackage;
            }
            int[] probeResult = {0};
            OverlayProbeTask probeTask = new OverlayProbeTask(activity, new View(activity), params, probeResult);
            synchronized (probeTask) {
                LooperHelper.handleRunnable3(probeTask);
                long deadline = SystemClock.uptimeMillis() + 10000;
                while (probeResult[0] == 0) {
                    long timeoutMillis = deadline - SystemClock.uptimeMillis();
                    if (timeoutMillis <= 0) {
                        break;
                    }
                    probeTask.wait(timeoutMillis);
                }
            }
            return probeResult[0];
        } catch (Throwable e) {
            WriteHelper.getS("Failed overlay probe", e);
            return 0;
        }
    }

    private static synchronized boolean isRequestStale(int requestId, boolean onboarding) {
        if (requestId != currentRequestId) {
            return true;
        }
        return onboarding && MoreHelper.isFlag();
    }

    static int classifyOverlayState(boolean canDrawOverlays, int probeResult) {
        if (canDrawOverlays) {
            return 0;
        }
        if (probeResult == 1) {
            return 1;
        }
        return probeResult == -1 ? 2 : 3;
    }

    static void dismissOverlayPrompt(Activity activity, DialogInterface dialogInterface) {
        synchronized (FloatingWindowChecker.class) {
            if (dialogInterface == null || promptDialog != dialogInterface) {
                return;
            }
            clearOverlayPrompt(activity);
            try {
                dialogInterface.dismiss();
            } catch (Throwable e) {
                WriteHelper.getS("Failed dismiss overlay prompt", e);
            }
        }
    }

    public static void settleOverlayIfOnboarding() {
        synchronized (FloatingWindowChecker.class) {
            if (isOverlayOnboardingStep()) {
                settleOverlayStep();
            }
        }
    }

    private static void settleOverlayStep() {
        dismissOverlayPromptAsync();
        MoreHelper.handleBytes("overlay-settled");
        MoreHelper.runL();
    }

    public static AlertDialog.Builder setFloatFailMessage(AlertDialog.Builder builder) {
        String appName = Config.vSpaceReal ? Config.vSpaceHostLabel : DHelper.getF(R.string.app_name);
        return builder.setCustomTitle(Tools.getView2(R.string.floating_window_fail)).setMessage(Tools.getConfigNumberLocale(Tools.getN1(R.string.float_prompt), appName, appName, appName, appName) + ":\nhttps://productforums.google.com/forum/#!topic/translate/1Pywh5vI1kE\n\n" + Tools.getN1(R.string.without_float) + ":\n" + Tools.removeNewLinesChars("kwwsv=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25730krz0wr0xvh0jdphjxdugldq0zlwkrxw0iordw0zlqgrz0jdphjxdugldq2")).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null);
    }

    private void showFloatFailedDialog() {
        AlertDialog.Builder builder = setFloatFailMessage(KeyboardHelper.getBuilder2(this.activity3));
        builder.setPositiveButton(DHelper.getF(R.string.site), new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf2:7360nqrzq0sureohpv2Bgr@ilqgFrpphqw)frpphqw@76<88"));
        if (Build.VERSION.SDK_INT >= 23) {
            builder.setNeutralButton(DHelper.getF(R.string.fix_it), new OverlayFixItListener(this));
        }
        LooperHelper.handleRunnable3(new ShowFloatFailDialogTask(this, builder));
    }

    private static void postDrawPermissionPrompt(Activity activity, boolean onboarding, int requestId) {
        LooperHelper.handleRunnable3(new OverlayPromptTask(activity, onboarding, requestId));
    }

    private void showTestView(View view, int size) {
        addTestWindow(view, size, FloatWindowParams.getWindowType(), FloatWindowParams.getWindowFlags() | 256, 0, 0);
    }

    /** Adds a square test window on the UI thread and blocks until it was added. */
    private void addTestWindow(View view, int size, int type, int flags, int x, int y) {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.type = type;
        params.width = size;
        params.height = size;
        params.format = -2;
        params.flags = flags;
        params.alpha = 1.0f;
        params.x = x;
        params.y = y;
        params.gravity = 51;
        AddTestWindowTask showTask = new AddTestWindowTask(this, view, params);
        synchronized (showTask) {
            try {
                LooperHelper.handleRunnable3(showTask);
                showTask.wait();
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
    }

    static int nextRequestId() {
        int requestId = currentRequestId;
        currentRequestId = requestId + 1;
        return requestId;
    }

    static boolean isActivityAlive(Activity activity) {
        if (activity == null || activity != MainActivity.instance || activity.isFinishing()) {
            return false;
        }
        return !activity.isDestroyed();
    }

    /** Settings.canDrawOverlays, additionally checked for the host package when running in a virtual space. */
    private static boolean canDrawOverlays(Context context) {
        boolean canDraw = Tools.isCanDrawOverlays(context);
        if (!canDraw || !Config.vSpaceReal) {
            return canDraw;
        }
        int uid = Process.myUid();
        try {
            Method method = Settings.class.getDeclaredMethod("isCallingPackageAllowedToDrawOverlays", Context.class, Integer.TYPE, String.class, Boolean.TYPE);
            method.setAccessible(true);
            Object allowed = method.invoke(null, context, Integer.valueOf(uid), Config.vSpaceHostPackage, Boolean.FALSE);
            if ((allowed instanceof Boolean) && !((Boolean) allowed).booleanValue()) {
                canDraw = false;
            }
            WriteHelper.getD("canDrawOverlays extended 1: " + allowed);
        } catch (Throwable e) {
            WriteHelper.getS("Failed check canDrawOverlays", e);
        }
        try {
            int opMode = ((AppOpsManager) context.getSystemService("appops")).checkOpNoThrow("android:system_alert_window", uid, Config.vSpaceHostPackage);
            boolean opAllowed = opMode == 0 || (opMode == 3 && Tools.getPackageManager2().checkPermission("android.permission.SYSTEM_ALERT_WINDOW", Config.vSpaceHostPackage) == 0);
            if (!opAllowed) {
                canDraw = false;
            }
            WriteHelper.getD("canDrawOverlays extended 2: " + opAllowed + ' ' + opMode);
        } catch (Throwable e) {
            WriteHelper.getS("Failed check canDrawOverlays", e);
        }
        return canDraw;
    }

    public static void checkOverlayAsync() {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        MainActivity activity = MainActivity.instance;
        if (activity == null) {
            return;
        }
        boolean onboarding = isOverlayOnboardingStep();
        int requestId;
        synchronized (FloatingWindowChecker.class) {
            requestId = currentRequestId;
        }
        new DaemonThread(new OverlayCheckTask(activity, onboarding, requestId), "CheckFloatingWindowAPI").start();
    }

    static void checkOverlay(Activity activity, boolean onboarding, int requestId) {
        try {
            boolean canDraw = canDrawOverlays(activity);
            WriteHelper.getD("canDrawOverlays: " + canDraw);
            int overlayState = classifyOverlayState(canDraw, canDraw ? 1 : probeOverlay(activity));
            if (!isActivityAlive(activity) || onboarding != isOverlayOnboardingStep() || isRequestStale(requestId, onboarding)) {
                return;
            }
            if (!onboarding) {
                promptActivity = null;
                overlayPromptShown = false;
            }
            if (overlayState != 2) {
                if (overlayState == 3) {
                    return;
                }
                if (isOverlayUsable(overlayState)) {
                    WriteHelper.getD("overlay usable by probe");
                    Tools.runH1();
                }
                if (!onboarding) {
                    if (overlayWasBlocked) {
                        overlayWasBlocked = false;
                        SettingsListAdapter.showRestartPrompt();
                    }
                    return;
                }
                synchronized (FloatingWindowChecker.class) {
                    if (isRequestCurrent(requestId, true)) {
                        overlayWasBlocked = false;
                        settleOverlayStep();
                    }
                }
                return;
            }
            overlayWasBlocked = true;
            if (!onboarding) {
                postDrawPermissionPrompt(activity, false, 0);
                return;
            }
            synchronized (FloatingWindowChecker.class) {
                if (!isRequestCurrent(requestId, true)) {
                    return;
                }
                if (promptActivity != activity) {
                    promptActivity = activity;
                    overlayPromptShown = true;
                    MoreHelper.handleBytes("overlay-shown");
                    postDrawPermissionPrompt(activity, true, requestId);
                } else if (!overlayPromptShown) {
                    settleOverlayStep();
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private void removeTestViews(boolean dismissDialog) {
        View[] views = testViews;
        if (views != null) {
            for (View view : views) {
                if (view != null) {
                    Tools.handleView7(view);
                }
            }
            testViews = null;
        }
        AlertDialog dialog = testDialog;
        if (!dismissDialog || dialog == null) {
            return;
        }
        Tools.handleClass(dialog);
        testDialog = null;
    }

    static void clearOverlayPrompt(Activity activity) {
        synchronized (FloatingWindowChecker.class) {
            if (promptActivity == activity) {
                promptActivity = null;
                overlayPromptShown = false;
                promptDialog = null;
            }
        }
    }

    static boolean registerOverlayPrompt(Activity activity, boolean onboarding, int requestId, DialogInterface dialogInterface) {
        synchronized (FloatingWindowChecker.class) {
            if (!onboarding) {
                return true;
            }
            if (!isRequestCurrent(requestId, true)) {
                clearOverlayPrompt(activity);
                return false;
            }
            promptDialog = dialogInterface;
            return true;
        }
    }

    static boolean isRequestCurrent(int requestId, boolean onboarding) {
        return !isRequestStale(requestId, onboarding) && onboarding == isOverlayOnboardingStep();
    }

    static void dismissOverlayPromptAsync() {
        Activity activity;
        DialogInterface dialogInterface;
        synchronized (FloatingWindowChecker.class) {
            activity = promptActivity;
            dialogInterface = promptDialog;
        }
        if (dialogInterface == null) {
            return;
        }
        LooperHelper.handleRunnable3(new DismissOverlayPromptTask(activity, dialogInterface));
    }

    private int randomMidColor(Random random) {
        return Color.rgb(random.nextInt(127) + 64, random.nextInt(127) + 64, random.nextInt(127) + 64);
    }

    private void injectMotionEvent(MotionEvent motionEvent, boolean sync) {
        if (ToolsHelper13.toolsHelper13 == null) {
            return;
        }
        ToolsHelper13.toolsHelper13.sendPointerSync(motionEvent);
        UiAutomation uiAutomation = ToolsHelper13.toolsHelper13.getUiAutomation();
        if (uiAutomation != null) {
            uiAutomation.injectInputEvent(motionEvent, sync);
        }
    }

    static boolean isOverlayOnboardingStep() {
        return MoreHelper.isU() && MoreHelper.getInt() == 3;
    }

    public static boolean isOverlayPromptShown() {
        return isOverlayOnboardingStep() && overlayPromptShown;
    }

    static boolean isOverlayUsable(int overlayState) {
        return overlayState == 0 || overlayState == 1;
    }

    /** Taps the screen at (x, y) via "input tap" and via instrumentation-injected touch events. */
    public void sendTap(int x, int y) {
        try {
            if (GgNoop.never) {
                throw new IOException();
            }
            Tools.isBooleanValue(Tools.getProcess(new String[]{"input", "tap", Integer.toString(x), Integer.toString(y)}), 15);
        } catch (IOException e) {
            WriteHelper.getS("sendClick", e);
        }
        long now = SystemClock.uptimeMillis();
        float touchX = x;
        float touchY = y;
        MotionEvent down = MotionEvent.obtain(now, now, 0, touchX, touchY, 0);
        MotionEvent up = MotionEvent.obtain(now, now, 1, touchX, touchY, 0);
        down.setSource(4098);
        up.setSource(4098);
        injectMotionEvent(down, true);
        injectMotionEvent(up, true);
        down.recycle();
        up.recycle();
    }

    public void showWindowTypePicker() {
        AlertDialog dialog = KeyboardHelper.getBuilder2(this.activity3).setNegativeButton(DHelper.getF(R.string.cancel), this).setCancelable(true).create();
        dialog.setOnDismissListener(this);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(true);
        dialog.setOnShowListener(this);
        testDialog = dialog;
        LooperHelper.handleRunnable3(new ShowWindowTypeDialogTask(this, dialog));
    }

    /** Shows a floating test square, taps its center and reports whether the tap reached it. */
    void checkClickThrough() {
        try {
            int color = randomMidColor(Tools.RANDOM);
            int size = (int) Tools.getDisplayMetrics(128.0f);
            View view = new View(MainService.context);
            view.setBackgroundColor(color);
            view.setOnClickListener(this);
            try {
                showTestView(view, size);
                Thread.sleep(1000L);
                int[] outLocation = {0, 0};
                view.getLocationOnScreen(outLocation);
                int halfSize = size >> 1;
                sendTap(outLocation[0] + halfSize, outLocation[1] + halfSize);
                Thread.sleep(1000L);
                Tools.handleView7(view);
                if (testViewClicked) {
                    Tools.handleH1(R.string.check_success);
                } else {
                    showFloatFailedDialog();
                }
            } catch (Throwable e) {
                Tools.handleView7(view);
                throw e;
            }
        } catch (Throwable e) {
            WriteHelper.getL("Failed check floating window", e);
        }
    }

    /** Fills the screen with one test view per window type (2000+) and flag set; tapping one selects it. */
    void showAllWindowTypes() {
        View[] views = null;
        try {
            Random random = Tools.RANDOM;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) Tools.getContext2().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int cellSize = Tools.getH();
            int columns = ((displayMetrics.widthPixels / cellSize) / 2) * 2;
            int cellCount = (displayMetrics.heightPixels / cellSize) * columns;
            int viewCount = cellCount > 100 ? 100 : cellCount;
            WriteHelper.getD("checkAll: " + cellSize + "; " + columns + "; " + viewCount + "; " + cellSize + "; " + displayMetrics);
            int halfCount = viewCount / 2;
            int halfColumns = columns / 2;
            views = new View[viewCount];
            int index = 0;
            while (index < viewCount) {
                try {
                    boolean firstHalf = index / halfCount == 0;
                    int windowType = (index % halfCount) + 2000;
                    int windowFlags = (firstHalf ? 0 : 32) | 8;
                    int color = randomMidColor(random);
                    Context applicationContext = MainService.context.getApplicationContext();
                    String label = Integer.toString(index % halfCount) + (firstHalf ? "" : "'");
                    WindowTypeTestView testView = new WindowTypeTestView(applicationContext, label, windowType, windowFlags);
                    testView.setBackgroundColor(color);
                    testView.setOnClickListener(this);
                    try {
                        addTestWindow(testView, cellSize, windowType, windowFlags, ((index % halfColumns) + (firstHalf ? 0 : halfColumns)) * cellSize, ((index % halfCount) / halfColumns) * cellSize);
                        views[index] = testView;
                    } catch (Throwable e) {
                        WriteHelper.getL("Failed show: " + windowType, e);
                    }
                    index++;
                } catch (Throwable e) {
                    // Note: the index is not advanced here (kept as in the original build).
                    WriteHelper.getL("Failed checkAll floating window", e);
                    removeTestViews(false);
                    testViews = views;
                }
            }
        } catch (Throwable ignored) {
        }
        removeTestViews(false);
        testViews = views;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        removeTestViews(true);
    }

    @Override
    public void onClick(View v) {
        WriteHelper.getG("TestButton: onClick for " + v, new RuntimeException());
        if (!(v instanceof WindowTypeTestView)) {
            testViewClicked = true;
            return;
        }
        WindowTypeTestView view = (WindowTypeTestView) v;
        WriteHelper.getD("onClick for " + view.text);
        Config.getOption(R.id.config_float_type).intValue6 = view.intValue;
        Config.getOption(R.id.config_float_flags).intValue6 = view.intValue2;
        Config.save();
        removeTestViews(true);
        MainActivity.restartApp();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        removeTestViews(true);
    }

    @Override
    public void onShow(DialogInterface dialog) {
        new DaemonThread(new ShowAllWindowTypesTask(this), "ChangeFloatingWindow").start();
    }

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        WriteHelper.getG("dbg: " + v + ' ' + event, new RuntimeException());
        return false;
    }

    public void checkClickThroughAsync() {
        new DaemonThread(new ClickThroughCheckTask(this), "CheckFloatingWindow").start();
    }

    /** "Fix it" button: opens the system overlay-permission settings for the app (or the virtual-space host). */
    static class OverlayFixItListener implements DialogInterface.OnClickListener {

        final FloatingWindowChecker zVar2;

        OverlayFixItListener(FloatingWindowChecker checker) {
            this.zVar2 = checker;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            String packageName = Config.vSpaceReal ? Config.vSpaceHostPackage : Tools.getC0();
            intent.setData(Uri.parse("package:" + packageName));
            this.zVar2.activity3.startActivity(intent);
        }
    }

    /** UI-thread probe that adds and removes a 1x1 overlay view and reports success/failure to the waiting thread. */
    static class OverlayProbeTask implements Runnable {

        final Activity activity2;

        final View probeView;

        final WindowManager.LayoutParams windowManager$LayoutParams2;

        final int[] intArray;

        OverlayProbeTask(Activity activity, View view, WindowManager.LayoutParams params, int[] result) {
            this.activity2 = activity;
            this.probeView = view;
            this.windowManager$LayoutParams2 = params;
            this.intArray = result;
        }

        @Override
        public void run() {
            try {
                WindowManager windowManager = this.activity2.getWindowManager();
                windowManager.addView(this.probeView, this.windowManager$LayoutParams2);
                try {
                    windowManager.removeView(this.probeView);
                    this.intArray[0] = 1;
                    synchronized (this) {
                        notify();
                    }
                } catch (Throwable probeError) {
                    try {
                        WriteHelper.getS("Failed overlay probe", probeError);
                        this.intArray[0] = -1;
                        try {
                            windowManager.removeView(this.probeView);
                        } catch (Throwable e) {
                            WriteHelper.getS("Failed remove overlay probe", e);
                        }
                    } finally {
                        synchronized (this) {
                            notify();
                        }
                    }
                }
            } catch (Throwable ignored) {
                // addView failed: the result stays 0 and the waiting thread times out.
            }
        }
    }

    /** Background task running the floating window click check. */
    static class ClickThroughCheckTask implements Runnable {

        final FloatingWindowChecker zVar2;

        ClickThroughCheckTask(FloatingWindowChecker checker) {
            this.zVar2 = checker;
        }

        @Override
        public void run() {
            this.zVar2.checkClickThrough();
        }
    }

    /** UI-thread task showing the floating window test dialog. */
    static class ShowWindowTypeDialogTask implements Runnable {

        final AlertDialog alertDialog2;

        final FloatingWindowChecker zVar2;

        ShowWindowTypeDialogTask(FloatingWindowChecker checker, AlertDialog alertDialog) {
            this.zVar2 = checker;
            this.alertDialog2 = alertDialog;
        }

        @Override
        public void run() {
            try {
                KeyboardHelper.handleShow(this.alertDialog2);
            } catch (Throwable e) {
                WriteHelper.getL("Failed show dialog: " + this.alertDialog2, e);
            }
        }
    }

    /** Background task that shows all floating window type/flag test views. */
    static class ShowAllWindowTypesTask implements Runnable {

        final FloatingWindowChecker zVar2;

        ShowAllWindowTypesTask(FloatingWindowChecker checker) {
            this.zVar2 = checker;
        }

        @Override
        public void run() {
            this.zVar2.showAllWindowTypes();
        }
    }

    /** Background task checking whether the app can draw overlays. */
    static class OverlayCheckTask implements Runnable {

        final Activity activity2;

        final boolean flag;

        final int intValue;

        OverlayCheckTask(Activity activity, boolean onboarding, int requestId) {
            this.activity2 = activity;
            this.flag = onboarding;
            this.intValue = requestId;
        }

        @Override
        public void run() {
            FloatingWindowChecker.checkOverlay(this.activity2, this.flag, this.intValue);
        }
    }

    /** UI-thread task dismissing the overlay permission prompt. */
    static class DismissOverlayPromptTask implements Runnable {

        final Activity activity2;

        final DialogInterface dialogInterface2;

        DismissOverlayPromptTask(Activity activity, DialogInterface dialogInterface) {
            this.activity2 = activity;
            this.dialogInterface2 = dialogInterface;
        }

        @Override
        public void run() {
            FloatingWindowChecker.dismissOverlayPrompt(this.activity2, this.dialogInterface2);
        }
    }

    /** UI-thread task adding a floating test view to the window manager, then waking the waiting thread. */
    static class AddTestWindowTask implements Runnable {

        final View view2;

        final WindowManager.LayoutParams windowManager$LayoutParams2;

        final FloatingWindowChecker zVar2;

        AddTestWindowTask(FloatingWindowChecker checker, View view, WindowManager.LayoutParams params) {
            this.zVar2 = checker;
            this.view2 = view;
            this.windowManager$LayoutParams2 = params;
        }

        @Override
        public void run() {
            try {
                Tools.handleView5(this.view2, this.windowManager$LayoutParams2);
            } catch (Throwable e) {
                WriteHelper.getL("Failed show test view(" + this.windowManager$LayoutParams2.type + ", " + this.windowManager$LayoutParams2.flags + "): " + this.view2 + "; " + this.windowManager$LayoutParams2, e);
            }
            synchronized (this) {
                notify();
            }
        }
    }

    /** UI-thread task showing the "floating window failed" help dialog. */
    static class ShowFloatFailDialogTask implements Runnable {

        final AlertDialog.Builder alertDialog$Builder2;

        final FloatingWindowChecker zVar2;

        ShowFloatFailDialogTask(FloatingWindowChecker checker, AlertDialog.Builder builder) {
            this.zVar2 = checker;
            this.alertDialog$Builder2 = builder;
        }

        @Override
        public void run() {
            try {
                AlertDialog dialog = this.alertDialog$Builder2.create();
                KeyboardHelper.handleShow(dialog);
                Tools.getFindViewBy(dialog);
            } catch (Throwable e) {
                WriteHelper.getL("Failed show float dialog", e);
            }
        }
    }

    /** UI-thread task that shows the "enable draw over other apps" prompt if the activity is still alive. */
    static class OverlayPromptTask implements Runnable {

        final Activity activity2;

        final boolean flag;

        final int intValue;

        OverlayPromptTask(Activity activity, boolean onboarding, int requestId) {
            this.activity2 = activity;
            this.flag = onboarding;
            this.intValue = requestId;
        }

        @Override
        public void run() {
            try {
                synchronized (FloatingWindowChecker.class) {
                    if (!FloatingWindowChecker.isActivityAlive(this.activity2) || (this.flag && !FloatingWindowChecker.isRequestCurrent(this.intValue, true))) {
                        FloatingWindowChecker.clearOverlayPrompt(this.activity2);
                        return;
                    }
                    AlertDialog dialog = KeyboardHelper.getBuilder2(this.activity2).setCustomTitle(Tools.getView2(R.string.floating_window_fail)).setMessage(R.string.enable_draw_perm).setNegativeButton(DHelper.getF(R.string.skip), new OverlayPromptSkipListener(this)).setPositiveButton(DHelper.getF(R.string.ok), new OverlayPromptOpenSettingsListener(this)).create();
                    KeyboardHelper.handleOnDismissListener(dialog, new OverlayPromptDismissListener(this));
                    if (FloatingWindowChecker.registerOverlayPrompt(this.activity2, this.flag, this.intValue, dialog)) {
                        KeyboardHelper.handleShow(dialog);
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed show float dialog", e);
                FloatingWindowChecker.clearOverlayPrompt(this.activity2);
                if (this.flag && FloatingWindowChecker.isOverlayOnboardingStep()) {
                    FloatingWindowChecker.settleOverlayIfOnboarding();
                }
            }
        }

        /** "Skip" button of the draw-over-apps permission prompt: settles onboarding without the permission. */
        static class OverlayPromptSkipListener implements DialogInterface.OnClickListener {

            final OverlayPromptTask configFloatEnableDrawTask;

            OverlayPromptSkipListener(OverlayPromptTask configFloatEnableDrawTask) {
                this.configFloatEnableDrawTask = configFloatEnableDrawTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (FloatingWindowChecker.isOverlayOnboardingStep()) {
                    FloatingWindowChecker.settleOverlayIfOnboarding();
                }
            }
        }

        /** Clears the "overlay prompt shown" state when the draw-over-apps permission prompt is dismissed. */
        static class OverlayPromptDismissListener implements DialogInterface.OnDismissListener {

            final OverlayPromptTask configFloatEnableDrawTask;

            OverlayPromptDismissListener(OverlayPromptTask configFloatEnableDrawTask) {
                this.configFloatEnableDrawTask = configFloatEnableDrawTask;
            }

            @Override
            public void onDismiss(DialogInterface dialog) {
                if (FloatingWindowChecker.isOverlayOnboardingStep()) {
                    FloatingWindowChecker.overlayPromptShown = false;
                }
            }
        }

        /** "OK" button of the draw-over-apps prompt: opens the system overlay-permission settings. */
        static class OverlayPromptOpenSettingsListener implements DialogInterface.OnClickListener {

            final OverlayPromptTask configFloatEnableDrawTask;

            OverlayPromptOpenSettingsListener(OverlayPromptTask configFloatEnableDrawTask) {
                this.configFloatEnableDrawTask = configFloatEnableDrawTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                boolean onboarding;
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent.setData(Uri.parse("package:" + Tools.getC0()));
                synchronized (FloatingWindowChecker.class) {
                    onboarding = FloatingWindowChecker.isOverlayOnboardingStep();
                    if (onboarding) {
                        // Invalidate pending overlay checks: the user is going to the settings screen.
                        FloatingWindowChecker.nextRequestId();
                        MoreHelper.runX();
                    }
                }
                try {
                    this.configFloatEnableDrawTask.activity2.startActivityForResult(intent, 0);
                } catch (Throwable e) {
                    WriteHelper.getL("Failed call intent", e);
                    if (onboarding) {
                        MoreHelper.runG();
                    }
                }
            }
        }

    }

}
