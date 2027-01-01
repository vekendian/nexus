package org.vekendian.nexus.ui.base;

import android.view.LayoutInflater;

/** Wraps a plain LayoutInflater system service into the theme-fallback inflater when the fix is enabled. */
public abstract class HelperF {

    public static Object getA(Object systemService) {
        if (systemService == null || !FixThemeThemeContext.isFlag())
            return systemService;
        if (!(systemService instanceof LayoutInflater) || systemService instanceof TabIndicatorHoloInflater)
            return systemService;
        return new TabIndicatorHoloInflater((LayoutInflater) systemService);
    }
}
