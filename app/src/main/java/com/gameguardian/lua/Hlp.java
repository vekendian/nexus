package com.gameguardian.lua;

import com.gameguardian.lua.lib.jse.CoerceJavaToLua;
import dalvik.system.DexClassLoader;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
public class Hlp {
    public static Globals G;
    public static LuaTable mt = new LuaTable();
    public static ArrayList dexes = new ArrayList();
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
        if (!dexes.isEmpty()) {
            for (int size = dexes.size() - 1; size >= 0; size--) {
                try {
                    Class clsLoadClass = ((DexClassLoader) dexes.get(size)).loadClass(str);
                    imported.put(str, clsLoadClass);
                    LuaValue luaValueCoerce = CoerceJavaToLua.coerce(clsLoadClass);
                    At(clsLoadClass.getName(), luaValueCoerce);
                    return luaValueCoerce;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        if (imported.isEmpty() || !imported.containsKey(str)) {
            try {
                Class<?> cls = Class.forName(str);
                imported.put(str, cls);
                LuaValue luaValueCoerce2 = CoerceJavaToLua.coerce(cls);
                At(cls.getName(), luaValueCoerce2);
                return luaValueCoerce2;
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            }
        } else {
            Class cls2 = (Class) imported.get(str);
            if (cls2 != null) {
                LuaValue luaValueCoerce3 = CoerceJavaToLua.coerce(cls2);
                At(cls2.getName(), luaValueCoerce3);
                return luaValueCoerce3;
            }
            try {
                Class<?> cls3 = Class.forName(str);
                imported.put(str, cls3);
                LuaValue luaValueCoerce4 = CoerceJavaToLua.coerce(cls3);
                At(cls3.getName(), luaValueCoerce4);
                return luaValueCoerce4;
            } catch (ClassNotFoundException e3) {
                e3.printStackTrace();
            }
        }
        return LuaValue.LUA_VALUE5;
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
            if (cls.isAssignableFrom(luaUserdata.m_instance.getClass())) {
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
        for (int size = dexes.size() - 1; size >= 0; size--) {
            try {
                return ((ClassLoader) dexes.get(size)).loadClass(str);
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
            if (cls.isAssignableFrom(luaUserdata.m_instance.getClass())) {
                return luaUserdata.m_instance;
            }
        }
        LuaValue.getLuaValue19(cls.getName());
        return null;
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
        if (classLoader == null || dexes.contains(classLoader)) {
            return;
        }
        dexes.add(classLoader);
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
