package org.vekendian.nexus.ui.base;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;

import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ContainsHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


public class FixThemeThemeContext extends ContextThemeWrapper {

    private static volatile boolean flag = true;

    /** Nexus: direct access to the shared configuration (no reflection). */
    public static Configuration getGlobalConfiguration() {
        return configuration3;
    }

    public static void setGlobalConfiguration(Configuration configuration) {
        configuration3 = configuration;
    }

    private static Configuration configuration3;

    private static Locale locale2 = Locale.getDefault();

    private Configuration configuration4;

    private Resources resources4;

    public FixThemeThemeContext(Context context) {
        super(context, R.style.FixTheme);
        this.configuration4 = null;
        this.resources4 = null;
    }

    public static void handleFrom(Context context) {
        if (context instanceof FixThemeThemeContext) {
            FixThemeThemeContext themedContext = (FixThemeThemeContext) context;
            try {
                LayoutInflater.from(themedContext);
            } catch (AssertionError e) {
                try {
                    LayoutInflater.from(themedContext.getBaseContext());
                    WriteHelper.getL("Failed use fix for LayoutInflater", e);
                    flag = false;
                } catch (AssertionError e2) {
                    WriteHelper.getL("Can not get LayoutInflater", e2);
                }
            }
            WriteHelper.getI("Check LayoutInflater - ok");
        }
    }

