package org.vekendian.nexus.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;



/** Crash-safe ScrollView with an optional fast-scroll mode: dragging along the right edge jumps the content to the touched position. */
public class ScrollView extends android.widget.ScrollView {

    private static final long TAP_TIMEOUT = ViewConfiguration.getTapTimeout();

    private static final int STATE_IDLE = 1;

    private static final int STATE_DRAGGING_THUMB = 2;

    private boolean fastScrollEnabled;

    /** Uptime at which a touch held on the edge turns into a thumb drag, or -1 when none is pending. */
    private long thumbDragDeadline;

    private int thumbState;

    public ScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        fastScrollEnabled = false;
        thumbDragDeadline = -1L;
        thumbState = STATE_IDLE;
    }

    private void startThumbDrag() {
        thumbDragDeadline = -1L;
        thumbState = STATE_DRAGGING_THUMB;
        requestDisallowInterceptTouchEvent(true);
        cancelSuperTouch();
    }

    /** Feeds a synthetic ACTION_CANCEL so the regular scroll gesture stops. */
    private void cancelSuperTouch() {
        MotionEvent cancel = MotionEvent.obtain(0L, 0L, MotionEvent.ACTION_CANCEL, 0.0f, 0.0f, 0);
        onTouchEvent(cancel);
        cancel.recycle();
    }

    private void cancelPendingThumbDrag() {
        thumbDragDeadline = -1L;
    }

    /** Maps a touch Y along the track to the matching scroll offset of the child. */
    private int scrollYForTouch(float touchY) {
        int height = getHeight();
        float halfThumb = Tools.getH() / 2;
        float trackLength = (height - 1) - (2.0f * halfThumb);
        float contentHeight = getChildAt(0).getHeight();
        return (int) Math.min(Math.max(((touchY - halfThumb) / trackLength) * contentHeight, 0.0f), contentHeight);
    }

    private boolean isInThumbArea(float touchX) {
        return touchX >= ((float) (getWidth() - Tools.getH()));
    }

    private void scheduleThumbDrag() {
        thumbDragDeadline = SystemClock.uptimeMillis() + TAP_TIMEOUT;
    }

    @Override
    protected void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (fastScrollEnabled) {
            switch (ev.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    if (isInThumbArea(ev.getX()))
                        scheduleThumbDrag();
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    cancelPendingThumbDrag();
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (!isInThumbArea(ev.getX())) {
                        cancelPendingThumbDrag();
                        break;
                    }
                    long deadline = thumbDragDeadline;
                    if (deadline >= 0 && deadline <= SystemClock.uptimeMillis()) {
                        startThumbDrag();
                        scrollTo(getScrollX(), scrollYForTouch(ev.getY()));
                        return onTouchEvent(ev);
                    }
                    break;
                default:
                    break;
            }
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        try {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
        }
    }

    @Override
    protected boolean onRequestFocusInDescendants(int direction, Rect previouslyFocusedRect) {
        try {
            return super.onRequestFocusInDescendants(direction, previouslyFocusedRect);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (fastScrollEnabled) {
            switch (ev.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    if (isInThumbArea(ev.getX())) {
                        startThumbDrag();
                        return true;
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    if (thumbDragDeadline >= 0) {
                        startThumbDrag();
                        scrollTo(getScrollX(), scrollYForTouch(ev.getY()));
                    }
                    if (thumbState == STATE_DRAGGING_THUMB) {
                        requestDisallowInterceptTouchEvent(false);
                        thumbState = STATE_IDLE;
                        return true;
                    }
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (thumbDragDeadline >= 0)
                        startThumbDrag();
                    if (thumbState == STATE_DRAGGING_THUMB) {
                        scrollTo(getScrollX(), scrollYForTouch(ev.getY()));
                        return true;
                    }
                    break;
                case MotionEvent.ACTION_CANCEL:
                    cancelPendingThumbDrag();
                    break;
                default:
                    break;
            }
        }
        try {
            return super.onTouchEvent(ev);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public void playSoundEffect(int soundConstant) {
        try {
            super.playSoundEffect(soundConstant);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void sendAccessibilityEvent(int eventType) {
        try {
            super.sendAccessibilityEvent(eventType);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public void setFastScrollEnabled(boolean enabled) {
        fastScrollEnabled = enabled;
        setScrollBarSize(Tools.getH() / 2);
    }

    @Override
    public void setOverScrollMode(int overScrollMode) {
        try {
            super.setOverScrollMode(overScrollMode);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }
}
