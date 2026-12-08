package org.vekendian.nexus.link;

import android.content.Context;
import android.content.SharedPreferences;

import java.security.SecureRandom;

/**
 * Link's three keys, in a file of their own.
 *
 * <p>They used to live in {@code nexus_perms}, the file GameGuardian's Lua
 * permission grants use. That file belongs to the host: it is rewritten by
 * GameGuardian's own settings code, and a rewrite is exactly the moment a
 * second feature's keys can disappear. When they did, the token was regenerated
 * on the next read and the port fell back to "let the OS pick", which is the
 * "it changes every restart" the user hit. {@code nexus_link} is touched by
 * nothing but this class.
 *
 * <p>Existing installs are migrated once: a key that is only in the old file is
 * copied over, so upgrading does not rotate the token the user has already put
 * in an MCP config.
 *
 * <p>Nothing here ever rotates a value on its own. The token is created once,
 * when there is no token at all, and the port is written the first time a bind
 * succeeds and then kept forever. {@code newPort()} is the only thing that
 * changes either, and it is a button the user presses.
 */
public final class LinkStore {

    private static final String FILE = "nexus_link";
    private static final String LEGACY_FILE = "nexus_perms";
    private static final String K_ENABLED = "link:enabled";
    private static final String K_PORT = "link:port";
    private static final String K_TOKEN = "link:token";
    private static final String MIGRATED = "link:migrated";

    private LinkStore() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    /**
     * Copy anything the old shared file still owns, once.
     *
     * <p>Only fills gaps: a value already in the new file wins, so a migration
     * can never overwrite a token the user is currently using.
     */
    private static void migrate(Context context) {
        SharedPreferences mine = prefs(context);
        if (mine.getBoolean(MIGRATED, false)) {
            return;
        }
        SharedPreferences old;
        try {
            old = context.getApplicationContext()
                    .getSharedPreferences(LEGACY_FILE, Context.MODE_PRIVATE);
        } catch (Throwable t) {
            return;
        }
        SharedPreferences.Editor edit = mine.edit();
        if (!mine.contains(K_ENABLED) && old.contains(K_ENABLED)) {
            edit.putBoolean(K_ENABLED, old.getBoolean(K_ENABLED, false));
        }
        if (!mine.contains(K_PORT) && old.contains(K_PORT)) {
            edit.putInt(K_PORT, old.getInt(K_PORT, 0));
        }
        if (!mine.contains(K_TOKEN) && old.contains(K_TOKEN)) {
            String carried = old.getString(K_TOKEN, null);
            if (carried != null && carried.length() > 0) {
                edit.putString(K_TOKEN, carried);
            }
        }
        edit.putBoolean(MIGRATED, true).apply();
    }

    public static boolean enabled(Context context) {
        migrate(context);
        return prefs(context).getBoolean(K_ENABLED, false);
    }

    public static void setEnabled(Context context, boolean on) {
        migrate(context);
        prefs(context).edit().putBoolean(K_ENABLED, on).apply();
    }

    public static int port(Context context) {
        migrate(context);
        return prefs(context).getInt(K_PORT, 0);
    }

    public static void setPort(Context context, int port) {
        migrate(context);
        prefs(context).edit().putInt(K_PORT, port).apply();
    }

    public static void clearPort(Context context) {
        migrate(context);
        prefs(context).edit().remove(K_PORT).apply();
    }

    /**
     * The bearer token, created on first read and then never changed.
     *
     * <p>Created on read rather than on enable because the dialog shows it
     * before the server is on. Any non-empty stored value is returned as it is:
     * a value that is not 32 hex characters was put there by something else, and
     * silently replacing it would break a working MCP config to tidy up a
     * detail nobody asked about.
     */
    public static String token(Context context) {
        migrate(context);
        SharedPreferences prefs = prefs(context);
        String token = prefs.getString(K_TOKEN, null);
        if (token != null && token.length() > 0) {
            return token;
        }
        token = random();
        prefs.edit().putString(K_TOKEN, token).apply();
        return token;
    }

    /** Only a deliberate reset rotates the token. */
    public static String rotate(Context context) {
        migrate(context);
        String token = random();
        prefs(context).edit().putString(K_TOKEN, token).apply();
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
