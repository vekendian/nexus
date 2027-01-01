package org.vekendian.nexus.core;

import android.content.Context;
import android.content.SharedPreferences;

import org.vekendian.nexus.service.MainService4;
import org.vekendian.nexus.util.ToolsHelper13;



/** Base of MainService: delegates preferences/system services and stops the helper services on destroy. */
public abstract class SharedPreferencesHelper {

    private Context baseContext;

    public SharedPreferencesHelper(Context context) {
        this.baseContext = context;
    }

    public SharedPreferences getSharedPreferences2(String name, int mode) {
        return this.baseContext.getSharedPreferences(name, mode);
    }

    public Object getSystemService2(String name) {
        return this.baseContext.getSystemService(name);
    }

    public void runOnDestroy() {
        MainService4 bootstrapService = MainService4.mainService4;
        MainService4.flag3 = true;
        if (bootstrapService != null) {
            WriteHelper.getD("BootstrapService stopSelf");
            bootstrapService.stopSelf();
        }
        ToolsHelper13 instrumentationHelper = ToolsHelper13.toolsHelper13;
        if (instrumentationHelper != null) {
            instrumentationHelper.onDestroy();
        }
    }
}
