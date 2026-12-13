package org.vekendian.nexus.link;

import android.app.AlertDialog;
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
import android.widget.ScrollView;
import android.widget.TextView;

import org.vekendian.nexus.modules.NexusHost;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * The Activity dialog: every agent run, newest first, one compact row each.
 *
 * <p>Tapping a row opens a second dialog with that run in full -- status,
 * duration, the exact code that was sent and what came back (result or
 * error), with sizes. Both dialogs are built in code like the Server dialog,
 * and both read their copy by resource name with an English fallback, so a
 * failed lookup cannot produce blank controls.
 *
 * <p>The list is a snapshot taken when the dialog opens; a run that happens
 * while it is up appears next time it is opened. That trade is deliberate:
 * rebuilding rows under the user's finger while they read is worse than
 * being one run stale.
 */
final class LinkActivityDialog {

    private static final SimpleDateFormat TIME =
            new SimpleDateFormat("HH:mm:ss", Locale.US);
    private static final SimpleDateFormat DAY =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    private final Context activity;
    private AlertDialog dialog;
    private LinearLayout list;

    LinkActivityDialog(Context activity) {
        this.activity = activity;
    }

    void show() {
        try {
            LinearLayout root = build();
            dialog = NexusHost.dialogBuilder(activity)
                    .setTitle(text("nexus_str_link_activity", "Activity"))
                    .setView(root)
                    .setCancelable(true)
                    .create();
            styleWindow(dialog);
            dialog.show();
        } catch (Throwable t) {
            toast("Could not open the activity dialog: " + t);
        }
    }

    // ------------------------------------------------------------- list -----

    private LinearLayout build() {
        Context ui = activity;
        LinearLayout root = new LinearLayout(ui);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(20);
        root.setPadding(pad, dp(8), pad, dp(4));

        list = new LinearLayout(ui);
        list.setOrientation(LinearLayout.VERTICAL);
        fillList();

        ScrollView scroll = new ScrollView(ui);
        scroll.addView(list);
        LinearLayout.LayoutParams scrollParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        root.addView(scroll, scrollParams);

        LinearLayout footer = new LinearLayout(ui);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.END);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(8);
        root.addView(footer, footerParams);

