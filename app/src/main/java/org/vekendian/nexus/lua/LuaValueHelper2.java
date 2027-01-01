package org.vekendian.nexus.lua;

class LuaValueHelper2 implements LuaValueCallback {

    private final LuaValue luaValue5;

    public LuaValueHelper2(LuaValue metatable) {
        this.luaValue5 = metatable;
    }

    @Override
    public LuaValue getLuaValue5() {
        return this.luaValue5;
    }

    @Override
    public LuaValue getXmGRun(LuaValue value) {
        return value;
    }

    @Override
    public LuaTableLuaValueCallback getXmKRun(LuaValue key, LuaValue value) {
        return LuaTable.getXmZ2(key, value);
    }

    @Override
    public LuaValue getXmORun(LuaValue[] array, int index) {
        return array[index];
    }

    @Override
    public boolean isFlag15() {
        return false;
    }

    @Override
    public boolean isFlag14() {
        return false;
    }
}
