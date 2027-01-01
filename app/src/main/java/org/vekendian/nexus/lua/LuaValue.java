package org.vekendian.nexus.lua;

import org.vekendian.nexus.lua.compiler.LuaStringHelper2;
import org.vekendian.nexus.lua.runtime.LuaBuffer;



public abstract class LuaValue extends Varargs {

    public static final String[] STRING_ARRAY6 = {"nil", "boolean", "lightuserdata", "number", "string", "table", "function", "userdata", "thread", "value"};

    public static final LuaValue LUA_VALUE5 = new LuaNil();

    public static final LuaBoolean LUA_BOOLEAN = new LuaBoolean(true);

    public static final LuaBoolean LUA_BOOLEAN2 = new LuaBoolean(false);

    public static final LuaValue LUA_VALUE6 = new None(null);

    public static final LuaNumber LUA_NUMBER = LuaLong.getXmI2(0);
    public static final LuaNumber LUA_NUMBER2 = LuaLong.getXmI2(1);
    public static final LuaNumber LUA_NUMBER3 = LuaLong.getXmI2(-1);
    public static final LuaValue[] LUA_VALUE_ARRAY = new LuaValue[0];
    public static final LuaString LUA_STRING32 = LuaString.getBytes2("_ENV");
    public static final LuaString LUA_STRING33 = LuaString.getBytes2("__index");
    public static final LuaString LUA_STRING34 = LuaString.getBytes2("__newindex");
    public static final LuaString LUA_STRING35 = LuaString.getBytes2("__call");
    public static final LuaString LUA_STRING36 = LuaString.getBytes2("__mode");
    public static final LuaString LUA_STRING37 = LuaString.getBytes2("__metatable");
    public static final LuaString LUA_STRING38 = LuaString.getBytes2("__add");
    public static final LuaString LUA_STRING39 = LuaString.getBytes2("__sub");
    public static final LuaString LUA_STRING40 = LuaString.getBytes2("__div");
    public static final LuaString LUA_STRING41 = LuaString.getBytes2("__mul");
    public static final LuaString LUA_STRING42 = LuaString.getBytes2("__pow");
    public static final LuaString LUA_STRING43 = LuaString.getBytes2("__mod");
    public static final LuaString LUA_STRING44 = LuaString.getBytes2("__unm");
    public static final LuaString LUA_STRING45 = LuaString.getBytes2("__len");
    public static final LuaString LUA_STRING46 = LuaString.getBytes2("__eq");
    public static final LuaString LUA_STRING47 = LuaString.getBytes2("__lt");
    public static final LuaString LUA_STRING48 = LuaString.getBytes2("__le");
    public static final LuaString LUA_STRING49 = LuaString.getBytes2("__tostring");
    public static final LuaString LUA_STRING50 = LuaString.getBytes2("__concat");
    public static final LuaString LUA_STRING51 = LuaString.getBytes2("__idiv");
    public static final LuaString LUA_STRING52 = LuaString.getBytes2("__bnot");
    public static final LuaString LUA_STRING53 = LuaString.getBytes2("__band");
    public static final LuaString LUA_STRING54 = LuaString.getBytes2("__bor");
    public static final LuaString LUA_STRING55 = LuaString.getBytes2("__bxor");
    public static final LuaString LUA_STRING56 = LuaString.getBytes2("__shl");
    public static final LuaString LUA_STRING57 = LuaString.getBytes2("__shr");
    public static final LuaString LUA_STRING58 = LuaString.getBytes2("__name");
    public static final LuaString LUA_STRING59 = LuaString.getBytes2("");
    public static final LuaString LUA_STRING60 = LuaString.getBytes2("0");
    public static final LuaString LUA_STRING61 = LuaString.getBytes2("1");
    public static final LuaValue[] LUA_VALUE_ARRAY2 = new LuaValue[250];

    static {
        for (int i2 = 0; i2 < 250; i2++) {
            LUA_VALUE_ARRAY2[i2] = LUA_VALUE5;
        }
    }

    public static LuaNumber getIndexOf(String numberText) {
        if (numberText.length() <= 20 && numberText.indexOf(46) == -1 && numberText.indexOf(101) == -1 && numberText.indexOf(69) == -1) {
            try {
                return LuaLong.getXmI2(Long.parseLong(numberText));
            } catch (NumberFormatException unused) {
            }
        }
        return LuaDouble.getLuaNumber(Double.parseDouble(numberText));
    }

