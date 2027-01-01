package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;



public class Bit32Lib extends TwoArgFunction {
    static LuaValue getLuaValue2(int value, int shift) {
        return toUnsigned(shift >= 0 ? value >> shift : value << (-shift));
    }

    static Varargs getVarargs(Varargs args) {
        int result = -1;
        for (int index = 1; index <= args.getU(); index++) {
            result &= (int) args.getF(index);
        }
        return toUnsigned(result);
    }

    private static LuaValue toUnsigned(int value) {
        long unsigned = value;
        if (value < 0) {
            unsigned &= 4294967295L;
        }
        return LuaValue.getLuaLong(unsigned);
    }

    static Varargs getVarargs2(Varargs args) {
        return toUnsigned(~((int) args.getF(1)));
    }

    static Varargs getVarargs3(Varargs args) {
        int result = 0;
        for (int index = 1; index <= args.getU(); index++) {
            result |= (int) args.getF(index);
        }
        return toUnsigned(result);
    }

    static Varargs getVarargs4(Varargs args) {
        int result = -1;
        for (int index = 1; index <= args.getU(); index++) {
            result &= (int) args.getF(index);
        }
        return LuaValue.getLuaBoolean(result != 0);
    }

    static Varargs getVarargs5(Varargs args) {
        int result = 0;
        for (int index = 1; index <= args.getU(); index++) {
            result ^= (int) args.getF(index);
        }
        return toUnsigned(result);
    }

    static LuaValue getLuaValue4(int value, int field, int width) {
        if (field < 0) {
            LuaValue.getLuaValue21(2, "field cannot be negative");
        }
        if (width < 0) {
            LuaValue.getLuaValue21(3, "width must be postive");
        }
        if (field + width > 32) {
            LuaValue.getLuaValue19("trying to access non-existent bits");
        }
        return toUnsigned((value >>> field) & ((-1) >>> (32 - width)));
    }

    static LuaValue getLuaValue6(int value, int shift) {
        if (shift < 0) {
            return getLuaValue9(value, -shift);
        }
        int distance = shift & 31;
        return toUnsigned((value >>> (32 - distance)) | (value << distance));
    }

    static LuaValue getLuaValue7(int value, int shift) {
        if (shift >= 32 || shift <= -32) {
            return LuaValue.LUA_NUMBER;
        }
        return toUnsigned(shift >= 0 ? value << shift : value >>> (-shift));
    }

    static LuaValue getLuaValue8(int value, int replacement, int field, int width) {
        if (field < 0) {
            LuaValue.getLuaValue21(3, "field cannot be negative");
        }
        if (width < 0) {
            LuaValue.getLuaValue21(4, "width must be postive");
        }
        if (field + width > 32) {
            LuaValue.getLuaValue19("trying to access non-existent bits");
        }
        int mask = ((-1) >>> (32 - width)) << field;
        return toUnsigned((value & (~mask)) | ((replacement << field) & mask));
    }

    static LuaValue getLuaValue9(int value, int shift) {
        if (shift < 0) {
            return getLuaValue6(value, -shift);
        }
        int distance = shift & 31;
        return toUnsigned((value << (32 - distance)) | (value >>> distance));
    }

    static LuaValue getLuaValue10(int value, int shift) {
        if (shift >= 32 || shift <= -32) {
            return LuaValue.LUA_NUMBER;
        }
        return toUnsigned(shift >= 0 ? value >>> shift : value << (-shift));
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        LuaTable bit32Table = new LuaTable();
        handleLuaValue(bit32Table, new Bit32_2(this), new String[]{"band", "bnot", "bor", "btest", "bxor", "extract", "replace"});
        handleLuaValue(bit32Table, new Bit322_2(this), new String[]{"arshift", "lrotate", "lshift", "rrotate", "rshift"});
        env.handleI2("bit32", bit32Table);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("bit32", bit32Table);
        }
        return bit32Table;
    }

    static class Bit32_2 implements LibFunctionCallback {

        final Bit32Lib bit32Lib2;

        Bit32_2(Bit32Lib library) {
            this.bit32Lib2 = library;
        }

        @Override
        public LibFunction getLibFunction() {
            return new Bit32LibV();
        }
    }

    static class Bit322_2 implements LibFunctionCallback {

        final Bit32Lib bit32Lib3;

        Bit322_2(Bit32Lib library) {
            this.bit32Lib3 = library;
        }

        @Override
        public LibFunction getLibFunction() {
            return new Bit32Lib2();
        }
    }

    static final class Bit32Lib2 extends TwoArgFunction {
        Bit32Lib2() {
        }

        @Override
        public LuaValue call(LuaValue value, LuaValue shift) {
            switch (this.intValue18) {
                case 0:
                    return Bit32Lib.getLuaValue2((int) value.getXmC0(), (int) shift.getXmC0());
                case 1:
                    return Bit32Lib.getLuaValue6((int) value.getXmC0(), (int) shift.getXmC0());
                case 2:
                    return Bit32Lib.getLuaValue7((int) value.getXmC0(), (int) shift.getXmC0());
                case 3:
                    return Bit32Lib.getLuaValue9((int) value.getXmC0(), (int) shift.getXmC0());
                case 4:
                    return Bit32Lib.getLuaValue10((int) value.getXmC0(), (int) shift.getXmC0());
                default:
                    return LuaValue.LUA_VALUE5;
            }
        }
    }

    static final class Bit32LibV extends VarArgFunction {
        Bit32LibV() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            switch (this.intValue18) {
                case 0:
                    return Bit32Lib.getVarargs(args);
                case 1:
                    return Bit32Lib.getVarargs2(args);
                case 2:
                    return Bit32Lib.getVarargs3(args);
                case 3:
                    return Bit32Lib.getVarargs4(args);
                case 4:
                    return Bit32Lib.getVarargs5(args);
                case 5:
                    return Bit32Lib.getLuaValue4((int) args.getF(1), (int) args.getF(2), (int) args.getA0(3, 1L));
                case 6:
                    return Bit32Lib.getLuaValue8((int) args.getF(1), (int) args.getF(2), (int) args.getF(3), (int) args.getA0(4, 1L));
                default:
                    return LuaValue.LUA_VALUE5;
            }
        }
    }

}