    private boolean isErrorStream(Intent intent) {
        String[] command = {"am", "start", intent.toUri(5)};
        WriteHelper.getP("Try exec intent: " + intent + "; " + Arrays.toString(command));
        try {
            Process process = Tools.getProcess(command);
            process.getInputStream().close();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append('\n');
            }
            bufferedReader.close();
            if (sb.length() <= 0) {
                return true;
            }
            WriteHelper.getP("Failed exec intent: " + intent + "; " + Arrays.toString(command) + ":\n" + sb.toString());
            return false;
        } catch (Throwable e) {
            WriteHelper.getS("Failed exec intent: " + intent + "; " + Arrays.toString(command), e);
            return false;
        }
    }

    public static Configuration getConfiguration(Configuration configuration) {
        SettingsListAdapter.setConfigurationLocale(configuration, locale2);
        return new Configuration(configuration);
    }

    public static FixThemeThemeContext getForName(Context context) {
        try {
            Class.forName("com.wobian.wv.wb.WBContext");
            return new FixThemeForNameThemeContext(context);
        } catch (Throwable unused) {
            return new FixThemeThemeContext(context);
        }
    }

    public static boolean isFlag() {
        return flag;
    }

    public static Configuration getConfiguration2(Configuration configuration) {
        Configuration localizedConfig = getConfiguration(configuration);
        handleConfiguration(localizedConfig, null);
        return localizedConfig;
    }

    public static void handleConfiguration(Configuration configuration, Locale locale) {
        if (locale != null) {
            locale2 = locale;
        }
        if (configuration == null) {
            configuration = configuration3;
        }
        if (configuration == null) {
            configuration = Tools.getContext2().getResources().getConfiguration();
        }
        Configuration localizedConfig = getConfiguration(configuration);
        try {
            org.vekendian.nexus.modules.NexusHost.applyUiModeToConfig(localizedConfig);
        } catch (Throwable ignored) {
        }
        if (localizedConfig.equals(configuration3)) {
            return;
        }
        configuration3 = localizedConfig;
    }

    public static boolean isContains(Throwable th, Context context, Intent intent) {
        String message = th.getMessage();
        if (LooperHelper.isMainLooper() || message == null || !message.contains("Looper.prepare()")) {
            return false;
        }
        LooperHelper.handleRunnable3(new FixThemeStartActivityTask_2(context, intent));
        return true;
    }

    public static Context getContext3(Context context) {
        return (context == null || (context instanceof FixThemeThemeContext)) ? context : getForName(context);
    }

    @Override
    public boolean bindService(Intent service, ServiceConnection conn, int flags) {
        try {
            return super.bindService(service, conn, flags);
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override
    public File getCacheDir() {
        try {
            return super.getCacheDir();
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return Tools.getFile();
        }
    }

    @Override
    public File getExternalCacheDir() {
        try {
            return super.getExternalCacheDir();
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            return null;
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    @Override
    public File getExternalFilesDir(String type) {
        try {
            return super.getExternalFilesDir(type);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            return null;
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    @Override
    public File getFilesDir() {
        try {
            return super.getFilesDir();
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return Tools.getFile2();
        }
    }

    @Override
    public PackageManager getPackageManager() {
        try {
            return super.getPackageManager();
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return Tools.getPackageManager2();
        }
    }

    @Override
    public String getPackageName() {
        try {
            return super.getPackageName();
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return Tools.getC0();
        }
    }

    @Override
    public Resources getResources() {
        if (configuration3 == null) {
            try {
                org.vekendian.nexus.modules.NexusHost.ensureLaBConfig();
            } catch (Throwable ignored) {
            }
        }
        Configuration globalConfig = configuration3;
        Configuration appliedConfig = this.configuration4;
        Resources resources = this.resources4;
        Resources fallbackResources = null;
        Context configContext = null;
        fallbackResources = null;
        if (appliedConfig != globalConfig || (resources != null && !resources.getConfiguration().equals(appliedConfig))) {
            this.configuration4 = globalConfig;
            Resources baseResources = super.getResources();
            if (globalConfig != null) {
                try {
                    baseResources.updateConfiguration(globalConfig, null);
                    if (resources != null && resources != baseResources) {
                        resources.updateConfiguration(globalConfig, null);
                    }
                } catch (Throwable e) {
                    WriteHelper.getL("Failed set locale", e);
                }
                try {
                    configContext = createConfigurationContext(globalConfig);
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
                resources = configContext == null ? baseResources : configContext.getResources();
                if (!hasAppResources(resources)) {
                    // Some Android builds return a configuration context whose
                    // Resources contain only framework assets. Inflating any of
                    // our layouts from that object fails with
                    // Resources$NotFoundException, so keep the base Resources
                    // (which carry this APK's asset paths) instead.
                    resources = baseResources;
                }
                fallbackResources = baseResources;
            } else {
                resources = baseResources;
                fallbackResources = resources;
            }
        }
        if (resources == null || !hasAppResources(resources)) {
            resources = fallbackResources != null && hasAppResources(fallbackResources)
                    ? fallbackResources : super.getResources();
        }
        if (!hasAppResources(resources)) {
            Context app = getApplicationContext();
            if (app != null && hasAppResources(app.getResources())) {
                resources = app.getResources();
            }
        }
        this.resources4 = resources;
        return resources;
    }

    private static boolean hasAppResources(Resources resources) {
        if (resources == null) {
            return false;
        }
        try {
            return "Nexus".equals(resources.getString(R.string.app_name));
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public SharedPreferences getSharedPreferences(String name, int mode) {
        return ContainsHelper.getSharedPreferences2(super.getSharedPreferences(name, mode));
    }

    @Override
    public Object getSystemService(String name) {
        return HelperF.getA(super.getSystemService(name));
    }

    @Override
    public void startActivity(Intent intent) {
        try {
            super.startActivity(intent);
        } catch (Throwable e) {
            if ((intent == null || !"android.intent.action.WEB_SEARCH".equals(intent.getAction())) && !isContains(e, this, intent) && !isErrorStream(intent)) {
                throw e;
            }
        }
    }

    @Override
    public boolean startInstrumentation(ComponentName className, String profileFile, Bundle arguments) {
        try {
            return super.startInstrumentation(className, profileFile, arguments);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public void unregisterReceiver(BroadcastReceiver receiver) {
        try {
            super.unregisterReceiver(receiver);
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
        }
    }

    /** Starts an activity; posted to the UI thread when startActivity failed on a thread without a Looper. */
    static class FixThemeStartActivityTask_2 implements Runnable {

        final Context context2;

        final Intent intent2;

        FixThemeStartActivityTask_2(Context context, Intent intent) {
            context2 = context;
            intent2 = intent;
        }

        @Override
        public void run() {
            try {
                context2.startActivity(intent2);
            } catch (Throwable e) {
                WriteHelper.getS("Failed startActivity from UI thread: " + intent2, e);
            }
        }
    }

}
