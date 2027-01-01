package org.vekendian.nexus.lua;

/** Table slot that holds a live (strongly reachable) key/value entry. */
interface LuaTableLuaValueCallback2 extends LuaTableLuaValueCallback {
    /** Returns the entry as a (key, value) varargs pair. */
    Varargs getThis2();

    /** Returns the entry key. */
    LuaValue getLuaValue132();

    /** Returns the entry value. */
    LuaValue getLuaValue122();
}
