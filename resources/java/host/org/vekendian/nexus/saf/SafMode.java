package org.vekendian.nexus.saf;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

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
 *   <li>the "..." button opens the Storage Access Framework picker for the
 *       script rather than GameGuardian's own browser, which cannot see a tree
 *       the user reached through SAF;
 *   <li>the chosen folder and the picked script are shown as text below the
 *       row, so it is clear what Run will execute, and any failure is reported
 *       on those same lines instead of in a Toast (a Toast is painted under
 *       Nexus's own floating window and is invisible while the dialog is up).
 * </ul>
 *
 * <p>The mode button sits above the File row, centered, and carries the state
 * it is currently in: "Normal Mode" on open, "SAF Mode" after a tap. It is
 * moved there by {@link #install} rather than by the layout, because the view
 * it reuses was a button in the dialog's action row and a label in the action
 * row read as a second Help.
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

    /** The "..." browser beside the field, intercepted while in SAF Mode. */
    private static volatile View browse;

    /** The folder resolved by the last tree pick, for the text below the row. */
    private static volatile String folderPath;

    /** One listener for both buttons: the view decides what a click means. */
    private static final SafMode LISTENER = new SafMode();

    private SafMode() {
    }

    /**
     * Turn the reused Help button into the mode switch, move it above the File
     * row, and teach it about that row's views so it can swap them.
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
        browse = siblingAfter(file, folder);
        if (browse != null) {
            browse.setOnTouchListener(new Browse());
        }
        if (file instanceof TextView) {
            ((TextView) file).addTextChangedListener(new Mirror());
        }
        placeAboveRow();
        applyMode();
        Bold.apply(modeToggle.getRootView());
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

    /** A tree that could not be resolved: say so on the folder line. */
    public static void folderFailed(String message) {
        folderPath = null;
        text(folderText, message == null || message.length() == 0
                ? "Pick a folder on local storage" : message);
    }

    /**
     * A document picked through SAF. A real path is written into the hidden
     * field so Run executes it through GameGuardian (keeping {@code gg.getFile()}
     * working); a provider document has no path, so only the label is shown.
     */
    public static void scriptPicked(String path) {
        View field = fileField;
        if (field instanceof TextView && path != null && path.length() > 0) {
            ((TextView) field).setText(path);
        }
        if (on) {
            showScript();
        }
    }

    /** A provider document with no filesystem path: show its name only. */
    public static void documentPicked(String name) {
        text(scriptText, "Script: " + (name == null || name.length() == 0
                ? "(SAF document)" : name));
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
        text(scriptText, "Pick the main script with \"...\" first");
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
            // dialog for. Say it on the dialog's own line, not in a Toast.
            android.util.Log.e("NexusSaf", "cannot start ScriptPicker", t);
            text(folder ? folderText : scriptText,
                    "Cannot open the picker: " + t.getClass().getSimpleName());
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

    /** Show the controls the current mode calls for, and name the state. */
    private static void applyMode() {
        boolean saf = on;
        visible(folderButton, saf);
        visible(folderText, saf);
        visible(scriptText, saf);
        visible(fileField, !saf);
        text(toggle, saf ? SAF : NORMAL);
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

    /**
     * Move the mode switch out of the action row and into the dialog body,
     * directly above the File row, centered.
     *
     * <p>The view is reused rather than replaced: its id, its styling and the
     * listener above all survive the move, and the action row keeps the Close
     * button alone.
     */
    private static void placeAboveRow() {
        View switchView = toggle;
        View field = fileField;
        if (switchView == null || field == null) {
            return;
        }
        View row = field.getParent() instanceof View ? (View) field.getParent() : null;
        if (row == null || !(row.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup content = (ViewGroup) row.getParent();
        if (content == switchView.getParent()) {
            return;   // already in the body; leave the author's order alone
        }
        if (switchView.getParent() instanceof ViewGroup) {
            ((ViewGroup) switchView.getParent()).removeView(switchView);
        }
        int index = content.indexOfChild(row);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER_HORIZONTAL;
        params.topMargin = dp(switchView, 10);
        params.bottomMargin = dp(switchView, 6);
        if (switchView instanceof TextView) {
            ((TextView) switchView).setGravity(Gravity.CENTER);
            switchView.setPadding(dp(switchView, 18), dp(switchView, 4),
                    dp(switchView, 18), dp(switchView, 4));
        }
        content.addView(switchView, index < 0 ? content.getChildCount() : index, params);
    }

    /** The "..." browser: the child after the folder button in the File row. */
    private static View siblingAfter(View field, View folder) {
        if (folder == null || !(folder.getParent() instanceof ViewGroup)) {
            return null;
        }
        ViewGroup row = (ViewGroup) folder.getParent();
        int index = row.indexOfChild(folder);
        if (index < 0 || index + 1 >= row.getChildCount()) {
            return null;
        }
        View next = row.getChildAt(index + 1);
        return next == field ? null : next;
    }

    private static int dp(View view, int value) {
        float density = view.getResources().getDisplayMetrics().density;
        return (int) (value * density + 0.5f);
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

    /**
     * In SAF Mode the "..." opens the SAF picker instead of GameGuardian's
     * browser; in Normal Mode the touch is not consumed and the stock click
     * listener runs untouched.
     */
    private static final class Browse implements View.OnTouchListener {
        public boolean onTouch(View view, MotionEvent event) {
            if (!on) {
                return false;
            }
            int action = event.getActionMasked();
            if (action == MotionEvent.ACTION_DOWN) {
                view.setPressed(true);
                return true;
            }
            if (action == MotionEvent.ACTION_UP) {
                view.setPressed(false);
                pick();
                return true;
            }
            if (action == MotionEvent.ACTION_CANCEL) {
                view.setPressed(false);
            }
            return true;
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
