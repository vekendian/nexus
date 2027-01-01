package org.vekendian.nexus.script;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.ui.view.RegionList;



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
