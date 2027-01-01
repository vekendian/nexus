package com.gameguardian.util;

import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;

import com.gameguardian.core.LastRunFailedHelper;
import com.gameguardian.core.MainActivityHelper;
import com.gameguardian.core.WriteHelper;
import com.gameguardian.service.MainService;
import com.gameguardian.service.MainServiceHelper4;
import com.gameguardian.ui.activity.MainActivity;
import com.gameguardian.ui.base.FixThemeThemeContext;
import com.gameguardian.ui.base.FlagsThemeContext;



/** Base Instrumentation used as an alternative entry point: initialises the service context and launches the main activity. */
public abstract class ToolsHelper13 extends Instrumentation {

    public static volatile boolean flag = false;

    public static volatile ToolsHelper13 toolsHelper13;

    static {
        WriteHelper.getD("Instrumentation clinit");
        MainActivityHelper.runA();
        LastRunFailedHelper.runCurrentThread();
    }

    public ToolsHelper13() {
        toolsHelper13 = this;
        WriteHelper.getD("Instrumentation init");
        LastRunFailedHelper.runCurrentThread();
    }

    public static void runFinish() {
        ToolsHelper13 current = toolsHelper13;
        if (current != null) {
            current.finish(0, new Bundle());
        }
    }

    public static boolean isFlag() {
        return flag;
    }

    public Context getContext2(boolean preferTarget) {
        Context primary = preferTarget ? getTargetContext() : getContext();
        Context fallback = preferTarget ? getContext() : getTargetContext();
        if (primary == null) {
            primary = fallback;
        }
        return FixThemeThemeContext.getContext3(primary);
    }

    @Override
    public void onCreate(Bundle arguments) {
        super.onCreate(arguments);
        MainActivity.restoreLaunchState(arguments);
        Tools.handleContext(getTargetContext());
        Tools.handleContext(getContext());
        if (MainService.context == null) {
            MainService.context = FlagsThemeContext.getContext2(getContext2(false));
        }
        WriteHelper.getD("Instrumentation onCreate " + arguments);
        LastRunFailedHelper.runCurrentThread();
        toolsHelper13 = this;
        flag = true;
        start();
    }

    @Override
    public void onDestroy() {
        MainServiceHelper4.runA();
        super.onDestroy();
    }

    @Override
    public boolean onException(Object target, Throwable e) {
        WriteHelper.getS("Instrumentation onException: " + target, e);
        return super.onException(target, e);
    }

    @Override
    public void onStart() {
        super.onStart();
        String activityClassName = MainActivity.getLaunchActivityClassName();
        WriteHelper.getD("Instrumentation onStart " + activityClassName);
        Context context = getContext2(true);
        String packageName = context.getPackageName();
        Tools.handlePackageName(100, new ComponentName(packageName, activityClassName), 1);
        context.startActivity(Tools.getLaunchIntentFor(context, packageName, activityClassName));
    }
}
