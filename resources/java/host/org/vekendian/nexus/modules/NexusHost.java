package org.vekendian.nexus.modules;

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
    private static Activity activity;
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
        activity = host;
        rawId = rawResId;
        applySystemBars(host);
        ensureExecutor();

        Uri uri = pending;
        if (uri != null) {
            // Cleared before the import so a re-entrant resume cannot import the
            // same document twice.
            pending = null;
            importUri(uri);
        }
        powerOn();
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
        activity = host;
        ids = new int[] { listId, emptyId, cardLayoutId, titleId, metaId, descId,
                removeId, strExecutor, strLoaded, strIdle, strRunning,
                strFinished, strStopped, strError, strRemoveTitle,
                strRemoveMsg };
        draw(host, ids);
    }

    /** Interface powered on (or resumed): start autostart modules. */
    public static void powerOn() {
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
        return activity;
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
            scope.setTextColor(colorValue(ui, "nexus_orange_dim", 0xffffb366));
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
        Context base = app != null ? app : activity;
        return base == null ? null : themedContext(base);
    }

    private static Context themedContext(Context base) {
        int theme = resourceId(base, "NexusDialog", "style");
        if (theme == 0) {
            theme = android.R.style.Theme_Material_Dialog_Alert;
        }
        return new ContextThemeWrapper(base, theme);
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
        return base == null ? null : new AlertDialog.Builder(themedContext(base));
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
        for (int i = 0; i < caps.length; i++) {
            boolean on = LuaBridge.global(caps[i]);
            if (allow[i] != null) {
                allow[i].setSelected(on);
                allow[i].setEnabled(true);
                markChosen(allow[i], on, check);
            }
            if (ask[i] != null) {
                ask[i].setSelected(!on);
                ask[i].setEnabled(true);
                markChosen(ask[i], !on, check);
            }
        }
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
        final Activity a = activity;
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
                    final Activity a = activity;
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
        final Activity a = activity;
        final int[] r = ids;
        if (a == null || r == null) {
            return;
        }
        a.runOnUiThread(new Runnable() {
            public void run() {
                activity = a;
                draw(a, r);
            }
        });
    }

    /** Runs the card's action, then repaints. */
    static void onRemoveClicked(ModuleInfo s) {
        if (s == null) {
            return;
        }
        final Activity a = activity;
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
        final Activity a = activity;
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
                    rowsField = type.getDeclaredField("a");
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
    }

    private static String settingsValueFor(Context context, String entry,
                                           int rowId, String label) {
        if ("nexus_row_link_server".equals(entry)) {
            boolean on = org.vekendian.nexus.link.LinkHost.running();
            return text(context, on ? "nexus_str_on" : "nexus_str_off",
                    on ? "On" : "Off");
        }
        if ("nexus_row_link_activity".equals(entry)
                || "nexus_row_permissions".equals(entry)) {
            return "";
        }
        try {
            Class<?> configClass = Class.forName("android.ext.Config");
            Object item = configClass.getMethod("b", Integer.TYPE)
                    .invoke(null, rowId);
            if (item == null) {
                return "";
            }
            Object combined = item.getClass().getMethod("a").invoke(item);
            if (combined == null) {
                return "";
            }
            String text = combined.toString();
            String value = text;
            if (label.length() > 0 && text.startsWith(label)) {
                value = text.substring(label.length());
                int at = 0;
                while (at < value.length() && " :-".indexOf(value.charAt(at)) >= 0) {
                    at++;
                }
                value = value.substring(at).trim();
            }
            if (readBooleanField(item, "g")) {
                String low = value.trim().toLowerCase(Locale.US);
                if ("0".equals(low) || "false".equals(low)) {
                    return text(context, "nexus_str_off", "Off");
                }
                if ("1".equals(low) || "true".equals(low)) {
                    return text(context, "nexus_str_on", "On");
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


    // ------------------------------------------------- parallel search ---

    private static volatile Object parallelSearcher;
    private static volatile boolean searchParallelOn;
    private static volatile View searchRootView;
    private static volatile TextView searchWorkersView;
    private static volatile TextView searchProgressView;
    private static volatile View searchSingleButton;
    private static volatile View searchParallelButton;

    /** One fleet sibling found through its FleetProvider. */
    static final class FleetWorker {
        String pkg = "";
        String url = "";
        String token = "";
        String target = "";
        boolean linkOn;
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
            Object rootObj = searcher.getClass().getMethod("k").invoke(searcher);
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
            int modeF = readIntField(searcher, "F", -1);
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
            java.lang.reflect.Field field = findField(j2.getClass(), "j");
            if (field == null) {
                return false;
            }
            field.setAccessible(true);
            Object searcher = field.get(j2);
            if (searcher == null || searcher != parallelSearcher) {
                return false;
            }
            if (readIntField(searcher, "F", -1) != 0) {
                // v1: number search only (F == 0). Address mode (3) and
                // every later variant keep the stock single path.
                return false;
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
                Object rootObj = searcher.getClass().getMethod("k").invoke(searcher);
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
                new java.net.URL("http://" + worker.url + "/v1/run?timeout_ms="
                        + timeoutMs).openConnection();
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
            Class<?> mainService = Class.forName("android.ext.MainService");
            java.lang.reflect.Field instance = mainService.getField("instance");
            Object service = instance.get(null);
            if (service != null) {
                service.getClass().getMethod("U0", Integer.TYPE)
                        .invoke(service, 1);
            }
        } catch (Throwable ignored) {
        }
    }

    private static String scriptLuaString(Context context, String chunk) {
        try {
            Method lua = Class.forName("android.ext.Script")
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