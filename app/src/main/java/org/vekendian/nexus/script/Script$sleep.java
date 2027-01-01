package org.vekendian.nexus.script;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;



/** Lua {@code gg.sleep(milliseconds)}: pauses the script thread. */
final class Script$sleep extends Script$ApiFunction {
    Script$sleep() {
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        int millis = varargs.getD(1);
        if (millis < 0) {
            throw new LuaValueException("milliseconds < 0: " + millis);
        }
        try {
            Thread.sleep(millis);
            return LuaValue.LUA_VALUE5;
        } catch (InterruptedException e) {
            WriteHelper.getS("Interrupted sleep", e);
            throw new LuaValueException(e);
        }
    }

    @Override
    String getReplace() {
        return "gg.sleep(int milliseconds) -> nil";
    }
}
