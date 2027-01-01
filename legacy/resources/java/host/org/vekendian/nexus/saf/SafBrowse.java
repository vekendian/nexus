package org.vekendian.nexus.saf;

import android.content.DialogInterface;

import java.io.File;
import java.io.IOException;

/**
 * Holds GameGuardian's own path browser inside the folder SAF Mode granted.
 *
 * <p>The browser is stock: it starts at the text of the field its "..." sits
 * beside, lists that directory and walks up with an arrow. Prefilling the
 * field gets the first half; this class gets the second. While a root is set,
 * {@link #up(File)} refuses to leave it, so the up arrow stops at the granted
 * folder instead of walking to {@code /}. Nothing else about the dialog
 * changes.
 *
 * <p>The root is deliberately short-lived: {@link #DISMISS} clears it when the
 * explorer closes, and {@link #up(File)} ignores a root the current directory
 * is not inside, so GameGuardian's other path dialogs (save, dump, prompt)
 * always get their stock behaviour back.
 *
 * <p>This is a clamp, not a permission boundary. The SAF grant is the
 * boundary; a shell cannot be confined to a directory by walking {@code ..}.
 * The clamp exists so SAF Mode does not look like a full filesystem browser,
 * and {@link #under(String, String)} is re-checked on the picked script so a
 * typed path cannot slip out either.
 */
public final class SafBrowse {

    /** The granted folder currently being browsed, or null. */
    private static volatile String root;

    /** Clears the root when the stock dialog built for this run is dismissed. */
    public static final DialogInterface.OnDismissListener DISMISS =
            new DialogInterface.OnDismissListener() {
                public void onDismiss(DialogInterface dialog) {
                    leave();
                }
            };

    private SafBrowse() {
    }

    /** Start confining the stock browser to {@code dir}. */
    public static void enter(String dir) {
        root = clean(dir);
    }

    /** Stop confining: the explorer is gone or the dialog left SAF Mode. */
    public static void leave() {
        root = null;
    }

    /**
     * The directory above {@code current}, clamped to the granted folder.
     *
     * <p>With no root this is exactly GameGuardian's stock step: the parent,
     * or {@code /} at the filesystem root. With a root, the folder itself
     * stays put, a directory outside the folder does not move, and a root that
     * has since been deleted returns null so the caller's stock fallback can
     * end the climb instead of looping.
     */
    public static File up(File current) {
        if (current == null) {
            return new File("/");
        }
        String top = root;
        File parent = current.getParentFile();
        if (top == null) {
            return parent == null ? new File("/") : parent;
        }
        String here = clean(current.getAbsolutePath());
        if (here == null) {
            return parent == null ? new File("/") : parent;
        }
        if (here.equals(top)) {
            return new File(top).isDirectory() ? current : null;
        }
        if (parent == null) {
            return current;
        }
        return under(parent.getAbsolutePath(), top) ? parent : current;
    }

    /** Whether {@code path} is inside the folder currently being browsed. */
    public static boolean under(String path) {
        String top = root;
        return top != null && under(path, top);
    }

    /** Whether {@code path} is {@code dir} itself or something inside it. */
    public static boolean under(String path, String dir) {
        String p = clean(path);
        String d = clean(dir);
        if (p == null || d == null) {
            return false;
        }
        if (p.equals(d)) {
            return true;
        }
        return p.startsWith(d.endsWith("/") ? d : d + "/");
    }

    /**
     * Canonical where the filesystem allows it, so {@code ..} segments and
     * symlinks cannot make a path compare as if it were inside the folder.
     */
    private static String clean(String path) {
        if (path == null || path.length() == 0) {
            return null;
        }
        try {
            return new File(path).getCanonicalPath();
        } catch (IOException e) {
            return null;
        } catch (SecurityException e) {
            return null;
        }
    }
}
