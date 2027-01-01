package org.vekendian.nexus.widget;

import android.content.Context;
import android.util.AttributeSet;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;



/** Framework TabWidget that survives focus/click/measure crashes on buggy ROMs. */
public class TabWidget extends android.widget.TabWidget {
    public TabWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    public void focusCurrentTab(int index) {
        try {
            super.focusCurrentTab(index);
        } catch (Throwable e) {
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
    public boolean performClick() {
        try {
            return super.performClick();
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
}
