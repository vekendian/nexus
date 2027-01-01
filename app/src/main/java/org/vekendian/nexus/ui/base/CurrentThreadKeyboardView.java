package org.vekendian.nexus.ui.base;

import android.content.Context;
import android.graphics.Canvas;
import android.inputmethodservice.KeyboardView;
import android.util.AttributeSet;

import android.content.ContextWrapper;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;


/** KeyboardView that hides the audio service from the framework and survives draw/measure crashes. */
public abstract class CurrentThreadKeyboardView extends KeyboardView {

    public static volatile boolean flag6 = true;

    public CurrentThreadKeyboardView(Context context, AttributeSet attributeSet) {
        super(flag6 ? new CurrentThreadSystemServiceContextWrapper_2(context) : context, attributeSet);
    }

    @Override
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (IllegalArgumentException | OutOfMemoryError e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        try {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
        }
    }

    /** Context wrapper that reports no "audio" system service, so the keyboard view cannot play key sounds. */
    public static class CurrentThreadSystemServiceContextWrapper_2 extends ContextWrapper {

        Context context2;

        public CurrentThreadSystemServiceContextWrapper_2(Context context) {
            super(context);
            context2 = context;
        }

        @Override
        public Object getSystemService(String name) {
            if ("audio".equals(name))
                return null;
            return context2.getSystemService(name);
        }
    }

}
