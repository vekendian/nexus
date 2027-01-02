package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.LuaDouble;
import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
public class CoerceJavaToLua {
    static final Map COERCIONS;
    static final Coercion arrayCoercion;
    static final Coercion instanceCoercion;
    static final Coercion luaCoercion;

    private static final class ArrayCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return new JavaArray(obj);
        }
    }

    private static final class BoolCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return ((Boolean) obj).booleanValue() ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
        }
    }

    private static final class CharCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaLong.getXmI2(((Character) obj).charValue());
        }
    }

    private static final class ClassCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return JavaClass.forClass((Class) obj);
        }
    }

    interface Coercion {
        LuaValue coerce(Object obj);
    }

    private static final class DoubleCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaDouble.getLuaNumber(((Number) obj).doubleValue());
        }
    }

    private static final class InstanceCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return new JavaInstance(obj);
        }
    }

    private static final class IntCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaLong.getXmI2(((Number) obj).intValue());
        }
    }

    private static final class LuaCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return (LuaValue) obj;
        }
    }

    private static final class StringCoercion implements Coercion {
        @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaString.getBytes(obj.toString());
        }
    }

    static {
        java.util.concurrent.ConcurrentHashMap map =
                new java.util.concurrent.ConcurrentHashMap();
        COERCIONS = map;
        BoolCoercion boolCoercion = new BoolCoercion();
        IntCoercion intCoercion = new IntCoercion();
        CharCoercion charCoercion = new CharCoercion();
        DoubleCoercion doubleCoercion = new DoubleCoercion();
        StringCoercion stringCoercion = new StringCoercion();
        ClassCoercion classCoercion = new ClassCoercion();
        map.put(Boolean.class, boolCoercion);
        map.put(Byte.class, intCoercion);
        map.put(Character.class, charCoercion);
        map.put(Short.class, intCoercion);
        map.put(Integer.class, intCoercion);
        map.put(Long.class, doubleCoercion);
        map.put(Float.class, doubleCoercion);
        map.put(Double.class, doubleCoercion);
        map.put(String.class, stringCoercion);
        map.put(Class.class, classCoercion);
        instanceCoercion = new InstanceCoercion();
        arrayCoercion = new ArrayCoercion();
        luaCoercion = new LuaCoercion();
    }

    public static LuaValue coerce(Object obj) {
        Coercion coercion;
        if (obj == null) {
            return LuaValue.LUA_VALUE5;
        }
        Class<?> cls = obj.getClass();
        Map map = COERCIONS;
        Coercion coercion2 = (Coercion) map.get(cls);
        if (coercion2 == null) {
            if (cls.isArray()) {
                coercion = arrayCoercion;
            } else {
                coercion = obj instanceof LuaValue ? luaCoercion : instanceCoercion;
            }
            coercion2 = coercion;
            // Only bootstrap classes are cached: caching classes from an app
            // or module loader would pin that loader for the process lifetime.
            if (cls.getClassLoader() == null) {
                map.put(cls, coercion2);
            }
        }
        return coercion2.coerce(obj);
    }
}
