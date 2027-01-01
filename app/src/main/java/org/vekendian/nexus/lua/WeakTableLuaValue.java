package org.vekendian.nexus.lua;

/** Weak-table slot whose key and value are both weakly referenced. */
class WeakTableLuaValue extends WeakTableLuaValue3 {

    /** Hash of the original key, kept so the slot stays in its bucket after the key is collected. */
    private final int keyHash;

    protected WeakTableLuaValue(LuaValue key, LuaValue value, LuaTableLuaValueCallback next) {
        super(WeakTable.getLuaValue41(key), WeakTable.getLuaValue41(value), next);
        keyHash = key.hashCode();
    }

    protected WeakTableLuaValue(WeakTableLuaValue source, LuaTableLuaValueCallback next) {
        super(source.object3, source.luaValue17, next);
        keyHash = source.keyHash;
    }

    @Override
    public int getB(int hashMask) {
        return LuaTable.getXmL3(keyHash, hashMask);
    }

    @Override
    protected WeakTableLuaValue3 getWeakTableLua(LuaTableLuaValueCallback next) {
        return new WeakTableLuaValue(this, next);
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua8(LuaValue value) {
        luaValue17 = WeakTable.getLuaValue41(value);
        return this;
    }

    @Override
    public LuaValue getLuaValue38() {
        return WeakTable.getLuaValue40(object3);
    }

    @Override
    public LuaValue getLuaValue39() {
        return WeakTable.getLuaValue40(luaValue17);
    }
}
