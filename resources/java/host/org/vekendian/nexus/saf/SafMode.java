package org.vekendian.nexus.saf;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;

/**
 * The execute dialog's SAF mode switch.
 *
 * <p>The dialog has one Run button. In Normal Mode it runs the path in the file
 * field, exactly as GameGuardian always has. In SAF Mode that Run button opens
 * the document picker instead, and the chosen file is run without the user
 * having to know a path at all.
 *
 * <p>The button itself shows the mode it is currently in, not the mode it would
 * switch to: "Normal Mode" on open (the default), "SAF Mode" after a tap. A
 * label that changed meaning mid-tap is the kind of control people press twice.
 *
 * <p>Picking still goes through {@link org.vekendian.nexus.ScriptPicker}: the
 * host is {@code singleInstance}, so an activity started from it can never
 * deliver {@code onActivityResult} back. The proxy owns that result.
 */
public final class SafMode implements View.OnClickListener {

    /** Named rather than referenced: the proxy is hand-written smali. */
    private static final String PICKER = "org.vekendian.nexus.ScriptPicker";

    private static final String NORMAL = "Normal Mode";
    private static final String SAF = "SAF Mode";

    /**
     * Read by the Run button's smali guard. Static rather than per-dialog
     * because the listener instance lives on the view, and the dialog's
     * positive handler has no reference to it.
     */
    private static volatile boolean on = false;

    /** Set by {@link #install}; the activity context the dialog was built from. */
    private static volatile Context context;

    private SafMode() {
    }

    /**
     * Turn the reused Help button into the mode switch.
     *
     * <p>Called from the dialog's onShow, so every dialog opens in Normal Mode
     * again: a mode is a choice about this run, not a permanent setting.
     */
    public static void install(View view) {
        if (view == null) {
            return;
        }
        on = false;
        context = view.getContext();
        label(view);
        view.setOnClickListener(new SafMode());
    }

    /** Whether the Run button should pick a document instead of using the path. */
    public static boolean isOn() {
        return on;
    }

    /** The dialog's Run button, in SAF Mode: open the document picker. */
    public static void pick() {
        Context source = context;
        if (source == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setClassName(source, PICKER);
            // The context is the activity, but the dialog can hand back a
            // themed wrapper; the flag makes a non-activity context legal and
            // is harmless from an activity.
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            source.startActivity(intent);
        } catch (Throwable t) {
            // No picker to open is a broken build, not something to crash the
            // dialog for.
            android.util.Log.e("NexusSaf", "cannot start ScriptPicker", t);
        }
    }

    public void onClick(View view) {
        on = !on;
        label(view);
    }

    private static void label(View view) {
        if (view instanceof TextView) {
            ((TextView) view).setText(on ? SAF : NORMAL);
        }
    }
}
