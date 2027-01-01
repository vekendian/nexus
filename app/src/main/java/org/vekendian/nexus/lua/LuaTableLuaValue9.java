package org.vekendian.nexus.lua;

/** Table entry whose value is an integer that needs a long, stored unboxed. */
class LuaTableLuaValue9 extends LuaTableLuaValue11 {

    private long value;

    LuaTableLuaValue9(LuaValue key, long value) {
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
        if (!(number instanceof LuaLong)) {
            double asDouble = number.getDoubleValue2();
            float asFloat = (float) asDouble;
            return asFloat == asDouble ? new LuaTableLuaValue5(luaValue13, asFloat) : new LuaTableLuaValue3(luaValue13, asDouble);
        }
        long integer = number.getXmZ22();
        int asInt = (int) integer;
        if (asInt == integer) {
            return new LuaTableLuaValue7(luaValue13, asInt);
        }
        value = integer;
        return this;
    }

    long getLongValue7() {
        return value;
    }

    @Override
    public LuaValue getLuaValue122() {
        return LuaValue.getLuaLong(value);
    }
}
