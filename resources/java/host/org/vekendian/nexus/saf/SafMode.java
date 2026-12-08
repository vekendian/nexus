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
 * <p>SAF Mode also repurposes the path field's selector button (the one that
 * normally browses files) as a folder picker. A single picked document is just
 * text: it has no path, so a script that loads siblings through
 * {@code gg.getFile()} and {@code io.open} cannot work from it. A folder has a
 * real path on disk, so its {@code main.lua} runs the way a loose source tree
 * expects, with relative module loads intact.
 *
 * <p>The mode button shows the state it is currently in, not the state it would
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

    /** Read by ScriptPicker: true opens a folder, false a single document. */
    static final String EXTRA_FOLDER = "nexus.saf.folder";

    private static final String NORMAL = "Normal Mode";
    private static final String SAF = "SAF Mode";

    /** The path selector shows "..." for browse; "DIR" says folder instead. */
    private static final String FOLDER = "DIR";

    /**
     * Read by the Run button's smali guard. Static rather than per-dialog
     * because the listener instance lives on the view, and the dialog's
     * positive handler has no reference to it.
     */
    private static volatile boolean on = false;

    /** Set by {@link #install}; the activity context the dialog was built from. */
    private static volatile Context context;

    /**
     * The path field's selector, and what it was before SAF Mode touched it.
     * The stock {@code PathSelector} is its own click listener, so restoring is
     * simply putting the view back on itself.
     */
    private static volatile View selector;
    private static volatile View.OnClickListener selectorOriginal;
    private static volatile CharSequence selectorText;
    private static volatile CharSequence selectorDescription;

    /** One listener for both buttons: the view decides what a click means. */
    private static final SafMode LISTENER = new SafMode();

    private SafMode() {
    }

    /**
     * Turn the reused Help button into the mode switch, and teach it about the
     * path selector it must repurpose.
     *
     * <p>Called while the dialog's views are wired, so every dialog opens in
     * Normal Mode again: a mode is a choice about this run, not a setting.
     */
    public static void install(View toggle, View pathSelector) {
        if (toggle == null) {
            return;
        }
        on = false;
        context = toggle.getContext();
        label(toggle);
        toggle.setOnClickListener(LISTENER);

        selector = pathSelector;
        if (pathSelector != null) {
            selectorOriginal = (pathSelector instanceof View.OnClickListener)
                    ? (View.OnClickListener) pathSelector : null;
            if (pathSelector instanceof TextView) {
                selectorText = ((TextView) pathSelector).getText();
            }
            selectorDescription = pathSelector.getContentDescription();
            applySelector();
        }
    }

    /** Whether the Run button should pick a document instead of using the path. */
    public static boolean isOn() {
        return on;
    }

    /** The dialog's Run button, in SAF Mode: open the document picker. */
    public static void pick() {
        start(false);
    }

    /** The path field's selector, in SAF Mode: pick a folder to run main.lua. */
    public static void pickFolder() {
        start(true);
    }

    private static void start(boolean folder) {
        Context source = context;
        if (source == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setClassName(source, PICKER);
            intent.putExtra(EXTRA_FOLDER, folder);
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
        if (view != null && view == selector) {
            pickFolder();
            return;
        }
        on = !on;
        label(view);
        applySelector();
    }

    private static void label(View view) {
        if (view instanceof TextView) {
            ((TextView) view).setText(on ? SAF : NORMAL);
        }
    }

    /** Put the selector back on the picker the current mode calls for. */
    private static void applySelector() {
        View view = selector;
        if (view == null) {
            return;
        }
        if (on) {
            view.setOnClickListener(LISTENER);
            view.setContentDescription(FOLDER);
            if (view instanceof TextView) {
                ((TextView) view).setText(FOLDER);
            }
            return;
        }
        if (selectorOriginal != null) {
            view.setOnClickListener(selectorOriginal);
        }
        view.setContentDescription(selectorDescription);
        if (view instanceof TextView && selectorText != null) {
            ((TextView) view).setText(selectorText);
        }
    }
}
