package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



/** Base for library functions taking no arguments; any supplied arguments are ignored. */
public abstract class ZeroArgFunction extends LibFunction {
    @Override
    public abstract LuaValue call();

    @Override
    public LuaValue call(LuaValue arg) {
        return call();
    }

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2) {
        return call();
    }

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        return call();
    }

    @Override
    public Varargs invoke(Varargs args) {
        return call();
    }
}
