package org.vekendian.nexus.lua;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;

import org.vekendian.nexus.R;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;

import org.vekendian.nexus.modules.LuaBridge;
import org.vekendian.nexus.modules.NexusHost;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * The Lua-visible {@code nexus} table.
 *
 * <p>Ported from the v1 patcher's generated smali ({@code NexusLua$*}). The
 * table is built once per script right after GameGuardian registers {@code gg}.
 * The global is bound before any category attaches, so a category that fails
 * to install can shrink the table's contents at worst -- it can never leave
 * {@code nexus} itself nil.
 */
public final class NexusLua {
    public static final String VERSION = "1.2.0";

    private NexusLua() {
    }

    /**
     * Installs the {@code nexus} global into the script environment.
     *
     * @param script the script principal (path) used by the permission gate
     * @param env    the script environment (a Globals held as LuaValue)
     */
    public static void install(String script, LuaValue env) {
        if (env == null) {
            return;
        }
        try {
            // The script API table is already bound as `nexus` by Script (with
            // `gg` mirroring it); augment that table instead of replacing it.
            LuaValue existing = env.getLuaValue29("nexus");
            LuaTable table;
            if (existing instanceof LuaTable) {
                table = (LuaTable) existing;
            } else {
                table = new LuaTable();
                env.handleI2("nexus", table);
            }
            table.handleI2("version", LuaString.getBytes(VERSION));
            try {
                NexusLua.Modules.install(script, table, env);
            } catch (Throwable ignored) {
            }
            try {
                NexusLua.Watch.install(script, table, env);
            } catch (Throwable ignored) {
            }
        } catch (Throwable ignored) {
            // A script must keep running even if the namespace fails to build.
        }
    }

    /**
     * The permission gate for every {@code nexus.*} call that needs a grant.
     * The policy lives in {@link PermRules} via {@link LuaBridge}; this class
     * is the blocking half: build an {@link Ask}, post it to the main thread,
     * park the script thread until the dialog closes or the timeout fires.
     */
    public static final class Perm {
        private Perm() {
        }

        public static boolean check(String script, String cap) {
            int policy = LuaBridge.policy(script, cap);
            if (policy == 1) { // PermRules.ALLOW
                return true;
            }
            CountDownLatch latch = new CountDownLatch(1);
            Ask ask = new Ask(script, cap, latch);
            new Handler(Looper.getMainLooper()).post(ask);
            try {
                latch.await(600000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
            if (ask.allowed()) {
                if (ask.remember()) {
                    LuaBridge.remember(script, cap);
                }
                return true;
            }
            return false;
        }

        /** The "Allow &lt;script&gt; to call &lt;op&gt;?" dialog and its answer. */
        static final class Ask implements Runnable, DialogInterface.OnClickListener,
                DialogInterface.OnDismissListener {
            private final String script;
            private final String op;
            private final CountDownLatch latch;
            private volatile byte decision;
            private volatile boolean remember;

            Ask(String script, String op, CountDownLatch latch) {
                this.script = script;
                this.op = op;
                this.latch = latch;
            }

            boolean allowed() {
                return this.decision == 1;
            }

            boolean remember() {
                return this.remember;
            }

            @Override
            public void run() {
                AlertDialog.Builder builder = NexusHost.dialogBuilder();
                if (builder == null) {
                    this.latch.countDown();
                    return;
                }
                builder.setTitle(R.string.nexus_str_perm_title)
                        .setMessage(LuaBridge.permMessage(
                                R.string.nexus_str_perm_msg, this.script, this.op))
                        .setPositiveButton(R.string.nexus_str_perm_allow_once, this)
                        .setNeutralButton(R.string.nexus_str_perm_always, this)
                        .setNegativeButton(R.string.nexus_str_perm_deny, this);
                AlertDialog dialog = builder.create();
                KeyboardHelper.handleOnDismissListener(dialog, this);
                try {
                    dialog.show();
                } catch (Throwable ignored) {
                    this.latch.countDown();
                }
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == DialogInterface.BUTTON_POSITIVE) {
                    this.decision = 1;
                    this.remember = false;
                } else if (which == DialogInterface.BUTTON_NEUTRAL) {
                    this.decision = 1;
                    this.remember = true;
                } else {
                    this.decision = 2;
                }
                this.latch.countDown();
            }

            @Override
            public void onDismiss(DialogInterface dialog) {
                this.latch.countDown();
            }
        }
    }

