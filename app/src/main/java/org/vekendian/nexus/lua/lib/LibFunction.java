package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



public abstract class LibFunction extends LuaFunction {
    protected int intValue18;
    protected String text11;

    protected LibFunction() {
    }

    protected void handleLuaValue(LuaValue target, LibFunctionCallback factory, String[] names) {
        handleLuaValue2(target, factory, names, 0);
    }

    protected void handleLuaValue2(LuaValue target, LibFunctionCallback factory, String[] names, int firstOpcode) {
        int count = names.length;
        for (int index = 0; index < count; index++) {
            LibFunction function = factory.getLibFunction();
            function.intValue18 = firstOpcode + index;
            String name = names[index];
            function.text11 = name;
            target.handleI2(name, function);
        }
    }

    @Override
    public LuaValue call() {
        return LuaValue.getLuaValue21(1, "value expected");
    }

    @Override
    public abstract LuaValue call(LuaValue luaValue);

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2) {
        return call(arg1);
    }

    @Override
    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        return call(arg1, arg2);
    }

    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3, LuaValue arg4) {
        return call(arg1, arg2, arg3);
    }

    @Override
    public String getIndexOf4() {
        if (this.text11 == null) {
            return super.getIndexOf4();
        }
        return "function: " + this.text11;
    }

    @Override
    public Varargs invoke(Varargs args) {
        int count = args.getU();
        if (count == 0) {
            return call();
        }
        if (count == 1) {
            return call(args.getThis14());
        }
        if (count != 2) {
            return count != 3 ? call(args.getThis14(), args.getLuaValue37(2), args.getLuaValue37(3), args.getLuaValue37(4)) : call(args.getThis14(), args.getLuaValue37(2), args.getLuaValue37(3));
        }
        return call(args.getThis14(), args.getLuaValue37(2));
    }
}
