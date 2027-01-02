package org.vekendian.nexus.ui.base;

import org.vekendian.nexus.R;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;


import java.io.File;
import android.content.DialogInterface;

import org.vekendian.nexus.core.ContainsHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;


public abstract class ToolsActivity extends Activity {

    private View view2 = null;

    private AlertDialog alertDialog2 = null;

    private Context context4 = null;

    private Context getBaseContext2() {
        if (this.context4 == null) {
            Context baseContext = getBaseContext();
            if (baseContext == null) {
                return null;
            }
            this.context4 = FixThemeThemeContext.getContext3(baseContext);
        }
        return this.context4;
    }

    private void runDismiss() {
        try {
            AlertDialog alertDialog = this.alertDialog2;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public void runFinish() {
        try {
            super.finish();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        Context base = FixThemeThemeContext.getContext3(newBase);
        base = ensureAppResources(base);
        super.attachBaseContext(org.vekendian.nexus.modules.NexusHost.wrapUiMode(base));
    }

    /**
     * Some custom Android builds / virtual-space containers hand an Activity a
     * Resources object that only contains framework assets (every 0x7f lookup
     * throws Resources$NotFoundException, including the launcher icon and
     * R.layout.main). Rebuild a Resources directly from our own APK as a
     * last-resort fallback so the UI can still inflate.
     */
    private static Context ensureAppResources(Context base) {
        if (base == null || hasAppResources(base.getResources())) {
            return base;
        }
        final Resources fresh = freshAppResources(base);
        if (fresh == null) {
            return base;
        }
        return new android.content.ContextWrapper(base) {
            @Override
            public Resources getResources() {
                return fresh;
            }

            @Override
            public android.content.res.AssetManager getAssets() {
                return fresh.getAssets();
            }
        };
    }

    private static boolean hasAppResources(Resources resources) {
        try {
            return resources != null && "Nexus".equals(resources.getString(R.string.app_name));
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static Resources freshAppResources(Context context) {
        try {
            android.content.res.AssetManager assets =
                    (android.content.res.AssetManager) android.content.res.AssetManager.class.newInstance();
            java.lang.reflect.Method add = android.content.res.AssetManager.class
                    .getMethod("addAssetPath", String.class);
            Object cookie = add.invoke(assets, context.getPackageResourcePath());
            if (cookie == null || ((Integer) cookie).intValue() == 0) {
                return null;
            }
            Resources current = context.getResources();
            Resources resources = new Resources(assets, current.getDisplayMetrics(),
                    current.getConfiguration());
            return hasAppResources(resources) ? resources : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    private View inflateWithFreshResources(int layoutResID) {
        final Resources fresh = freshAppResources(this);
        if (fresh == null) {
            return null;
        }
        Context resContext = new android.content.ContextWrapper(this) {
            @Override
            public Resources getResources() {
                return fresh;
            }

            @Override
            public android.content.res.AssetManager getAssets() {
                return fresh.getAssets();
            }
        };
        try {
            return android.view.LayoutInflater.from(resContext).inflate(layoutResID, null);
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Override
    public View findViewById(int id) {
        View view = this.view2;
        return view == null ? super.findViewById(id) : view.findViewById(id);
    }

    @Override
    public void finish() {
        runDismiss();
        runFinish();
    }

    @Override
    public AssetManager getAssets() {
        Context themedBase = getBaseContext2();
        return themedBase == null ? super.getAssets() : themedBase.getAssets();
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
        } catch (SecurityException e) {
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
        } catch (SecurityException e) {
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
        Context themedBase = getBaseContext2();
        return themedBase == null ? super.getResources() : themedBase.getResources();
    }

    @Override
    public SharedPreferences getSharedPreferences(String name, int mode) {
        return ContainsHelper.getSharedPreferences2(super.getSharedPreferences(name, mode));
    }

    @Override
    public Object getSystemService(String name) {
        try {
            return HelperF.getA(super.getSystemService(name));
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    @Override
    public boolean moveTaskToBack(boolean nonRoot) {
        try {
            runDismiss();
            return super.moveTaskToBack(nonRoot);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            finish();
            return true;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        try {
            super.onCreate(savedInstanceState, persistentState);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onDestroy() {
        runDismiss();
        try {
            super.onDestroy();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onLowMemory() {
        WriteHelper.getD("Activity onLowMemory");
        super.onLowMemory();
        MainService.handleT02(-1);
    }

    @Override
    protected void onPause() {
        try {
            super.onPause();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        try {
            super.onPostCreate(savedInstanceState);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onPostResume() {
        try {
            super.onPostResume();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onRestart() {
        try {
            super.onRestart();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onResume() {
        try {
            super.onResume();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onStart() {
        try {
            super.onStart();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onStop() {
        try {
            super.onStop();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onTrimMemory(int level) {
        WriteHelper.getD("Activity onTrimMemory: " + level);
        super.onTrimMemory(level);
        MainService.handleT02(level);
    }

    @Override
    public void setContentView(int layoutResID) {
        RuntimeException runtimeException = new RuntimeException();
        try {
            super.setContentView(layoutResID);
        } catch (RuntimeException e) {
            if (runtimeException != e) {
                try {
                    WriteHelper.getL("Failed call super setContentView", e);
                } catch (RuntimeException e2) {
                    try {
                        View contentView = TabIndicatorHoloInflater.getInflate(layoutResID, null);
                        this.view2 = contentView;
                        AlertDialog contentDialog = KeyboardHelper.getBuilder2(this).setView(contentView).setTitle(getTitle()).setCancelable(false).create();
                        try {
                            contentDialog.setOnCancelListener(new CancelListener(this));
                            contentDialog.setCancelable(true);
                        } catch (Throwable e3) {
                            WriteHelper.getThrowable(e3);
                        }
                        this.alertDialog2 = contentDialog;
                        contentDialog.show();
                    } catch (Throwable e3) {
                        WriteHelper.getL("Failed fix call setContentView", e3);
                        e2.addSuppressed(e3);
                        throw e2;
                    }
                }
            } else {
                runtimeException = e;
            }
            View recovered = inflateWithFreshResources(layoutResID);
            if (recovered != null) {
                super.setContentView(recovered);
                return;
            }
            try {
                getWindow().setContentView(layoutResID);
                try {
                    getActionBar();
                } catch (RuntimeException e2) {
                    if (runtimeException != e2) {
                        WriteHelper.getL("Failed call setup action bar", e2);
                    } else {
                        runtimeException = e2;
                    }
                }
            } catch (RuntimeException e2) {
                if (runtimeException != e2) {
                    WriteHelper.getL("Failed fix call setContentView", e2);
                }
                e.addSuppressed(e2);
                throw e;
            }
        }
    }

    @Override
    public void startActivity(Intent intent) {
        String action;
        try {
            super.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            WriteHelper.getThrowable(e);
        } catch (SecurityException e) {
            if (intent.getAction().equals("android.intent.action.UNINSTALL_PACKAGE")) {
                action = "android.intent.action.DELETE";
            } else {
                if (!intent.getAction().equals("android.intent.action.INSTALL_PACKAGE")) {
                    throw e;
                }
                action = "android.intent.action.VIEW";
            }
            intent.setAction(action);
            startActivity(intent);
        } catch (RuntimeException e) {
            if (!FixThemeThemeContext.isContains(e, this, intent)) {
                throw e;
            }
        }
    }

    @Override
    public void startActivityForResult(Intent intent, int requestCode) {
        String action;
        try {
            super.startActivityForResult(intent, requestCode);
        } catch (ActivityNotFoundException e) {
            WriteHelper.getThrowable(e);
        } catch (SecurityException e) {
            if (intent.getAction().equals("android.intent.action.UNINSTALL_PACKAGE")) {
                action = "android.intent.action.DELETE";
            } else {
                if (!intent.getAction().equals("android.intent.action.INSTALL_PACKAGE")) {
                    throw e;
                }
                action = "android.intent.action.VIEW";
            }
            intent.setAction(action);
            startActivityForResult(intent, requestCode);
        } catch (RuntimeException e) {
            String message = e.getMessage();
            if (LooperHelper.isMainLooper() || message == null || !message.contains("Looper.prepare()")) {
                throw e;
            }
            LooperHelper.handleRunnable3(new StartActivityTask(this, intent, requestCode));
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

    static class CancelListener implements DialogInterface.OnCancelListener {

        final ToolsActivity aVar2;

        CancelListener(ToolsActivity activity) {
            this.aVar2 = activity;
        }

        @Override
        public void onCancel(DialogInterface dialog) {
            this.aVar2.runFinish();
        }
    }

    static class StartActivityTask implements Runnable {

        final Intent intent2;

        final int intValue;

        final ToolsActivity aVar2;

        StartActivityTask(ToolsActivity activity, Intent intent, int requestCode) {
            this.aVar2 = activity;
            this.intent2 = intent;
            this.intValue = requestCode;
        }

        @Override
        public void run() {
            this.aVar2.startActivityForResult(this.intent2, this.intValue);
        }
    }

}
