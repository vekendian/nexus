package org.vekendian.nexus.link;

import android.content.Context;
import android.content.SharedPreferences;

import java.security.SecureRandom;

/**
 * Link's three keys, in the preferences file the Lua permissions already use.
 *
 * <p>One file, distinct keys ({@code link:enabled}, {@code link:port},
 * {@code link:token}), so a user who clears the Lua grants by hand does not
 * silently rotate the token, and the two features cannot overwrite each other's
 * storage.
 *
 * <p>The port is stored as 0 until the first bind succeeds: 0 means "let the OS
 * pick", and the assigned number is written back, so a restart keeps the same
 * address without the dialog ever showing a port the listener is not on.
 */
public final class LinkStore {

    private static final String FILE = "nexus_perms";
    private static final String K_ENABLED = "link:enabled";
    private static final String K_PORT = "link:port";
    private static final String K_TOKEN = "link:token";

    private LinkStore() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public static boolean enabled(Context context) {
        return prefs(context).getBoolean(K_ENABLED, false);
    }

    public static void setEnabled(Context context, boolean on) {
        prefs(context).edit().putBoolean(K_ENABLED, on).apply();
    }

    public static int port(Context context) {
        return prefs(context).getInt(K_PORT, 0);
    }

    public static void setPort(Context context, int port) {
        prefs(context).edit().putInt(K_PORT, port).apply();
    }

    public static void clearPort(Context context) {
        prefs(context).edit().remove(K_PORT).apply();
    }

    /**
     * The bearer token, created on first read.
     *
     * <p>Created here rather than when the link is enabled, because the dialog
     * shows the token before the server is on and a token that appears on the
     * first tap is one the user has already had to wait for. 32 hex characters
     * from {@link SecureRandom}, so it is a bearer secret and not a password.
     */
    public static String token(Context context) {
        SharedPreferences prefs = prefs(context);
        String token = prefs.getString(K_TOKEN, null);
        if (token != null && token.length() == 32) {
            return token;
        }
        token = random();
        prefs.edit().putString(K_TOKEN, token).apply();
        return token;
    }

    static String random() {
        byte[] bytes = new byte[16];
        new SecureRandom().nextBytes(bytes);
        StringBuilder out = new StringBuilder(32);
        for (byte b : bytes) {
            out.append(Character.forDigit((b >> 4) & 0xf, 16));
            out.append(Character.forDigit(b & 0xf, 16));
        }
        return out.toString();
    }
}
