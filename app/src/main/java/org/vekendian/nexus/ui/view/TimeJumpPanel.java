package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.ConfigTimeJumpClickListener;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;


/** Floating panel with "time jump" and "repeat last jump" buttons next to the GG icon. */
public class TimeJumpPanel extends FloatPanel implements View.OnClickListener {
    Button button3;
    Button button4;

    public TimeJumpPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /** Last time jump in nanoseconds (Config stores milliseconds). */
    private static long getLastJumpNanos() {
        return (long) ((((double) Config.timeJumpLast) / 1000.0d) * 1.0E9d);
    }

    private void initViewsAsync() {
        LooperHelper.handleRunnable3(new TimeJumpTask_2(this));
    }

    public static void showTimeJumpPanel(boolean show) {
        TimeJumpPanel timeJumpPanel = MainService.instance.timeJumpPanel2;
        boolean enabled = (Config.intValue2 & 128) != 0;
        if (show && enabled) {
            if (timeJumpPanel == null) {
                timeJumpPanel = (TimeJumpPanel) TabIndicatorHoloInflater.getInflate(R.layout.time_jump_panel, null);
                timeJumpPanel.initViewsAsync();
                MainService.instance.timeJumpPanel2 = timeJumpPanel;
            }
            timeJumpPanel.runM();
            return;
        }
        if (timeJumpPanel != null) {
            timeJumpPanel.runE();
            if (enabled) {
                return;
            }
            MainService.instance.timeJumpPanel2 = null;
        }
    }

    @Override
    protected String getPrefName() {
        return "time-jump";
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.time_jump /* 2131034426 */:
                ConfigTimeJumpClickListener timeJumpListener = ConfigTimeJumpClickListener.configTimeJumpClickListener;
                if (timeJumpListener != null) {
                    timeJumpListener.onClick(null);
                }
                break;
            case R.id.time_jump_last /* 2131034427 */:
                long last = getLastJumpNanos();
                ConfigTimeJumpClickListener.handleWrite(last);
                double seconds = last / 1.0E9d;
                Tools.handleK1(Tools.getN1(R.string.time_jump) + ": " + Tools.getInsert(seconds) + " (" + Double.toString(seconds).replaceFirst("\\D?0+$", "") + ')', 0);
                break;
            default:
                WriteHelper.getG("Unknown id: " + Integer.toHexString(v.getId()), new RuntimeException());
                break;
        }
    }

    public void runLast() {
        long last = getLastJumpNanos();
        this.button3.setVisibility(last == 0 ? 8 : 0);
        this.button3.setText(Tools.getInsert(last / 1.0E9d));
    }

    public void setMinSize(int minPixels) {
        if (this.button3 == null)
            return;
        this.button3.setMinWidth(minPixels);
        this.button3.setMinHeight(minPixels);
        this.button4.setMinWidth(minPixels);
        this.button4.setMinHeight(minPixels);
    }

    /** Binds the time jump panel buttons and matches its opacity and size to the floating icon. */
    static class TimeJumpTask_2 implements Runnable {

        final TimeJumpPanel timeJumpPanel5;

        TimeJumpTask_2(TimeJumpPanel timeJumpPanel) {
            this.timeJumpPanel5 = timeJumpPanel;
        }

        @Override
        public void run() {
            TimeJumpPanel panel = this.timeJumpPanel5;
            panel.button3 = (Button) panel.findViewById(R.id.time_jump_last);
            panel.button4 = (Button) panel.findViewById(R.id.time_jump);
            panel.button3.setOnClickListener(panel);
            panel.button4.setOnClickListener(panel);
            panel.runLast();
            HotPoint hotPoint = MainService.instance.hotPoint2;
            panel.setLayoutAlpha(hotPoint.getLayoutAlpha());
            panel.setMinSize(hotPoint.getSizePx());
        }
    }

}
