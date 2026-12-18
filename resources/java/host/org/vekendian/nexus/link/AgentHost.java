package org.vekendian.nexus.link;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.vekendian.nexus.modules.NexusHost;
import org.vekendian.nexus.modules.NexusToast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * The Agent tab: Nexus Link as a dashboard in the floating interface.
 *
 * <p>Called from the smali delegate {@code MainService.nexusDebugTab}
 * (patched in by {@code nexus/debugtab.py}) with the service dialog's
 * TabHost when tab 1 becomes current. Rebuilt on every show (and after
 * every action) from {@link LinkHost} / {@link LinkActivity} state, like
 * the Debug panel. Everything the old Settings-page Link rows opened is
 * here instead: server toggle, connection details with copy, token
 * rotation, port reset, and the recent-activity list (full detail still
 * opens through {@link LinkHost#activity}).
 */
public final class AgentHost {

    private static final SimpleDateFormat TIME =
            new SimpleDateFormat("HH:mm:ss", Locale.US);

    private AgentHost() {
    }

    public static void onTabShown(View tabHostRoot) {
        try {
            if (tabHostRoot == null) {
                return;
            }
            Context ui = tabHostRoot.getContext();
            int panelId = resourceId(ui, "nexus_panel_agent", "id");
            View panel = panelId == 0 ? null : tabHostRoot.findViewById(panelId);
            if (panel instanceof ViewGroup) {
                buildPanel((ViewGroup) panel, ui);
            }
        } catch (Throwable t) {
            android.util.Log.e("NexusAgent", "onTabShown failed", t);
        }
    }

    // ------------------------------------------------------------ panel ---

    private static void buildPanel(final ViewGroup panel, final Context ui) {
        panel.removeAllViews();
        // Page background like the Settings page surface, resolved fresh
        // so a theme flip reaches it (the panel view itself is long-lived).
        panel.setBackgroundColor(tok(NexusHost.wrapUiMode(ui), "nexus_surface",
                0xffffffff));
        Context wui = NexusHost.wrapUiMode(ui);
        boolean night = (wui.getResources().getConfiguration().uiMode
                & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        final int textC = tok(wui, "nexus_text", night ? 0xffffffff : 0xff17171a);
        final int text2C = tok(wui, "nexus_text2", night ? 0xffa8a8b0 : 0xff5c5e66);
        final int okC = tok(wui, "nexus_ok", night ? 0xff4ade80 : 0xff1e7b34);
        final int badC = tok(wui, "nexus_bad", night ? 0xffff5c5c : 0xffc62828);
        final int accent = NexusHost.accentColor(ui);

        LinearLayout col = new LinearLayout(ui);
        col.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(ui, 16);
        col.setPadding(pad, pad, pad, pad);

        // Header: robot glyph + Agent title + Link subtitle.
        LinearLayout header = new LinearLayout(ui);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        ImageView icon = new ImageView(ui);
        int iconId = resourceId(ui, "nexus_ic_agent", "drawable");
        if (iconId != 0) {
            icon.setImageResource(iconId);
        }
        icon.setImageTintList(android.content.res.ColorStateList.valueOf(accent));
        int iconSize = dp(ui, 30);
        header.addView(icon, new LinearLayout.LayoutParams(iconSize, iconSize));
        LinearLayout titles = new LinearLayout(ui);
        titles.setOrientation(LinearLayout.VERTICAL);
        TextView title = line(ui, text(ui, "nexus_str_tab_agent", "Agent"), 20,
                textC, false);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        titles.addView(title);
        titles.addView(line(ui, text(ui, "nexus_str_link_section", "Nexus Link"),
                12, text2C, false));
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        titleParams.leftMargin = dp(ui, 10);
        header.addView(titles, titleParams);
        col.addView(header);

        // Status card: dot + state line + the toggle.
        final boolean on = LinkHost.running();
        final String problem = LinkHost.problem();
        LinearLayout card = new LinearLayout(ui);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(ui, 14), dp(ui, 12), dp(ui, 14), dp(ui, 12));
        int cardBg = resourceId(ui, "nexus_bg_card", "drawable");
        if (cardBg != 0) {
            card.setBackgroundResource(cardBg);
        }
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.topMargin = dp(ui, 14);
        card.setLayoutParams(cardParams);

        LinearLayout statusRow = new LinearLayout(ui);
        statusRow.setOrientation(LinearLayout.HORIZONTAL);
        statusRow.setGravity(Gravity.CENTER_VERTICAL);
        View dot = new View(ui);
        GradientDrawable dotShape = new GradientDrawable();
        dotShape.setShape(GradientDrawable.OVAL);
        dotShape.setColor(on ? okC : (problem != null ? badC : text2C));
        dot.setBackground(dotShape);
        LinearLayout.LayoutParams dotParams = new LinearLayout.LayoutParams(
                dp(ui, 10), dp(ui, 10));
        dotParams.rightMargin = dp(ui, 10);
        statusRow.addView(dot, dotParams);
        String status;
        if (on) {
            status = text(ui, "nexus_str_link_listening", "Listening on %1$s")
                    .replace("%1$s", LinkHost.address() + ":" + LinkHost.port());
        } else if (problem != null) {
            status = text(ui, "nexus_str_link_bind_failed", "Could not start")
                    + ": " + problem;
        } else {
            status = text(ui, "nexus_str_link_not_listening", "Not listening");
        }
        statusRow.addView(line(ui, status, 14, textC, false));
        card.addView(statusRow);

        Button toggle = new Button(ui);
        toggle.setText(text(ui, on ? "nexus_str_link_turn_off" : "nexus_str_link_turn_on",
                on ? "Turn off" : "Turn on"));
        toggle.setAllCaps(false);
        if (on) {
            styleQuiet(ui, toggle, textC);
        } else {
            stylePrimary(ui, toggle, accent);
        }
        LinearLayout.LayoutParams toggleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(ui, 46));
        toggleParams.topMargin = dp(ui, 12);
        toggle.setLayoutParams(toggleParams);
        toggle.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (on) {
                    LinkHost.disable(ui);
                } else {
                    LinkHost.enable(ui);
                }
                buildPanel(panel, ui);
            }
        });
        card.addView(toggle);
        col.addView(card);

        // Connection details, one connected card from Address to Token.
        LinearLayout connCard = cardOf(ui);
        TextView connTitle = (TextView) section(ui,
                text(ui, "nexus_str_agent_connection", "Connection"), textC);
        connTitle.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        connTitle.setPadding(0, 0, 0, dp(ui, 4));
        connCard.addView(connTitle);
        final String address = LinkHost.displayAddress(ui);
        final String shownPort = String.valueOf(
                on ? LinkHost.port() : LinkHost.rememberedPort(ui));
        final String token = LinkHost.token(ui);
        connCard.addView(detailRow(ui, text(ui, "nexus_str_link_address", "Address"),
                address, textC, text2C, new View.OnClickListener() {
                    public void onClick(View v) {
                        copy(ui, address);
                    }
                }));
        connCard.addView(detailRow(ui, text(ui, "nexus_str_link_port", "Port"),
                shownPort, textC, text2C, new View.OnClickListener() {
                    public void onClick(View v) {
                        copy(ui, shownPort);
                    }
                }));
        LinearLayout portActions = actionRow(ui);
        Button newPort = quietButton(ui,
                text(ui, "nexus_str_link_port_new", "New port"), textC);
        newPort.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (LinkHost.running()) {
                    LinkHost.newPort(ui);
                } else {
                    LinkHost.pickPort(ui);
                }
                buildPanel(panel, ui);
            }
        });
        portActions.addView(newPort);
        connCard.addView(portActions);

        connCard.addView(detailRow(ui, text(ui, "nexus_str_link_token", "Token"),
                token, textC, text2C, new View.OnClickListener() {
                    public void onClick(View v) {
                        copy(ui, token);
                    }
                }));
        LinearLayout tokenActions = actionRow(ui);
        Button rotate = quietButton(ui,
                text(ui, "nexus_str_link_rotate_token", "Rotate token"), textC);
        rotate.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                LinkHost.rotateToken(ui);
                buildPanel(panel, ui);
            }
        });
        tokenActions.addView(rotate);
        connCard.addView(tokenActions);

        // Wireless (Wi-Fi): a separate opt-in. The toggle goes through
        // LinkHost.setWireless, which refuses to enable it without a
        // Wi-Fi address; the fingerprint row appears only in wireless
        // mode, when there is a certificate for clients to pin.
        final boolean wirelessOn = LinkHost.wireless(ui);
        final String wirelessState = text(ui,
                wirelessOn ? "nexus_str_link_wireless_on"
                        : "nexus_str_link_wireless_off",
                wirelessOn ? "Wireless on (encrypted Wi-Fi)"
                        : "Wireless off (loopback only)");
        connCard.addView(detailRow(ui,
                text(ui, "nexus_str_link_wireless", "Wireless (Wi-Fi)"),
                wirelessState, textC, text2C, new View.OnClickListener() {
                    public void onClick(View v) {
                        copy(ui, wirelessState);
                    }
                }));
        LinearLayout wirelessActions = actionRow(ui);
        Button wirelessToggle = quietButton(ui,
                text(ui, wirelessOn ? "nexus_str_link_turn_off"
                        : "nexus_str_link_turn_on",
                        wirelessOn ? "Turn off" : "Turn on"), textC);
        wirelessToggle.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                LinkHost.setWireless(ui, !LinkHost.wireless(ui));
                buildPanel(panel, ui);
            }
        });
        wirelessActions.addView(wirelessToggle);
        connCard.addView(wirelessActions);
        final String fingerprint = LinkHost.fingerprint(ui);
        if (fingerprint.length() > 0) {
            connCard.addView(detailRow(ui,
                    text(ui, "nexus_str_link_fingerprint", "Certificate fingerprint"),
                    fingerprint, textC, text2C, new View.OnClickListener() {
                        public void onClick(View v) {
                            copy(ui, fingerprint);
                        }
                    }));
        }
        col.addView(connCard);

        // Recent activity, in its own card.
        LinearLayout actCard = cardOf(ui);
        LinearLayout activityHead = new LinearLayout(ui);
        activityHead.setOrientation(LinearLayout.HORIZONTAL);
        activityHead.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams headParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        activityHead.setLayoutParams(headParams);
        TextView activityTitle = line(ui,
                text(ui, "nexus_str_link_activity", "Activity"), 16, textC, false);
        activityTitle.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams activityTitleParams =
                new LinearLayout.LayoutParams(0,
                        ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        activityHead.addView(activityTitle, activityTitleParams);
        Button allActivity = quietButton(ui,
                text(ui, "nexus_str_agent_all_activity", "All activity"), textC);
        allActivity.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                LinkHost.activity(ui);
            }
        });
        activityHead.addView(allActivity);
        actCard.addView(activityHead);

        List<LinkActivity.Entry> entries = LinkActivity.snapshot();
        if (entries.isEmpty()) {
            actCard.addView(line(ui, text(ui, "nexus_str_link_activity_empty",
                    "No agent activity yet"), 13, text2C, false));
        }
        int shown = Math.min(8, entries.size());
        for (int i = 0; i < shown; i++) {
            actCard.addView(entryRow(ui, entries.get(i), textC, text2C, okC, badC, accent));
        }
        col.addView(actCard);

        TextView hint = line(ui, text(ui,
                wirelessOn ? "nexus_str_link_wireless_hint" : "nexus_str_link_hint",
                wirelessOn
                        ? "Wireless exposes this server to your Wi-Fi network over encrypted HTTPS. Only connect clients you trust; scripts run with full GameGuardian access."
                        : ""), 12, text2C, false);
        LinearLayout.LayoutParams hintParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        hintParams.topMargin = dp(ui, 16);
        hint.setLayoutParams(hintParams);
        col.addView(hint);

        ScrollView scroll = new ScrollView(ui);
        scroll.addView(col);
        panel.addView(scroll, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
    }

    /** A dashboard card: surface-padded vertical column, full width. */
    private static LinearLayout cardOf(Context ui) {
        LinearLayout card = new LinearLayout(ui);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(ui, 14), dp(ui, 12), dp(ui, 14), dp(ui, 12));
        int cardBg = resourceId(ui, "nexus_bg_card", "drawable");
        if (cardBg != 0) {
            card.setBackgroundResource(cardBg);
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(ui, 14);
        card.setLayoutParams(params);
        return card;
    }

    private static View section(Context ui, String label, int color) {
        TextView view = line(ui, label, 16, color, false);
        view.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(ui, 18);
        params.bottomMargin = dp(ui, 6);
        view.setLayoutParams(params);
        return view;
    }

    private static View detailRow(Context ui, String label, String value,
                                  int textC, int text2C,
                                  View.OnClickListener copyAction) {
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        rowParams.topMargin = dp(ui, 5);
        rowParams.bottomMargin = dp(ui, 5);
        row.setLayoutParams(rowParams);
        TextView labelView = line(ui, label, 13, text2C, false);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                dp(ui, 84), ViewGroup.LayoutParams.WRAP_CONTENT);
        row.addView(labelView, labelParams);
        TextView valueView = line(ui, value, 13, textC, true);
        valueView.setMaxLines(1);
        valueView.setEllipsize(android.text.TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams valueParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        row.addView(valueView, valueParams);
        Button copy = quietButton(ui, text(ui, "nexus_str_link_copy", "Copy"), textC);
        copy.setOnClickListener(copyAction);
        row.addView(copy);
        return row;
    }

    private static View entryRow(Context ui, LinkActivity.Entry entry,
                                 int textC, int text2C, int okC, int badC, int accent) {
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(0, dp(ui, 6), 0, dp(ui, 6));
        int statusColor = text2C;
        if (LinkActivity.OK.equals(entry.status)) {
            statusColor = okC;
        } else if (LinkActivity.ERROR.equals(entry.status)) {
            statusColor = badC;
        } else if (LinkActivity.INTERRUPTED.equals(entry.status)) {
            statusColor = accent;
        }
        String head = TIME.format(new Date(entry.time)) + "  "
                + (entry.requestId.length() > 0
                        ? entry.kind + " · " + entry.requestId + " · "
                        : entry.kind + " · ")
                + entry.status + " · " + entry.ms + " ms";
        TextView headView = line(ui, head, 12, statusColor, true);
        row.addView(headView);
        String preview = previewOf(entry.error != null && entry.error.length() > 0
                ? entry.error : entry.input);
        if (preview.length() > 0) {
            row.addView(line(ui, preview, 12, text2C, false));
        }
        return row;
    }

    private static String previewOf(String input) {
        if (input == null) {
            return "";
        }
        for (String line : input.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.length() > 0) {
                return trimmed.length() > 72
                        ? trimmed.substring(0, 72) + "…" : trimmed;
            }
        }
        return "";
    }

    private static LinearLayout actionRow(Context ui) {
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(ui, 4);
        params.bottomMargin = dp(ui, 8);
        row.setLayoutParams(params);
        return row;
    }

    private static void stylePrimary(Context ui, Button button, int accent) {
        button.setTag(NexusHost.TAG_ACCENT_BUTTON);
        int bg = resourceId(ui, "nexus_bg_primary", "drawable");
        Drawable primary = null;
        if (bg != 0) {
            primary = ui.getResources().getDrawable(bg).mutate();
            primary.setTint(accent);
        }
        button.setBackground(primary != null ? primary : primaryPill(ui, accent));
        int inkId = resourceId(ui, "nexus_on_orange", "color");
        button.setTextColor(inkId != 0 ? ui.getResources().getColor(inkId) : 0xff1a1a1c);
        button.setPadding(dp(ui, 14), 0, dp(ui, 14), 0);
    }

    private static void styleQuiet(Context ui, Button button, int textC) {
        button.setTag(NexusHost.TAG_NO_ACCENT_TINT);
        button.setBackground(quietPill(ui));
        button.setTextColor(textC);
        button.setPadding(dp(ui, 14), 0, dp(ui, 14), 0);
    }

    private static Button quietButton(Context ui, String label, int textC) {
        Button button = new Button(ui);
        button.setText(label);
        button.setAllCaps(false);
        button.setMinHeight(dp(ui, 40));
        styleQuiet(ui, button, textC);
        return button;
    }

    private static Drawable primaryPill(Context ui, int accent) {
        return stateful(ui, accent, lighten(accent));
    }

    private static Drawable quietPill(Context ui) {
        int stroke = tok(ui, "nexus_divider", 0xff3a3a40);
        return stateful(ui, 0, stroke);
    }

    private static Drawable stateful(Context ui, int fill, int strokeOrPressed) {
        // fill==0 (quiet): stroke colour in the normal state, surface in pressed.
        StateListDrawable states = new StateListDrawable();
        GradientDrawable pressed = shape(ui, fill != 0 ? strokeOrPressed : fill,
                fill != 0 ? 0 : strokeOrPressed);
        if (fill == 0) {
            int high = tok(ui, "nexus_surface_high", 0xff2a2a2e);
            pressed = shape(ui, high, strokeOrPressed);
        }
        states.addState(new int[] {android.R.attr.state_pressed}, pressed);
        states.addState(new int[] {}, shape(ui, fill, fill != 0 ? 0 : strokeOrPressed));
        return states;
    }

    private static GradientDrawable shape(Context ui, int fill, int stroke) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadius(dp(ui, 10));
        if (fill != 0) {
            g.setColor(fill);
        }
        if (stroke != 0) {
            g.setStroke(dp(ui, 1), stroke);
        }
        return g;
    }

    private static int lighten(int color) {
        int r = Math.min(255, Math.round(android.graphics.Color.red(color) * 1.18f));
        int g = Math.min(255, Math.round(android.graphics.Color.green(color) * 1.18f));
        int b = Math.min(255, Math.round(android.graphics.Color.blue(color) * 1.18f));
        return android.graphics.Color.argb(
                android.graphics.Color.alpha(color), r, g, b);
    }

    private static void copy(Context ui, String value) {
        try {
            ClipboardManager clipboard = (ClipboardManager)
                    ui.getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                clipboard.setPrimaryClip(ClipData.newPlainText("Nexus Link", value));
            }
            NexusToast.show(ui, text(ui, "nexus_str_link_copied", "Copied"),
                    NexusToast.OK);
        } catch (Throwable ignored) {
        }
    }

    private static TextView line(Context ui, String text, int sp, int color,
                                 boolean mono) {
        TextView view = new TextView(ui);
        view.setText(text == null ? "" : text);
        view.setTextSize(sp);
        view.setTextColor(color);
        if (mono) {
            view.setTypeface(Typeface.MONOSPACE);
        }
        view.setPadding(0, dp(ui, 2), 0, dp(ui, 2));
        return view;
    }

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
