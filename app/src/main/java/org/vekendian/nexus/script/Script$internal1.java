package org.vekendian.nexus.script;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;



final class Script$internal1 extends Script$BusyApiFunction {
    final Script script25;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Script$internal1(Script script) {
        super(script);
        this.script25 = script;
    }

    @Override
    protected int getY2() {
        return 4;
    }

    @Override
    public Varargs getConfigRanges(Varargs varargs) {
        this.script25.runY3();
        try {
            LuaString pattern = varargs.getLuaString13(1);
            int length = pattern.intValue26;
            byte[] bytes = new byte[length];
            pattern.handleArraycopy2(0, bytes, 0, length);
            if (BusyDialogFailClickListener.isBusyDialogFail2(this.script25.getT3(), varargs.getA0(4, 1L) == 2 ? 2 : 1, bytes, varargs.getA0(2, 0L), varargs.getA0(3, -1L), false, varargs.getA0(4, 0L))) {
                return LuaValue.LUA_BOOLEAN;
            }
            return null;
        } catch (NumberFormatException e) {
            return LuaValue.getLuaString11(Script.getV3(e));
        }
    }

    @Override
    String getReplace() {
        return "do not use";
    }
}
