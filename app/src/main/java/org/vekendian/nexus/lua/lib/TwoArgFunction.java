package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



/** Base for library functions taking two arguments; other arities are padded with nil or truncated. */
public abstract class TwoArgFunction extends LibFunction {
    @Override
    public final LuaValue call() {
        return call(LuaValue.LUA_VALUE5, LuaValue.LUA_VALUE5);
    }

    @Override
    public final LuaValue call(LuaValue arg) {
        return call(arg, LuaValue.LUA_VALUE5);
    }

    @Override
    public abstract LuaValue call(LuaValue arg1, LuaValue arg2);

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        return call(arg1, arg2);
    }

    @Override
    public Varargs invoke(Varargs args) {
        return call(args.getThis14(), args.getLuaValue37(2));
    }
}
