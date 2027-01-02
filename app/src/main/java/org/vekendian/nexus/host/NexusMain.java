package org.vekendian.nexus.host;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import org.vekendian.nexus.R;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;

import org.vekendian.nexus.link.LinkHost;
import org.vekendian.nexus.modules.NexusAnim;
import org.vekendian.nexus.modules.NexusHost;

/**
 * The Nexus home page: the three-tab panel switch, the power card, the
 * ENVIRONMENT readout and the MODULES tab bridge.
 *
 * <p>Ported from the v1 patcher's injected smali ({@code r.smali} /
 * {@code MainActivity}). GameGuardian's activity only carries small calls into
 * this class from its click and lifecycle methods.
 */
public final class NexusMain {
    public static final int TAB_HOME = 0;
    public static final int TAB_EXTENSIONS = 1;
    public static final int TAB_SETTINGS = 2;

    public static int nexusTab = TAB_HOME;
    public static boolean nexusPower = false;

    private static final int[] PANELS = {
            R.id.nexus_panel_home,
            R.id.nexus_panel_extensions,
            R.id.nexus_panel_settings
    };
    private static final int[] PILLS = {
            R.id.nexus_pill_home,
            R.id.nexus_pill_extensions,
            R.id.nexus_pill_settings
    };
    private static final int[] LABELS = {
            R.id.nexus_lbl_home,
            R.id.nexus_lbl_extensions,
            R.id.nexus_lbl_settings
    };
    private static final int[] ICONS = {
            R.id.nexus_icon_home,
            R.id.nexus_icon_extensions,
            R.id.nexus_icon_settings
    };

    private static final int ACTIVE_ICON = 0xff1a1a1c;
    private static final int IDLE_ICON = 0xffa8a8b0;
    private static final int ON_ICON = 0xffffe3cc;

    private NexusMain() {
    }

    // ------------------------------------------------------------- tabs ---

    private static void stateOn(Activity activity, int index, float density) {
        View pill = activity.findViewById(PILLS[index]);
        if (pill != null) {
            pill.setBackgroundResource(R.drawable.nexus_bg_pill);
            int pad = (int) (16.0f * density);
            pill.setPadding(pad, 0, pad, 0);
            pill.setAlpha(0f);
            pill.animate().alpha(1f)
                    .setDuration(NexusAnim.durationMs(activity, 150))
                    .setInterpolator(new DecelerateInterpolator())
                    .start();
        }
        View label = activity.findViewById(LABELS[index]);
        if (label != null) {
            label.setVisibility(View.VISIBLE);
        }
        View icon = activity.findViewById(ICONS[index]);
        if (icon != null) {
            ((ImageView) icon).setColorFilter(ACTIVE_ICON, PorterDuff.Mode.SRC_IN);
        }
    }

    private static void stateOff(Activity activity, int index, float density) {
        View pill = activity.findViewById(PILLS[index]);
        if (pill != null) {
            pill.setBackgroundResource(0);
            int pad = (int) (10.0f * density);
            pill.setPadding(pad, 0, pad, 0);
        }
        View label = activity.findViewById(LABELS[index]);
        if (label != null) {
            label.setVisibility(View.GONE);
        }
        View icon = activity.findViewById(ICONS[index]);
        if (icon != null) {
            ((ImageView) icon).setColorFilter(IDLE_ICON, PorterDuff.Mode.SRC_IN);
        }
    }

    /** Panel + navbar state for the persisted {@link #nexusTab}. No animation. */
    public static void applyTab(Activity activity) {
        if (activity == null || activity.findViewById(R.id.root) == null) {
            return;
        }
        int tab = nexusTab;
        if (tab < TAB_HOME || tab > TAB_SETTINGS) {
            return;
        }
        for (int i = 0; i < PANELS.length; i++) {
            View panel = activity.findViewById(PANELS[i]);
            if (panel != null) {
                panel.setVisibility(i == tab ? View.VISIBLE : View.GONE);
            }
        }
        View fab = activity.findViewById(R.id.nexus_extensions_add);
        if (fab != null) {
            fab.setVisibility(tab == TAB_EXTENSIONS ? View.VISIBLE : View.GONE);
        }
        float density = activity.getResources().getDisplayMetrics().density;
        for (int i = 0; i < PANELS.length; i++) {
            if (i == tab) {
                stateOn(activity, i, density);
            } else {
                stateOff(activity, i, density);
            }
        }
        try {
            NexusHost.refreshPowerCardAccent(activity);
        } catch (Throwable ignored) {
        }
    }

