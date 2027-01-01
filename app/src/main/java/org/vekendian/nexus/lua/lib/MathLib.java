package org.vekendian.nexus.lua.lib;

import java.util.Random;

import org.vekendian.nexus.lua.LuaDouble;
import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;


public class MathLib extends TwoArgFunction {
    static double getMessage6(LibFunction function, int argIndex, LuaValue arg) {
        try {
            return arg.getDoubleValue();
        } catch (LuaValueException e) {
            LuaValue.getLuaValue22(argIndex, getName2(function), e.getMessage());
            return 0.0d;
        }
    }

    static long getMessage7(LibFunction function, int argIndex, LuaValue arg) {
        try {
            return arg.getXmC0();
        } catch (LuaValueException e) {
            LuaValue.getLuaValue22(argIndex, getName2(function), e.getMessage());
            return 0L;
        }
    }

    static String getName2(LibFunction function) {
        return function.getClass().getName().replace(MathLib.class.getName() + '$', "math.");
    }

    static double getMessage8(LibFunction function, int argIndex, LuaValue arg, double defaultValue) {
        try {
            return arg.getXmF1(defaultValue);
        } catch (LuaValueException e) {
            LuaValue.getLuaValue22(argIndex, getName2(function), e.getMessage());
            return 0.0d;
        }
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        LuaValue mathTable = new LuaTable(0, 64);
        mathTable.handleI2("abs", new Abs());
        mathTable.handleI2("acos", new Acos());
        mathTable.handleI2("asin", new Asin());
        LuaValue atan2 = new Atan2();
        mathTable.handleI2("atan", atan2);
        mathTable.handleI2("atan2", atan2);
        mathTable.handleI2("ceil", new Ceil());
        mathTable.handleI2("cos", new Cos());
        mathTable.handleI2("cosh", new Cosh());
        mathTable.handleI2("deg", new Deg());
        mathTable.handleI2("exp", new Exp());
        mathTable.handleI2("floor", new Floor());
        mathTable.handleI2("fmod", new Fmod());
        mathTable.handleI2("frexp", new Frexp());
        mathTable.handleI2("huge", LuaDouble.LUA_DOUBLE2);
        mathTable.handleI2("ldexp", new Ldexp());
        mathTable.handleI2("log", new Log());
        mathTable.handleI2("max", new Max());
        mathTable.handleI2("maxinteger", LuaLong.LUA_LONG);
        mathTable.handleI2("min", new Min());
        mathTable.handleI2("mininteger", LuaLong.LUA_LONG2);
        mathTable.handleI2("modf", new Modf());
        mathTable.handleF2("pi", 3.141592653589793d);
        mathTable.handleI2("pow", new Pow());
        MathLibrandom random = new MathLibrandom();
        mathTable.handleI2("random", random);
        mathTable.handleI2("randomseed", new Randomseed(random));
        mathTable.handleI2("rad", new Rad());
        mathTable.handleI2("sin", new Sin());
        mathTable.handleI2("sinh", new Sinh());
        mathTable.handleI2("sqrt", new Sqrt());
        mathTable.handleI2("tan", new Tan());
        mathTable.handleI2("tanh", new Tanh());
        mathTable.handleI2("tointeger", new Tointeger());
        mathTable.handleI2("type", new Type());
        mathTable.handleI2("ult", new Ult());
        env.handleI2("math", mathTable);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("math", mathTable);
        }
        return mathTable;
    }

    static final class Abs extends OneArgFunction {
        Abs() {
        }

        @Override
        public LuaValue call(LuaValue x) {
            return x.isXmJ1() ? LuaValue.getLuaLong(Math.abs(x.getXmZ22())) : LuaValue.getLuaNumber2(Math.abs(MathLib.getMessage6(this, 1, x)));
        }
    }

    static final class Acos extends UnaryOp {
        Acos() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.acos(x);
        }
    }

    static final class Asin extends UnaryOp {
        Asin() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.asin(x);
        }
    }

    static final class Atan2 extends TwoArgFunction {
        Atan2() {
        }

        @Override
        public LuaValue call(LuaValue y, LuaValue x) {
            return LuaValue.getLuaNumber2(Math.atan2(MathLib.getMessage6(this, 1, y), MathLib.getMessage8(this, 2, x, 1.0d)));
        }
    }

    static final class Ceil extends UnaryOp {
        Ceil() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.ceil(x);
        }
    }

    static final class Cos extends UnaryOp {
        Cos() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.cos(x);
        }
    }

    static final class Cosh extends UnaryOp {
        Cosh() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.cosh(x);
        }
    }

    static final class Deg extends UnaryOp {
        Deg() {
        }

        @Override
        protected double getAcos(double radians) {
            return Math.toDegrees(radians);
        }
    }

    static final class Exp extends UnaryOp {
        Exp() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.exp(x);
        }
    }

    static final class Floor extends UnaryOp {
        Floor() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.floor(x);
        }
    }

    static final class Fmod extends TwoArgFunction {
        Fmod() {
        }

        @Override
        public LuaValue call(LuaValue dividend, LuaValue divisor) {
            return (dividend.isXmJ1() && divisor.isXmJ1()) ? LuaValue.getLuaLong(dividend.getXmZ22() % divisor.getXmZ22()) : LuaValue.getLuaNumber2(MathLib.getMessage6(this, 1, dividend) % MathLib.getMessage6(this, 2, divisor));
        }
    }

    static class Frexp extends VarArgFunction {
        Frexp() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            double value = args.getB2(1);
            if (value == 0.0d) {
                return LuaValue.getVarargs23(LuaValue.LUA_NUMBER, LuaValue.LUA_NUMBER);
            }
            // IEEE 754: 52-bit fraction plus the implicit leading 1, scaled by 2^-53; 11-bit biased exponent.
            long bits = Double.doubleToLongBits(value);
            double mantissa = ((4503599627370495L & bits) + 4503599627370496L) * (bits >= 0 ? 1.1102230246251565E-16d : -1.1102230246251565E-16d);
            int exponent = (((int) (bits >> 52)) & 2047) - 1022;
            return LuaValue.getVarargs23(LuaValue.getLuaNumber2(mantissa), LuaValue.getLuaNumber2(exponent));
        }
    }

    static final class Ldexp extends BinaryOp {
        Ldexp() {
        }

        @Override
        protected double getLongBitsTo(double mantissa, double exponent) {
            return mantissa * Double.longBitsToDouble((((long) exponent) + 1023) << 52);
        }
    }

    static final class Log extends TwoArgFunction {
        Log() {
        }

        @Override
        public LuaValue call(LuaValue x, LuaValue base) {
            double result = Math.log(MathLib.getMessage6(this, 1, x));
            double baseValue = MathLib.getMessage8(this, 2, base, 2.718281828459045d);
            if (baseValue != 2.718281828459045d) {
                result /= Math.log(baseValue);
            }
            return LuaValue.getLuaNumber2(result);
        }
    }

    static class Max extends VarArgFunction {
        Max() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue best = args.getLuaValue35(1);
            int count = args.getU();
            for (int index = 2; index <= count; index++) {
                LuaValue candidate = args.getLuaValue35(index);
                if (best.isXmU1(candidate)) {
                    best = candidate;
                }
            }
            return best;
        }
    }

    static class Min extends VarArgFunction {
        Min() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue best = args.getLuaValue35(1);
            int count = args.getU();
            for (int index = 2; index <= count; index++) {
                LuaValue candidate = args.getLuaValue35(index);
                if (candidate.isXmU1(best)) {
                    best = candidate;
                }
            }
            return best;
        }
    }

    static class Modf extends VarArgFunction {
        Modf() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue integralPart = args.getThis14();
            double fraction = 0.0d;
            if (!integralPart.isXmK1()) {
                double number = integralPart.getDoubleValue();
                double truncated = number > 0.0d ? Math.floor(number) : Math.ceil(number);
                fraction = number != truncated ? number - truncated : 0.0d;
                integralPart = LuaValue.getLuaNumber2(truncated);
            }
            return LuaValue.getVarargs23(integralPart, LuaValue.getLuaNumber2(fraction));
        }
    }

    static final class Pow extends BinaryOp {
        Pow() {
        }

        @Override
        protected double getLongBitsTo(double base, double exponent) {
            return Math.pow(base, exponent);
        }
    }

    static final class Rad extends UnaryOp {
        Rad() {
        }

        @Override
        protected double getAcos(double degrees) {
            return Math.toRadians(degrees);
        }
    }

    static class Randomseed extends OneArgFunction {
        final MathLibrandom mathLib$random2;

        Randomseed(MathLibrandom random) {
            this.mathLib$random2 = random;
        }

        @Override
        public LuaValue call(LuaValue seedArg) {
            long seed = MathLib.getMessage7(this, 1, seedArg);
            this.mathLib$random2.random = new Random(seed);
            return LuaValue.LUA_VALUE6;
        }
    }

    static final class Sin extends UnaryOp {
        Sin() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.sin(x);
        }
    }

    static final class Sinh extends UnaryOp {
        Sinh() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.sinh(x);
        }
    }

    static final class Sqrt extends UnaryOp {
        Sqrt() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.sqrt(x);
        }
    }

    static final class Tan extends UnaryOp {
        Tan() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.tan(x);
        }
    }

    static final class Tanh extends UnaryOp {
        Tanh() {
        }

        @Override
        protected double getAcos(double x) {
            return Math.tanh(x);
        }
    }

    static final class Tointeger extends OneArgFunction {
        Tointeger() {
        }

        @Override
        public LuaValue call(LuaValue x) {
            return x.isXmK1() ? LuaValue.getLuaLong(x.getXmZ22()) : LuaValue.LUA_VALUE5;
        }
    }

    static final class Type extends OneArgFunction {
        Type() {
        }

        @Override
        public LuaValue call(LuaValue x) {
            if (x instanceof LuaLong) {
                return LuaValue.getLuaString11("integer");
            }
            if (x instanceof LuaDouble) {
                return LuaValue.getLuaString11("float");
            }
            return LuaValue.LUA_VALUE5;
        }
    }

    static final class Ult extends TwoArgFunction {
        Ult() {
        }

        @Override
        public LuaValue call(LuaValue m, LuaValue n) {
            long left = MathLib.getMessage7(this, 1, m);
            long right = MathLib.getMessage7(this, 2, n);
            return (((left > 0L ? 1 : (left == 0L ? 0 : -1)) < 0) ^ ((left > right ? 1 : (left == right ? 0 : -1)) < 0)) ^ (right < 0) ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
        }
    }

    static abstract class BinaryOp extends TwoArgFunction {
        protected BinaryOp() {
        }

        protected abstract double getLongBitsTo(double d2, double d3);

        @Override
        public LuaValue call(LuaValue x, LuaValue y) {
            return LuaValue.getLuaNumber2(getLongBitsTo(MathLib.getMessage6(this, 1, x), MathLib.getMessage6(this, 2, y)));
        }
    }

    static abstract class UnaryOp extends OneArgFunction {
        protected UnaryOp() {
        }

        protected abstract double getAcos(double d2);

        @Override
        public LuaValue call(LuaValue x) {
            return LuaValue.getLuaNumber2(getAcos(MathLib.getMessage6(this, 1, x)));
        }
    }

    static class MathLibrandom extends LibFunction {
        Random random = new Random();

        MathLibrandom() {
        }

        private long getNextLong() {
            long jNextLong = this.random.nextLong();
            return jNextLong < 0 ? jNextLong - Long.MIN_VALUE : jNextLong;
        }

        @Override
        public LuaValue call() {
            return LuaValue.getLuaNumber2(this.random.nextDouble());
        }

        @Override
        public LuaValue call(LuaValue upper) {
            long upperBound = upper.getXmC0();
            if (upperBound < 1) {
                LuaValue.getLuaValue21(1, "interval is empty");
            }
            return LuaValue.getLuaLong((getNextLong() % upperBound) + 1);
        }

        @Override
        public LuaValue call(LuaValue lower, LuaValue upper) {
            long lowerBound = lower.getXmC0();
            long upperBound = upper.getXmC0();
            if (upperBound < lowerBound) {
                LuaValue.getLuaValue21(2, "interval is empty");
            }
            long range = upperBound - lowerBound;
            if (range < 0) {
                LuaValue.getLuaValue21(2, "interval too large");
            }
            long offset = getNextLong();
            if (range != Long.MAX_VALUE) {
                offset %= range + 1;
            }
            return LuaValue.getLuaLong(lowerBound + offset);
        }

        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
            return LuaValue.getLuaValue21(3, "too many arguments");
        }
    }

}
