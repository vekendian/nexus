package com.gameguardian.script;

import com.gameguardian.lua.LuaClosure;



/** API function that needs the calling Lua closure (for source file / line queries). */
public abstract class Script$DebugFunction extends Script$ApiFunction {
    protected LuaClosure luaClosure3 = null;

    public void setLuaClosure3(LuaClosure luaClosure) {
        this.luaClosure3 = luaClosure;
    }
}
