package org.vekendian.nexus.lua.runtime;

import org.vekendian.nexus.lua.LuaString;



/** Debug info for a local variable of a Lua prototype: its name and the pc range where it is live. */
public class LocalVariableInfo {

    public LuaString varName;

    public int intValue;

    public int intValue2;

    public LocalVariableInfo(LuaString name, int startPc, int endPc) {
        this.varName = name;
        this.intValue = startPc;
        this.intValue2 = endPc;
    }

    public String toJavaString() {
        return "" + varName + ' ' + intValue + '-' + intValue2;
    }

    public String toString() {
        return toJavaString();
    }
}
