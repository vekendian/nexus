package org.vekendian.nexus.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.DeadObjectException;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.ui.view.ShowApp;
import org.vekendian.nexus.util.Tools;


public class ExitDialog extends Dialog implements DialogInterface.OnDismissListener {

    private static final int HARDWARE_ACCELERATION_SETTING = 1 << 1;
    private static final int STATUS_BAR_INDENT_SETTING = 1 << 4;
    private static final float MINIMUM_STATUS_BAR_INDENT_DP = 24.0f;

    private final View contentView;

    public ExitDialog(Context context, View contentView) {
        super(context);
        this.contentView = contentView;
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(Tools.getParent3(contentView));
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        setOnDismissListener(this);
    }

    private void applyTopPadding(int topInset) {
        int topPadding = Tools.isW1() ? topInset : 0;
        if ((Config.intValue2 & STATUS_BAR_INDENT_SETTING) != 0) {
            int minimumPadding = (int) Tools.getDisplayMetrics(MINIMUM_STATUS_BAR_INDENT_DP);
            topPadding = Math.max(topPadding, minimumPadding);
        }
        contentView.setPadding(0, topPadding, 0, 0);
    }

    private static int displayCutoutTopInset(WindowInsets insets) {
        DisplayCutout cutout = insets.getDisplayCutout();
        return cutout == null ? 0 : cutout.getSafeInsetTop();
    }

    private WindowManager.LayoutParams createWindowLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.type = FloatWindowParams.getWindowType();
        params.width = ViewGroup.LayoutParams.MATCH_PARENT;
        params.height = ViewGroup.LayoutParams.MATCH_PARENT;
        params.format = PixelFormat.TRANSPARENT;
        params.horizontalMargin = 0.0f;
        params.horizontalWeight = 1.0f;
        params.verticalMargin = 0.0f;
        params.verticalWeight = 1.0f;
        params.dimAmount = 0.0f;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            params.layoutInDisplayCutoutMode = 1;
        }
        params.flags |= 0x100;
        return params;
    }

    private static int topWindowInset(WindowInsets insets) {
        int systemInset = insets.getSystemWindowInsetTop();
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P)
            return systemInset;
        return Math.max(systemInset, displayCutoutTopInset(insets));
    }

    private void configureWindow() {
        applyTopPadding(0);
        Window window = getWindow();
        window.setAttributes(createWindowLayoutParams());
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        if ((Config.intValue2 & HARDWARE_ACCELERATION_SETTING) != 0) {
            window.addFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        }
        contentView.setOnApplyWindowInsetsListener((view, insets) -> {
            applyTopPadding(topWindowInset(insets));
            return insets;
        });
        ShowApp.handleClear(window);
    }

    @Override
    public void dismiss() {
        try {
            super.dismiss();
            Tools.getParent3(contentView);
        } catch (Throwable failure) {
            showWindowErrorIfServiceStopped(failure, R.string.failed_remove_window, 900);
            WriteHelper.getL("main dismiss failed", failure);
        }
        if (isShowing()) {
            WriteHelper.getP("main hide fail");
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    public void handleMenuKey() {
        WriteHelper.getD("MainDialog menu");
        MainService.instance.runG0();
    }

    public void requestDecorInsets() {
        Window window = getWindow();
        if (window == null)
            return;

        View decorView = window.getDecorView();
        if (decorView != null)
            LooperHelper.handleRunnable3(decorView::requestApplyInsets);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        WriteHelper.getD("MainDialog back");
        MainService.instance.runT2();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        WriteHelper.getD("MainDialog dismiss");
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (super.onKeyDown(keyCode, event)) {
            return true;
        }
        if (keyCode != KeyEvent.KEYCODE_MENU) {
            return false;
        }
        event.startTracking();
        return true;
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (super.onKeyUp(keyCode, event)) {
            return true;
        }
        if (keyCode != KeyEvent.KEYCODE_MENU || !event.isTracking() || event.isCanceled()) {
            return false;
        }
        handleMenuKey();
        return true;
    }

    @Override
    public void setContentView(int layoutResID) {
        try {
            super.setContentView(layoutResID);
        } catch (RuntimeException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setContentView(View view) {
        try {
            super.setContentView(view);
        } catch (RuntimeException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        try {
            super.setContentView(view, params);
        } catch (RuntimeException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void show() {
        configureWindow();
        Tools.handleAttributes(getWindow());
        try {
            super.show();
            Tools.handleView3(getWindow().getDecorView());
        } catch (Throwable failure) {
            showWindowErrorIfServiceStopped(failure, R.string.failed_add_window, 800);
            WriteHelper.getL("main show failed", failure);
        }
        if (!isShowing())
            WriteHelper.getP("main show fail");
    }

    private void showWindowErrorIfServiceStopped(Throwable failure, int titleResId, int exitAction) {
        if (!(failure.getCause() instanceof DeadObjectException))
            return;

        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                .setCustomTitle(Tools.getView2(titleResId))
                .setMessage(DHelper.getF(R.string.system_service_stopped))
                .setPositiveButton(DHelper.getF(R.string.exit), new ClickListenerP0(exitAction))
                .setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null));
    }
}
