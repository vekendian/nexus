package org.vekendian.nexus.service;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.IBinder;

import org.vekendian.nexus.entry.AnalyticsService;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.ContainsHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.LogcatChunkWriter;
import org.vekendian.nexus.core.MoreHelper;
import org.vekendian.nexus.core.ServiceDialogHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;
import org.vekendian.nexus.ui.base.FlagsThemeContext;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper13;



public abstract class MainService4 extends Service {

    public static volatile MainService4 mainService4 = null;

    public static volatile boolean flag = false;

    public static volatile Runnable runnable2 = null;

    public static volatile boolean flag2 = false;

    public static volatile boolean flag3 = false;

    public MainService4() {
        mainService4 = this;
    }

    private void runCurrentThread() {
        if (flag3 || !flag2) {
            return;
        }
        String[] array = LastRunFailedHelper.getArray();
        for (int i = 2; i < array.length; i += 2) {
            String str = array[i];
            if (Tools.isE1(array[i + 1])) {
                RuntimeException runtimeException = new RuntimeException("BootstrapService stop: " + str);
                WriteHelper.getS("Found: " + str, runtimeException);
                LastRunFailedHelper.handleName(Thread.currentThread(), runtimeException);
            }
        }
    }

    private void runB() {
        Tools.handleContext(this);
        if (flag2) {
            if (MainService.context == null) {
                MainService.context = FlagsThemeContext.getContext2(this);
            }
            LastRunFailedHelper.runCurrentThread();
        }
    }

    public void runName() {
        try {
            stopForeground(true);
            WriteHelper.getD("BootstrapService stopForeground");
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            WriteHelper.getD("BootstrapService stop: " + stopService(new Intent().setClassName(Tools.getC0(), AnalyticsService.class.getName())));
        } catch (Throwable e) {
            WriteHelper.getL("Failed stop Service", e);
        }
    }

    @Override
    public SharedPreferences getSharedPreferences(String name, int mode) {
        return ContainsHelper.getSharedPreferences2(super.getSharedPreferences(name, mode));
    }

    @Override
    public IBinder onBind(Intent intent) {
        WriteHelper.getD("BootstrapService onBind: " + intent);
        return null;
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        WriteHelper.getD("BootstrapService onConfigurationChanged: " + newConfig);
        if (flag) {
            Configuration fixedConfig = FixThemeThemeContext.getConfiguration2(newConfig);
            super.onConfigurationChanged(fixedConfig);
            MainService.handleDefault(fixedConfig);
        }
    }

    @Override
    public void onCreate() {
        WriteHelper.getD("BootstrapService onCreate: " + flag + '-' + flag2 + "; " + mainService4 + "; " + this);
        if (flag) {
            mainService4 = this;
            super.onCreate();
            runB();
        } else {
            if (!MainActivity.consumePermissionRestart(this)) {
                runName();
                return;
            }
            flag = true;
            mainService4 = this;
            super.onCreate();
            runB();
            MoreHelper.runCommit();
            MainActivity.scheduleRelaunch(this, 1000L);
        }
    }

    @Override
    public void onDestroy() {
        if (runnable2 != null) {
            LogcatChunkWriter.logDebug("AndroidService", "wait 3");
            runnable2.run();
            return;
        }
        if (!flag) {
            WriteHelper.getD("BootstrapService onDestroy 1: " + flag + '-' + flag3);
            return;
        }
        WriteHelper.getG("BootstrapService onDestroy 2: " + flag + '-' + flag3, new RuntimeException());
        runCurrentThread();
        stopForeground(true);
        if (!ToolsHelper13.isFlag()) {
            MainServiceHelper4.runA();
        }
        super.onDestroy();
    }

    @Override
    public void onLowMemory() {
        WriteHelper.getD("BootstrapService onLowMemory");
        if (flag) {
            super.onLowMemory();
            MainService.handleT02(-1);
        }
    }

    @Override
    public void onRebind(Intent intent) {
        WriteHelper.getD("BootstrapService onRebind: " + intent);
        super.onRebind(intent);
    }

    @Override
    public void onStart(Intent intent, int startId) {
        WriteHelper.getD("BootstrapService onStart: " + startId + "; " + intent);
        super.onStart(intent, startId);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        WriteHelper.getD("BootstrapService onStartCommand: " + flag + '-' + flag2 + "; " + mainService4 + "; " + this + "; " + MainService.context);
        StringBuilder sb = new StringBuilder();
        sb.append("BootstrapService onStartCommand: ");
        sb.append(startId);
        sb.append(' ');
        sb.append(flags);
        sb.append(' ');
        sb.append(intent);
        WriteHelper.getD(sb.toString());
        if (!flag) {
            runName();
            return 2;
        }
        runB();
        if (flag2) {
            ServiceDialogHelper.runD();
            int attempts = Config.vSpaceReal ? 4 : 2;
            Throwable previousError = null;
            int attempt = 0;
            while (attempt < attempts) {
                try {
                    startForeground(1, MainService.instance.getIcCellphoneScreenshot(attempt % 2 == 0, attempt >= 2));
                    WriteHelper.getD("startForeground 1." + attempt);
                    break;
                } catch (Throwable e) {
                    if (previousError != null) {
                        e.addSuppressed(previousError);
                    }
                    if (attempt == attempts - 1) {
                        WriteHelper.getS("Failed startForeground", e);
                        LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
                    }
                    attempt++;
                    previousError = e;
                }
            }
        }
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onTaskRemoved(Intent rootIntent) {
        WriteHelper.getG("BootstrapService onTaskRemoved: " + flag + '-' + flag3 + '-' + flag2 + "; " + rootIntent, new RuntimeException());
        if (flag) {
            runCurrentThread();
            super.onTaskRemoved(rootIntent);
        }
    }

    @Override
    public void onTrimMemory(int level) {
        WriteHelper.getD("BootstrapService onTrimMemory: " + level);
        if (flag) {
            super.onTrimMemory(level);
            MainService.handleT02(level);
        }
    }

    @Override
    public boolean onUnbind(Intent intent) {
        WriteHelper.getD("BootstrapService onUnbind: " + intent);
        return super.onUnbind(intent);
    }
}
