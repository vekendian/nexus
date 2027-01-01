package org.vekendian.nexus.script;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;



final class Script$isVisible extends Script$ApiFunction {
    Script$isVisible() {
    }

    @Override
    protected int getY2() {
        return 0;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        return LuaValue.getLuaBoolean(MainService.instance.exitDialog != null);
    }

    @Override
    String getReplace() {
        return "gg.isVisible() -> bool";
    }
}