        Button clear = new Button(ui);
        clear.setText(text("nexus_str_link_activity_clear", "Clear history"));
        clear.setAllCaps(false);
        clear.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        clear.setBackground(quietPill());
        clear.setPadding(dp(14), 0, dp(14), 0);
        clear.setMinimumHeight(dp(48));
        clear.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                LinkActivity.clear();
                fillList();
            }
        });
        footer.addView(clear);

        Button close = new Button(ui);
        close.setText(text("nexus_str_perm_close", "Close"));
        close.setAllCaps(false);
        close.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        close.setBackground(quietPill());
        close.setPadding(dp(14), 0, dp(14), 0);
        close.setMinimumHeight(dp(48));
        LinearLayout.LayoutParams closeParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        closeParams.leftMargin = dp(8);
        footer.addView(close, closeParams);
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
        return root;
    }

    private void fillList() {
        list.removeAllViews();
        List<LinkActivity.Entry> entries = LinkActivity.snapshot();
        if (entries.isEmpty()) {
            TextView empty = new TextView(activity);
            empty.setText(text("nexus_str_link_activity_empty", "No agent activity yet"));
            empty.setTextSize(13f);
            empty.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
            empty.setPadding(0, dp(12), 0, dp(12));
            list.addView(empty);
            return;
        }
        for (LinkActivity.Entry entry : entries) {
            list.addView(row(entry));
            View divider = new View(activity);
            divider.setBackgroundColor(0x1fffffff);
            list.addView(divider, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(1)));
        }
    }

    /** One compact row: time, status, sizes, duration, and the code's head. */
    private View row(final LinkActivity.Entry entry) {
        Context ui = activity;
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(8), 0, dp(8));
        row.setClickable(true);
        row.setFocusable(true);
        int rowBg = resourceId("nexus_bg_row", "drawable");
        if (rowBg != 0) {
            row.setBackgroundResource(rowBg);
        }

        TextView time = new TextView(ui);
        time.setText(TIME.format(new Date(entry.time)));
        time.setTextSize(12f);
        time.setTypeface(Typeface.MONOSPACE);
        time.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        row.addView(time, new LinearLayout.LayoutParams(dp(62),
                ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView status = new TextView(ui);
        status.setText(statusWord(entry.status));
        status.setTextSize(12f);
        status.setTypeface(Typeface.DEFAULT_BOLD);
        status.setTextColor(statusColor(entry.status));
        row.addView(status, new LinearLayout.LayoutParams(dp(78),
                ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout middle = new LinearLayout(ui);
        middle.setOrientation(LinearLayout.VERTICAL);

        TextView preview = new TextView(ui);
        preview.setText(previewOf(entry.input));
        preview.setTextSize(12f);
        preview.setTypeface(Typeface.MONOSPACE);
        preview.setSingleLine(true);
        preview.setEllipsize(android.text.TextUtils.TruncateAt.END);
        preview.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        middle.addView(preview);

        TextView meta = new TextView(ui);
        meta.setText(sizeText(entry.inputBytes) + " in \u00b7 "
                + sizeText(entry.outputBytes) + " out"
                + (entry.ms > 0 ? " \u00b7 " + entry.ms + " ms" : ""));
        meta.setTextSize(11f);
        meta.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        middle.addView(meta);

        row.addView(middle, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        row.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                detail(entry);
            }
        });
        return row;
    }

    // ----------------------------------------------------------- detail -----

    private void detail(final LinkActivity.Entry entry) {
        try {
            LinearLayout body = new LinearLayout(activity);
            body.setOrientation(LinearLayout.VERTICAL);
            int pad = dp(20);
            body.setPadding(pad, dp(8), pad, dp(4));

            detailLine(body, DAY.format(new Date(entry.time)), true);
            String statusLine = statusWord(entry.status)
                    + (entry.ms > 0 ? " \u00b7 " + entry.ms + " ms" : "");
            if (entry.requestId.length() > 0) {
                statusLine = statusLine + " \u00b7 #" + entry.requestId;
            }
            detailLine(body, statusLine, false);

            boolean fileKind = "run-file".equals(entry.kind);
            section(body, (fileKind
                    ? text("nexus_str_link_activity_file", "Script file")
                    : text("nexus_str_link_activity_input", "Sent code"))
                    + " (" + sizeText(entry.inputBytes) + ")");
            codeBlock(body, entry.input);

            if (entry.error.length() > 0) {
                section(body, text("nexus_str_link_activity_error", "Error")
                        + " (" + sizeText(entry.outputBytes) + ")");
                codeBlock(body, entry.error);
            } else {
                section(body, text("nexus_str_link_activity_output", "Result")
                        + " (" + sizeText(entry.outputBytes) + ")");
                codeBlock(body, entry.output);
            }

            ScrollView scroll = new ScrollView(activity);
            scroll.addView(body);

            LinearLayout root = new LinearLayout(activity);
            root.setOrientation(LinearLayout.VERTICAL);
            root.addView(scroll, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

            LinearLayout footer = new LinearLayout(activity);
            footer.setOrientation(LinearLayout.HORIZONTAL);
            footer.setGravity(Gravity.END);
            LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            footerParams.topMargin = dp(8);
            footerParams.leftMargin = pad;
            footerParams.rightMargin = pad;
            root.addView(footer, footerParams);

            final AlertDialog detailDialog = NexusHost.dialogBuilder(activity)
                    .setTitle(text("nexus_str_link_activity", "Activity"))
                    .setView(root)
                    .setCancelable(true)
                    .create();

            Button close = new Button(activity);
            close.setText(text("nexus_str_perm_close", "Close"));
            close.setAllCaps(false);
            close.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
            close.setBackground(quietPill());
            close.setPadding(dp(14), 0, dp(14), 0);
        close.setMinimumHeight(dp(48));
            footer.addView(close);
            close.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    detailDialog.dismiss();
                }
            });

            styleWindow(detailDialog);
            detailDialog.show();
        } catch (Throwable t) {
            toast("Could not open the activity detail: " + t);
        }
    }

    private void detailLine(LinearLayout parent, String value, boolean strong) {
        TextView line = new TextView(activity);
        line.setText(value);
        line.setTextSize(strong ? 14f : 13f);
        if (strong) {
            line.setTypeface(Typeface.DEFAULT_BOLD);
        }
        line.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = dp(4);
        parent.addView(line, params);
    }

    private void section(LinearLayout parent, String label) {
        TextView head = new TextView(activity);
        head.setText(label);
        head.setTextSize(13f);
        head.setTextColor(colorValue("nexus_text2", 0xffa8a8b0));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(14);
        params.bottomMargin = dp(4);
        parent.addView(head, params);
    }

    private void codeBlock(LinearLayout parent, String code) {
        TextView block = new TextView(activity);
        block.setText(code == null || code.length() == 0 ? "-" : code);
        block.setTextSize(12f);
        block.setTypeface(Typeface.MONOSPACE);
        block.setTextColor(colorValue("nexus_text", 0xffe8e8ec));
        block.setTextIsSelectable(true);
        parent.addView(block);
    }

    // ------------------------------------------------------------ helpers ---

    private String statusWord(String status) {
        if (LinkActivity.OK.equals(status)) {
            return "OK";
        }
        if (LinkActivity.INTERRUPTED.equals(status)) {
            return "Interrupted";
        }
        if (LinkActivity.BUSY.equals(status)) {
            return "Busy";
        }
        if (LinkActivity.STUCK.equals(status)) {
            return "Stuck";
        }
        return "Error";
    }

    private int statusColor(String status) {
        if (LinkActivity.OK.equals(status)) {
            return colorValue("nexus_ok", 0xff4ade80);
        }
        if (LinkActivity.ERROR.equals(status)) {
            return colorValue("nexus_bad", 0xffff5c5c);
        }
        if (LinkActivity.INTERRUPTED.equals(status)) {
            return colorValue("nexus_orange", 0xffff7a00);
        }
        return colorValue("nexus_text2", 0xffa8a8b0);
    }

    /** The first non-empty line of the chunk, trimmed to one compact row. */
    private static String previewOf(String input) {
        if (input == null) {
            return "";
        }
        for (String line : input.split("\n")) {
            String trimmed = line.trim();
            if (trimmed.length() > 0) {
                return trimmed.length() > 60
                        ? trimmed.substring(0, 60) + "\u2026" : trimmed;
            }
        }
        return "";
    }

    private static String sizeText(int bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        if (bytes < 1024 * 1024) {
            return String.format(Locale.US, "%.1f KB", bytes / 1024f);
        }
        return String.format(Locale.US, "%.1f MB", bytes / (1024f * 1024f));
    }

    private Drawable quietPill() {
        android.graphics.drawable.StateListDrawable states =
                new android.graphics.drawable.StateListDrawable();
        states.addState(new int[]{android.R.attr.state_pressed}, shape(0x1fffffff, 0x4dffffff));
        states.addState(new int[]{}, shape(0x00000000, 0x4dffffff));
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

    /** The same window treatment as the Server dialog: Nexus surface, overlay type. */
    private void styleWindow(AlertDialog dialog) {
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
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
            // No overlay permission: the dialog still shows in the activity.
        }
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
}
