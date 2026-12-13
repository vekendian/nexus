package org.vekendian.nexus.modules;

import android.content.Context;

import org.vekendian.nexus.api.ModuleInfo;
import org.vekendian.nexus.api.NexusExecutor;

import java.io.File;
import java.util.List;

/**
 * The Java half of the {@code nexus.*} Lua namespace.
 *
 * <p>The Lua-facing tables are built in hand-written smali
 * ({@code org.vekendian.nexus.lua.NexusLua}), because only smali can touch the
 * script environment and GameGuardian's internals. Everything the functions
 * actually do lands here, where javac writes the register frames.
 *
 * <p>The namespace is a registry, not a switch: a call arrives as a full
 * operation name ({@code "modules.install"}), the part before the first dot
 * selects the category, and one class per category owns the operations below
 * it. Adding a category is one class and one line here -- the Lua table code
 * and the permission model do not change.
 *
 * <p>Every entry point is static and safe to call from a script thread. The
 * permission gate ({@code NexusLua$Perm}) runs before these: nothing here is
 * reached until a call is allowed, and {@link #ready()} is checked first so a
 * script that runs before Nexus starts gets an error instead of a prompt for an
 * operation that could not run anyway.
 */
public final class LuaBridge {

    static final String ERROR_NOT_RUNNING = "module system is not running";

    /** The principal Nexus Link's runner declares (see luapatch LINK_METHODS). */
    public static final String AGENT_PRINCIPAL = "agent";

    private LuaBridge() {
    }

    // ------------------------------------------------- future categories ---

    /**
     * Dispatch table. One entry per category; the key is the Lua subtable name.
     * Today only "modules" exists, and it is a plain class because Java 8
     * interfaces would still have to be mapped here anyway.
     */
    static Object callCategory(String category, String script, String op, String arg) {
        if ("modules".equals(category)) {
            return callModules(script, op, arg);
        }
        if ("watch".equals(category)) {
            return callWatch(script, op, arg);
        }
        return "unknown function: nexus." + op;
    }

