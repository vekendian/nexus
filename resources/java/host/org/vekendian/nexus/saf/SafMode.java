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
 * path field takes a script path and the "..." button beside it browses for
 * one. SAF Mode changes where the script comes from, not how it runs:
 *
 * <ul>
 *   <li>the path field is hidden and a "Select folder" button takes its place,
 *       opening Android's folder picker;
 *   <li>the grant is resolved to the local directory it stands for, and "..."
 *       then opens GameGuardian's own browser already inside that folder,
 *       held there by {@link SafBrowse};
 *   <li>picking a script writes its path into the hidden field, so Run runs
 *       one ordinary file: {@code gg.getFile()} and relative includes behave
 *       as usual;
 *   <li>the folder and the picked script are shown as text below the row, so
 *       it is clear what Run will execute, and failures are reported on those
 *       same lines instead of in a Toast (a Toast is painted under Nexus's own
 *       floating window and is invisible while the dialog is up).
 * </ul>
 *
 * <p>A folder from a provider with no filesystem path (a cloud drive, a
 * virtual document provider) has nothing for a File-based browser to open, so
 * "..." says so rather than browsing some unrelated directory.
 *
 * <p>The mode switch is the first control in the path row, where the "File:"
 * label used to be: a 48dp icon button carrying the state it is currently in,
 * so the row reads <em>mode, path, browse</em> and nothing says which mode the
 * dialog is in until the icon does. The "?" help icon no longer shares that
 * row: it sits at the left of the dialog's own button bar, on the same line as
 * Cancel and Execute. The state is remembered for the rest of the run, so a
 * dialog opened again comes back the way it was left, with the same folder and
 * script.
 */
public final class SafMode implements View.OnClickListener {

    /** Named rather than referenced: the proxy is hand-written smali. */
    private static final String PICKER = "org.vekendian.nexus.ScriptPicker";

    private static final String NO_FOLDER = "No folder selected";
    private static final String NO_SCRIPT = "No script selected";
    private static final String NEED_FOLDER =
            "Pick a folder on local storage first";
    private static final String NEED_PATH =
            "That folder has no filesystem path; pick one on local storage";
    private static final String OUTSIDE =
            "Pick a script inside the selected folder";
    private static final String NEED_SCRIPT =
            "Pick a script inside the folder with \"...\"";
    private static final String GONE = "The folder is gone: ";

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

    private static volatile View folderButton;
    private static volatile View folderText;
    private static volatile View scriptText;

    /** The "..." browser beside the field, retargeted while in SAF Mode. */
    private static volatile View browse;

    /** The granted tree as SAF names it, e.g. {@code primary:Scripts}. */
    private static volatile String folderLabel;

    /** The local directory that tree stands for, or null for a path-less one. */
    private static volatile String folderDir;

    /** The script picked in the browser; Run executes it from this path. */
    private static volatile String picked;

    /** What the field held on entering SAF Mode, put back on leaving it. */
    private static volatile String normalText;

    /** One listener for both buttons: the view decides what a click means. */
    private static final SafMode LISTENER = new SafMode();

    private SafMode() {
    }

    /**
     * Turn the reused Help button into the mode switch, move it to the head of
     * the File row, and teach it about that row's views so it can swap them.
     *
     * <p>{@code fileLabel} is unused: the "File:" label it used to retitle is
     * gone from the layout, and the switch now stands in its slot. The
     * argument stays because the dialog's smali passes six views in contiguous
     * registers and that call shape must not change.
     *
     * <p>A dialog rebuilt later in the same run keeps the state it was left
     * in: the mode, the granted folder and the script picked in it survive
     * {@code install} and are painted back onto the new views. Only the
     * Normal-mode field text is recaptured from the dialog, and only while
     * Normal Mode is the state being restored.
     */
    public static void install(View modeToggle, View fileLabel, View file,
                               View folder, View folderLine, View scriptLine) {
        if (modeToggle == null) {
            return;
        }
        SafBrowse.leave();
        context = modeToggle.getContext();

        toggle = modeToggle;
        fileField = file;
        folderButton = folder;
        folderText = folderLine;
        scriptText = scriptLine;
        if (!on) {
            normalText = filePath();
        }

        modeToggle.setOnClickListener(LISTENER);
        if (folder != null) {
            folder.setOnClickListener(LISTENER);
        }
        browse = siblingAfter(file, folder);
        if (browse != null) {
            browse.setOnTouchListener(new Browse());
            clearBrowseText(browse);
        }
        if (file instanceof TextView) {
            ((TextView) file).addTextChangedListener(new Mirror());
        }
        placeModeButton();
        placeHelpButton();
        applyMode();
        if (on) {
            restoreSafField();
        }
        Bold.apply(modeToggle.getRootView());
    }

    /** Whether the dialog is in SAF Mode. */
    public static boolean isOn() {
        return on;
    }

    /** The "Select folder" button: open the tree picker. */
    public static void pickFolder() {
        start();
    }

