package org.vekendian.nexus.lua.runtime;

import org.vekendian.nexus.lua.LuaString;



/** Upvalue descriptor of a Lua prototype: name, whether it captures a stack slot of the enclosing function, and its index. */
public class UpvalueDescriptor {

    public LuaString luaString2;

    public final boolean flag;

    public final short shortValue;

    public UpvalueDescriptor(LuaString name, boolean inStack, int index) {
        this.luaString2 = name;
        this.flag = inStack;
        this.shortValue = (short) index;
    }

    public String toString() {
        return (flag ? "v" : "u") + shortValue + " \"" + luaString2 + "\"";
    }
}