    public static LuaBoolean getLuaBoolean(boolean javaBoolean) {
        return javaBoolean ? LUA_BOOLEAN : LUA_BOOLEAN2;
    }

    public static LuaLong getLuaLong(long javaLong) {
        return LuaLong.getXmI2(javaLong);
    }

    public static LuaNumber getLuaNumber2(double javaDouble) {
        return LuaDouble.getLuaNumber(javaDouble);
    }

    public static LuaString getLuaString11(String javaString) {
        return LuaString.getBytes(javaString);
    }

    public static LuaString getLuaString12(byte[] bytes, int offset, int length) {
        return LuaString.getLuaString3(bytes, offset, length);
    }

    public static Varargs getVarargs22(LuaValue first, LuaValue second, Varargs rest) {
        return rest.getU() != 0 ? new VarargsLuaValue(new LuaValue[]{first, second}, 0, 2, rest) : new VarargsLuaValue3(first, second);
    }

    public static LuaValue getCharAt7(CharSequence text) {
        char exponentMarker;
        boolean negativeExponent;
        char exponentSign;
        char signChar;
        int length = text.length();
        int pos = 0;
        while (pos < length && LuaStringHelper2.isXmP0(text.charAt(pos))) {
            pos++;
        }
        double sign = 1.0d;
        if (pos < length && ((signChar = text.charAt(pos)) == '-' || signChar == '+')) {
            sign = signChar == '-' ? -1.0d : 1.0d;
            pos++;
        }
        if (pos + 2 >= length) {
            return null;
        }
        int prefixEnd = pos + 1;
        if (text.charAt(pos) != '0') {
            return null;
        }
        char hexMarker = text.charAt(prefixEnd);
        if (hexMarker != 'x' && hexMarker != 'X') {
            return null;
        }
        int cursor = pos + 2;
        double d3 = 0.0d;
        long mantissa = 0;
        double mantissaDouble = 0.0d;
        int digitFlags = 0;
        int exponent = 0;
        while (cursor < length) {
            char hexDigit = text.charAt(cursor);
            if (!LuaStringHelper2.isXmQ0(hexDigit)) {
                break;
            }
            int digitValue = LuaStringHelper2.getXmH0(hexDigit);
            if (digitFlags != 0 || digitValue != 0) {
                if (digitFlags < 30) {
                    mantissaDouble = (mantissaDouble * 16.0d) + ((double) digitValue);
                } else {
                    exponent += 4;
                }
                mantissa = (mantissa * 16) + ((long) digitValue);
                digitFlags++;
            }
            cursor++;
        }
        if (cursor < length && text.charAt(cursor) == '.') {
            digitFlags += 8388608;
            cursor++;
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MAX_VALUE;
            while (cursor < length) {
                char fractionDigit = text.charAt(cursor);
                if (!LuaStringHelper2.isXmQ0(fractionDigit)) {
                    break;
                }
                if (i8 == i7 && mantissaDouble != d3) {
                    i8 = cursor + 30;
                }
                if (cursor < i8) {
                    mantissaDouble = (mantissaDouble * 16.0d) + ((double) LuaStringHelper2.getXmH0(fractionDigit));
                    exponent -= 4;
                    digitFlags++;
                }
                cursor++;
                i7 = Integer.MAX_VALUE;
                d3 = 0.0d;
            }
        }
        if ((8388607 & digitFlags) == 0) {
            return null;
        }
        if (cursor < length && ((exponentMarker = text.charAt(cursor)) == 'p' || exponentMarker == 'P')) {
            digitFlags += 16777216;
            int expStart = cursor + 1;
            if (expStart >= length || !((exponentSign = text.charAt(expStart)) == '-' || exponentSign == '+')) {
                negativeExponent = false;
            } else {
                expStart = cursor + 2;
                negativeExponent = exponentSign == '-';
            }
            int expCursor = expStart;
            int exponentValue = 0;
            boolean hasExponentDigits = false;
            while (expCursor < length) {
                char exponentDigit = text.charAt(expCursor);
                if (!LuaStringHelper2.isXmO0(exponentDigit)) {
                    break;
                }
                exponentValue = ((exponentValue * 10) + exponentDigit) - 48;
                expCursor++;
                hasExponentDigits = true;
            }
            if (!hasExponentDigits) {
                return null;
            }
            if (negativeExponent) {
                exponentValue = -exponentValue;
            }
            exponent += exponentValue;
            cursor = expCursor;
        }
        while (cursor < length && LuaStringHelper2.isXmP0(text.charAt(cursor))) {
            cursor++;
        }
        if (cursor != length) {
            return null;
        }
        if (digitFlags >= 8388608) {
            return getLuaNumber2(sign * mantissaDouble * Math.pow(2.0d, exponent));
        }
        if (sign <= 0.0d) {
            mantissa = -mantissa;
        }
        return LuaLong.getXmI2(mantissa);
    }