    /**
     * Called by {@code ScriptPicker} with the resolved folder. {@code label}
     * is the SAF name to show, {@code dir} the directory "..." opens, or null
     * when the provider has no filesystem path.
     */
    public static void folderPicked(String label, String dir) {
        folderLabel = label;
        folderDir = dir;
        picked = null;
        if (on) {
            showFolder();
            showScript();
        }
    }

    /** A folder that could not be read: say so on the folder line. */
    public static void folderFailed(String message) {
        folderLabel = null;
        folderDir = null;
        picked = null;
        text(folderText, message == null || message.length() == 0
                ? "Cannot read the picked folder" : message);
    }

    /**
     * Called by the Run button's smali guard before the normal handler runs.
     *
     * <p>Normal Mode is always allowed through. SAF Mode requires the script
     * picked with "..." to still be a real file inside the selected folder.
     */
    public static boolean beforeRun() {
        if (!on) {
            return true;
        }
        String path = picked;
        if (path != null && path.length() > 0
                && SafBrowse.under(path, folderDir)
                && new File(path).isFile()) {
            return true;
        }
        if (folderDir == null) {
            text(scriptText, folderLabel == null ? NEED_FOLDER : NEED_PATH);
        } else {
            text(scriptText, NEED_SCRIPT);
        }
        return false;
    }

    /**
     * SAF Mode's "...": open GameGuardian's own browser at the granted folder
     * with the folder itself as the floor. Normal Mode never reaches this.
     */
    private static void browseFolder() {
        String dir = folderDir;
        if (dir == null || dir.length() == 0) {
            text(scriptText, folderLabel == null ? NEED_FOLDER : NEED_PATH);
            return;
        }
        File folder = new File(dir);
        if (!folder.isDirectory()) {
            text(scriptText, GONE + dir);
            return;
        }
        picked = null;
        showScript();
        // The stock dialog starts at this field's text and writes the pick
        // back into it. Prefilling is how to start it at the folder.
        setField(dir);
        SafBrowse.enter(dir);
        if (browse != null) {
            browse.performClick();
        }
    }

