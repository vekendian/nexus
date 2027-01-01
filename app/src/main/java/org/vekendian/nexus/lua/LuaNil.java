package org.vekendian.nexus.lua;

/** Lua nil value; also the base of the "none" (no value) singleton. */
public class LuaNil extends LuaValue {
    public static LuaValue luaValue8;

    LuaNil() {
    }

    @Override
    public LuaValue getLuaBoolean2() {
        return LuaValue.LUA_BOOLEAN;
    }

    @Override
    public int getIntValue13() {
        return 0;
    }

    @Override
    public String getXmD2() {
        return "nil";
    }

    @Override
    public boolean isE1(boolean defaultValue) {
        return defaultValue;
    }

    @Override
    public double getXmF1(double defaultValue) {
        return defaultValue;
    }

    @Override
    public LuaFunction getLuaFunction(LuaFunction defaultValue) {
        return defaultValue;
    }

    @Override
    public int getXmH1(int defaultValue) {
        return defaultValue;
    }

    @Override
    public String getXmI1(String defaultValue) {
        return defaultValue;
    }

    @Override
    public long getXmJ1(long defaultValue) {
        return defaultValue;
    }

    @Override
    public LuaString getXmK1(LuaString defaultValue) {
        return defaultValue;
    }

    @Override
    public LuaTable getXmL1(LuaTable defaultValue) {
        return defaultValue;
    }

    @Override
    public LuaValue getLuaValue28(LuaValue defaultValue) {
        return defaultValue;
    }

    @Override
    public LuaValue getLuaValue62() {
        return luaValue8;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof LuaNil;
    }

    @Override
    public String getIndexOf4() {
        return "nil";
    }

    @Override
    public boolean isL1() {
        return true;
    }

    @Override
    public boolean isNaN() {
        return false;
    }

    @Override
    public String toString() {
        return "nil";
    }

    @Override
    public boolean isFlag122() {
        return false;
    }
}