    public static Varargs getVarargs23(LuaValue first, Varargs rest) {
        return rest.getU() != 0 ? new VarargsLuaValue3(first, rest) : first;
    }

    public static LuaValue getIndexOf2(String numberText) {
        return (numberText.indexOf(120) >= 0 || numberText.indexOf(88) >= 0) ? getCharAt7(numberText) : getIndexOf(numberText.trim());
    }

    public static Varargs getVarargs24(LuaValue[] values) {
        int length = values.length;
        if (length == 0) {
            return LUA_VALUE6;
        }
        if (length != 1) {
            return length != 2 ? new VarargsLuaValue2(values, LUA_VALUE6) : new VarargsLuaValue3(values[0], values[1]);
        }
        return values[0];
    }

    public static LuaValue getLuaValue18(String numberText, LuaValue defaultValue) {
        LuaValue parsed;
        try {
            parsed = getIndexOf2(numberText);
        } catch (NumberFormatException unused) {
            parsed = null;
        }
        return parsed == null ? defaultValue : parsed;
    }

    public static Varargs getVarargs25(LuaValue[] values, int offset, int count) {
        if (count == 0) {
            return LUA_VALUE6;
        }
        if (count != 1) {
            return count != 2 ? new VarargsLuaValue(values, offset, count, LUA_VALUE6) : new VarargsLuaValue3(values[offset], values[offset + 1]);
        }
        return values[offset];
    }

    public static final boolean isCall(LuaValue left, LuaValue right) {
        LuaValue rightMetatable;
        LuaValue eqHandler = LUA_VALUE5;
        LuaValue leftMetatable = left.getLuaValue62();
        if (leftMetatable != null) {
            eqHandler = leftMetatable.getXmV1(LUA_STRING46);
        }
        if (eqHandler.isL1() && (rightMetatable = right.getLuaValue62()) != null) {
            eqHandler = rightMetatable.getXmV1(LUA_STRING46);
        }
        if (eqHandler.isL1()) {
            return false;
        }
        return eqHandler.call(left, right).isFlag122();
    }

    public static Varargs getVarargs26(LuaValue[] values, int offset, int count, Varargs rest) {
        if (count == 0) {
            return rest;
        }
        if (count == 1) {
            return rest.getU() > 0 ? new VarargsLuaValue3(values[offset], rest) : values[offset];
        }
        if (count == 2 && rest.getU() <= 0) {
            return new VarargsLuaValue3(values[offset], values[offset + 1]);
        }
        return new VarargsLuaValue(values, offset, count, rest);
    }

    public static LuaValue getLuaValue19(String message) {
        throw new LuaValueException(message);
    }

    public static Varargs getVarargs27(LuaValue[] values, Varargs rest) {
        int length = values.length;
        if (length == 0) {
            return rest;
        }
        if (length == 1) {
            return rest.getU() > 0 ? new VarargsLuaValue3(values[0], rest) : values[0];
        }
        if (length == 2 && rest.getU() <= 0) {
            return new VarargsLuaValue3(values[0], values[1]);
        }
        return new VarargsLuaValue2(values, rest);
    }

    public static LuaValue getLuaValue20(String message, Throwable cause) {
        throw new LuaValueException(message, cause);
    }

