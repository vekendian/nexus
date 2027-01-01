package org.vekendian.nexus.lua;

/** Lua boolean value; the two instances are {@code LuaValue.LUA_BOOLEAN} (true) and {@code LUA_BOOLEAN2} (false). */
public final class LuaBoolean extends LuaValue {
    public static LuaValue luaValue6;
    public final boolean flag12;

    LuaBoolean(boolean value) {
        flag12 = value;
    }

    @Override
    public LuaValue getLuaBoolean2() {
        return flag12 ? LuaValue.LUA_BOOLEAN2 : LuaValue.LUA_BOOLEAN;
    }

    @Override
    public int getIntValue13() {
        return 1;
    }

    @Override
    public String getXmD2() {
        return "boolean";
    }

    @Override
    public boolean isE1(boolean defaultValue) {
        return flag12;
    }

    @Override
    public LuaValue getLuaValue62() {
        return luaValue6;
    }

    @Override
    public boolean isE12() {
        return true;
    }

    @Override
    public String getIndexOf4() {
        return flag12 ? "true" : "false";
    }

    @Override
    public boolean isFlag12() {
        return flag12;
    }

    @Override
    public boolean isFlag122() {
        return flag12;
    }
}
