package org.vekendian.nexus.lua;

/** A slot in a {@link LuaTable} hash bucket chain; slots are immutable-ish and return their replacement. */
interface LuaTableLuaValueCallback {
    /** Returns the next slot in the chain. */
    LuaTableLuaValueCallback getLuaTableM3();

    /** Returns the hash bucket index of this slot for the given mask. */
    int getB(int hashMask);

    /** Appends {@code newEntry} to the chain and returns the new head. */
    LuaTableLuaValueCallback getLuaTableLua3(LuaTableLuaValueCallback newEntry);

    /** Returns the live entry for {@code key}, or null. */
    LuaTableLuaValueCallback2 getLuaTableLua4(LuaValue key);

    /** Removes {@code target} from the chain and returns the new head. */
    LuaTableLuaValueCallback getLuaTableLua5(LuaTableLuaValueCallback2 target);

    /** Stores {@code value} into {@code target} and returns the new head. */
    LuaTableLuaValueCallback getLuaTableLua6(LuaTableLuaValueCallback2 target, LuaValue value);

    /** Returns the live entry held by this slot, or null. */
    LuaTableLuaValueCallback2 getThis();

    /** Re-links this slot in front of {@code rest} (used when rehashing). */
    LuaTableLuaValueCallback getLuaTableLua7(LuaTableLuaValueCallback rest);

    /** Returns the integer key if it fits the array part of size {@code max}, else 0 (or -1 for dead slots). */
    int getR(int max);

    /** Whether this slot's key equals {@code otherKey}. */
    boolean isLuaValue(LuaValue otherKey);
}