    /**
     * The {@code modules} category: {@code nexus.modules.install/uninstall/
     * list} (the module registry is reached through {@link LuaBridge}).
     */
    public static final class Modules {
        private Modules() {
        }

        public static void install(String script, LuaValue nexus, LuaValue env) {
            if (nexus == null) {
                return;
            }
            LuaTable table = new LuaTable();
            table.handleI2("install", new Fn(script, "modules.install"));
            table.handleI2("uninstall", new Fn(script, "modules.uninstall"));
            table.handleI2("list", new Fn(script, "modules.list"));
            try {
                table.handleI2("import", new Import(script, env));
            } catch (Throwable ignored) {
            }
            nexus.handleI2("modules", table);
        }
    }

    /** One {@code nexus.modules.<op>} function carrying its op and script. */
    static final class Fn extends org.vekendian.nexus.lua.lib.VarArgFunction {
        private final String script;
        private final String op;

        Fn(String script, String op) {
            this.script = script;
            this.op = op;
        }

        @Override
        public org.vekendian.nexus.lua.Varargs invoke(org.vekendian.nexus.lua.Varargs args) {
            if (!LuaBridge.ready()) {
                return error("module system is not running");
            }
            if (!Perm.check(this.script, this.op)) {
                return error("permission denied");
            }
            LuaValue arg;
            if (args.getU() > 0) {
                arg = args.getLuaValue36(1, LuaValue.LUA_VALUE5);
            } else {
                arg = LuaString.getBytes("");
            }
            if ("modules.install".equals(this.op)) {
                if (arg instanceof LuaTable) {
                    return tableInstall((LuaTable) arg, null);
                }
                if (args.getU() >= 2) {
                    LuaValue second = args.getLuaValue36(2, LuaValue.LUA_VALUE5);
                    if (second instanceof LuaTable) {
                        return tableInstall((LuaTable) second, arg.getXmB0());
                    }
                }
            }
            Object result = LuaBridge.call(this.script, this.op, arg.getXmB0());
            return result(result);
        }

        private static org.vekendian.nexus.lua.Varargs error(String message) {
            return LuaValue.getVarargs24(new LuaValue[]{
                    LuaValue.LUA_VALUE5, LuaString.getBytes(message)});
        }

        private static org.vekendian.nexus.lua.Varargs result(Object value) {
            if (value == null) {
                return LuaValue.LUA_BOOLEAN;
            }
            if (value instanceof String[]) {
                return records((String[]) value);
            }
            return error(String.valueOf(value));
        }

        private static LuaTable records(String[] rows) {
            LuaTable out = new LuaTable();
            for (int i = 0; i < rows.length; i++) {
                String[] fields = rows[i].split("\t", -1);
                LuaTable record = new LuaTable();
                record.handleI2("path", LuaString.getBytes(field(fields, 0)));
                record.handleI2("name", LuaString.getBytes(field(fields, 1)));
                record.handleI2("id", LuaString.getBytes(field(fields, 2)));
                record.handleI2("state", LuaString.getBytes(field(fields, 3)));
                record.handleI2("version", LuaString.getBytes(field(fields, 4)));
                record.handleI2("autostart", "true".equals(field(fields, 5))
                        ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_VALUE5);
                record.handleI2("type", LuaString.getBytes(field(fields, 6)));
                record.handleI2("description", LuaString.getBytes(field(fields, 7)));
                record.handleI2("message", LuaString.getBytes(field(fields, 8)));
                out.handleXmY1(i + 1, record);
            }
            return out;
        }

        private static String field(String[] fields, int index) {
            return index < fields.length ? fields[index] : "";
        }

        private static String stringField(LuaTable table, String key) {
            LuaValue value = table.getXmU0(LuaString.getBytes(key));
            if (value.isL1()) {
                return null;
            }
            return value.getXmB0();
        }

