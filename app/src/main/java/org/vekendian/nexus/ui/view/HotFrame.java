package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.widget.FrameLayout;



/** Frame around the floating icon; a long press fires after a fixed 750 ms total instead of the system timeout. */
public class HotFrame extends FrameLayout implements View.OnLongClickListener {

    private final Runnable longClickTask;

    public HotFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setHapticFeedbackEnabled(false);
        setOnLongClickListener(this);
        this.longClickTask = new Task(this);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        try {
            int action = ev.getAction();
            if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                removeCallbacks(this.longClickTask);
            }
        } catch (NoSuchMethodError e) {
            WriteHelper.getThrowable(e);
        }
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean onLongClick(View v) {
        int longPressTimeout = ViewConfiguration.getLongPressTimeout();
        if (longPressTimeout < 0) {
            longPressTimeout = 0;
        }
        int delayMillis = 750 - longPressTimeout;
        WriteHelper.getD("Fake long click: " + delayMillis);
        if (delayMillis <= 0) {
            this.longClickTask.run();
            return true;
        }
        removeCallbacks(this.longClickTask);
        postDelayed(this.longClickTask, delayMillis);
        return true;
    }

    /** Delivers the (fake) long click of the hot frame: haptic feedback, then MainService.onLongClick. */
    static class Task implements Runnable {

        final HotFrame hotFrame2;

        Task(HotFrame hotFrame) {
            this.hotFrame2 = hotFrame;
        }

        @Override
        public void run() {
            HotFrame hotFrame = this.hotFrame2;
            boolean performed = false;
            try {
                hotFrame.setHapticFeedbackEnabled(true);
                performed = hotFrame.performHapticFeedback(0, 1);
                hotFrame.setHapticFeedbackEnabled(false);
            } catch (Throwable e) {
                WriteHelper.getG("Failed make HapticFeedback", e);
                hotFrame.setHapticFeedbackEnabled(false);
            }
            WriteHelper.getD("Real long click: " + performed);
            MainService.instance.onLongClick(null);
        }
    }

}
