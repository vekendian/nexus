package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper4;



class DebugLibLuaFunction {

    String text;

    String text2;

    String text3;

    String text4;

    int intValue;

    int intValue2;

    int intValue3;
    short shortValue;
    short shortValue2;
    boolean flag;
    boolean flag2;
    String text5;
    DebugLibLuaValue debugLibLuaValue;

    DebugLibLuaFunction() {
    }

    public void handleLuaFunction(LuaFunction function) {
        String shortSource;
        if (function.isF1()) {
            LuaStringHelper4 prototype = function.getThis10().hVar3;
            LuaString source = prototype.luaString2;
            this.text4 = source != null ? source.getIndexOf4() : "=?";
            int lineDefined = prototype.intValue10;
            this.intValue2 = lineDefined;
            this.intValue3 = prototype.intValue11;
            this.text3 = lineDefined == 0 ? "main" : "Lua";
            shortSource = prototype.getStartsWith();
        } else {
            this.text4 = "=[Java]";
            this.intValue2 = -1;
            this.intValue3 = -1;
            this.text3 = "Java";
            shortSource = "[Java]";
        }
        this.text5 = shortSource;
    }

    public String toString() {
        return "DebugInfo [\n\tname=" + this.text + "\n\tnamewhat=" + this.text2 + "\n\twhat=" + this.text3 + "\n\tsource=" + this.text4 + "\n\tcurrentline=" + this.intValue + "\n\tlinedefined=" + this.intValue2 + "\n\tlastlinedefined=" + this.intValue3 + "\n\tnups=" + ((int) this.shortValue) + "\n\tnparams=" + ((int) this.shortValue2) + "\n\tisvararg=" + this.flag + "\n\tistailcall=" + this.flag2 + "\n\tshort_src=" + this.text5 + "\n\tcf=" + this.debugLibLuaValue + "\n]";
    }
}
