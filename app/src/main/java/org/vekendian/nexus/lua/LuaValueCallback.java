package org.vekendian.nexus.lua;

/** Metatable behaviour seen by a {@link LuaTable}: plain or weak keys/values. */
interface LuaValueCallback {
    /** Returns the metatable itself as a Lua value. */
    LuaValue getLuaValue5();

    /** Wraps a value before it is stored in the array part (weakens it for weak-value tables). */
    LuaValue getXmGRun(LuaValue value);

    /** Creates the hash slot used to store the given key/value pair. */
    LuaTableLuaValueCallback getXmKRun(LuaValue key, LuaValue value);

    /** Reads array element {@code index}, clearing it if its weak referent was collected. */
    LuaValue getXmORun(LuaValue[] array, int index);

    /** Whether table values are weak. */
    boolean isFlag15();

    /** Whether table keys are weak. */
    boolean isFlag14();
}
