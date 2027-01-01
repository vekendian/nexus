package org.vekendian.nexus.ui.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.ui.activity.MainActivity;



/**
 * Service-side theme context: activities started from it always get FLAG_ACTIVITY_NEW_TASK (as the only flag),
 * and getSystemService/unregisterReceiver failures are logged instead of thrown.
 */
public class FlagsThemeContext extends FixThemeThemeContext {

    public FlagsThemeContext(Context context) {
        super(context);
    }

    public static Context getContext2(Context context) {
        if (context == null || context instanceof FlagsThemeContext)
            return context;
        return new FlagsThemeContext(context);
    }

    private static void setNewTaskFlag(Intent intent) {
        if (intent != null)
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
    }

    private static void setNewTaskFlag(Intent[] intents) {
        if (intents == null)
            return;
        for (Intent intent : intents)
            setNewTaskFlag(intent);
    }

    @Override
    public Context getApplicationContext() {
        Context applicationContext = super.getApplicationContext();
        return applicationContext == null ? MainActivity.themedAppContext : applicationContext;
    }

    @Override
    public Object getSystemService(String name) {
        try {
            return super.getSystemService(name);
        } catch (Throwable e) {
            WriteHelper.getL("getSystemService fail: " + name, e);
            return null;
        }
    }

    @Override
    public void startActivities(Intent[] intents) {
        setNewTaskFlag(intents);
        super.startActivities(intents);
    }

    @Override
    public void startActivities(Intent[] intents, Bundle options) {
        setNewTaskFlag(intents);
        super.startActivities(intents, options);
    }

    @Override
    public void startActivity(Intent intent) {
        setNewTaskFlag(intent);
        super.startActivity(intent);
    }

    @Override
    public void startActivity(Intent intent, Bundle options) {
        setNewTaskFlag(intent);
        super.startActivity(intent, options);
    }

    @Override
    public void unregisterReceiver(BroadcastReceiver receiver) {
        try {
            super.unregisterReceiver(receiver);
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
        }
    }
}