    protected static LuaValue getCall3(LuaValue table, LuaValue key) {
        LuaValue indexHandler;
        LuaValue rawValue;
        int loopCount = 0;
        while (true) {
            if (table.isXmO1()) {
                rawValue = table.getXmV1(key);
                if (!rawValue.isL1()) {
                    break;
                }
                LuaValue metaIndex = table.getLuaValue34(LUA_STRING33);
                if (metaIndex.isL1()) {
                    break;
                }
                indexHandler = metaIndex;
            } else {
                indexHandler = table.getLuaValue34(LUA_STRING33);
                if (indexHandler.isL1()) {
                    table.handleB1(key.getIndexOf4());
                }
            }
            if (indexHandler.isG1()) {
                return indexHandler.call(table, key);
            }
            loopCount++;
            if (loopCount >= 100) {
                getLuaValue19("loop in gettable");
                return LUA_VALUE5;
            }
            table = indexHandler;
        }
        return rawValue;
    }

    private void handleB1(String key) {
        getLuaValue19("attempt to index ? (a " + getXmD2() + " value) with key '" + key + '\'');
    }

    public static LuaValue getLuaValue21(int argIndex, String message) {
        throw new LuaFunctionException(argIndex, null, message);
    }

    public static LuaValue getLuaValue22(int argIndex, String functionName, String message) {
        throw new LuaFunctionException(argIndex, functionName, message);
    }

    protected static boolean isCall2(LuaValue table, LuaValue key, LuaValue value) {
        LuaValue newIndexHandler;
        int loopCount = 0;
        while (true) {
            if (!table.isXmO1()) {
                newIndexHandler = table.getLuaValue34(LUA_STRING34);
                if (newIndexHandler.isL1()) {
                    throw new LuaValueException("table expected for set index ('" + key + "') value, got " + table.getXmD2());
                }
            } else {
                if (!table.getXmV1(key).isL1()) {
                    break;
                }
                newIndexHandler = table.getLuaValue34(LUA_STRING34);
                if (newIndexHandler.isL1()) {
                    break;
                }
            }
            if (newIndexHandler.isG1()) {
                newIndexHandler.call(table, key, value);
                return true;
            }
            loopCount++;
            if (loopCount >= 100) {
                getLuaValue19("loop in settable");
                return false;
            }
            table = newIndexHandler;
        }
        table.handleXmD2(key, value);
        return true;
    }

    public static LuaValue getCall4(LuaValue event, LuaValue left, LuaValue right) {
        LuaValue handler = left.getLuaValue34(event);
        if (handler.isL1()) {
            handler = right.getLuaValue34(event);
            if (handler.isL1()) {
                getLuaValue19("attempt to perform arithmetic " + event + " on a " + left.getE2() + " value and a " + right.getE2() + " value");
            }
        }
        return handler.call(left, right);
    }

    public static LuaValue getCall5(LuaValue event, LuaValue left, LuaValue right) {
        LuaValue nonIntegerOperand;
        LuaValue handler = left.getLuaValue34(event);
        if (handler.isL1()) {
            handler = right.getLuaValue34(event);
            if (handler.isL1()) {
                if (!left.isM1() || left.isXmK1()) {
                    nonIntegerOperand = (!right.isM1() || right.isXmK1()) ? null : right;
                } else {
                    nonIntegerOperand = left;
                }
                String operatorSymbol = getV22(event);
                if (nonIntegerOperand != null) {
                    throw new LuaValueException("number '" + nonIntegerOperand.getIndexOf4() + "' has no integer representation (for bitwise operation '" + left.getIndexOf4() + " " + operatorSymbol + " " + right.getIndexOf4() + "')");
                }
                getLuaValue19("attempt to perform bitwise operation " + operatorSymbol + " on a " + left.getXmD2() + " value and a " + right.getXmD2() + " value");
            }
        }
        return handler.call(left, right);
    }

    public static LuaTable getLuaTable6() {
        return new LuaTable();
    }

    public static LuaTable getLuaTable7(Varargs varargs, int firstIndex) {
        return new LuaTable(varargs, firstIndex);
    }

    public static LuaTable getLuaTable8(LuaValue[] arrayPart) {
        return new LuaTable(arrayPart, null, null);
    }

    public static String getV22(LuaValue event) {
        if (event == LUA_STRING53) {
            return "&";
        }
        if (event == LUA_STRING54) {
            return "|";
        }
        if (event == LUA_STRING55) {
            return "~";
        }
        if (event == LUA_STRING56) {
            return "<<";
        }
        return event == LUA_STRING57 ? ">>" : event.getIndexOf4();
    }

