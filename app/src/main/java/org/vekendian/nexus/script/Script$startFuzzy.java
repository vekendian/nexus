package org.vekendian.nexus.script;


import java.io.Writer;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.ui.listener.FuzzySearchAction;


/** Lua {@code gg.startFuzzy(...)}: starts a fuzzy (unknown value) search by snapshotting memory. */
final class Script$startFuzzy extends Script$BusyApiFunction {
    final Script script56;

    Script$startFuzzy(Script script) {
        super(script);
        this.script56 = script;
    }

    @Override
    protected int getY2() {
        return 4;
    }

    @Override
    public Varargs getConfigRanges(Varargs varargs) {
        script56.runY3();
        try {
            boolean started = FuzzySearchAction.startFuzzy(
                    script56.getT3(),
                    Script.getF3(varargs.getY3(1, 127)),
                    varargs.getA0(2, 0L),
                    varargs.getA0(3, -1L),
                    varargs.getA0(4, 0L));
            return started ? LuaValue.LUA_BOOLEAN : null;
        } catch (NumberFormatException e) {
            return LuaValue.getLuaString11(Script.getV3(e));
        }
    }

    @Override
    protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
        if (argIndex == 1) {
            if (arg.isXmH1()) return Script$ApiFunction.isWriter(writer, script56.scriptConsts.scriptConstArray2, arg);
        } else if ((argIndex == 2 || argIndex == 3) && arg.isXmJ1()) {
            return Script$ApiFunction.isWriter2(writer, arg);
        }
        return super.isRethrow(writer, argIndex, arg);
    }

    @Override
    String getReplace() {
        return "gg.startFuzzy([int type = gg.TYPE_AUTO [, long memoryFrom = 0 [, long memoryTo = -1 [, long limit = 0]]]]) -> true || string with error";
    }
}
