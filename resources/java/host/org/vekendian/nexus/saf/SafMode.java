package org.vekendian.nexus.saf;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;

/**
 * The execute dialog's SAF mode switch.
 *
 * <p>In Normal Mode the dialog is exactly as GameGuardian shipped it: the
 * "File:" field takes a script path and the "..." button beside it browses for
 * one. In SAF Mode the File row is repurposed instead:
 *
 * <ul>
 *   <li>the path field is hidden and a "Select folder" button takes its place;
 *   <li>the "..." button stays stock and is still the file browser used to pick
 *       the main script inside that folder;
 *   <li>the chosen folder and the picked script are shown as text below the
 *       row, so it is clear what Run will execute.
 * </ul>
 *
 * <p>A single picked document is just text: it has no path, so a script that
 * loads siblings through {@code gg.getFile()} and {@code io.open} cannot work
 * from it. A folder has a real path on disk, and picking the script through
 * GameGuardian's own file browser leaves a real path in the hidden field, so
 * Run can start it the way a loose source tree expects.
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

    private static final String NO_FOLDER = "No folder selected";
    private static final String NO_SCRIPT = "No script selected";

    /**
     * Read by the Run button's smali guard. Static rather than per-dialog
     * because the listener instance lives on the view, and the dialog's
     * positive handler has no reference to it.
     */
    private static volatile boolean on = false;

    /** Set by {@link #install}; the activity context the dialog was built from. */
    private static volatile Context context;

    private static volatile View toggle;
    private static volatile View fileField;
    private static volatile View label;
    private static volatile CharSequence labelText;

    private static volatile View folderButton;
    private static volatile View folderText;
    private static volatile View scriptText;

    /** The folder resolved by the last tree pick, for the text below the row. */
    private static volatile String folderPath;

    /** One listener for both buttons: the view decides what a click means. */
    private static final SafMode LISTENER = new SafMode();

    private SafMode() {
    }

    /**
     * Turn the reused Help button into the mode switch, and teach it about the
     * File row's views so it can swap them.
     *
     * <p>Called while the dialog's views are wired, so every dialog opens in
     * Normal Mode again: a mode is a choice about this run, not a setting.
     */
    public static void install(View modeToggle, View fileLabel, View file,
                               View folder, View folderLine, View scriptLine) {
        if (modeToggle == null) {
            return;
        }
        on = false;
        folderPath = null;
        context = modeToggle.getContext();

        toggle = modeToggle;
        label = fileLabel;
        fileField = file;
        folderButton = folder;
        folderText = folderLine;
        scriptText = scriptLine;
        labelText = fileLabel instanceof TextView
                ? ((TextView) fileLabel).getText() : null;

        modeToggle.setOnClickListener(LISTENER);
        if (folder != null) {
            folder.setOnClickListener(LISTENER);
        }
        if (file instanceof TextView) {
            ((TextView) file).addTextChangedListener(new Mirror());
        }
        applyMode();
    }

    /** Whether the dialog is in SAF Mode. */
    public static boolean isOn() {
        return on;
    }

    /** The Run button, in SAF Mode: open the document picker (legacy path). */
    public static void pick() {
        start(false);
    }

    /** The "Select folder" button: open the tree picker. */
    public static void pickFolder() {
        start(true);
    }

    /**
     * Called by {@code ScriptPicker} after a tree result has been resolved to
     * a real directory. Only updates the dialog; Run still executes the script
     * picked with "...".
     */
    public static void folderPicked(String path) {
        folderPath = path;
        if (on) {
            showFolder();
        }
    }

    /**
     * Called by the Run button's smali guard before the normal handler runs.
     *
     * <p>Normal Mode is always allowed through. SAF Mode requires the hidden
     * file field to hold a real file, because that is the script Run will
     * start; otherwise it says what to do and stops the handler from showing
     * the stock path errors.
     */
    public static boolean beforeRun() {
        if (!on) {
            return true;
        }
        String path = filePath();
        if (path.length() > 0 && new File(path).isFile()) {
            return true;
        }
        toast("Pick the main script with \"...\" first", true);
        return false;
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
        if (view != null && view == folderButton) {
            pickFolder();
            return;
        }
        on = !on;
        applyMode();
    }

    /** Show the controls the current mode calls for. */
    private static void applyMode() {
        boolean saf = on;
        visible(folderButton, saf);
        visible(folderText, saf);
        visible(scriptText, saf);
        visible(fileField, !saf);
        if (label instanceof TextView) {
            ((TextView) label).setText(
                    saf ? "Folder:" : (labelText != null ? labelText : "File:"));
        }
        if (saf) {
            showFolder();
            showScript();
        }
    }

    private static void showFolder() {
        String path = folderPath;
        text(folderText, path == null || path.length() == 0
                ? NO_FOLDER : "Folder: " + path);
    }

    private static void showScript() {
        String path = filePath();
        text(scriptText, path.length() == 0
                ? NO_SCRIPT : "Script: " + path);
    }

    private static String filePath() {
        View view = fileField;
        if (view instanceof TextView) {
            return ((TextView) view).getText().toString().trim();
        }
        return "";
    }

    private static void visible(View view, boolean show) {
        if (view != null) {
            view.setVisibility(show ? View.VISIBLE : View.GONE);
        }
    }

    private static void text(View view, String value) {
        if (view instanceof TextView) {
            ((TextView) view).setText(value);
        }
    }

    private static void toast(String message, boolean error) {
        Context source = context;
        if (source != null) {
            Toast.makeText(source, message, Toast.LENGTH_LONG).show();
        }
    }

    /** Mirrors the hidden file field into the script line while in SAF Mode. */
    private static final class Mirror implements TextWatcher {
        public void beforeTextChanged(CharSequence s, int start, int count,
                                      int after) {
        }

        public void onTextChanged(CharSequence s, int start, int before,
                                  int count) {
        }

        public void afterTextChanged(Editable s) {
            if (on) {
                showScript();
            }
        }
    }
}