    protected static LuaValueCallback getIndexOf3(LuaValue metatable) {
        if (metatable == null || !metatable.isXmO1()) {
            if (metatable != null) {
                return new LuaValueHelper2(metatable);
            }
            return null;
        }
        LuaValue mode = metatable.getXmV1(LUA_STRING36);
        if (mode.isN1()) {
            String modeText = mode.getIndexOf4();
            boolean weakKeys = modeText.indexOf(107) >= 0;
            boolean weakValues = modeText.indexOf(118) >= 0;
            if (weakKeys || weakValues) {
                return new WeakTable(weakKeys, weakValues, metatable);
            }
        }
        return (LuaTable) metatable;
    }

    public int getXmA0() {
        getLuaValue32("int");
        return 0;
    }

    public LuaValue getCall6() {
        return getLuaValue23(LUA_STRING44, "attempt to perform arithmetic on ").call(this);
    }

    public LuaValue getThis3() {
        return LUA_VALUE5;
    }

    public String getXmB0() {
        getLuaValue32("string");
        return null;
    }

    public LuaValue getLuaBoolean2() {
        return LUA_BOOLEAN2;
    }

    public LuaValue getThis4() {
        return LUA_VALUE5;
    }

    public long getXmC0() {
        getLuaValue32("long");
        return 0L;
    }

    public abstract int getIntValue13();

    protected LuaValue getLuaValue23(LuaValue event, String errorPrefix) {
        LuaValue handler = getLuaValue34(event);
        if (!handler.isL1()) {
            return handler;
        }
        if (event == LUA_STRING52 && isM1()) {
            throw new LuaValueException("number has no integer representation (for bitwise operation '~" + getIndexOf4() + "')");
        }
        throw new LuaValueException(errorPrefix + "a " + getE2() + " value");
    }

    public Varargs getInvoke2(Varargs varargs, boolean z2) {
        return invoke(varargs);
    }

    public abstract String getXmD2();

    public LuaNumber getThis5() {
        getLuaValue32("number");
        return null;
    }

    public boolean isE1(boolean defaultValue) {
        getLuaValue32("boolean");
        return false;
    }

    public String getE2() {
        LuaValue nameField = getLuaValue34(LUA_STRING58);
        return nameField.isN1() ? nameField.getIndexOf4() : getXmD2();
    }

    public LuaNumber getLuaNumber3(String message) {
        throw new LuaValueException(message);
    }

    public double getXmF1(double defaultValue) {
        getLuaValue32("number");
        return 0.0d;
    }

    protected LuaValue getLuaValue24(String expected) {
        throw new LuaValueException(expected + " expected, got " + getE2());
    }

    public LuaString getThis6() {
        getLuaValue32("string");
        return null;
    }

    public LuaFunction getLuaFunction(LuaFunction defaultValue) {
        getLuaValue32("function");
        return null;
    }

    protected LuaValue getLuaValue25(String operation) {
        throw new LuaValueException('\'' + operation + "' not implemented for " + getXmD2());
    }

    public LuaTable getXmH0() {
        getLuaValue32("table");
        return null;
    }

    public int getXmH1(int defaultValue) {
        getLuaValue32("int");
        return 0;
    }

    public LuaThread getThis7() {
        getLuaValue32("thread");
        return null;
    }