        private static byte[] contentBytes(LuaTable table) {
            LuaValue value = table.getXmU0(LuaString.getBytes("content"));
            if (!(value instanceof LuaString)) {
                return null;
            }
            LuaString str = (LuaString) value;
            return java.util.Arrays.copyOfRange(str.byteArray3, str.intValue25,
                    str.intValue25 + str.intValue26);
        }

        private static org.vekendian.nexus.lua.Varargs tableInstall(LuaTable table, String explicitPath) {
            byte[] content = contentBytes(table);
            String path = stringField(table, "path");
            if (explicitPath != null) {
                path = explicitPath;
            }
            String name = stringField(table, "name");
            String description = stringField(table, "description");
            String version = stringField(table, "version");
            String type = stringField(table, "type");
            Object value;
            if (content != null) {
                value = LuaBridge.installBytes(content, name, description, version, type);
            } else if (path != null) {
                value = LuaBridge.installPath(path, name, description, version, type);
            } else {
                return error("missing module path");
            }
            return result(value);
        }
    }

    /** The {@code watch} category: set / list / events / clear. */
    public static final class Watch {
        private Watch() {
        }

        public static void install(String script, LuaValue nexus, LuaValue env) {
            if (nexus == null) {
                return;
            }
            LuaTable table = new LuaTable();
            table.handleI2("set", new WatchFn(script, "watch.set"));
            table.handleI2("list", new WatchFn(script, "watch.list"));
            table.handleI2("events", new WatchFn(script, "watch.events"));
            table.handleI2("clear", new WatchFn(script, "watch.clear"));
            nexus.handleI2("watch", table);
        }
    }

    static final class WatchFn extends org.vekendian.nexus.lua.lib.VarArgFunction {
        private final String script;
        private final String op;

        WatchFn(String script, String op) {
            this.script = script;
            this.op = op;
        }

        @Override
        public org.vekendian.nexus.lua.Varargs invoke(org.vekendian.nexus.lua.Varargs args) {
            if (!Perm.check(this.script, this.op)) {
                return error("permission denied");
            }
            LuaValue arg;
            if (args.getU() > 0) {
                arg = args.getLuaValue36(1, LuaValue.LUA_VALUE5);
            } else {
                arg = LuaString.getBytes("");
            }
            Object value = LuaBridge.call(this.script, this.op, arg.getXmB0());
            if ("watch.events".equals(this.op) && value instanceof String[]) {
                return stringArray((String[]) value);
            }
            return result(value);
        }

        private static org.vekendian.nexus.lua.Varargs error(String message) {
            return LuaValue.getVarargs24(new LuaValue[]{
                    LuaValue.LUA_VALUE5, LuaString.getBytes(message)});
        }

        private static org.vekendian.nexus.lua.Varargs result(Object value) {
            if (value == null) {
                return LuaValue.LUA_BOOLEAN;
            }
            if (value instanceof String[]) {
                return records((String[]) value);
            }
            return error(String.valueOf(value));
        }

        private static LuaTable records(String[] rows) {
            LuaTable out = new LuaTable();
            for (int i = 0; i < rows.length; i++) {
                String[] f = rows[i].split("\t", -1);
                LuaTable record = new LuaTable();
                record.handleI2("id", LuaString.getBytes(field(f, 0)));
                record.handleI2("address", LuaString.getBytes(field(f, 1)));
                record.handleI2("module", LuaString.getBytes(field(f, 2)));
                record.handleI2("offset", LuaString.getBytes(field(f, 3)));
                record.handleI2("type", LuaString.getBytes(field(f, 4)));
                record.handleI2("len", LuaString.getBytes(field(f, 5)));
                record.handleI2("backtrace", "true".equals(field(f, 6))
                        ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_VALUE5);
                record.handleI2("mode", LuaString.getBytes(field(f, 7)));
                record.handleI2("status", LuaString.getBytes(field(f, 8)));
                record.handleI2("hits", LuaString.getBytes(field(f, 9)));
                record.handleI2("lost", LuaString.getBytes(field(f, 10)));
                record.handleI2("error", LuaString.getBytes(field(f, 11)));
                out.handleXmY1(i + 1, record);
            }
            return out;
        }

