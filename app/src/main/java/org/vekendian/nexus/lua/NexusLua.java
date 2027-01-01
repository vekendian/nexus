package org.vekendian.nexus.lua;

import com.gameguardian.lua.LuaString;
import com.gameguardian.lua.LuaTable;
import com.gameguardian.lua.LuaValue;

/**
 * The Lua-visible {@code nexus} table.
 *
 * <p>Ported from the v1 patcher's generated smali ({@code NexusLua$*}). The
 * table is built once per script right after GameGuardian registers {@code gg}.
 * The global is bound before any category attaches, so a category that fails
 * to install can shrink the table's contents at worst -- it can never leave
 * {@code nexus} itself nil.
 *
 * <p>This file currently provides the table and {@code nexus.version}; the
 * {@code modules}, {@code watch} and permission-gate categories are the next
 * step of the port (see {@code NexusLua$Modules}, {@code NexusLua$Watch} and
 * {@code NexusLua$Perm} in the legacy tree).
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
            LuaTable table = new LuaTable();
            table.handleI2("version", LuaString.getBytes(VERSION));
            env.handleI2("nexus", table);
        } catch (Throwable ignored) {
            // A script must keep running even if the namespace fails to build.
        }
    }
}
