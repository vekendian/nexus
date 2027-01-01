package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;


import java.lang.ref.WeakReference;
import java.util.ArrayList;
import android.view.MotionEvent;

import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.widget.ImageView;
import org.vekendian.nexus.widget.TextView;


/**
 * "Show app" button: while pressed, GG windows and overlays turn transparent so the game is visible.
 * Also manages the overlay copies of the main GG views and the watermark.
 */
public class ShowApp extends ImageView {
    private static ArrayList windowStates = new ArrayList();

    WindowManager.LayoutParams layoutParams;

    WindowManager.LayoutParams layoutParams2;

    TextView textView2;

    WindowManager.LayoutParams layoutParams3;

    volatile boolean flag2;

    volatile boolean flag3;

    volatile View view3;
    volatile View view4;
    volatile View view2;
    final Runnable runnable;

    public ShowApp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flag2 = false;
        this.flag3 = false;
        this.view3 = null;
        this.view4 = null;
        this.view2 = null;
        if (!isInEditMode()) {
            TextView watermark = new TextView(getContext());
            this.textView2 = watermark;
            try {
                watermark.setGravity(17);
            } catch (NoSuchMethodError e) {
                WriteHelper.getThrowable(e);
            }
            watermark.setText(Tools.removeNewLinesChars("kwws=22jdphjxdugldq1qhw2grzqordg"));
            watermark.setBackgroundColor(-16777216);
            WindowManager.LayoutParams overlayParams = new WindowManager.LayoutParams();
            this.layoutParams2 = overlayParams;
            overlayParams.type = FloatWindowParams.getSystemAlertWindowType();
            overlayParams.width = -2;
            overlayParams.height = -2;
            overlayParams.format = -2;
            overlayParams.gravity = 51;
            overlayParams.x = -10000;
            overlayParams.y = -10000;
            overlayParams.flags = 8;
            WindowManager.LayoutParams selfParams = new WindowManager.LayoutParams();
            this.layoutParams = selfParams;
            selfParams.type = FloatWindowParams.getSystemAlertWindowType();
            selfParams.width = (int) Tools.getDisplayMetrics(60.0f);
            selfParams.height = (int) Tools.getDisplayMetrics(20.0f);
            selfParams.format = -2;
            selfParams.gravity = 51;
            selfParams.x = 10000;
            selfParams.y = 10000;
            selfParams.flags = 264;
            WindowManager.LayoutParams watermarkParams = new WindowManager.LayoutParams();
            this.layoutParams3 = watermarkParams;
            watermarkParams.type = FloatWindowParams.getWindowType();
            watermarkParams.width = -2;
            watermarkParams.height = -2;
            watermarkParams.format = -2;
            watermarkParams.gravity = 49;
            watermarkParams.x = 0;
            watermarkParams.y = -1000;
            watermarkParams.flags = 24;
            setOnTouchListener(new TouchListener(this));
        }
        this.runnable = new Task3(this);
    }

    /** Remembers window (replacing a previous entry) with its dim settings; stale windows are dropped. */
    public static void handleClear(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        ArrayList<Helper> oldStates = windowStates;
        ArrayList newStates = new ArrayList();
        for (Helper state : oldStates) {
            Window stateWindow = (Window) state.weakReference2.get();
            if (stateWindow != null && stateWindow != window) {
                newStates.add(state);
            }
        }
        newStates.add(new Helper(new WeakReference(window), (attributes.flags & 2) != 0, attributes.dimAmount));
        windowStates = newStates;
        oldStates.clear();
        oldStates.trimToSize();
    }

    private void setViewAlpha(View view, float alpha) {
        if (view == null)
            return;
        try {
            view.setAlpha(alpha);
        } catch (Throwable e) {
            WriteHelper.getS("Failed set transparency", e);
        }
    }

    public void handlePostDelayed(boolean immediately) {
        if (immediately) {
            runE();
        } else {
            LooperHelper.getHandler4().postDelayed(this.runnable, 2000L);
        }
        LooperHelper.handleRunnable3(new Task2(this, immediately));
    }

    /** Removes an overlay view from the window manager; true on success. */
    boolean isView(View view) {
        if (view == null)
            return false;
        try {
            if (view instanceof FloatPanel)
                ((FloatPanel) view).runE();
            else
                Tools.handleView8(view);
            return true;
        } catch (Throwable e) {
            WriteHelper.getS("Failed remove view " + view, e);
            return false;
        }
    }

    public void runC() {
        runE();
        LooperHelper.handleRunnable3(new Task(this));
    }

    public void runD() {
        LooperHelper.handleRunnable3(new Task7(this));
    }

    public void runE() {
        LooperHelper.handleRunnable3(new MainServiceTask(this));
    }

    void handleView(View view) {
        if (view == null)
            return;
        if (isView(view))
            this.view3 = null;
        if (isView(this.view4))
            this.view4 = null;
    }

    public void runG() {
        LooperHelper.handleRunnable3(new Task4(this));
    }

    /** Makes every registered GG window and overlay transparent (true) or restores it (false). */
    void handleAttributes(boolean transparent) {
        for (Object item : windowStates) {
            Helper state = (Helper) item;
            Window window = (Window) state.weakReference2.get();
            if (window == null)
                continue;
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.alpha = transparent ? 0.0f : 1.0f;
                if (state.flag) {
                    // FLAG_DIM_BEHIND (2) is dropped while transparent and restored with its amount.
                    attributes.flags = transparent ? attributes.flags & (-3) : attributes.flags | 2;
                    attributes.dimAmount = transparent ? 0.0f : state.floatValue;
                }
                window.setAttributes(attributes);
            } catch (Throwable e) {
                WriteHelper.getS("Failed set transparency", e);
            }
        }
        float alpha = transparent ? 0.0f : 1.0f;
        if (this.flag2) {
            setViewAlpha(this.textView2, alpha);
        }
        setViewAlpha(this.view3, alpha);
        setViewAlpha(this.view4, alpha);
        setViewAlpha(this.view2, alpha);
    }

    public void runK() {
        runO();
        runN();
        LooperHelper.handleRunnable3(new Task8(this));
    }

    /** Adds an overlay view to the window manager (opaque); true if it was added, even if setAlpha failed. */
    boolean isAlpha(View view, WindowManager.LayoutParams params) {
        if (view == null)
            return false;
        boolean added = false;
        try {
            if (view instanceof FloatPanel)
                ((FloatPanel) view).runM();
            else
                Tools.handleView6(view, params);
            added = true;
            view.setAlpha(1.0f);
            return true;
        } catch (Throwable e) {
            WriteHelper.getS("Failed add view " + view, e);
            return added;
        }
    }

    public void runM() {
        if (this.view3 == null) {
            runO();
        }
        if (this.view2 == null) {
            runN();
        }
        LooperHelper.handleRunnable3(new Task9(this));
    }

    public void runN() {
        LooperHelper.handleRunnable3(new Task6(this));
    }

    public void runO() {
        LooperHelper.handleRunnable3(new Task5(this));
    }

    public void runP() {
        if (this.view3 != null) {
            runO();
        }
        if (this.view2 != null) {
            runN();
        }
        if (this.flag3) {
            runK();
        }
    }

    /** Saved state of a GG window: weak window reference and its original dim-behind settings. */
    static class Helper {

        WeakReference weakReference2;

        boolean flag;

        float floatValue;

        public Helper(WeakReference windowRef, boolean dimBehind, float dimAmount) {
            this.weakReference2 = windowRef;
            this.flag = dimBehind;
            this.floatValue = dimAmount;
        }
    }

    /** Removes the main view overlays unless the main view and the exit dialog are both present. */
    static class MainServiceTask implements Runnable {

        final ShowApp showApp2;

        MainServiceTask(ShowApp showApp) {
            this.showApp2 = showApp;
        }

        @Override
        public void run() {
            View view = this.showApp2.view3;
            if (view == null)
                return;
            if (MainService.instance.view7 == null || MainService.instance.exitDialog == null)
                this.showApp2.handleView(view);
        }
    }

    /** Removes the watermark overlay if it is shown. */
    static class Task implements Runnable {

        final ShowApp showApp2;

        Task(ShowApp showApp) {
            this.showApp2 = showApp;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp2;
            if (showApp.flag2 && showApp.isView(showApp.textView2))
                showApp.flag2 = false;
        }
    }

    /** Removes the ShowApp button overlay and, unless immediately, the secondary main view overlay. */
    static class Task2 implements Runnable {

        final boolean flag;

        final ShowApp showApp3;

        Task2(ShowApp showApp, boolean immediately) {
            this.showApp3 = showApp;
            this.flag = immediately;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp3;
            if (showApp.isView(showApp))
                showApp.flag3 = false;
            if (this.flag)
                return;
            if (showApp.isView(showApp.view4))
                showApp.view4 = null;
        }
    }

    /** Delayed removal of the main view overlays (ShowApp.runE). */
    static class Task3 implements Runnable {

        final ShowApp showApp2;

        Task3(ShowApp showApp) {
            this.showApp2 = showApp;
        }

        @Override
        public void run() {
            this.showApp2.runE();
        }
    }

    /** Shows the main view overlays for two seconds when none is shown. */
    static class Task4 implements Runnable {

        final ShowApp showApp2;

        Task4(ShowApp showApp) {
            this.showApp2 = showApp;
        }

        @Override
        public void run() {
            if (this.showApp2.view3 != null)
                return;
            this.showApp2.runO();
            LooperHelper.getHandler4().postDelayed(this.showApp2.runnable, 2000L);
        }
    }

    /** Re-creates the overlays of the main GG view and, when the exit dialog is open, of its companion view. */
    static class Task5 implements Runnable {

        final ShowApp showApp4;

        Task5(ShowApp showApp) {
            this.showApp4 = showApp;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp4;
            LooperHelper.getHandler4().removeCallbacks(showApp.runnable);
            showApp.handleView(showApp.view3);
            MainService mainService = MainService.instance;
            if (mainService == null)
                return;
            View mainView = mainService.view7;
            if (mainView == null)
                return;
            View secondaryView = mainService.view9;
            if (secondaryView != null && MainService.instance.exitDialog != null && showApp.isAlpha(secondaryView, showApp.layoutParams2))
                showApp.view4 = secondaryView;
            if (showApp.isAlpha(mainView, showApp.layoutParams2))
                showApp.view3 = mainView;
        }
    }

    /** Re-creates the overlay copy of MainService.view11. */
    static class Task6 implements Runnable {

        final ShowApp showApp3;

        Task6(ShowApp showApp) {
            this.showApp3 = showApp;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp3;
            if (showApp.isView(showApp.view2))
                showApp.view2 = null;
            MainService mainService = MainService.instance;
            if (mainService == null)
                return;
            View view = mainService.view11;
            if (showApp.isAlpha(view, showApp.layoutParams2))
                showApp.view2 = view;
        }
    }

    /** Removes the overlay copy of MainService.view11. */
    static class Task7 implements Runnable {

        final ShowApp showApp2;

        Task7(ShowApp showApp) {
            this.showApp2 = showApp;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp2;
            if (showApp.isView(showApp.view2))
                showApp.view2 = null;
        }
    }

    /** Re-adds the ShowApp button itself as an overlay. */
    static class Task8 implements Runnable {

        final ShowApp showApp3;

        Task8(ShowApp showApp) {
            this.showApp3 = showApp;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp3;
            if (showApp.flag3 && showApp.isView(showApp))
                showApp.flag3 = false;
            if (showApp.isAlpha(showApp, showApp.layoutParams))
                showApp.flag3 = true;
        }
    }

    /** Re-adds the watermark overlay. */
    static class Task9 implements Runnable {

        final ShowApp showApp3;

        Task9(ShowApp showApp) {
            this.showApp3 = showApp;
        }

        @Override
        public void run() {
            ShowApp showApp = this.showApp3;
            if (showApp.flag2 && showApp.isView(showApp.textView2))
                showApp.flag2 = false;
            if (showApp.isAlpha(showApp.textView2, showApp.layoutParams3))
                showApp.flag2 = true;
        }
    }

    /** Makes GG transparent while the ShowApp button is held. */
    static class TouchListener implements View.OnTouchListener {

        final ShowApp showApp2;

        TouchListener(ShowApp showApp) {
            this.showApp2 = showApp;
        }

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            int action = event.getAction();
            if (action == MotionEvent.ACTION_DOWN) {
                this.showApp2.handleAttributes(true);
                return true;
            }
            if (action != MotionEvent.ACTION_UP && action != MotionEvent.ACTION_CANCEL)
                return false;
            this.showApp2.handleAttributes(false);
            return true;
        }
    }

}
