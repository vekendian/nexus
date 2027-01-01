package org.vekendian.nexus.lua;

class LuaTableLuaValue10 extends LuaTableLuaValue11 {

    private LuaValue luaValue22;

    LuaTableLuaValue10(LuaValue key, LuaValue value) {
        super(key);
        this.luaValue22 = value;
    }

    @Override
    public Varargs getThis2() {
        return this;
    }

    @Override
    public LuaTableLuaValue4 getLuaTableLua(LuaValue value) {
        if (value instanceof LuaBoolean) {
            return new LuaTableLuaValue(this.luaValue13, value.isFlag122());
        }
        if (value instanceof LuaLong) {
            long integer = value.getXmZ22();
            int asInt = (int) integer;
            return ((long) asInt) == integer ? new LuaTableLuaValue7(this.luaValue13, asInt) : new LuaTableLuaValue9(this.luaValue13, integer);
        }
        if (!(value instanceof LuaDouble)) {
            this.luaValue22 = value;
            return this;
        }
        double number = value.getDoubleValue2();
        float asFloat = (float) number;
        return ((double) asFloat) == number ? new LuaTableLuaValue5(this.luaValue13, asFloat) : new LuaTableLuaValue3(this.luaValue13, number);
    }

    @Override
    public LuaValue getLuaValue122() {
        return this.luaValue22;
    }
}
