package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



/** Base for library functions taking a variable argument list; fixed-arity calls are routed to {@code invoke}. */
public abstract class VarArgFunction extends LibFunction {
    @Override
    public LuaValue call() {
        return invoke(LuaValue.LUA_VALUE6).getThis14();
    }

    @Override
    public LuaValue call(LuaValue arg) {
        return invoke(arg).getThis14();
    }

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2) {
        return invoke(LuaValue.getVarargs23(arg1, arg2)).getThis14();
    }

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        return invoke(LuaValue.getVarargs22(arg1, arg2, arg3)).getThis14();
    }

    @Override
    public abstract Varargs invoke(Varargs args);
}
