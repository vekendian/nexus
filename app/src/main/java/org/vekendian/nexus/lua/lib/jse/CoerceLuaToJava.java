package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.JavaBridge;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
public class CoerceLuaToJava {
    static final Map COERCIONS;
    static int SCORE_NULL_VALUE = 16;
    static int SCORE_WRONG_TYPE = 256;
    static int SCORE_UNCOERCIBLE = 65536;

    static final class ArrayCoercion implements Coercion {
        final Coercion componentCoercion;
        final Class componentType;

        public ArrayCoercion(Class cls) {
            this.componentType = cls;
            this.componentCoercion = CoerceLuaToJava.getCoercion(cls);
        }

        private int check(LuaValue luaValue) {
            int i = 0;
            int intValue262 = luaValue.getIntValue262();
            int i2 = intValue262 > 10 ? intValue262 / 10 : 1;
            for (int i3 = 0; i3 < intValue262; i3 += i2) {
                int iScore = this.componentCoercion.score(luaValue.getLuaValue37(i3));
                if (iScore > i) {
                    i = iScore;
                }
                if (iScore == CoerceLuaToJava.SCORE_WRONG_TYPE) {
                    break;
                }
            }
            return i;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return null;
                case 5:
                    int intValue262 = luaValue.getIntValue262();
                    Object objNewInstance = Array.newInstance((Class<?>) this.componentType, intValue262);
                    for (int i = 0; i < intValue262; i++) {
                        Array.set(objNewInstance, i, this.componentCoercion.coerce(luaValue.getLuaValue37(i + 1)));
                    }
                    return objNewInstance;
                case 7:
                    return JavaBridge.touserdata(luaValue);
                default:
                    return null;
            }
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                    if (luaValue.getIntValue262() == 0) {
                        return 0;
                    }
                    return check(luaValue);
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, JavaBridge.touserdata(luaValue).getClass().getComponentType());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "ArrayCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class BoolCoercion implements Coercion {
        BoolCoercion() {
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            return luaValue.isFlag122() ? Boolean.TRUE : Boolean.FALSE;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 1:
                    return 0;
                default:
                    return 32;
            }
        }

        public String toString() {
            return "BoolCoercion()";
        }
    }

    interface Coercion {
        Object coerce(LuaValue luaValue);

        int score(LuaValue luaValue);
    }

    static final class InterFaceCoercion implements Coercion {
        final Coercion componentCoercion;
        final Class componentType;

        public InterFaceCoercion(Class cls) {
            this.componentType = cls;
            this.componentCoercion = new ObjectCoercion(cls);
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return null;
                case 5:
                    return LuajavaLib.createProxy(this.componentType, luaValue);
                case 7:
                    return JavaBridge.touserdata(luaValue);
                default:
                    return null;
            }
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                case 6:
                    return 0;
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, JavaBridge.touserdata(luaValue).getClass());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "InterFaceCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class ListCoercion implements Coercion {
        final Coercion componentCoercion = new ObjectCoercion(Object.class);
        final Class componentType;

        public ListCoercion(Class cls) {
            this.componentType = cls;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return null;
                case 5:
                    try {
                        List arrayList = this.componentType.isInterface() ? new ArrayList() : (List) this.componentType.newInstance();
                        int intValue262 = luaValue.getIntValue262();
                        for (int i = 0; i < intValue262; i++) {
                            arrayList.add(this.componentCoercion.coerce(luaValue.getLuaValue37(i + 1)));
                        }
                        return arrayList;
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InstantiationException e2) {
                        e2.printStackTrace();
                    }
                    break;
                case 7:
                    break;
                default:
                    return null;
            }
            return JavaBridge.touserdata(luaValue);
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                    return 0;
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, JavaBridge.touserdata(luaValue).getClass());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "ListCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class MapCoercion implements Coercion {
        final Coercion componentCoercion = new ObjectCoercion(Object.class);
        final Class componentType;

        public MapCoercion(Class cls) {
            this.componentType = cls;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return null;
                case 5:
                    try {
                        Map map = this.componentType.equals(Map.class) ? new HashMap() : (Map) this.componentType.newInstance();
                        Varargs varargsInvoke1 = JavaBridge.invoke1(luaValue, LuaValue.LUA_VALUE5);
                        while (varargsInvoke1 != LuaValue.LUA_VALUE5) {
                            LuaValue this14 = varargsInvoke1.getThis14();
                            map.put(this.componentCoercion.coerce(this14), this.componentCoercion.coerce(varargsInvoke1.getLuaValue37(2)));
                            varargsInvoke1 = JavaBridge.invoke1(luaValue, this14);
                        }
                        return map;
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InstantiationException e2) {
                        e2.printStackTrace();
                    }
                    break;
                case 7:
                    break;
                default:
                    return null;
            }
            return JavaBridge.touserdata(luaValue);
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                    return 0;
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, JavaBridge.touserdata(luaValue).getClass());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "MapCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class NumericCoercion implements Coercion {
        static final int TARGET_TYPE_BYTE = 0;
        static final int TARGET_TYPE_CHAR = 1;
        static final int TARGET_TYPE_DOUBLE = 6;
        static final int TARGET_TYPE_FLOAT = 5;
        static final int TARGET_TYPE_INT = 3;
        static final int TARGET_TYPE_LONG = 4;
        static final int TARGET_TYPE_SHORT = 2;
        static final String[] TYPE_NAMES = {"byte", "char", "short", "int", "long", "float", "double"};
        final int targetType;

        NumericCoercion(int i) {
            this.targetType = i;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (this.targetType) {
                case TARGET_TYPE_BYTE /* 0 */:
                    return new Byte((byte) luaValue.getXmY22());
                case 1:
                    return new Character((char) luaValue.getXmY22());
                case TARGET_TYPE_SHORT /* 2 */:
                    return new Short((short) luaValue.getXmY22());
                case TARGET_TYPE_INT /* 3 */:
                    return new Integer(luaValue.getXmY22());
                case TARGET_TYPE_LONG /* 4 */:
                    return new Long(luaValue.getXmC0());
                case TARGET_TYPE_FLOAT /* 5 */:
                    return new Float((float) luaValue.getDoubleValue2());
                case TARGET_TYPE_DOUBLE /* 6 */:
                    return new Double(luaValue.getDoubleValue2());
                default:
                    return null;
            }
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            int i = TARGET_TYPE_BYTE;
            if (luaValue.getIntValue13() == TARGET_TYPE_LONG) {
                luaValue = luaValue.getThis4();
                if (luaValue.isL1()) {
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
                }
                i = TARGET_TYPE_LONG;
            }
            boolean zIsXmJ1 = luaValue.isXmJ1();
            int i2 = 1;
            int i3 = TARGET_TYPE_BYTE;
            if (!zIsXmJ1) {
                if (!luaValue.isM1()) {
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
                }
                switch (this.targetType) {
                    case TARGET_TYPE_BYTE /* 0 */:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case 1:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case TARGET_TYPE_SHORT /* 2 */:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case TARGET_TYPE_INT /* 3 */:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case TARGET_TYPE_LONG /* 4 */:
                        double doubleValue2 = luaValue.getDoubleValue2();
                        if (doubleValue2 != ((long) doubleValue2)) {
                            i3 = CoerceLuaToJava.SCORE_WRONG_TYPE;
                        }
                        return i3 + i;
                    case TARGET_TYPE_FLOAT /* 5 */:
                        double doubleValue3 = luaValue.getDoubleValue2();
                        if (doubleValue3 != ((float) doubleValue3)) {
                            i3 = CoerceLuaToJava.SCORE_WRONG_TYPE;
                        }
                        return i3 + i;
                    case TARGET_TYPE_DOUBLE /* 6 */:
                        double doubleValue4 = luaValue.getDoubleValue2();
                        if (doubleValue4 != ((long) doubleValue4) && doubleValue4 != ((float) doubleValue4)) {
                            i2 = TARGET_TYPE_BYTE;
                        }
                        return i2 + i;
                    default:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                }
            }
            switch (this.targetType) {
                case TARGET_TYPE_BYTE /* 0 */:
                    int xmY22 = luaValue.getXmY22();
                    if (xmY22 != ((byte) xmY22)) {
                        i3 = CoerceLuaToJava.SCORE_WRONG_TYPE;
                    }
                    return i3 + i;
                case 1:
                    int xmY23 = luaValue.getXmY22();
                    if (xmY23 != ((byte) xmY23)) {
                        i2 = xmY23 == ((char) xmY23) ? TARGET_TYPE_BYTE : CoerceLuaToJava.SCORE_WRONG_TYPE;
                    }
                    return i2 + i;
                case TARGET_TYPE_SHORT /* 2 */:
                    int xmY24 = luaValue.getXmY22();
                    if (xmY24 != ((byte) xmY24)) {
                        i2 = xmY24 == ((short) xmY24) ? TARGET_TYPE_BYTE : CoerceLuaToJava.SCORE_WRONG_TYPE;
                    }
                    return i2 + i;
                case TARGET_TYPE_INT /* 3 */:
                    long xmC0 = luaValue.getXmC0();
                    if (xmC0 == ((byte) xmC0)) {
                        i2 = TARGET_TYPE_SHORT;
                    } else if (xmC0 != ((char) xmC0) && xmC0 != ((short) xmC0)) {
                        i2 = xmC0 == ((long) ((int) xmC0)) ? TARGET_TYPE_BYTE : CoerceLuaToJava.SCORE_WRONG_TYPE;
                    }
                    return i2 + i;
                case TARGET_TYPE_LONG /* 4 */:
                    long xmC1 = luaValue.getXmC0();
                    if (xmC1 == ((byte) xmC1)) {
                        i2 = TARGET_TYPE_INT;
                    } else if (xmC1 == ((char) xmC1) || xmC1 == ((short) xmC1)) {
                        i2 = TARGET_TYPE_SHORT;
                    } else if (xmC1 != ((int) xmC1)) {
                        i2 = TARGET_TYPE_BYTE;
                    }
                    return i2 + i;
                case TARGET_TYPE_FLOAT /* 5 */:
                    return i + 1;
                case TARGET_TYPE_DOUBLE /* 6 */:
                    return i + TARGET_TYPE_SHORT;
                default:
                    return CoerceLuaToJava.SCORE_WRONG_TYPE;
            }
        }

        public String toString() {
            return "NumericCoercion(" + TYPE_NAMES[this.targetType] + ")";
        }
    }

    static final class ObjectCoercion implements Coercion {
        final Class targetType;

        ObjectCoercion(Class cls) {
            this.targetType = cls;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return null;
                case 1:
                    return luaValue.isFlag122() ? Boolean.TRUE : Boolean.FALSE;
                case 2:
                default:
                    return luaValue;
                case 3:
                    return luaValue.isXmJ1() ? new Integer(luaValue.getXmY22()) : new Double(luaValue.getDoubleValue2());
                case 4:
                    return luaValue.getIndexOf4();
                case 5:
                case 6:
                    return this.targetType.isInterface() ? LuajavaLib.createProxy(this.targetType, luaValue).touserdata() : luaValue;
                case 7:
                    return JavaBridge.optuserdata(luaValue, this.targetType, null);
            }
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 1:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, Boolean.class);
                case 2:
                default:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, luaValue.getClass());
                case 3:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, luaValue.isXmJ1() ? Integer.class : Double.class);
                case 4:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, String.class);
                case 5:
                    if (this.targetType.isInterface()) {
                        return 10;
                    }
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, LuaTable.class);
                case 6:
                    if (this.targetType.isInterface()) {
                        return 10;
                    }
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, LuaFunction.class);
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, JavaBridge.touserdata(luaValue).getClass());
            }
        }

        public String toString() {
            return "ObjectCoercion(" + this.targetType.getName() + ")";
        }
    }

    static final class StringCoercion implements Coercion {
        public static final int TARGET_TYPE_BYTES = 1;
        public static final int TARGET_TYPE_STRING = 0;
        final int targetType;

        public StringCoercion(int i) {
            this.targetType = i;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            if (luaValue.isL1()) {
                return null;
            }
            if (this.targetType == 0) {
                return luaValue.getIndexOf4();
            }
            LuaString this6 = luaValue.getThis6();
            byte[] bArr = new byte[this6.intValue26];
            this6.handleArraycopy2(0, bArr, 0, bArr.length);
            return bArr;
        }

        @Override // org.vekendian.nexus.lua.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.getIntValue13()) {
                case 0:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 4:
                    if (luaValue.getThis6().isF3()) {
                        return this.targetType == 0 ? 0 : 1;
                    }
                    if (this.targetType == 1) {
                        return 0;
                    }
                    return CoerceLuaToJava.SCORE_WRONG_TYPE;
                default:
                    return this.targetType == 0 ? CoerceLuaToJava.SCORE_WRONG_TYPE : CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "StringCoercion(" + (this.targetType == 0 ? "String" : "byte[]") + ")";
        }
    }

    static {
        Map mapSynchronizedMap = new java.util.concurrent.ConcurrentHashMap();
        COERCIONS = mapSynchronizedMap;
        BoolCoercion boolCoercion = new BoolCoercion();
        NumericCoercion numericCoercion = new NumericCoercion(0);
        NumericCoercion numericCoercion2 = new NumericCoercion(1);
        NumericCoercion numericCoercion3 = new NumericCoercion(2);
        NumericCoercion numericCoercion4 = new NumericCoercion(3);
        NumericCoercion numericCoercion5 = new NumericCoercion(4);
        NumericCoercion numericCoercion6 = new NumericCoercion(5);
        NumericCoercion numericCoercion7 = new NumericCoercion(6);
        StringCoercion stringCoercion = new StringCoercion(0);
        new StringCoercion(1);
        mapSynchronizedMap.put(Boolean.TYPE, boolCoercion);
        mapSynchronizedMap.put(Boolean.class, boolCoercion);
        mapSynchronizedMap.put(Byte.TYPE, numericCoercion);
        mapSynchronizedMap.put(Byte.class, numericCoercion);
        mapSynchronizedMap.put(Character.TYPE, numericCoercion2);
        mapSynchronizedMap.put(Character.class, numericCoercion2);
        mapSynchronizedMap.put(Short.TYPE, numericCoercion3);
        mapSynchronizedMap.put(Short.class, numericCoercion3);
        mapSynchronizedMap.put(Integer.TYPE, numericCoercion4);
        mapSynchronizedMap.put(Integer.class, numericCoercion4);
        mapSynchronizedMap.put(Long.TYPE, numericCoercion5);
        mapSynchronizedMap.put(Long.class, numericCoercion5);
        mapSynchronizedMap.put(Float.TYPE, numericCoercion6);
        mapSynchronizedMap.put(Float.class, numericCoercion6);
        mapSynchronizedMap.put(Double.TYPE, numericCoercion7);
        mapSynchronizedMap.put(Double.class, numericCoercion7);
        mapSynchronizedMap.put(String.class, stringCoercion);
    }

    public static Object coerce(LuaValue luaValue, Class cls) {
        return getCoercion(cls).coerce(luaValue);
    }

    static Coercion getCoercion(Class cls) {
        Coercion listCoercion;
        Map map = COERCIONS;
        Coercion coercion = (Coercion) map.get(cls);
        if (coercion != null) {
            return coercion;
        }
        if (cls.isArray()) {
            listCoercion = new ArrayCoercion(cls.getComponentType());
        } else if (Map.class.isAssignableFrom(cls)) {
            listCoercion = new MapCoercion(cls);
        } else {
            listCoercion = List.class.isAssignableFrom(cls) ? new ListCoercion(cls) : new ObjectCoercion(cls);
        }
        if (cls.getClassLoader() == null) {
            // Never pin a class (and its module loader) in a static cache.
            map.put(cls, listCoercion);
        }
        return listCoercion;
    }

    static final int inheritanceLevels(Class cls, Class cls2) {
        if (cls2 == null) {
            return SCORE_UNCOERCIBLE;
        }
        if (cls == cls2) {
            return 0;
        }
        int iMin = Math.min(SCORE_UNCOERCIBLE, inheritanceLevels(cls, cls2.getSuperclass()) + 1);
        for (Class<?> cls3 : cls2.getInterfaces()) {
            iMin = Math.min(iMin, inheritanceLevels(cls, cls3) + 1);
        }
        return iMin;
    }
}
