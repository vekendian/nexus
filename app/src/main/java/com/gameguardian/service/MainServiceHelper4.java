package com.gameguardian.service;

import android.content.Context;

import com.gameguardian.core.LooperHelper;
import com.gameguardian.core.WriteHelper;
import com.gameguardian.ui.base.FixThemeThemeContext;
import com.gameguardian.util.ToolsHelper13;



public abstract class MainServiceHelper4 {
    public static void runA() {
        WriteHelper.getD("Bootstrap onDestroy");
        LooperHelper.handleRunnable3(new MainServiceTask17_2());
    }

    public static void handleContext(Context context) {
        if (MainService.instance != null) {
            WriteHelper.getD("Bootstrap start: already");
        }
        new MainService(FixThemeThemeContext.getContext3(context));
        LooperHelper.handleRunnable3(new MainServiceTask16_2());
    }

    public static void runC() {
        Context serviceContext;
        WriteHelper.getD("Bootstrap startService");
        if (MainService.instance != null) {
            WriteHelper.getD("Bootstrap startService: already");
            return;
        }
        if (ToolsHelper13.isFlag()) {
            serviceContext = ToolsHelper13.toolsHelper13.getContext2(false);
        } else {
            serviceContext = MainService4.mainService4 != null ? MainService4.mainService4 : MainService.context;
        }
        if (serviceContext != null) {
            handleContext(serviceContext);
        } else {
            WriteHelper.getP("Bootstrap startService: null");
        }
    }

    static class MainServiceTask16_2 implements Runnable {
        MainServiceTask16_2() {
        }

        @Override
        public void run() {
            try {
                if (MainService.instance != null) {
                    MainService.instance.showServiceDialog();
                }
            } catch (Throwable e) {
                WriteHelper.getS("MainService onCreate fail", e);
                throw e;
            }
        }
    }

    static class MainServiceTask17_2 implements Runnable {
        MainServiceTask17_2() {
        }

        @Override
        public void run() {
            try {
                if (MainService.instance != null) {
                    MainService.instance.runB0();
                }
            } catch (Throwable e) {
                WriteHelper.getS("MainService onDestroy fail", e);
            }
        }
    }

}
