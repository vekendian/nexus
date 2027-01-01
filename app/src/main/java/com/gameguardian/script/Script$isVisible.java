package com.gameguardian.script;

import com.gameguardian.lua.LuaValue;
import com.gameguardian.lua.Varargs;
import com.gameguardian.service.MainService;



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
