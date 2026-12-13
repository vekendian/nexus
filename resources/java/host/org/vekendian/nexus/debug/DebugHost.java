package org.vekendian.nexus.debug;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.vekendian.nexus.modules.NexusHost;
import org.vekendian.nexus.modules.NexusToast;
import org.vekendian.nexus.modules.ScanHost;
import org.vekendian.nexus.modules.WatchHost;

import java.util.List;
import java.util.Locale;

/**
 * The Debug tab's panel: pwatch watchpoints in the floating interface.
 *
 * <p>Called from the smali delegate {@code MainService.nexusDebugTab}
 * (patched in by {@code nexus/debugtab.py}) with the service dialog's
 * TabHost when tab 4 becomes current. The panel rebuilds from
 * {@link WatchHost} state on every show — hits keep collecting in the
 * engine while the tab is hidden, so there is no polling loop to leak.
 * When no sidecar binary is installed the panel says so plainly instead
 * of pretending watches work.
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
        // Nothing to stop: WatchHost collects into its ring regardless of
        // visibility, and the panel rebuilds on the next show.
    }

    // ------------------------------------------------------------ panel ---

    private static void buildPanel(ViewGroup panel, final Context ui) {
        panel.removeAllViews();
        LinearLayout col = new LinearLayout(ui);
        col.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(ui, 16);
        col.setPadding(pad, pad, pad, pad);

        TextView title = line(ui, text(ui, "nexus_str_tab_debug", "Debug"), 18,
                "nexus_text", 0xffffffff, false);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        col.addView(title);

        boolean available = WatchHost.engineAvailable();
        String availability = available
                ? "pwatch engine: ready"
                : text(ui, "nexus_str_debug_unavailable",
                        "Watchpoint engine unavailable");
        col.addView(line(ui, availability, 13,
                available ? "nexus_ok" : "nexus_bad",
                available ? 0xff4ade80 : 0xffff5c5c, false));
        if (!available) {
            col.addView(line(ui,
                    "No sidecar binary on this device yet. Hardware "
                            + "watchpoints need a rooted device and the "
                            + "native engine (build-native.sh).",
                    12, "nexus_text2", 0xffa8a8b0, false));
        }

        String target = targetLine();
        if (target != null) {
            col.addView(line(ui, target, 12, "nexus_text2", 0xffa8a8b0, true));
        }

        final WatchHost host = WatchHost.get();
        List<WatchHost.Spec> specs = host.list();
        if (specs.isEmpty()) {
            col.addView(line(ui, text(ui, "nexus_str_debug_no_watches",
                    "No watches yet"), 13, "nexus_text2", 0xffa8a8b0, false));
        }
        for (final WatchHost.Spec spec : specs) {
            col.addView(watchRow(ui, spec, host));
        }
        // Scans: parallel native scans (Track 2), launched here only —
        // there is deliberately no Lua/Link scan API.
        col.addView(line(ui, text(ui, "nexus_str_debug_scans", "Scans"), 15,
                "nexus_text", 0xffffffff, false));
        final org.vekendian.nexus.modules.ScanHost scanHost =
                org.vekendian.nexus.modules.ScanHost.get();
        for (final org.vekendian.nexus.modules.ScanHost.Job job : scanHost.list()) {
            String jobLine = "#" + job.id + "  " + job.type + "  " + job.lo
                    + (job.hi.equals(job.lo) ? "" : ".." + job.hi)
                    + "  \u00b7  " + job.status + "  \u00b7  hits " + job.hitCount()
                    + (job.progressTotal > 0
                            ? "  \u00b7  " + job.progressDone + "/" + job.progressTotal
                            : "");
            col.addView(line(ui, jobLine, 12, "nexus_text2", 0xffa8a8b0, true));
            if (job.error != null && job.error.length() > 0) {
                col.addView(line(ui, job.error, 12, "nexus_bad", 0xffff5c5c, false));
            }
            LinearLayout jobRow = new LinearLayout(ui);
            jobRow.setOrientation(LinearLayout.HORIZONTAL);
            jobRow.setPadding(0, dp(ui, 4), 0, dp(ui, 4));
            if (job.hitCount() > 0) {
                Button load = actionButton(ui,
                        text(ui, "nexus_str_debug_load_results", "Load results"));
                load.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        String error = scanHost.loadIntoGg(job);
                        NexusToast.show(currentContext,
                                error == null ? "Results loaded" : error,
                                error == null ? NexusToast.OK : NexusToast.ERROR);
                    }
                });
                jobRow.addView(load, footerParams(ui));
            }
            if ("running".equals(job.status)) {
                Button cancel = actionButton(ui,
                        text(ui, "nexus_str_debug_clear", "Clear"));
                cancel.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        scanHost.cancel(job.id);
                        if (currentPanel != null && currentContext != null) {
                            buildPanel(currentPanel, currentContext);
                        }
                    }
                });
                jobRow.addView(cancel, footerParams(ui));
            }
            col.addView(jobRow);
        }
        Button newScan = actionButton(ui, text(ui, "nexus_str_debug_new_scan",
                "New scan"));
        newScan.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                showScanDialog(ui);
            }
        });
        LinearLayout.LayoutParams scanParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        scanParams.topMargin = dp(ui, 8);
        col.addView(newScan, scanParams);

        // Latest hits across watches (stored tail, oldest first).
        StringBuilder hits = new StringBuilder();
        for (WatchHost.Spec spec : specs) {
            List<String> events = WatchHost.eventsSince(spec, 0);
            for (int i = Math.max(0, events.size() - 3); i < events.size(); i++) {
                hits.append(events.get(i)).append("\n");
            }
        }
        if (hits.length() > 0) {
            col.addView(line(ui, "Latest hits", 13, "nexus_text",
                    0xffffffff, false));
            col.addView(line(ui, hits.toString().trim(), 11,
                    "nexus_text2", 0xffa8a8b0, true));
        }

        Button add = actionButton(ui, text(ui, "nexus_str_debug_add", "Add watch"));
        add.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                showAddDialog(ui);
            }
        });
        LinearLayout.LayoutParams addParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        addParams.topMargin = dp(ui, 12);
        col.addView(add, addParams);

        ScrollView scroll = new ScrollView(ui);
        scroll.addView(col);
        panel.addView(scroll, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
    }

    private static View watchRow(final Context ui, final WatchHost.Spec spec,
                                 final WatchHost host) {
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(0, dp(ui, 10), 0, dp(ui, 10));
        String where = spec.module.length() > 0
                ? spec.module + "+0x" + Long.toHexString(spec.offset)
                : "0x" + Long.toHexString(spec.address);
        row.addView(line(ui, "#" + spec.id + "  " + where + "  "
                + spec.type + spec.len
                + (spec.backtrace ? "  bt" : ""), 13, "nexus_text",
                0xffffffff, true));
        String status = spec.status;
        if (spec.error != null && spec.error.length() > 0) {
            status = status + ": " + spec.error;
        }
        row.addView(line(ui, status + "  ·  hits " + spec.hits
                + "  ·  lost " + spec.lost, 12, "nexus_text2", 0xffa8a8b0, false));
        Button clear = actionButton(ui,
                text(ui, "nexus_str_debug_clear", "Clear"));
        clear.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                host.clear(spec.id);
                if (currentPanel != null && currentContext != null) {
                    buildPanel(currentPanel, currentContext);
                }
            }
        });
        row.addView(clear);
        return row;
    }

    private static String targetLine() {
        try {
            String busy = WatchHost.busyLabel();
            if (busy != null) {
                return "target: (a script is running)";
            }
            String pkg = WatchHost.targetPackage();
            return pkg == null ? null : "target: " + pkg;
        } catch (Throwable t) {
            return null;
        }
    }

    // ------------------------------------------------------------ dialog ---

    private static void showAddDialog(final Context ui) {
        try {
            LinearLayout body = new LinearLayout(ui);
            body.setOrientation(LinearLayout.VERTICAL);
            int pad = dp(ui, 20);
            body.setPadding(pad, dp(ui, 8), pad, dp(ui, 4));

            final EditText address = field(ui, "Address (0x…)  or  module + offset below");
            final EditText module = field(ui, "Module (libfoo.so)");
            final EditText offset = field(ui, "Offset (0x0)");
            body.addView(address);
            body.addView(module);
            body.addView(offset);

            final String[] type = {"w"};
            final int[] len = {4};
            final String[] mode = {"sampled"};
            final boolean[] backtrace = {false};

            Button typeButton = cycleButton(ui, "Type: w", new Runnable() {
                public void run() {
                }
            });
            // Cycle buttons are rewired below with their labels.
            body.addView(cycleRow(ui, typeButton));
            final Button lenButton = actionButton(ui, "Len: 4");
            body.addView(cycleRow(ui, lenButton));
            final Button modeButton = actionButton(ui, "Mode: sampled");
            body.addView(cycleRow(ui, modeButton));
            final Button btButton = actionButton(ui, "Backtrace: off");
            body.addView(cycleRow(ui, btButton));

            typeButton.setOnClickListener(cycleClick(typeButton, type,
                    new String[] {"r", "w", "rw", "x"}, "Type: "));
            lenButton.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    len[0] = len[0] == 1 ? 2 : len[0] == 2 ? 4 : len[0] == 4 ? 8 : 1;
                    lenButton.setText("Len: " + len[0]);
                }
            });
            modeButton.setOnClickListener(cycleClick(modeButton, mode,
                    new String[] {"count", "sampled", "full"}, "Mode: "));
            btButton.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    backtrace[0] = !backtrace[0];
                    btButton.setText("Backtrace: " + (backtrace[0] ? "on" : "off"));
                }
            });

            AlertDialog dialog = NexusHost.dialogBuilder(ui)
                    .setTitle(text(ui, "nexus_str_debug_add", "Add watch"))
                    .setView(body)
                    .setPositiveButton(text(ui, "nexus_str_debug_add", "Add watch"),
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface d, int w) {
                                    long addr = parseHex(address.getText().toString());
                                    long off = parseHex(offset.getText().toString());
                                    try {
                                        WatchHost.Spec spec = WatchHost.get().create(
                                                addr, module.getText().toString().trim(),
                                                off, type[0], len[0], backtrace[0], mode[0]);
                                        WatchHost.get().start(spec.id);
                                        if ("unavailable".equals(spec.status)) {
                                            NexusToast.show(ui, spec.error,
                                                    NexusToast.ERROR);
                                        }
                                    } catch (IllegalArgumentException bad) {
                                        NexusToast.show(ui, String.valueOf(bad.getMessage()),
                                                NexusToast.ERROR);
                                    }
                                    if (currentPanel != null && currentContext != null) {
                                        buildPanel(currentPanel, currentContext);
                                    }
                                }
                            })
                    .setNegativeButton(android.R.string.cancel, null)
                    .create();
            styleWindow(ui, dialog);
            dialog.show();
        } catch (Throwable t) {
            android.util.Log.e("NexusDebug", "add dialog failed", t);
        }
    }

    private static View.OnClickListener cycleClick(final Button button,
            final String[] holder, final String[] values, final String prefix) {
        return new View.OnClickListener() {
            public void onClick(View v) {
                int at = 0;
                for (int i = 0; i < values.length; i++) {
                    if (values[i].equals(holder[0])) {
                        at = i;
                        break;
                    }
                }
                holder[0] = values[(at + 1) % values.length];
                button.setText(prefix + holder[0]);
            }
        };
    }

    private static LinearLayout cycleRow(Context ui, View child) {
        LinearLayout row = new LinearLayout(ui);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dp(ui, 6), 0, 0);
        row.addView(child, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        return row;
    }

    private static EditText field(Context ui, String hint) {
        EditText view = new EditText(ui);
        view.setHint(hint);
        view.setSingleLine(true);
        view.setTextSize(14);
        view.setTextColor(colorValue(ui, "nexus_text", 0xffffffff));
        view.setHintTextColor(colorValue(ui, "nexus_text2", 0xffa8a8b0));
        view.setMinimumHeight(dp(ui, 48));
        return view;
    }

    private static long parseHex(String value) {
        if (value == null) {
            return 0L;
        }
        String s = value.trim();
        if (s.length() == 0) {
            return 0L;
        }
        try {
            return Long.parseLong(
                    s.startsWith("0x") || s.startsWith("0X") ? s.substring(2) : s, 16);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    // ------------------------------------------------------------ helpers ---

    private static TextView line(Context ui, String text, int sp, String colorName,
                                 int fallback, boolean mono) {
        TextView view = new TextView(ui);
        view.setText(text == null ? "" : text);
        view.setTextSize(sp);
        view.setTextColor(colorValue(ui, colorName, fallback));
        if (mono) {
            view.setTypeface(Typeface.MONOSPACE);
        }
        view.setPadding(0, dp(ui, 2), 0, dp(ui, 2));
        return view;
    }

    private static LinearLayout.LayoutParams footerParams(Context host) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        params.setMargins(dp(host, 4), 0, dp(host, 4), 0);
        return params;
    }

    private static Button actionButton(Context ui, String label) {
        Button button = new Button(ui);
        button.setText(label);
        button.setAllCaps(false);
        button.setGravity(Gravity.CENTER);
        button.setMinimumHeight(dp(ui, 48));
        button.setPadding(dp(ui, 14), 0, dp(ui, 14), 0);
        int bg = resourceId(ui, "nexus_bg_button", "drawable");
        if (bg != 0) {
            button.setBackgroundResource(bg);
            button.setBackgroundTintList(null);
        }
        button.setTextColor(colorValue(ui, "nexus_on_orange", 0xff1a1a1c));
        return button;
    }

    private static Button cycleButton(Context ui, String label, Runnable unused) {
        return actionButton(ui, label);
    }

    private static void showScanDialog(final Context ui) {
        try {
            LinearLayout body = new LinearLayout(ui);
            body.setOrientation(LinearLayout.VERTICAL);
            int pad = dp(ui, 20);
            body.setPadding(pad, dp(ui, 8), pad, dp(ui, 4));
            final EditText value = field(ui, "Value (0x… or decimal)");
            final EditText hiField = field(ui, "High value (blank = same)");
            final EditText fromField = field(ui, "From address (blank = all)");
            final EditText toField = field(ui, "To address (blank = all)");
            body.addView(value);
            body.addView(hiField);
            body.addView(fromField);
            body.addView(toField);
            final String[] type = {"dword"};
            final Button typeButton = actionButton(ui, "Type: dword");
            typeButton.setOnClickListener(cycleClick(typeButton, type,
                    new String[] {"byte", "word", "dword", "qword", "float", "double"},
                    "Type: "));
            body.addView(cycleRow(ui, typeButton));

            AlertDialog dialog = NexusHost.dialogBuilder(ui)
                    .setTitle(text(ui, "nexus_str_debug_new_scan", "New scan"))
                    .setView(body)
                    .setPositiveButton(text(ui, "nexus_str_debug_new_scan", "New scan"),
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface d, int w) {
                                    String lo = value.getText().toString().trim();
                                    String hi = hiField.getText().toString().trim();
                                    ScanHost.Job job = ScanHost.get().startScan(
                                            type[0], lo, hi.length() == 0 ? lo : hi,
                                            fromField.getText().toString().trim(),
                                            toField.getText().toString().trim());
                                    if (!"running".equals(job.status)) {
                                        NexusToast.show(ui, job.error.length() > 0
                                                ? job.error : job.status,
                                                NexusToast.ERROR);
                                    }
                                    if (currentPanel != null && currentContext != null) {
                                        buildPanel(currentPanel, currentContext);
                                    }
                                }
                            })
                    .setNegativeButton(android.R.string.cancel, null)
                    .create();
            styleWindow(ui, dialog);
            dialog.show();
        } catch (Throwable t) {
            android.util.Log.e("NexusDebug", "scan dialog failed", t);
        }
    }

    private static void styleWindow(Context ui, AlertDialog dialog) {
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        int surface = resourceId(ui, "nexus_bg_dialog", "drawable");
        if (surface != 0) {
            window.setBackgroundDrawableResource(surface);
        }
        try {
            window.setType(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                    ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                    : WindowManager.LayoutParams.TYPE_PHONE);
        } catch (Throwable ignored) {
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

    @SuppressWarnings("deprecation")
    private static int colorValue(Context context, String name, int fallback) {
        int id = resourceId(context, name, "color");
        if (id == 0) {
            return fallback;
        }
        try {
            return context.getResources().getColor(id);
        } catch (Throwable t) {
            return fallback;
        }
    }
}
