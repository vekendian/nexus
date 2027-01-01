package org.vekendian.nexus.lua;

import java.lang.ref.WeakReference;

/** Tombstone slot left behind after removing an entry, so in-progress iteration can still find its place. */
class LuaTableLuaValue2 implements LuaTableLuaValueCallback {

    /** The removed key, held weakly when the key type is collectable. */
    private final Object keyRef;

    private LuaTableLuaValueCallback next;

    private LuaTableLuaValue2(LuaValue key, LuaTableLuaValueCallback next) {
        keyRef = LuaTable.isXmR3(key) ? new WeakReference(key) : key;
        this.next = next;
    }

    LuaTableLuaValue2(LuaValue key, LuaTableLuaValueCallback next, LuaTableHelper_2 unused) {
        this(key, next);
    }

    private LuaValue getKey() {
        Object key = keyRef;
        if (key instanceof WeakReference)
            key = ((WeakReference) key).get();
        return (LuaValue) key;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableM3() {
        return next;
    }

    @Override
    public int getB(int hashMask) {
        return 0;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua3(LuaTableLuaValueCallback newEntry) {
        return next != null ? next.getLuaTableLua3(newEntry) : newEntry;
    }

    @Override
    public LuaTableLuaValueCallback2 getLuaTableLua4(LuaValue key) {
        return null;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua5(LuaTableLuaValueCallback2 target) {
        if (getKey() == null)
            return next;
        next = next.getLuaTableLua5(target);
        return this;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua6(LuaTableLuaValueCallback2 target, LuaValue value) {
        LuaTableLuaValueCallback newNext = next != null ? next.getLuaTableLua6(target, value) : null;
        if (getKey() == null)
            return newNext;
        next = newNext;
        return this;
    }

    @Override
    public LuaTableLuaValueCallback2 getThis() {
        return null;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua7(LuaTableLuaValueCallback rest) {
        return rest;
    }

    @Override
    public int getR(int max) {
        return -1;
    }

    @Override
    public boolean isLuaValue(LuaValue otherKey) {
        LuaValue key = getKey();
        return key != null && otherKey.isXmT1(key);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("<dead");
        LuaValue key = getKey();
        if (key != null) {
            builder.append(": ");
            builder.append(key.toString());
        }
        builder.append('>');
        if (next != null) {
            builder.append("; ");
            builder.append(next.toString());
        }
        return builder.toString();
    }

    /** Marker type used only to give {@link LuaTableLuaValue2}'s package-visible constructor a distinct signature. */
    static abstract class LuaTableHelper_2 {
    }

}
