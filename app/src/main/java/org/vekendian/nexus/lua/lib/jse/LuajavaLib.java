package org.vekendian.nexus.lua.lib.jse;

import android.content.Context;
import org.vekendian.nexus.lua.JavaBridge;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaUserdata;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.lib.VarArgFunction;
import dalvik.system.DexClassLoader;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
public class LuajavaLib extends VarArgFunction {
    static final int ASTABLE = 7;
    static final int BINDCLASS = 1;
    static final int CASTOF = 12;
    static final int CREATEPROXY = 4;
    static final int GETMETHODS = 10;
    static final int INIT = 0;
    static final int INSTANCEOF = 11;
    static final int LOADDEX = 6;
    static final int LOADLIB = 5;
    static final int METHODS = 9;
    static final int METHOD_MODIFIERS_VARARGS = 128;
    static final String[] NAMES = {"bindClass", "newInstance", "new", "createProxy", "loadLib", "loadDex", "astable", "toArray", "methods", "getMethods", "instanceOf", "castOf"};
    static final int NEW = 3;
    static final int NEWINSTANCE = 2;
    static final int TOARRAY = 8;
    private int aj;

    private static final class ProxyInvocationHandler implements InvocationHandler {
        private final LuaValue lobj;

        public ProxyInvocationHandler(LuaValue luaValue) {
            this.lobj = luaValue;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            LuaValue luaValue30 = this.lobj.isG1() ? this.lobj : this.lobj.getLuaValue30(method.getName());
            if (luaValue30 == null || luaValue30.isL1()) {
                return String.valueOf(obj.getClass());
            }
            boolean z = (method.getModifiers() & LuajavaLib.METHOD_MODIFIERS_VARARGS) != 0;
            int length = objArr != null ? objArr.length : LuajavaLib.INIT;
            LuaValue[] luaValueArr = {LuaValue.LUA_VALUE6};
            if (!z) {
                luaValueArr = new LuaValue[length];
                for (int i = LuajavaLib.INIT; i < length; i++) {
                    luaValueArr[i] = CoerceJavaToLua.coerce(objArr[i]);
                }
            } else if (objArr != null) {
                int i2 = length - 1;
                Object obj2 = objArr[i2];
                int length2 = Array.getLength(obj2);
                luaValueArr = new LuaValue[i2 + length2];
                for (int i3 = LuajavaLib.INIT; i3 < i2; i3++) {
                    luaValueArr[i3] = CoerceJavaToLua.coerce(objArr[i3]);
                }
                for (int i4 = LuajavaLib.INIT; i4 < length2; i4++) {
                    luaValueArr[i4 + i2] = CoerceJavaToLua.coerce(Array.get(obj2, i4));
                }
            }
            try {
                return CoerceLuaToJava.coerce(luaValue30.invoke(luaValueArr).getThis14(), method.getReturnType());
            } catch (Exception e) {
                return CoerceLuaToJava.coerce(LuaValue.LUA_VALUE5, method.getReturnType());
            }
        }
    }

    public LuajavaLib() {
    }

    public LuajavaLib(int i) {
        this.aj = i;
    }

