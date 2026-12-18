package org.vekendian.nexus.link;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.vekendian.nexus.modules.NexusHost;

/**
 * The Server dialog: one status line, one action, three values.
 *
 * <p>Built in code rather than in a layout because it is the only screen Nexus
 * owns that is not a list: no row ids to pin, nothing for the adapter to bind,
 * and no new layout for a GG release to rename.
 *
 * <p>Two rules the first version broke on device, both now enforced by tests:
 * a control never renders without words (every string has an English fallback
 * that is the same wording as the resource, so a failed name lookup cannot
 * produce a blank orange pill), and the token is shown in full and selectable,
 * so a broken clipboard is an inconvenience rather than a dead end.
 *
 * <p>Colour is a fallback shape built in code as well as a resource: the theme
 * default for a Button is the accent fill, so without one "Turn off" and "New
 * port" would look identical to the forward action.
 */
final class LinkDialog {

    private final Context activity;
    private AlertDialog dialog;
    private TextView dot;
    private TextView status;
    private TextView addressValue;
    private TextView portValue;
    private TextView tokenValue;
    private TextView promptValue;
    private TextView usageValue;
    private TextView wirelessValue;
    private Button wirelessAction;
    private TextView fingerprintValue;
    private LinearLayout fingerprintBlock;
    private LinearLayout promptBlock;
    private LinearLayout usageBlock;
    private TextView hint;
    private TextView feedback;
    private Button action;
    private final android.os.Handler ui = new android.os.Handler(
            android.os.Looper.getMainLooper());
    private final Runnable hideFeedback = new Runnable() {
        public void run() {
            if (feedback != null) {
                org.vekendian.nexus.modules.NexusAnim.fadeOutHide(
                        feedback, activity, org.vekendian.nexus.modules.NexusAnim.SHORT_MS);
            }
        }
    };

    LinkDialog(Context activity) {
        this.activity = activity;
    }

