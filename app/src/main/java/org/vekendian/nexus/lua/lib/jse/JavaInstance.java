package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.JavaBridge;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaUserdata;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
class JavaInstance extends LuaUserdata {
    private static final int TYPE_CLASS = 3;
    private static final int TYPE_GETFILED = 1;
    private static final int TYPE_GETTER = 4;
    private static final int TYPE_GETVALUE = 5;
    private static final int TYPE_METHOD = 2;
    private static final int TYPE_SETFIELD = 6;
    private static final int TYPE_SETLISTENER = 9;
    private static final int TYPE_SETTER = 7;
    private static final int TYPE_SETVALUE = 8;
    JavaClass jclass;
    private HashMap<LuaValue, LuaValue> vs;
    private static HashMap<JavaInstance, HashMap<LuaValue, LuaValue>> values = new HashMap<>();
    static final LuaValue CLASS = LuaValue.getLuaString11("class");

    JavaInstance(Object obj) {
        super(obj);
    }

    private boolean javaSetListener(String str, LuaValue luaValue) {
        JavaMethod method = (JavaMethod) this.jclass.getMethod(CoerceJavaToLua.coerce("setOn" + str.substring(TYPE_METHOD) + "Listener"));
        if (method == null) {
            return false;
        }
        LuaTable luaTable = new LuaTable();
        luaTable.handleI2(str, luaValue);
        Class<?>[] parameterTypes = method.method.getParameterTypes();
        method.setuservalue(this);
        method.call(LuajavaLib.createProxy(parameterTypes[0], luaTable));
        return true;
    }

