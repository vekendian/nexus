package org.vekendian.nexus.saf;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import org.vekendian.nexus.link.LinkBusy;
import org.vekendian.nexus.link.LinkLua;

import java.io.ByteArrayOutputStream;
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
 * <p>Execution goes through {@link LinkLua}, not a second runner. It already
 * refuses to start while the user's own script is alive and it replaces a
 * previous agent run rather than opening a second Lua state; GameGuardian's
 * globals and search tables are process-wide, so two chunks at once corrupt
 * both.
 */
public final class ScriptPick {

    /** A Lua source file larger than this is a mistake, not a script. */
    private static final int MAX_BYTES = 1024 * 1024;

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
                if (out.size() > MAX_BYTES) {
                    throw new IOException("script is larger than 1 MB");
                }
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
