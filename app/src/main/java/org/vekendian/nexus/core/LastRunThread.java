package org.vekendian.nexus.core;

public class LastRunThread extends Thread {
    public LastRunThread(Runnable runnable, String name) {
        super(runnable, name);
        LastRunFailedHelper.handleDefaultUncaughtException(this);
    }
}
