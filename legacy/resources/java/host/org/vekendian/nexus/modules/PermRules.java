package org.vekendian.nexus.modules;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.security.MessageDigest;

/**
 * The permission policy behind the {@code nexus.*} Lua namespace, as pure Java.
 *
 * <p>Kept free of Android imports for the same reason as {@code nexus.Name}: it
 * is the part that decides whether a script may act, and a test can compile and
 * run it against real inputs instead of asserting on source text.
 *
 * <p>The model is deliberately one-sided. A capability is either granted (by a
 * remembered per-script choice, an exact global grant, a group grant like
 * {@code modules.*}, or {@code *}) or it raises the prompt. Denial is never
 * stored, so "why did this stop asking?" always has a visible answer in the
 * SETTINGS tab.
 *
 * <p>Keys live in one preference file:
 * <ul>
 *   <li>{@code g:<capability>} -- global grant from the SETTINGS tab;</li>
 *   <li>{@code s:<sha1(script content)>:<capability>} -- "Always allow" from
 *       the prompt, scoped to one script so one script's answer never speaks
 *       for another. The content is hashed so the same script keeps its grant
 *       when it is renamed or GameGuardian hands it over from another path.</li>
 *   <li>{@code s:<sha1(script path)>:<capability>} -- the same grant under the
 *       script's path, so editing a script does not throw the answer away. A
 *       prompt writes both; either one allows the call.</li>
 * </ul>
 */
final class PermRules {

    static final int ASK = 0;
    static final int ALLOW = 1;

    static final String ALL = "*";
    static final String MODULES_GROUP = "modules.*";

    /** Capabilities the floating Settings screen offers individually. Broad
     *  grants still exist as storage keys, but only for migration: the UI writes
     *  the exact capability so one button cannot silently grant everything. */
    static final String[] CAPABILITIES = {
            "modules.install",
            "modules.uninstall",
            "modules.list",
            "modules.import",
            "watch.use",
    };

    private PermRules() {
    }

    /**
     * Keys that can grant {@code cap} to {@code script}, most specific first.
     * The order is what makes a script's own answer beat a broad global one.
     */
    static String[] candidateKeys(String script, String cap) {
        ArrayList<String> keys = new ArrayList<String>(6);
        for (String key : scriptKeys(script, cap)) {
            add(keys, key);
        }
        add(keys, "g:" + cap);
        int dot = cap == null ? -1 : cap.indexOf('.');
        if (dot > 0) {
            add(keys, "g:" + cap.substring(0, dot) + ".*");
        }
        add(keys, "g:" + ALL);
        return keys.toArray(new String[0]);
    }

    private static void add(ArrayList<String> keys, String key) {
        if (!keys.contains(key)) {
            keys.add(key);
        }
    }

    /** The first key a script's own answer is stored under. */
    static String scriptKey(String script, String cap) {
        return scriptKeys(script, cap)[0];
    }

    /**
     * Every per-script key that grants {@code cap}: the content digest first,
     * then the path digest. A file's content is the script's real identity
     * (rename it, move it, and it is still the same script); the path is kept
     * as a second key so an edit does not silently revoke the answer. A
     * principal that is not a readable file -- Nexus Link's agent, a script
     * passed as a string -- only has the one.
     */
    static String[] scriptKeys(String script, String cap) {
        String path = script == null ? "" : script;
        String content = digestFile(path);
        String name = digest(path);
        if (content != null && !content.equals(name)) {
            return new String[]{
                    "s:" + content + ":" + cap,
                    "s:" + name + ":" + cap,
            };
        }
        return new String[]{"s:" + name + ":" + cap};
    }

    /** Test seam: whether any candidate key in {@code grants} is true. */
    static boolean granted(Map<String, Boolean> grants, String script, String cap) {
        for (String key : candidateKeys(script, cap)) {
            if (Boolean.TRUE.equals(grants.get(key))) {
                return true;
            }
        }
        return false;
    }

    static String digest(String value) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            return hex(md.digest(value.getBytes("UTF-8")));
        } catch (Exception e) {
            return Integer.toHexString(value.hashCode());
        }
    }

    /**
     * SHA-1 of the file at {@code path}, or null when it is not a readable
     * file. Scripts are small; the digest runs once per permission check, not
     * per line.
     */
    private static String digestFile(String path) {
        if (path.length() == 0) {
            return null;
        }
        File file = new File(path);
        if (!file.isFile() || !file.canRead()) {
            return null;
        }
        FileInputStream in = null;
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            in = new FileInputStream(file);
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) > 0) {
                md.update(buffer, 0, read);
            }
            return hex(md.digest());
        } catch (Throwable t) {
            return null;
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Throwable ignored) {
                    // The digest is already computed; a failed close changes
                    // nothing the caller can act on.
                }
            }
        }
    }

    private static String hex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(Character.forDigit((b >> 4) & 0xF, 16));
            sb.append(Character.forDigit(b & 0xF, 16));
        }
        return sb.toString();
    }
}