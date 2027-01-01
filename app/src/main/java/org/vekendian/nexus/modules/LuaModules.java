package org.vekendian.nexus.modules;

import android.content.Context;
import android.net.Uri;

import org.vekendian.nexus.api.ModuleInfo;
import org.vekendian.nexus.api.NexusExecutor;

import java.io.File;
import java.util.List;

/**
 * The {@code nexus.modules.*} category.
 *
 * <p>Thin on purpose: everything below the ids belongs to {@link NexusExecutor},
 * and the executor is the only thing that may touch the modules. uninstall
 * resolves the argument against the executor's own list first, so a path a
 * script made up cannot reach a file the executor does not own.
 *
 * <p>{@code list} returns tab-separated records rather than ModuleInfo objects:
 * the Lua side is smali, and picking fields out of a value class there would be
 * both longer and easier to get wrong than splitting nine strings.
 */
final class LuaModules {

    private LuaModules() {
    }

    static String[] list(NexusExecutor executor) {
        List<ModuleInfo> modules = executor.modules();
        String[] records = new String[modules.size()];
        for (int i = 0; i < records.length; i++) {
            ModuleInfo s = modules.get(i);
            records[i] = field(s.path()) + '\t' + field(s.name()) + '\t'
                    + field(idOf(s.path())) + '\t' + state(s.state()) + '\t'
                    // Unsigned: a caller stamp such as a dex Adler-32
                    // (0..2^32-1) is stored wrapped in an int, and handing
                    // the signed bits back would never compare equal to
                    // the stamp the caller installed it with.
                    + Long.toString(s.version() & 0xFFFFFFFFL) + '\t'
                    + (s.autostart() ? "true" : "false")
                    + '\t' + type(s.type()) + '\t' + field(s.description())
                    + '\t' + field(s.message());
        }
        return records;
    }

    /** null on success, otherwise the reason for {@code nil, err}. */
    static Object install(Context context, NexusExecutor executor, String path) {
        return install(context, executor, path, null, null, null, null);
    }

