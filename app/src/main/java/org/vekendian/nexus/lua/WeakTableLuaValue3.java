package org.vekendian.nexus.lua;

/** Base hash slot of a weak table: key and/or value may be weakly referenced and vanish on GC. */
public abstract class WeakTableLuaValue3 implements LuaTableLuaValueCallback {

    protected Object object3;

    protected Object luaValue17;

    protected LuaTableLuaValueCallback luaTable$m4;

    protected WeakTableLuaValue3(Object key, Object value, LuaTableLuaValueCallback next) {
        object3 = key;
        luaValue17 = value;
        luaTable$m4 = next;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableM3() {
        return luaTable$m4;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua3(LuaTableLuaValueCallback newEntry) {
        if (luaTable$m4 != null)
            newEntry = luaTable$m4.getLuaTableLua3(newEntry);
        luaTable$m4 = newEntry;
        return (getLuaValue38() == null || getLuaValue39() == null) ? luaTable$m4 : this;
    }

    /** Returns a copy of this slot linked to {@code next}. */
    protected abstract WeakTableLuaValue3 getWeakTableLua(LuaTableLuaValueCallback next);

    @Override
    public LuaTableLuaValueCallback2 getLuaTableLua4(LuaValue key) {
        LuaTableLuaValueCallback2 entry = getThis();
        return entry != null ? entry.getLuaTableLua4(key) : null;
    }

    /** Stores a new value (weakened as needed) and returns this slot. */
    public abstract LuaTableLuaValueCallback getLuaTableLua8(LuaValue value);

    @Override
    public LuaTableLuaValueCallback getLuaTableLua5(LuaTableLuaValueCallback2 target) {
        LuaValue key = getLuaValue38();
        if (key == null)
            return luaTable$m4.getLuaTableLua5(target);
        if (target.isLuaValue(key)) {
            luaValue17 = null;
            return this;
        }
        luaTable$m4 = luaTable$m4.getLuaTableLua5(target);
        return this;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua6(LuaTableLuaValueCallback2 target, LuaValue value) {
        LuaValue key = getLuaValue38();
        if (key != null && target.getLuaTableLua4(key) != null)
            return getLuaTableLua8(value);
        if (key == null)
            return luaTable$m4.getLuaTableLua6(target, value);
        luaTable$m4 = luaTable$m4.getLuaTableLua6(target, value);
        return this;
    }

    /** Returns the key as a strong value, or null if it was collected. */
    public LuaValue getLuaValue38() {
        return (LuaValue) object3;
    }

    @Override
    public LuaTableLuaValueCallback2 getThis() {
        LuaValue key = getLuaValue38();
        LuaValue value = getLuaValue39();
        if (key != null && value != null)
            return new LuaTableLuaValue10(key, value);
        object3 = null;
        luaValue17 = null;
        return null;
    }

    /** Returns the value as a strong value, or null if it was collected. */
    public LuaValue getLuaValue39() {
        return (LuaValue) luaValue17;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua7(LuaTableLuaValueCallback rest) {
        if (getLuaValue38() == null || getLuaValue39() == null)
            return rest;
        return (rest == null && luaTable$m4 == null) ? this : getWeakTableLua(rest);
    }

    @Override
    public int getR(int max) {
        return 0;
    }

    @Override
    public boolean isLuaValue(LuaValue otherKey) {
        LuaTableLuaValueCallback2 entry = getThis();
        return entry != null && entry.isLuaValue(otherKey);
    }
}
