package org.vekendian.nexus.lua;

/** A Lua upvalue: a reference to a stack slot that is copied into its own cell when closed. */
public final class LuaValueHelper3 {

    LuaValue[] luaValueArr2;

    int intValue;

    public LuaValueHelper3(LuaValue[] stack, int index) {
        luaValueArr2 = stack;
        intValue = index;
    }

    /** Closes the upvalue: moves the value off the shared stack into a private one-element array. */
    public final void runA() {
        LuaValue[] stack = luaValueArr2;
        int index = intValue;
        luaValueArr2 = new LuaValue[]{stack[index]};
        stack[index] = null;
        intValue = 0;
    }

    public final LuaValue getLuaValue() {
        return luaValueArr2[intValue];
    }

    public final void handleLuaValue(LuaValue value) {
        luaValueArr2[intValue] = value;
    }

    public String toString() {
        return "" + intValue + '/' + luaValueArr2.length + ' ' + luaValueArr2[intValue];
    }
}