    /** Path install with optional custom metadata. */
    static Object install(Context context, NexusExecutor executor, String path,
                          String name, String description, String version,
                          String type) {
        File file = new File(path);
        if (!file.isFile() || !file.canRead()) {
            return "cannot read " + path;
        }
        int v;
        try {
            v = parseVersion(version);
        } catch (NumberFormatException e) {
            return "version must be an integer";
        }
        try {
            String id = executor.add(context, Uri.fromFile(file), name,
                    description, v, type);
            return id == null
                    ? "module could not be imported (expected .lua, .jar or .dex)"
                    : null;
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    /** Direct-binary install: a Lua string holds arbitrary bytes. */
    static Object installBytes(Context context, NexusExecutor executor,
                               byte[] content, String name, String description,
                               String version, String type) {
        if (content == null || content.length == 0) {
            return "empty module content";
        }
        int v;
        try {
            v = parseVersion(version);
        } catch (NumberFormatException e) {
            return "version must be an integer";
        }
        try {
            String id = executor.addBytes(context, content, name, description,
                    v, type);
            return id == null ? "module could not be imported" : null;
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    /**
     * Empty metadata is version 0; anything else must parse, not silently
     * zero. Three spellings are accepted because callers pass a Lua
     * <em>number</em>, not a hand-written integer string: a plain signed
     * decimal, an unsigned 32-bit stamp (a dex checksum such as Eclipse's
     * Adler-32 build stamp, kept wrapped in the int), and whatever
     * {@code tostring()} makes of a Lua number -- Java's double rendering,
     * scientific notation included ("3.413303141E9") with the same unsigned
     * range. A fractional, infinite or out-of-range value is still an
     * error, never a silent zero.
     */
    private static int parseVersion(String version) {
        if (version == null || version.trim().length() == 0) {
            return 0;
        }
        String text = version.trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException notSigned) {
            // fall through to the unsigned and Lua-number forms
        }
        try {
            // Manual unsigned: the JDK's unsigned helpers would drag d8
            // backport classes into the host smali at MIN_API 21, while
            // every accepted value fits a signed long anyway.
            long unsigned = Long.parseLong(text);
            if (unsigned >= 0 && unsigned <= 0xFFFFFFFFL) {
                return (int) unsigned;
            }
        } catch (NumberFormatException notUnsigned) {
            // fall through to the Lua-number form
        }
        double number = Double.parseDouble(text);
        long rounded = Math.round(number);
        if (Double.isNaN(number) || Double.isInfinite(number)
                || number != (double) rounded
                || rounded < Integer.MIN_VALUE || rounded > 0xFFFFFFFFL) {
            throw new NumberFormatException("not an integer version: " + text);
        }
        return (int) rounded;
    }

    // --------------------------------------------------------- import ops ---

    /**
     * The export records of a JAR/DEX module, or an empty array for a
     * Lua module (the import builder falls through to {@code source}).
     * Unknown modules resolve to an error string.
     *
     * <p>{@code id} is the bare module name ("zip"), matched without
     * suffix, not the full path {@code install/uninstall} accept.
     */
    static Object spec(NexusExecutor executor, String id) {
        if (!known(executor, id)) {
            return "no module at " + id;
        }
        try {
            return executor.jarSpec(id);
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    /**
     * The module's classloader, or null when the module is not a jar/dex
     * (or has none yet). The Lua import builder registers it so
     * {@code luajava} can resolve the module's classes -- that is what turns
     * {@code local probe = nexus.modules.import("probe")} into
     * {@code probe.Probe("hello")}.
     *
     * <p>Null is the ordinary answer for a .lua module and for an unknown
     * id: the builder treats both as "no loader" and keeps its spec-then-source
     * order, so this op never needs an error string of its own.
     */
    static Object loader(NexusExecutor executor, String id) {
        if (!known(executor, id)) {
            return null;
        }
        try {
            Object loader = executor.loadLibrary(id);
            // Tag the loader with the thread importing it: a module's Java
            // code adds its own windows directly, so end-of-script teardown
            // sweeps anything created from these classes (JavaGuiCleanup).
            if (loader instanceof ClassLoader) {
                JavaGuiCleanup.registerModuleLoader((ClassLoader) loader);
            }
            return loader;
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    /**
     * One invoke: {@code packed} is
     * {@code method<TAB>pspec<TAB>escaped-args}, produce of the smali
     * JarsFn wrapper. The envelope the engine returns ({@code "r"/"e"},
     * value) is handed straight back to Lua -- the wrapper re-types by its
     * own return code, this side only relays.
     */
    static Object invoke(NexusExecutor executor, String packed) {
        int method = packed.indexOf('\t');
        int spec = method < 0 ? -1 : packed.indexOf('\t', method + 1);
        int args = spec < 0 ? -1 : packed.indexOf('\t', spec + 1);
        if (method < 0 || spec < 0 || args < 0) {
            return "malformed invoke record";
        }
        String id = packed.substring(0, method);
        String name = packed.substring(method + 1, spec);
        String rest = packed.substring(args + 1, packed.length());
        if (!known(executor, id)) {
            return "no module at " + id;
        }
        try {
            return executor.jarInvoke(id, name, rest);
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    /**
     * The source of a Lua module as an envelope: {@code {"r", source}} or
     * {@code {"e", reason}}. Empty when the module is not Lua (the JAR
     * path handled {@code spec}). The import builder loadstrings the value
     * in the caller's own environment.
     */
    static Object source(NexusExecutor executor, String id) {
        if (!known(executor, id)) {
            return "no module at " + id;
        }
        try {
            return executor.luaSource(id);
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    /** True when {@code id} names any registered module (bare or full path). */
    private static boolean known(NexusExecutor executor, String id) {
        if (id == null || id.length() == 0) {
            return false;
        }
        for (ModuleInfo s : executor.modules()) {
            if (id.equals(s.path())) {
                return true;
            }
            String label = s.path();
            int slash = label.lastIndexOf('/');
            if (slash >= 0) {
                label = label.substring(slash + 1);
            }
            int dot = label.lastIndexOf('.');
            if (dot > 0) {
                label = label.substring(0, dot);
            }
            if (id.equals(label)) {
                return true;
            }
        }
        return false;
    }

    /** The registered module whose id is exactly {@code path}, or null. */
    static ModuleInfo find(NexusExecutor executor, String path) {
        for (ModuleInfo s : executor.modules()) {
            if (path.equals(s.path())) {
                return s;
            }
        }
        return null;
    }

    static boolean uninstall(NexusExecutor executor, ModuleInfo module) {
        return executor.remove(module.path());
    }

    static String state(int state) {
        switch (state) {
            case ModuleInfo.STATE_RUNNING:
                return "running";
            case ModuleInfo.STATE_FINISHED:
                return "finished";
            case ModuleInfo.STATE_STOPPED:
                return "stopped";
            case ModuleInfo.STATE_ERROR:
                return "error";
            case ModuleInfo.STATE_IDLE:
            default:
                return "idle";
        }
    }

    /** The module id a script passes to import(): the label without its suffix. */
    private static String idOf(String path) {
        if (path == null) {
            return "";
        }
        int slash = path.lastIndexOf('/');
        String label = slash >= 0 ? path.substring(slash + 1) : path;
        if (label.endsWith(".lua") || label.endsWith(".jar")
                || label.endsWith(".dex")) {
            return label.substring(0, label.length() - 4);
        }
        return label;
    }

    private static String type(ModuleInfo.Type type) {
        return type == null ? "lua" : type.name().toLowerCase();
    }

    /** Tabs and newlines would break the record format. */
    private static String field(String value) {
        if (value == null) {
            return "";
        }
        return value.replace('\t', ' ').replace('\n', ' ');
    }
}