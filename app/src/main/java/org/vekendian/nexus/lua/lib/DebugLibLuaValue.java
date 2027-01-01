package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



public class DebugLibLuaValue {

    LuaFunction luaClosure2;

    int intValue;

    private LuaValue[] registers;

    DebugLibLuaValue debugLibLuaValue;

    boolean flag;

    boolean flag2;

    /** Source line of the current instruction, or -1 when unknown. */
    public int getA() {
        if (!this.luaClosure2.isF1()) {
            return -1;
        }
        int[] lineInfo = this.luaClosure2.getThis10().hVar3.intArray2;
        int pc = this.intValue;
        if (lineInfo != null && pc >= 0 && pc < lineInfo.length) {
            return lineInfo[pc];
        }
        return -1;
    }

    /** Name and value of local {@code localIndex}; negative indexes address the varargs. */
    Varargs getVarargs(int localIndex) {
        if (localIndex < 0) {
            if (!this.luaClosure2.isF1()) {
                return LuaValue.LUA_VALUE5;
            }
            int varargIndex = -localIndex;
            Varargs varargs = this.luaClosure2.getThis10().getVarargs62();
            return (varargs == null || varargIndex > varargs.getU()) ? LuaValue.LUA_VALUE5 : LuaValue.getVarargs23(DebugLib.LUA_STRING22, varargs.getLuaValue37(varargIndex));
        }
        LuaString name = getLuaString(localIndex);
        LuaValue[] stack = this.registers;
        if (stack == null || localIndex < 1 || localIndex > stack.length) {
            return LuaValue.LUA_VALUE5;
        }
        LuaValue value = stack[localIndex - 1];
        if (value == null) {
            return LuaValue.LUA_VALUE5;
        }
        if (name == null) {
            name = DebugLib.LUA_STRING21;
        }
        return LuaValue.getVarargs23(name, value);
    }

    LuaString getLuaString(int localIndex) {
        if (this.luaClosure2.isF1()) {
            return this.luaClosure2.getThis10().hVar3.getLuaString(localIndex, this.intValue);
        }
        return null;
    }

    void handleD(int pc, Varargs args, int top) {
        this.intValue = pc;
        if (DebugLib.flag7) {
            LuaStringHelper2.handleXmIRun(this.luaClosure2.getThis10(), pc, this.registers, top, args);
        }
    }

    void runE() {
        this.luaClosure2 = null;
        this.registers = null;
        this.intValue = 0;
        this.flag = false;
        this.flag2 = false;
    }

    void handleLuaClosure(LuaClosure closure, Varargs args, LuaValue[] stack, boolean inHook, boolean isTailCall) {
        this.luaClosure2 = closure;
        this.registers = stack;
        this.intValue = 0;
        this.flag = inHook;
        this.flag2 = isTailCall;
    }

    void handleLuaFunction(LuaFunction function, boolean inHook, boolean isTailCall) {
        this.luaClosure2 = function;
        this.registers = null;
        this.intValue = 0;
        this.flag = inHook;
        this.flag2 = isTailCall;
    }

    Varargs getVarargs2(int localIndex, LuaValue value) {
        if (localIndex >= 0) {
            LuaString name = getLuaString(localIndex);
            LuaValue[] stack = this.registers;
            if (stack != null && localIndex >= 1 && localIndex <= stack.length) {
                int slot = localIndex - 1;
                if (stack[slot] != null) {
                    stack[slot] = value;
                    return name == null ? DebugLib.LUA_STRING21 : name;
                }
            }
            return LuaValue.LUA_VALUE5;
        }
        if (!this.luaClosure2.isF1()) {
            return LuaValue.LUA_VALUE5;
        }
        LuaClosure closure = this.luaClosure2.getThis10();
        int varargIndex = -localIndex;
        Varargs varargs = closure.getVarargs62();
        if (varargs == null || varargIndex > varargs.getU()) {
            return LuaValue.LUA_VALUE5;
        }
        int count = varargs.getU();
        LuaValue[] newVarargs = new LuaValue[count];
        for (int index = 1; index <= count; index++) {
            newVarargs[index - 1] = varargIndex == index ? value : varargs.getLuaValue37(index);
        }
        closure.setVarargs6(LuaValue.getVarargs24(newVarargs));
        return DebugLib.LUA_STRING22;
    }

    public String getI() {
        return this.luaClosure2.isF1() ? this.luaClosure2.getThis10().hVar3.getStartsWith() : "[Java]";
    }

    public String toString() {
        return "CallFrame [f=" + this.luaClosure2 + ", pc=" + this.intValue + ", hookcall=" + this.flag + "]";
    }
}
