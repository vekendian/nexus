package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.JavaBridge;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /tmp/luajava/out.dex */
final class BaseLibImport extends VarArgFunction {
    final /* synthetic */ BaseLib a;

    BaseLibImport(BaseLib this$0) {
        this.a = this$0;
    }

    public Varargs invoke(Varargs args) {
        LuaValue luaValue37 = LuaValue.LUA_VALUE5;
        for (int u = args.getU(); u > 0; u--) {
            luaValue37 = args.getLuaValue37(u);
            if (luaValue37.isN1()) {
                luaValue37 = loadClass(luaValue37.getXmB0());
            }
        }
        return luaValue37;
    }

    public LuaValue loadClass(String className) {
        if (className.contains("*")) {
            String strSubstring = className.substring(0, className.length() - 1);
            JavaBridge.mt.getXmU0(LuaValue.getLuaString11("pak")).handleG2(strSubstring, 1);
            return LuaValue.getLuaString11(strSubstring);
        }
        return JavaBridge.ImportExecute(className);
    }
}
