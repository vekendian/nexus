package org.vekendian.nexus.script;

import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.lib.GgLib$saveVariable;



/** Lua {@code gg.saveVariable(variable, filename)}: serializes a Lua value to a file. */
/** Lua {@code gg.saveVariable(variable, filename)}: serializes a Lua value to a file. */
final class Script$saveVariable extends Script$ApiFunction {
    final Script script45;

    Script$saveVariable(Script script) {
        this.script45 = script;
    }

    @Override
    protected int getY2() {
        return 2;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        return new GgLib$saveVariable(this.script45.globals2).invoke(varargs);
    }

    @Override
    String getReplace() {
        return "gg.saveVariable(mixed variable, string filename) -> true || string with error";
    }
}
