package com.gameguardian.lua;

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

    @Override
    public int getIntValue13() {
        return 7;
    }

    @Override
    public String getXmD2() {
        return "userdata";
    }

    public Varargs A(LuaValue luaValue) {
        return h("table");
    }

    public int C2() {
        return 7;
    }

    public String D2() {
        return "userdata";
    }

    public boolean P0(LuaValue luaValue) {
        LuaValue luaValue62;
        if (Hlp.raweq(luaValue, this)) {
            return true;
        }
        return this.m_metatable != null && Hlp.isuserdata(luaValue) && (luaValue62 = luaValue.getLuaValue62()) != null && Hlp.eqmtcall(this, this.m_metatable, luaValue, luaValue62);
    }

    public boolean T1(LuaValue luaValue) {
        return Hlp.raweq(luaValue, this);
    }

    public LuaValue U0(LuaValue luaValue) {
        return this.m_metatable != null ? LuaValue.getCall3(this, luaValue) : LuaValue.LUA_VALUE5;
    }

    public LuaValue V0() {
        return this.m_metatable;
    }

    public Object checkuserdata() {
        return this.m_instance;
    }

    public Object checkuserdata(Class cls) {
        return cls.isAssignableFrom(this.m_instance.getClass()) ? this.m_instance : h(cls.getName());
    }

    public LuaValue eq(LuaValue luaValue) {
        return P0(luaValue) ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
    }

    public boolean eqmt(LuaValue luaValue) {
        if (this.m_metatable == null || !Hlp.isuserdata(luaValue)) {
            return false;
        }
        return Hlp.eqmtcall(this, this.m_metatable, luaValue, luaValue.getLuaValue62());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LuaUserdata) {
            return this.m_instance.equals(((LuaUserdata) obj).m_instance);
        }
        return false;
    }

    public String g0() {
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

    public LuaValue h(String str) {
        return getLuaValue32(str);
    }

    public int hashCode() {
        return this.m_instance.hashCode();
    }

    public boolean isnil() {
        return this.m_instance == null;
    }

    public boolean isuserdata() {
        return true;
    }

    public boolean isuserdata(Class cls) {
        return cls.isAssignableFrom(this.m_instance.getClass());
    }

    public void j2(LuaValue luaValue, LuaValue luaValue2) {
        if (this.m_metatable == null || !LuaValue.isCall2(this, luaValue, luaValue2)) {
            LuaValue.getLuaValue19("cannot set " + luaValue + " for userdata");
        }
    }

    public LuaValue k2(LuaValue luaValue) {
        this.m_metatable = luaValue;
        return this;
    }

    public LuaValue not() {
        return this.m_instance == null ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
    }

    public Object optuserdata(Class cls, Object obj) {
        if (!cls.isAssignableFrom(this.m_instance.getClass())) {
            h(cls.getName());
        }
        return this.m_instance;
    }

    public Object optuserdata(Object obj) {
        return this.m_instance;
    }

    public boolean raweq(LuaUserdata luaUserdata) {
        return this == luaUserdata || (this.m_metatable == luaUserdata.m_metatable && this.m_instance.equals(luaUserdata.m_instance));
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
