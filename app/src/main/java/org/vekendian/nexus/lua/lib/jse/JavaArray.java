package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaUserdata;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.lib.OneArgFunction;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
class JavaArray extends LuaUserdata {
    static final LuaString E;
    static final LuaTable array_metatable;
    static final LuaValue LENGTH = LuaValue.getLuaString11("length");
    static final LuaValue CLASS = LuaValue.getLuaString11("class");

    private static final class LenFunction extends OneArgFunction {
        public LuaValue call(LuaValue luaValue) {
            return LuaValue.getLuaLong(Array.getLength(((LuaUserdata) luaValue).m_instance));
        }
    }

    static {
        LuaTable luaTable = new LuaTable();
        array_metatable = luaTable;
        luaTable.handleXmD2(LuaValue.LUA_STRING45, new LenFunction());
        E = LuaValue.getLuaString11("__newindex");
    }

    JavaArray(Object obj) {
        super(obj);
        getXmK2(array_metatable);
    }

    @Override // org.vekendian.nexus.lua.LuaUserdata
    public Varargs A(LuaValue luaValue) {
        int length = Array.getLength(this.m_instance);
        int xmY22 = luaValue.isL1() ? 0 : luaValue.getXmY22() + 1;
        return xmY22 >= length ? LuaValue.LUA_VALUE5 : LuaValue.getVarargs24(new LuaValue[]{CoerceJavaToLua.coerce(Integer.valueOf(xmY22)), CoerceJavaToLua.coerce(Array.get(this.m_instance, xmY22))});
    }

    @Override // org.vekendian.nexus.lua.LuaUserdata
    public LuaValue getXmU0(LuaValue luaValue) {
        if (luaValue.equals(LENGTH)) {
            return LuaValue.getLuaLong(Array.getLength(this.m_instance));
        }
        if (luaValue.equals(CLASS)) {
            return CoerceJavaToLua.coerce(this.m_instance.getClass());
        }
        if (!luaValue.isXmJ1()) {
            return super.getXmU0(luaValue);
        }
        int xmY22 = luaValue.getXmY22() - 1;
        return (xmY22 < 0 || xmY22 >= Array.getLength(this.m_instance)) ? LuaValue.LUA_VALUE5 : CoerceJavaToLua.coerce(Array.get(this.m_instance, luaValue.getXmY22() - 1));
    }

    @Override // org.vekendian.nexus.lua.LuaUserdata
    public void handleXmJ2(LuaValue luaValue, LuaValue luaValue2) {
        if (!luaValue.isXmJ1()) {
            super.handleXmJ2(luaValue, luaValue2);
            return;
        }
        int xmY22 = luaValue.getXmY22() - 1;
        if (xmY22 >= 0 && xmY22 < Array.getLength(this.m_instance)) {
            Array.set(this.m_instance, xmY22, CoerceLuaToJava.coerce(luaValue2, this.m_instance.getClass().getComponentType()));
            return;
        }
        if (this.m_metatable != null) {
            if (!this.m_metatable.getXmV1(E).isL1() || LuaValue.isCall2(this, luaValue, luaValue2)) {
                return;
            }
        }
        LuaValue.getLuaValue19("array index out of bounds");
    }
}
