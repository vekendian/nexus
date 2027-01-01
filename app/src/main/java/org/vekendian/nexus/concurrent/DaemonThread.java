package org.vekendian.nexus.concurrent;

import org.vekendian.nexus.core.LastRunFailedHelper;



/** Daemon thread that reports uncaught exceptions through the app's crash handler. */
public class DaemonThread extends Thread {
    public DaemonThread(Runnable runnable, String name) {
        super(runnable, name);
        setDaemon(true);
        LastRunFailedHelper.handleDefaultUncaughtException(this);
    }

    public DaemonThread(String name) {
        super(name);
        setDaemon(true);
        LastRunFailedHelper.handleDefaultUncaughtException(this);
    }
}
