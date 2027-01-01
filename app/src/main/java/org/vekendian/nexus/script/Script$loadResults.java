package org.vekendian.nexus.script;


import java.util.ArrayList;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;


final class Script$loadResults extends Script$BusyApiFunction {
    ArrayList arrayList;
    final Script script29;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Script$loadResults(Script script) {
        super(script);
        this.script29 = script;
        this.arrayList = null;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        this.script29.runY3();
        ArrayList results = Script.getArrayList4(varargs);
        MainService.instance.handleN(this.script29.getT3());
        if (results.size() == 0) {
            return LuaValue.LUA_BOOLEAN;
        }
        this.arrayList = results;
        return super.getNumberName(varargs);
    }

    @Override
    public Varargs getConfigRanges(Varargs varargs) {
        try {
            MainService.instance.exitHelper.handleF02(this.script29.getT3(), this.arrayList);
            this.arrayList = null;
            return null;
        } catch (Throwable e) {
            this.arrayList = null;
            throw e;
        }
    }

    @Override
    String getReplace() {
        return "gg.loadResults(table results) -> true || string with error";
    }
}