    @Override // org.vekendian.nexus.lua.LuaUserdata
    public Varargs A(LuaValue luaValue) {
        if (this.m_instance instanceof Map) {
            Map map = (Map) this.m_instance;
            Set setKeySet = map.keySet();
            Object objCoerce = CoerceLuaToJava.coerce(luaValue, Object.class);
            for (Object obj : setKeySet) {
                if (objCoerce == null || objCoerce.equals(obj)) {
                    return LuaValue.getVarargs24(new LuaValue[]{CoerceJavaToLua.coerce(obj), CoerceJavaToLua.coerce(map.get(obj))});
                }
            }
        } else if (this.m_instance instanceof List) {
            List list = (List) this.m_instance;
            int xmY22 = luaValue.isL1() ? 0 : luaValue.getXmY22() + 1;
            return xmY22 >= list.size() ? LuaValue.LUA_VALUE5 : LuaValue.getVarargs24(new LuaValue[]{CoerceJavaToLua.coerce(Integer.valueOf(xmY22)), CoerceJavaToLua.coerce(list.get(xmY22))});
        }
        return super.A(luaValue);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    @Override // org.vekendian.nexus.lua.LuaUserdata
    public LuaValue getXmU0(LuaValue luaValue) throws LuaValueException {
        LuaValue method;
        Field field;
        Class innerClass;
        if (this.jclass == null) {
            this.jclass = JavaClass.forClass(this.m_instance.getClass());
        }
        LuaValue luaValue2 = this.jclass.finalValueCache.get(luaValue);
        if (luaValue2 != null) {
            return luaValue2;
        }
        Integer num = this.jclass.typeCache.get(luaValue);
        int iIntValue = num != null ? num.intValue() : 0;
        if ((iIntValue == 0 || iIntValue == TYPE_METHOD) && (method = this.jclass.getMethod(luaValue)) != null) {
            if (iIntValue == 0) {
                this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_METHOD));
            }
            method.setuservalue(this);
            return method;
        }
        if ((iIntValue == 0 || iIntValue == 1) && (field = this.jclass.getField(luaValue)) != null) {
            try {
                return CoerceJavaToLua.coerce(field.get(this.m_instance));
            } catch (Exception e) {
                throw new LuaValueException(e);
            }
        }
        if ((iIntValue == 0 || iIntValue == TYPE_CLASS) && (this.m_instance instanceof Class) && (innerClass = this.jclass.getInnerClass(luaValue)) != null) {
            if (iIntValue == 0) {
                this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_CLASS));
            }
            JavaClass javaClassForClass = JavaClass.forClass(innerClass);
            if (Modifier.isStatic(innerClass.getModifiers())) {
                this.jclass.finalValueCache.put(luaValue, javaClassForClass);
            }
            return javaClassForClass;
        }
        if (iIntValue == 0 || iIntValue == TYPE_GETTER) {
            LuaValue method2 = this.jclass.getterCache.get(luaValue);
            if (method2 == null) {
                String indexOf4 = luaValue.getIndexOf4();
                if (indexOf4.equals("class")) {
                    return CoerceJavaToLua.coerce(this.m_instance.getClass());
                }
                if (Character.isLowerCase(indexOf4.charAt(0))) {
                    indexOf4 = Character.toUpperCase(indexOf4.charAt(0)) + indexOf4.substring(1);
                }
                method2 = this.jclass.getMethod(CoerceJavaToLua.coerce("get" + indexOf4));
                if (method2 == null) {
                    method2 = this.jclass.getMethod(CoerceJavaToLua.coerce("is" + indexOf4));
                }
            }
            if (method2 != null) {
                if (iIntValue == 0) {
                    this.jclass.getterCache.put(luaValue, method2);
                    this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_GETTER));
                }
                method2.setuservalue(this);
                return method2.call();
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_GETVALUE) {
            if (this.m_instance instanceof Map) {
                Map map = (Map) this.m_instance;
                if (iIntValue == 0) {
                    this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_GETVALUE));
                }
                return CoerceJavaToLua.coerce(map.get(CoerceLuaToJava.coerce(luaValue, Object.class)));
            }
            if (this.m_instance instanceof List) {
                if (iIntValue == 0) {
                    this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_GETVALUE));
                }
                return CoerceJavaToLua.coerce(((List) this.m_instance).get(luaValue.getXmA0()));
            }
        }
        HashMap<LuaValue, LuaValue> map2 = this.vs;
        if (map2 == null) {
            HashMap<JavaInstance, HashMap<LuaValue, LuaValue>> map3 = values;
            if (map3.containsKey(this)) {
                HashMap<LuaValue, LuaValue> map4 = map3.get(this);
                this.vs = map4;
                if (map4 != null && map4.containsKey(luaValue)) {
                    return this.vs.get(luaValue);
                }
            }
        } else if (map2.containsKey(luaValue)) {
            return this.vs.get(luaValue);
        }
        HashMap<JavaInstance, HashMap<LuaValue, LuaValue>> map5 = values;
        if (map5.containsKey(this.jclass)) {
            JavaClass javaClass = this.jclass;
            HashMap<LuaValue, LuaValue> map6 = map5.get(javaClass);
            if (javaClass != null && map6.containsKey(luaValue)) {
                return map6.get(luaValue);
            }
        }
        if (!luaValue.isXmX0(CLASS)) {
            return super.getXmU0(luaValue);
        }
        this.jclass.finalValueCache.put(luaValue, this.jclass);
        return this.jclass;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    public LuaValue _getField(LuaValue luaValue) throws LuaValueException {
        if (this.jclass == null) {
            this.jclass = JavaClass.forClass(this.m_instance.getClass());
        }
        Field field = this.jclass.getField(luaValue);
        if (field == null) {
            return getXmU0(luaValue);
        }
        try {
            return CoerceJavaToLua.coerce(field.get(this.m_instance));
        } catch (Exception e) {
            throw new LuaValueException(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    public LuaValue call(LuaValue luaValue) throws LuaValueException {
        if (!luaValue.isXmO1()) {
            return super.call(luaValue);
        }
        LuaValue this14 = LuaValue.LUA_VALUE5;
        while (true) {
            Varargs varargsInvoke1 = JavaBridge.invoke1(luaValue, this14);
            if (varargsInvoke1.isF0(1)) {
                return this;
            }
            this14 = varargsInvoke1.getThis14();
            handleXmJ2(this14, varargsInvoke1.getLuaValue37(TYPE_METHOD));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    public Varargs invoke(Varargs varargs) throws LuaValueException {
        if (varargs.getU() == 1) {
            LuaValue this14 = varargs.getThis14();
            if (this14.isXmO1()) {
                LuaValue this15 = LuaValue.LUA_VALUE5;
                while (true) {
                    Varargs varargsInvoke1 = JavaBridge.invoke1(this14, this15);
                    if (varargsInvoke1.isF0(1)) {
                        return this;
                    }
                    this15 = varargsInvoke1.getThis14();
                    handleXmJ2(this15, varargsInvoke1.getLuaValue37(TYPE_METHOD));
                }
            }
        }
        return super.invoke(varargs);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    @Override // org.vekendian.nexus.lua.LuaUserdata
    public void handleXmJ2(LuaValue luaValue, LuaValue luaValue2) throws LuaValueException {
        Field field;
        if (this.jclass == null) {
            this.jclass = JavaClass.forClass(this.m_instance.getClass());
        }
        Integer num = this.jclass.setTypeCache.get(luaValue);
        int iIntValue = num != null ? num.intValue() : 0;
        if ((iIntValue == 0 || iIntValue == TYPE_SETFIELD) && (field = this.jclass.getField(luaValue)) != null) {
            if (iIntValue == 0) {
                this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETFIELD));
            }
            try {
                field.set(this.m_instance, CoerceLuaToJava.coerce(luaValue2, field.getType()));
                return;
            } catch (Exception e) {
                throw new LuaValueException(e);
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_SETTER) {
            LuaValue method = this.jclass.setterCache.get(luaValue);
            if (method == null) {
                String indexOf4 = luaValue.getIndexOf4();
                if (Character.isLowerCase(indexOf4.charAt(0))) {
                    indexOf4 = Character.toUpperCase(indexOf4.charAt(0)) + indexOf4.substring(1);
                }
                method = this.jclass.getMethod(CoerceJavaToLua.coerce("set" + indexOf4));
            }
            if (method != null) {
                if (iIntValue == 0) {
                    this.jclass.setterCache.put(luaValue, method);
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETTER));
                }
                method.setuservalue(this);
                method.call(luaValue2);
                return;
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_SETLISTENER) {
            String indexOf5 = luaValue.getIndexOf4();
            if (indexOf5.length() > TYPE_METHOD && indexOf5.substring(0, TYPE_METHOD).equals("on") && luaValue2.isG1() && javaSetListener(indexOf5, luaValue2)) {
                if (iIntValue == 0) {
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETLISTENER));
                    return;
                }
                return;
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_SETVALUE) {
            if (this.m_instance instanceof Map) {
                Map map = (Map) this.m_instance;
                if (iIntValue == 0) {
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETVALUE));
                }
                CoerceJavaToLua.coerce(map.put(CoerceLuaToJava.coerce(luaValue, Object.class), CoerceLuaToJava.coerce(luaValue2, Object.class)));
                return;
            }
            if (this.m_instance instanceof List) {
                if (iIntValue == 0) {
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETVALUE));
                }
                CoerceJavaToLua.coerce(((List) this.m_instance).set(luaValue.getXmA0(), CoerceLuaToJava.coerce(luaValue2, Object.class)));
                return;
            }
        }
        if (this.vs == null) {
            if (values.containsKey(this)) {
                this.vs = values.get(this);
            } else {
                HashMap<LuaValue, LuaValue> map2 = new HashMap<>();
                this.vs = map2;
                values.put(this, map2);
            }
        }
        this.vs.put(luaValue, luaValue2);
    }

    public LuaValue r1() {
        if (this.m_instance instanceof Map) {
            return CoerceJavaToLua.coerce(Integer.valueOf(((Map) this.m_instance).size()));
        }
        return this.m_instance instanceof List ? CoerceJavaToLua.coerce(Integer.valueOf(((List) this.m_instance).size())) : LuaValue.LUA_VALUE5;
    }
}
