package org.vekendian.nexus.script;


import java.io.Writer;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener2;


/** Lua {@code gg.searchAddress(...)} (and {@code gg.refineAddress} via subclass): searches memory by address mask. */
class Script$searchAddress extends Script$BusyApiFunction {
    final Script script46;

    Script$searchAddress(Script script) {
        super(script);
        this.script46 = script;
    }

    @Override
    protected final int getY2() {
        return 7;
    }

    @Override
    public final Varargs getConfigRanges(Varargs varargs) {
        script46.runY3();
        boolean refine = this instanceof Script$refineAddress;
        if (refine && MainService.instance.longValue4 == 0) {
            return LuaValue.LUA_BOOLEAN;
        }
        try {
            boolean started = BusyDialogFailClickListener2.isBusyDialogFail6(
                    script46.getT3(),
                    Script.getD3(varargs.getE(1)),
                    varargs.getA0(2, -1L),
                    Script.getF3(varargs.getY3(3, 127)),
                    Script.getE32(varargs.getY3(4, 536870912)),
                    varargs.getA0(5, 0L),
                    varargs.getA0(6, -1L),
                    false,
                    varargs.getA0(7, 0L));
            return started ? LuaValue.LUA_BOOLEAN : null;
        } catch (NumberFormatException e) {
            return LuaValue.getLuaString11(Script.getV3(e));
        }
    }

    @Override
    protected final boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
        switch (argIndex) {
            case 2:
            case 5:
            case 6:
                if (arg.isXmJ1()) return Script$ApiFunction.isWriter2(writer, arg);
                break;
            case 3:
                if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script46.scriptConsts.scriptConstArray2, arg);
                break;
            case 4:
                if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script46.scriptConsts.scriptConstArray4, arg);
                break;
            default:
                break;
        }
        return super.isRethrow(writer, argIndex, arg);
    }

    @Override
    final String getReplace() {
        String usage = "gg.searchAddress(string text [, long mask = -1 [, int type = gg.TYPE_AUTO [, int sign = gg.SIGN_EQUAL [, long memoryFrom = 0 [, long memoryTo = -1 [, long limit = 0]]]]]]) -> true || string with error";
        return this instanceof Script$refineAddress ? usage.replace("searchAddress", "refineAddress") : usage;
    }
}
