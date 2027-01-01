package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;



/** Lua {@code table} library: registers concat, insert, move, pack, remove, sort and unpack. */
public class TableLib extends TwoArgFunction {
    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        LuaTable tableTable = new LuaTable();
        tableTable.handleI2("concat", new Concat());
        tableTable.handleI2("insert", new Insert());
        tableTable.handleI2("move", new Move());
        tableTable.handleI2("pack", new Pack());
        tableTable.handleI2("remove", new Remove());
        tableTable.handleI2("sort", new Sort());
        tableTable.handleI2("unpack", new Unpack());
        env.handleI2("table", tableTable);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("table", tableTable);
        }
        return LuaValue.LUA_VALUE5;
    }

    /** Lua {@code table.concat(list [, sep [, i [, j]]])}: joins list elements into a string. */
    static class Concat extends TableLibFunction {
        Concat() {
        }

        @Override
        public LuaValue call(LuaValue table) {
            return table.getXmH0().getXmW2(LuaValue.LUA_STRING59, 1, table.getIntValue262());
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue separator) {
            return table.getXmH0().getXmW2(separator.getThis6(), 1, table.getIntValue262());
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue separator, LuaValue first) {
            return table.getXmH0().getXmW2(separator.getThis6(), first.getXmA0(), table.getIntValue262());
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue separator, LuaValue first, LuaValue last) {
            return table.getXmH0().getXmW2(separator.getThis6(), first.getXmA0(), last.getXmA0());
        }
    }

    /** Lua {@code table.insert(list, [pos,] value)}: inserts a value, shifting later elements up. */
    static class Insert extends VarArgFunction {
        Insert() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            int argCount = args.getU();
            if (argCount != 2 && argCount != 3) {
                throw new LuaValueException("wrong number of arguments to 'table.insert': " + args.getU() + " (must be 2 or 3)");
            }
            LuaTable table = args.getLuaTable9(1);
            int length = table.getIntValue262();
            if (length >= 16777215) {
                throw new LuaValueException("array too big: " + length + " >= 16777215");
            }
            int appendPos = length + 1;
            int pos = argCount == 2 ? appendPos : args.getD(2);
            if (pos < 1 || pos > appendPos) {
                LuaValue.getLuaValue22(2, "table.insert", "position out of bounds: " + pos + " not between 1 and " + appendPos);
            }
            if (pos < 16777215) {
                table.handleXmQ3(pos, args.getLuaValue37(argCount == 2 ? 2 : 3));
                return LuaValue.LUA_VALUE6;
            }
            throw new LuaValueException("position too big: " + pos + " >= 16777215");
        }
    }

    /** Lua {@code table.move(a1, f, e, t [, a2])}: copies {@code a1[f..e]} into {@code a2[t..]}, handling overlap. */
    static class Move extends VarArgFunction {
        Move() {
        }

        /** Returns {@code minuend - subtrahend}, or Long.MAX_VALUE when the subtraction overflows. */
        private static long subtractSaturating(long minuend, long subtrahend) {
            long difference = minuend - subtrahend;
            if (((minuend ^ difference) & (subtrahend ^ minuend)) < 0) {
                return Long.MAX_VALUE;
            }
            return difference;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaTable source = args.getLuaTable9(1);
            long first = args.getF(2);
            long last = args.getF(3);
            long destStart = args.getF(4);
            LuaTable dest = args.getLuaTable10(5, source);
            if (first <= last) {
                long count = subtractSaturating(last, first);
                if (count > 16777214) {
                    throw new LuaValueException("too many elements to move: " + count + " (max is 16777215)");
                }
                if (destStart > 0 && count > Long.MAX_VALUE - destStart) {
                    throw new LuaValueException("move: destination wrap around");
                }
                boolean intRange = ((long) ((int) first)) == first && ((long) ((int) last)) == last;
                if (source != dest || destStart <= first || last < destStart) {
                    // forward copy; the explicit break avoids index overflow when last == Long.MAX_VALUE
                    for (long index = first; index <= last; index++) {
                        dest.handleXmJ2(LuaLong.getXmI2((index - first) + destStart), intRange ? source.getXmC32((int) index) : source.getXmU0(LuaLong.getXmI2(index)));
                        if (index == last) {
                            break;
                        }
                    }
                } else {
                    // overlapping move to a higher index: copy backwards
                    while (last >= first) {
                        dest.handleXmJ2(LuaLong.getXmI2((last - first) + destStart), intRange ? source.getXmC32((int) last) : source.getXmU0(LuaLong.getXmI2(last)));
                        if (last == first) {
                            break;
                        }
                        last--;
                    }
                }
            }
            return dest;
        }
    }

    /** Lua {@code table.pack(...)}: returns a new table with all arguments and field {@code n} set to their count. */
    static class Pack extends VarArgFunction {
        Pack() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaTable packed = LuaValue.getLuaTable7(args, 1);
            packed.handleG2("n", args.getU());
            return packed;
        }
    }

    /** Lua {@code table.remove(list [, pos])}: removes and returns an element, shifting later elements down. */
    static class Remove extends VarArgFunction {
        Remove() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaTable table = args.getLuaTable9(1);
            int length = table.getIntValue262();
            int pos = args.getY3(2, length);
            if (pos != length && (pos < 1 || pos > length + 1)) {
                LuaValue.getLuaValue22(2, "table.remove", "position out of bounds: " + pos + " not between 1 and " + (length + 1));
            }
            if (pos < 16777215) {
                return table.getXmZ3(pos, length);
            }
            throw new LuaValueException("position too big: " + pos + " >= 16777215");
        }
    }

    /** Lua {@code table.sort(list [, comp])}: sorts a list in place. */
    static class Sort extends VarArgFunction {
        Sort() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            args.getLuaTable9(1).handleXmD3(args.isQ(2) ? LuaValue.LUA_VALUE5 : args.getLuaFunction2(2));
            return LuaValue.LUA_VALUE6;
        }
    }

    /** Lua {@code table.unpack(list [, i [, j]])}: returns the elements {@code list[i..j]}. */
    static class Unpack extends VarArgFunction {
        Unpack() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaTable table = args.getLuaTable9(1);
            return table.getXmF32(args.getA0(2, 1L), args.getA0(3, args.getLuaValue37(3).isL1() ? table.getIntValue262() : 0L));
        }
    }

}
