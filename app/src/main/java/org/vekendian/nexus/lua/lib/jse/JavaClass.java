package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
class JavaClass extends JavaInstance implements CoerceJavaToLua.Coercion {
    Map fields;
    final HashMap<LuaValue, LuaValue> finalValueCache;
    final HashMap<LuaValue, LuaValue> getterCache;
    Map innerclasses;
    Map methods;
    final HashMap<LuaValue, Integer> setTypeCache;
    final HashMap<LuaValue, LuaValue> setterCache;
    final HashMap<LuaValue, Integer> typeCache;
    static final HashMap<LuaValue, LuaValue> classMethods = new HashMap<>();
    static final Map classes = Collections.synchronizedMap(new HashMap());
    static final LuaValue NEW = LuaValue.getLuaString11("new");

    static {
        for (Method method : Class.class.getMethods()) {
            classMethods.put(LuaValue.getLuaString11(method.getName()), JavaMethod.forMethod(method));
        }
    }

    JavaClass(Class cls) {
        super(cls);
        this.typeCache = new HashMap<>();
        this.setTypeCache = new HashMap<>();
        this.finalValueCache = new HashMap<>();
        this.getterCache = new HashMap<>();
        this.setterCache = new HashMap<>();
        this.jclass = this;
    }

    static JavaClass forClass(Class cls) {
        Map map = classes;
        JavaClass javaClass = (JavaClass) map.get(cls);
        if (javaClass != null) {
            return javaClass;
        }
        JavaClass javaClass2 = new JavaClass(cls);
        map.put(cls, javaClass2);
        return javaClass2;
    }

    @Override // org.vekendian.nexus.lua.lib.jse.JavaInstance, org.vekendian.nexus.lua.LuaUserdata
    public LuaValue getXmU0(LuaValue luaValue) {
        return luaValue.isM1() ? CoerceJavaToLua.coerce(Array.newInstance((Class<?>) touserdata(), luaValue.getXmY22())) : super.getXmU0(luaValue);
    }

    public LuaValue call() {
        return getXmU0(NEW).call();
    }

    @Override // org.vekendian.nexus.lua.lib.jse.JavaInstance
    public LuaValue call(LuaValue luaValue) {
        Class cls = (Class) touserdata();
        if (cls.isPrimitive()) {
            return CoerceJavaToLua.coerce(CoerceLuaToJava.coerce(luaValue, cls));
        }
        if (!luaValue.isXmO1()) {
            return getXmU0(NEW).call(luaValue);
        }
        if (cls.isInterface()) {
            return LuajavaLib.createProxy(cls, luaValue);
        }
        if (Map.class.isAssignableFrom(cls)) {
            return CoerceJavaToLua.coerce(new CoerceLuaToJava.MapCoercion(cls).coerce(luaValue));
        }
        return List.class.isAssignableFrom(cls) ? CoerceJavaToLua.coerce(new CoerceLuaToJava.ListCoercion(cls).coerce(luaValue)) : CoerceJavaToLua.coerce(new CoerceLuaToJava.ArrayCoercion(cls).coerce(luaValue));
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        return getXmU0(NEW).call(luaValue, luaValue2);
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        return getXmU0(NEW).call(luaValue, luaValue2, luaValue3);
    }

    @Override // org.vekendian.nexus.lua.lib.jse.CoerceJavaToLua.Coercion
    public LuaValue coerce(Object obj) {
        return this;
    }

    public LuaValue getConstructor() {
        return getMethod(NEW);
    }

    Field getField(LuaValue luaValue) {
        if (this.fields == null) {
            HashMap map = new HashMap();
            for (Field field : ((Class) this.m_instance).getFields()) {
                if (Modifier.isPublic(field.getModifiers())) {
                    map.put(LuaValue.getLuaString11(field.getName()), field);
                    try {
                        if (!field.isAccessible()) {
                            field.setAccessible(true);
                        }
                    } catch (SecurityException e) {
                    }
                }
            }
            this.fields = map;
        }
        return (Field) this.fields.get(luaValue);
    }

    Class getInnerClass(LuaValue luaValue) {
        if (this.innerclasses == null) {
            HashMap map = new HashMap();
            for (Class<?> cls : ((Class) this.m_instance).getClasses()) {
                String name = cls.getName();
                map.put(LuaValue.getLuaString11(name.substring(Math.max(name.lastIndexOf(36), name.lastIndexOf(46)) + 1)), cls);
            }
            this.innerclasses = map;
        }
        return (Class) this.innerclasses.get(luaValue);
    }

    LuaValue getMethod(LuaValue luaValue) {
        if (this.methods == null) {
            HashMap map = new HashMap();
            for (Method method : ((Class) this.m_instance).getMethods()) {
                if (Modifier.isPublic(method.getModifiers())) {
                    String name = method.getName();
                    List list = (List) map.get(name);
                    if (list == null) {
                        ArrayList arrayList = new ArrayList();
                        list = arrayList;
                        map.put(name, arrayList);
                    }
                    list.add(JavaMethod.forMethod(method));
                }
            }
            HashMap map2 = new HashMap();
            Constructor<?>[] constructors = ((Class) this.m_instance).getConstructors();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < constructors.length; i++) {
                if (Modifier.isPublic(constructors[i].getModifiers())) {
                    arrayList2.add(JavaConstructor.forConstructor(constructors[i]));
                }
            }
            switch (arrayList2.size()) {
                case 0:
                    break;
                case 1:
                    map2.put(NEW, arrayList2.get(0));
                    break;
                default:
                    map2.put(NEW, JavaConstructor.forConstructors((JavaConstructor[]) arrayList2.toArray(new JavaConstructor[arrayList2.size()])));
                    break;
            }
            map2.putAll(classMethods);
            for (Object oEntry : map.entrySet()) {
                Map.Entry entry = (Map.Entry) oEntry;
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                map2.put(LuaValue.getLuaString11(str), list2.size() == 1 ? list2.get(0) : JavaMethod.forMethods((JavaMethod[]) list2.toArray(new JavaMethod[list2.size()])));
            }
            this.methods = map2;
        }
        return (LuaValue) this.methods.get(luaValue);
    }

    @Override // org.vekendian.nexus.lua.lib.jse.JavaInstance
    public Varargs invoke(Varargs varargs) {
        if (varargs.getU() == 1) {
            Class cls = (Class) touserdata();
            LuaValue this14 = varargs.getThis14();
            if (cls.isPrimitive()) {
                return CoerceJavaToLua.coerce(CoerceLuaToJava.coerce(this14, cls));
            }
            if (this14.isXmO1()) {
                if (cls.isInterface()) {
                    return LuajavaLib.createProxy(cls, this14);
                }
                if (Map.class.isAssignableFrom(cls)) {
                    return CoerceJavaToLua.coerce(new CoerceLuaToJava.MapCoercion(cls).coerce(this14));
                }
                return List.class.isAssignableFrom(cls) ? CoerceJavaToLua.coerce(new CoerceLuaToJava.ListCoercion(cls).coerce(this14)) : CoerceJavaToLua.coerce(new CoerceLuaToJava.ArrayCoercion(cls).coerce(this14));
            }
        }
        return getXmU0(NEW).invoke(varargs);
    }
}
