package org.vekendian.nexus.lua;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
public class LuaUserdata extends LuaValue {
    public Object m_instance;
    public LuaValue m_metatable;

    public LuaUserdata(Object obj) {
        this.m_instance = obj;
    }

    public LuaUserdata(Object obj, LuaValue luaValue) {
        this.m_instance = obj;
        this.m_metatable = luaValue;
    }



    public Varargs A(LuaValue luaValue) {
        return badArgument("table");
    }

    public int getIntValue13() {
        return 7;
    }

    public String getXmD2() {
        return "userdata";
    }

    public boolean isXmP0(LuaValue luaValue) {
        LuaValue luaValue62;
        if (JavaBridge.raweq(luaValue, this)) {
            return true;
        }
        return this.m_metatable != null && JavaBridge.isuserdata(luaValue) && (luaValue62 = luaValue.getLuaValue62()) != null && JavaBridge.eqmtcall(this, this.m_metatable, luaValue, luaValue62);
    }

    public boolean isXmT1(LuaValue luaValue) {
        return JavaBridge.raweq(luaValue, this);
    }

    public LuaValue getXmU0(LuaValue luaValue) {
        return this.m_metatable != null ? LuaValue.getCall3(this, luaValue) : LuaValue.LUA_VALUE5;
    }

    public LuaValue getLuaValue62() {
        return this.m_metatable;
    }

    public Object checkuserdata() {
        return this.m_instance;
    }

    public Object checkuserdata(Class cls) {
        return this.m_instance != null && cls.isAssignableFrom(this.m_instance.getClass())
                ? this.m_instance : badArgument(cls.getName());
    }

    public LuaValue eq(LuaValue luaValue) {
        return isXmP0(luaValue) ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
    }

    public boolean eqmt(LuaValue luaValue) {
        if (this.m_metatable == null || !JavaBridge.isuserdata(luaValue)) {
            return false;
        }
        return JavaBridge.eqmtcall(this, this.m_metatable, luaValue, luaValue.getLuaValue62());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LuaUserdata) {
            Object other = ((LuaUserdata) obj).m_instance;
            return this.m_instance == null ? other == null : this.m_instance.equals(other);
        }
        return false;
    }

    public String getIndexOf4() {
        return String.valueOf(this.m_instance);
    }

    public Object getObject(LuaValue luaValue) {
        if (luaValue.isL1()) {
            return null;
        }
        if (luaValue.isM1()) {
            if (luaValue.isXmJ1()) {
                return Integer.valueOf(luaValue.getXmA0());
            }
            return luaValue.isXmH1() ? Long.valueOf(luaValue.getXmC0()) : Double.valueOf(luaValue.getDoubleValue());
        }
        if (luaValue.isE12()) {
            return Boolean.valueOf(luaValue.isFlag12());
        }
        if (luaValue.isXmO1()) {
            return luaValue.getXmH0();
        }
        return luaValue.isN1() ? luaValue.getXmB0() : luaValue;
    }

    public LuaValue badArgument(String str) {
        return getLuaValue32(str);
    }

    public int hashCode() {
        return this.m_instance == null ? 0 : this.m_instance.hashCode();
    }

    public boolean isnil() {
        return this.m_instance == null;
    }

    public boolean isuserdata() {
        return true;
    }

    public boolean isuserdata(Class cls) {
        return this.m_instance != null && cls.isAssignableFrom(this.m_instance.getClass());
    }

    public void handleXmJ2(LuaValue luaValue, LuaValue luaValue2) {
        if (this.m_metatable == null || !LuaValue.isCall2(this, luaValue, luaValue2)) {
            LuaValue.getLuaValue19("cannot set " + luaValue + " for userdata");
        }
    }

    public LuaValue getXmK2(LuaValue luaValue) {
        this.m_metatable = luaValue;
        return this;
    }

    public LuaValue not() {
        return this.m_instance == null ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
    }

    public Object optuserdata(Class cls, Object obj) {
        if (this.m_instance == null || !cls.isAssignableFrom(this.m_instance.getClass())) {
            return obj;
        }
        return this.m_instance;
    }

    public Object optuserdata(Object obj) {
        return this.m_instance;
    }

    public boolean raweq(LuaUserdata luaUserdata) {
        if (this == luaUserdata) {
            return true;
        }
        if (this.m_metatable != luaUserdata.m_metatable) {
            return false;
        }
        Object other = luaUserdata.m_instance;
        return this.m_instance == null ? other == null : this.m_instance.equals(other);
    }

    public boolean toboolean() {
        Object obj = this.m_instance;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof LuaValue) {
            return ((LuaValue) obj).isFlag122();
        }
        return true;
    }

    public Object touserdata() {
        return this.m_instance;
    }

    public Object touserdata(Class cls) {
        return cls.isAssignableFrom(this.m_instance.getClass()) ? this.m_instance : (Object) null;
    }

    public Object userdata() {
        return this.m_instance;
    }
}
