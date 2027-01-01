package org.vekendian.nexus.system;

import android.os.IBinder;

/** No-op stand-in for the vendor (MediaTek) {@code android.app.ANRManagerProxy} that swallows ANR reports. */
class ANRManagerProxy {

    private IBinder binder;

    public ANRManagerProxy(IBinder binder) {
        this.binder = binder;
    }

    public IBinder asBinder() {
        return binder;
    }

    public void informMessageDump(String message) {
    }

    public void notifyLightWeightANR(int pid, String reason, int flags) {
    }

    public boolean notifyWNR(int pid, String reason) {
        return true;
    }
}
