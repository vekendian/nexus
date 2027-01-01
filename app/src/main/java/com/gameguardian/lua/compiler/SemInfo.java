package com.gameguardian.lua.compiler;

import com.gameguardian.lua.LuaString;
import com.gameguardian.lua.LuaValue;



class SemInfo {

    LuaValue numberValue;

    LuaString stringValue;

    private SemInfo() {
    }

    SemInfo(LexStateAccessTag accessTag) {
        this();
    }
}
