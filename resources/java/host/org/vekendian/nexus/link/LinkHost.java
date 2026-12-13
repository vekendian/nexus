package org.vekendian.nexus.link;

import android.content.Context;

/**
 * The server singleton, and the only place a bind is attempted.
 *
 * <p>Two entry points come from GameGuardian's lifecycle, spliced into
 * {@code android/ext/r}: {@code open} from the Server row, {@code resume} from
 * {@code onResume}. Resume is what makes the link survive a restart: the
 * preference says on, so the app re-binds the stored port when it comes back
 * instead of waiting for the user to open the dialog again.
 *
 * <p>A failed bind reverts the preference to off and keeps the reason. That is
 * deliberate: the port only changes when the user asks for a new one, so a
 * port that has been taken by something else is a thing to report, not a thing
 * to work around by silently picking another number the agent is not using.
 */
public final class LinkHost {

    private static LinkServer server;
    private static String problem;

    private LinkHost() {
    }

    /** The Server row: show the dialog, which is also where the state is read. */
    public static void open(Context context) {
        if (context == null) {
            return;
        }
        new LinkDialog(context).show();
    }

    /** The Activity row: every agent run, newest first. */
    public static void activity(Context context) {
        if (context == null) {
            return;
        }
        new LinkActivityDialog(context).show();
    }

    /** App resumed: if the link is on and not listening, bind the stored port. */
    public static synchronized void resume(Context context) {
        if (context == null) {
            return;
        }
        Context app = context.getApplicationContext();
        if (app == null) {
            app = context;
        }
        if (LinkStore.enabled(app) && !running()) {
            start(app);
        }
    }

    /** Turn the link on. Returns false and sets {@link #problem()} on failure. */
    public static synchronized boolean enable(Context context) {
        if (running()) {
            return true;
        }
        return start(context);
    }

    public static synchronized void disable(Context context) {
        stop();
        if (context != null) {
            LinkStore.setEnabled(context, false);
        }
    }

    /**
     * Forget the port and re-bind, which is the only way the number changes.
     *
     * <p>Clearing before the restart means a failed rebind leaves "choose on
     * next enable" behind, not a port the listener is not on.
     */
    public static synchronized boolean newPort(Context context) {
        boolean wasOn = running() || (context != null && LinkStore.enabled(context));
        stop();
        if (context != null) {
            LinkStore.clearPort(context);
        }
        return wasOn && start(context);
    }

    /**
     * Rotate the token (the deliberate-reset path LinkStore.rotate exists
     * for) and restart the listener on it when running, so the dialog's
     * Rotate button is a real control instead of dead code.
     */
    public static synchronized String rotateToken(Context context) {
        if (context == null) {
            return "";
        }
        String token = LinkStore.rotate(context);
        if (running()) {
            stop();
            start(context);
        }
        return token;
    }

    /** Pick and remember a fresh port without listening (New port while off). */
    public static synchronized int pickPort(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            java.net.ServerSocket probe = new java.net.ServerSocket(0);
            int port = probe.getLocalPort();
            probe.close();
            LinkStore.setPort(context, port);
            return port;
        } catch (Throwable t) {
            problem = describe(t);
            return 0;
        }
    }

    public static boolean running() {
        LinkServer current = server;
        return current != null && current.running();
    }

    public static String address() {
        LinkServer live = server;
        return live == null ? LinkServer.LOOPBACK : live.address();
    }

    /** The port the next start will ask for; 0 when none has been chosen. */
    public static int rememberedPort(Context context) {
        return LinkStore.port(context);
    }

    public static int port() {
        LinkServer current = server;
        return current == null ? 0 : current.port();
    }

    public static String token(Context context) {
        return context == null ? "" : LinkStore.token(context);
    }

    /** Why the last bind failed, or null. Cleared by the next attempt. */
    public static String problem() {
        return problem;
    }

    private static boolean start(Context context) {
        problem = null;
        if (context == null) {
            problem = "no context";
            return false;
        }
        int wanted = LinkStore.port(context);
        try {
            LinkServer next = new LinkServer(LinkStore.token(context));
            next.start(wanted);
            server = next;
            if (wanted == 0) {
                LinkStore.setPort(context, next.port());
            }
            LinkStore.setEnabled(context, true);
            return true;
        } catch (Throwable t) {
            problem = describe(t);
            server = null;
            // The wish stays on: a port that is busy now (usually the previous
            // process still letting go of it) is free a moment later, and the
            // next resume retries it. Turning the preference off here is what
            // made a restart look like "the link forgot itself".
            return false;
        }
    }

    private static void stop() {
        LinkServer current = server;
        server = null;
        if (current != null) {
            current.stop();
        }
    }

    /** "Address already in use" reads better than BindException alone. */
    private static String describe(Throwable t) {
        String text = t.getMessage();
        if (text == null || text.length() == 0) {
            text = t.getClass().getSimpleName();
        }
        return text;
    }
}
