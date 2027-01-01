package org.vekendian.nexus.script;


import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaStringHelper2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;


final class Script$internal2 extends Script$ApiFunction {
    final Script script26;

    Script$internal2(Script script) {
        this.script26 = script;
    }

    @Override
    protected int getY2() {
        return 2;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        LuaClosure closure = varargs.getLuaClosure(1);
        String fileName = varargs.getE(2);
        Varargs result = LuaValue.LUA_BOOLEAN;
        PrintStream savedOut = LuaStringHelper2.printStream3;
        try {
            LuaStringHelper2.printStream3 = new PrintStream(new BufferedOutputStream(new FileOutputStream(fileName), 65536));
            LuaStringHelper2.handleXmARun(closure.hVar3);
            LuaStringHelper2.printStream3.close();
            LuaStringHelper2.handleXmMRun(closure, fileName + ".tail");
        } catch (Throwable e) {
            WriteHelper.getL("Failed dump " + closure + " into '" + fileName + '\'', e);
            result = LuaValue.getLuaString11(Script.getV3(e));
        }
        LuaStringHelper2.printStream3 = savedOut;
        return result;
    }

    @Override
    String getReplace() {
        return "do not use";
    }
}
