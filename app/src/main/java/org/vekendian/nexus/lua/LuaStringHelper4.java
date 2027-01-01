package org.vekendian.nexus.lua;


import java.io.File;

import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;


/** Lua function prototype: bytecode, constants, nested prototypes, upvalue and debug info. */
public class LuaStringHelper4 {
    private static final UpvalueDescriptor[] NO_UPVALUES = new UpvalueDescriptor[0];
    private static final LuaStringHelper4[] NO_PROTOTYPES = new LuaStringHelper4[0];

    public LuaValue[] luaValueArray;

    public int[] intArray;

    public int[] intArray2;

    public LocalVariableInfo[] luaStringHelperArray;

    public LuaString luaString2;
    public int intValue10;
    public int intValue11;
    public int intValue12;
    public int intValue13;
    public int intValue14;
    int intValue15 = -1;

    public LuaStringHelper4[] luaStringHelper4Array = NO_PROTOTYPES;

    public UpvalueDescriptor[] luaStringHelper2Array = NO_UPVALUES;

    /** Returns the name of the {@code localNumber}-th local variable active at {@code pc}, or null. */
    public LuaString getLuaString(int localNumber, int pc) {
        LocalVariableInfo[] locals = luaStringHelperArray;
        for (int index = 0; index < locals.length; index++) {
            LocalVariableInfo local = locals[index];
            if (local.intValue > pc)
                return null;
            if (pc < local.intValue2 && --localNumber == 0)
                return local.varName;
        }
        return null;
    }

    /** Returns a short human-readable form of the chunk source name. */
    public String getStartsWith() {
        LuaString source = luaString2;
        if (source == null)
            return "null";
        String sourceName = source.getIndexOf4();
        if ((!sourceName.startsWith("/") || !new File(sourceName).exists()) && sourceName.length() > 124)
            sourceName = sourceName.substring(0, 124) + "...";
        if (sourceName.startsWith("@") || sourceName.startsWith("="))
            return sourceName.substring(1);
        return sourceName.startsWith("\u001b") ? "=?" : sourceName;
    }

    public String toString() {
        return "" + luaString2 + ':' + intValue10 + '-' + intValue11;
    }
}
