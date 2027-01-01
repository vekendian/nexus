package org.vekendian.nexus.lua.compiler;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;



class SemInfo {

    LuaValue numberValue;

    LuaString stringValue;

    private SemInfo() {
    }

    SemInfo(LexStateAccessTag accessTag) {
        this();
    }
}
