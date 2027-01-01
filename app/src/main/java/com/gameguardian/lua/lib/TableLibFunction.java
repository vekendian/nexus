package com.gameguardian.lua.lib;

import com.gameguardian.lua.LuaValue;



/** Base for {@code table.*} functions that raise "table expected" when called without arguments. */
abstract class TableLibFunction extends LibFunction {
    TableLibFunction() {
    }

    @Override
    public LuaValue call() {
        return LuaValue.getLuaValue21(1, "table expected, got no value");
    }
}
