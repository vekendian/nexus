package org.vekendian.nexus.ui.view;

import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.util.Tools;


/** Focus listener that lets subclasses choose the system keyboard (true) or the internal one for a view. */
public abstract class InternalKeyboardFocusChangeListener2 implements View.OnFocusChangeListener {
    protected abstract boolean isView(View view, boolean hasFocus);

    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if ((Config.intValue2 & 1) == 0)
            return;
        InternalKeyboard internalKeyboard = (InternalKeyboard) v.getRootView().findViewById(R.id.keyboard);
        if (internalKeyboard == null)
            return;
        boolean useSystemKeyboard = isView(v, hasFocus);
        internalKeyboard.handleWindow(v, useSystemKeyboard && hasFocus);
        if (!useSystemKeyboard)
            Tools.handleView4(v);
    }
}
