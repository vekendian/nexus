package org.vekendian.nexus.script;


import java.io.Writer;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.ui.listener.FuzzySearchAction;


/** Lua {@code gg.searchFuzzy(...)}: refines a fuzzy (unknown value) search by change direction. */
final class Script$searchFuzzy extends Script$BusyApiFunction {
    final Script script47;

    Script$searchFuzzy(Script script) {
        super(script);
        this.script47 = script;
    }

    @Override
    protected int getY2() {
        return 6;
    }

    @Override
    public Varargs getConfigRanges(Varargs varargs) {
        script47.runY3();
        try {
            int type;
            int sign;
            // Older scripts passed (difference, type, sign); detect a type in slot 2 and accept both orders.
            if ((varargs.getY3(2, 0) & 127) != 0) {
                type = Script.getF3(varargs.getY3(2, 127));
                sign = varargs.getY3(3, 536870912);
            } else {
                type = Script.getF3(varargs.getY3(3, 127));
                sign = varargs.getY3(2, 536870912);
            }
            boolean started = FuzzySearchAction.refineFuzzy(
                    script47.getT3(),
                    Script.getD3(varargs.getZ3(1, "0")),
                    type,
                    Script.getE32(sign),
                    1,
                    varargs.getA0(4, 0L),
                    varargs.getA0(5, -1L),
                    varargs.getA0(6, 0L));
            return started ? LuaValue.LUA_BOOLEAN : null;
        } catch (NumberFormatException e) {
            return LuaValue.getLuaString11(Script.getV3(e));
        }
    }

    @Override
    protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
        switch (argIndex) {
            case 2:
                if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script47.scriptConsts.scriptConstArray3, arg);
                break;
            case 3:
                if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script47.scriptConsts.scriptConstArray2, arg);
                break;
            case 4:
            case 5:
                if (arg.isXmJ1()) return Script$ApiFunction.isWriter2(writer, arg);
                break;
            default:
                break;
        }
        return super.isRethrow(writer, argIndex, arg);
    }

    @Override
    String getReplace() {
        return "gg.searchFuzzy([string difference = '0' [, int sign = gg.SIGN_FUZZY_EQUAL [, int type = gg.TYPE_AUTO [, long memoryFrom = 0 [, long memoryTo = -1 [, long limit = 0]]]]]]) -> true || string with error";
    }
}