    /** Tap-path fade-in: alpha 0->1 plus a 16dp rise on the incoming panel. */
    public static void fadeIn(Activity activity) {
        if (activity == null || nexusTab < TAB_HOME || nexusTab > TAB_SETTINGS) {
            return;
        }
        View panel = activity.findViewById(PANELS[nexusTab]);
        if (panel == null) {
            return;
        }
        panel.setAlpha(0f);
        float density = activity.getResources().getDisplayMetrics().density;
        panel.setTranslationY((int) (16.0f * density));
        panel.animate().alpha(1f)
                .translationY(0f)
                .setDuration(NexusAnim.durationMs(activity, 150))
                .setInterpolator(new DecelerateInterpolator())
                .start();
    }

    // -------------------------------------------------- ENVIRONMENT ---

    private static boolean hasPrivPerms() {
        PackageManager pm = Tools.getPackageManager2();
        if (pm == null) {
            return false;
        }
        String pkg = Config.vSpaceHostPackage;
        if (pkg == null) {
            return false;
        }
        return pm.checkPermission("android.permission.UPDATE_APP_OPS_STATS", pkg)
                == PackageManager.PERMISSION_GRANTED
                || pm.checkPermission("android.permission.READ_LOGS", pkg)
                == PackageManager.PERMISSION_GRANTED
                || pm.checkPermission("android.permission.INTERACT_ACROSS_USERS_FULL", pkg)
                == PackageManager.PERMISSION_GRANTED
                || pm.checkPermission("android.permission.ACCESS_SUPERUSER", pkg)
                == PackageManager.PERMISSION_GRANTED;
    }

    public static void env(Activity activity) {
        if (activity == null) {
            return;
        }
        TextView device = activity.findViewById(R.id.nexus_env_device);
        if (device != null) {
            device.setText(Build.MANUFACTURER + " " + Build.MODEL);
        }
        String release = Build.VERSION.RELEASE;
        if (release != null) {
            TextView android = activity.findViewById(R.id.nexus_env_android);
            if (android != null) {
                android.setText(release);
            }
        }
        String[] abis = Build.SUPPORTED_ABIS;
        if (abis != null && abis.length > 0 && abis[0] != null) {
            TextView abi = activity.findViewById(R.id.nexus_env_abi);
            if (abi != null) {
                abi.setText(abis[0]);
            }
        }
        String access;
        if (hasPrivPerms()) {
            access = activity.getString(R.string.nexus_str_access_root);
        } else if (Config.vSpaceReal) {
            access = activity.getString(R.string.nexus_str_access_vspace);
        } else {
            access = activity.getString(R.string.nexus_str_access_none);
        }
        TextView root = activity.findViewById(R.id.nexus_env_root);
        if (root != null) {
            root.setText(access);
        }
    }

    // ------------------------------------------------------- power card ---

    private static void powerOnUi(Activity activity) {
        TextView title = activity.findViewById(R.id.nexus_power_title);
        if (title != null) {
            title.setText(R.string.nexus_str_iface_running);
        }
        TextView sub = activity.findViewById(R.id.nexus_power_sub);
        if (sub != null) {
            sub.setText(R.string.nexus_str_float_active);
        }
        View card = activity.findViewById(R.id.nexus_power_card);
        if (card != null) {
            card.setBackgroundResource(R.drawable.nexus_bg_ring_on);
            NexusHost.applyPowerCardAccent(card, true);
        }
        View icon = activity.findViewById(R.id.nexus_power_icon);
        if (icon != null) {
            ((ImageView) icon).setColorFilter(ON_ICON, PorterDuff.Mode.SRC_IN);
        }
    }

    private static void powerOffUi(Activity activity) {
        TextView title = activity.findViewById(R.id.nexus_power_title);
        if (title != null) {
            title.setText(R.string.nexus_str_iface_stopped);
        }
        TextView sub = activity.findViewById(R.id.nexus_power_sub);
        if (sub != null) {
            sub.setText(R.string.nexus_str_float_hidden);
        }
        View card = activity.findViewById(R.id.nexus_power_card);
        if (card != null) {
            card.setBackgroundResource(R.drawable.nexus_bg_ring_off);
            NexusHost.applyPowerCardAccent(card, false);
        }
        View icon = activity.findViewById(R.id.nexus_power_icon);
        if (icon != null) {
            ((ImageView) icon).setColorFilter(IDLE_ICON, PorterDuff.Mode.SRC_IN);
        }
    }