    void show() {
        try {
            LinearLayout root = build();
            dialog = NexusHost.dialogBuilder(activity)
                    .setTitle(text("nexus_str_link_server", "Server"))
                    .setView(root)
                    .setCancelable(true)
                    .create();
            refresh();
            Window window = dialog.getWindow();
            if (window != null) {
                int surface = resourceId("nexus_bg_dialog", "drawable");
                if (surface != 0) {
                    window.setBackgroundDrawableResource(surface);
                }
                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        window.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
                    } else {
                        window.setType(WindowManager.LayoutParams.TYPE_PHONE);
                    }
                } catch (Throwable ignored) {
                    // No overlay permission: the dialog still shows in the
                    // activity window, which is where it is opened from.
                }
            }
            dialog.show();
        } catch (Throwable t) {
            toast("Could not open the server dialog: " + t);
        }
    }

    // ------------------------------------------------------------- layout ---

    private LinearLayout build() {
        Context ui = activity;
        LinearLayout root = new LinearLayout(ui);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(20);
        root.setPadding(pad, dp(8), pad, dp(4));

        LinearLayout head = new LinearLayout(ui);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);

        dot = new TextView(ui);
        dot.setText("\u25cf");
        dot.setTextSize(16f);
        dot.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS);
        dot.setPadding(0, 0, dp(8), 0);
        head.addView(dot);

        status = new TextView(ui);
        status.setTextSize(15f);
        status.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        head.addView(status, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(head);

        action = new Button(ui);
        action.setAllCaps(false);
        action.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams actionParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        actionParams.topMargin = dp(12);
        actionParams.bottomMargin = dp(4);
        root.addView(action, actionParams);
        action.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                toggle();
            }
        });

        addressValue = addRow(root, "nexus_str_link_address", "Address",
                "nexus_str_link_copy", "Copy", new Runnable() {
                    public void run() {
                        copy(addressValue.getText().toString(),
                                "nexus_str_link_address_copied", "Address copied");
                    }
                });
        portValue = addRow(root, "nexus_str_link_port", "Port",
                "nexus_str_link_port_new", "New port", new Runnable() {
                    public void run() {
                        if (LinkHost.running()) {
                            LinkHost.newPort(activity.getApplicationContext());
                        } else {
                            LinkHost.pickPort(activity.getApplicationContext());
                        }
                        refresh();
                        int now = LinkHost.running() ? LinkHost.port()
                                : LinkHost.rememberedPort(activity.getApplicationContext());
                        flash(now > 0
                                ? String.format(text("nexus_str_link_port_changed",
                                        "New port: %1$s"), String.valueOf(now))
                                : text("nexus_str_link_not_listening", "Not listening"));
                    }
                });
        tokenValue = addToken(root);
        wirelessValue = addWireless(root);
        fingerprintValue = addFingerprint(root);

        promptValue = addPrompt(root);
        usageValue = addUsagePrompt(root);

        // Copy confirmations land here, not in a Toast: Nexus draws its own
        // window above the app, and a Toast is painted underneath it, so the
        // "copied" was invisible exactly where the user was looking.
        feedback = new TextView(ui);
        feedback.setTextSize(12f);
        feedback.setTextColor(NexusHost.accentColor(ui));
        feedback.setVisibility(View.GONE);
        LinearLayout.LayoutParams feedbackParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        feedbackParams.topMargin = dp(10);
        root.addView(feedback, feedbackParams);

        hint = new TextView(ui);
        hint.setTextSize(12f);
        hint.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        hint.setText(text("nexus_str_link_hint",
                "Loopback only. Scripts run with full GameGuardian access."));
        LinearLayout.LayoutParams hintParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        hintParams.topMargin = dp(12);
        root.addView(hint, hintParams);

        // Content scrolls; the footer stays pinned. Without this the Close
        // button falls off-screen on short/landscape/font-scaled displays
        // (the Activity dialog already does it this way).
        android.widget.ScrollView scroll = new android.widget.ScrollView(ui);
        scroll.addView(root);
        LinearLayout outer = new LinearLayout(ui);
        outer.setOrientation(LinearLayout.VERTICAL);
        outer.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        root = outer;

        LinearLayout footer = new LinearLayout(ui);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.END);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(8);
        footerParams.leftMargin = pad;
        footerParams.rightMargin = pad;
        footerParams.bottomMargin = dp(4);
        root.addView(footer, footerParams);

        Button close = new Button(ui);
        close.setText(text("nexus_str_perm_close", "Close"));
        close.setAllCaps(false);
        styleQuiet(close);
        close.setMinimumHeight(dp(48));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
        footer.addView(close);
        return root;
    }

    /** One label / value / action row. */
    private TextView addRow(LinearLayout parent, String key, String fallback,
                            String actionKey, String actionFallback, final Runnable action) {
        Context ui = activity;
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(6), 0, 0);

        TextView label = new TextView(ui);
        label.setText(text(key, fallback));
        label.setTextSize(13f);
        label.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        row.addView(label, new LinearLayout.LayoutParams(dp(78),
                ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView value = new TextView(ui);
        value.setTextSize(13f);
        value.setTypeface(Typeface.MONOSPACE);
        value.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        value.setTextIsSelectable(true);
        row.addView(value, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        if (action != null) {
            row.addView(actionButton(actionKey, actionFallback, action));
        }

        parent.addView(row);
        return value;
    }

    /**
     * The token, on its own lines.
     *
     * <p>A row would leave about 180dp for 32 monospace characters, which is
     * where the first version truncated to "5843b1..." and left Copy as the
     * only way to read it. Full width, selectable, and the button is labelled.
     */
    private TextView addToken(LinearLayout parent) {
        Context ui = activity;

        LinearLayout block = new LinearLayout(ui);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setPadding(0, dp(10), 0, 0);

        TextView label = new TextView(ui);
        label.setText(text("nexus_str_link_token", "Token"));
        label.setTextSize(13f);
        label.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        block.addView(label);

        LinearLayout line = new LinearLayout(ui);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(0, dp(2), 0, 0);

        final TextView value = new TextView(ui);
        value.setTextSize(13f);
        value.setTypeface(Typeface.MONOSPACE);
        value.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        value.setTextIsSelectable(true);
        line.addView(value, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        line.addView(actionButton("nexus_str_link_copy", "Copy", new Runnable() {
            public void run() {
                copy(value.getText().toString());
            }
        }));
        line.addView(actionButton("nexus_str_link_rotate_token", "Rotate token",
                new Runnable() {
                    public void run() {
                        LinkHost.rotateToken(activity.getApplicationContext());
                        refresh();
                        flash(text("nexus_str_link_rotated", "Token rotated"));
                    }
                }));
        block.addView(line);
        parent.addView(block);
        return value;
    }

    /**
     * Wireless (Wi-Fi) mode: off unless the user turns it on here. The
     * button flips the stored preference through LinkHost, which refuses
     * to enable it without a Wi-Fi address and restarts a live listener
     * onto the new transport; the value line always says which transport
     * the address above belongs to, so the two cannot diverge silently.
     */
    private TextView addWireless(LinearLayout parent) {
        Context ui = activity;

        LinearLayout block = new LinearLayout(ui);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setPadding(0, dp(10), 0, 0);

        TextView label = new TextView(ui);
        label.setText(text("nexus_str_link_wireless", "Wireless (Wi-Fi)"));
        label.setTextSize(13f);
        label.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        block.addView(label);

        LinearLayout line = new LinearLayout(ui);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(0, dp(2), 0, 0);

        final TextView value = new TextView(ui);
        value.setTextSize(13f);
        value.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        line.addView(value, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        wirelessAction = actionButton("nexus_str_link_wireless", "Wireless (Wi-Fi)",
                new Runnable() {
                    public void run() {
                        Context context = activity.getApplicationContext();
                        boolean want = !LinkHost.wireless(context);
                        boolean ok = LinkHost.setWireless(context, want);
                        refresh();
                        String problem = LinkHost.problem();
                        flash(problem != null ? problem
                                : text(want ? "nexus_str_link_wireless_on"
                                        : "nexus_str_link_wireless_off",
                                        want ? "Wireless on (encrypted Wi-Fi)"
                                                : "Wireless off (loopback only)"));
                    }
                });
        line.addView(wirelessAction);
        block.addView(line);
        parent.addView(block);
        return value;
    }

    /**
     * The TLS certificate fingerprint a wireless client must pin, on its
     * own selectable line like the token. Hidden outside wireless mode:
     * there is no certificate to pin on loopback.
     */
    private TextView addFingerprint(LinearLayout parent) {
        Context ui = activity;

        LinearLayout block = new LinearLayout(ui);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setPadding(0, dp(10), 0, 0);

        TextView label = new TextView(ui);
        label.setText(text("nexus_str_link_fingerprint", "Certificate fingerprint"));
        label.setTextSize(13f);
        label.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        block.addView(label);

        LinearLayout line = new LinearLayout(ui);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(0, dp(2), 0, 0);

        final TextView value = new TextView(ui);
        value.setTextSize(11f);
        value.setTypeface(Typeface.MONOSPACE);
        value.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        value.setTextIsSelectable(true);
        line.addView(value, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        line.addView(actionButton("nexus_str_link_copy", "Copy", new Runnable() {
            public void run() {
                copy(value.getText().toString());
            }
        }));
        block.addView(line);
        parent.addView(block);
        fingerprintBlock = block;
        return value;
    }

    /**
     * The one line the user pastes into an agent, on its own line and
     * selectable, so Copy is a convenience rather than the only way to read it.
     */
    private TextView addPrompt(LinearLayout parent) {
        Context ui = activity;

        LinearLayout block = new LinearLayout(ui);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setPadding(0, dp(12), 0, 0);

        TextView label = new TextView(ui);
        label.setText(text("nexus_str_link_prompt", "Agent prompt"));
        label.setTextSize(13f);
        label.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        block.addView(label);

        LinearLayout line = new LinearLayout(ui);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(0, dp(2), 0, 0);

        final TextView value = new TextView(ui);
        value.setTextSize(11f);
        value.setTypeface(Typeface.MONOSPACE);
        value.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        value.setTextIsSelectable(true);
        line.addView(value, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        line.addView(actionButton("nexus_str_link_copy", "Copy", new Runnable() {
            public void run() {
                copy(value.getText().toString(), "nexus_str_link_prompt_copied",
                        "Prompt copied");
            }
        }));
        block.addView(line);
        parent.addView(block);
        promptBlock = block;
        return value;
    }

    /**
     * The after-install usage prompt: how to drive the nexus_* tools.
     * No token in it — the client config already carries one.
     */
    private TextView addUsagePrompt(LinearLayout parent) {
        Context ui = activity;

        LinearLayout block = new LinearLayout(ui);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setPadding(0, dp(12), 0, 0);

        TextView label = new TextView(ui);
        label.setText(text("nexus_str_link_usage_prompt", "Usage prompt"));
        label.setTextSize(13f);
        label.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        block.addView(label);

        LinearLayout line = new LinearLayout(ui);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(0, dp(2), 0, 0);

        final TextView value = new TextView(ui);
        value.setTextSize(11f);
        value.setTypeface(Typeface.MONOSPACE);
        value.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        value.setTextIsSelectable(true);
        line.addView(value, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        line.addView(actionButton("nexus_str_link_copy", "Copy", new Runnable() {
            public void run() {
                copy(value.getText().toString(), "nexus_str_link_usage_copied",
                        "Usage prompt copied");
            }
        }));
        block.addView(line);
        parent.addView(block);
        usageBlock = block;
        return value;
    }

    private Button actionButton(String key, String fallback, final Runnable action) {
        Context ui = activity;
        Button button = new Button(ui);
        button.setText(text(key, fallback));
        button.setAllCaps(false);
        // Every secondary button in this dialog wears the one quiet
        // style (same outline pill and ink as Close); the filled pill
        // is reserved for the Turn on/off action. Size stays compact
        // so the button fits beside its value.
        styleQuiet(button);
        button.setTextSize(12f);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinimumHeight(dp(48));
        button.setPadding(dp(12), dp(2), dp(12), dp(2));
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                action.run();
            }
        });
        return button;
    }

    // -------------------------------------------------------------- state ---

    private void toggle() {
        Context context = activity.getApplicationContext();
        boolean on = LinkHost.running();
        if (on) {
            LinkHost.disable(context);
            refresh();
            flash(text("nexus_str_link_off", "Link is off"));
        } else {
            LinkHost.enable(context);
            refresh();
            String problem = LinkHost.problem();
            flash(problem == null
                    ? text("nexus_str_link_on", "Link is on")
                    : text("nexus_str_link_bind_failed", "Could not start")
                            + ": " + problem);
        }
    }

    private void refresh() {
        Context context = activity.getApplicationContext();
        boolean on = LinkHost.running();
        String address = LinkHost.address();
        boolean wirelessMode = LinkHost.wireless(context);
        if (!on && wirelessMode) {
            address = LinkHost.displayAddress(context);
        }
        String fingerprint = LinkHost.fingerprint(context);
        int port = LinkHost.port();
        String token = LinkHost.token(context);
        String problem = LinkHost.problem();

        if (on) {
            dot.setTextColor(colorValue("nexus_ok", 0xff4ade80));
            status.setText(String.format(text("nexus_str_link_listening",
                    "Listening on %1$s"), address + ":" + port));
            action.setText(text("nexus_str_link_turn_off", "Turn off"));
            styleQuiet(action);
        } else if (problem != null) {
            dot.setTextColor(colorValue("nexus_bad", 0xffff5c5c));
            status.setText(text("nexus_str_link_bind_failed", "Could not start")
                    + ": " + problem);
            action.setText(text("nexus_str_link_turn_on", "Turn on"));
            stylePrimary(action);
        } else {
            dot.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
            status.setText(text("nexus_str_link_not_listening", "Not listening"));
            action.setText(text("nexus_str_link_turn_on", "Turn on"));
            stylePrimary(action);
        }

        // While listening the rows show the bound socket exactly. While off
        // they show the remembered port the next start will bind (the status
        // line above carries the off state) — never "-" next to a prompt
        // that names a port, and never a constant.
        int shown = on ? port : LinkHost.rememberedPort(context);
        addressValue.setText(shown > 0 ? address + ":" + shown : "-");
        portValue.setText(shown > 0 ? String.valueOf(shown) : "-");
        tokenValue.setText(token);

        // Nothing to paste before a port exists: a prompt naming port 0 would
        // be the same kind of lie as printing an address we are not bound to.
        wirelessValue.setText(text(wirelessMode ? "nexus_str_link_wireless_on"
                        : "nexus_str_link_wireless_off",
                wirelessMode ? "Wireless on (encrypted Wi-Fi)"
                        : "Wireless off (loopback only)"));
        wirelessAction.setText(text(wirelessMode ? "nexus_str_link_turn_off"
                        : "nexus_str_link_turn_on",
                wirelessMode ? "Turn off" : "Turn on"));
        fingerprintBlock.setVisibility(fingerprint.length() > 0 ? View.VISIBLE : View.GONE);
        fingerprintValue.setText(fingerprint);
        hint.setText(text(wirelessMode ? "nexus_str_link_wireless_hint"
                        : "nexus_str_link_hint",
                wirelessMode
                        ? "Wireless exposes this server to your Wi-Fi network over encrypted HTTPS. Only connect clients you trust; scripts run with full GameGuardian access."
                        : "Loopback only. Scripts run with full GameGuardian access."));

        promptBlock.setVisibility(shown > 0 ? View.VISIBLE : View.GONE);
        promptValue.setText(LinkPrompt.line(address, shown, token,
                wirelessMode ? fingerprint : null));
        usageBlock.setVisibility(shown > 0 ? View.VISIBLE : View.GONE);
        usageValue.setText(LinkPrompt.usage(address, shown, wirelessMode));
    }

    private void stylePrimary(Button button) {
        int accent = NexusHost.accentColor(activity);
        Drawable primary = drawable("nexus_bg_primary");
        if (primary != null) {
            primary = primary.mutate();
            primary.setTint(accent);
        }
        button.setBackground(primary != null ? primary : primaryPill(accent));
        button.setTextColor(colorValue("nexus_on_orange", 0xff1a1a1c));
        button.setPadding(dp(14), 0, dp(14), 0);
    }

    private void styleQuiet(Button button) {
        // The outline pill, always: nexus_bg_button is the filled orange
        // primary, which made "Turn off" indistinguishable from "Turn on".
        button.setTag(NexusHost.TAG_NO_ACCENT_TINT);
        button.setBackground(quietPill());
        button.setTextColor(colorValue("nexus_text", 0xffffffff));
        button.setPadding(dp(14), 0, dp(14), 0);
    }

    // ------------------------------------------------------------ helpers ---

    /**
     * A pill with a pressed state, so a tap is acknowledged on the control
     * itself. The theme's default background has one; a shape built here does
     * not, which is why the first version felt like tapping a picture.
     */
    private Drawable stateful(int fill, int stroke, int pressed) {
        android.graphics.drawable.StateListDrawable states =
                new android.graphics.drawable.StateListDrawable();
        states.addState(new int[]{android.R.attr.state_pressed},
                shape(pressed, stroke));
        states.addState(new int[]{}, shape(fill, stroke));
        return states;
    }

    private Drawable shape(int fill, int stroke) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadius(dp(10));
        if (fill != 0) {
            g.setColor(fill);
        }
        if (stroke != 0) {
            g.setStroke(dp(1), stroke);
        }
        return g;
    }

    private Drawable primaryPill(int accent) {
        return stateful(accent, 0, lighten(accent));
    }

    private static int lighten(int color) {
        int r = Math.min(255, Math.round(android.graphics.Color.red(color) * 1.18f));
        int g = Math.min(255, Math.round(android.graphics.Color.green(color) * 1.18f));
        int b = Math.min(255, Math.round(android.graphics.Color.blue(color) * 1.18f));
        return android.graphics.Color.argb(
                android.graphics.Color.alpha(color), r, g, b);
    }

    private Drawable quietPill() {
        return stateful(0x00000000, 0x4dffffff, 0x1fffffff);
    }

    private void copy(String value) {
        copy(value, "nexus_str_link_copied", "Token copied");
    }

    private void copy(String value, String toastKey, String toastFallback) {
        if (value == null || value.length() == 0 || "-".equals(value)) {
            return;
        }
        try {
            ClipboardManager clipboard = (ClipboardManager)
                    activity.getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("Nexus Link", value));
            flash(text(toastKey, toastFallback));
        } catch (Throwable t) {
            // The value is on screen and selectable, so this is not fatal.
            flash("Could not copy: " + t);
        }
    }

    /** Show a confirmation inside the dialog, where the user can see it. */
    private void flash(String message) {
        if (feedback == null) {
            return;
        }
        feedback.animate().cancel();
        feedback.setAlpha(1f);
        feedback.setText(message);
        feedback.setVisibility(View.VISIBLE);
        ui.removeCallbacks(hideFeedback);
        ui.postDelayed(hideFeedback, 2600);
    }

    private void toast(String text) {
        // NexusToast, not a stock Toast: a stock toast is painted under
        // Nexus's overlay windows and would be invisible exactly here.
        try {
            org.vekendian.nexus.modules.NexusToast.show(
                    activity, text, org.vekendian.nexus.modules.NexusToast.ERROR);
        } catch (Throwable ignored) {
            // A toast is never worth an exception in a dialog.
        }
    }

    private int dp(int value) {
        return (int) (value * activity.getResources().getDisplayMetrics().density + 0.5f);
    }

    private int resourceId(String name, String kind) {
        try {
            return activity.getResources().getIdentifier(
                    name, kind, activity.getPackageName());
        } catch (Throwable t) {
            return 0;
        }
    }

    private String text(String name, String fallback) {
        int id = resourceId(name, "string");
        if (id == 0) {
            return fallback;
        }
        try {
            return activity.getString(id);
        } catch (Throwable t) {
            return fallback;
        }
    }

    @SuppressWarnings("deprecation")
    private int colorValue(String name, int fallback) {
        int id = resourceId(name, "color");
        if (id == 0) {
            return fallback;
        }
        try {
            return activity.getResources().getColor(id);
        } catch (Throwable t) {
            return fallback;
        }
    }

    private Drawable drawable(String name) {
        int id = resourceId(name, "drawable");
        if (id == 0) {
            return null;
        }
        try {
            return activity.getResources().getDrawable(id);
        } catch (Throwable t) {
            return null;
        }
    }
}
