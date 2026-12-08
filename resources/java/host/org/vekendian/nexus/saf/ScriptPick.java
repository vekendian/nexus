package org.vekendian.nexus.saf;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.widget.Toast;

import org.vekendian.nexus.link.LinkBusy;
import org.vekendian.nexus.link.LinkLua;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/**
 * Reads and runs the Lua document chosen through the Storage Access Framework.
 *
 * <p>The read happens synchronously in {@code onActivityResult}, before the
 * proxy activity finishes, because the read grant is tied to that activity:
 * deferring the read to the runner thread raced {@code finish()} and failed
 * with SecurityException. Once the source is in memory the grant no longer
 * matters, so execution happens on its own thread instead of on the main
 * looper.
 *
 * <p>A single document goes through {@link LinkLua}, not a second runner. It
 * already refuses to start while the user's own script is alive and it
 * replaces a previous agent run rather than opening a second Lua state;
 * GameGuardian's globals and search tables are process-wide, so two chunks at
 * once corrupt both.
 *
 * <p>A folder is different in kind. It is only the place the main script
 * lives: the dialog's own "..." browser picks that script, so this result just
 * resolves the tree to a real directory and shows it under the File row. The
 * script itself is started by the Run button through GameGuardian, which keeps
 * {@code gg.getFile()} and relative loads working.
 */
public final class ScriptPick {

    /** Shared so a second SAF pick supersedes the first instead of doubling. */
    private static final LinkLua LUA = new LinkLua();

    private ScriptPick() {
    }

    /** Called by {@code ScriptPicker} while it still holds the result. */
    public static void picked(Activity act, Uri uri) {
        if (act == null || uri == null) {
            return;
        }
        // A document on local storage has a real path: hand it to the dialog so
        // Run starts it through GameGuardian and gg.getFile() keeps working.
        // Anything else (a cloud provider, a virtual document) has no path and
        // is run straight from its bytes instead.
        String path = documentPath(uri);
        if (path != null && new File(path).isFile()) {
            SafMode.scriptPicked(path);
            return;
        }
        final Context app = act.getApplicationContext();
        final String source;
        try {
            source = read(act.getContentResolver(), uri);
        } catch (Throwable t) {
            toast(app, "Cannot read script: " + message(t), true);
            return;
        }
        SafMode.documentPicked(name(uri));
        new Thread(new Runnable() {
            public void run() {
                try {
                    LUA.run(source);
                    toast(app, "Script finished", false);
                } catch (LinkBusy busy) {
                    toast(app, "Script running: "
                            + (busy.label.length() == 0 ? "unnamed" : busy.label),
                            true);
                } catch (Throwable t) {
                    toast(app, "Script error: " + message(t), true);
                }
            }
        }, "nexus-saf").start();
    }

    /**
     * Called by {@code ScriptPicker} for a folder result.
     *
     * <p>Resolves the picked tree to a real directory and hands it to the
     * dialog, which shows it under the File row. It deliberately does not
     * start anything: the main script is picked separately with the "..."
     * browser, and Run executes that.
     */
    public static void folder(Activity act, Uri tree) {
        if (act == null || tree == null) {
            return;
        }
        Context app = act.getApplicationContext();
        File dir = directoryOf(tree);
        if (dir == null) {
            SafMode.folderFailed("Pick a folder on local storage");
            toast(app, "Pick a folder on local storage", true);
            return;
        }
        if (!dir.isDirectory()) {
            SafMode.folderFailed("Not a directory: " + dir.getAbsolutePath());
            toast(app, "Not a directory: " + dir.getAbsolutePath(), true);
            return;
        }
        SafMode.folderPicked(dir.getAbsolutePath());
    }

    /**
     * Map an {@code ACTION_OPEN_DOCUMENT_TREE} result back to a filesystem
     * path.
     *
     * <p>Only the external-storage provider can be mapped: its document id is
     * {@code volume:relative/path}, and the volume root is either the primary
     * shared storage or {@code /storage/<volume>}. Cloud providers have no
     * local path at all, and a script that needs {@code io.open} cannot use
     * one anyway.
     */
    static File directoryOf(Uri tree) {
        if (!"com.android.externalstorage.documents".equals(tree.getAuthority())) {
            return null;
        }
        String docId;
        try {
            docId = DocumentsContract.getTreeDocumentId(tree);
        } catch (Throwable t) {
            return null;
        }
        return localPath(docId);
    }

    /**
     * The real file behind a picked document, or null when the provider has no
     * local path. Same id shape as a tree ({@code volume:relative/path}), so
     * both go through {@link #localPath}.
     */
    static String documentPath(Uri uri) {
        if (!"com.android.externalstorage.documents".equals(uri.getAuthority())) {
            return null;
        }
        String docId;
        try {
            docId = DocumentsContract.getDocumentId(uri);
        } catch (Throwable t) {
            return null;
        }
        File file = localPath(docId);
        return file == null ? null : file.getAbsolutePath();
    }

    /** A readable label for a document with no local path. */
    static String name(Uri uri) {
        try {
            String id = DocumentsContract.getDocumentId(uri);
            if (id != null && id.length() > 0) {
                int colon = id.indexOf(':');
                return colon >= 0 ? id.substring(colon + 1) : id;
            }
        } catch (Throwable ignored) {
            // fall through to the path segment
        }
        String last = uri.getLastPathSegment();
        return last == null ? "" : last;
    }

    /** {@code primary:Download/x.lua} -> /storage/emulated/0/Download/x.lua. */
    static File localPath(String docId) {
        if (docId == null) {
            return null;
        }
        int colon = docId.indexOf(':');
        if (colon < 0) {
            return null;
        }
        String volume = docId.substring(0, colon);
        String relative = docId.substring(colon + 1);
        String root;
        if ("primary".equalsIgnoreCase(volume)) {
            root = Environment.getExternalStorageDirectory().getAbsolutePath();
        } else if (volume.length() > 0) {
            root = "/storage/" + volume;
        } else {
            return null;
        }
        return relative.length() == 0 ? new File(root) : new File(root, relative);
    }

    private static String read(ContentResolver resolver, Uri uri) throws IOException {
        InputStream in = resolver.openInputStream(uri);
        if (in == null) {
            throw new IOException("no stream for " + uri);
        }
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int n;
            while ((n = in.read(buffer)) != -1) {
                out.write(buffer, 0, n);
            }
            return out.toString("UTF-8");
        } finally {
            try {
                in.close();
            } catch (IOException ignored) {
                // Nothing useful to do; the source is already read or the
                // failure above is the one worth reporting.
            }
        }
    }

    private static String message(Throwable t) {
        String m = t.getMessage();
        return m == null || m.length() == 0 ? t.getClass().getSimpleName() : m;
    }

    private static void toast(final Context app, final String text,
                              final boolean error) {
        if (app == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            public void run() {
                Toast.makeText(app, text, Toast.LENGTH_LONG).show();
            }
        });
    }
}
