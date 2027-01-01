package org.vekendian.nexus.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;



/** Framework LinearLayout that logs configuration changes, applies the theme configuration fix and survives measure crashes. */
public class LinearLayout extends android.widget.LinearLayout {
    public LinearLayout(Context context) {
        super(context);
    }

    public LinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected void onConfigurationChanged(Configuration newConfig) {
        WriteHelper.getD("LinearLayout onConfigurationChanged: " + (newConfig == null ? null : newConfig.toString()));
        super.onConfigurationChanged(FixThemeThemeContext.getConfiguration2(newConfig));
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
