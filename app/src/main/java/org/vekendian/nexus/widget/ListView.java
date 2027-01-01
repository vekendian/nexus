package org.vekendian.nexus.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;



/** Framework ListView hardened against the draw/layout/touch crashes seen on buggy ROMs. */
public class ListView extends android.widget.ListView {
    public ListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent;
        boolean z = false;
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        } catch (IndexOutOfBoundsException | NullPointerException | OutOfMemoryError e) {
            WriteHelper.getThrowable(e);
            zDispatchTouchEvent = false;
            z = true;
        }
        if (z) {
            MainService.runBadFirmware();
        }
        return zDispatchTouchEvent;
    }

    @Override
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void layoutChildren() {
        try {
            super.layoutChildren();
        } catch (IllegalStateException e) {
            WriteHelper.getS("Layout failed 1", e);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof BaseAdapter) {
                ((BaseAdapter) adapter).notifyDataSetChanged();
                try {
                    super.layoutChildren();
                } catch (IllegalStateException e2) {
                    WriteHelper.getS("Layout failed 2", e2);
                }
            }
        }
    }

    @Override
    protected void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (StackOverflowError e) {
            WriteHelper.getThrowable(e);
        }
        View emptyView = getEmptyView();
        if (emptyView != null) {
            setEmptyView(emptyView);
        }
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        try {
            super.onLayout(changed, l, t, r, b);
        } catch (NoSuchMethodError | NullPointerException e) {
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
    public void setFastScrollEnabled(boolean enabled) {
        try {
            super.setFastScrollEnabled(enabled);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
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
