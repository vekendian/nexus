package org.vekendian.nexus.lua;

/** Base for hash-part table entries keyed by an arbitrary Lua value. */
abstract class LuaTableLuaValue11 extends LuaTableLuaValue4 {

    protected final LuaValue luaValue13;

    LuaTableLuaValue11(LuaValue key) {
        luaValue13 = key;
    }

    @Override
    public final int getB(int hashMask) {
        return LuaTable.getXmJ3(luaValue13, hashMask);
    }

    @Override
    public final LuaValue getLuaValue132() {
        return luaValue13;
    }

    @Override
    public final boolean isLuaValue(LuaValue otherKey) {
        return otherKey.isXmT1(luaValue13);
    }
}