    public static Class VgetClass(Varargs varargs, int i) {
        try {
            Class<?> cls = Class.forName("java.lang.Class");
            if (JavaBridge.isuserdataV(varargs, i)) {
                return JavaBridge.checkuserdataV(varargs, i).getClass();
            }
            if (!varargs.isF0(i)) {
                return cls;
            }
            try {
                return Class.forName(varargs.getE(i));
            } catch (Exception e) {
                return cls;
            }
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    public static LuaValue asTable(Object obj) {
        LuaTable luaTable = new LuaTable();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = INIT; i <= length - 1; i++) {
                luaTable.handleXmE2(i + 1, asTable(Array.get(obj, i)));
            }
        } else if (obj instanceof Collection) {
            int i2 = 1;
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                luaTable.handleXmE2(i2, asTable(it.next()));
                i2++;
            }
        } else if (obj instanceof Map) {
            for (Object oEntry : ((Map) obj).entrySet()) {
                Map.Entry entry = (Map.Entry) oEntry;
                luaTable.handleXmJ2(CoerceJavaToLua.coerce(entry.getKey()), asTable(entry.getValue()));
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    luaTable.handleI2(next, asTable(jSONObject.get(next)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } else {
            if (!(obj instanceof JSONArray)) {
                return CoerceJavaToLua.coerce(obj);
            }
            JSONArray jSONArray = (JSONArray) obj;
            int length2 = jSONArray.length();
            for (int i3 = INIT; i3 < length2; i3++) {
                try {
                    luaTable.handleXmE2(i3 + 1, asTable(jSONArray.get(i3)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return luaTable;
    }

    public static LuaValue asTable(boolean z, Object obj) {
        if (z) {
            return asTable(obj);
        }
        LuaTable luaTable = new LuaTable();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = INIT; i <= length - 1; i++) {
                luaTable.handleXmE2(i + 1, CoerceJavaToLua.coerce(Array.get(obj, i)));
            }
        } else if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                luaTable.handleXmE2(1 + 1, CoerceJavaToLua.coerce(it.next()));
            }
        } else if (obj instanceof Map) {
            for (Object oEntry : ((Map) obj).entrySet()) {
                Map.Entry entry = (Map.Entry) oEntry;
                luaTable.handleXmJ2(CoerceJavaToLua.coerce(entry.getKey()), CoerceJavaToLua.coerce(entry.getValue()));
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    luaTable.handleI2(next, CoerceJavaToLua.coerce(jSONObject.get(next)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } else {
            if (!(obj instanceof JSONArray)) {
                return CoerceJavaToLua.coerce(obj);
            }
            JSONArray jSONArray = (JSONArray) obj;
            int length2 = jSONArray.length();
            for (int i2 = INIT; i2 < length2; i2++) {
                try {
                    luaTable.handleXmE2(i2, CoerceJavaToLua.coerce(jSONArray.get(i2)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return luaTable;
    }

    public static JavaClass bindClassForName(String str) throws ClassNotFoundException {
        return JavaClass.forClass(Class.forName(str));
    }

    public static Varargs castOf(Varargs varargs) {
        try {
            Object obj = JavaBridge.touserdata(varargs.getLuaValue37(1));
            Class<?> cls = VgetClass(varargs, NEWINSTANCE);
            return CoerceJavaToLua.coerce(cls.cast(obj));
        } catch (Exception e) {
            return LuaValue.LUA_VALUE5;
        }
    }

    public static LuaUserdata createProxy(Class cls, LuaValue luaValue) {
        return JavaBridge.userdataOf(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ProxyInvocationHandler(luaValue)));
    }

    public static Varargs instanceOf(Varargs varargs) {
        Class<?> clsVgetClass = VgetClass(varargs, 1);
        Class<?> clsVgetClass2 = VgetClass(varargs, NEWINSTANCE);
        boolean zIsAssignableFrom = clsVgetClass.isAssignableFrom(clsVgetClass2);
        if (zIsAssignableFrom) {
            return LuaValue.getVarargs23(LuaValue.getLuaBoolean(zIsAssignableFrom), LuaValue.getLuaString11(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(clsVgetClass.toString()).append("是").toString()).append(clsVgetClass2.toString()).toString()).append("的父类").toString()));
        }
        boolean zIsAssignableFrom2 = clsVgetClass2.isAssignableFrom(clsVgetClass);
        return zIsAssignableFrom2 ? LuaValue.getVarargs23(LuaValue.getLuaBoolean(zIsAssignableFrom2), LuaValue.getLuaString11(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(clsVgetClass2.toString()).append("是").toString()).append(clsVgetClass.toString()).toString()).append("的父类").toString())) : LuaValue.getVarargs23(LuaValue.getLuaBoolean(zIsAssignableFrom2), LuaValue.getLuaString11(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(clsVgetClass2.toString()).append("与").toString()).append(clsVgetClass.toString()).toString()).append("没有继承与被继承关系").toString()));
    }

    public static LuaValue toArray(LuaTable luaTable, String str) {
        int i = INIT;
        int intValue262 = luaTable.getIntValue262();
        if (str.equals("int")) {
            int[] iArr = new int[intValue262];
            while (i < intValue262) {
                iArr[i] = luaTable.getXmC32(i + 1).getXmA0();
                i++;
            }
            return CoerceJavaToLua.coerce(iArr);
        }
        if (str.equals("boolean")) {
            boolean[] zArr = new boolean[intValue262];
            while (i < intValue262) {
                zArr[i] = luaTable.getXmC32(i + 1).isFlag12();
                i++;
            }
            return CoerceJavaToLua.coerce(zArr);
        }
        if (str.equals("long")) {
            long[] jArr = new long[intValue262];
            while (i < intValue262) {
                jArr[i] = luaTable.getXmC32(i + 1).getXmC0();
                i++;
            }
            return CoerceJavaToLua.coerce(jArr);
        }
        if (str.equals("double")) {
            double[] dArr = new double[intValue262];
            while (i < intValue262) {
                dArr[i] = luaTable.getXmC32(i + 1).getDoubleValue();
                i++;
            }
            return CoerceJavaToLua.coerce(dArr);
        }
        if (str.equals("float")) {
            float[] fArr = new float[intValue262];
            while (i < intValue262) {
                fArr[i] = (float) luaTable.getXmC32(i + 1).getDoubleValue();
                i++;
            }
            return CoerceJavaToLua.coerce(fArr);
        }
        if (str.equals("char")) {
            char[] cArr = new char[intValue262];
            while (i < intValue262) {
                cArr[i] = (char) luaTable.getXmC32(i + 1).getXmA0();
                i++;
            }
            return CoerceJavaToLua.coerce(cArr);
        }
        if (str.equals("byte")) {
            byte[] bArr = new byte[intValue262];
            while (i < intValue262) {
                bArr[i] = (byte) luaTable.getXmC32(i + 1).getXmA0();
                i++;
            }
            return CoerceJavaToLua.coerce(bArr);
        }
        if (str.equals("string")) {
            String[] strArr = new String[intValue262];
            while (i < intValue262) {
                strArr[i] = luaTable.getXmC32(i + 1).getXmB0();
                i++;
            }
            return CoerceJavaToLua.coerce(strArr);
        }
        if (str.equals("short")) {
            short[] sArr = new short[intValue262];
            while (i < intValue262) {
                sArr[i] = (short) luaTable.getXmC32(i + 1).getXmA0();
                i++;
            }
            return CoerceJavaToLua.coerce(sArr);
        }
        if (str.equals("object")) {
            Object[] objArr = new Object[intValue262];
            while (i < intValue262) {
                objArr[i] = CoerceLuaToJava.coerce(luaTable.getXmC32(i + 1), Object.class);
                i++;
            }
            return CoerceJavaToLua.coerce(objArr);
        }
        LuaValue[] luaValueArr = new LuaValue[intValue262];
        while (i < intValue262) {
            luaValueArr[i] = luaTable.getXmC32(i + 1);
            i++;
        }
        return CoerceJavaToLua.coerce(luaValueArr);
    }

    protected void a(LuaValue luaValue, Class cls, String[] strArr, int i) {
        for (int i2 = INIT; i2 < strArr.length; i2++) {
            luaValue.handleI2(strArr[i2], new LuajavaLib(i + i2));
        }
    }

    protected Class<?> classForName(String str) throws ClassNotFoundException {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            Class<?> clsClassForNameInDexes = JavaBridge.classForNameInDexes(str);
            if (clsClassForNameInDexes != null) {
                return clsClassForNameInDexes;
            }
            throw e;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    public Varargs invoke(Varargs varargs) throws LuaValueException {
        try {
            try {
                int i = this.aj;
                switch (i) {
                    case INIT /* 0 */:
                        LuaValue luaValue37 = varargs.getLuaValue37(NEWINSTANCE);
                        LuaTable luaTable = new LuaTable();
                        a(luaTable, getClass(), NAMES, 1);
                        luaValue37.handleI2("luajava", luaTable);
                        luaValue37.getLuaValue30("package").getLuaValue30("loaded").handleI2("luajava", luaTable);
                        luaValue37.handleI2("byte", JavaClass.forClass(Byte.TYPE));
                        luaValue37.handleI2("char", JavaClass.forClass(Character.TYPE));
                        luaValue37.handleI2("short", JavaClass.forClass(Short.TYPE));
                        luaValue37.handleI2("int", JavaClass.forClass(Integer.TYPE));
                        luaValue37.handleI2("long", JavaClass.forClass(Long.TYPE));
                        luaValue37.handleI2("float", JavaClass.forClass(Float.TYPE));
                        luaValue37.handleI2("double", JavaClass.forClass(Double.TYPE));
                        return luaTable;
                    case 1:
                        return JavaClass.forClass(classForName(varargs.getE(1)));
                    case NEWINSTANCE /* 2 */:
                    case NEW /* 3 */:
                        LuaValue luaValue38 = varargs.getLuaValue37(1);
                        return JavaClass.forClass(this.aj == NEWINSTANCE ? classForName(luaValue38.getIndexOf4()) : (Class) JavaBridge.checkuserdata(luaValue38, Class.class)).getConstructor().invoke(varargs.getVarargs29(NEWINSTANCE));
                    case CREATEPROXY /* 4 */:
                        int u = varargs.getU() - 1;
                        if (u <= 0) {
                            throw new LuaValueException("no interfaces");
                        }
                        LuaTable luaTable9 = varargs.getLuaTable9(u + 1);
                        Class[] clsArr = new Class[u];
                        for (int i2 = INIT; i2 < u; i2++) {
                            clsArr[i2] = classForName(varargs.getE(i2 + 1));
                        }
                        return JavaBridge.userdataOf(Proxy.newProxyInstance(clsArr[INIT].getClassLoader(), clsArr, new ProxyInvocationHandler(luaTable9)));
                    case LOADLIB /* 5 */:
                        String e = varargs.getE(1);
                        String e2 = varargs.getE(NEWINSTANCE);
                        Class<?> clsClassForName = classForName(e);
                        Object objInvoke = clsClassForName.getMethod(e2, new Class[INIT]).invoke(clsClassForName, new Object[INIT]);
                        return objInvoke instanceof LuaValue ? (LuaValue) objInvoke : LuaValue.LUA_VALUE5;
                    case LOADDEX /* 6 */:
                        try {
                            DexClassLoader loader = new DexClassLoader(varargs.getE(1), varargs.getE(NEWINSTANCE), (String) null, ((Context) JavaBridge.checkuserdataV(varargs, NEW)).getClassLoader());
                            JavaBridge.registerDex(loader);
                            return CoerceJavaToLua.coerce(loader);
                        } catch (Exception e3) {
                            return LuaValue.LUA_VALUE5;
                        }
                    case ASTABLE /* 7 */:
                        return asTable(JavaBridge.checkuserdataV(varargs, 1));
                    case TOARRAY /* 8 */:
                        return toArray(varargs.getLuaTable9(1), varargs.getE(NEWINSTANCE));
                    case METHODS /* 9 */:
                    case GETMETHODS /* 10 */:
                        LuaTable luaTable2 = new LuaTable();
                        Method[] methods = classForName(varargs.getE(1)).getMethods();
                        for (int mi = 0; mi < methods.length; mi++) {
                            luaTable2.handleXmY1(mi + 1, LuaValue.getLuaString11(methods[mi].toString()));
                        }
                        return luaTable2;
                    case INSTANCEOF /* 11 */:
                        return instanceOf(varargs);
                    case CASTOF /* 12 */:
                        return castOf(varargs);
                    default:
                        throw new LuaValueException("not yet supported: " + this);
                }
            } catch (Exception e4) {
                throw new LuaValueException(e4);
            }
        } catch (LuaValueException e5) {
            throw e5;
        } catch (Throwable e6) {
            throw new LuaValueException(e6);
        }
    }
}
