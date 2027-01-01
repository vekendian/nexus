package org.vekendian.nexus.lua;

/** Table entry whose value is a boolean, stored unboxed. */
class LuaTableLuaValue extends LuaTableLuaValue11 {

    private boolean value;

    LuaTableLuaValue(LuaValue key, boolean value) {
        super(key);
        this.value = value;
    }

    @Override
    public LuaTableLuaValue4 getLuaTableLua(LuaValue newValue) {
        if (newValue instanceof LuaBoolean) {
            value = newValue == LuaValue.LUA_BOOLEAN;
            return this;
        }
        if (newValue instanceof LuaLong) {
            long integer = newValue.getXmZ22();
            int asInt = (int) integer;
            return asInt == integer ? new LuaTableLuaValue7(luaValue13, asInt) : new LuaTableLuaValue9(luaValue13, integer);
        }
        if (!(newValue instanceof LuaDouble)) {
            return new LuaTableLuaValue10(luaValue13, newValue);
        }
        double number = newValue.getDoubleValue2();
        float asFloat = (float) number;
        return asFloat == number ? new LuaTableLuaValue5(luaValue13, asFloat) : new LuaTableLuaValue3(luaValue13, number);
    }

    @Override
    public LuaValue getLuaValue122() {
        return LuaValue.getLuaBoolean(value);
    }
}
