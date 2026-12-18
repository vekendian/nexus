package org.vekendian.nexus.debug;

import android.content.Context;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.vekendian.nexus.modules.NexusHost;

/**
 * The Debug tab's panel. Hardware watchpoints (the pwatch engine) are
 * work in progress and not usable yet, so the panel shows only that
 * note — no engine/target/watch status to misread.
 *
 * <p>Called from the smali delegate {@code MainService.nexusDebugTab}
 * (patched in by {@code nexus/debugtab.py}) with the service dialog's
 * TabHost when the Debug tab becomes current.
 */
public final class DebugHost {

    private static ViewGroup currentPanel;
    private static Context currentContext;

    private DebugHost() {
    }

    public static void onTabShown(View tabHostRoot) {
        try {
            if (tabHostRoot == null) {
                return;
            }
            currentContext = tabHostRoot.getContext();
            NexusHost.applyAccentToTree(tabHostRoot);
            int panelId = resourceId(currentContext, "nexus_panel_debug", "id");
            View panel = panelId == 0 ? null : tabHostRoot.findViewById(panelId);
            if (panel instanceof ViewGroup) {
                currentPanel = (ViewGroup) panel;
                buildPanel(currentPanel, currentContext);
            }
        } catch (Throwable t) {
            android.util.Log.e("NexusDebug", "onTabShown failed", t);
        }
    }

    public static void onTabHidden() {
        // Nothing to stop: the panel is a static note, rebuilt on show.
    }

    // ------------------------------------------------------------ panel ---

    // The panel is transparent over the float's scrim, and the scrim
    // flips with the palette (translucent black in dark, translucent
    // white in light), so the ink comes from the same nexus_text /
    // nexus_text2 / nexus_ok / nexus_bad tokens as every other surface:
    // white-on-black in dark, near-black-on-white in light. Resolved
    // through the panel's context, which carries the picker override.
    private static int tok(Context ui, String name, int fallback) {
        int id = resourceId(ui, name, "color");
        if (id == 0) {
            return fallback;
        }
        try {
            return ui.getResources().getColor(id);
        } catch (Throwable t) {
            return fallback;
        }
    }

    private static void buildPanel(ViewGroup panel, final Context ui) {
        panel.removeAllViews();
        LinearLayout col = new LinearLayout(ui);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setGravity(Gravity.CENTER_HORIZONTAL);
        int pad = dp(ui, 16);
        col.setPadding(pad, pad, pad, pad);

        // Resolve through a freshly wrapped context: the panel's own
        // context froze at its creation-time palette, so after a theme
        // flip the tokens would answer in the old mode.
        Context wui = NexusHost.wrapUiMode(ui);
        boolean night = (wui.getResources().getConfiguration().uiMode
                & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        int text2C = tok(wui, "nexus_text2", night ? 0xffa8a8b0 : 0xff5c5e66);

        // The hardware-watchpoint engine is not usable yet, so the tab
        // says exactly that and nothing else — no engine/target/watch
        // status lines to maintain or misread.
        col.addView(infoLine(ui, text(ui, "nexus_str_debug_wip",
                "Work in progress — hardware watchpoints are not usable yet."),
                13, text2C, false));

        ScrollView scroll = new ScrollView(ui);
        scroll.addView(col);
        panel.addView(scroll, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
    }

    private static TextView infoLine(Context ui, String text, int sp,
                                     int color, boolean mono) {
        TextView view = new TextView(ui);
        view.setText(text == null ? "" : text);
        view.setTextSize(sp);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        view.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        if (mono) {
            view.setTypeface(Typeface.MONOSPACE);
        }
        view.setPadding(0, dp(ui, 2), 0, dp(ui, 2));
        return view;
    }

    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density + 0.5f);
    }

    private static int resourceId(Context context, String name, String kind) {
        try {
            return context.getResources().getIdentifier(name, kind,
                    context.getPackageName());
        } catch (Throwable t) {
            return 0;
        }
    }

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
}
