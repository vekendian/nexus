package org.vekendian.nexus.widget;

import android.content.Context;
import android.util.AttributeSet;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;



/** Toolbar icon button that loads its icon only while shown in the first row of a WrapLayout. */
public class ToolbarButton extends ImageButtonView {

    private static final float MINIMUM_WIDTH_DP = 45;

    private int iconResId;

    private boolean iconShown;

    public ToolbarButton(Context context) {
        super(context);
    }

    public ToolbarButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setIconResource(int iconResId) {
        this.iconResId = iconResId;
        setMinimumWidth((int) Tools.getDisplayMetrics(MINIMUM_WIDTH_DP));
        setMinimumHeight(Tools.getH());
    }

    public void setIconShown(boolean iconVisible) {
        if (iconShown == iconVisible)
            return;
        iconShown = iconVisible;
        try {
            if (iconVisible) {
                setImageResource(iconResId);
                Config.fitIconInBox(this, (int) Tools.getDisplayMetrics(MINIMUM_WIDTH_DP), Tools.getH());
            } else {
                setImageDrawable(null);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " " + iconResId + "; " + iconShown;
    }
}