    /**
     * The {@code nexus.watch} category. Specs are one string (the Lua Fn
     * passes a single argument): {@code "<type><len>:<0xaddr|module+0xoff>
     * [;bt=1] [;mode=count|sampled|full]"}, e.g.
     * {@code nexus.watch.set("w4:0x7c00001000;bt=1")}. Returns mirror the
     * modules shapes: null on success (clear), a String[] of tab-separated
     * records (set/list), an array of JSON strings (events), or a String
     * error for {@code nil, err}.
     */
    static Object callWatch(String script, String op, String arg) {
        WatchHost host = WatchHost.get();
        try {
            String fn = op.substring("watch.".length());
            String a = arg == null ? "" : arg.trim();
            if ("set".equals(fn)) {
                WatchHost.Spec spec = parseWatchSpec(a);
                spec = host.start(spec.id);
                if ("running".equals(spec.status)) {
                    return new String[] { watchRecord(spec) };
                }
                return spec.error.length() > 0 ? spec.error
                        : "watch failed: " + spec.status;
            }
            if ("list".equals(fn)) {
                List<WatchHost.Spec> specs = host.list();
                String[] records = new String[specs.size()];
                for (int i = 0; i < specs.size(); i++) {
                    records[i] = watchRecord(specs.get(i));
                }
                return records;
            }
            if ("events".equals(fn)) {
                long id = parseWatchId(a);
                WatchHost.Spec spec = id < 0 ? null : host.find(id);
                if (spec == null) {
                    return "no watch at " + a;
                }
                List<String> events = WatchHost.eventsSince(spec, 0);
                return events.toArray(new String[0]);
            }
            if ("clear".equals(fn)) {
                if (a.length() == 0 || "nil".equals(a)) {
                    for (WatchHost.Spec spec : host.list()) {
                        host.clear(spec.id);
                    }
                    return null;
                }
                long id = parseWatchId(a);
                return id >= 0 && host.clear(id) ? null : "no watch at " + a;
            }
            return "unknown function: nexus." + op;
        } catch (IllegalArgumentException bad) {
            return bad.getMessage();
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    private static long parseWatchId(String text) {
        try {
            return Long.parseLong(text.trim());
        } catch (Throwable t) {
            return -1L;
        }
    }

    private static WatchHost.Spec parseWatchSpec(String specText) {
        String core = specText;
        boolean backtrace = false;
        String mode = "sampled";
        int semi = specText.indexOf(';');
        if (semi >= 0) {
            core = specText.substring(0, semi).trim();
            for (String part : specText.substring(semi + 1).split(";")) {
                String trimmed = part.trim();
                if (trimmed.startsWith("bt=")) {
                    String v = trimmed.substring(3);
                    backtrace = "1".equals(v) || "true".equals(v);
                } else if (trimmed.startsWith("mode=")) {
                    mode = trimmed.substring(5).trim();
                }
            }
        }
        int colon = core.indexOf(':');
        if (colon <= 0) {
            throw new IllegalArgumentException("bad watch spec: " + specText);
        }
        String typePart = core.substring(0, colon).trim();
        String target = core.substring(colon + 1).trim();
        String type = typePart;
        int len = 4;
        if (typePart.length() > 0) {
            char last = typePart.charAt(typePart.length() - 1);
            if (last >= '0' && last <= '9') {
                len = last - '0';
                type = typePart.substring(0, typePart.length() - 1);
            }
        }
        long address = 0;
        String module = "";
        long offset = 0;
        int plus = target.lastIndexOf('+');
        if (plus > 0) {
            module = target.substring(0, plus).trim();
            offset = parseHexLenient(target.substring(plus + 1));
        } else {
            address = parseHexLenient(target);
        }
        return WatchHost.get().create(address, module, offset, type, len,
                backtrace, mode);
    }

    private static long parseHexLenient(String value) {
        if (value == null || value.length() == 0) {
            return 0L;
        }
        String s = value.trim();
        try {
            return Long.parseLong(s.startsWith("0x") || s.startsWith("0X")
                    ? s.substring(2) : s, 16);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static String watchRecord(WatchHost.Spec spec) {
        return spec.id + "\t" + "0x" + Long.toHexString(spec.address) + "\t"
                + cleanField(spec.module) + "\t" + "0x" + Long.toHexString(spec.offset)
                + "\t" + spec.type + "\t" + spec.len + "\t"
                + (spec.backtrace ? "true" : "false") + "\t" + spec.mode + "\t"
                + cleanField(spec.status) + "\t" + spec.hits + "\t" + spec.lost
                + "\t" + cleanField(spec.error);
    }

    private static String cleanField(String value) {
        return value == null ? "" : value.replace("\t", " ").replace("\n", " ");
    }

    static Object callModules(String script, String op, String arg) {
        Context context = NexusHost.app();
        NexusExecutor executor = NexusHost.executor();
        if (context == null || executor == null) {
            return ERROR_NOT_RUNNING;
        }
        try {
            String fn = op.substring("modules.".length());
            if ("list".equals(fn)) {
                return LuaModules.list(executor);
            }
            String path = arg == null ? "" : arg.trim();
            if (path.length() == 0 || "nil".equals(path)) {
                return "missing module path";
            }
            if ("install".equals(fn)) {
                return LuaModules.install(context, executor, path);
            }
            // Import ops match by module id ("zip"), not by full path, and
            // return records/envelopes rather than ModuleInfo objects.
            if ("spec".equals(fn)) {
                return LuaModules.spec(executor, path);
            }
            if ("loader".equals(fn)) {
                // Null for a .lua module: the import builder reads null as
                // "no classloader" rather than as an error.
                return LuaModules.loader(executor, path);
            }
            if ("invoke".equals(fn)) {
                // The packed record is escape-sensitive: trimming it would
                // eat a trailing space inside the last argument.
                return LuaModules.invoke(executor, arg);
            }
            if ("source".equals(fn)) {
                return LuaModules.source(executor, path);
            }
            ModuleInfo target = LuaModules.find(executor, path);
            if (target == null) {
                return "no module at " + path;
            }
            if ("uninstall".equals(fn)) {
                return LuaModules.uninstall(executor, target)
                        ? null : "module could not be removed";
            }
            return "unknown function: nexus." + op;
        } catch (Throwable t) {
            return ModuleLoader.describe(t);
        }
    }

    // ------------------------------------------------------ Lua entry points ---

    /**
     * Path install, with the table's metadata fields. The Lua side passes empty
     * strings for fields it did not get, so null/empty means "no override".
     */
    public static Object installPath(String path, String name, String description,
                                     String version, String type) {
        Context context = NexusHost.app();
        NexusExecutor executor = NexusHost.executor();
        if (context == null || executor == null) {
            return ERROR_NOT_RUNNING;
        }
        return LuaModules.install(context, executor, path, name, description,
                version, type);
    }

    /** Direct-binary install from a Lua string's bytes. */
    public static Object installBytes(byte[] content, String name,
                                      String description, String version,
                                      String type) {
        Context context = NexusHost.app();
        NexusExecutor executor = NexusHost.executor();
        if (context == null || executor == null) {
            return ERROR_NOT_RUNNING;
        }
        return LuaModules.installBytes(context, executor, content, name,
                description, version, type);
    }

    /** True once the executor is loaded; checked before any prompt or dispatch. */
    public static boolean ready() {
        return NexusHost.app() != null && NexusHost.executor() != null;
    }

    /**
     * Runs one {@code nexus.*} call.
     *
     * @return {@code null} on success, a String error to return as
     *         {@code nil, err}, or a String[] of tab-separated records that the
     *         Lua side turns into a table ({@code modules.list}).
     */
    public static Object call(String script, String op, String arg) {
        if (op == null) {
            return "unknown function";
        }
        int dot = op.indexOf('.');
        if (dot <= 0) {
            return "unknown function: nexus." + op;
        }
        return callCategory(op.substring(0, dot), script, op, arg);
    }

    // ---------------------------------------------------------- permission ---

    /** {@link PermRules#ALLOW} when the call needs no prompt, else ASK. */
    public static int policy(String script, String cap) {
        // Nexus Link runs its chunks as the principal "agent". It is not a
        // script, there is no one sitting in front of the device to answer a
        // prompt, and the link's token is already the gate: a prompt here would
        // be an unanswerable dialog that blocks the run. Everything else is
        // asked as usual.
        if (AGENT_PRINCIPAL.equals(script)) {
            return PermRules.ALLOW;
        }
        cap = capOf(cap);
        Context context = NexusHost.app();
        if (context == null) {
            return PermRules.ASK;
        }
        return LuaPerms.allowed(context, script, cap)
                ? PermRules.ALLOW : PermRules.ASK;
    }

    /** "Always allow": remembered for this script and capability. */
    /** All watch.* ops share one capability on the Settings screen. */
    private static String capOf(String cap) {
        return cap != null && cap.startsWith("watch.") ? "watch.use" : cap;
    }

    public static void remember(String script, String cap) {
        cap = capOf(cap);
        Context context = NexusHost.app();
        if (context != null) {
            LuaPerms.remember(context, script, cap);
        }
    }

    /** Capability names for the SETTINGS permissions screen. */
    public static String[] capabilities() {
        return PermRules.CAPABILITIES.clone();
    }

    public static boolean global(String cap) {
        Context context = NexusHost.app();
        return context != null && LuaPerms.global(context, cap);
    }

    public static void setGlobal(String cap, boolean on) {
        Context context = NexusHost.app();
        if (context != null) {
            LuaPerms.setGlobal(context, cap, on);
        }
    }

    /**
     * True when some script has answered for itself on this capability.
     *
     * <p>A stored "Always allow" outranks the global default, so a row that
     * says "Ask" can be wrong about the script the user is thinking of. The
     * row has to say so rather than quietly disagree with the prompt.
     */
    public static boolean scriptOverride(String cap) {
        Context context = NexusHost.app();
        return context != null && LuaPerms.anyScriptOverride(context, cap);
    }

    /** Converts old broad grants before the per-capability dialog reads them. */
    public static void migrateBroadGrants() {
        Context context = NexusHost.app();
        if (context != null) {
            LuaPerms.migrateBroadGrants(context);
        }
    }

    public static void clearRemembered() {
        Context context = NexusHost.app();
        if (context != null) {
            LuaPerms.clearRemembered(context);
        }
    }

    /**
     * The prompt's message, from a pinned string resource ("Allow %1$s to call
     * %2$s?"). The id arrives from smali because this class is compiled before
     * the resource table exists; the script is shown by file name, not path.
     */
    public static String permMessage(int templateId, String script, String op) {
        Context context = NexusHost.app();
        if (context == null) {
            return op;
        }
        String name = new File(script == null ? "" : script).getName();
        if (name.length() == 0) {
            name = script == null ? "" : script;
        }
        return String.format(context.getString(templateId), name, op);
    }
}