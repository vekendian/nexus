package org.vekendian.nexus.lua;

/** Table entry whose value is a double exactly representable as a float, stored unboxed. */
class LuaTableLuaValue5 extends LuaTableLuaValue11 {

    private float value;

    LuaTableLuaValue5(LuaValue key, float value) {
        super(key);
        this.value = value;
    }

    @Override
    public LuaTableLuaValue4 getLuaTableLua(LuaValue newValue) {
        if (newValue instanceof LuaBoolean) {
            return new LuaTableLuaValue(luaValue13, newValue.isFlag122());
        }
        LuaValue number = newValue.getThis3();
        if (number.isL1()) {
            return new LuaTableLuaValue10(luaValue13, newValue);
        }
        if (number instanceof LuaLong) {
            long integer = number.getXmZ22();
            int asInt = (int) integer;
            return asInt == integer ? new LuaTableLuaValue7(luaValue13, asInt) : new LuaTableLuaValue9(luaValue13, integer);
        }
        double asDouble = number.getDoubleValue2();
        float asFloat = (float) asDouble;
        if (asFloat != asDouble) {
            return new LuaTableLuaValue3(luaValue13, asDouble);
        }
        value = asFloat;
        return this;
    }

    @Override
    public LuaValue getLuaValue122() {
        return LuaValue.getLuaNumber2(value);
    }
}
