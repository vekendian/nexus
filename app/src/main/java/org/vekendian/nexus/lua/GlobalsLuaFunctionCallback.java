package org.vekendian.nexus.lua;

/** Turns a loaded function prototype into a callable Lua function bound to an environment. */
public interface GlobalsLuaFunctionCallback {
    LuaFunction load(LuaStringHelper4 prototype, String chunkName, LuaValue environment);
}
