package com.gameguardian.script;

import com.gameguardian.lua.LuaString;
import com.gameguardian.lua.LuaTable;
import com.gameguardian.lua.LuaTable2;
import com.gameguardian.lua.LuaValue;
import com.gameguardian.lua.Varargs;
import com.gameguardian.ui.view.RegionList;



final class Script$getValuesRange extends Script$ApiFunction {
    final Script script23;

    Script$getValuesRange(Script script) {
        this.script23 = script;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        LuaTable values = varargs.getLuaTable9(1);
        LuaTable result = new LuaTable();
        result.handleXmW3(values.getXmD3(), result.getXmF3());
        LuaString addressKey = Script.LUA_STRING_ARRAY[0];
        LuaTable2 iterator = values.getXmS3();
        while (iterator.isC()) {
            LuaValue value = iterator.getLuaValue2();
            long address = !value.isXmO1() ? value.getXmC0() : Script.getLuaTable3(value.getXmH0(), addressKey);
            int arrayIndex = iterator.getA();
            if (arrayIndex == 0) {
                result.handleXmD2(iterator.getLuaValue(), LuaValue.getLuaString11(RegionList.getCharSequence(address).toString()));
            } else {
                result.handleXmY1(arrayIndex, LuaValue.getLuaString11(RegionList.getCharSequence(address).toString()));
            }
        }
        return result;
    }

    @Override
    String getReplace() {
        return "gg.getValuesRange(table values) -> table || string with error";
    }
}
