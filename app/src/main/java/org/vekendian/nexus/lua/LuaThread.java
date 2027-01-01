package org.vekendian.nexus.lua;

/** Lua coroutine value ("thread"). */
public class LuaThread extends LuaValue {
    public static LuaValue luaValue14;
    public static final String[] STRING_ARRAY5 = {"suspended", "suspended", "running", "normal", "dead"};
    public final LuaThreadLuaValueTask luaThreadLuaValueTask;
    public Object object2;
    public final Globals globals10;
    public LuaValue luaValue15;

    public LuaThread(Globals globals) {
        LuaThreadLuaValueTask state = new LuaThreadLuaValueTask(globals, this, null);
        luaThreadLuaValueTask = state;
        state.intValue6 = 2;
        globals10 = globals;
    }

    @Override
    public int getIntValue13() {
        return 8;
    }

    @Override
    public String getXmD2() {
        return "thread";
    }

    @Override
    public LuaThread getThis7() {
        return this;
    }

    @Override
    public LuaValue getLuaValue62() {
        return luaValue14;
    }

    @Override
    public boolean isP1() {
        return true;
    }
}