    private static void start() {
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
            // dialog for. Say it on the dialog's own line, not in a Toast.
            android.util.Log.e("NexusSaf", "cannot start ScriptPicker", t);
            text(folderText,
                    "Cannot open the picker: " + t.getClass().getSimpleName());
        }
    }

    public void onClick(View view) {
        if (view != null && view == folderButton) {
            pickFolder();
            return;
        }
        if (!on) {
            normalText = filePath();
            on = true;
        } else {
            on = false;
            setField(normalText);
        }
        applyMode();
        if (on) {
            restoreSafField();
        }
    }

    /**
     * Paint the remembered SAF target back into the hidden field on a dialog
     * that opened in SAF Mode, so Run still executes the script picked last
     * time and the Script line names it.
     */
    private static void restoreSafField() {
        String path = picked;
        if (path == null || path.length() == 0) {
            path = folderDir;
        }
        setField(path == null ? "" : path);
    }

    /** Show the controls the current mode calls for, and name the state. */
    private static void applyMode() {
        boolean saf = on;
        visible(folderButton, saf);
        visible(folderText, saf);
        visible(scriptText, saf);
        visible(fileField, !saf);
        modeIcon(saf);
        if (saf) {
            showFolder();
            showScript();
        }
    }

    /**
     * Swap the switch's icon for the mode. The pill and the glyph ship as one
     * drawable each, so the state is a single background swap; the name is
     * resolved at runtime because ids are not compile-time constants in this
     * host code.
     */
    private static void modeIcon(boolean saf) {
        View view = toggle;
        if (view == null) {
            return;
        }
        int id = 0;
        try {
            Context ctx = view.getContext();
            id = ctx.getResources().getIdentifier(
                    saf ? "nexus_bg_mode_saf" : "nexus_bg_mode_normal",
                    "drawable", ctx.getPackageName());
        } catch (Throwable ignored) {
            id = 0;
        }
        if (id != 0) {
            view.setBackgroundResource(id);
            // The swap drops any tint the dialog pass applied; re-accent it.
            try {
                org.vekendian.nexus.modules.NexusHost.tintModeButton(view);
            } catch (Throwable ignored) {
            }
        }
        // The icon alone (straight vs bent arrow) is the only state cue;
        // name it, or a screen-reader user gets an unnamed button.
        Context ctx = view.getContext();
        view.setContentDescription(label(ctx, saf ? "nexus_str_saf_mode_saf"
                : "nexus_str_saf_mode_normal", saf ? "SAF mode" : "Normal mode"));
    }

    private static String label(Context ctx, String name, String fallback) {
        try {
            int id = ctx.getResources().getIdentifier(name, "string",
                    ctx.getPackageName());
            if (id != 0) {
                return ctx.getString(id);
            }
        } catch (Throwable ignored) {
            // fall through to the English wording
        }
        return fallback;
    }

    private static void showFolder() {
        String label = folderLabel;
        if (label == null || label.length() == 0) {
            text(folderText, NO_FOLDER);
            return;
        }
        String dir = folderDir;
        if (dir == null || dir.length() == 0) {
            text(folderText, "Folder: " + label + "  (no filesystem path)");
        } else {
            text(folderText, "Folder: " + label + "  (" + dir + ")");
        }
    }

    private static void showScript() {
        String path = picked;
        text(scriptText, path == null || path.length() == 0
                ? NO_SCRIPT : "Script: " + path);
    }

    private static String filePath() {
        View view = fileField;
        if (view instanceof TextView) {
            return ((TextView) view).getText().toString().trim();
        }
        return "";
    }

    private static void setField(String value) {
        View view = fileField;
        if (view instanceof TextView) {
            ((TextView) view).setText(value == null ? "" : value);
        }
    }

    /**
     * Move the mode switch to the head of the File row, in the slot the
     * "File:" label used to occupy, sized like the "..." button beside it.
     *
     * <p>The switch is reused rather than replaced: its id, pill and listeners
     * survive the move, so a later dialog rebuild finds the same wired view.
     * The row's own layout does the rest -- the field keeps its weight.
     */
    private static void placeModeButton() {
        View switchView = toggle;
        View field = fileField;
        if (switchView == null || field == null) {
            return;
        }
        if (!(field.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup row = (ViewGroup) field.getParent();
        if (switchView.getParent() == row && row.indexOfChild(switchView) == 0) {
            return;   // already in place; leave the author's order alone
        }
        detach(switchView);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                dp(switchView, 48), dp(switchView, 48));
        params.gravity = Gravity.CENTER_VERTICAL;
        params.rightMargin = dp(switchView, 6);
        row.addView(switchView, 0, params);
    }

    /**
     * Move the "?" help icon out of the dialog body and into the dialog's own
     * button bar, at its left edge on the Cancel/Execute line.
     *
     * <p>The bar is built by the dialog, not by this layout, and it does not
     * exist in a form that can be found until the dialog is shown; the move is
     * therefore posted from the mode switch and resolves the bar's buttons
     * from the attached root view once the dialog is on screen. The icon keeps
     * its id and stock listener, so the help action is untouched.
     */
    private static void placeHelpButton() {
        final View anchor = toggle;
        if (anchor == null) {
            return;
        }
        anchor.post(new Runnable() {
            public void run() {
                moveHelpIcon(anchor);
            }
        });
    }

    private static void moveHelpIcon(View anchor) {
        View icon = findHelpIcon(anchor.getRootView());
        View positive = anchor.getRootView().findViewById(android.R.id.button1);
        if (icon == null || positive == null
                || !(positive.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup bar = (ViewGroup) positive.getParent();
        if (icon.getParent() == bar) {
            return;   // a rebuilt dialog reuses the same bar; already moved
        }
        detach(icon);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                dp(icon, 48), dp(icon, 48));
        params.gravity = Gravity.CENTER_VERTICAL;
        bar.addView(icon, 0, params);
    }

    /**
     * The "?" icon, found by its id name: ids are not compile-time constants
     * in this host code, and a sibling scan is no longer safe because the mode
     * switch is an icon too.
     */
    private static View findHelpIcon(View root) {
        if (root == null) {
            return null;
        }
        int id = 0;
        try {
            Context ctx = root.getContext();
            id = ctx.getResources().getIdentifier(
                    "examples", "id", ctx.getPackageName());
        } catch (Throwable ignored) {
            id = 0;
        }
        return id == 0 ? null : root.findViewById(id);
    }

    /** Remove a view from whatever row currently holds it. */
    private static void detach(View view) {
        if (view != null && view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    /**
     * The "..." button has no text any more: its background draws the
     * file-input glyph. GameGuardian's own code never sets that button's text,
     * so clearing it once here is enough.
     */
    private static void clearBrowseText(View view) {
        if (view instanceof TextView) {
            ((TextView) view).setText("");
        }
        // Text cleared for the glyph background: give the button its name back.
        view.setContentDescription(label(view.getContext(), "nexus_str_saf_browse",
                "Browse for a script"));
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
     * In SAF Mode the "..." opens GameGuardian's browser at the granted
     * folder; in Normal Mode the touch is not consumed and the stock click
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
                browseFolder();
                return true;
            }
            if (action == MotionEvent.ACTION_CANCEL) {
                view.setPressed(false);
            }
            return true;
        }
    }

    /**
     * Tracks the script the field holds while in SAF Mode. The field is the
     * browser's output, so a value outside the folder (typed, or left over
     * from a previous pick) is called out and never becomes the Run target.
     * The prefilled folder path itself is not a script.
     */
    private static final class Mirror implements TextWatcher {
        public void beforeTextChanged(CharSequence s, int start, int count,
                                      int after) {
        }

        public void onTextChanged(CharSequence s, int start, int before,
                                  int count) {
        }

        public void afterTextChanged(Editable s) {
            if (!on) {
                return;
            }
            String value = s == null ? "" : s.toString().trim();
            String dir = folderDir;
            if (value.length() == 0 || value.equals(dir)) {
                picked = null;
                showScript();
                return;
            }
            if (!SafBrowse.under(value, dir)) {
                picked = null;
                text(scriptText, OUTSIDE);
                return;
            }
            picked = value;
            showScript();
        }
    }
}
