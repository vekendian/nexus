package org.vekendian.nexus.lua;

/** Lua float (double) number value, with the Lua division/modulo/bitwise semantics for floats. */
public class LuaDouble extends LuaNumber {
    public static final LuaDouble LUA_DOUBLE = new LuaDouble(Double.NaN);
    public static final LuaDouble LUA_DOUBLE2 = new LuaDouble(Double.POSITIVE_INFINITY);
    public static final LuaDouble LUA_DOUBLE3 = new LuaDouble(Double.NEGATIVE_INFINITY);
    final double doubleValue;

    private LuaDouble(double value) {
        doubleValue = value;
    }

    public static LuaNumber getLuaNumber(double value) {
        return new LuaDouble(value);
    }

    public static LuaValue getLuaValue14(double dividend, double divisor) {
        if (divisor != 0.0d) {
            return getLuaNumber(dividend / divisor);
        }
        if (dividend > 0.0d) {
            return LUA_DOUBLE2;
        }
        return dividend == 0.0d ? LUA_DOUBLE : LUA_DOUBLE3;
    }

    public static LuaValue getFloor(double dividend, double divisor) {
        if (divisor != 0.0d) {
            return getLuaNumber(Math.floor(dividend / divisor));
        }
        if (dividend > 0.0d) {
            return LUA_DOUBLE2;
        }
        return dividend == 0.0d ? LUA_DOUBLE : LUA_DOUBLE3;
    }

    public static LuaValue getFloor2(double dividend, double divisor) {
        if (divisor == 0.0d || dividend == Double.POSITIVE_INFINITY || dividend == Double.NEGATIVE_INFINITY) {
            return LUA_DOUBLE;
        }
        if (divisor == Double.POSITIVE_INFINITY) {
            return dividend < 0.0d ? LUA_DOUBLE2 : getLuaNumber(dividend);
        }
        if (divisor == Double.NEGATIVE_INFINITY) {
            return dividend > 0.0d ? LUA_DOUBLE3 : getLuaNumber(dividend);
        }
        return getLuaNumber(dividend - (divisor * Math.floor(dividend / divisor)));
    }

    /**
     * Returns true when {@code rhs} is not a number (the metamethod path must be used), false when both
     * operands have an integer representation, and throws when either number has none.
     */
    private boolean needsBitwiseMetamethod(String operatorSymbol, LuaValue rhs) {
        if (!rhs.isM1()) {
            return true;
        }
        if (!isXmK1()) {
            throw new LuaValueException("number '" + getIndexOf4() + "' has no integer representation (for bitwise operation '" + getIndexOf4() + " " + operatorSymbol + " " + rhs.getIndexOf4() + "')");
        }
        if (rhs.isXmK1()) {
            return false;
        }
        throw new LuaValueException("number '" + rhs.getIndexOf4() + "' has no integer representation (for bitwise operation '" + getIndexOf4() + " " + operatorSymbol + " " + rhs.getIndexOf4() + "')");
    }

    @Override
    public int getXmA0() {
        double value = doubleValue;
        int truncated = (int) value;
        if (truncated == value) {
            return truncated;
        }
        throw new LuaValueException("number '" + getIndexOf4() + "' has no integer representation");
    }

    @Override
    public LuaValue getCall6() {
        return getLuaNumber(-doubleValue);
    }

    @Override
    public String getXmB0() {
        return getIndexOf4();
    }

    @Override
    public LuaValue getThis4() {
        return LuaString.getBytes(getIndexOf4());
    }

    @Override
    public long getXmC0() {
        double value = doubleValue;
        long truncated = (long) value;
        if (truncated == value) {
            return truncated;
        }
        throw new LuaValueException("number '" + getIndexOf4() + "' has no integer representation");
    }

    @Override
    public double getXmF1(double defaultValue) {
        return doubleValue;
    }

    @Override
    public LuaString getThis6() {
        return LuaString.getBytes(getIndexOf4());
    }

    @Override
    public int getXmH1(int defaultValue) {
        return (int) doubleValue;
    }

    @Override
    public String getXmI1(String defaultValue) {
        return getIndexOf4();
    }

    @Override
    public long getXmJ1(long defaultValue) {
        return (long) doubleValue;
    }

    @Override
    public LuaString getXmK1(LuaString defaultValue) {
        return LuaString.getBytes(getIndexOf4());
    }

    @Override
    public LuaValue getXmO0(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmO0(rhs) : getLuaValue14(doubleValue, rhs.getDoubleValue2());
    }

    @Override
    public boolean isXmP0(LuaValue rhs) {
        if (rhs.isM1()) {
            return doubleValue == rhs.getDoubleValue2();
        }
        return super.isXmP0(rhs);
    }

    @Override
    public LuaValue getXmQ1(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmQ1(rhs) : getLuaNumber(Math.pow(doubleValue, rhs.getDoubleValue2()));
    }

    @Override
    public boolean isXmT1(LuaValue rhs) {
        return rhs.isM1() && doubleValue == rhs.getDoubleValue2();
    }

