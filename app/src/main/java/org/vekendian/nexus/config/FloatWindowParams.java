package org.vekendian.nexus.config;

import android.os.Build;

/** Window type and flags used for the floating windows, derived from the float options. */
public abstract class FloatWindowParams {

    public static volatile boolean floatingWindowsEnabled = true;

    public static int getWindowFlags() {
        int floatFlags = Config.floatWindowFlags;
        if (floatFlags < 0) {
            return 8;
        }
        return floatFlags;
    }

    public static int getWindowType() {
        int windowType = Config.floatWindowType;
        if (windowType < 0) {
            windowType = 2002;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return 2038;
        }
        return windowType;
    }

    public static int getSystemAlertWindowType() {
        int windowType = Config.floatWindowType;
        if (windowType < 0) {
            windowType = 2003;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return 2038;
        }
        return windowType;
    }
}
