package org.vekendian.nexus.modules;

import org.vekendian.nexus.R;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import java.util.ArrayList;
import java.lang.reflect.Method;
import android.widget.EditText;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.vekendian.nexus.api.ModuleApi;
import org.vekendian.nexus.api.ModuleInfo;
import org.vekendian.nexus.api.NexusExecutor;

import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;

/**
 * The module system: everything the MODULES tab needs, with GameGuardian's
 * {@code android.ext.r} reduced to four one-line delegates.
 *
 * <p>Layering, which is the point of the module system:
 *
 * <pre>
 *   NexusHost  (this file, in the APK)      loads exactly one module:
 *       res/raw/ydw_nexus_dexexec  -->  Module Registry
 *   Module Registry (its own .dex)       loads the user's modules:
 *       files/modules/<name>.lua  -->  loadstring
 *       files/modules/<name>.jar  -->  DexClassLoader + LuaJava
 * </pre>
 *
 * <p>The host knows how to load <em>one</em> module and how to draw cards. The
 * registry knows how to import, run, stop and delete modules and reports state
 * through {@link ModuleInfo}. Neither reaches into the other's classes except
 * through the API jar, so the registry can be replaced without touching this
 * file, and a broken registry can only break the MODULES tab.
 *
 * <p>All static, all living for the process. Modules stop when the user powers
 * the interface off, not when the activity goes away: a module that draws an
 * overlay is expected to outlive the front page.
 */
public final class NexusHost {

    public static final String TAG = "NexusMod";

    /**
     * The SAF proxy, named rather than referenced.
     *
     * <p>ModulePicker is hand-written smali in this same APK, so a class literal
     * would compile -- but naming it keeps the compile-time dependency out of
     * the engine and out of build/module-api.jar, and it is how the picker was
     * launched before the engine existed.
     */
    private static final String PICKER_CLASS = "org.vekendian.nexus.ModulePicker";

    /**
     * What the picker may pick. Lua, JAR and DEX: the registry rejects other types.
     * DocumentsUI narrows to this list once EXTRA_MIME_TYPES is present.
     */
    private static final String[] PICK_MIME = {
            "application/octet-stream",
            "application/vnd.android.dex-archive",
            "application/java-archive",
            "text/plain",
    };

    /** Module directory under filesDir(). Owned by the registry. */
    private static final String MODULES_DIR = "modules";

    /** Indices into the id array render() receives. */
    private static final int I_LIST = 0, I_EMPTY = 1, I_CARD = 2, I_TITLE = 3,
            I_META = 4, I_DESC = 5, I_REMOVE = 6, I_EXEC = 7, I_LOADED = 8,
            I_IDLE = 9, I_RUN = 10, I_FIN = 11, I_STOP = 12, I_ERROR = 13,
            I_REMOVE_TITLE = 14, I_REMOVE_MSG = 15;

    private static ModuleApiImpl api;
    private static Context app;
    private static java.lang.ref.WeakReference<Activity> activityRef =
            new java.lang.ref.WeakReference<Activity>(null);
    private static int rawId;
    private static volatile Uri pending;
    private static NexusExecutor executor;
    private static Object module;
    private static String failure;
    private static String moduleName = "";
    private static int moduleVersion;
    private static int[] ids;

    private NexusHost() {
    }

    // ---------------------------------------------------- smali entry points ---