        private static LuaTable stringArray(String[] values) {
            LuaTable out = new LuaTable();
            for (int i = 0; i < values.length; i++) {
                out.handleXmY1(i + 1, LuaString.getBytes(values[i]));
            }
            return out;
        }

        private static String field(String[] fields, int index) {
            return index < fields.length ? fields[index] : "";
        }
    }

    /**
     * The {@code nexus.modules.import(name)} builder for Lua modules: probes
     * {@code modules.source} and loadstrings the code in the caller's own
     * Globals, returning the chunk's value (the module table). JAR/DEX export
     * bridging (Java classes through the LuaJava layer) is still to come.
     */
    static final class Import extends org.vekendian.nexus.lua.lib.VarArgFunction {
        private final String script;
        private final LuaValue env;

        Import(String script, LuaValue env) {
            this.script = script;
            this.env = env;
        }

        @Override
        public org.vekendian.nexus.lua.Varargs invoke(org.vekendian.nexus.lua.Varargs args) {
            if (!LuaBridge.ready()) {
                return error("module system is not running");
            }
            LuaValue arg = args.getLuaValue36(1, LuaValue.LUA_VALUE5);
            String id = arg.getXmB0();
            if (!Perm.check(this.script, "modules.import")) {
                return error("permission denied");
            }
            Object spec = LuaBridge.call(this.script, "modules.spec", id);
            if (spec instanceof String) {
                return error((String) spec);
            }
            if (spec instanceof String[]) {
                String[] recs = (String[]) spec;
                if (recs.length > 0) {
                    LuaTable table = new LuaTable();
                    for (String rec : recs) {
                        String[] fields = rec.split("\t");
                        if (fields.length < 3) {
                            continue;
                        }
                        table.handleI2(fields[0], new ExportedMethod(this.script, id, fields));
                    }
                    registerLoader(id);
                    table.getXmK2(classTable(id));
                    return table;
                }
                if (registerLoader(id)) {
                    return classTable(id);
                }
            }
            Object source = LuaBridge.call(this.script, "modules.source", id);
            if (source == null) {
                return error("nothing importable at " + id);
            }
            if (source instanceof String) {
                return error((String) source);
            }
            if (source instanceof String[]) {
                String[] pair = (String[]) source;
                if (pair.length == 0) {
                    return error("nothing importable at " + id);
                }
                String src;
                if (pair.length == 2 && ("r".equals(pair[0]) || "e".equals(pair[0]))) {
                    if ("e".equals(pair[0])) {
                        return error(pair[1] == null ? "nothing importable at " + id : pair[1]);
                    }
                    src = pair[1];
                } else {
                    src = pair[0];
                }
                if (src == null) {
                    return error("nothing importable at " + id);
                }
                try {
                    org.vekendian.nexus.lua.Globals globals = (org.vekendian.nexus.lua.Globals) this.env;
                    java.io.ByteArrayInputStream in =
                            new java.io.ByteArrayInputStream(src.getBytes("UTF-8"));
                    LuaValue chunk = globals.getLuaValue(in, "nexus.modules.import:" + id, "t", globals);
                    return chunk.call();
                } catch (Throwable t) {
                    return error(t.toString());
                }
            }
            return error("nothing importable at " + id);
        }

        private boolean registerLoader(String id) {
            Object loader = LuaBridge.call(this.script, "modules.loader", id);
            if (loader instanceof ClassLoader) {
                org.vekendian.nexus.lua.JavaBridge.registerDex((ClassLoader) loader);
                return true;
            }
            return false;
        }

        private static org.vekendian.nexus.lua.Varargs error(String message) {
            return LuaValue.getVarargs24(new LuaValue[]{
                    LuaValue.LUA_VALUE5, LuaString.getBytes(message)});
        }
    }

    private static LuaTable classTable(String id) {
        LuaTable table = new LuaTable();
        LuaTable mt = new LuaTable();
        mt.handleI2("__index", new ClassResolver(id));
        table.getXmK2(mt);
        return table;
    }

