package org.vekendian.nexus.lua;

/** Coroutine state: runs the coroutine body and records its results, error and status. */
public class LuaThreadLuaValueTask implements Runnable {

    public final LuaValue luaValue3;

    Varargs varargs2;

    Varargs varargs3;

    String text;

    public LuaFunction luaFunction2;

    public boolean flag;
    public boolean flag2;
    public boolean flag3;
    public int intValue;
    public int intValue2;
    public int intValue3;
    public int intValue4;
    public int intValue5;
    public int intValue6;

    LuaThreadLuaValueTask(Globals globals, LuaThread thread, LuaValue function) {
        LuaValue none = LuaValue.LUA_VALUE6;
        varargs2 = none;
        varargs3 = none;
        text = null;
        intValue6 = 0;
        luaValue3 = function;
    }

    @Override
    public synchronized void run() {
        try {
            Varargs args = varargs2;
            varargs2 = LuaValue.LUA_VALUE6;
            varargs3 = luaValue3.invoke(args);
        } catch (Throwable error) {
            try {
                text = error.getMessage();
            } catch (Throwable messageError) {
                intValue6 = 4;
                notify();
                throw messageError;
            }
        }
        // 4 = "dead" in LuaThread status names.
        intValue6 = 4;
        notify();
    }
}
