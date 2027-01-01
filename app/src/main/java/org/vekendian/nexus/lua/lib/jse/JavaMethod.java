package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.script.Script;
import org.vekendian.nexus.lua.JavaBridge;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.vekendian.nexus.modules.JavaGuiCleanup;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
class JavaMethod extends JavaMember {
    static final Map methods = Collections.synchronizedMap(new HashMap());
    final Method method;
    private final Class<?> returnType;
    public LuaValue uservalue;

    static class Overload extends LuaFunction {
        final JavaMethod[] methods;
        public LuaValue uservalue;

        Overload(JavaMethod[] javaMethodArr) {
            this.methods = javaMethodArr;
        }

        private LuaValue invokeBestMethod(Object obj, Varargs varargs) {
            JavaMethod javaMethod = null;
            int i = CoerceLuaToJava.SCORE_UNCOERCIBLE;
            int i2 = 0;
            while (true) {
                JavaMethod[] javaMethodArr = this.methods;
                if (i2 >= javaMethodArr.length) {
                    break;
                }
                int iScore = javaMethodArr[i2].score(varargs);
                if (iScore < i) {
                    i = iScore;
                    javaMethod = this.methods[i2];
                    if (i == 0) {
                        break;
                    }
                }
                i2++;
            }
            if (javaMethod == null) {
                LuaValue.getLuaValue19("no coercible public method");
            }
            javaMethod.setuservalue(this.uservalue);
            return javaMethod.invokeMethod(obj, varargs);
        }

        public Varargs a(LuaValue[] luaValueArr) {
            return invoke(LuaValue.getVarargs24(luaValueArr));
        }

        public LuaValue call() {
            return invokeBestMethod(JavaBridge.touserdata(this.uservalue), LuaValue.LUA_VALUE6);
        }

        public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = this.uservalue;
            return luaValue != luaValue2 ? invokeBestMethod(JavaBridge.touserdata(luaValue2), luaValue) : invokeBestMethod(JavaBridge.touserdata(luaValue2), LuaValue.LUA_VALUE6);
        }

        public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            LuaValue luaValue3 = this.uservalue;
            return invokeBestMethod(JavaBridge.touserdata(luaValue3), luaValue != luaValue3 ? LuaValue.getVarargs23(luaValue, luaValue2) : luaValue2);
        }

        public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
            LuaValue luaValue4 = this.uservalue;
            return invokeBestMethod(JavaBridge.touserdata(luaValue4), luaValue != luaValue4 ? LuaValue.getVarargs22(luaValue, luaValue2, luaValue3) : LuaValue.getVarargs23(luaValue2, luaValue3));
        }

        public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = this.uservalue;
            if (varargs.getU() > 0 && varargs.getLuaValue37(1) == luaValue) {
                varargs = varargs.getVarargs29(2);
            }
            return invokeBestMethod(JavaBridge.touserdata(luaValue), varargs);
        }

        public void setuservalue(LuaValue luaValue) {
            this.uservalue = luaValue;
        }
    }

    private JavaMethod(Method method) {
        super(method.getParameterTypes(), method.getModifiers());
        this.method = method;
        this.returnType = method.getReturnType();
        try {
            if (method.isAccessible()) {
                return;
            }
            method.setAccessible(true);
        } catch (SecurityException e) {
        }
    }

    static JavaMethod forMethod(Method method) {
        Map map = methods;
        JavaMethod javaMethod = (JavaMethod) map.get(method);
        if (javaMethod != null) {
            return javaMethod;
        }
        JavaMethod javaMethod2 = new JavaMethod(method);
        map.put(method, javaMethod2);
        return javaMethod2;
    }

    static LuaFunction forMethods(JavaMethod[] javaMethodArr) {
        return new Overload(javaMethodArr);
    }

    public Varargs a(LuaValue[] luaValueArr) {
        return invoke(LuaValue.getVarargs24(luaValueArr));
    }

    public LuaValue call() {
        return invokeMethod(JavaBridge.touserdata(this.uservalue), LuaValue.LUA_VALUE6);
    }

    public LuaValue call(LuaValue luaValue) {
        LuaValue luaValue2 = this.uservalue;
        return luaValue != luaValue2 ? invokeMethod(JavaBridge.touserdata(luaValue2), luaValue) : invokeMethod(JavaBridge.touserdata(luaValue2), LuaValue.LUA_VALUE6);
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        LuaValue luaValue3 = this.uservalue;
        return invokeMethod(JavaBridge.touserdata(luaValue3), luaValue != luaValue3 ? LuaValue.getVarargs23(luaValue, luaValue2) : luaValue2);
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        LuaValue luaValue4 = this.uservalue;
        return invokeMethod(JavaBridge.touserdata(luaValue4), luaValue != luaValue4 ? LuaValue.getVarargs22(luaValue, luaValue2, luaValue3) : LuaValue.getVarargs23(luaValue2, luaValue3));
    }

    public Varargs invoke(Varargs varargs) {
        LuaValue luaValue = this.uservalue;
        if (varargs.getU() > 0 && varargs.getLuaValue37(1) == luaValue) {
            varargs = varargs.getVarargs29(2);
        }
        return invokeMethod(JavaBridge.touserdata(luaValue), varargs);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    LuaValue invokeMethod(Object obj, Varargs varargs) throws LuaValueException {
        Object[] objArrConvertArgs = convertArgs(varargs);
        if (this.method.getName().equals("addView") && objArrConvertArgs != null) {
            synchronized (Script.class) {
                ArrayList arrayList = Script.s2;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Script.s2 = arrayList;
                }
                arrayList.add(new Object[]{obj, objArrConvertArgs[0], JavaGuiCleanup.currentOwner()});
            }
        }
        try {
            if (this.returnType != Void.TYPE) {
                return CoerceJavaToLua.coerce(this.method.invoke(obj, objArrConvertArgs));
            }
            this.method.invoke(obj, objArrConvertArgs);
            return this.uservalue;
        } catch (InvocationTargetException e) {
            throw new LuaValueException(e.getTargetException());
        } catch (Exception e2) {
            e2.printStackTrace();
            return LuaValue.getLuaValue19("coercion error " + e2);
        }
    }

    public void setuservalue(LuaValue luaValue) {
        this.uservalue = luaValue;
    }
}
