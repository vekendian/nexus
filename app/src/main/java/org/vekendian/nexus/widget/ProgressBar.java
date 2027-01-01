package org.vekendian.nexus.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;



/** Framework ProgressBar that survives draw/measure/visibility/interpolator crashes on buggy ROMs. */
public class ProgressBar extends android.widget.ProgressBar {
    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected synchronized void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            WriteHelper.getThrowable(e);
        }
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
    protected void onVisibilityChanged(View changedView, int visibility) {
        try {
            super.onVisibilityChanged(changedView, visibility);
        } catch (RuntimeException e) {
            WriteHelper.getThrowable(e);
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

    @Override
    public void setInterpolator(Context context, int resID) {
        try {
            super.setInterpolator(context, resID);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setInterpolator(Interpolator interpolator) {
        try {
            super.setInterpolator(interpolator);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public synchronized void setProgress(int progress) {
        try {
            super.setProgress(progress);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setVisibility(int visibility) {
        try {
            super.setVisibility(visibility);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }
}
