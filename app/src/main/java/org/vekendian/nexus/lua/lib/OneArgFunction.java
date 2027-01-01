package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



public abstract class OneArgFunction extends LibFunction {
    @Override
    public final LuaValue call() {
        return call(LuaValue.LUA_VALUE5);
    }

    @Override
    public abstract LuaValue call(LuaValue luaValue);

    @Override
    public final LuaValue call(LuaValue arg1, LuaValue arg2) {
        return call(arg1);
    }

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        return call(arg1);
    }

    @Override
    public Varargs invoke(Varargs args) {
        return call(args.getThis14());
    }
}
