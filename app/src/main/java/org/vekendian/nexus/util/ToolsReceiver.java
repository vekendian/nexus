package org.vekendian.nexus.util;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;



public abstract class ToolsReceiver extends BroadcastReceiver {

    private static final int INT_VALUE = Tools.RANDOM.nextInt();

    private static Intent getFlags() {
        String packageName = Tools.getC0();
        Intent intent = new Intent();
        intent.setClassName(packageName, packageName + ".entry.Receiver");
        intent.setAction(packageName);
        intent.setFlags((intent.getFlags() | 16777248) & (-8388625));
        intent.putExtra("check-hash", INT_VALUE);
        return intent;
    }

    public static PendingIntent getBroadcast(int action) {
        try {
            return PendingIntent.getBroadcast(Tools.getContext2(), Tools.RANDOM.nextInt(), getFlags().putExtra("action", action), 134217728);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        int rejectReason;
        try {
            WriteHelper.getP("onReceive broadcast: " + intent + "; " + context + "; " + MainService.instance);
            if (MainService.instance == null) {
                rejectReason = 1;
            } else if (intent == null) {
                rejectReason = 2;
            } else {
                rejectReason = intent.getIntExtra("check-hash", 0) != INT_VALUE ? 3 : 0;
            }
            WriteHelper.getP("Broadcast: " + rejectReason);
            if (rejectReason != 0) {
                return;
            }
            try {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable e) {
                WriteHelper.getS("Failed hide status bar", e);
            }
            if (intent.getIntExtra("action", 0) != 1) {
                MainService.instance.runLaunchIntentFor();
            } else {
                SettingsListAdapter.showScreenshotPrompt();
            }
        } catch (Throwable e) {
            WriteHelper.getS("onReceive broadcast fail: " + intent, e);
        }
    }
}
