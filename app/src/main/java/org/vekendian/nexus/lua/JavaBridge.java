package org.vekendian.nexus.lua;

import org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua;
import dalvik.system.DexClassLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
public class JavaBridge {
    public static Globals G;
    public static LuaTable mt = new LuaTable();
    /** Weak so a module loader the registry has released can be collected. */
    public static ArrayList dexes = new ArrayList();
    /** Class name -> WeakReference<Class>; classes keep their loader alive. */
    public static HashMap imported = new HashMap();

    public static void At(String str, LuaValue luaValue) {
        String[] strArrSplit = str.split("[.]");
        int length = strArrSplit.length;
        if (length != 0) {
            if (length == 1) {
                G.handleXmJ2(LuaValue.getLuaString11(strArrSplit[0]), luaValue);
                return;
            }
            LuaValue[] luaValueArr = new LuaValue[length];
            luaValueArr[0] = G;
            for (int i = 1; i < length; i++) {
                LuaValue luaValue2 = luaValueArr[i - 1];
                LuaString luaString11 = LuaValue.getLuaString11(strArrSplit[i - 1]);
                LuaValue xmU0 = luaValue2.getXmU0(luaString11);
                if (xmU0 == LuaValue.LUA_VALUE5) {
                    xmU0 = new LuaTable();
                    luaValue2.handleXmJ2(luaString11, xmU0);
                }
                luaValueArr[i] = xmU0;
            }
            luaValueArr[length - 1].handleXmJ2(LuaValue.getLuaString11(strArrSplit[length - 1]), luaValue);
        }
    }

    public static LuaValue ImportExecute(String str) {
        ClassLoader[] loaders = liveDexes();
        for (int i = loaders.length - 1; i >= 0; i--) {
            try {
                Class<?> cls = loaders[i].loadClass(str);
                imported.put(str, new WeakReference<Class>(cls));
                LuaValue coerced = CoerceJavaToLua.coerce(cls);
                At(cls.getName(), coerced);
                return coerced;
            } catch (Throwable ignored) {
            }
        }
        Class<?> cls = importedClass(str);
        if (cls == null) {
            try {
                cls = Class.forName(str);
                imported.put(str, new WeakReference<Class>(cls));
            } catch (ClassNotFoundException e2) {
                return LuaValue.LUA_VALUE5;
            }
        }
        LuaValue coerced = CoerceJavaToLua.coerce(cls);
        At(cls.getName(), coerced);
        return coerced;
    }

    private static Class<?> importedClass(String str) {
        Object ref = imported.get(str);
        if (ref instanceof WeakReference) {
            return (Class<?>) ((WeakReference) ref).get();
        }
        return null;
    }

    /** Strong snapshot of the still-live dex loaders; dead refs are pruned. */
    private static ClassLoader[] liveDexes() {
        ArrayList out = new ArrayList();
        Iterator it = dexes.iterator();
        while (it.hasNext()) {
            Object ref = it.next();
            Object loader = ref instanceof WeakReference ? ((WeakReference) ref).get() : ref;
            if (loader == null) {
                it.remove();
            } else {
                out.add(loader);
            }
        }
        return (ClassLoader[]) out.toArray(new ClassLoader[out.size()]);
    }

    public static Object checkuserdata(LuaValue luaValue) {
        if (luaValue instanceof LuaUserdata) {
            return ((LuaUserdata) luaValue).m_instance;
        }
        LuaValue.getLuaValue19("userdata expected");
        return null;
    }

    public static Object checkuserdata(LuaValue luaValue, Class cls) {
        if (luaValue instanceof LuaUserdata) {
            LuaUserdata luaUserdata = (LuaUserdata) luaValue;
            if (luaUserdata.m_instance != null
                    && cls.isAssignableFrom(luaUserdata.m_instance.getClass())) {
                return luaUserdata.m_instance;
            }
        }
        LuaValue.getLuaValue19(cls.getName());
        return null;
    }

    public static Object checkuserdataV(Varargs varargs, int i) {
        return checkuserdata(varargs.getLuaValue37(i));
    }

    public static Class classForNameInDexes(String str) {
        ClassLoader[] loaders = liveDexes();
        for (int i = loaders.length - 1; i >= 0; i--) {
            try {
                return loaders[i].loadClass(str);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static boolean eqmtcall(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3, LuaValue luaValue4) {
        LuaValue xmV1 = luaValue2.getXmV1(LuaValue.LUA_STRING46);
        if (xmV1.isL1()) {
            xmV1 = luaValue4.getXmV1(LuaValue.LUA_STRING46);
        }
        if (xmV1.isL1()) {
            return false;
        }
        return xmV1.call(luaValue, luaValue3).isFlag122();
    }

    public static Varargs invoke1(LuaValue luaValue, LuaValue luaValue2) {
        return luaValue.invoke(luaValue2, LuaValue.LUA_VALUE6);
    }

    public static boolean isuserdata(LuaValue luaValue) {
        return luaValue instanceof LuaUserdata;
    }

    public static boolean isuserdataV(Varargs varargs, int i) {
        return varargs.getLuaValue37(i) instanceof LuaUserdata;
    }

    public static Object optuserdata(LuaValue luaValue, Class cls, Object obj) {
        if (luaValue instanceof LuaUserdata) {
            LuaUserdata luaUserdata = (LuaUserdata) luaValue;
            if (luaUserdata.m_instance != null
                    && cls.isAssignableFrom(luaUserdata.m_instance.getClass())) {
                return luaUserdata.m_instance;
            }
        }
        return obj;
    }

    public static boolean raweq(LuaValue luaValue, LuaUserdata luaUserdata) {
        if (!(luaValue instanceof LuaUserdata)) {
            return false;
        }
        if (luaValue == luaUserdata) {
            return true;
        }
        LuaUserdata luaUserdata2 = (LuaUserdata) luaValue;
        return luaUserdata2.m_metatable == luaUserdata.m_metatable && luaUserdata2.m_instance.equals(luaUserdata.m_instance);
    }

    public static void registerDex(ClassLoader classLoader) {
        if (classLoader == null) {
            return;
        }
        ClassLoader[] live = liveDexes();
        for (int i = 0; i < live.length; i++) {
            if (live[i] == classLoader) {
                return;
            }
        }
        dexes.add(new WeakReference(classLoader));
    }

    /** Drops a released module loader and every class it resolved. */
    public static void unregisterDex(ClassLoader classLoader) {
        if (classLoader == null) {
            return;
        }
        Iterator it = dexes.iterator();
        while (it.hasNext()) {
            Object ref = it.next();
            Object loader = ref instanceof WeakReference ? ((WeakReference) ref).get() : ref;
            if (loader == null || loader == classLoader) {
                it.remove();
            }
        }
        Iterator entries = imported.entrySet().iterator();
        while (entries.hasNext()) {
            Object value = ((java.util.Map.Entry) entries.next()).getValue();
            Class<?> cls = value instanceof WeakReference ? (Class<?>) ((WeakReference) value).get() : null;
            if (cls == null || cls.getClassLoader() == classLoader) {
                entries.remove();
            }
        }
    }

    public static Object touserdata(LuaValue luaValue) {
        if (luaValue instanceof LuaUserdata) {
            return ((LuaUserdata) luaValue).m_instance;
        }
        return null;
    }

    public static LuaUserdata userdataOf(Object obj) {
        return new LuaUserdata(obj);
    }

    public static String zq(int i) {
        return "(Invalid resource id " + i + ")";
    }


}
