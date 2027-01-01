package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;


public class HotPoint extends FloatPanel implements View.OnClickListener, View.OnLongClickListener {
    private static volatile HotPoint hotPoint3;
    private boolean flag4;
    ImageView imageView;
    ImageView imageView2;
    int intValue7;
    int intValue8;
    private final Runnable runnable;
    ImageView imageView3;
    View view2;
    View view3;
    TextView textView;
    ProgressBar progressBar2;
    ProgressBar progressBar3;
    TextView textView2;
    private WindowManager.LayoutParams layoutParams2;

    public HotPoint(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.runnable = new Task(this);
    }

    public static HotPoint getInstance() {
        HotPoint hotPoint = hotPoint3;
        if (hotPoint != null) {
            return hotPoint;
        }
        HotPoint inflate = (HotPoint) TabIndicatorHoloInflater.getInflate(R.layout.hot_point_view, null);
        inflate.runR();
        hotPoint3 = inflate;
        return inflate;
    }

    private void runR() {
        LooperHelper.handleRunnable3(new HotFrameTask(this));
    }

    private void setVisibilitySpeedhack(int visibility) {
        LooperHelper.handleRunnable3(new Task3(this, visibility));
    }

    private void runLeft() {
        if (this.view2 == null) {
            return;
        }
        int marginX = getMarginX();
        View view = this.view2;
        int left = 0;
        while (view != this && view != null) {
            left -= view.getLeft();
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            } else {
                view = (View) parent;
            }
        }
        if (marginX != left) {
            setMarginX(left);
            runLayoutXY();
            runHeight();
        }
    }

    public void handleA(String speedText) {
        LooperHelper.handleRunnable3(new Task5(this, speedText));
    }

    @Override
    protected String getD(String event) {
        return super.getD(event) + ' ' + this.intValue7 + ' ' + this.intValue8;
    }

    @Override
    protected String getPrefName() {
        return "pos";
    }

    public int getSize() {
        return this.intValue8;
    }

    public int getSizePx() {
        return (int) Tools.getDisplayMetrics(56 - (this.intValue8 * 2));
    }

    public int getVanishingTime() {
        return this.intValue7;
    }

    @Override
    protected void handleInt(SharedPreferences sharedPreferences) {
        super.handleInt(sharedPreferences);
        this.intValue7 = sharedPreferences.getInt("vanishing-time", -1);
        this.intValue8 = Math.max(0, Math.min(12, sharedPreferences.getInt("icon-size", 0)));
    }

    @Override
    protected void runSpeedPanelVisibility() {
        super.runSpeedPanelVisibility();
        handlePostDelayed(false);
        setSpeedPanelVisibility(false);
        TimeJumpPanel.showTimeJumpPanel(false);
    }

    @Override
    protected void runTextSize() {
        super.runTextSize();
        int sizePx = getSizePx();
        Config.setSquareSize(this.imageView, sizePx);
        Config.setSquareSize(this.imageView2, sizePx);
        Config.setSquareSize(this.imageView3, sizePx);
        this.view2.setMinimumWidth(sizePx);
        this.view2.setMinimumHeight(sizePx);
        float sizePx2 = sizePx;
        Tools.handleLayoutParams(this.textView, sizePx2);
        Tools.handleLayoutParams2(this.textView, (sizePx * 20) / 48);
        Tools.handleLayoutParams(this.progressBar2, sizePx2);
        float f3 = (sizePx * 14) / 48;
        Tools.handleLayoutParams2(this.progressBar2, f3);
        Tools.handleLayoutParams(this.progressBar3, sizePx2);
        Tools.handleLayoutParams2(this.progressBar3, f3);
        float size = (sizePx * 18) / 48;
        this.textView.setTextSize(0, size);
        this.textView2.setTextSize(0, size);
        if (this.intValue7 < 0) {
            Tools.handleImageView(this.imageView3, 255.0f);
        } else {
            handlePostDelayed(true);
        }
        setSpeedPanelVisibility(true);
        TimeJumpPanel.showTimeJumpPanel(true);
    }

    @Override
    public void runHeight() {
        super.runHeight();
        if (this.flag4) {
            Point maxPosition = new Point(0, 0);
            WindowManager.LayoutParams layoutParams = this.layoutParams;
            Point position = getPoint(new Point(layoutParams.x, layoutParams.y), false, maxPosition);
            if (position.x < 0) {
                position.x = 0;
            }
            if (position.x > maxPosition.x + getMarginX()) {
                position.x = maxPosition.x + getMarginX();
            }
            this.layoutParams2.x = (position.x + (getWidth() / 2)) - (this.textView2.getWidth() / 2);
            this.layoutParams2.y = position.y + getHeight();
            if (maxPosition.y != 0) {
                int height = this.textView2.getHeight();
                int maxY = maxPosition.y;
                int positionY = position.y;
                if (maxY < positionY + height) {
                    this.layoutParams2.y = positionY - height;
                }
            }
            Tools.handleParent(this.textView2, this.layoutParams2);
        }
    }

    @Override
    public void onClick(View v) {
        if (v == this.imageView) {
            MainService.instance.runT();
        } else if (v == this.imageView2) {
            MainService.instance.runU0();
        }
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        runLeft();
    }

    @Override
    public boolean onLongClick(View v) {
        MainService.instance.runK0();
        return true;
    }

    public void runVisibilitySpeedhack() {
        setVisibilitySpeedhack(8);
    }

    void runS() {
        WindowManager.LayoutParams windowManager$LayoutParams = new WindowManager.LayoutParams();
        this.layoutParams2 = windowManager$LayoutParams;
        windowManager$LayoutParams.gravity = 51;
        windowManager$LayoutParams.type = FloatWindowParams.getWindowType();
        WindowManager.LayoutParams windowManager$LayoutParams2 = this.layoutParams2;
        windowManager$LayoutParams2.format = -2;
        windowManager$LayoutParams2.flags = FloatWindowParams.getWindowFlags() | 512;
        WindowManager.LayoutParams windowManager$LayoutParams3 = this.layoutParams2;
        windowManager$LayoutParams3.alpha = 1.0f;
        windowManager$LayoutParams3.width = -2;
        windowManager$LayoutParams3.height = -2;
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            windowManager$LayoutParams3.layoutInDisplayCutoutMode = 1;
        }
    }

    @Override
    public void setLayoutAlpha(float alpha) {
        this.layoutParams2.alpha = alpha;
        super.setLayoutAlpha(alpha);
        TimeJumpPanel timeJumpPanel = MainService.instance.timeJumpPanel2;
        if (timeJumpPanel != null) {
            timeJumpPanel.setLayoutAlpha(alpha);
        }
    }

    public void setSize(int size) {
        int clampedSize = Math.max(0, Math.min(12, size));
        if (this.intValue8 == clampedSize) {
            return;
        }
        new ToolsHelper7().getPutInt("icon-size", clampedSize, 0).commit();
        this.intValue8 = clampedSize;
    }

    void setSpeedPanelVisibility(boolean visible) {
        boolean speedButtonsVisible = this.imageView.getVisibility() == 0;
        if (this.flag4) {
            try {
                Tools.handleView8(this.textView2);
            } catch (Throwable e) {
                WriteHelper.getS("Failed hide speed panel", e);
            }
            this.flag4 = false;
        }
        if (visible && speedButtonsVisible) {
            this.flag4 = true;
            try {
                Tools.handleView6(this.textView2, this.layoutParams2);
            } catch (Throwable e) {
                WriteHelper.getS("Failed add speed panel", e);
            }
        }
    }

    public void setVanishingTime(int seconds) {
        if (this.intValue7 == seconds) {
            return;
        }
        new ToolsHelper7().getPutInt("vanishing-time", seconds, -1).commit();
        this.intValue7 = seconds;
    }

    public void handleT(byte layoutVisibility, long progress, long total, int stage, int stageCount, String text) {
        if (LooperHelper.isMainLooper()) {
            handleVisibility(layoutVisibility, progress, total, stage, stageCount, text);
        } else {
            LooperHelper.handleRunnable3(new Task2(this, layoutVisibility, progress, total, stage, stageCount, text));
        }
    }

    void handleVisibility(byte layoutVisibility, long progress, long total, int stage, int stageCount, String text) {
        if (layoutVisibility != 0) {
            this.view3.setVisibility(layoutVisibility == 1 ? 0 : 8);
        }
        if (progress < 0 || total == 0) {
            this.textView.setText(text);
            this.progressBar2.setIndeterminate(true);
        } else {
            this.progressBar2.setIndeterminate(false);
            this.progressBar2.setMax((int) total);
            this.progressBar2.setProgress((int) progress);
            this.textView.setText(text);
        }
        if (stage >= 0) {
            ProgressBar stageBar = this.progressBar3;
            if (stageCount <= 1) {
                stageBar.setVisibility(8);
                return;
            }
            stageBar.setMax(stageCount);
            this.progressBar3.setProgress(stage);
            this.progressBar3.setVisibility(0);
        }
    }

    void handlePostDelayed(boolean show) {
        try {
            LooperHelper.getHandler4().removeCallbacks(this.runnable);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        if (show) {
            Tools.handleImageView(this.imageView3, 255.0f);
            try {
                LooperHelper.getHandler4().postDelayed(this.runnable, this.intValue7 * 1000);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                Tools.handleImageView(this.imageView3, 0.0f);
            }
        }
    }

    public void runVisibilitySpeedhack2() {
        setVisibilitySpeedhack(-1);
    }

    public void handleDrawable(Drawable speedIcon) {
        LooperHelper.handleRunnable3(new Task4(this, speedIcon));
    }

    public void runZ() {
        TimeJumpPanel.showTimeJumpPanel(isFlag2());
    }

    /** Fades out the floating icon after the vanishing time and hides the speed buttons. */
    static class Task implements Runnable {

        final HotPoint hotPoint2;

        Task(HotPoint hotPoint) {
            this.hotPoint2 = hotPoint;
        }

        @Override
        public void run() {
            this.hotPoint2.runVisibilitySpeedhack();
            Tools.handleImageView(this.hotPoint2.imageView3, 0.0f);
        }
    }

    /** Applies a progress update to the floating icon on the UI thread. */
    static class Task2 implements Runnable {

        final byte byteValue;

        final long longValue;

        final long longValue2;

        final int intValue;

        final int intValue2;

        final String text;

        final HotPoint hotPoint2;

        Task2(HotPoint hotPoint, byte layoutVisibility, long progress, long total, int stage, int stageCount, String text) {
            this.hotPoint2 = hotPoint;
            this.byteValue = layoutVisibility;
            this.longValue = progress;
            this.longValue2 = total;
            this.intValue = stage;
            this.intValue2 = stageCount;
            this.text = text;
        }

        @Override
        public void run() {
            this.hotPoint2.handleVisibility(this.byteValue, this.longValue, this.longValue2, this.intValue, this.intValue2, this.text);
        }
    }

    /** Shows, hides or (visibility -1) toggles the speed +/- buttons of the floating icon. */
    static class Task3 implements Runnable {

        final int intValue;

        final HotPoint hotPoint2;

        Task3(HotPoint hotPoint, int visibility) {
            this.hotPoint2 = hotPoint;
            this.intValue = visibility;
        }

        @Override
        public void run() {
            HotPoint hotPoint = this.hotPoint2;
            int visibility = this.intValue;
            if (visibility == -1)
                visibility = hotPoint.imageView.getVisibility() == 8 ? 0 : 8;
            hotPoint.imageView.setVisibility(visibility);
            hotPoint.imageView2.setVisibility(visibility);
            hotPoint.setSpeedPanelVisibility(true);
            hotPoint.runHeight();
            if (visibility == 0 && hotPoint.intValue7 >= 0)
                hotPoint.handlePostDelayed(true);
        }
    }

    /** Sets the speed indicator icon, scaled to the configured icon size. */
    static class Task4 implements Runnable {

        final Drawable drawable2;

        final HotPoint hotPoint2;

        Task4(HotPoint hotPoint, Drawable speedIcon) {
            this.hotPoint2 = hotPoint;
            this.drawable2 = speedIcon;
        }

        @Override
        public void run() {
            HotPoint hotPoint = this.hotPoint2;
            ImageView icon = hotPoint.imageView3;
            if (icon != null) {
                icon.setImageDrawable(this.drawable2);
                org.vekendian.nexus.modules.NexusHost.tintFloatFrame(icon);
            }
        }
    }

    /** Sets the speed text of the speed panel and repositions it. */
    static class Task5 implements Runnable {

        final String text;

        final HotPoint hotPoint2;

        Task5(HotPoint hotPoint, String speedText) {
            this.hotPoint2 = hotPoint;
            this.text = speedText;
        }

        @Override
        public void run() {
            this.hotPoint2.textView2.setText(this.text);
            this.hotPoint2.runHeight();
        }
    }

    /** Binds the child views of the floating icon and wires their listeners (runs on the UI thread). */
    static class HotFrameTask implements Runnable {

        final HotPoint hotPoint13;

        HotFrameTask(HotPoint hotPoint) {
            this.hotPoint13 = hotPoint;
        }

        @Override
        public void run() {
            HotPoint hotPoint = this.hotPoint13;
            hotPoint.view2 = hotPoint.findViewById(R.id.hot_frame);
            hotPoint.view2.setOnClickListener(MainService.instance);
            hotPoint.imageView3 = (ImageView) hotPoint.findViewById(R.id.hot_point_icon);
            hotPoint.view3 = hotPoint.findViewById(R.id.progress_layout);
            hotPoint.textView = (TextView) hotPoint.findViewById(R.id.progress_bar_text);
            hotPoint.progressBar2 = (ProgressBar) hotPoint.findViewById(R.id.progress_bar);
            hotPoint.progressBar3 = (ProgressBar) hotPoint.findViewById(R.id.progress_bar_stage);
            hotPoint.textView2 = (TextView) Tools.getParent3(hotPoint.findViewById(R.id.speed_text));
            hotPoint.imageView = (ImageView) hotPoint.findViewById(R.id.speed_inc);
            hotPoint.imageView2 = (ImageView) hotPoint.findViewById(R.id.speed_dec);
            hotPoint.imageView.setOnClickListener(hotPoint);
            hotPoint.imageView2.setOnClickListener(hotPoint);
            hotPoint.textView2.setOnLongClickListener(hotPoint);
            hotPoint.textView2.addOnLayoutChangeListener(new HotPointLayoutChangeListener_2(this));
            hotPoint.handleT((byte) 2, -1L, 1L, 0, 1, "");
            hotPoint.runS();
            hotPoint.runVisibilitySpeedhack();
        }

        /** Repositions the speed panel whenever its size changes. */
        static class HotPointLayoutChangeListener_2 implements View.OnLayoutChangeListener {

            final HotFrameTask hotPoint$b2;

            HotPointLayoutChangeListener_2(HotFrameTask initViewsTask) {
                this.hotPoint$b2 = initViewsTask;
            }

            @Override
            public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                this.hotPoint$b2.hotPoint13.runHeight();
            }
        }

    }

}
