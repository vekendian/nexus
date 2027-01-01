package org.vekendian.nexus.lua;

import java.lang.ref.WeakReference;

public class WeakTable implements LuaValueCallback {

    private final boolean flag14;

    private final boolean flag15;

    private final LuaValue luaValue18;

    public WeakTable(boolean weakKeys, boolean weakValues, LuaValue backing) {
        this.flag14 = weakKeys;
        this.flag15 = weakValues;
        this.luaValue18 = backing;
    }

    protected static LuaValue getLuaValue40(Object stored) {
        if (stored instanceof WeakReference) {
            stored = ((WeakReference) stored).get();
        }
        return stored instanceof WeakValue ? ((WeakValue) stored).getThis8() : (LuaValue) stored;
    }

    protected static LuaValue getLuaValue41(LuaValue value) {
        int typeCode = value.getIntValue13();
        return (typeCode == 5 || typeCode == 6 || typeCode == 7 || typeCode == 8) ? new WeakValue(value) : value;
    }

    @Override
    public LuaValue getLuaValue5() {
        return this.luaValue18;
    }

    @Override
    public LuaValue getXmGRun(LuaValue value) {
        return this.flag15 ? getLuaValue41(value) : value;
    }

    @Override
    public LuaTableLuaValueCallback getXmKRun(LuaValue key, LuaValue value) {
        LuaValue strongValue = value.getThis8();
        if (strongValue == null) {
            return null;
        }
        if (!this.flag14 || key.isM1() || key.isN1() || key.isE12()) {
            return (!this.flag15 || strongValue.isM1() || strongValue.isN1() || strongValue.isE12()) ? LuaTable.getXmZ2(key, strongValue) : new LuaValue4(key, strongValue, null);
        }
        return (!this.flag15 || strongValue.isM1() || strongValue.isN1() || strongValue.isE12()) ? new LuaValue2(key, strongValue, null) : new WeakTableLuaValue(key, strongValue, null);
    }

    @Override
    public LuaValue getXmORun(LuaValue[] array, int index) {
        LuaValue element = array[index];
        if (element != null && (element = getLuaValue40(element)) == null) {
            array[index] = null;
        }
        return element;
    }

    @Override
    public boolean isFlag15() {
        return this.flag15;
    }

    @Override
    public boolean isFlag14() {
        return this.flag14;
    }

    static class WeakValue extends LuaValue {
        WeakReference weakReference4;

        protected WeakValue(LuaValue value) {
            this.weakReference4 = new WeakReference(value);
        }

        @Override
        public int getIntValue13() {
            getLuaValue31("type", "weak value");
            return 0;
        }

        @Override
        public String getXmD2() {
            getLuaValue31("typename", "weak value");
            return null;
        }

        @Override
        public boolean isXmT1(LuaValue rhs) {
            Object referent = this.weakReference4.get();
            return referent != null && rhs.isXmT1((LuaValue) referent);
        }

        @Override
        public LuaValue getThis8() {
            return (LuaValue) this.weakReference4.get();
        }

        @Override
        public String toString() {
            return "weak<" + this.weakReference4.get() + '>';
        }
    }

    /** Weak-table slot with a weakly referenced key and a strong value. */
    static class LuaValue2 extends WeakTableLuaValue3 {

        /** Hash of the original key, kept so the slot stays in its bucket after the key is collected. */
        private final int keyHash;

        protected LuaValue2(LuaValue key, LuaValue value, LuaTableLuaValueCallback next) {
            super(WeakTable.getLuaValue41(key), value, next);
            keyHash = key.hashCode();
        }

        protected LuaValue2(LuaValue2 source, LuaTableLuaValueCallback next) {
            super(source.object3, source.luaValue17, next);
            keyHash = source.keyHash;
        }

        @Override
        public int getB(int hashMask) {
            return LuaTable.getXmL3(keyHash, hashMask);
        }

        @Override
        protected WeakTableLuaValue3 getWeakTableLua(LuaTableLuaValueCallback next) {
            return new LuaValue2(this, next);
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableLua8(LuaValue value) {
            luaValue17 = value;
            return this;
        }

        @Override
        public LuaValue getLuaValue38() {
            return WeakTable.getLuaValue40(object3);
        }
    }

    /** Weak-table slot with a strong key and a weakly referenced value. */
    static class LuaValue4 extends WeakTableLuaValue3 {
        protected LuaValue4(LuaValue key, LuaValue value, LuaTableLuaValueCallback next) {
            super(key, WeakTable.getLuaValue41(value), next);
        }

        protected LuaValue4(LuaValue4 source, LuaTableLuaValueCallback next) {
            super(source.object3, source.luaValue17, next);
        }

        @Override
        public int getB(int hashMask) {
            return LuaTable.getXmJ3(getLuaValue38(), hashMask);
        }

        @Override
        protected WeakTableLuaValue3 getWeakTableLua(LuaTableLuaValueCallback next) {
            return new LuaValue4(this, next);
        }

        @Override
        public LuaTableLuaValueCallback getLuaTableLua8(LuaValue value) {
            luaValue17 = WeakTable.getLuaValue41(value);
            return this;
        }

        @Override
        public LuaValue getLuaValue39() {
            return WeakTable.getLuaValue40(luaValue17);
        }
    }

}
