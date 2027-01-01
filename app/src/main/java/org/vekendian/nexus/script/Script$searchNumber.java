package org.vekendian.nexus.script;


import java.io.Writer;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;


/** Lua {@code gg.searchNumber(...)} (and {@code gg.refineNumber} via subclass): searches memory for a value. */
class Script$searchNumber extends Script$BusyApiFunction {
    final Script script48;

    Script$searchNumber(Script script) {
        super(script);
        this.script48 = script;
    }

    @Override
    protected final int getY2() {
        return 7;
    }

    @Override
    public final Varargs getConfigRanges(Varargs varargs) {
        script48.runY3();
        boolean refine = this instanceof Script$refineNumber;
        if (refine && MainService.instance.longValue4 == 0) {
            return LuaValue.LUA_BOOLEAN;
        }
        try {
            boolean started = BusyDialogFailClickListener.isN(
                    script48.getT3(),
                    Script.getD3(varargs.getE(1)),
                    Script.getF3(varargs.getY3(2, 127)),
                    varargs.isV(3, false),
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
                if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script48.scriptConsts.scriptConstArray2, arg);
                break;
            case 4:
                if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script48.scriptConsts.scriptConstArray4, arg);
                break;
            case 5:
            case 6:
                if (arg.isXmJ1()) return Script$ApiFunction.isWriter2(writer, arg);
                break;
            default:
                break;
        }
        return super.isRethrow(writer, argIndex, arg);
    }

    @Override
    final String getReplace() {
        String usage = "gg.searchNumber(string text [, int type = gg.TYPE_AUTO [, bool encrypted = false [, int sign = gg.SIGN_EQUAL [, long memoryFrom = 0 [, long memoryTo = -1 [, long limit = 0]]]]]]) -> true || string with error";
        return this instanceof Script$refineNumber ? usage.replace("searchNumber", "refineNumber") : usage;
    }
}
