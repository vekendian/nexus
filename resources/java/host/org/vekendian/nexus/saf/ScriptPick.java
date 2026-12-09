package org.vekendian.nexus.saf;

import android.app.Activity;
import android.net.Uri;
import android.provider.DocumentsContract;

import java.io.File;

/**
 * Turns the folder SAF Mode picked into the directory GameGuardian's browser
 * can open.
 *
 * <p>SAF Mode asks Android for a source folder, which hands back a tree URI,
 * not a path. GameGuardian's "..." browser is File-based, so the tree is
 * mapped back to the local directory it stands for: external storage documents
 * carry exactly that ({@code primary:Scripts} is
 * {@code /storage/emulated/0/Scripts}), and the Downloads provider exposes a
 * raw path for the same reason.
 *
 * <p>Nothing is executed here. A provider with no filesystem path (a cloud
 * drive, a virtual document provider) cannot be browsed by a File dialog, so
 * the dialog is told there is no path and "...": stays shut instead of
 * silently opening some unrelated directory.
 */
public final class ScriptPick {

    private static final String EXTERNAL = "com.android.externalstorage.documents";
    private static final String DOWNLOADS = "com.android.providers.downloads.documents";

    private ScriptPick() {
    }

    /** Called by {@code ScriptPicker} while it still holds the result grant. */
    public static void folder(Activity act, Uri tree) {
        if (act == null || tree == null) {
            return;
        }
        String id = treeId(tree);
        if (id == null || id.length() == 0) {
            SafMode.folderFailed("Cannot read the picked folder");
            return;
        }
        SafMode.folderPicked(safPath(tree, id), resolve(tree, id));
    }

    /** A tree's SAF path, the id the tree picker returned. */
    static String treeId(Uri tree) {
        try {
            return DocumentsContract.getTreeDocumentId(tree);
        } catch (Throwable t) {
            return null;
        }
    }

    /**
     * How a SAF location is shown in the dialog. External storage ids already
     * read as paths ({@code primary:Download/x}); other providers get their
     * authority prefixed so the line never looks like a local path.
     */
    static String safPath(Uri uri, String id) {
        if (id == null || id.length() == 0) {
            return uri.toString();
        }
        if (EXTERNAL.equals(uri.getAuthority())) {
            return id;
        }
        return uri.getAuthority() + ":" + id;
    }

    /**
     * The local directory a tree stands for, or null when the provider has no
     * filesystem path or the directory is not readable by this process.
     */
    static String resolve(Uri uri, String id) {
        String dir = rawPath(uri, id);
        if (dir == null) {
            return null;
        }
        File file = new File(dir);
        if (!file.isDirectory() || !file.canRead()) {
            return null;
        }
        return file.getAbsolutePath();
    }

    private static String rawPath(Uri uri, String id) {
        if (id == null || id.length() == 0) {
            return null;
        }
        String authority = uri.getAuthority();
        if (EXTERNAL.equals(authority)) {
            int colon = id.indexOf(':');
            String volume = colon < 0 ? id : id.substring(0, colon);
            String relative = colon < 0 ? "" : id.substring(colon + 1);
            if (volume.length() == 0) {
                return null;
            }
            String base = "primary".equals(volume)
                    ? "/storage/emulated/0" : "/storage/" + volume;
            return relative.length() == 0 ? base : base + "/" + relative;
        }
        if (DOWNLOADS.equals(authority) && id.startsWith("raw:")) {
            return id.substring(4);
        }
        return null;
    }
}