    /** __index of the import table: resolves a class lazily through the module loader. */
    static final class ClassResolver extends org.vekendian.nexus.lua.lib.VarArgFunction {
        private final String id;

        ClassResolver(String id) {
            this.id = id;
        }

        @Override
        public org.vekendian.nexus.lua.Varargs invoke(org.vekendian.nexus.lua.Varargs args) {
            LuaValue key = args.getLuaValue36(2, LuaValue.LUA_VALUE5);
            if (!key.isN1()) {
                return LuaValue.LUA_VALUE5;
            }
            String name = key.getXmB0();
            Class<?> cls = org.vekendian.nexus.lua.JavaBridge.classForNameInDexes(this.id + "." + name);
            if (cls == null) {
                cls = org.vekendian.nexus.lua.JavaBridge.classForNameInDexes(name);
            }
            if (cls == null) {
                return LuaValue.LUA_VALUE5;
            }
            return org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.coerce(cls);
        }
    }

    /** One exported method of an imported JAR/DEX module. */
    static final class ExportedMethod extends org.vekendian.nexus.lua.lib.VarArgFunction {
        private final String script;
        private final String jar;
        private final String method;
        private final String pspec;
        private final String ret;

        ExportedMethod(String script, String jar, String[] fields) {
            this.script = script;
            this.jar = jar;
            this.method = fields.length >= 3 ? fields[0] : "";
            this.pspec = fields.length >= 3 ? fields[1] : "";
            this.ret = fields.length >= 3 ? fields[2] : "";
        }

        @Override
        public org.vekendian.nexus.lua.Varargs invoke(org.vekendian.nexus.lua.Varargs args) {
            if (!LuaBridge.ready()) {
                return error("module system is not running");
            }
            if (!Perm.check(this.script, "modules.import")) {
                return error("permission denied");
            }
            int n = args.getU();
            StringBuilder packed = new StringBuilder();
            packed.append(this.jar).append('\t').append(this.method).append('\t').append(this.pspec).append('\t');
            for (int i = 1; i <= n; i++) {
                if (i != 1) {
                    packed.append('\t');
                }
                LuaValue arg = args.getLuaValue36(i, LuaValue.LUA_VALUE5);
                if (arg == LuaValue.LUA_VALUE5) {
                    continue;
                }
                packed.append(escape(arg.getXmB0()));
            }
            Object result = LuaBridge.call(this.script, "modules.invoke", packed.toString());
            if (result == null) {
                return LuaValue.LUA_BOOLEAN;
            }
            if (!(result instanceof String[])) {
                return error(String.valueOf(result));
            }
            String[] envelope = (String[]) result;
            if (envelope.length != 2) {
                return error("malformed result from module");
            }
            if ("e".equals(envelope[0])) {
                return error(envelope[1]);
            }
            if (!"r".equals(envelope[0])) {
                return error("malformed result from module");
            }
            String value = envelope[1];
            char type = this.ret.length() > 0 ? this.ret.charAt(0) : 's';
            if (type == 'v') {
                return LuaValue.LUA_BOOLEAN;
            }
            if (type == 'b') {
                return "true".equals(value) ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
            }
            if (type == 'n') {
                try {
                    return org.vekendian.nexus.lua.LuaDouble.getLuaNumber(Double.parseDouble(value));
                } catch (NumberFormatException e) {
                    return error("not a number returned by module: " + e.toString());
                }
            }
            return LuaString.getBytes(value);
        }

        private static String escape(String text) {
            StringBuilder out = new StringBuilder();
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                if (c == '\\') {
                    out.append("\\\\");
                } else if (c == '\t') {
                    out.append("\\t");
                } else if (c == '\n') {
                    out.append("\\n");
                } else {
                    out.append(c);
                }
            }
            return out.toString();
        }

        private static org.vekendian.nexus.lua.Varargs error(String message) {
            return LuaValue.getVarargs24(new LuaValue[]{
                    LuaValue.LUA_VALUE5, LuaString.getBytes(message)});
        }
    }
}