    public String getXmI1(String defaultValue) {
        getLuaValue32("String");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if (r0.l1() == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LuaValue getCall7(LuaValue event, LuaValue other) {
        String operandsDescription;
        LuaValue handler = getLuaValue34(event);
        if (handler.isL1()) {
            handler = other.getLuaValue34(event);
            if (handler.isL1()) {
                boolean compareFailed = false;
                if (LUA_STRING48.isXmT1(event)) {
                    LuaString ltEvent = LUA_STRING47;
                    LuaValue ltHandler = getLuaValue34(ltEvent);
                    if (ltHandler.isL1()) {
                        ltHandler = other.getLuaValue34(ltEvent);
                        /* jadx dropped this test: when the second operand
                           resolves to the same string constant the dex raises
                           the comparison error instead of calling it. */
                        if (ltHandler.isL1()) {
                            compareFailed = true;
                        }
                    }
                    if (!compareFailed) {
                        return ltHandler.call(other, this).getLuaBoolean2();
                    }
                } else {
                    compareFailed = true;
                }
                if (compareFailed) {
                    String leftType = getE2();
                    String rightType = other.getE2();
                    if (leftType.equals(rightType)) {
                        operandsDescription = "two " + leftType + " values";
                    } else {
                        operandsDescription = leftType + " with " + rightType;
                    }
                    return getLuaValue19("attempt to compare " + operandsDescription);
                }
            }
        }
        return handler.call(this, other);
    }

    public long getXmJ1(long defaultValue) {
        getLuaValue32("long");
        return 0L;
    }

    public LuaValue getLuaValue26(LuaValue suffix) {
        return getCall8(suffix);
    }

    public LuaString getXmK1(LuaString defaultValue) {
        getLuaValue32("string");
        return null;
    }

    public LuaValue getLuaValue27(LuaNumber prefix) {
        return prefix.getCall8(this);
    }

    public LuaTable getXmL1(LuaTable defaultValue) {
        getLuaValue32("table");
        return null;
    }

    public LuaValue getArraycopy3(LuaString prefix) {
        return prefix.getCall8(this);
    }

    public LuaValue getLuaValue28(LuaValue luaValue) {
        return this;
    }

    public LuaValue getCall8(LuaValue suffix) {
        LuaValue badOperand;
        LuaString concatEvent = LUA_STRING50;
        LuaValue handler = getLuaValue34(concatEvent);
        if (handler.isL1()) {
            handler = suffix.getLuaValue34(concatEvent);
            if (handler.isL1()) {
                if (isN1()) {
                    badOperand = !suffix.isN1() ? suffix : null;
                } else {
                    badOperand = this;
                }
                if (badOperand != null) {
                    throw new LuaValueException("attempt to concatenate a " + badOperand.getXmD2() + " value");
                }
                getLuaValue19("attempt to concatenate " + getXmD2() + " and " + suffix.getXmD2());
            }
        }
        return handler.call(this, suffix);
    }

    public LuaValue getXmO0(LuaValue rhs) {
        return getCall4(LUA_STRING40, this, rhs);
    }

    public boolean isXmP0(LuaValue rhs) {
        return this == rhs;
    }

    public LuaValue getXmQ1(LuaValue rhs) {
        return getCall4(LUA_STRING42, this, rhs);
    }

    public void handleXmR1(int i2) {
        getLuaValue24("table");
    }

    public boolean isLuaString2(LuaString luaString) {
        return false;
    }

    public LuaValue getLuaValue29(String key) {
        return getXmU0(getLuaString11(key));
    }

    public boolean isXmT1(LuaValue rhs) {
        return this == rhs;
    }

    @Override
    public int getU() {
        return 1;
    }

    public LuaValue getXmU0(LuaValue key) {
        return getCall3(this, key);
    }

    public LuaValue getLuaValue30(String key) {
        return getXmV1(getLuaString11(key));
    }

    public LuaValue getLuaValue62() {
        return null;
    }

    public LuaValue getXmV1(LuaValue key) {
        return getLuaValue25("rawget");
    }

    public int getIntValue26() {
        getLuaValue24("table or string");
        return 0;
    }

    public boolean isXmX0(LuaValue rhs) {
        return rhs.getCall7(LUA_STRING48, this).isFlag122();
    }

    public void handleX1(int index, String value) {
        if (value != null) {
            handleXmY1(index, getLuaString11(value));
        }
    }

    public boolean isXmY0(LuaValue rhs) {
        return rhs.getCall7(LUA_STRING47, this).isFlag122();
    }

    public void handleXmY1(int index, LuaValue value) {
        if (value != null) {
            handleXmD2(getLuaLong(index), value);
        }
    }

    public LuaValue getXmZ0(LuaValue rhs) {
        return getCall4(LUA_STRING51, this, rhs);
    }

    public void handleZ1(String key, double value) {
        if (key != null) {
            handleXmD2(getLuaString11(key), getLuaNumber2(value));
        }
    }

    protected LuaValue getLuaValue31(String operation, String typeName) {
        throw new LuaValueException("illegal operation '" + operation + "' for " + typeName);
    }

    public void handleA2(String key, int value) {
        if (key != null) {
            handleXmD2(getLuaString11(key), getLuaLong(value));
        }
    }

    public void handleB2(String key, String value) {
        if (key == null || value == null) {
            return;
        }
        handleXmD2(getLuaString11(key), getLuaString11(value));
    }

    public void handleLuaValue4(LuaValue luaValue) {
    }

    public void handleC2(String key, LuaValue value) {
        if (key == null || value == null) {
            return;
        }
        handleXmD2(getLuaString11(key), value);
    }

    public LuaValue call() {
        return getLuaValue33().call(this);
    }

    public LuaValue call(String arg) {
        return call(getLuaString11(arg));
    }

    public LuaValue call(LuaValue arg) {
        return getLuaValue33().call(this, arg);
    }

    public LuaValue call(LuaValue arg1, LuaValue arg2) {
        return getLuaValue33().call(this, arg1, arg2);
    }

    public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        return getLuaValue33().invoke(new LuaValue[]{this, arg1, arg2, arg3}).getThis14();
    }

    public boolean isD1() {
        return false;
    }

    public void handleXmD2(LuaValue key, LuaValue value) {
        if (key == null || value == null) {
            return;
        }
        getLuaValue25("rawset");
    }

    @Override
    public Varargs getVarargs29(int start) {
        if (start == 1) {
            return this;
        }
        return start > 1 ? LUA_VALUE6 : getLuaValue21(1, "start must be > 0");
    }

    public boolean isE12() {
        return false;
    }

    public void handleXmE2(int index, LuaValue value) {
        if (value != null) {
            handleXmJ2(LuaLong.getXmI2(index), value);
        }
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public boolean isF1() {
        return false;
    }

    public void handleF2(String key, double value) {
        if (key != null) {
            handleXmJ2(getLuaString11(key), getLuaNumber2(value));
        }
    }

    @Override
    public String getIndexOf4() {
        return getE2() + ": " + Integer.toHexString(hashCode());
    }

    public boolean isG1() {
        return false;
    }

    public void handleG2(String key, int value) {
        if (key != null) {
            handleXmJ2(getLuaString11(key), getLuaLong(value));
        }
    }

    public boolean isXmH1() {
        return false;
    }

    public void handleH2(String key, String value) {
        if (key == null || value == null) {
            return;
        }
        handleXmJ2(getLuaString11(key), getLuaString11(value));
    }

    public boolean isXmI1() {
        return false;
    }

    public void handleI2(String key, LuaValue value) {
        if (key == null || value == null) {
            return;
        }
        handleXmJ2(getLuaString11(key), value);
    }

    public Varargs invoke() {
        return invoke(LUA_VALUE6);
    }

    public Varargs invoke(LuaValue arg1, LuaValue arg2, Varargs varargs) {
        return invoke(getVarargs22(arg1, arg2, varargs));
    }

    public Varargs invoke(LuaValue arg1, Varargs varargs) {
        return invoke(getVarargs23(arg1, varargs));
    }

    public Varargs invoke(Varargs args) {
        return getLuaValue33().invoke(this, args);
    }

    public Varargs invoke(LuaValue[] args) {
        return invoke(getVarargs24(args));
    }

    public Varargs invoke(LuaValue[] args, Varargs varargs) {
        return invoke(getVarargs27(args, varargs));
    }

    public LuaValue getXmJ0(LuaValue rhs) {
        return getCall4(LUA_STRING38, this, rhs);
    }

    public boolean isXmJ1() {
        return false;
    }

    public void handleXmJ2(LuaValue key, LuaValue value) {
        if (key == null || value == null) {
            return;
        }
        isCall2(this, key, value);
    }

    public boolean isXmK1() {
        return false;
    }

    public LuaValue getXmK2(LuaValue metatable) {
        return getLuaValue32("table");
    }

    public boolean isL1() {
        return false;
    }

    /** LuaJava hook: stores the receiver on a looked-up JavaMethod value (no-op in the core). */
    public void setuservalue(LuaValue value) {
    }

    protected LuaValue getLuaValue32(String expected) {
        throw new LuaValueException("bad argument: " + expected + " expected, got " + getE2());
    }

    public boolean isM1() {
        return false;
    }

    public LuaValue getXmM2(LuaValue rhs) {
        return getCall5(LUA_STRING56, this, rhs);
    }

    public boolean isN1() {
        return false;
    }

    public LuaValue getXmN2(LuaValue rhs) {
        return getCall5(LUA_STRING57, this, rhs);
    }

    public LuaValue getXmO02(LuaValue rhs) {
        return getCall5(LUA_STRING53, this, rhs);
    }

    public boolean isXmO1() {
        return false;
    }

    public int getSubstring(LuaString rhs) {
        getLuaValue19("attempt to compare " + getXmD2());
        return 0;
    }

    public boolean isP1() {
        return false;
    }

    public LuaValue getThis8() {
        return this;
    }

    public LuaValue getCall9() {
        return getLuaValue23(LUA_STRING52, "attempt to perform bitwise on ").call(this);
    }

    public boolean isNaN() {
        return true;
    }

    public LuaString getThis9() {
        getLuaValue24("string or number");
        return null;
    }

    public LuaValue getXmR0(LuaValue rhs) {
        return getCall5(LUA_STRING54, this, rhs);
    }

    public LuaValue getCall10() {
        return getLuaValue23(LUA_STRING45, "attempt to get length of ").call(this);
    }

    public LuaValue getXmR2(LuaValue rhs) {
        return getCall4(LUA_STRING39, this, rhs);
    }

    public LuaBuffer getLuaValueHelper2() {
        return new LuaBuffer(this);
    }

    public int getIntValue262() {
        return getCall10().getXmY22();
    }

    public LuaValue getXmT0(LuaValue rhs) {
        return getCall5(LUA_STRING55, this, rhs);
    }

    public LuaValue getCall11(LuaValue luaValue) {
        return luaValue.call(LUA_STRING59, this);
    }

    @Override
    public String toString() {
        return getIndexOf4();
    }

    protected LuaValue getLuaValue33() {
        return getLuaValue23(LUA_STRING35, "attempt to call ");
    }

    public boolean isXmU1(LuaValue rhs) {
        return getCall7(LUA_STRING47, rhs).isFlag122();
    }

    @Override
    public LuaValue getLuaValue37(int index) {
        return index == 1 ? this : LUA_VALUE5;
    }

    public boolean isFlag12() {
        getLuaValue32("boolean");
        return false;
    }

    public boolean isXmV1(LuaValue rhs) {
        return getCall7(LUA_STRING48, rhs).isFlag122();
    }

    @Override
    public LuaValue getThis14() {
        return this;
    }

    public LuaClosure getThis10() {
        getLuaValue32("closure");
        return null;
    }

    public boolean isFlag122() {
        return true;
    }

    public double getDoubleValue() {
        getLuaValue32("number");
        return 0.0d;
    }

    public LuaValue getLuaValue34(LuaValue event) {
        LuaValue metatable = getLuaValue62();
        return metatable == null ? LUA_VALUE5 : metatable.getXmV1(event);
    }

    public double getDoubleValue2() {
        return 0.0d;
    }

    public LuaFunction getThis11() {
        getLuaValue32("function");
        return null;
    }

    public LuaValue getXmY1(LuaValue rhs) {
        return getCall4(LUA_STRING43, this, rhs);
    }

    public int getXmY22() {
        return 0;
    }

    public Globals getThis12() {
        getLuaValue32("globals");
        return null;
    }

    public LuaValue getXmZ1(LuaValue rhs) {
        return getCall4(LUA_STRING41, this, rhs);
    }

    public long getXmZ22() {
        return 0L;
    }

    /** The "no value" singleton: an empty varargs that behaves as nil when read. */
    static final class None extends LuaNil {
        private None() {
        }

        None(LuaBuffer unused) {
            this();
        }

        @Override
        void handleArraycopy3(LuaValue[] dest, int destOffset, int count) {
            for (; count > 0; count--, destOffset++)
                dest[destOffset] = LuaValue.LUA_VALUE5;
        }

        @Override
        public int getU() {
            return 0;
        }

        @Override
        public Varargs getVarargs29(int start) {
            return start > 0 ? this : LuaValue.getLuaValue21(1, "start must be > 0");
        }

        @Override
        public String getIndexOf4() {
            return "none";
        }

        @Override
        public LuaValue getLuaValue37(int index) {
            return LuaValue.LUA_VALUE5;
        }

        @Override
        public LuaValue getThis14() {
            return LuaValue.LUA_VALUE5;
        }
    }

}