    /** Show / hide the float according to {@link #nexusPower} and repaint the card. */
    public static void powerApply(Activity activity) {
        MainService service = MainService.instance;
        if (service != null && service.hotPoint2 != null) {
            if (nexusPower) {
                service.runE1();
            } else {
                service.hotPoint2.runE();
            }
        }
        if (nexusPower) {
            powerOnUi(activity);
            NexusHost.powerOn();
        } else {
            powerOffUi(activity);
            NexusHost.powerOff();
        }
    }

    // --------------------------------------------------------- lifecycle ---

    /** The onPostResume half: re-apply the rebuilt layout and drain the picker. */
    public static void onPostResume(final Activity activity) {
        if (activity == null) {
            return;
        }
        applyTab(activity);
        powerApply(activity);
        env(activity);
        try {
            NexusHost.boot(activity, R.raw.ydw_nexus_dexexec);
            NexusHost.render(activity,
                    R.id.nexus_extensions_list,
                    R.id.nexus_extensions_empty,
                    R.layout.nexus_extension_card,
                    R.id.nexus_extension_title,
                    R.id.nexus_extension_meta,
                    R.id.nexus_extension_desc,
                    R.id.nexus_extension_remove,
                    R.string.nexus_str_extension_jar,
                    R.string.nexus_str_extension_loaded,
                    R.string.nexus_str_extension_idle,
                    R.string.nexus_str_extension_running,
                    R.string.nexus_str_extension_finished,
                    R.string.nexus_str_extension_stopped,
                    R.string.nexus_str_extension_error,
                    R.string.nexus_str_extension_remove_title,
                    R.string.nexus_str_extension_remove_msg);
        } catch (Throwable ignored) {
        }
    }

    public static void onResume(Activity activity) {
        try {
            LinkHost.resume(activity);
        } catch (Throwable ignored) {
        }
        try {
            android.widget.TextView tag = activity.findViewById(R.id.nexus_version_tag);
            if (tag != null) {
                android.content.pm.PackageInfo info = activity.getPackageManager()
                        .getPackageInfo(activity.getPackageName(), 0);
                String version = info.versionName;
                if (version != null && version.length() > 0) {
                    int dash = version.indexOf('-');
                    tag.setText(dash > 0 ? version.substring(0, dash) : version);
                }
            }
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------- click ---

    private static boolean clickTarget(Activity activity, int id) {
        View target = activity.findViewById(id);
        if (target == null) {
            return false;
        }
        target.performClick();
        return true;
    }

    /**
     * Handles the Nexus-only view ids. Returns true when the click belonged to
     * Nexus and must not fall through to GameGuardian's own switch.
     */
    public static boolean onClick(Activity activity, View view) {
        if (activity == null || view == null) {
            return false;
        }
        int id = view.getId();
        if (id == R.id.nexus_tab_home) {
            nexusTab = TAB_HOME;
            applyTab(activity);
            fadeIn(activity);
            return true;
        }
        if (id == R.id.nexus_tab_extensions) {
            nexusTab = TAB_EXTENSIONS;
            applyTab(activity);
            fadeIn(activity);
            return true;
        }
        if (id == R.id.nexus_tab_settings) {
            nexusTab = TAB_SETTINGS;
            applyTab(activity);
            fadeIn(activity);
            return true;
        }
        if (id == R.id.nexus_shortcut_start) {
            nexusPower = true;
            powerOnUi(activity);
            NexusHost.powerOn();
            clickTarget(activity, R.id.btn_start_usage);
            return true;
        }
        if (id == R.id.nexus_shortcut_exit) {
            nexusPower = false;
            clickTarget(activity, R.id.btn_stop_service);
            return true;
        }
        if (id == R.id.nexus_extensions_add) {
            try {
                NexusHost.pick(activity);
            } catch (Throwable ignored) {
            }
            return true;
        }
        if (id == R.id.nexus_row_accent) {
            try {
                NexusHost.showAccentPicker(activity);
            } catch (Throwable ignored) {
            }
            return true;
        }
        if (id == R.id.nexus_row_theme) {
            try {
                NexusHost.showThemePicker(activity);
            } catch (Throwable ignored) {
            }
            return true;
        }
        if (id == R.id.nexus_row_check) {
            return clickTarget(activity, R.id.check);
        }
        if (id == R.id.nexus_row_language) {
            return clickTarget(activity, R.id.language);
        }
        if (id == R.id.nexus_row_help) {
            return clickTarget(activity, R.id.help);
        }
        if (id == R.id.nexus_row_fix) {
            return clickTarget(activity, R.id.fix_it);
        }
        return false;
    }
}