    @Override
    public boolean isXmX0(LuaValue rhs) {
        if (rhs instanceof LuaNumber) {
            return doubleValue > rhs.getDoubleValue2();
        }
        return super.isXmX0(rhs);
    }

    @Override
    public boolean isXmY0(LuaValue rhs) {
        if (rhs instanceof LuaNumber) {
            return doubleValue >= rhs.getDoubleValue2();
        }
        return super.isXmY0(rhs);
    }

    @Override
    public LuaValue getXmZ0(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmZ0(rhs) : getFloor(doubleValue, rhs.getDoubleValue2());
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof LuaDouble) && Double.doubleToRawLongBits(((LuaDouble) obj).doubleValue) == Double.doubleToRawLongBits(doubleValue);
    }

    @Override
    public String getIndexOf4() {
        double value = doubleValue;
        if (value == 0.0d) {
            return (Double.doubleToLongBits(value) >> 63) == 0 ? "0.0" : "-0.0";
        }
        if (Double.isNaN(value)) {
            return "nan";
        }
        if (Double.isInfinite(value)) {
            return value < 0.0d ? "-inf" : "inf";
        }
        long truncated = (long) value;
        String formatted = truncated == value ? Long.toString(truncated) : Double.toString(value);
        if (formatted.indexOf('.') != -1 || formatted.indexOf('e') != -1 || formatted.indexOf('E') != -1) {
            return formatted;
        }
        return formatted + ".0";
    }

    public int hashCode() {
        double value = doubleValue;
        int truncated = (int) value;
        long bits = truncated == value ? truncated : Double.doubleToRawLongBits(value);
        return (int) (bits ^ (bits >>> 32));
    }

    @Override
    public boolean isXmI1() {
        double value = doubleValue;
        return ((int) value) == value;
    }

    @Override
    public LuaValue getXmJ0(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmJ0(rhs) : getLuaNumber(doubleValue + rhs.getDoubleValue2());
    }

    @Override
    public boolean isXmK1() {
        double value = doubleValue;
        return -9.007199254740992E15d <= value && value <= 9.007199254740992E15d && ((long) value) == value;
    }

    @Override
    public LuaValue getXmM2(LuaValue rhs) {
        return needsBitwiseMetamethod("<<", rhs) ? super.getXmM2(rhs) : LuaLong.getXmX2(getXmZ22(), rhs.getXmZ22());
    }

    @Override
    public LuaValue getXmN2(LuaValue rhs) {
        return needsBitwiseMetamethod(">>", rhs) ? super.getXmN2(rhs) : LuaLong.getXmY2(getXmZ22(), rhs.getXmZ22());
    }

    @Override
    public LuaValue getXmO02(LuaValue rhs) {
        return needsBitwiseMetamethod("&", rhs) ? super.getXmO02(rhs) : LuaValue.getLuaLong(getXmZ22() & rhs.getXmZ22());
    }

    @Override
    public LuaValue getCall9() {
        return !isXmK1() ? super.getCall9() : LuaValue.getLuaLong(~getXmZ22());
    }

    /** Despite the name: whether this value may be used as a table key (false for NaN). */
    @Override
    public boolean isNaN() {
        return !Double.isNaN(doubleValue);
    }

    @Override
    public LuaString getThis9() {
        return LuaString.getBytes(getIndexOf4());
    }

    @Override
    public LuaValue getXmR0(LuaValue rhs) {
        return needsBitwiseMetamethod("|", rhs) ? super.getXmR0(rhs) : LuaValue.getLuaLong(getXmZ22() | rhs.getXmZ22());
    }

    @Override
    public LuaValue getXmR2(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmR2(rhs) : getLuaNumber(doubleValue - rhs.getDoubleValue2());
    }

    @Override
    public LuaValue getXmT0(LuaValue rhs) {
        return needsBitwiseMetamethod("~", rhs) ? super.getXmT0(rhs) : LuaValue.getLuaLong(getXmZ22() ^ rhs.getXmZ22());
    }

    @Override
    public boolean isXmU1(LuaValue rhs) {
        if (rhs instanceof LuaNumber) {
            return doubleValue < rhs.getDoubleValue2();
        }
        return super.isXmU1(rhs);
    }

    @Override
    public boolean isXmV1(LuaValue rhs) {
        if (rhs instanceof LuaNumber) {
            return doubleValue <= rhs.getDoubleValue2();
        }
        return super.isXmV1(rhs);
    }

    @Override
    public double getDoubleValue() {
        return doubleValue;
    }

    @Override
    public double getDoubleValue2() {
        return doubleValue;
    }

    @Override
    public LuaValue getXmY1(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmY1(rhs) : getFloor2(doubleValue, rhs.getDoubleValue2());
    }

    @Override
    public int getXmY22() {
        return (int) doubleValue;
    }

    @Override
    public LuaValue getXmZ1(LuaValue rhs) {
        return !rhs.isM1() ? super.getXmZ1(rhs) : getLuaNumber(doubleValue * rhs.getDoubleValue2());
    }

    @Override
    public long getXmZ22() {
        return (long) doubleValue;
    }
}
