package org.vekendian.nexus.lua;

/** Base table entry: a live key/value slot that also acts as a (key, value) varargs pair. */
abstract class LuaTableLuaValue4 extends Varargs implements LuaTableLuaValueCallback2 {
    LuaTableLuaValue4() {
    }

    @Override
    public int getU() {
        return 2;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableM3() {
        return null;
    }

    @Override
    public abstract int getB(int hashMask);

    @Override
    public Varargs getThis2() {
        return this;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua3(LuaTableLuaValueCallback newEntry) {
        return new LuaTableLuaValue8_2(this, newEntry);
    }

    @Override
    public Varargs getVarargs29(int start) {
        if (start == 1)
            return this;
        return start == 2 ? getLuaValue122() : LuaValue.LUA_VALUE6;
    }

    @Override
    public LuaTableLuaValueCallback2 getLuaTableLua4(LuaValue key) {
        return isLuaValue(key) ? this : null;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua5(LuaTableLuaValueCallback2 target) {
        return new LuaTableLuaValue2(getLuaValue132(), null, null);
    }

    @Override
    public abstract LuaValue getLuaValue132();

    @Override
    public LuaTableLuaValueCallback getLuaTableLua6(LuaTableLuaValueCallback2 target, LuaValue value) {
        return getLuaTableLua(value);
    }

    /** Stores {@code value}, returning this entry or a replacement of a better-suited entry type. */
    abstract LuaTableLuaValue4 getLuaTableLua(LuaValue value);

    @Override
    public LuaTableLuaValueCallback2 getThis() {
        return this;
    }

    @Override
    public LuaTableLuaValueCallback getLuaTableLua7(LuaTableLuaValueCallback rest) {
        return rest != null ? new LuaTableLuaValue8_2(this, rest) : this;
    }

    @Override
    public int getR(int max) {
        return 0;
    }

    @Override
    public abstract boolean isLuaValue(LuaValue otherKey);

    public abstract LuaValue getLuaValue122();

    @Override
    public LuaValue getLuaValue37(int index) {
        if (index == 1)
            return getLuaValue132();
        return index == 2 ? getLuaValue122() : LuaValue.LUA_VALUE5;
    }

    @Override
    public LuaValue getThis14() {
        return getLuaValue132();
    }

    /** Chain link pairing a table entry with the next slot of the same hash bucket. */
    static class LuaTableLuaValue8_2 implements LuaTableLuaValueCallback2 {

        private LuaTableLuaValue4 entry;

        private LuaTableLuaValueCallback next;

        LuaTableLuaValue8_2(LuaTableLuaValue4 entry, LuaTableLuaValueCallback next) {
            this.entry = entry;
            this.next = next;
        }

        /** Re-points this link at {@code newNext}, or collapses to the bare entry when the chain ends. */
        private LuaTableLuaValueCallback withNext(LuaTableLuaValueCallback newNext) {
            if (newNext == null)
                return entry;
            next = newNext;
            return this;
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableM3() {
            return next;
        }

        @Override
        public int getB(int hashMask) {
            return entry.getB(hashMask);
        }

        @Override
        public Varargs getThis2() {
            return entry.getThis2();
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableLua3(LuaTableLuaValueCallback newEntry) {
            return withNext(next.getLuaTableLua3(newEntry));
        }

        @Override
        public LuaTableLuaValueCallback2 getLuaTableLua4(LuaValue key) {
            return entry.isLuaValue(key) ? this : null;
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableLua5(LuaTableLuaValueCallback2 target) {
            if (this == target)
                return new LuaTableLuaValue2(getLuaValue132(), next, null);
            next = next.getLuaTableLua5(target);
            return this;
        }

        @Override
        public LuaValue getLuaValue132() {
            return entry.getLuaValue132();
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableLua6(LuaTableLuaValueCallback2 target, LuaValue value) {
            if (target != this)
                return withNext(next.getLuaTableLua6(target, value));
            entry = entry.getLuaTableLua(value);
            return this;
        }

        @Override
        public LuaTableLuaValueCallback2 getThis() {
            return entry;
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableLua7(LuaTableLuaValueCallback rest) {
            return rest != null ? new LuaTableLuaValue8_2(entry, rest) : entry;
        }

        @Override
        public int getR(int max) {
            return entry.getR(max);
        }

        @Override
        public boolean isLuaValue(LuaValue otherKey) {
            return entry.isLuaValue(otherKey);
        }

        @Override
        public LuaValue getLuaValue122() {
            return entry.getLuaValue122();
        }

        public String toString() {
            return entry + "; " + next;
        }
    }

}