    /**
     * Launch the SAF picker behind the proxy activity.
     *
     * <p>Plain startActivity, not startActivityForResult: the host is
     * singleInstance and can never receive a result. The proxy parks the chosen
     * Uri via {@link #park}; the host drains it in {@link #boot}.
     */
    public static void pick(Activity host) {
        if (host == null) {
            return;
        }
        try {
            Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("*/*");
            i.putExtra(Intent.EXTRA_MIME_TYPES, PICK_MIME);
            i.setClassName(host, PICKER_CLASS);
            host.startActivity(i);
        } catch (Throwable t) {
            log("picker failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Called by ModulePicker while it still holds the picker's result.
     *
     * <p>The read grant that comes back from ACTION_OPEN_DOCUMENT is temporary
     * and is released when the activity that received the result finishes. The
     * copy happens later, on the host's next resume, so the persistable grant
     * has to be taken HERE -- before ModulePicker calls finish() -- or the
     * deferred copy fails with SecurityException and the import is silently
     * rejected. A provider that does not offer persistable grants still gets a
     * chance: the copy may happen before the temporary grant is reclaimed.
     */
    public static void parkFromActivity(Activity act, Uri uri) {
        if (uri != null && act != null) {
            try {
                act.getContentResolver().takePersistableUriPermission(
                        uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
            } catch (Throwable t) {
                log("persistable grant refused at pick: " + ModuleLoader.describe(t));
            }
        }
        park(uri);
    }

    /** Called by ModulePicker once the user has chosen a document. */
    public static void park(Uri uri) {
        pending = uri;
        if (uri != null) {
            log("parked " + uri);
        }
    }

    /**
     * Per-resume: note the raw id, drain any parked Uri into the executor, then
     * start autostart modules. Idempotent -- the module load is attempted once
     * per process however often Nexus resumes.
     */
    public static void boot(Activity host, int rawResId) {
        if (host == null) {
            return;
        }
        if (app == null) {
            app = host.getApplicationContext();
            api = new ModuleApiImpl();
        }
        activityRef = new java.lang.ref.WeakReference<Activity>(host);
        rawId = rawResId;
        applySystemBars(host);
        applyAccentToTree(host.getWindow() == null ? null
                : host.getWindow().getDecorView());
        ensureExecutor();

        Uri uri = pending;
        if (uri != null) {
            // Cleared before the import so a re-entrant resume cannot import the
            // same document twice.
            pending = null;
            importUri(uri);
        }
        if (org.vekendian.nexus.host.NexusMain.nexusPower) {
            powerOn();
        }
    }

    /**
     * Draws the tab.
     *
     * <p>The ids arrive as arguments rather than being looked up by name, so they
     * stay pinned in nexus_ids.json and the generated smali stays byte-stable.
     * They are cached, because a card's remove control has to repaint without
     * going back through the smali.
     */
    public static void render(Activity host,
                              int listId, int emptyId, int cardLayoutId,
                              int titleId, int metaId, int descId, int removeId,
                              int strExecutor, int strLoaded, int strIdle,
                              int strRunning, int strFinished, int strStopped,
                              int strError, int strRemoveTitle,
                              int strRemoveMsg) {
        if (host == null) {
            return;
        }
        activityRef = new java.lang.ref.WeakReference<Activity>(host);
        ids = new int[] { listId, emptyId, cardLayoutId, titleId, metaId, descId,
                removeId, strExecutor, strLoaded, strIdle, strRunning,
                strFinished, strStopped, strError, strRemoveTitle,
                strRemoveMsg };
        draw(host, ids);
    }

    /**
     * Reach the live float icon (MainService instance → its HotPoint)
     * and retint its frame. Used at power-on and right after the accent
     * setting changes, since the HotPoint$e icon bind (the other tint
     * hook) only runs when a process attaches.
     */
    private static void retintFloatFrameNow() {
        try {
            Class<?> mainService = Class.forName("org.vekendian.nexus.service.MainService");
            java.lang.reflect.Field instanceField = findField(mainService, "instance");
            if (instanceField == null) {
                return;
            }
            instanceField.setAccessible(true);
            Object instance = instanceField.get(null);
            if (instance == null) {
                return;
            }
            java.lang.reflect.Field hotPointField = findField(mainService, "hotPoint2");
            if (hotPointField == null) {
                return;
            }
            hotPointField.setAccessible(true);
            Object hotPoint = hotPointField.get(instance);
            if (!(hotPoint instanceof View)) {
                log("retintFloatFrameNow: no HotPoint view yet");
                return;
            }
            View icon = findByName((View) hotPoint, "hot_point_icon");
            log("retintFloatFrameNow: icon=" + (icon != null)
                    + " mode=" + accentMode(((View) hotPoint).getContext()));
            tintFloatFrame(icon);
            // The panel tab strip is part of the same chrome: retint it
            // here so an accent change lands even before the next tab tap.
            // populateSettingsValues does the same for the settings page
            // bands (its View[] pass reaches the prebuilt page views even
            // while the panel is closed or already showing that tab).
            java.lang.reflect.Field tabHostField = findField(mainService, "tabHost2");
            if (tabHostField != null) {
                tabHostField.setAccessible(true);
                Object tabHost = tabHostField.get(instance);
                if (tabHost instanceof View) {
                    tintFloatChrome((View) tabHost);
                    populateSettingsValues((View) tabHost);
                }
            }
        } catch (Throwable t) {
            log("retintFloatFrameNow failed: " + ModuleLoader.describe(t));
        }
    }

    /** Interface powered on (or resumed): start autostart modules. */
    public static void powerOn() {
        retintFloatFrameNow();
        if (executor == null) {
            return;
        }
        try {
            executor.runAll();
        } catch (Throwable t) {
            log("runAll failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Say something.
     *
     * <p>Not a stock Toast: a toast is drawn behind GameGuardian's overlay
     * windows, so the feedback after a module action would have been
     * invisible exactly when it mattered. NexusToast puts the same pill in
     * an overlay of its own.
     */
    private static void toast(Context context, String text) {
        NexusToast.show(context, text, NexusToast.NEUTRAL);
    }

    /** Interface powered off: stop every running script and watchpoint. */
    public static void powerOff() {
        try {
            WatchHost.get().stopAll();
        } catch (Throwable ignored) {
            // Watch cleanup must never block module shutdown.
        }
        if (executor == null) {
            return;
        }
        try {
            executor.stopAll();
        } catch (Throwable t) {
            log("stopAll failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * System bars follow the resolved tokens and the current uiMode: bar
     * colours come from the (day/night, dynamic-aware) token table, and the
     * light-bar icon flags follow the night mask. Code-side on purpose —
     * GG ships no values-night/styles.xml to hang a qualifier variant on.
     * Runs per resume (boot), which covers the switch-while-backgrounded
     * case; a flip while Nexus is in the foreground repaints on next resume.
     */
    private static void applySystemBars(Activity host) {
        try {
            Window window = host.getWindow();
            if (window == null) {
                return;
            }
            boolean night = (host.getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK)
                    == Configuration.UI_MODE_NIGHT_YES;
            window.setStatusBarColor(colorValue(host, "nexus_bg",
                    night ? 0xff141416 : 0xfff5f5f7));
            window.setNavigationBarColor(colorValue(host, "nexus_surface",
                    night ? 0xff1f1f22 : 0xffffffff));
            View decor = window.getDecorView();
            int light = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
                    | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            int flags = decor.getSystemUiVisibility();
            decor.setSystemUiVisibility(night ? (flags & ~light) : (flags | light));
        } catch (Throwable t) {
            log("system bars failed: " + ModuleLoader.describe(t));
        }
    }

    // ------------------------------------------------------------- plumbing ---

    static Context app() {
        return app;
    }

    static Activity activity() {
        Activity a = activityRef.get();
        if (a == null || a.isDestroyed() || a.isFinishing()) {
            return null;
        }
        return a;
    }

    /**
     * The loaded Module Registry, or null when the engine never started. The Lua
     * bridge and the permission policy both route through this: a script that
     * calls {@code nexus.modules.*} before Nexus boots gets
     * "module system is not running" instead of a prompt.
     */
    public static NexusExecutor executor() {
        return executor;
    }

    /**
     * The floating Settings Permissions screen.
     *
     * <p>Ids arrive as arguments ({@code r} = title, allow, ask, allow-all,
     * ask-all, reset, reset-done, close, then the three capability labels) for
     * the same reason {@link #render} takes them: this class is compiled before
     * the resource table exists. Each row has Allow and Ask buttons rather than
     * a checkbox, so the current state is always visible and changing it is one
     * tap.
     */
    public static void permissions(final Context host, final int[] r) {
        if (host == null || r == null || r.length < 11) {
            return;
        }
        final Context ui = dialogContext();
        if (ui == null) {
            log("permissions dialog needs a running Nexus host");
            return;
        }
        try {
            LuaBridge.migrateBroadGrants();
            final String[] caps = LuaBridge.capabilities();
            final Button[] allow = new Button[caps.length];
            final Button[] ask = new Button[caps.length];
            final AlertDialog[] dialog = new AlertDialog[1];

            LinearLayout root = new LinearLayout(ui);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setPadding(dp(ui, 20), dp(ui, 8), dp(ui, 20), dp(ui, 4));

            // What this screen actually edits. Without it the rows read as
            // per-script permissions, which they are not.
            TextView scope = new TextView(ui);
            scope.setText(text(ui, "nexus_str_perm_default_note", ""));
            scope.setTextSize(12);
            scope.setTextColor(materialAccent(ui)
                    ? shade(accentColor(ui), 0.82f)
                    : colorValue(ui, "nexus_orange_dim", 0xffffb366));
            scope.setPadding(0, 0, 0, dp(ui, 4));
            root.addView(scope);

            for (int i = 0; i < caps.length; i++) {
                final String cap = caps[i];
                LinearLayout row = new LinearLayout(ui);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(0, dp(ui, 6), 0, dp(ui, 6));

                // Label, and -- when a script has answered for itself -- the
                // line that says so.
                LinearLayout labelBox = new LinearLayout(ui);
                labelBox.setOrientation(LinearLayout.VERTICAL);

                TextView label = new TextView(ui);
                if (i + 8 < r.length) {
                    label.setText(r[i + 8]);
                } else {
                    label.setText(cap);
                }
                label.setTextSize(15);
                // Explicit ink: the inherited theme colour resolves white
                // through the application context on a dark system, which
                // put white labels on the light dialog surface.
                label.setTextColor(colorValue(ui, "nexus_text", 0xff17171a));
                labelBox.addView(label);

                if (LuaBridge.scriptOverride(cap)) {
                    TextView override = new TextView(ui);
                    override.setText(text(ui, "nexus_str_perm_script_override", ""));
                    override.setTextSize(12);
                    override.setTextColor(colorValue(ui, "nexus_text2", 0xffa8a8b0));
                    labelBox.addView(override);
                }
                labelBox.setLayoutParams(new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(labelBox);

                final Button a = permissionButton(ui, r[1]);
                final Button b = permissionButton(ui, r[2]);
                allow[i] = a;
                ask[i] = b;
                a.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        LuaBridge.setGlobal(cap, true);
                        syncPermissionButtons(ui, caps, allow, ask);
                    }
                });
                b.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        LuaBridge.setGlobal(cap, false);
                        syncPermissionButtons(ui, caps, allow, ask);
                    }
                });
                row.addView(a);
                row.addView(b);
                root.addView(row);
            }

            LinearLayout footer1 = new LinearLayout(ui);
            footer1.setOrientation(LinearLayout.HORIZONTAL);
            footer1.setPadding(0, dp(ui, 10), 0, 0);
            Button all = permissionButton(ui, r[3], false);
            all.setLayoutParams(footerParams(ui));
            all.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    for (String cap : caps) {
                        LuaBridge.setGlobal(cap, true);
                    }
                    syncPermissionButtons(ui, caps, allow, ask);
                }
            });
            Button none = permissionButton(ui, r[4], false);
            none.setLayoutParams(footerParams(ui));
            none.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    for (String cap : caps) {
                        LuaBridge.setGlobal(cap, false);
                    }
                    syncPermissionButtons(ui, caps, allow, ask);
                }
            });
            footer1.addView(all);
            footer1.addView(none);
            root.addView(footer1);

            LinearLayout footer2 = new LinearLayout(ui);
            footer2.setOrientation(LinearLayout.HORIZONTAL);
            footer2.setPadding(0, dp(ui, 6), 0, 0);
            Button forget = permissionButton(ui, r[5], false);
            forget.setLayoutParams(footerParams(ui));
            forget.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    LuaBridge.clearRemembered();
                    NexusToast.show(ui, ui.getString(r[6]), NexusToast.NEUTRAL);
                }
            });
            Button close = permissionButton(ui, r[7], false);
            close.setLayoutParams(footerParams(ui));
            close.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    if (dialog[0] != null) {
                        dialog[0].dismiss();
                    }
                }
            });
            footer2.addView(forget);
            footer2.addView(close);
            root.addView(footer2);

            // Scrollable: on a short screen the footer rows (Close) were
            // pushed off the bottom with no way back but Back.
            ScrollView scroll = new ScrollView(ui);
            scroll.addView(root);
            dialog[0] = new AlertDialog.Builder(ui)
                    .setTitle(r[0])
                    .setView(scroll)
                    .setCancelable(true)
                    .create();
            syncPermissionButtons(ui, caps, allow, ask);
            showDialog(ui, dialog[0]);
        } catch (Throwable t) {
            log("permissions dialog failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * A NexusDialog-themed context based on the application, not on whichever
     * Context happens to own the clicked row. A Service/row context produces a
     * dialog with GG's old theme; the application context also has no Activity
     * window token, which is what lets the dialog window be promoted above the
     * floating interface.
     */
    private static Context dialogContext() {
        Activity live = activity();
        Context base = live != null ? live : app;
        return base == null ? null : themedContext(base);
    }

    private static Context themedContext(Context base) {
        int theme = resourceId(base, "NexusDialog", "style");
        if (theme == 0) {
            theme = android.R.style.Theme_Material_Dialog_Alert;
        }
        // The ui-mode wrap rides the activity base context only; without it
        // here, dialogs raised over the floating interface resolve the
        // palette from the *system* night bits while their window surface
        // follows the picker — the permissions labels came out white on a
        // light dialog exactly that way. Wrapping again is a no-op when
        // the base already carries the override (Follow system returns
        // the base untouched).
        return new ContextThemeWrapper(wrapUiMode(base), theme);
    }

    /**
     * The Lua prompt builds Android's AlertDialog directly, so it asks for the
     * same themed builder here. Null means Nexus has not booted yet; the prompt
     * declines rather than showing a window with the wrong theme.
     */
    public static AlertDialog.Builder dialogBuilder() {
        Context ui = dialogContext();
        return ui == null ? null : new AlertDialog.Builder(ui);
    }

    /**
     * GameGuardian's single builder factory ({@code android.ext.f.c}) delegates
     * here, so every GG dialog gets NexusDialog instead of the framework's
     * default theme. Wrapping the caller's Context, rather than replacing it
     * with the application Context, preserves an Activity window token for the
     * dialogs that are shown inside an Activity.
     */
    public static AlertDialog.Builder dialogBuilder(Context base) {
        if (base == null) {
            return dialogBuilder();
        }
        return new AlertDialog.Builder(themedContext(base));
    }

    /**
     * Show above GG's floating interface.
     *
     * <p>An ordinary Activity dialog is a sub-window below the overlay panel.
     * The application-context dialog is given the same overlay type GG uses
     * (TYPE_APPLICATION_OVERLAY on API 26+, TYPE_PHONE below it), so it is a
     * separate top-level window created after the panel and therefore lands
     * above it. The Nexus surface and filled primary button mirror GG's dialog
     * funnel (android.ext.f.t) because host-built dialogs do not pass through
     * that funnel.
     */
    /**
     * Cap a dialog window at 85% of the screen height. Long content
     * (the process picker is the usual offender) otherwise grows the
     * window past the screen and pushes the buttons off it; capped,
     * the content scrolls inside its own bounds. Deferred with
     * {@code decor.post} so it also works when called just before
     * {@code show()}: by the time the runnable runs, layout is done.
     * Hooked from the f.t funnel, f.w and {@link #showDialog}.
     */
    public static void clampDialogHeight(final android.app.Dialog dialog) {
        try {
            if (dialog == null || dialog.getWindow() == null) {
                return;
            }
            final Window window = dialog.getWindow();
            final View decor = window.getDecorView();
            decor.post(new Runnable() {
                public void run() {
                    try {
                        if (!dialog.isShowing()) {
                            return;
                        }
                        applyDialogAccent(dialog);
                        // Second pass next frame: list rows (dialog choice
                        // items) bind during the first layout, after this
                        // runnable may have run, and would otherwise keep
                        // the static orange checkmarks.
                        decor.post(new Runnable() {
                            public void run() {
                                if (dialog.isShowing()) {
                                    applyDialogAccent(dialog);
                                }
                            }
                        });
                        // List rows bind during the first layout, which
                        // the posted runnables above can both precede —
                        // choice rows then keep stock checkmarks and
                        // stock-white span colours. One extra pass on
                        // the first global layout (rows exist by then)
                        // catches them; the listener removes itself.
                        decor.getViewTreeObserver()
                                .addOnGlobalLayoutListener(
                                new android.view.ViewTreeObserver
                                        .OnGlobalLayoutListener() {
                                    @Override
                                    public void onGlobalLayout() {
                                        try {
                                            decor.getViewTreeObserver()
                                                    .removeOnGlobalLayoutListener(this);
                                        } catch (Throwable ignored) {
                                        }
                                        if (dialog.isShowing()) {
                                            applyDialogAccent(dialog);
                                        }
                                    }
                                });
                        int max = (int) (decor.getResources().getDisplayMetrics()
                                .heightPixels * 0.85f);
                        if (decor.getHeight() > max) {
                            WindowManager.LayoutParams lp = window.getAttributes();
                            lp.height = max;
                            window.setAttributes(lp);
                        }
                    } catch (Throwable t) {
                        log("clampDialogHeight failed: " + ModuleLoader.describe(t));
                    }
                }
            });
        } catch (Throwable t) {
            log("clampDialogHeight failed: " + ModuleLoader.describe(t));
        }
    }

    private static void showDialog(Context ui, AlertDialog dialog) {
        if (ui == null || dialog == null) {
            return;
        }
        Window window = dialog.getWindow();
        if (window != null) {
            int surface = resourceId(ui, "nexus_bg_dialog", "drawable");
            if (surface != 0) {
                window.setBackgroundDrawableResource(surface);
            }
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    window.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
                } else {
                    window.setType(WindowManager.LayoutParams.TYPE_PHONE);
                }
            } catch (Throwable t) {
                log("dialog overlay type failed: " + ModuleLoader.describe(t));
            }
        }
        try {
            dialog.show();
        } catch (Throwable t) {
            log("dialog show failed: " + ModuleLoader.describe(t));
            return;
        }
        clampDialogHeight(dialog);
        Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        Button negative = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);
        Button neutral = dialog.getButton(AlertDialog.BUTTON_NEUTRAL);
        int margin = dp(ui, 12);
        if (positive != null) {
            int primary = resourceId(ui, "nexus_bg_primary", "drawable");
            if (primary != 0) {
                positive.setBackgroundResource(primary);
            }
            positive.setTextColor(colorValue(ui, "nexus_on_orange", 0xff1a1a1c));
            positive.setPadding(margin, 0, margin, 0);
        }
        // Bar buttons sit on the orange bar pill (NexusDialogBarButton):
        // dark ink is the only legible pairing there (nexus_text2 grey on
        // orange measured 1.11:1 — see UI-AUDIT P0-3).
        if (negative != null) {
            negative.setTextColor(colorValue(ui, "nexus_on_orange", 0xff1a1a1c));
            negative.setPadding(margin, 0, margin, 0);
        }
        if (neutral != null) {
            neutral.setTextColor(colorValue(ui, "nexus_on_orange", 0xff1a1a1c));
            neutral.setPadding(margin, 0, margin, 0);
        }
    }

    static int resourceId(Context context, String name, String kind) {
        try {
            return context.getResources().getIdentifier(
                    name, kind, context.getPackageName());
        } catch (Throwable t) {
            return 0;
        }
    }

    /**
     * A string resource by name.
     *
     * <p>The host is compiled before the resource table exists, so a string it
     * needs at runtime is looked up by name. The fallback is what the user
     * sees if the resource is missing, which is why it is the same wording.
     */
    private static String text(Context context, String name, String fallback) {
        int id = resourceId(context, name, "string");
        if (id == 0) {
            return fallback;
        }
        try {
            return context.getString(id);
        } catch (Throwable t) {
            return fallback;
        }
    }

    /** A colour resource by name, or 0 when it is missing. */
    private static int color(Context context, String name) {
        return resourceId(context, name, "color");
    }

    /**
     * A colour by resource name, resolved to the ARGB value setTextColor wants.
     *
     * <p>{@link #color} returns a resource ID, not a colour. Passing that ID
     * to setTextColor(int) reads 0x7f06xxxx as ARGB: a half-transparent navy,
     * which is the dark blue the note and the footer labels used to wear.
     */
    /**
     * The X86_64 format colour (yellow with pink in it), resolved by
     * name for the smali colour table ({@code n1.g}) and the row
     * renderer, which have no pinned colour id to reference.
     */
    public static int x64Color() {
        Activity liveActivity = activity();
        Context context = liveActivity != null ? liveActivity : app;
        return context == null ? 0xffffc773
                : colorValue(wrapUiMode(context), "nexus_x64", 0xffffc773);
    }

    @SuppressWarnings("deprecation")
    private static int colorValue(Context context, String name, int fallback) {
        int id = color(context, name);
        if (id == 0) {
            return fallback;
        }
        try {
            return context.getResources().getColor(id);
        } catch (Throwable t) {
            return fallback;
        }
    }

    /**
     * A button in the permissions dialog.
     *
     * <p>A choice button (Allow / Ask) wears nexus_bg_choice and carries a
     * check when its side is the one in effect. An action button (Allow all,
     * Forget script choices, Close) wears nexus_bg_button and never the check.
     * Orange fill on both: the selected choice and the footer actions, with
     * white labels.
     *
     * <p>The width is fixed so the pair stays even when the check appears on
     * one side only.
     */
    private static Button permissionButton(Context host, int text) {
        return permissionButton(host, text, true);
    }

    private static Button permissionButton(Context host, int text, boolean choice) {
        Button b = new Button(host);
        b.setTag(TAG_ACCENT_BUTTON);
        b.setText(text);
        b.setAllCaps(false);
        b.setGravity(Gravity.CENTER);
        b.setMinWidth(dp(host, 88));
        b.setMinimumWidth(dp(host, 88));
        b.setMinimumHeight(dp(host, 48));
        b.setPadding(dp(host, 10), 0, dp(host, 10), 0);
        int bg = resourceId(host, choice ? "nexus_bg_choice" : "nexus_bg_button",
                            "drawable");
        if (bg != 0) {
            b.setBackgroundResource(bg);
        }
        // The theme's android:buttonStyle paints this same orange pill on top
        // of our explicit one; clearing the tint list has kept the explicit
        // background visible since the tint-carrying styles were removed.
        b.setBackgroundTintList(null);
        if (choice) {
            int colors = resourceId(host, "nexus_choice_text", "color");
            if (colors != 0) {
                b.setTextColor(b.getResources().getColorStateList(colors));
            }
        } else {
            // Footer actions sit on the orange pill: dark ink (P0-3 pairing).
            b.setTextColor(colorValue(host, "nexus_on_orange", 0xff1a1a1c));
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(host, 6), 0, 0, 0);
        b.setLayoutParams(lp);
        return b;
    }

    /**
     * Paint the pair to match the stored state.
     *
     * <p>Three channels say the same thing: the fill (orange on the side in
     * effect), the check glyph, and the label colour. The side in effect is
     * also the side that cannot be clicked, which used to be the only cue --
     * and it was invisible, because nothing in the two selectors described
     * the disabled state.
     */
    private static void syncPermissionButtons(Context ui, String[] caps,
                                              Button[] allow, Button[] ask) {
        int check = resourceId(ui, "nexus_ic_check", "drawable");
        int accent = accentColor(ui);
        int normalInk = colorValue(wrapUiMode(ui), "nexus_text", 0xff17171a);
        int activeInk = onAccentInk(accent);
        for (int i = 0; i < caps.length; i++) {
            boolean on = LuaBridge.global(caps[i]);
            if (allow[i] != null) {
                styleChoice(ui, allow[i], on, check, accent, activeInk, normalInk);
            }
            if (ask[i] != null) {
                styleChoice(ui, ask[i], !on, check, accent, activeInk, normalInk);
            }
        }
    }

    /**
     * Apply one choice button's selected state and its accent colours.
     *
     * <p>The background is built fresh with the live accent on every sync:
     * mutating the XML state-list selector's child tints did not survive the
     * state flip on selection changes, so the newly selected side could show
     * the selector's static orange again. Building the selector states here
     * removes that dependency entirely.
     */
    private static void styleChoice(Context ui, Button b, boolean chosen,
                                    int check, int accent, int activeInk,
                                    int normalInk) {
        b.setSelected(chosen);
        b.setEnabled(true);
        markChosen(b, chosen, check);
        Context wrapped = wrapUiMode(ui);
        int surfaceAlt = colorValue(wrapped, "nexus_surface_alt", 0xff34343a);
        int surfaceHigh = colorValue(wrapped, "nexus_surface_high", 0xff2a2a2e);
        int divider = colorValue(wrapped, "nexus_divider", 0xff2e2e33);
        float density = ui.getResources().getDisplayMetrics().density;
        android.graphics.drawable.StateListDrawable states =
                new android.graphics.drawable.StateListDrawable();
        states.addState(new int[] {android.R.attr.state_pressed},
                choicePill(surfaceHigh, accent, density));
        states.addState(new int[] {android.R.attr.state_selected},
                choicePill(accent, accent, density));
        states.addState(new int[0],
                choicePill(surfaceAlt, divider, density));
        b.setBackground(states);
        b.setTag(TAG_NO_ACCENT_TINT);
        b.setTextColor(chosen ? activeInk : normalInk);
    }

    private static android.graphics.drawable.GradientDrawable choicePill(
            int fill, int stroke, float density) {
        android.graphics.drawable.GradientDrawable pill =
                new android.graphics.drawable.GradientDrawable();
        pill.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
        pill.setColor(fill);
        pill.setCornerRadius(16f * density);
        pill.setStroke(Math.max(1, Math.round(density)), stroke);
        return pill;
    }

    private static void markChosen(Button b, boolean chosen, int check) {
        if (chosen && check != 0) {
            b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, check, 0);
        } else {
            b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    /** Equal-width footer button with a gap on each side. */
    private static LinearLayout.LayoutParams footerParams(Context host) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(host, 4), 0, dp(host, 4), 0);
        return lp;
    }

    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density + 0.5f);
    }

    static String modulesDir() {
        return new File(app.getFilesDir(), MODULES_DIR).getAbsolutePath();
    }

    static void log(String message) {
        android.util.Log.e(TAG, message);
    }

    private static void importUri(final Uri uri) {
        if (executor == null) {
            importFailed(failure == null ? "executor not loaded" : failure);
            return;
        }
        // Copying and class-loading a dex is disk I/O; doing it in onPostResume
        // freezes the interface for as long as the provider takes to read.
        Thread t = new Thread(new Runnable() {
            public void run() {
                importUriNow(uri);
            }
        }, "NexusModules:import");
        t.start();
    }

    private static void importUriNow(Uri uri) {
        String unreadable = probeReadable(uri);
        if (unreadable != null) {
            importFailed(unreadable);
            return;
        }
        ModuleInfo existing = findByModuleId(idOfUri(uri));
        if (existing != null) {
            askReplace(uri, existing);
            return;
        }
        importReplaceNow(uri, null);
    }

    /** The copy is deferred to the next resume; proves the grant survived. */
    private static String probeReadable(Uri uri) {
        InputStream in = null;
        try {
            in = app.getContentResolver().openInputStream(uri);
            if (in == null) {
                return "the picked file cannot be opened";
            }
            if (in.read() < 0) {
                return "the picked file is empty";
            }
            return null;
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Throwable ignored) {
                    // nothing useful to do
                }
            }
        }
    }

    private static void importFailed(final String why) {
        log("import failed: " + why);
        final Activity a = activity();
        if (a == null || app == null) {
            return;
        }
        a.runOnUiThread(new Runnable() {
            public void run() {
                NexusToast.show(app, "Module not added: " + why, NexusToast.ERROR);
            }
        });
    }

    /**
     * Loads the Module Registry asset. Once per process, and a failure is kept
     * rather than retried: the asset either loads or it does not, and retrying
     * on every resume would re-extract and re-verify a broken dex forever. The
     * reason is shown on the executor's card instead.
     */
    private static void ensureExecutor() {
        if (executor != null || failure != null) {
            return;
        }
        if (app == null || rawId == 0) {
            return;
        }
        File dex = ModuleLoader.extract(app, rawId);
        if (dex == null) {
            failure = "executor asset unavailable";
            return;
        }
        ModuleLoader.Meta meta = new ModuleLoader.Meta();
        String[] err = new String[1];
        Object m = ModuleLoader.load(app, NexusHost.class.getClassLoader(), dex, meta, err);
        if (m == null) {
            failure = err[0];
            return;
        }
        if (!(m instanceof NexusExecutor)) {
            failure = "entry class does not implement NexusExecutor";
            return;
        }
        module = m;
        executor = (NexusExecutor) m;
        moduleName = meta.name.length() == 0 ? "Nexus module" : meta.name;
        moduleVersion = meta.version;
        ModuleLoader.call(m, "onLoad", new Class<?>[] { ModuleApi.class },
                new Object[] { api }, err);
        if (err[0] != null) {
            failure = err[0];                  // registered, but its init threw
        }
        log("Module Registry loaded: " + moduleName + " v" + moduleVersion);
    }

    private static void draw(Activity host, int[] r) {
        View list = host.findViewById(r[I_LIST]);
        if (!(list instanceof ViewGroup)) {
            return;
        }
        ViewGroup parent = (ViewGroup) list;
        // Preserve scroll across the rebuild below: modules report state
        // changes off-thread, and a full re-inflate used to jump the list
        // back to the top every time.
        final ScrollView scroller = findScroller(parent);
        final int savedScrollY = scroller == null ? 0 : scroller.getScrollY();
        parent.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(host);

        // The built-in registry is infrastructure, not something the user
        // installed, so it has no card: the tab lists user modules only.
        int count = 0;
        int running = 0;
        int errors = 0;
        List<ModuleInfo> modules = null;
        if (executor != null) {
            try {
                modules = executor.modules();
            } catch (Throwable t) {
                log("modules() failed: " + ModuleLoader.describe(t));
            }
        }
        java.util.Set<String> presentIds = new java.util.HashSet<String>();
        if (modules != null) {
            for (ModuleInfo s : modules) {
                presentIds.add(idOfPath(s.path()));
            }
        }
        if (modules != null) {
            for (ModuleInfo s : modules) {
                count++;
                if (s.state() == ModuleInfo.STATE_RUNNING) {
                    running++;
                }
                if (s.state() == ModuleInfo.STATE_ERROR) {
                    errors++;
                }
                ModuleCards.bind(inflater, parent, r, s.name(),
                        moduleMeta(host, s, presentIds), moduleDesc(host, r, s),
                        statusWord(host, r, s), statusColor(host, s),
                        s.version() > 0 ? "v" + s.version() : "",
                        iconFor(s), s);
            }
        }
        // "No modules" must mean "you have none", not "the loader failed": a
        // boot failure has no card of its own, so with nothing else to show the
        // empty state carries the reason instead of a misleading blank tab.
        View empty = host.findViewById(r[I_EMPTY]);
        if (empty != null) {
            boolean failed = count == 0 && failure != null;
            if (failed && empty instanceof TextView) {
                ((TextView) empty).setText(failure);
                ((TextView) empty).setTextColor(
                        colorValue(host, "nexus_bad", 0xffff5c5c));
            } else if (empty instanceof TextView) {
                ((TextView) empty).setText(
                        text(host, "nexus_str_no_extensions",
                                "No modules yet — tap + to add one"));
                ((TextView) empty).setTextColor(
                        colorValue(host, "nexus_text2", 0xffa8a8b0));
            }
            empty.setVisibility(count == 0 ? View.VISIBLE : View.GONE);
        }
        // Summary header + retry (found by name; no smali arg growth).
        View summary = host.findViewById(
                resourceId(host, "nexus_extensions_summary", "id"));
        if (summary instanceof TextView) {
            if (count > 0) {
                String text = formatted(host, "nexus_str_extensions_summary",
                        "%1$d modules \u00b7 %2$d running", count, running);
                if (errors > 0) {
                    text = text + " \u00b7 " + formatted(host,
                            "nexus_str_extensions_errors", "%1$d errors", errors);
                }
                ((TextView) summary).setText(text);
                summary.setVisibility(View.VISIBLE);
            } else {
                summary.setVisibility(View.GONE);
            }
        }
        View retry = host.findViewById(
                resourceId(host, "nexus_extensions_retry", "id"));
        if (retry != null) {
            retry.setVisibility(count == 0 && failure != null
                    ? View.VISIBLE : View.GONE);
            retry.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    failure = null;
                    ensureExecutor();
                    final Activity a = activity();
                    if (a != null && ids != null) {
                        draw(a, ids);
                    }
                }
            });
        }
        if (scroller != null && savedScrollY > 0) {
            scroller.post(new Runnable() {
                public void run() {
                    scroller.scrollTo(0, savedScrollY);
                }
            });
        }
    }

    private static ScrollView findScroller(View view) {
        android.view.ViewParent parent = view == null ? null : view.getParent();
        while (parent instanceof View) {
            if (parent instanceof ScrollView) {
                return (ScrollView) parent;
            }
            parent = ((View) parent).getParent();
        }
        return null;
    }

    private static String formatted(Context host, String name, String fallback,
                                    Object... args) {
        int id = resourceId(host, name, "string");
        if (id != 0) {
            try {
                return host.getString(id, args);
            } catch (Throwable ignored) {
            }
        }
        return String.format(Locale.US, fallback, args);
    }

    private static int iconFor(ModuleInfo s) {
        Context host = app;
        if (host == null) {
            return 0;
        }
        if (s.type() == ModuleInfo.Type.JAR || s.type() == ModuleInfo.Type.DEX) {
            return resourceId(host, "nexus_ic_archive", "drawable");
        }
        return resourceId(host, "nexus_ic_code", "drawable");
    }

    /** The module id its path implies: file name without the suffix. */
    static String idOfPath(String path) {
        if (path == null) {
            return "";
        }
        String label = new File(path).getName();
        String lower = label.toLowerCase(Locale.US);
        if (lower.endsWith(".lua") || lower.endsWith(".jar")
                || lower.endsWith(".dex")) {
            label = label.substring(0, label.length() - 4);
        }
        return label;
    }

    /**
     * The path relative to filesDir(), plus the size. Never an absolute path.
     *
     * <p>Also the autostart flag, because "Start autostart modules" is
     * otherwise a promise the user cannot check: a module that opted out
     * would silently ignore it.
     */
    private static String moduleMeta(Context host, ModuleInfo s,
                                     java.util.Set<String> presentIds) {
        String path = s.path() == null ? "" : s.path();
        String dir = modulesDir();
        String rel = path;
        if (rel.startsWith(dir)) {
            rel = rel.substring(dir.length());
        }
        while (rel.startsWith("/")) {
            rel = rel.substring(1);
        }
        if (rel.length() == 0) {
            rel = new File(path).getName();
        }
        String typeLabel;
        if (s.type() == ModuleInfo.Type.JAR) {
            typeLabel = text(host, "nexus_str_extension_jar", "JAR Module");
        } else if (s.type() == ModuleInfo.Type.DEX) {
            typeLabel = text(host, "nexus_str_extension_dex", "DEX Module");
        } else {
            typeLabel = text(host, "nexus_str_extension_lua", "Lua Module");
        }
        String meta = typeLabel + " \u00b7 " + rel + String.format(Locale.US,
                " \u00b7 %.1f KB", s.size() / 1024.0);
        if (s.autostart()) {
            meta = meta + " \u00b7 " + text(host, "nexus_str_extension_autostart", "autostart");
        }
        String[] deps = s.dependsOn();
        if (deps != null && deps.length > 0) {
            StringBuilder present = new StringBuilder();
            StringBuilder missing = new StringBuilder();
            for (String dep : deps) {
                if (presentIds != null && presentIds.contains(dep)) {
                    if (present.length() > 0) present.append(", ");
                    present.append(dep);
                } else {
                    if (missing.length() > 0) missing.append(", ");
                    missing.append(dep);
                }
            }
            if (missing.length() > 0) {
                meta = meta + " \u00b7 " + formatted(host,
                        "nexus_str_extension_missing", "missing %1$s",
                        missing.toString());
            } else if (present.length() > 0) {
                meta = meta + " \u00b7 " + formatted(host,
                        "nexus_str_extension_needs", "needs %1$s",
                        present.toString());
            }
        }
        return meta;
    }

    /**
     * The status line's colour.
     *
     * <p>Every state used to be the same grey, so a running module and a
     * failed one looked identical. The tokens for this already existed and
     * nothing used them.
     */
    static int statusColor(Context host, ModuleInfo s) {
        // JAR modules show as loaded (green) since they don't run.
        // colorValue, not color: color() is a resource ID, and feeding it to
        // setTextColor reads 0x7f06xxxx as a half-transparent navy ARGB.
        if ((s.type() == ModuleInfo.Type.JAR || s.type() == ModuleInfo.Type.DEX)) {
            return colorValue(host, "nexus_ok", 0xff4ade80);
        }
        switch (s.state()) {
            case ModuleInfo.STATE_RUNNING:
                return colorValue(host, "nexus_ok", 0xff4ade80);
            case ModuleInfo.STATE_ERROR:
                return colorValue(host, "nexus_bad", 0xffff5c5c);
            case ModuleInfo.STATE_FINISHED:
                return colorValue(host, "nexus_text", 0xffffffff);
            default:
                return colorValue(host, "nexus_text2", 0xffa8a8b0);
        }
    }

    /**
     * The card's description line: the author's own words. State lives in
     * the status pill ({@link #statusWord}) — it used to replace the
     * description while running, so a live module lost its explanation.
     */
    private static String moduleDesc(Activity host, int[] r, ModuleInfo s) {
        if (s.description() != null && s.description().length() > 0) {
            return s.description();
        }
        if (s.type() == ModuleInfo.Type.JAR) {
            return text(host, "nexus_str_extension_jar", "JAR Module");
        }
        if (s.type() == ModuleInfo.Type.DEX) {
            return text(host, "nexus_str_extension_dex", "DEX Module");
        }
        return "";
    }

    /** The status pill's word (no message text — the detail dialog has it). */
    private static String statusWord(Context host, int[] r, ModuleInfo s) {
        if (s.type() == ModuleInfo.Type.JAR || s.type() == ModuleInfo.Type.DEX) {
            return host.getString(r[I_LOADED]);
        }
        switch (s.state()) {
            case ModuleInfo.STATE_RUNNING:
                return host.getString(r[I_RUN]);
            case ModuleInfo.STATE_FINISHED:
                return host.getString(r[I_FIN]);
            case ModuleInfo.STATE_STOPPED:
                return host.getString(r[I_STOP]);
            case ModuleInfo.STATE_ERROR:
                return text(host, "nexus_str_extension_error_word", "Failed");
            case ModuleInfo.STATE_IDLE:
            default:
                return host.getString(r[I_IDLE]);
        }
    }

    /** Drop a module, then repaint. Called from a card's remove control. */
    private static void removeModule(ModuleInfo s) {
        if (executor == null || s == null) {
            return;
        }
        try {
            log("remove " + s.path() + " -> " + executor.remove(s.path()));
        } catch (Throwable t) {
            log("remove failed: " + ModuleLoader.describe(t));
        }
        rerender();
    }

    /**
     * Repaint after an action a card started.
     *
     * <p>Posted rather than called inline: the executor's own work may have run
     * off the main thread, and findViewById/setText need it back.
     */
    static void rerender() {
        final Activity a = activity();
        final int[] r = ids;
        if (a == null || r == null) {
            return;
        }
        a.runOnUiThread(new Runnable() {
            public void run() {
                activityRef = new java.lang.ref.WeakReference<Activity>(a);
                draw(a, r);
            }
        });
    }

    /** Runs the card's action, then repaints. */
    static void onRemoveClicked(ModuleInfo s) {
        if (s == null) {
            return;
        }
        final Activity a = activity();
        final int[] r = ids;
        if (a == null || r == null) {
            removeModule(s);
            return;
        }
        final Context ui = dialogContext();
        if (ui == null) {
            removeModule(s);
            return;
        }
        AlertDialog dialog = new AlertDialog.Builder(ui)
                .setTitle(r[I_REMOVE_TITLE])
                .setMessage(ui.getString(r[I_REMOVE_MSG],
                        s.name() == null ? s.path() : s.name()))
                .setPositiveButton(android.R.string.ok,
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                removeModule(s);
                            }
                        })
                .setNegativeButton(android.R.string.cancel, null)
                .create();
        showDialog(ui, dialog);
    }

    // --------------------------------------------------------- detail ---

    /** Card tap / long-press: the module detail dialog. */
    static void onModuleClicked(ModuleInfo module) {
        if (module == null) {
            return;
        }
        final ModuleInfo current = freshInfo(module.path());
        showModuleDetail(current != null ? current : module);
    }

    private static ModuleInfo freshInfo(String path) {
        if (executor == null || path == null) {
            return null;
        }
        try {
            List<ModuleInfo> modules = executor.modules();
            if (modules != null) {
                for (ModuleInfo info : modules) {
                    if (path.equals(info.path())) {
                        return info;
                    }
                }
            }
        } catch (Throwable t) {
            log("freshInfo failed: " + ModuleLoader.describe(t));
        }
        return null;
    }

    private static Button detailButton(final Context ui, String label) {
        Button button = new Button(ui);
        button.setTag(TAG_ACCENT_BUTTON);
        button.setText(label);
        button.setAllCaps(false);
        button.setGravity(Gravity.CENTER);
        button.setMinimumHeight(dp(ui, 48));
        button.setPadding(dp(ui, 12), 0, dp(ui, 12), 0);
        int bg = resourceId(ui, "nexus_bg_button", "drawable");
        if (bg != 0) {
            button.setBackgroundResource(bg);
            button.setBackgroundTintList(null);
        }
        button.setTextColor(colorValue(ui, "nexus_on_orange", 0xff1a1a1c));
        return button;
    }

    private static TextView detailLine(Context ui, String text, int sp,
                                       String colorName, int fallback,
                                       boolean mono, boolean selectable) {
        TextView view = new TextView(ui);
        view.setText(text == null ? "" : text);
        view.setTextSize(sp);
        view.setTextColor(colorValue(ui, colorName, fallback));
        if (mono) {
            view.setTypeface(android.graphics.Typeface.MONOSPACE);
        }
        if (selectable) {
            view.setTextIsSelectable(true);
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(ui, 4);
        view.setLayoutParams(params);
        return view;
    }

    private static void showModuleDetail(final ModuleInfo s) {
        final Context ui = dialogContext();
        if (ui == null || s == null) {
            return;
        }
        try {
            final AlertDialog[] holder = new AlertDialog[1];
            LinearLayout body = new LinearLayout(ui);
            body.setOrientation(LinearLayout.VERTICAL);
            body.setPadding(dp(ui, 20), dp(ui, 8), dp(ui, 20), dp(ui, 4));

            boolean library = s.type() == ModuleInfo.Type.JAR
                    || s.type() == ModuleInfo.Type.DEX;
            int[] r = ids;
            // Status pill line.
            String statusText = r != null ? statusWord(ui, r, s)
                    : text(ui, "nexus_str_extension_idle", "Idle");
            body.addView(detailLine(ui, statusText, 13,
                    "nexus_text", 0xffffffff, false, false));
            // Meta: type, version, size, id, path.
            StringBuilder meta = new StringBuilder();
            meta.append(s.type() == ModuleInfo.Type.JAR
                    ? text(ui, "nexus_str_extension_jar", "JAR Module")
                    : s.type() == ModuleInfo.Type.DEX
                    ? text(ui, "nexus_str_extension_dex", "DEX Module")
                    : text(ui, "nexus_str_extension_lua", "Lua Module"));
            if (s.version() > 0) {
                meta.append(" · v").append(s.version());
            }
            meta.append(" · ").append(String.format(Locale.US, "%.1f KB",
                    s.size() / 1024.0));
            body.addView(detailLine(ui, meta.toString(), 12,
                    "nexus_text2", 0xffa8a8b0, false, true));
            body.addView(detailLine(ui, idOfPath(s.path()), 12,
                    "nexus_text2", 0xffa8a8b0, true, true));
            body.addView(detailLine(ui, s.path(), 11,
                    "nexus_text2", 0xffa8a8b0, true, true));
            if (s.description() != null && s.description().length() > 0) {
                body.addView(detailLine(ui, s.description(), 13,
                        "nexus_text", 0xffffffff, false, true));
            }
            if (s.state() == ModuleInfo.STATE_ERROR && s.message() != null) {
                body.addView(detailLine(ui, s.message(), 12,
                        "nexus_bad", 0xffff5c5c, true, true));
            }
            // Dependencies with presence marks.
            String[] deps = s.dependsOn();
            if (deps != null && deps.length > 0) {
                java.util.Set<String> present = new java.util.HashSet<String>();
                if (executor != null && executor.modules() != null) {
                    for (ModuleInfo other : executor.modules()) {
                        present.add(idOfPath(other.path()));
                    }
                }
                StringBuilder depText = new StringBuilder(
                        text(ui, "nexus_str_module_dependencies", "Dependencies"));
                for (String dep : deps) {
                    depText.append("\n").append(present.contains(dep)
                            ? "✓ " : "✗ ").append(dep);
                }
                body.addView(detailLine(ui, depText.toString(), 12,
                        "nexus_text2", 0xffa8a8b0, true, false));
            }
            // JAR/DEX exports.
            if (library && executor != null) {
                try {
                    String[] spec = executor.jarSpec(idOfPath(s.path()));
                    if (spec != null && spec.length > 0) {
                        StringBuilder exports = new StringBuilder(
                                text(ui, "nexus_str_module_exports", "Exports"));
                        for (String record : spec) {
                            exports.append("\n").append(record.replace("\t", "  "));
                        }
                        body.addView(detailLine(ui, exports.toString(), 12,
                                "nexus_text2", 0xffa8a8b0, true, true));
                    }
                } catch (Throwable ignored) {
                }
            }

            // Actions, two per row.
            LinearLayout row1 = actionRow(ui, body);
            if (!library) {
                boolean running = s.state() == ModuleInfo.STATE_RUNNING;
                Button runStop = detailButton(ui, text(ui,
                        running ? "nexus_str_module_stop" : "nexus_str_module_run",
                        running ? "Stop" : "Run"));
                final String path = s.path();
                runStop.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        try {
                            if (running) {
                                executor.stop(path);
                            } else {
                                executor.run(path);
                            }
                        } catch (Throwable t) {
                            log("module action failed: " + ModuleLoader.describe(t));
                        }
                        if (holder[0] != null) holder[0].dismiss();
                        rerender();
                        ModuleInfo fresh = freshInfo(path);
                        if (fresh != null) {
                            showModuleDetail(fresh);
                        }
                    }
                });
                row1.addView(runStop, footerParams(ui));
            }
            Button autoToggle = detailButton(ui, text(ui,
                    "nexus_str_extension_autostart", "autostart") + ": "
                    + (s.autostart() ? "On" : "Off"));
            autoToggle.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    try {
                        executor.setAutostart(s.path(), !s.autostart());
                    } catch (Throwable t) {
                        log("setAutostart failed: " + ModuleLoader.describe(t));
                    }
                    if (holder[0] != null) holder[0].dismiss();
                    rerender();
                    ModuleInfo fresh = freshInfo(s.path());
                    if (fresh != null) {
                        showModuleDetail(fresh);
                    }
                }
            });
            row1.addView(autoToggle, footerParams(ui));

            LinearLayout row2 = actionRow(ui, body);
            Button copyId = detailButton(ui,
                    text(ui, "nexus_str_module_copy_id", "Copy id"));
            copyId.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    try {
                        android.content.ClipboardManager clipboard =
                                (android.content.ClipboardManager) ui.getSystemService(
                                        Context.CLIPBOARD_SERVICE);
                        clipboard.setPrimaryClip(android.content.ClipData.newPlainText(
                                "Nexus module", idOfPath(s.path())));
                        NexusToast.show(ui, text(ui, "nexus_str_module_copied",
                                "Copied"), NexusToast.NEUTRAL);
                    } catch (Throwable ignored) {
                    }
                }
            });
            row2.addView(copyId, footerParams(ui));
            if (!library) {
                Button source = detailButton(ui,
                        text(ui, "nexus_str_module_view_source", "View source"));
                source.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        showModuleSource(ui, s);
                    }
                });
                row2.addView(source, footerParams(ui));
            }

            LinearLayout row3 = actionRow(ui, body);
            Button remove = detailButton(ui,
                    text(ui, "nexus_str_module_remove", "Remove"));
            remove.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    if (holder[0] != null) holder[0].dismiss();
                    onRemoveClicked(s);
                }
            });
            row3.addView(remove, footerParams(ui));
            Button close = detailButton(ui,
                    text(ui, "nexus_str_perm_close", "Close"));
            close.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    if (holder[0] != null) holder[0].dismiss();
                }
            });
            row3.addView(close, footerParams(ui));

            ScrollView scroll = new ScrollView(ui);
            scroll.addView(body);
            holder[0] = new AlertDialog.Builder(ui)
                    .setTitle(s.name() == null ? idOfPath(s.path()) : s.name())
                    .setView(scroll)
                    .setCancelable(true)
                    .create();
            showDialog(ui, holder[0]);
        } catch (Throwable t) {
            log("module detail failed: " + ModuleLoader.describe(t));
        }
    }

    private static LinearLayout actionRow(Context ui, LinearLayout parent) {
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dp(ui, 8), 0, 0);
        parent.addView(row);
        return row;
    }

    private static void showModuleSource(Context ui, ModuleInfo s) {
        String source = "";
        try {
            String[] result = executor.luaSource(idOfPath(s.path()));
            if (result != null && result.length > 0 && result[0] != null) {
                source = result[0];
            }
        } catch (Throwable ignored) {
        }
        if (source.length() > 32000) {
            source = source.substring(0, 32000) + "\n… (truncated)";
        }
        TextView view = new TextView(ui);
        view.setText(source.length() == 0 ? "-" : source);
        view.setTextSize(12);
        view.setTypeface(android.graphics.Typeface.MONOSPACE);
        view.setTextColor(colorValue(ui, "nexus_text", 0xffffffff));
        view.setTextIsSelectable(true);
        view.setPadding(dp(ui, 20), dp(ui, 8), dp(ui, 20), dp(ui, 8));
        ScrollView scroll = new ScrollView(ui);
        scroll.addView(view);
        AlertDialog dialog = new AlertDialog.Builder(ui)
                .setTitle(idOfPath(s.path()))
                .setView(scroll)
                .setNegativeButton(android.R.string.cancel, null)
                .create();
        showDialog(ui, dialog);
    }

    // ------------------------------------------------------- replace ---

    /** Display-name based module id for a picked Uri (registry rules, lite). */
    private static String idOfUri(Uri uri) {
        String display = null;
        try {
            // DocumentsContract, not a ContentResolver.query: the engine
            // smali must never carry a ->query( invoke (see
            // test_invoke_arity — a six-register hand-written one once
            // failed verification). The document id is
            // "<volume>:<path>", e.g. "primary:Download/foo.lua".
            String docId = android.provider.DocumentsContract.getDocumentId(uri);
            if (docId != null) {
                int colon = docId.indexOf(':');
                display = colon >= 0 ? docId.substring(colon + 1) : docId;
            }
        } catch (Throwable ignored) {
        }
        if (display == null || display.length() == 0) {
            String segment = uri.getLastPathSegment();
            display = segment == null ? "" : android.net.Uri.decode(segment);
        }
        int slash = display.lastIndexOf('/');
        if (slash >= 0) {
            display = display.substring(slash + 1);
        }
        String lower = display.toLowerCase(Locale.US);
        if (lower.endsWith(".lua") || lower.endsWith(".jar")
                || lower.endsWith(".dex")) {
            display = display.substring(0, display.length() - 4);
        }
        StringBuilder out = new StringBuilder();
        boolean lastUnderscore = false;
        for (int i = 0; i < display.length() && out.length() < 48; i++) {
            char c = display.charAt(i);
            boolean ok = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')
                    || (c >= '0' && c <= '9') || c == '.' || c == '-' || c == '_';
            if (ok) {
                out.append(c);
                lastUnderscore = false;
            } else if (!lastUnderscore) {
                out.append('_');
                lastUnderscore = true;
            }
        }
        String id = out.toString();
        while (id.startsWith("_") || id.startsWith("-") || id.startsWith(".")) {
            id = id.substring(1);
        }
        while (id.endsWith("_") || id.endsWith("-") || id.endsWith(".")) {
            id = id.substring(0, id.length() - 1);
        }
        return id.length() == 0 ? "module" : id;
    }

    private static ModuleInfo findByModuleId(String moduleId) {
        if (executor == null || moduleId == null) {
            return null;
        }
        try {
            List<ModuleInfo> modules = executor.modules();
            if (modules != null) {
                for (ModuleInfo info : modules) {
                    if (moduleId.equals(idOfPath(info.path()))) {
                        return info;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    /** Re-import over an installed module: confirm, swap, keep its toggles. */
    private static void askReplace(final Uri uri, final ModuleInfo existing) {
        final Activity a = activity();
        final Context ui = dialogContext();
        if (a == null || ui == null) {
            importNow(uri, null);
            return;
        }
        a.runOnUiThread(new Runnable() {
            public void run() {
                AlertDialog dialog = new AlertDialog.Builder(ui)
                        .setTitle(text(ui, "nexus_str_module_replace_title",
                                "Replace this module?"))
                        .setMessage(formatted(ui, "nexus_str_module_replace_msg",
                                "%1$s is already installed. Replace it with the picked file?",
                                existing.name() == null ? idOfPath(existing.path())
                                        : existing.name()))
                        .setPositiveButton(text(ui, "nexus_str_module_replace",
                                "Replace"),
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface d, int w) {
                                        importNow(uri, existing);
                                    }
                                })
                        .setNegativeButton(android.R.string.cancel, null)
                        .create();
                showDialog(ui, dialog);
            }
        });
    }

    private static void importNow(final Uri uri, final ModuleInfo replacing) {
        Thread t = new Thread(new Runnable() {
            public void run() {
                importReplaceNow(uri, replacing);
            }
        }, "NexusModules:replace");
        t.start();
    }

    private static void importReplaceNow(Uri uri, ModuleInfo replacing) {
        if (executor == null) {
            importFailed("executor not loaded");
            return;
        }
        boolean wasAutostart = replacing != null && replacing.autostart();
        try {
            if (replacing != null) {
                executor.remove(replacing.path());
            }
            String id = executor.add(app, uri);
            if (id == null) {
                importFailed("the picked file is not a loadable module "
                        + "(.lua, .jar or .dex)");
                return;
            }
            if (replacing != null) {
                executor.setAutostart(id, wasAutostart);
                NexusToast.show(app, formatted(app, "nexus_str_module_updated",
                        "Updated %1$s", idOfPath(id)), NexusToast.OK);
            } else {
                NexusToast.show(app, formatted(app, "nexus_str_module_added",
                        "Added %1$s", idOfPath(id)), NexusToast.OK);
            }
            rerender();
        } catch (Throwable t) {
            importFailed(ModuleLoader.describe(t));
        }
    }


    // ------------------------------------------------- settings values ---

    /**
     * Fill the right-aligned value slot of every floating-settings row.
     * Called from the MainService delegate on every show of the Settings
     * tab (index 0), so values edited in dialogs are fresh on return.
     *
     * <p>Rows are the adapter's cached child views (field {@code a} on
     * ConfigListAdapter — the same array {@code getView} serves). Each
     * wrapped row is [label TextView, value TextView]; unwrapped rows
     * (separators) are skipped. Values come from the row's
     * {@code Config$p.a()} — GG's own "label + value" formatting —
     * reflected here with the label prefix stripped, so every row
     * formats exactly as its edit dialog does. Boolean items
     * (Config$p field {@code g}) map 0/1 to the On/Off strings.
     */
    public static void populateSettingsValues(View root) {
        try {
            if (root == null) {
                return;
            }
            // The floating settings page is inflated once, when the service
            // starts; repaint its accent bands/icons on every show so an
            // accent change reaches it without restarting the interface.
            applyAccentToTree(root);
            Context context = root.getContext();
            int listId = resourceId(context, "config_list", "id");
            View listView = listId == 0 ? null : root.findViewById(listId);
            if (!(listView instanceof android.widget.ListView)) {
                return;
            }
            Object adapter = ((android.widget.ListView) listView).getAdapter();
            if (adapter == null) {
                return;
            }
            java.lang.reflect.Field rowsField = null;
            for (Class<?> type = adapter.getClass(); type != null
                    && rowsField == null; type = type.getSuperclass()) {
                try {
                    rowsField = type.getDeclaredField("viewArray");
                } catch (NoSuchFieldException ignored) {
                }
            }
            if (rowsField == null) {
                return;
            }
            rowsField.setAccessible(true);
            Object rows = rowsField.get(adapter);
            if (!(rows instanceof View[])) {
                return;
            }
            for (View row : (View[]) rows) {
                // The prebuilt page views live in this array before the
                // ListView attaches them, and this hook runs inside the
                // tab-change callback — ahead of that layout pass — so
                // repainting the attached tree alone misses the bands on
                // the first show. Painting the array elements covers both.
                applyAccentToTree(row);
                // Page surface was resolved at inflation; repaint it in
                // the current palette or a theme flip leaves white ink
                // on the old light surface (or the reverse). Containers
                // only: band elements in this array carry the accent
                // background applyAccentToTree just painted.
                if (row instanceof ViewGroup) {
                    row.setBackgroundColor(colorValue(wrapUiMode(context),
                            "nexus_surface", 0xffffffff));
                }
                populateRow(context, row);
            }
        } catch (Throwable t) {
            log("populateSettingsValues failed: " + ModuleLoader.describe(t));
        }
    }

    private static void populateRow(Context context, View row) {
        if (!(row instanceof ViewGroup)) {
            return;
        }
        ViewGroup group = (ViewGroup) row;
        if (group.getChildCount() < 2) {
            return;
        }
        View labelView = group.getChildAt(0);
        View valueView = group.getChildAt(1);
        if (!(labelView instanceof TextView) || !(valueView instanceof TextView)) {
            return;
        }
        int rowId = row.getId();
        if (rowId <= 0) {
            return;
        }
        String entry;
        try {
            entry = context.getResources().getResourceEntryName(rowId);
        } catch (Throwable t) {
            return;
        }
        String label = String.valueOf(((TextView) labelView).getText());
        String value = settingsValueFor(context, entry, rowId, label);
        ((TextView) valueView).setText(value == null ? "" : value);
        // Row ink was resolved at inflation under the interface-start
        // palette; repaint it from a freshly wrapped context so a theme
        // flip reaches rows that are already showing.
        try {
            Context wc = wrapUiMode(context);
            int ink = colorValue(wc, "nexus_text", 0xffffffff);
            ((TextView) labelView).setTextColor(ink);
            ((TextView) valueView).setTextColor(
                    colorValue(wc, "nexus_text2", 0xffa8a8b0));
            android.graphics.drawable.Drawable[] compounds =
                    ((TextView) labelView).getCompoundDrawablesRelative();
            if (compounds != null && compounds.length > 0 && compounds[0] != null) {
                compounds[0].mutate().setTintList(
                        android.content.res.ColorStateList.valueOf(
                                accentColor(context)));
            }
        } catch (Throwable ignored) {
            // Cosmetic only; never fail the populate over a tint.
        }
    }

    private static String settingsValueFor(Context context, String entry,
                                           int rowId, String label) {
        if ("nexus_row_permissions".equals(entry)) {
            return "";
        }
        try {
            Class<?> configClass = Class.forName("org.vekendian.nexus.config.Config");
            Object item = configClass.getMethod("getOption", Integer.TYPE)
                    .invoke(null, rowId);
            if (item == null) {
                return "";
            }
            boolean boolItem = readBooleanField(item, "flag2");
            String value = null;
            try {
                Object combined = item.getClass().getMethod("getDisplayText").invoke(item);
                if (combined != null) {
                    value = stripLabelPrefix(combined.toString(), label);
                }
            } catch (Throwable ignored) {
                // Fall through to the field-based value below.
            }
            if (value == null || value.length() == 0) {
                int d = readIntField(item, "intValue6");
                value = boolItem
                        ? (d != 0 ? "1" : "0")
                        : Integer.toString(d);
            }
            if (boolItem) {
                String low = value.trim().toLowerCase(Locale.US);
                if ("0".equals(low) || "false".equals(low)) {
                    return text(context, "nexus_str_off", "Off");
                }
                if ("1".equals(low) || "true".equals(low)) {
                    return text(context, "nexus_str_on", "On");
                }
                try {
                    return text(context,
                            Integer.parseInt(low) != 0 ? "nexus_str_on" : "nexus_str_off",
                            Integer.parseInt(low) != 0 ? "On" : "Off");
                } catch (NumberFormatException ignored) {
                }
            }
            if (value.length() > 48) {
                value = value.substring(0, 47) + "…";
            }
            return value;
        } catch (Throwable t) {
            return "";
        }
    }

    /**
     * Extract the value tail from a {@code Config$p} display string
     * ("Label: value" / "Label value"). The label as shown in the row
     * may carry a trailing colon the resource string lacks (or vice
     * versa), so both forms are tried; when neither prefixes, the
     * last whitespace-separated token (the int/value tail of GG's
     * "label value" format) is used instead of echoing the label.
     */
    private static String stripLabelPrefix(String text, String label) {
        String t = text.trim();
        String l = label.trim();
        String value = null;
        if (l.length() > 0 && t.startsWith(l)) {
            value = t.substring(l.length());
        } else if (l.endsWith(":")) {
            String base = l.substring(0, l.length() - 1).trim();
            if (t.startsWith(base)) {
                value = t.substring(base.length());
            }
        }
        if (value != null) {
            int at = 0;
            while (at < value.length() && " :-".indexOf(value.charAt(at)) >= 0) {
                at++;
            }
            return value.substring(at).trim();
        }
        int sp = t.lastIndexOf(' ');
        return sp >= 0 ? t.substring(sp + 1).trim() : t;
    }

    private static int readIntField(Object target, String name) {
        for (Class<?> type = target.getClass(); type != null;
                type = type.getSuperclass()) {
            try {
                java.lang.reflect.Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                return field.getInt(target);
            } catch (NoSuchFieldException ignored) {
            } catch (Throwable t) {
                return 0;
            }
        }
        return 0;
    }

    private static boolean readBooleanField(Object target, String name) {
        for (Class<?> type = target.getClass(); type != null;
             type = type.getSuperclass()) {
            try {
                java.lang.reflect.Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                return field.getBoolean(target);
            } catch (NoSuchFieldException ignored) {
            } catch (Throwable t) {
                return false;
            }
        }
        return false;
    }


    // ------------------------------------------------------- accent colour ---

    /**
     * Accent source for the surfaces that carry Nexus orange in code
     * (the Home power card, the floating icon frame, marked-row tints):
     * the Nexus orange itself, or <em>follow system</em> — the dynamic
     * colour the system derives from the wallpaper (API 31+
     * {@code system_accent1_*}, API 27–30 wallpaper primary colour,
     * orange below that). Persisted per app in the {@code nexus_ui}
     * prefs, always read through the application context so activity,
     * service and themed-wrapper callers agree on the same file.
     */
    private static final String ACCENT_PREFS = "nexus_ui";
    private static final String ACCENT_KEY = "accent_mode";
    private static final int ACCENT_NEXUS = 0;
    private static final int ACCENT_MATERIAL = 1;

    private static Context accentContext(Context context) {
        try {
            Context appContext = app();
            if (appContext != null) {
                return appContext;
            }
        } catch (Throwable ignored) {
        }
        return context;
    }

    static int accentMode(Context context) {
        return readPrefInt(context, ACCENT_KEY, ACCENT_NEXUS);
    }

    /**
     * Accent/theme choices live in a plain file under filesDir.
     *
     * <p>SharedPreferences proved unsafe here: GG's crash-recovery sweep
     * deletes foreign prefs files ({@code nexus_ui.xml} vanished after
     * force-stop boots), and mirroring into GG's own prefs file gets
     * clobbered when its second process flushes a stale in-memory copy
     * over ours. A small {@code key=value} file written via tmp+rename
     * is immune to both. Older builds' prefs files are still read as a
     * legacy fallback so existing choices survive the move.
     */
    private static volatile java.util.Map<String, Integer> prefFileCache;

    private static java.io.File prefStateFile(Context c) {
        return new java.io.File(c.getFilesDir(), "nexus_ui_state.txt");
    }

    private static synchronized java.util.Map<String, Integer> prefFile(
            Context context) {
        if (prefFileCache != null) {
            return prefFileCache;
        }
        java.util.Map<String, Integer> map =
                new java.util.HashMap<String, Integer>();
        try {
            Context c = accentContext(context);
            if (c != null) {
                java.io.File f = prefStateFile(c);
                if (f.isFile()) {
                    java.io.BufferedReader reader = new java.io.BufferedReader(
                            new java.io.FileReader(f));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        int eq = line.indexOf('=');
                        if (eq > 0) {
                            try {
                                map.put(line.substring(0, eq).trim(),
                                        Integer.valueOf(
                                                line.substring(eq + 1).trim()));
                            } catch (Throwable ignored) {
                            }
                        }
                    }
                    reader.close();
                }
            }
        } catch (Throwable ignored) {
            // Fall through with whatever parsed (possibly empty).
        }
        prefFileCache = map;
        return map;
    }

    private static int readPrefInt(Context context, String key, int def) {
        try {
            Integer v = prefFile(context).get(key);
            if (v != null) {
                return v;
            }
            Context c = accentContext(context);
            if (c == null) {
                return def;
            }
            android.content.SharedPreferences primary = c.getSharedPreferences(
                    ACCENT_PREFS, Context.MODE_PRIVATE);
            if (primary.contains(key)) {
                return primary.getInt(key, def);
            }
            android.content.SharedPreferences mirror = c.getSharedPreferences(
                    c.getPackageName() + "_preferences", Context.MODE_PRIVATE);
            return mirror.contains(key) ? mirror.getInt(key, def) : def;
        } catch (Throwable t) {
            return def;
        }
    }

    private static void writePrefInt(Context context, String key, int value) {
        try {
            Context c = accentContext(context);
            if (c == null) {
                return;
            }
            synchronized (NexusHost.class) {
                java.util.Map<String, Integer> map = prefFile(context);
                map.put(key, value);
                java.io.File target = prefStateFile(c);
                java.io.File tmp = new java.io.File(
                        target.getParentFile(), target.getName() + ".tmp");
                java.io.BufferedWriter writer = new java.io.BufferedWriter(
                        new java.io.FileWriter(tmp));
                for (java.util.Map.Entry<String, Integer> e : map.entrySet()) {
                    writer.write(e.getKey() + "=" + e.getValue() + "\n");
                }
                writer.close();
                if (!tmp.renameTo(target)) {
                    // rename failed (cross-device never happens here);
                    // fall back to a direct write so the choice still lands.
                    java.io.BufferedWriter direct = new java.io.BufferedWriter(
                            new java.io.FileWriter(target));
                    for (java.util.Map.Entry<String, Integer> e : map.entrySet()) {
                        direct.write(e.getKey() + "=" + e.getValue() + "\n");
                    }
                    direct.close();
                    tmp.delete();
                }
            }
            // Keep the legacy prefs in step too, for downgrade paths.
            c.getSharedPreferences(ACCENT_PREFS, Context.MODE_PRIVATE)
                    .edit().putInt(key, value).apply();
            if (UI_MODE_KEY.equals(key)) {
                syncLaBConfig(value);
            }
        } catch (Throwable t) {
            log("writePrefInt failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Tag names that mark static (XML-inflated) views as accent surfaces.
     * The Home header, shortcut/env/settings icons, the floating settings
     * bands and the navbar pill carry them; {@link #applyAccentToTree}
     * repaints every marked view in the current accent, so an accent
     * change reaches views that were inflated before the picker ran.
     */
    public static final String TAG_ACCENT_ICON = "nexus_accent_icon";
    public static final String TAG_ACCENT_TEXT = "nexus_accent_text";
    public static final String TAG_ACCENT_BG = "nexus_accent_bg";
    /**
     * Solid full-bleed bands (floating settings separators): the colour
     * itself is swapped, not tinted — a tint does not reach a solid
     * colour drawable (or a ripple wrapping one), and these bars have no
     * shape worth preserving.
     */
    public static final String TAG_ACCENT_SOLID = "nexus_accent_solid";
    /**
     * Buttons filled with the static accent (the global pill, the
     * permissions choice selector): tinted per state at runtime — the
     * Filled states take the accent, the grey rest stays grey.
     */
    public static final String TAG_ACCENT_BUTTON = "nexus_accent_button";
    /** Opt-out for buttons that must keep their designed colours. */
    public static final String TAG_NO_ACCENT_TINT = "nexus_no_accent_tint";

    /**
     * Panel-show hook (from {@code MainService.c1()}): the restored tab
     * is never Agent (1) — the panel launches on Search (2) instead.
     * Tapping Agent after open is unaffected.
     */
    public static void forceSearchTabIfAgent(View root) {
        try {
            if (root instanceof android.widget.TabHost
                    && ((android.widget.TabHost) root).getCurrentTab() == 1) {
                ((android.widget.TabHost) root).setCurrentTab(2);
            }
        } catch (Throwable t) {
            log("forceSearchTabIfAgent failed: " + ModuleLoader.describe(t));
        }
    }

    /** The accent colour for the current choice (never throws). */
    public static int accentColor(Context context) {
        int orange = 0xFFFF7A00;
        try {
            Context c = accentContext(context);
            Context ui = wrapUiMode(c != null ? c : context);
            if (c == null) {
                c = context;
            }
            if (c != null && accentMode(c) == ACCENT_MATERIAL) {
                if (android.os.Build.VERSION.SDK_INT >= 31) {
                    int night = ui.getResources().getConfiguration().uiMode
                            & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
                    int id = night == android.content.res.Configuration.UI_MODE_NIGHT_YES
                            ? android.R.color.system_accent1_200
                            : android.R.color.system_accent1_300;
                    return ui.getColor(id);
                }
                if (android.os.Build.VERSION.SDK_INT >= 27) {
                    android.app.WallpaperColors colors =
                            android.app.WallpaperManager.getInstance(c)
                                    .getWallpaperColors(
                                            android.app.WallpaperManager.FLAG_SYSTEM);
                    if (colors != null && colors.getPrimaryColor() != null) {
                        return colors.getPrimaryColor().toArgb();
                    }
                }
            }
            if (ui != null) {
                int id = resourceId(ui, "nexus_orange", "color");
                if (id != 0) {
                    orange = ui.getColor(id);
                }
            }
        } catch (Throwable ignored) {
        }
        return orange;
    }

    private static boolean materialAccent(Context context) {
        return accentMode(context) == ACCENT_MATERIAL
                && android.os.Build.VERSION.SDK_INT >= 27;
    }

    /**
     * Marked-row tints (search results / saved list / settings "on"):
     * the selected (checked) colour is the accent at 38% alpha, the
     * highlight (focused row) the same hue at 16% — selected reads
     * darker so the two states stay tellable apart. Hooked from
     * {@code b3.a}, {@code y0$b.e} and the settings highlight site.
     */
    public static int rowSelectedColor(Context context) {
        return accentWithAlpha(context, 97);
    }

    public static int rowHighlightColor(Context context) {
        return accentWithAlpha(context, 41);
    }

    private static int accentWithAlpha(Context context, int alpha) {
        int color = accentColor(context);
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Repaint every accent-marked view under {@code root}. Views are marked
     * with {@code android:tag="nexus_accent_*"} in the generated layouts
     * (icons, the Home wordmark, section bands, the navbar pill) because the
     * stock resource colour is a compile-time constant: follow-system needs
     * a runtime pass. Called on activity resume, on every tab switch (both
     * the activity and the floating panel) and after a dialog is shown, so
     * a picker change lands immediately instead of waiting for recreation.
     */
    public static void applyAccentToTree(View root) {
        try {
            if (root == null) {
                return;
            }
            applyAccentNode(root, accentColor(root.getContext()));
        } catch (Throwable t) {
            log("applyAccentToTree failed: " + ModuleLoader.describe(t));
        }
    }

    private static void applyAccentNode(View view, int accent) {
        if (view == null) {
            return;
        }
        if (view instanceof android.widget.ProgressBar) {
            // Progress fills (search spinner/bars) wear the static
            // orange token; tint both determinate and indeterminate.
            android.content.res.ColorStateList tint =
                    android.content.res.ColorStateList.valueOf(accent);
            ((android.widget.ProgressBar) view).setProgressTintList(tint);
            ((android.widget.ProgressBar) view).setIndeterminateTintList(tint);
        }
        if (view instanceof EditText) {
            applySelectionLook((EditText) view, accent);
        }
        if (isScrollableContainer(view)) {
            applyScrollChrome(view, accent);
        }
        Object tag = view.getTag();
        if (TAG_ACCENT_ICON.equals(tag) && view instanceof android.widget.ImageView) {
            ((android.widget.ImageView) view).setImageTintList(
                    android.content.res.ColorStateList.valueOf(accent));
        } else if (TAG_ACCENT_TEXT.equals(tag) && view instanceof TextView) {
            ((TextView) view).setTextColor(accent);
        } else if (TAG_ACCENT_BG.equals(tag)) {
            android.graphics.drawable.Drawable bg = view.getBackground();
            if (bg instanceof android.graphics.drawable.ColorDrawable) {
                // A solid-colour background ignores background tints, so
                // swap the colour itself. Shapes (pill, FAB) keep their
                // corners by taking the tint path below.
                view.setBackground(new android.graphics.drawable.ColorDrawable(accent));
            } else {
                view.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(accent));
            }
        } else if (TAG_ACCENT_SOLID.equals(tag)) {
            view.setBackground(new android.graphics.drawable.ColorDrawable(accent));
            if (view instanceof TextView) {
                // Band labels wear the dark on-orange ink; on a dark
                // dynamic tone that vanishes — pick ink by luminance.
                ((TextView) view).setTextColor(onAccentInk(accent));
            }
        } else if (TAG_ACCENT_BUTTON.equals(tag)) {
            tintButtonBackground(view, accent);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                applyAccentNode(group.getChildAt(i), accent);
            }
        }
    }

    private static boolean isScrollableContainer(View view) {
        return view instanceof android.widget.ScrollView
                || view instanceof android.widget.HorizontalScrollView
                || view instanceof android.widget.AbsListView
                || view.getClass().getName().contains("RecyclerView");
    }

    /**
     * Keep a scroll container's overscroll glow and scrollbar thumb
     * off the static theme accent (the orange token), which stayed
     * orange under a follow-system picker — the glow on every edge
     * when a list is flung or held, and the thumb scrubber likewise.
     * The glow is switched off (no public recolour exists on
     * current releases); the thumb tint itself is best-effort
     * reflective, with the neutral layout drawable as fallback.
     */
    private static void applyScrollChrome(View view, int accent) {
        // Overscroll edge glow takes the static theme accent and
        // there is no public recolour on current releases (the
        // factory/fields moved behind hidden API), so the glow is
        // switched off instead of staying orange under a
        // follow-system picker. The reflective paths below still
        // tint where a release exposes them (older APIs).
        try {
            view.setOverScrollMode(View.OVER_SCROLL_NEVER);
        } catch (Throwable ignored) {
        }
        boolean factoryDone = false;
        try {
            java.lang.reflect.Method factoryGetter =
                    findMethodInHierarchy(View.class, "getEdgeEffectFactory");
            if (factoryGetter != null) {
                factoryGetter.setAccessible(true);
                Object factory = factoryGetter.invoke(view);
                factory.getClass().getMethod("setColor", int.class)
                        .invoke(factory, accent);
                factoryDone = true;
            }
        } catch (Throwable ignored) {
        }
        if (!factoryDone) {
            try {
                java.lang.reflect.Field factoryField =
                        View.class.getDeclaredField("mEdgeEffectFactory");
                factoryField.setAccessible(true);
                Object factory = factoryField.get(view);
                if (factory != null) {
                    factory.getClass().getMethod("setColor", int.class)
                            .invoke(factory, accent);
                    factoryDone = true;
                }
            } catch (Throwable ignored) {
            }
        }
        if (!factoryDone) {
            for (String name : new String[] {"mEdgeGlowTop",
                    "mEdgeGlowBottom", "mEdgeGlowLeft", "mEdgeGlowRight"}) {
                try {
                    java.lang.reflect.Field field =
                            View.class.getDeclaredField(name);
                    field.setAccessible(true);
                    Object effect = field.get(view);
                    if (effect instanceof android.widget.EdgeEffect) {
                        ((android.widget.EdgeEffect) effect)
                                .setColor(accent);
                    }
                } catch (Throwable ignored) {
                }
            }
        }
        try {
            java.lang.reflect.Field field =
                    View.class.getDeclaredField("mScrollBarDrawable");
            field.setAccessible(true);
            Object holder = field.get(view);
            if (holder != null) {
                for (java.lang.reflect.Field inner :
                        holder.getClass().getDeclaredFields()) {
                    if (!inner.getName().toLowerCase().contains("thumb")) {
                        continue;
                    }
                    try {
                        inner.setAccessible(true);
                        Object thumb = inner.get(holder);
                        if (thumb instanceof android.graphics.drawable.Drawable) {
                            ((android.graphics.drawable.Drawable) thumb).mutate()
                                    .setTintList(android.content.res.ColorStateList
                                            .valueOf((accent & 0x00FFFFFF) | 0x99000000));
                        }
                    } catch (Throwable ignored) {
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            java.lang.reflect.Field field =
                    View.class.getDeclaredField("mScrollBarThumb");
            field.setAccessible(true);
            Object thumb = field.get(view);
            if (thumb instanceof android.graphics.drawable.Drawable) {
                ((android.graphics.drawable.Drawable) thumb).mutate()
                        .setTintList(android.content.res.ColorStateList
                                .valueOf((accent & 0x00FFFFFF) | 0x99000000));
            }
        } catch (Throwable ignored) {
        }
    }

    private static java.lang.reflect.Method findMethodInHierarchy(
            Class<?> type, String name) {
        for (Class<?> current = type; current != null;
                current = current.getSuperclass()) {
            try {
                return current.getDeclaredMethod(name);
            } catch (NoSuchMethodException ignored) {
            }
        }
        return null;
    }

    /**
     * Retint an edit field's selection highlight and handle droplets
     * to the current accent. The highlight is public API; the
     * handles are tinted by the framework from the static theme
     * accent at load time, so they are reached reflectively
     * (best-effort: field names vary across releases, and the
     * handles are created lazily — force the load where the hook
     * exists, then tint whatever is there).
     */
    private static void applySelectionLook(final TextView text,
            final int accent) {
        try {
            text.setHighlightColor((accent & 0x00FFFFFF) | (0x4D << 24));
        } catch (Throwable ignored) {
        }
        tintHandles(text, accent);
        // Handles load lazily at selection time (after this walk), so
        // re-tint on every selection change as well. Fields are
        // replaced, not stacked, on repeated walks; GG's fields use
        // editor-action listeners, not selection listeners. The
        // listener type is absent from the compile stub, hence the
        // reflective proxy registration.
        try {
            Class<?> listenerType = Class.forName(
                    "android.widget.TextView$OnSelectionChangedListener");
            Object listener = java.lang.reflect.Proxy.newProxyInstance(
                    text.getClass().getClassLoader(),
                    new Class<?>[] {listenerType},
                    new java.lang.reflect.InvocationHandler() {
                        @Override
                        public Object invoke(Object proxy,
                                java.lang.reflect.Method method,
                                Object[] args) {
                            if ("onSelectionChanged".equals(
                                    method.getName())) {
                                tintHandles(text, accent);
                            }
                            return null;
                        }
                    });
            TextView.class.getMethod("setOnSelectionChangedListener",
                    listenerType).invoke(text, listener);
        } catch (Throwable ignored) {
        }
    }

    private static void tintHandles(TextView text, int accent) {
        try {
            java.lang.reflect.Field editorField =
                    TextView.class.getDeclaredField("mEditor");
            editorField.setAccessible(true);
            Object editor = editorField.get(text);
            if (editor == null) {
                return;
            }
            try {
                java.lang.reflect.Method load = editor.getClass()
                        .getDeclaredMethod("loadHandleDrawables");
                load.setAccessible(true);
                load.invoke(editor);
            } catch (Throwable ignored) {
            }
            // Known field names first…
            String[] names = {"mSelectHandleLeft", "mSelectHandleRight",
                    "mSelectHandleCenter", "mHandleLeft", "mHandleRight",
                    "mHandleCenter"};
            for (String name : names) {
                try {
                    java.lang.reflect.Field field = findFieldInHierarchy(
                            editor.getClass(), name);
                    if (field == null) {
                        continue;
                    }
                    field.setAccessible(true);
                    tintHandleObject(field.get(editor), accent);
                } catch (Throwable ignored) {
                }
            }
            // …then a generic sweep: newer releases moved the handles
            // into a selection controller (views, not drawables).
            java.util.ArrayList<Object> candidates =
                    new java.util.ArrayList<Object>();
            candidates.add(editor);
            for (java.lang.reflect.Field field :
                    editor.getClass().getDeclaredFields()) {
                if (!field.getName().toLowerCase().contains("controller")) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    Object controller = field.get(editor);
                    if (controller != null) {
                        candidates.add(controller);
                    }
                } catch (Throwable ignored) {
                }
            }
            for (Object candidate : candidates) {
                sweepHandleFields(candidate, accent, 0);
            }
        } catch (Throwable ignored) {
        }
    }

    private static void tintHandleObject(Object value, int accent) {
        if (value instanceof android.graphics.drawable.Drawable) {
            ((android.graphics.drawable.Drawable) value).mutate()
                    .setTintList(android.content.res.ColorStateList
                            .valueOf(accent));
        } else if (value instanceof android.widget.ImageView) {
            ((android.widget.ImageView) value).setColorFilter(accent);
        }
    }

    private static void sweepHandleFields(Object holder, int accent,
            int depth) {
        if (holder == null || depth > 1) {
            return;
        }
        for (java.lang.reflect.Field field :
                holder.getClass().getDeclaredFields()) {
            if (!field.getName().toLowerCase().contains("handle")) {
                continue;
            }
            try {
                field.setAccessible(true);
                Object value = field.get(holder);
                if (value instanceof android.graphics.drawable.Drawable
                        || value instanceof android.widget.ImageView) {
                    tintHandleObject(value, accent);
                } else if (value != null) {
                    sweepHandleFields(value, accent, depth + 1);
                }
            } catch (Throwable ignored) {
            }
        }
    }

    private static java.lang.reflect.Field findFieldInHierarchy(
            Class<?> type, String name) {
        for (Class<?> current = type; current != null;
                current = current.getSuperclass()) {
            try {
                return current.getDeclaredField(name);
            } catch (NoSuchFieldException ignored) {
            }
        }
        return null;
    }

    /**
     * Tint one accent-filled button. A ripple/shape takes the view tint
     * (the same path the dialog bar buttons use); a selector is tinted
     * per state so its grey unselected side is not dyed as well.
     */
    private static void tintButtonBackground(View view, int accent) {
        // CheckBox/RadioButton/Switch are Buttons too, but their visible
        // control is the button drawable, not the background; the pill
        // pass must never paint their labels with on-accent ink.
        if (view instanceof android.widget.CompoundButton) {
            return;
        }
        android.graphics.drawable.Drawable bg = view.getBackground();
        if (bg == null) {
            return;
        }
        if (bg instanceof android.graphics.drawable.StateListDrawable) {
            android.graphics.drawable.StateListDrawable selector =
                    (android.graphics.drawable.StateListDrawable) bg;
            for (int i = 0; i < selector.getStateCount(); i++) {
                boolean filled = false;
                int[] set = selector.getStateSet(i);
                if (set != null) {
                    for (int state : set) {
                        if (state == android.R.attr.state_selected
                                || state == android.R.attr.state_pressed) {
                            filled = true;
                            break;
                        }
                    }
                }
                android.graphics.drawable.Drawable item =
                        selector.getStateDrawable(i);
                if (item != null) {
                    item.mutate().setTintList(filled
                            ? android.content.res.ColorStateList.valueOf(accent)
                            : null);
                }
            }
        } else if (bg instanceof android.graphics.drawable.LayerDrawable) {
            // Pill + glyph layers (execute mode switch, file selector):
            // tinting the whole layer-list dyes the glyph into the pill
            // and it vanishes. Tint only the base layer (the pill).
            android.graphics.drawable.LayerDrawable layers =
                    (android.graphics.drawable.LayerDrawable) bg;
            android.graphics.drawable.Drawable pill = layers.getNumberOfLayers() > 0
                    ? layers.getDrawable(0) : null;
            if (pill != null) {
                pill.mutate().setTintList(
                        android.content.res.ColorStateList.valueOf(accent));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(onAccentInk(accent));
            }
        } else {
            view.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(accent));
            if (view instanceof Button) {
                // Ink follows the accent tone, not a fixed dark: on a
                // dark dynamic tone the on-orange ink vanishes.
                ((Button) view).setTextColor(onAccentInk(accent));
            }
        }
    }

    /**
     * Swap a checkbox's button drawable for Nexus's own selector with a
     * per-state tint (accent checked, text2 unchecked). The framework
     * checkbox drawable ignores external tints the same way the radio
     * checkmark did.
     */
    private static void applyCheckboxLook(android.widget.CompoundButton box) {
        try {
            // ToggleButton draws its own track/thumb; a button-drawable
            // swap would leave it blank. CheckBox/RadioButton are the
            // compound buttons with a swappable button drawable.
            if (box instanceof android.widget.ToggleButton) {
                return;
            }
            Context vc = box.getContext();
            String name = box instanceof android.widget.RadioButton
                    ? "nexus_ic_radio" : "nexus_ic_checkbox";
            int id = resourceId(vc, name, "drawable");
            if (id == 0) {
                return;
            }
            @SuppressWarnings("deprecation")
            android.graphics.drawable.Drawable d = vc.getResources()
                    .getDrawable(id).mutate();
            Context wrapped = wrapUiMode(vc);
            int grey = colorValue(wrapped, "nexus_text2", 0xffa8a8b0);
            d.setTintList(new android.content.res.ColorStateList(
                    new int[][] {
                            {android.R.attr.state_checked},
                            {}
                    },
                    new int[] {accentColor(vc), grey}));
            box.setButtonDrawable(d);
        } catch (Throwable t) {
            log("applyCheckboxLook failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Repaint float-panel texts whose colours were baked at inflation
     * under the interface-start palette (info row, status bar, empty
     * states): any text colour matching one palette's token value is
     * remapped to the other palette's value of the same token.
     */
    /**
     * Map of opposite-palette token value -&gt; current-palette value for
     * the ink tokens. A colour baked at inflation under the other
     * palette (dialog context created before a flip, {@code Tools.d0}
     * values cached at interface start) is recognised by its exact
     * value and remapped; colours already in the current palette are
     * never keys, so designed colours pass through untouched.
     */
    private static java.util.Map<Integer, Integer> paletteRemap(
            Context wrapped) {
        java.util.Map<Integer, Integer> remap =
                new java.util.HashMap<Integer, Integer>();
        try {
            android.content.res.Configuration lightCfg =
                    new android.content.res.Configuration(
                            wrapped.getResources().getConfiguration());
            android.content.res.Configuration darkCfg =
                    new android.content.res.Configuration(
                            wrapped.getResources().getConfiguration());
            int mask = android.content.res.Configuration.UI_MODE_NIGHT_MASK;
            lightCfg.uiMode = (lightCfg.uiMode & ~mask)
                    | android.content.res.Configuration.UI_MODE_NIGHT_NO;
            darkCfg.uiMode = (darkCfg.uiMode & ~mask)
                    | android.content.res.Configuration.UI_MODE_NIGHT_YES;
            Context light = wrapped.createConfigurationContext(lightCfg);
            Context dark = wrapped.createConfigurationContext(darkCfg);
            boolean night = (wrapped.getResources().getConfiguration().uiMode
                    & mask) == android.content.res.Configuration.UI_MODE_NIGHT_YES;
            String[] tokens = {
                    "nexus_text", "nexus_text2", "address", "region_code",
                    "region_system_code", "region_good", "region_other",
                    "region_slow", "type_dword", "type_float", "type_double",
                    "type_word", "type_byte", "type_qword", "type_xor",
                    "process_name", "process_pid", "process_size", "alert",
                    "pointer_executable", "pointer_executable_writable",
                    "pointer_writable", "pointer_readable", "pointer_unknown",
            };
            for (String token : tokens) {
                int lv = colorValue(light, token, 0);
                int dv = colorValue(dark, token, 0);
                if (lv != 0 && dv != 0 && lv != dv) {
                    remap.put(night ? lv : dv, night ? dv : lv);
                }
            }
        } catch (Throwable t) {
            log("paletteRemap failed: " + ModuleLoader.describe(t));
        }
        return remap;
    }

    private static void repaintFloatTexts(View root, Context wrapped) {
        try {
            repaintFloatTextsNode(root, paletteRemap(wrapped), 0);
        } catch (Throwable t) {
            log("repaintFloatTexts failed: " + ModuleLoader.describe(t));
        }
    }

    private static void repaintFloatTextsNode(View view,
            java.util.Map<Integer, Integer> remap, int depth) {
        if (view == null || depth > 12) {
            return;
        }
        // Every TextView is eligible, buttons and fields included: the
        // remap only fires on an exact opposite-palette token value, so
        // accent-pill ink (palette-independent) and semantic colours
        // already in the current palette are never touched. Excluding
        // Button/EditText here left their labels dark-on-dark after a
        // flip (checkbox labels are Buttons).
        if (view instanceof TextView) {
            Integer mapped = remap.get(
                    ((TextView) view).getCurrentTextColor());
            if (mapped != null) {
                ((TextView) view).setTextColor(mapped);
            }
            if (view instanceof EditText) {
                try {
                    android.content.res.ColorStateList hints =
                            ((EditText) view).getHintTextColors();
                    if (hints != null) {
                        Integer hintMapped = remap.get(
                                hints.getDefaultColor());
                        if (hintMapped != null) {
                            ((EditText) view).setHintTextColor(hintMapped);
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                repaintFloatTextsNode(group.getChildAt(i), remap, depth + 1);
            }
        }
    }

    /**
     * Tint every remaining button-like control in a dialog: code-created
     * buttons wear the theme's static orange pill without our tag, and
     * GG applies its own orange state backgrounds after show in places
     * (the search dialog's mode grid) — the walk runs after show, and
     * tagged buttons take the same per-state path, so both agree.
     * Buttons tagged {@link #TAG_NO_ACCENT_TINT} (Link's quiet outline)
     * keep their designed colours.
     */
    private static void tintAllDialogButtons(View view, int accent) {
        if (view == null) {
            return;
        }
        try {
            tintAllDialogButtonsNode(view, accent);
        } catch (Throwable t) {
            // One exotic background must not abort the rest of the walk.
            log("tintAllDialogButtons failed: " + ModuleLoader.describe(t));
        }
    }

    private static void tintAllDialogButtonsNode(View view, int accent) {
        if (!TAG_NO_ACCENT_TINT.equals(view.getTag())) {
            // Branch order matters: Switch, CheckBox and RadioButton all
            // extend CompoundButton extends Button, so a Button-first
            // chain silently sends every checkbox/radio/switch down the
            // pill path — its background gets tinted, its button
            // drawable keeps the framework's static orange, and its
            // label is painted with the on-pill ink (dark on the dark
            // dialog surface). Compound buttons must be matched first.
            if (view instanceof android.widget.Switch) {
                android.content.res.ColorStateList tint =
                        android.content.res.ColorStateList.valueOf(accent);
                ((android.widget.Switch) view).setThumbTintList(tint);
                ((android.widget.Switch) view).setTrackTintList(tint);
            } else if (view instanceof android.widget.CompoundButton
                    && !(view instanceof android.widget.ToggleButton)) {
                applyCheckboxLook((android.widget.CompoundButton) view);
            } else if (view instanceof Button) {
                tintButtonBackground(view, accent);
            } else if (view instanceof android.widget.CheckedTextView) {
                // Single-choice dialog rows: the framework radio keeps
                // its theme tint (static orange) despite setCheckMarkTintList,
                // so swap in a mutated copy carrying our state list.
                try {
                    Context vc = view.getContext();
                    int radioId = resourceId(vc, "nexus_ic_radio", "drawable");
                    if (radioId == 0) {
                        throw new IllegalStateException("no radio drawable");
                    }
                    @SuppressWarnings("deprecation")
                    android.graphics.drawable.Drawable radio = vc.getResources()
                            .getDrawable(radioId).mutate();
                    int grey = colorValue(wrapUiMode(vc), "nexus_text2", 0xffa8a8b0);
                    radio.setTintList(new android.content.res.ColorStateList(
                            new int[][] {
                                    {android.R.attr.state_checked},
                                    {}
                            },
                            new int[] {accent, grey}));
                    ((android.widget.CheckedTextView) view)
                            .setCheckMarkDrawable(radio);
                    // The stock layout also carries the framework radio as
                    // a start compound drawable; clear it so only the
                    // swapped checkmark shows.
                    ((android.widget.CheckedTextView) view)
                            .setCompoundDrawablesWithIntrinsicBounds(
                                    null, null, null, null);
                } catch (Throwable ignored) {
                    ((android.widget.CheckedTextView) view).setCheckMarkTintList(
                            android.content.res.ColorStateList.valueOf(accent));
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintAllDialogButtons(group.getChildAt(i), accent);
            }
        }
    }

    /**
     * Repaint dialog text that is in the wrong palette. Two sources:
     * GG's stock #FFFFFF/#AAAAAA (code and styles; invisible on a light
     * surface), and token values baked at inflation under the other
     * palette (dark ink on a dark surface after a flip — the search
     * dialog's encrypted-mode checkbox label is the known case: it is
     * a CheckBox, hence a Button, hence skipped by the old walk, and
     * the pill pass painted it with on-accent ink). Exact-value
     * matching only: designed colours and accent-pill buttons (whose
     * ink {@code tintButtonBackground} sets independently) pass
     * through, except that a plain Button whose colour is an
     * opposite-palette token is still remapped.
     */
    private static void tintDialogText(View view, Context wrapped) {
        if (view == null) {
            return;
        }
        tintDialogTextNode(view, wrapped, paletteRemap(wrapped), 0);
    }

    private static void tintDialogTextNode(View view, Context wrapped,
            java.util.Map<Integer, Integer> remap, int depth) {
        if (view == null || depth > 14) {
            return;
        }
        if (view instanceof TextView) {
            TextView text = (TextView) view;
            boolean pillButton = view instanceof Button
                    && !(view instanceof android.widget.CompoundButton);
            int current = text.getCurrentTextColor();
            Integer mapped = remap.get(current);
            if (mapped != null) {
                text.setTextColor(mapped);
            } else if (!pillButton && current == 0xFFFFFFFF) {
                text.setTextColor(
                        colorValue(wrapped, "nexus_text", 0xffffffff));
            } else if (!pillButton && current == 0xFFAAAAAA) {
                text.setTextColor(
                        colorValue(wrapped, "nexus_text2", 0xffa8a8b0));
            }
            fixWhiteSpans(text, wrapped);
            if (view instanceof EditText) {
                try {
                    android.content.res.ColorStateList hints =
                            ((EditText) view).getHintTextColors();
                    if (hints != null) {
                        int hint = hints.getDefaultColor();
                        Integer hintMapped = remap.get(hint);
                        if (hintMapped != null) {
                            ((EditText) view).setHintTextColor(hintMapped);
                        } else if (hint == 0xFFAAAAAA) {
                            ((EditText) view).setHintTextColor(
                                    colorValue(wrapped, "nexus_text2",
                                            0xffa8a8b0));
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintDialogTextNode(group.getChildAt(i), wrapped, remap,
                        depth + 1);
            }
        }
    }

    /**
     * GG colours some dialog row texts with foreground spans instead
     * of the view text colour — the Value Format dialog's first rows
     * carry hardcoded white ({@code n1.g()} entries 0-3 are -1), which
     * is invisible on a light surface no matter what the view colour
     * is remapped to. Rewrite white/grey spans to the current palette
     * ink; semantic spans (the other format rows) pass through.
     */
    private static void fixWhiteSpans(TextView text, Context wrapped) {
        try {
            CharSequence content = text.getText();
            if (!(content instanceof android.text.Spannable)) {
                return;
            }
            // Typed as Spanned for reads (length/getSpans live on
            // CharSequence/Spanned) and as Spannable only for writes.
            android.text.Spanned spanned = (android.text.Spanned) content;
            android.text.Spannable spannable =
                    (android.text.Spannable) content;
            android.text.style.ForegroundColorSpan[] spans =
                    spanned.getSpans(0, content.length(),
                            android.text.style.ForegroundColorSpan.class);
            if (spans == null || spans.length == 0) {
                return;
            }
            int ink = colorValue(wrapped, "nexus_text", 0xffffffff);
            int ink2 = colorValue(wrapped, "nexus_text2", 0xffa8a8b0);
            for (android.text.style.ForegroundColorSpan span : spans) {
                int colour = span.getForegroundColor();
                int mapped = colour == 0xFFFFFFFF ? ink
                        : colour == 0xFFAAAAAA ? ink2 : colour;
                if (mapped != colour) {
                    int start = spanned.getSpanStart(span);
                    int end = spanned.getSpanEnd(span);
                    int flags = spanned.getSpanFlags(span);
                    spannable.removeSpan(span);
                    spannable.setSpan(new android.text.style
                            .ForegroundColorSpan(mapped), start, end, flags);
                }
            }
        } catch (Throwable ignored) {
            // A text that resists span surgery keeps its stock colours.
        }
    }

    /** Retint a swapped-in accent background (execute mode switch). */
    public static void tintModeButton(View view) {
        if (view != null) {
            view.setTag(TAG_ACCENT_BUTTON);
            tintButtonBackground(view, accentColor(view.getContext()));
        }
    }

    /**
     * Repaint a list row's texts from the wrapped palette tokens.
     * Row colours (address/region/type semantics) were resolved at
     * inflation under the interface-start palette; after a theme flip
     * they would sit dark-on-dark (or pale-on-pale) until restart.
     * Called from the shared row-bind hook ({@code b3.a}) so every
     * rebind lands in the current palette. Unknown ids fall back to
     * the primary ink.
     */
    public static void tintRowTexts(View row) {
        try {
            if (row == null) {
                return;
            }
            tintRowTextsNode(row, wrapUiMode(row.getContext()), 0);
        } catch (Throwable t) {
            log("tintRowTexts failed: " + ModuleLoader.describe(t));
        }
    }

    private static void tintRowTextsNode(View view, Context wrapped, int depth) {
        if (view == null || depth > 4) {
            return;
        }
        if (view instanceof android.widget.CompoundButton
                && !(view instanceof android.widget.Switch)) {
            applyCheckboxLook((android.widget.CompoundButton) view);
        }
        if (view instanceof TextView && !(view instanceof Button)
                && !(view instanceof EditText)) {
            String token = "nexus_text";
            String entry = null;
            try {
                int id = view.getId();
                if (id > 0) {
                    entry = view.getContext().getResources()
                            .getResourceEntryName(id);
                }
            } catch (Throwable ignored) {
            }
            if (entry != null) {
                if ("address".equals(entry)) {
                    token = "address";
                } else if ("value_arm".equals(entry) || "value_arm8".equals(entry)) {
                    token = "region_code";
                } else if ("value_thumb".equals(entry)) {
                    token = "region_system_code";
                } else if (entry.startsWith("value_")) {
                    String suffix = entry.substring("value_".length());
                    String candidate = "type_" + suffix;
                    if (resourceId(wrapped, candidate, "color") != 0) {
                        token = candidate;
                    }
                } else if ("addr_item_type".equals(entry)
                        || "addr_item_region".equals(entry)) {
                    token = "nexus_text2";
                }
            }
            int fallback = ((TextView) view).getCurrentTextColor();
            ((TextView) view).setTextColor(colorValue(wrapped, token, fallback));
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintRowTextsNode(group.getChildAt(i), wrapped, depth + 1);
            }
        }
    }

    /**
     * Give every dialog EditText the outline-only field background,
     * tinted to the accent. The stock abc replacement is a filled
     * rounded rect (and its orange token stroke survives tinting as a
     * muddy multiply), so fields read as solid accent blocks.
     */
    private static void tintDialogFields(View view, int accent) {
        if (view == null) {
            return;
        }
        if (view instanceof EditText) {
            try {
                int bgId = resourceId(view.getContext(), "nexus_bg_field", "drawable");
                if (bgId != 0) {
                    android.graphics.drawable.Drawable bg = view.getContext()
                            .getResources().getDrawable(bgId).mutate();
                    bg.setTintList(
                            android.content.res.ColorStateList.valueOf(accent));
                    view.setBackground(bg);
                } else {
                    view.setBackgroundTintList(
                            android.content.res.ColorStateList.valueOf(accent));
                }
            } catch (Throwable ignored) {
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintDialogFields(group.getChildAt(i), accent);
            }
        }
    }

    /**
     * Recolour a dialog's action bar (positive/negative/neutral) to the
     * current accent. GG's funnel paints every bar button with the orange
     * pill; tinting the background keeps the shape and ripple while
     * replacing the static colour. Runs from {@link #clampDialogHeight},
     * which every GG dialog passes through, after the window is shown.
     */
    private static void applyDialogAccent(android.app.Dialog dialog) {
        try {
            if (!(dialog instanceof AlertDialog)) {
                return;
            }
            AlertDialog alert = (AlertDialog) dialog;
            Context context = alert.getContext();
            int accent = accentColor(context);
            Button[] buttons = new Button[] {
                    alert.getButton(AlertDialog.BUTTON_POSITIVE),
                    alert.getButton(AlertDialog.BUTTON_NEGATIVE),
                    alert.getButton(AlertDialog.BUTTON_NEUTRAL)};
            for (Button button : buttons) {
                if (button != null) {
                    button.setBackgroundTintList(
                            android.content.res.ColorStateList.valueOf(accent));
                }
            }
            View decor = alert.getWindow() == null ? null
                    : alert.getWindow().getDecorView();
            // Content buttons wear the same static orange fills (the
            // global pill in dialog layouts, the permissions choice and
            // footer buttons built in code) and the bar pass above never
            // reaches them. Those carry TAG_ACCENT_BUTTON, which the tree
            // pass below tints per state; code-built pills (Link's quiet
            // outline) are untagged and stay as designed. Field
            // underlines get the accent the same way.
            applyAccentToTree(decor);
            tintAllDialogButtons(decor, accent);
            tintDialogFields(decor, accent);
            tintDialogText(decor, wrapUiMode(context));
        } catch (Throwable t) {
            log("applyDialogAccent failed: " + ModuleLoader.describe(t));
            android.util.Log.e(TAG, "applyDialogAccent stack", t);
        }
    }

    /**
     * Tint the floating panel's tab strip: the selected tab's underline
     * (the state-selected item of GG's tab indicator selector, a stock
     * orange 9-patch) takes the current accent; every other state is
     * left untinted so unselected tabs keep GG's grey. Runs on every
     * floating tab switch ({@code nexusDebugTab}), on settings populate
     * and whenever the float frame is retinted after an accent change.
     * Accepts the TabHost, the TabWidget, or any ancestor of either.
     */
    public static void tintFloatChrome(View root) {
        try {
            if (root == null) {
                return;
            }
            android.widget.TabWidget widget = null;
            if (root instanceof android.widget.TabWidget) {
                widget = (android.widget.TabWidget) root;
            } else if (root instanceof android.widget.TabHost) {
                widget = ((android.widget.TabHost) root).getTabWidget();
            }
            if (widget == null) {
                widget = findTabWidget(root);
            }
            if (widget == null) {
                return;
            }
            int accent = accentColor(widget.getContext());
            for (int i = 0; i < widget.getChildCount(); i++) {
                tintTabNode(widget.getChildAt(i), accent, 0);
            }
            // Glyphs stay stock white (their shadow carries them over the
            // light scrim); only the current tab's glyph takes the accent.
            // Resolve the scrim through a freshly wrapped context: the
            // widget's own context froze at interface start, so after a
            // theme flip its tokens still answer in the old palette.
            Context context = wrapUiMode(widget.getContext());
            // Repaint the panel backdrop too: the TabHost background was
            // resolved at inflation and keeps the old palette's scrim.
            View host = root;
            while (host != null && !(host instanceof android.widget.TabHost)) {
                Object parent = host.getParent();
                host = parent instanceof View ? (View) parent : null;
            }
            if (host != null) {
                host.setBackgroundColor(
                        colorValue(context, "nexus_scrim", 0xc0000000));
            }
            repaintFloatTexts(root, context);
            // (Launch-tab redirect lives in forceSearchTabIfAgent, hooked
            // from MainService.c1() at panel-show time.)
            // Rebind visible list rows so their per-bind colours (row
            // texts via tintRowTexts) land in the current palette after
            // a flip instead of waiting for a scroll.
            if (host != null) {
                for (String listName : new String[] {
                        "addr_list", "saved_list", "mem_listview"}) {
                    int listId = resourceId(context, listName, "id");
                    View list = listId == 0 ? null : host.findViewById(listId);
                    if (list instanceof android.widget.ListView) {
                        Object adapter =
                                ((android.widget.ListView) list).getAdapter();
                        for (int depth = 0; depth < 4 && adapter != null; depth++) {
                            if (adapter instanceof android.widget.BaseAdapter) {
                                ((android.widget.BaseAdapter) adapter)
                                        .notifyDataSetChanged();
                                break;
                            }
                            try {
                                java.lang.reflect.Method wrapped = adapter.getClass()
                                        .getMethod("getWrappedAdapter");
                                Object inner = wrapped.invoke(adapter);
                                if (inner == null || inner == adapter) {
                                    break;
                                }
                                adapter = inner;
                            } catch (Throwable ignored) {
                                break;
                            }
                        }
                    }
                }
            }
            // Toolbar row follows the current tab: hidden on Settings (0),
            // Agent (1) and Debug (5). The delegate applies this on tab
            // change; applying it here too covers reopening the panel
            // directly on one of those tabs, when no change event fires.
            if (host instanceof android.widget.TabHost) {
                int toolbarId = resourceId(context, "toolbar_row", "id");
                View toolbar = toolbarId == 0 ? null : host.findViewById(toolbarId);
                if (toolbar != null) {
                    int cur = ((android.widget.TabHost) host).getCurrentTab();
                    toolbar.setVisibility(cur == 0 || cur == 1 || cur == 5
                            ? View.GONE : View.VISIBLE);
                }
            }
            int current = -1;
            for (int i = 0; i < widget.getChildCount(); i++) {
                if (widget.getChildAt(i).isSelected()) {
                    current = i;
                    break;
                }
            }
            int accentDim = (accent & 0x00FFFFFF) | (0xB3 << 24);
            for (int i = 0; i < widget.getChildCount(); i++) {
                tintGlyphs(widget.getChildAt(i),
                        i == current ? accent : accentDim, 0);
            }
            tintFloatGlyphs(root, widget, accent);
            // Tab counter badges wear the static orange counter fill;
            // they are accent surfaces like everything else in Follow mode.
            for (String counterName : new String[] {
                    "search_tab_counter", "saved_tab_counter"}) {
                View counter = findByName(root, counterName);
                if (counter != null && counter.getBackground() != null) {
                    counter.getBackground().mutate().setTintList(
                            android.content.res.ColorStateList.valueOf(accent));
                }
            }
            // The Debug panel only rebuilds on a tab-enter event; when
            // the panel reopens directly on Debug after a theme flip it
            // would keep the old palette's ink. Rebuilding here (boot
            // retint + every tab switch) covers both paths; on the debug
            // tab itself the delegate builds again right after — cheap
            // and idempotent.
            try {
                org.vekendian.nexus.debug.DebugHost.onTabShown(root);
            } catch (Throwable ignored) {
            }
            try {
                org.vekendian.nexus.link.AgentHost.onTabShown(root);
            } catch (Throwable ignored) {
            }
        } catch (Throwable t) {
            log("tintFloatChrome failed: " + ModuleLoader.describe(t));
        }
    }

    private static android.widget.TabWidget findTabWidget(View view) {
        if (view instanceof android.widget.TabWidget) {
            return (android.widget.TabWidget) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                android.widget.TabWidget found = findTabWidget(group.getChildAt(i));
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /** Tint every ImageView glyph under {@code view}; 0 clears the tint. */
    private static void tintGlyphs(View view, int color, int depth) {
        if (view == null || depth > 3) {
            return;
        }
        if (view instanceof android.widget.ImageView) {
            ((android.widget.ImageView) view).setImageTintList(color == 0 ? null
                    : android.content.res.ColorStateList.valueOf(color));
            // No elevation shadow: the tinted glyph carries itself.
            view.setElevation(0f);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintGlyphs(group.getChildAt(i), color, depth + 1);
            }
        }
    }

    /**
     * Tint the float's non-tab icons (panel header, info row, page
     * toolbars) with the accent: stock white glyphs vanish on the light
     * scrim, and solid ink reads as black blobs — the accent is visible
     * on both scrims without going black. The TabWidget subtree is
     * handled by the caller.
     */
    private static void tintFloatGlyphs(View view, View tabWidget, int accent) {
        if (view == null || view == tabWidget) {
            return;
        }
        if (view instanceof android.widget.ImageView && !isFloatLogo(view)) {
            ((android.widget.ImageView) view).setImageTintList(
                    android.content.res.ColorStateList.valueOf(accent));
            view.setElevation(0f);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintFloatGlyphs(group.getChildAt(i), tabWidget, accent);
            }
        }
    }

    private static boolean isFloatLogo(View view) {
        try {
            int id = view.getId();
            if (id <= 0) {
                return false;
            }
            String entry = view.getContext().getResources()
                    .getResourceEntryName(id);
            return "app_icon".equals(entry) || "small_icon".equals(entry);
        } catch (Throwable t) {
            return false;
        }
    }

    private static void tintTabNode(View view, int accent, int depth) {
        if (view == null || depth > 3) {
            return;
        }
        android.graphics.drawable.Drawable bg = view.getBackground();
        if (bg instanceof android.graphics.drawable.StateListDrawable) {
            android.graphics.drawable.StateListDrawable states =
                    (android.graphics.drawable.StateListDrawable) bg;
            for (int i = 0; i < states.getStateCount(); i++) {
                int[] set = states.getStateSet(i);
                boolean selected = false;
                if (set != null) {
                    for (int state : set) {
                        if (state == android.R.attr.state_selected) {
                            selected = true;
                            break;
                        }
                    }
                }
                android.graphics.drawable.Drawable item =
                        states.getStateDrawable(i);
                if (item != null) {
                    item = item.mutate();
                    item.setTintList(selected
                            ? android.content.res.ColorStateList.valueOf(accent)
                            : null);
                }
            }
        } else if (bg != null) {
            bg.mutate().setTintList(
                    android.content.res.ColorStateList.valueOf(accent));
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintTabNode(group.getChildAt(i), accent, depth + 1);
            }
        }
    }

    // ------------------------------------------------------------ ui mode ---

    /**
     * Appearance choice (Settings tab): follow the system night mode,
     * force light, or force dark — applied by wrapping the activity's
     * base context with a forced-night configuration (the values /
     * values-night split does the rest). GG has no AppCompat night
     * mode, so this is the platform mechanism it leaves us.
     */
    private static final String UI_MODE_KEY = "ui_mode";
    private static final int UI_FOLLOW = 0;
    private static final int UI_LIGHT = 1;
    private static final int UI_DARK = 2;

    static int uiModePref(Context context) {
        return readPrefInt(context, UI_MODE_KEY, UI_FOLLOW);
    }

    /**
     * Wrap a base context with the persisted ui-mode (light/dark)
     * forced into its configuration. Hooked from {@code La/a}'s
     * attachBaseContext right after GG's own context wrap, so the
     * activity — and everything it inflates — resolves values-night /
     * values per the choice. Follow-system returns the base untouched.
     * (Mutating the shared app Resources via updateConfiguration does
     * not reliably reach an activity whose framework reapplies its
     * own configuration, which is why this rides the base context.)
     */
    public static Context wrapUiMode(Context base) {
        try {
            if (base == null) {
                return null;
            }
            int mode = uiModePref(base);
            syncLaBConfig(mode);
            if (mode == UI_FOLLOW) {
                return base;
            }
            android.content.res.Configuration cfg =
                    new android.content.res.Configuration(
                            base.getResources().getConfiguration());
            int mask = android.content.res.Configuration.UI_MODE_NIGHT_MASK;
            cfg.uiMode = (cfg.uiMode & ~mask) | (mode == UI_DARK
                    ? android.content.res.Configuration.UI_MODE_NIGHT_YES
                    : android.content.res.Configuration.UI_MODE_NIGHT_NO);
            if (base instanceof Activity) {
                // createConfigurationContext() returns a plain ContextImpl with
                // no window token, so dialogs built on it fail with
                // BadTokenException unless they are overlays. A themed wrapper
                // keeps the Activity as its base (token intact) while applying
                // the forced configuration to its resources.
                android.view.ContextThemeWrapper wrapper =
                        new android.view.ContextThemeWrapper(base, 0);
                wrapper.applyOverrideConfiguration(cfg);
                return wrapper;
            }
            Context created = base.createConfigurationContext(cfg);
            // Some custom ROMs return a context with framework-only Resources
            // from createConfigurationContext; never hand that to inflation.
            try {
                if (!"Nexus".equals(created.getResources().getString(R.string.app_name))) {
                    return base;
                }
            } catch (Throwable ignored) {
                return base;
            }
            return created;
        } catch (Throwable t) {
            log("wrapUiMode failed: " + ModuleLoader.describe(t));
            return base;
        }
    }

    /**
     * Force the persisted appearance mode onto a configuration's night bits.
     * Shared with the La/b.g smali hook: La/b.g copies a caller's fresh
     * Configuration into the static d, and without this a component callback
     * carrying the system theme would wipe the picker's choice.
     */
    public static void applyUiModeToConfig(Configuration cfg) {
        if (cfg == null) {
            return;
        }
        applyUiModeBits(cfg, uiModePref(null));
    }

    private static void applyUiModeBits(Configuration cfg, int mode) {
        if (cfg == null) {
            return;
        }
        int mask = Configuration.UI_MODE_NIGHT_MASK;
        if (mode == UI_DARK) {
            cfg.uiMode = (cfg.uiMode & ~mask) | Configuration.UI_MODE_NIGHT_YES;
        } else if (mode == UI_LIGHT) {
            cfg.uiMode = (cfg.uiMode & ~mask) | Configuration.UI_MODE_NIGHT_NO;
        } else {
            int systemNight = android.content.res.Resources.getSystem()
                    .getConfiguration().uiMode & mask;
            cfg.uiMode = (cfg.uiMode & ~mask) | systemNight;
        }
    }

    private static Configuration baseLaBConfig() {
        try {
            Context c = app();
            if (c != null) {
                return new Configuration(c.getResources().getConfiguration());
            }
        } catch (Throwable ignored) {
        }
        return new Configuration(android.content.res.Resources.getSystem()
                .getConfiguration());
    }

    /**
     * Initialize La/b's static configuration before its resources wrapper
     * getResources() reads it (hooked from La/b.getResources smali). Without
     * this a first caller that never passed through La/b.g sees a null d and
     * the wrapper returns the unforced base resources.
     */
    public static void ensureLaBConfig() {
        try {
            Class<?> laB = Class.forName("org.vekendian.nexus.ui.base.FixThemeThemeContext");
            java.lang.reflect.Field field = findField(laB, "configuration3");
            if (field == null) {
                return;
            }
            field.setAccessible(true);
            if (field.get(null) instanceof Configuration) {
                return;
            }
        } catch (Throwable ignored) {
            return;
        }
        syncLaBConfig(uiModePref(null));
    }

    /**
     * GG's locale wrapper ({@code La/b}) caches a static
     * {@code Configuration d} and force-applies it onto the shared app
     * resources on every {@code getResources()} call. Left alone, that
     * snapshot keeps whatever night bits it captured first — once
     * dark, recreates stay dark no matter what the picker says.
     * Keep its night bits in sync with the ui-mode choice (system
     * bits for follow) so every consumer agrees.
     */
    private static void syncLaBConfig(int mode) {
        try {
            Class<?> laB = Class.forName("org.vekendian.nexus.ui.base.FixThemeThemeContext");
            java.lang.reflect.Field field = findField(laB, "configuration3");
            if (field == null) {
                return;
            }
            field.setAccessible(true);
            Object value = field.get(null);
            Configuration cfg;
            if (value instanceof Configuration) {
                cfg = new Configuration((Configuration) value);
            } else {
                cfg = baseLaBConfig();
            }
            applyUiModeBits(cfg, mode);
            if (!(value instanceof Configuration) || !cfg.equals(value)) {
                field.set(null, cfg);
            }
        } catch (Throwable t) {
            log("syncLaBConfig failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Theme row (app Settings tab): follow system / light / dark.
     * Saves, pushes the configuration override, dismisses, then
     * recreates the activity so every surface redraws in the new mode.
     */
    public static void showThemePicker(final Context context) {
        try {
            if (context == null) {
                return;
            }
            final CharSequence[] items = new CharSequence[] {
                    text(context, "nexus_str_theme_follow", "Follow system"),
                    text(context, "nexus_str_theme_light", "Light"),
                    text(context, "nexus_str_theme_dark", "Dark")};
            int current = uiModePref(context);
            AlertDialog.Builder builder = dialogBuilder(context);
            if (builder == null) {
                return;
            }
            builder.setTitle(text(context, "nexus_str_theme", "Theme"))
                    .setSingleChoiceItems(items, current,
                            new android.content.DialogInterface.OnClickListener() {
                                public void onClick(
                                        android.content.DialogInterface dialog, int which) {
                                    try {
                                        Context prefsContext = accentContext(context);
                                        writePrefInt(context, UI_MODE_KEY, which);
                                        log("theme saved mode=" + which);
                                        dialog.dismiss();
                                        if (context instanceof Activity) {
                                            ((Activity) context).recreate();
                                        }
                                        NexusToast.show(prefsContext, text(context,
                                                "nexus_str_theme_applied",
                                                "Theme updated"), NexusToast.OK);
                                    } catch (Throwable t) {
                                        log("theme apply failed: "
                                                + ModuleLoader.describe(t));
                                    }
                                }
                            })
                    .setNegativeButton(android.R.string.cancel, null);
            AlertDialog dialog = builder.create();
            showDialog(context instanceof Activity
                    ? (Activity) context : dialogContext(), dialog);
        } catch (Throwable t) {
            log("showThemePicker failed: " + ModuleLoader.describe(t));
        }
    }

    /** Ink that stays legible on {@code accent}: dark on light tones. */
    private static int onAccentInk(int accent) {
        double lum = (0.299 * android.graphics.Color.red(accent)
                + 0.587 * android.graphics.Color.green(accent)
                + 0.114 * android.graphics.Color.blue(accent)) / 255.0;
        return lum > 0.55 ? 0xFF1A1A1C : 0xFFFFFFFF;
    }

    private static int shade(int color, float factor) {
        int a = android.graphics.Color.alpha(color);
        int r = Math.min(255, Math.round(android.graphics.Color.red(color) * factor));
        int g = Math.min(255, Math.round(android.graphics.Color.green(color) * factor));
        int b = Math.min(255, Math.round(android.graphics.Color.blue(color) * factor));
        return android.graphics.Color.argb(a, r, g, b);
    }

    /** Current interface power state (r.nexusPower), false on any failure. */
    private static boolean powerState() {
        try {
            return org.vekendian.nexus.host.NexusMain.nexusPower;
        } catch (Throwable t) {
            return false;
        }
    }

    /**
     * Re-apply the accent to the Home power card (hooked at the tail of
     * {@code r.nexusApplyTab}, so it tracks picker changes made while
     * another tab was showing and survives layout re-inflation).
     */
    public static void refreshPowerCardAccent(Activity activity) {
        try {
            if (activity == null || activity.getWindow() == null) {
                return;
            }
            View decor = activity.getWindow().getDecorView();
            View card = findByName(decor, "nexus_power_card");
            applyPowerCardAccent(card, powerState());
            applyAccentToTree(decor);
        } catch (Throwable t) {
            log("refreshPowerCardAccent failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Hooked from {@code r.nexusPowerOn/Off} after the stock card
     * background is set: in Follow-system mode the running (orange
     * gradient) card is recoloured to the dynamic accent, the power
     * glyph and subtitle follow, and switching back restores the stock
     * resources. The off state is accent-free in both modes.
     */
    public static void applyPowerCardAccent(View card, boolean on) {
        try {
            if (card == null) {
                return;
            }
            Context context = card.getContext();
            if (!on) {
                int off = resourceId(context, "nexus_bg_ring_off", "drawable");
                if (off != 0) {
                    card.setBackgroundResource(off);
                }
                View sub = findByName(card, "nexus_power_sub");
                if (sub instanceof TextView) {
                    if (materialAccent(context)) {
                        ((TextView) sub).setTextColor(shade(accentColor(context), 0.68f));
                    } else {
                        int subColor = resourceId(context, "nexus_on_container", "color");
                        if (subColor != 0) {
                            ((TextView) sub).setTextColor(context.getColor(subColor));
                        }
                    }
                }
                return;
            }
            if (!materialAccent(context)) {
                int res = resourceId(context, "nexus_bg_ring_on", "drawable");
                if (res != 0) {
                    card.setBackgroundResource(res);
                }
                View icon = findByName(card, "nexus_power_icon");
                if (icon instanceof android.widget.ImageView) {
                    ((android.widget.ImageView) icon).setColorFilter(
                            0xFFFFE3CC, android.graphics.PorterDuff.Mode.SRC_IN);
                }
                View sub = findByName(card, "nexus_power_sub");
                int subColor = resourceId(context, "nexus_on_container", "color");
                if (sub instanceof TextView && subColor != 0) {
                    ((TextView) sub).setTextColor(context.getColor(subColor));
                }
                return;
            }
            int accent = accentColor(context);
            float density = context.getResources().getDisplayMetrics().density;
            android.graphics.drawable.GradientDrawable gradient =
                    new android.graphics.drawable.GradientDrawable(
                            android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT,
                            new int[] {accent, shade(accent, 0.72f)});
            gradient.setCornerRadius(28f * density);
            gradient.setStroke(Math.round(density),
                    shade(accent, 0.85f));
            card.setBackground(gradient);
            // Dynamic tones are light (accent1 200/300): white ink on
            // them washes out, so the ink follows the accent's luminance
            // instead of assuming a dark fill.
            int ink = onAccentInk(accent);
            View icon = findByName(card, "nexus_power_icon");
            if (icon instanceof android.widget.ImageView) {
                ((android.widget.ImageView) icon).setColorFilter(
                        ink, android.graphics.PorterDuff.Mode.SRC_IN);
            }
            View sub = findByName(card, "nexus_power_sub");
            if (sub instanceof TextView) {
                ((TextView) sub).setTextColor(ink);
            }
            View title = findByName(card, "nexus_power_title");
            if (title instanceof TextView) {
                ((TextView) title).setTextColor(ink);
            }
        } catch (Throwable t) {
            log("applyPowerCardAccent failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Hooked from {@code HotPoint$e.run} after the process icon is set:
     * in Material You mode the float frame's accent layer is retinted to
     * the dynamic colour (the black shade layer is left alone). The
     * layer is applied as the icon's foreground (API 23+), never its
     * background: an app icon larger than the ring would otherwise draw
     * over the outline it is supposed to sit inside.
     */
    public static void tintFloatFrame(View iconView) {
        try {
            if (iconView == null) {
                return;
            }
            Context context = iconView.getContext();
            // The frame must win over the app icon: several launchers ship
            // icons whose glyph bleeds past the tile, and as a *background*
            // the ring sits behind whatever the icon draws over it. As a
            // foreground it is stamped on top, and clips the icon's
            // corners to the ring either way.
            if (iconView instanceof android.widget.ImageView) {
                ((android.widget.ImageView) iconView).setScaleType(
                        android.widget.ImageView.ScaleType.FIT_CENTER);
            }
            clipFloatIcon(iconView, context);
            tintSpeedButtons(iconView, context);
            if (!materialAccent(context)) {
                int frame = resourceId(context, "nexus_bg_float_icon_frame", "drawable");
                if (frame != 0) {
                    applyFrameLayer(iconView,
                            context.getResources().getDrawable(frame));
                }
                return;
            }
            // Same geometry as nexus_bg_float_icon_frame.xml, built in
            // code: mutating the XML drawable does not stick, because
            // ShapeDrawable re-applies its ConstantState paint (the XML
            // stroke colour) on every draw. No shade layer: the tinted
            // ring alone reads over the game frame now.
            float density = context.getResources().getDisplayMetrics().density;
            int accent = accentColor(context);
            android.graphics.drawable.GradientDrawable ring =
                    new android.graphics.drawable.GradientDrawable();
            ring.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
            ring.setCornerRadius(8f * density);
            ring.setStroke(Math.round(2.3f * density), accent);
            int inset = Math.round(density);
            android.graphics.drawable.LayerDrawable layer =
                    new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[] {
                            new android.graphics.drawable.InsetDrawable(
                                    ring, inset, inset, inset, inset)});
            applyFrameLayer(iconView, layer);
        } catch (Throwable t) {
            log("tintFloatFrame failed: " + ModuleLoader.describe(t));
        }
    }

    /** Stamp the frame ring over the icon (background on API < 23). */
    @SuppressWarnings("deprecation")
    private static void applyFrameLayer(View iconView,
                                        android.graphics.drawable.Drawable layer) {
        if (layer == null) {
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            // The layout's background is the static orange frame drawable.
            // Leaving it in place under a Follow-system foreground ring lets
            // the orange show around the ring's anti-aliased edge; the layer
            // is the whole ring, so the old background must go.
            iconView.setBackground(null);
            iconView.setForeground(layer);
        } else {
            iconView.setBackground(layer);
        }
    }

    /** Clip the app icon to the frame's rounded rect, corners included. */
    private static void clipFloatIcon(final View iconView, Context context) {
        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
                final float radius = 8f * context.getResources()
                        .getDisplayMetrics().density;
                iconView.setClipToOutline(true);
                iconView.setOutlineProvider(
                        new android.view.ViewOutlineProvider() {
                            @Override
                            public void getOutline(View view,
                                                   android.graphics.Outline outline) {
                                outline.setRoundRect(0, 0, view.getWidth(),
                                        view.getHeight(), radius);
                            }
                        });
            }
        } catch (Throwable t) {
            log("clipFloatIcon failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * The speed buttons flanking the float icon carry stock white arrows
     * on a {@code nexus_surface} disc — invisible in the light palette.
     * Retint them (and the readout bars) with the accent, like every
     * other float icon.
     */
    private static void tintSpeedButtons(View iconView, Context context) {
        try {
            int accent = accentColor(context);
            android.content.res.ColorStateList tint =
                    android.content.res.ColorStateList.valueOf(accent);
            View ancestor = iconView;
            for (int depth = 0; depth < 4 && ancestor != null; depth++) {
                boolean tinted = false;
                for (String name : new String[] {"speed_dec", "speed_inc"}) {
                    View button = findByName(ancestor, name);
                    if (button instanceof android.widget.ImageView) {
                        ((android.widget.ImageView) button).setImageTintList(tint);
                        button.setElevation(0f);
                        tinted = true;
                    }
                }
                for (String name : new String[] {"progress_bar", "progress_bar_stage"}) {
                    View bar = findByName(ancestor, name);
                    if (bar instanceof android.widget.ProgressBar) {
                        ((android.widget.ProgressBar) bar).setProgressTintList(tint);
                        ((android.widget.ProgressBar) bar).setIndeterminateTintList(tint);
                        tinted = true;
                    }
                }
                if (tinted) {
                    return;
                }
                Object parent = ancestor.getParent();
                ancestor = parent instanceof View ? (View) parent : null;
            }
        } catch (Throwable t) {
            log("tintSpeedButtons failed: " + ModuleLoader.describe(t));
        }
    }

    /**
     * Settings-tab accent row: pick Nexus orange or Material You.
     * Applies immediately to the Home power card; the float frame
     * follows on its next icon bind (process attach / interface start).
     */
    public static void showAccentPicker(final Context context) {
        try {
            if (context == null) {
                return;
            }
            final CharSequence[] items = new CharSequence[] {
                    text(context, "nexus_str_accent_nexus", "Nexus orange"),
                    text(context, "nexus_str_theme_follow", "Follow system")};
            int current = accentMode(context);
            AlertDialog.Builder builder = dialogBuilder(context);
            if (builder == null) {
                return;
            }
            builder.setTitle(text(context, "nexus_str_accent", "Accent colour"))
                    .setSingleChoiceItems(items, current,
                            new android.content.DialogInterface.OnClickListener() {
                                public void onClick(
                                        android.content.DialogInterface dialog, int which) {
                                    try {
                                        writePrefInt(context, ACCENT_KEY, which);
                                        int readback = accentMode(context);
                                        log("accent saved mode=" + which
                                                + " readback=" + readback
                                                + " color=0x"
                                                + Integer.toHexString(
                                                        accentColor(context)));
                                        retintFloatFrameNow();
                                        if (context instanceof Activity) {
                                            refreshPowerCardAccent((Activity) context);
                                        }
                                        NexusToast.show(context, text(context,
                                                "nexus_str_accent_applied",
                                                "Accent updated"), NexusToast.OK);
                                        // Tagged XML views are tinted by the
                                        // next applyAccentToTree pass, but a
                                        // recreate also repaints stateful
                                        // widgets (checkboxes, ripples) that
                                        // resolved the static colour at
                                        // inflation time.
                                        dialog.dismiss();
                                        if (context instanceof Activity) {
                                            ((Activity) context).recreate();
                                        }
                                    } catch (Throwable t) {
                                        log("accent apply failed: "
                                                + ModuleLoader.describe(t));
                                    }
                                    dialog.dismiss();
                                }
                            })
                    .setNegativeButton(android.R.string.cancel, null);
            AlertDialog dialog = builder.create();
            showDialog(context instanceof Activity
                    ? (Activity) context : dialogContext(), dialog);
        } catch (Throwable t) {
            log("showAccentPicker failed: " + ModuleLoader.describe(t));
        }
    }


    // ------------------------------------------------- parallel search ---

    private static volatile Object parallelSearcher;
    private static volatile boolean searchParallelOn;
    private static volatile View searchRootView;
    private static volatile TextView searchWorkersView;
    private static volatile TextView searchProgressView;
    private static volatile View searchSingleButton;
    private static volatile View searchParallelButton;

    /**
     * Last fleet discovery (attached workers only), refreshed whenever
     * the Parallel button is tapped and after every parallel run. The
     * positive-button intercept consults it <em>before</em> taking the
     * search: with a fresh empty result it declines (stock single
     * search proceeds in the still-open dialog) instead of dismissing
     * the dialog and only then discovering there is nobody to search.
     */
    private static volatile List<FleetWorker> fleetCache;
    private static volatile long fleetCacheMs;

    private static void cacheFleet(List<FleetWorker> workers) {
        fleetCache = workers;
        fleetCacheMs = System.currentTimeMillis();
    }

    /** One fleet sibling found through its FleetProvider. */
    static final class FleetWorker {
        String pkg = "";
        String url = "";
        String token = "";
        String target = "";
        boolean linkOn;
        boolean tls;
        String fingerprint = "";
    }

    /**
     * Hooked from j2's dialog build: wire the Single/Parallel mode row
     * for this dialog instance. Parallel shows only for the initial
     * search variants (Searcher mode F == 0 number, 3 address); refine
     * and fuzzy variants keep the stock dialog untouched.
     */
    public static void installSearchParallel(Object searcher) {
        try {
            if (searcher == null) {
                return;
            }
            Object rootObj = searcher.getClass().getMethod("getRootView").invoke(searcher);
            if (!(rootObj instanceof View)) {
                return;
            }
            View root = (View) rootObj;
            View modeRow = findByName(root, "nexus_search_mode_row");
            if (modeRow == null) {
                return;
            }
            parallelSearcher = searcher;
            searchRootView = root;
            searchParallelOn = false;
            searchWorkersView = textViewByName(root, "nexus_search_workers");
            searchProgressView = textViewByName(root, "nexus_search_progress");
            int modeF = readIntField(searcher, "intValue2", -1);
            boolean initial = modeF == 0 || modeF == 3;
            modeRow.setVisibility(initial ? View.VISIBLE : View.GONE);
            searchSingleButton = findByName(root, "nexus_search_mode_single");
            searchParallelButton = findByName(root, "nexus_search_mode_parallel");
            updateModeButtons();
            if (searchSingleButton != null) {
                searchSingleButton.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        searchParallelOn = false;
                        updateModeButtons();
                        if (searchWorkersView != null) {
                            searchWorkersView.setVisibility(View.GONE);
                        }
                        if (searchProgressView != null) {
                            searchProgressView.setVisibility(View.GONE);
                        }
                    }
                });
            }
            if (searchParallelButton != null) {
                searchParallelButton.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        searchParallelOn = true;
                        updateModeButtons();
                        refreshWorkersSummary();
                    }
                });
            }
        } catch (Throwable t) {
            log("installSearchParallel failed: " + ModuleLoader.describe(t));
        }
    }

    private static void updateModeButtons() {
        if (searchSingleButton != null) {
            searchSingleButton.setSelected(!searchParallelOn);
            searchSingleButton.setAlpha(searchParallelOn ? 0.55f : 1f);
        }
        if (searchParallelButton != null) {
            searchParallelButton.setSelected(searchParallelOn);
            searchParallelButton.setAlpha(searchParallelOn ? 1f : 0.55f);
        }
    }

    /**
     * Positive-button intercept (j2.onClick head). Returns true when the
     * parallel coordinator took the search (dialog dismisses as usual;
     * completion is reported by toast + results in the Search tab).
     */
    public static boolean tryRunParallelSearch(Object j2, int which) {
        try {
            if (which != -1 || !searchParallelOn || j2 == null) {
                return false;
            }
            java.lang.reflect.Field field = findField(j2.getClass(), "searcher3");
            if (field == null) {
                return false;
            }
            field.setAccessible(true);
            Object searcher = field.get(j2);
            if (searcher == null || searcher != parallelSearcher) {
                return false;
            }
            if (readIntField(searcher, "intValue2", -1) != 0) {
                // v1: number search only (F == 0). Address mode (3) and
                // every later variant keep the stock single path.
                return false;
            }
            List<FleetWorker> cached = fleetCache;
            boolean fresh = cached != null
                    && System.currentTimeMillis() - fleetCacheMs < 60000L;
            if (fresh && cached.isEmpty()) {
                // Nobody to fan out to: keep the dialog and let GG's own
                // single search run, rather than dismissing into nothing.
                Context context = searchRootView != null
                        ? searchRootView.getContext() : app;
                if (context != null) {
                    NexusToast.show(context, text(context,
                            "nexus_str_search_no_workers_single",
                            "No workers attached — running single search"),
                            NexusToast.ERROR);
                }
                refreshWorkersSummary();
                return false;
            }
            if (!fresh) {
                refreshWorkersSummary();
            }
            startParallelSearch(searcher);
            return true;
        } catch (Throwable t) {
            log("tryRunParallelSearch failed: " + ModuleLoader.describe(t));
            return false;
        }
    }

    private static void refreshWorkersSummary() {
        final View root = searchRootView;
        final TextView workers = searchWorkersView;
        if (root == null || workers == null) {
            return;
        }
        final Context context = root.getContext();
        Thread thread = new Thread(new Runnable() {
            public void run() {
                final List<FleetWorker> attached = attachedWorkers(context);
                cacheFleet(attached);
                root.post(new Runnable() {
                    public void run() {
                        if (attached.isEmpty()) {
                            workers.setText(text(context,
                                    "nexus_str_search_no_workers",
                                    "No workers attached"));
                        } else {
                            workers.setText(formatted(context,
                                    "nexus_str_search_workers_attached",
                                    "%1$d workers attached", attached.size()));
                        }
                        workers.setVisibility(View.VISIBLE);
                    }
                });
            }
        }, "NexusFleet:discover");
        thread.setDaemon(true);
        thread.start();
    }

    /** Fleet siblings whose Link is on and target matches ours. */
    static List<FleetWorker> discoverFleet(Context context) {
        List<FleetWorker> out = new ArrayList<FleetWorker>();
        try {
            String own = context.getPackageName();
            List<android.content.pm.PackageInfo> packages =
                    context.getPackageManager().getInstalledPackages(0);
            for (android.content.pm.PackageInfo info : packages) {
                String pkg = info.packageName;
                if (pkg == null || !pkg.startsWith("org.vekendian.nexus")
                        || pkg.equals(own)) {
                    continue;
                }
                try {
                    Bundle bundle = context.getContentResolver().call(
                            Uri.parse("content://" + pkg + ".fleet"),
                            "info", null, null);
                    if (bundle == null) {
                        continue;
                    }
                    FleetWorker worker = new FleetWorker();
                    worker.pkg = pkg;
                    worker.url = bundle.getString("url", "");
                    worker.token = bundle.getString("token", "");
                    worker.target = bundle.getString("target", "");
                    worker.linkOn = bundle.getInt("linkOn", 0) != 0;
                    worker.tls = bundle.getInt("tls", 0) != 0;
                    worker.fingerprint = bundle.getString("fingerprint", "");
                    out.add(worker);
                } catch (Throwable ignored) {
                    // Not a fleet sibling (or not answering): skip it.
                }
            }
        } catch (Throwable t) {
            log("discoverFleet failed: " + ModuleLoader.describe(t));
        }
        return out;
    }

    private static List<FleetWorker> attachedWorkers(Context context) {
        String mine = null;
        try {
            mine = WatchHost.targetPackage();
        } catch (Throwable ignored) {
        }
        List<FleetWorker> out = new ArrayList<FleetWorker>();
        for (FleetWorker worker : discoverFleet(context)) {
            if (!worker.linkOn || worker.url.length() == 0) {
                continue;
            }
            if (worker.tls && worker.fingerprint.length() == 0) {
                // A TLS worker we cannot pin must never be contacted.
                continue;
            }
            if (mine != null && mine.length() > 0
                    && !mine.equals(worker.target)) {
                continue;
            }
            out.add(worker);
        }
        return out;
    }

    // -------------------------------------------------------- coordinator ---

    private static void startParallelSearch(final Object searcher) {
        Thread thread = new Thread(new Runnable() {
            public void run() {
                runParallelSearch(searcher);
            }
        }, "NexusSearch:parallel");
        thread.setDaemon(true);
        thread.start();
    }

    private static void runParallelSearch(Object searcher) {
        Context context = app;
        if (context == null) {
            return;
        }
        String summaryError = null;
        java.util.TreeSet<Long> hits = new java.util.TreeSet<Long>();
        int workersOk = 0;
        int workersTotal = 0;
        try {
            View root = searchRootView;
            if (root == null) {
                Object rootObj = searcher.getClass().getMethod("getRootView").invoke(searcher);
                root = rootObj instanceof View ? (View) rootObj : null;
            }
            if (root == null) {
                return;
            }
            String numberText = editText(root, "number");
            int type = spinnerSelected(root, "type");
            int sign = spinnerSelected(root, "sign_spinner");
            boolean encrypted = checkBoxChecked(root, "mode_hacking");
            long limit = parseLongOr(editText(root, "limit"), 0L);
            if (numberText.trim().length() == 0) {
                NexusToast.show(context, text(context,
                        "nexus_str_search_no_workers", "No workers attached"),
                        NexusToast.ERROR);
                return;
            }
            List<FleetWorker> workers = attachedWorkers(context);
            cacheFleet(workers);
            workersTotal = workers.size();
            if (workers.isEmpty()) {
                NexusToast.show(context, text(context,
                        "nexus_str_search_no_workers", "No workers attached"),
                        NexusToast.ERROR);
                return;
            }
            long mask = scriptLuaLong(context, "return gg.getRanges()");
            List<long[]> intervals = primaryIntervals(context);
            if (intervals.isEmpty()) {
                intervals = new ArrayList<long[]>();
                intervals.add(new long[] {0L, 0x7FFFFFFFFFFFL});
            }
            List<List<long[]>> shards = shardIntervals(intervals, workers.size());
            java.util.concurrent.ExecutorService pool =
                    java.util.concurrent.Executors.newFixedThreadPool(
                            Math.min(workers.size(), 8));
            List<java.util.concurrent.Future<java.util.TreeSet<Long>>> futures =
                    new ArrayList<java.util.concurrent.Future<java.util.TreeSet<Long>>>();
            for (int w = 0; w < workers.size(); w++) {
                final FleetWorker worker = workers.get(w);
                final List<long[]> mine = shards.get(w);
                final String textArg = numberText;
                final int typeArg = type;
                final int signArg = sign;
                final boolean encArg = encrypted;
                final long limitArg = limit;
                final long maskArg = mask;
                futures.add(pool.submit(new java.util.concurrent.Callable<
                        java.util.TreeSet<Long>>() {
                    public java.util.TreeSet<Long> call() throws Exception {
                        return runWorkerSlices(worker, mine,
                                textArg, typeArg, encArg, signArg, limitArg, maskArg);
                    }
                }));
            }
            for (java.util.concurrent.Future<java.util.TreeSet<Long>> future : futures) {
                try {
                    hits.addAll(future.get());
                    workersOk++;
                } catch (Throwable ignored) {
                    // Partial results still load; summary reports the count.
                }
            }
            pool.shutdown();
            if (!hits.isEmpty()) {
                loadHitsIntoPrimary(context, hits, type);
            }
        } catch (Throwable t) {
            summaryError = ModuleLoader.describe(t);
            log("parallel search failed: " + summaryError);
        }
        String summary;
        if (summaryError != null) {
            summary = summaryError;
        } else {
            summary = formatted(context, "nexus_str_search_parallel_done",
                    "%1$d hits · %2$d/%3$d workers", hits.size(), workersOk,
                    workersTotal);
        }
        NexusToast.show(context, summary,
                workersOk == workersTotal ? NexusToast.OK : NexusToast.ERROR);
        switchToSearchTab();
    }

    private static java.util.TreeSet<Long> runWorkerSlices(
            FleetWorker worker, List<long[]> slices, String text, int type,
            boolean encrypted, int sign, long limit, long mask) throws Exception {
        java.util.TreeSet<Long> out = new java.util.TreeSet<Long>();
        try {
            String clear = "gg.clearResults()\n"
                    + "gg.setRanges(" + mask + ")\n";
            postRun(worker, clear + "return true", 30000);
        } catch (Throwable t) {
            // Hard failure before any slice ran: propagate so the
            // coordinator counts this worker as failed, not empty-ok.
            throw new java.io.IOException(ModuleLoader.describe(t));
        }
        try {
            for (long[] slice : slices) {
                String chunk = "local ok,err=gg.searchNumber("
                        + luaString(text) + "," + type + "," + encrypted + ","
                        + sign + "," + slice[0] + "," + slice[1] + "," + limit + ")\n"
                        + "if ok~=true then return 'ERR' end\n"
                        + "return gg.getResultsCount()";
                String countText = postRun(worker, chunk, 130000);
                if (countText == null || "ERR".equals(countText.trim())) {
                    continue;
                }
                long count = parseLongOr(countText, 0L);
                for (long skip = 0; skip < count; skip += 1000) {
                    String page = "local r=gg.getResults(1000," + skip + ")\n"
                            + "local o={}\n"
                            + "for i=1,#r do o[#o+1]=r[i].address end\n"
                            + "return table.concat(o,',')";
                    String csv = postRun(worker, page, 30000);
                    if (csv == null) {
                        break;
                    }
                    for (String part : csv.split(",")) {
                        long addr = parseLongOr(part, -1L);
                        if (addr >= 0) {
                            out.add(addr);
                        }
                    }
                }
            }
        } catch (Throwable t) {
            log("worker " + worker.pkg + " failed: " + ModuleLoader.describe(t));
        }
        return out;
    }

    /** One /v1/run round trip; returns the chunk's result text or null. */
    private static String postRun(FleetWorker worker, String chunk, int timeoutMs)
            throws Exception {
        java.net.HttpURLConnection conn = (java.net.HttpURLConnection)
                new java.net.URL((worker.tls ? "https://" : "http://") + worker.url
                        + "/v1/run?timeout_ms=" + timeoutMs).openConnection();
        if (worker.tls) {
            pinTls(conn, worker.fingerprint);
        }
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(timeoutMs + 10000);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + worker.token);
        conn.setRequestProperty("Content-Type", "text/plain; charset=utf-8");
        conn.setDoOutput(true);
        java.io.OutputStream out = conn.getOutputStream();
        out.write(chunk.getBytes("UTF-8"));
        out.close();
        int code = conn.getResponseCode();
        java.io.InputStream in = code >= 400 ? conn.getErrorStream()
                : conn.getInputStream();
        StringBuilder body = new StringBuilder();
        if (in != null) {
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(in, "UTF-8"));
            String line;
            while ((line = reader.readLine()) != null) {
                body.append(line);
            }
            reader.close();
        }
        conn.disconnect();
        if (code != 200) {
            throw new java.io.IOException("worker " + worker.pkg + " HTTP " + code);
        }
        org.json.JSONObject json = new org.json.JSONObject(body.toString());
        Object result = json.opt("result");
        return result == null ? "" : String.valueOf(result);
    }

    /** Trust exactly the certificate whose SHA-256 matches the fleet worker's pin. */
    private static void pinTls(java.net.HttpURLConnection conn, final String pin)
            throws Exception {
        final String expected = pin.replace(":", "").toLowerCase(java.util.Locale.US);
        javax.net.ssl.TrustManager[] trust = new javax.net.ssl.TrustManager[]{
                new javax.net.ssl.X509TrustManager() {
                    public void checkClientTrusted(java.security.cert.X509Certificate[] chain,
                                                   String authType)
                            throws java.security.cert.CertificateException {
                        throw new java.security.cert.CertificateException("client certs not used");
                    }

                    public void checkServerTrusted(java.security.cert.X509Certificate[] chain,
                                                   String authType)
                            throws java.security.cert.CertificateException {
                        if (chain == null || chain.length == 0) {
                            throw new java.security.cert.CertificateException("no certificate");
                        }
                        try {
                            java.security.MessageDigest md =
                                    java.security.MessageDigest.getInstance("SHA-256");
                            byte[] digest = md.digest(chain[0].getEncoded());
                            StringBuilder hex = new StringBuilder(digest.length * 2);
                            for (byte b : digest) {
                                hex.append(String.format("%02x", b & 0xff));
                            }
                            if (!hex.toString().equals(expected)) {
                                throw new java.security.cert.CertificateException(
                                        "certificate pin mismatch");
                            }
                        } catch (java.security.cert.CertificateException e) {
                            throw e;
                        } catch (Exception e) {
                            throw new java.security.cert.CertificateException(e);
                        }
                    }

                    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                        return new java.security.cert.X509Certificate[0];
                    }
                }
        };
        javax.net.ssl.SSLContext context = javax.net.ssl.SSLContext.getInstance("TLS");
        context.init(null, trust, new java.security.SecureRandom());
        if (conn instanceof javax.net.ssl.HttpsURLConnection) {
            ((javax.net.ssl.HttpsURLConnection) conn)
                    .setSSLSocketFactory(context.getSocketFactory());
        }
    }

    private static List<long[]> primaryIntervals(Context context) {
        List<long[]> out = new ArrayList<long[]>();
        String text = scriptLuaString(context,
                "local r=gg.getRangesList() local o={} "
                        + "for i=1,#r do o[#o+1]=r[i].start..':'..r[i].end end "
                        + "return table.concat(o,',')");
        if (text != null) {
            for (String pair : text.split(",")) {
                String[] sides = pair.trim().split(":");
                if (sides.length == 2) {
                    long from = parseLongOr(sides[0], -1L);
                    long to = parseLongOr(sides[1], -1L);
                    if (from >= 0 && to > from) {
                        out.add(new long[] {from, to});
                    }
                }
            }
        }
        return out;
    }

    private static List<List<long[]>> shardIntervals(List<long[]> intervals,
                                                     int workers) {
        List<List<long[]>> out = new ArrayList<List<long[]>>();
        for (int i = 0; i < workers; i++) {
            out.add(new ArrayList<long[]>());
        }
        if (workers <= 0) {
            return out;
        }
        long total = 0;
        for (long[] interval : intervals) {
            total += interval[1] - interval[0];
        }
        long quota = (total + workers - 1) / workers;
        long page = 4096L;
        int worker = 0;
        long used = 0;
        for (long[] interval : intervals) {
            long at = interval[0];
            while (at < interval[1] && worker < workers) {
                long room = quota - used;
                long take = Math.min(interval[1] - at, Math.max(room, page));
                long end = at + take;
                out.get(worker).add(new long[] {at, end});
                used += take;
                at = end;
                if (used >= quota && worker < workers - 1) {
                    worker++;
                    used = 0;
                }
            }
        }
        return out;
    }

    private static void loadHitsIntoPrimary(Context context,
            java.util.TreeSet<Long> hits, int type) {
        if (WatchHost.busyLabel() != null) {
            NexusToast.show(context, text(context,
                    "nexus_str_search_no_workers", "No workers attached"),
                    NexusToast.ERROR);
            return;
        }
        List<Long> all = new ArrayList<Long>(hits);
        for (int at = 0; at < all.size(); at += 500) {
            StringBuilder chunk = new StringBuilder("return gg.loadResults({");
            int end = Math.min(at + 500, all.size());
            for (int i = at; i < end; i++) {
                if (i > at) {
                    chunk.append(',');
                }
                long addr = all.get(i);
                chunk.append("{address=").append(addr)
                        .append(",flags=").append(type).append('}');
            }
            chunk.append("})");
            scriptLuaString(context, chunk.toString());
        }
    }

    private static void switchToSearchTab() {
        try {
            Class<?> mainService = Class.forName("org.vekendian.nexus.service.MainService");
            java.lang.reflect.Field instance = mainService.getField("instance");
            Object service = instance.get(null);
            if (service != null) {
                service.getClass().getMethod("handleCurrentTab2", Integer.TYPE)
                        .invoke(service, 2);
            }
        } catch (Throwable ignored) {
        }
    }

    private static String scriptLuaString(Context context, String chunk) {
        try {
            Method lua = Class.forName("org.vekendian.nexus.script.Script")
                    .getMethod("lua", String.class);
            Object result = lua.invoke(null, chunk);
            return result == null ? "" : String.valueOf(result);
        } catch (Throwable t) {
            log("scriptLua failed: " + ModuleLoader.describe(t));
            return null;
        }
    }

    private static long scriptLuaLong(Context context, String chunk) {
        return parseLongOr(scriptLuaString(context, chunk), 0L);
    }

    private static long parseLongOr(String text, long fallback) {
        if (text == null) {
            return fallback;
        }
        try {
            return Long.parseLong(text.trim());
        } catch (Throwable t) {
            return fallback;
        }
    }

    private static String luaString(String value) {
        StringBuilder out = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '\\' || c == '"') {
                out.append('\\');
            }
            if (c != '\n' && c != '\r') {
                out.append(c);
            }
        }
        return out.append('"').toString();
    }

    private static View findByName(View root, String name) {
        int id = resourceId(root.getContext(), name, "id");
        return id == 0 ? null : root.findViewById(id);
    }

    private static TextView textViewByName(View root, String name) {
        View view = findByName(root, name);
        return view instanceof TextView ? (TextView) view : null;
    }

    private static String editText(View root, String name) {
        View view = findByName(root, name);
        if (view instanceof android.widget.EditText) {
            return String.valueOf(
                    ((android.widget.EditText) view).getText());
        }
        return "";
    }

    private static int spinnerSelected(View root, String name) {
        View view = findByName(root, name);
        if (view == null) {
            return 0;
        }
        try {
            Object value = view.getClass().getMethod("getSelected")
                    .invoke(view);
            return value instanceof Number ? ((Number) value).intValue() : 0;
        } catch (Throwable t) {
            return 0;
        }
    }

    private static boolean checkBoxChecked(View root, String name) {
        View view = findByName(root, name);
        return view instanceof android.widget.CompoundButton
                && ((android.widget.CompoundButton) view).isChecked();
    }

    private static java.lang.reflect.Field findField(Class<?> type, String name) {
        for (Class<?> cursor = type; cursor != null;
             cursor = cursor.getSuperclass()) {
            try {
                return cursor.getDeclaredField(name);
            } catch (NoSuchFieldException ignored) {
            }
        }
        return null;
    }

    private static int readIntField(Object target, String name, int fallback) {
        java.lang.reflect.Field field = findField(target.getClass(), name);
        if (field == null) {
            return fallback;
        }
        try {
            field.setAccessible(true);
            return field.getInt(target);
        } catch (Throwable t) {
            return fallback;
        }
    }

}