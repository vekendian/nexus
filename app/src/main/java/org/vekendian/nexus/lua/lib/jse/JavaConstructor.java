package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.lib.VarArgFunction;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
class JavaConstructor extends JavaMember {
    static final Map constructors = Collections.synchronizedMap(new HashMap());
    final Constructor constructor;

    static class Overload extends VarArgFunction {
        final JavaConstructor[] constructors;

        public Overload(JavaConstructor[] javaConstructorArr) {
            this.constructors = javaConstructorArr;
        }

        public Varargs invoke(Varargs varargs) {
            JavaConstructor javaConstructor = null;
            int i = CoerceLuaToJava.SCORE_UNCOERCIBLE;
            int i2 = 0;
            while (true) {
                JavaConstructor[] javaConstructorArr = this.constructors;
                if (i2 >= javaConstructorArr.length) {
                    break;
                }
                int iScore = javaConstructorArr[i2].score(varargs);
                if (iScore < i) {
                    i = iScore;
                    javaConstructor = this.constructors[i2];
                    if (i == 0) {
                        break;
                    }
                }
                i2++;
            }
            if (javaConstructor == null) {
                LuaValue.getLuaValue19("no coercible public method");
            }
            return javaConstructor.invoke(varargs);
        }
    }

    private JavaConstructor(Constructor constructor) {
        super(constructor.getParameterTypes(), constructor.getModifiers());
        this.constructor = constructor;
    }

    static JavaConstructor forConstructor(Constructor constructor) {
        Map map = constructors;
        JavaConstructor javaConstructor = (JavaConstructor) map.get(constructor);
        if (javaConstructor != null) {
            return javaConstructor;
        }
        JavaConstructor javaConstructor2 = new JavaConstructor(constructor);
        map.put(constructor, javaConstructor2);
        return javaConstructor2;
    }

    public static LuaValue forConstructors(JavaConstructor[] javaConstructorArr) {
        return new Overload(javaConstructorArr);
    }

    public LuaValue call() {
        return invoke(LuaValue.LUA_VALUE6).getThis14();
    }

    public LuaValue call(LuaValue luaValue) {
        return invoke(luaValue).getThis14();
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        return invoke(LuaValue.getVarargs23(luaValue, luaValue2)).getThis14();
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        return invoke(LuaValue.getVarargs22(luaValue, luaValue2, luaValue3)).getThis14();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.vekendian.nexus.lua.LuaValueException */
    public Varargs invoke(Varargs varargs) throws LuaValueException {
        try {
            return new JavaInstance(this.constructor.newInstance(convertArgs(varargs)));
        } catch (InvocationTargetException e) {
            throw new LuaValueException(e.getTargetException());
        } catch (Exception e2) {
            return LuaValue.getLuaValue19("coercion error " + e2);
        }
    }
}
