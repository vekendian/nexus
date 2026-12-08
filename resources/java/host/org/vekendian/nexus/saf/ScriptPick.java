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
import java.lang.reflect.Method;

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
 * <p>A folder is different in kind. Its {@code main.lua} is a loose source
 * file that loads siblings through {@code gg.getFile()} and {@code io.open},
 * which only works when the script is started from a real path. So folders are
 * handed to GameGuardian's own executor ({@code MainService.x}), the same
 * entry the dialog uses, instead of being inlined as text.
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
        final Context app = act.getApplicationContext();
        final String source;
        try {
            source = read(act.getContentResolver(), uri);
        } catch (Throwable t) {
            toast(app, "Cannot read script: " + message(t), true);
            return;
        }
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
     * <p>Resolves the picked tree to a real directory and runs its
     * {@code main.lua}. A script that loads modules relative to itself needs
     * the path, not the text, so this deliberately goes through GameGuardian's
     * own executor: {@code MainService.x} builds the {@code Script} from a
     * {@code File}, which is what makes {@code gg.getFile()} answer with the
     * script's path.
     */
    public static void folder(Activity act, Uri tree) {
        if (act == null || tree == null) {
            return;
        }
        final Context app = act.getApplicationContext();
        final String path;
        try {
            path = mainScript(tree);
        } catch (Throwable t) {
            toast(app, "Cannot use folder: " + message(t), true);
            return;
        }
        if (path == null) {
            toast(app, "No main.lua (or single .lua) in that folder", true);
            return;
        }
        run(app, path);
    }

    /**
     * The script a folder stands for: {@code main.lua}, or the only .lua file
     * directly inside it. Anything else is ambiguous, so it is refused rather
     * than guessed.
     */
    static String mainScript(Uri tree) throws IOException {
        File dir = directoryOf(tree);
        if (dir == null) {
            throw new IOException("pick a folder on local storage");
        }
        if (!dir.isDirectory()) {
            throw new IOException("not a directory: " + dir.getAbsolutePath());
        }
        File main = new File(dir, "main.lua");
        if (main.isFile()) {
            return main.getAbsolutePath();
        }
        File only = null;
        int count = 0;
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(".lua")) {
                    only = file;
                    count++;
                }
            }
        }
        return count == 1 ? only.getAbsolutePath() : null;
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

    /**
     * Start a script from a real path through GameGuardian's executor.
     *
     * <p>Reflection, not a direct reference: the host code is compiled without
     * GameGuardian's tree. This is the same entry the execute dialog calls,
     * with its optional flags all off.
     */
    private static void run(Context app, String path) {
        try {
            Class<?> service = Class.forName("android.ext.MainService");
            Object instance = service.getField("instance").get(null);
            if (instance == null) {
                toast(app, "GameGuardian service is not running", true);
                return;
            }
            Method x = service.getMethod("x", String.class, int.class, String.class);
            x.invoke(instance, path, 0, "");
            toast(app, "Running " + new File(path).getName(), false);
        } catch (Throwable t) {
            toast(app, "Cannot run script: " + message(t), true);
        }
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
