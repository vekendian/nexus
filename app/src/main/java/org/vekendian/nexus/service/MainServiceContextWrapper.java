package org.vekendian.nexus.service;

import android.app.Application;

import android.app.Activity;
import android.os.Bundle;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.MainActivityHelper;
import org.vekendian.nexus.core.WriteHelper;


public abstract class MainServiceContextWrapper extends Application {
    static {
        WriteHelper.getD("Application clinit");
        MainActivityHelper.runA();
        LastRunFailedHelper.runCurrentThread();
    }

    public MainServiceContextWrapper() {
        WriteHelper.getD("Application init");
        LastRunFailedHelper.runCurrentThread();
    }

    @Override
    public void onCreate() {
        WriteHelper.getD("Application onCreate");
        super.onCreate();
        try {
            registerActivityLifecycleCallbacks(new MainServiceHelper3_2(this));
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onLowMemory() {
        WriteHelper.getD("Application onLowMemory");
        super.onLowMemory();
        MainService.handleT02(-1);
    }

    @Override
    public void onTerminate() {
        WriteHelper.getD("Application onTerminate");
        super.onTerminate();
    }

    @Override
    public void onTrimMemory(int level) {
        WriteHelper.getD("Application onTrimMemory: " + level);
        super.onTrimMemory(level);
        MainService.handleT02(level);
    }

    static class MainServiceHelper3_2 implements Application.ActivityLifecycleCallbacks {

        final MainServiceContextWrapper lVar2;

        MainServiceHelper3_2(MainServiceContextWrapper application) {
            this.lVar2 = application;
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            WriteHelper.getD("onActivityCreated: " + activity + "; " + savedInstanceState);
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            WriteHelper.getD("onActivityDestroyed: " + activity);
        }

        @Override
        public void onActivityPaused(Activity activity) {
            WriteHelper.getD("onActivityPaused: " + activity);
        }

        @Override
        public void onActivityResumed(Activity activity) {
            WriteHelper.getD("onActivityResumed: " + activity);
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            WriteHelper.getD("onActivitySaveInstanceState: " + activity + "; " + outState);
        }

        @Override
        public void onActivityStarted(Activity activity) {
            WriteHelper.getD("onActivityStarted: " + activity);
        }

        @Override
        public void onActivityStopped(Activity activity) {
            WriteHelper.getD("onActivityStopped: " + activity);
        }
    }

}
