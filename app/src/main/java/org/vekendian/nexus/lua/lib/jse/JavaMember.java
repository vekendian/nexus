package org.vekendian.nexus.lua.lib.jse;

import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.lib.VarArgFunction;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /tmp/luajava/out.dex */
abstract class JavaMember extends VarArgFunction {
    static final int METHOD_MODIFIERS_VARARGS = 128;
    final CoerceLuaToJava.Coercion[] fixedargs;
    private CoerceLuaToJava.Coercion vararg2;
    final CoerceLuaToJava.Coercion varargs;
    private Class varclass;

    protected JavaMember(Class[] clsArr, int i) {
        boolean z = (i & METHOD_MODIFIERS_VARARGS) != 0;
        int length = clsArr.length;
        this.fixedargs = new CoerceLuaToJava.Coercion[z ? length - 1 : length];
        int i2 = 0;
        while (true) {
            CoerceLuaToJava.Coercion[] coercionArr = this.fixedargs;
            if (i2 >= coercionArr.length) {
                break;
            }
            coercionArr[i2] = CoerceLuaToJava.getCoercion(clsArr[i2]);
            i2++;
        }
        this.varargs = z ? CoerceLuaToJava.getCoercion(clsArr[clsArr.length - 1]) : null;
        if (z) {
            Class<?> componentType = clsArr[clsArr.length - 1].getComponentType();
            this.varclass = componentType;
            this.vararg2 = CoerceLuaToJava.getCoercion(componentType);
        }
    }

    protected Object[] convertArgs(Varargs varargs) {
        CoerceLuaToJava.Coercion[] coercionArr;
        if (this.varargs == null) {
            Object[] objArr = new Object[this.fixedargs.length];
            for (int i = 0; i < objArr.length; i++) {
                objArr[i] = this.fixedargs[i].coerce(varargs.getLuaValue37(i + 1));
            }
            return objArr;
        }
        int u = varargs.getU();
        Object[] objArr2 = new Object[this.fixedargs.length + 1];
        int i2 = 0;
        while (true) {
            coercionArr = this.fixedargs;
            if (i2 >= coercionArr.length) {
                break;
            }
            objArr2[i2] = coercionArr[i2].coerce(varargs.getLuaValue37(i2 + 1));
            i2++;
        }
        if (u != coercionArr.length + 1 || this.varargs.score(varargs.getLuaValue37(coercionArr.length + 1)) >= 256) {
            Object objNewInstance = Array.newInstance((Class<?>) this.varclass, Math.max(varargs.getU() - this.fixedargs.length, 0));
            for (int length = this.fixedargs.length; length < u; length++) {
                Array.set(objNewInstance, length - this.fixedargs.length, this.vararg2.coerce(varargs.getLuaValue37(length + 1)));
            }
            objArr2[this.fixedargs.length] = objNewInstance;
        } else {
            CoerceLuaToJava.Coercion[] coercionArr2 = this.fixedargs;
            objArr2[coercionArr2.length] = this.varargs.coerce(varargs.getLuaValue37(coercionArr2.length + 1));
        }
        return objArr2;
    }

    int score(Varargs varargs) {
        CoerceLuaToJava.Coercion[] coercionArr;
        int u = varargs.getU();
        int length = u > this.fixedargs.length ? CoerceLuaToJava.SCORE_WRONG_TYPE * (u - this.fixedargs.length) : 0;
        int i = 0;
        while (true) {
            coercionArr = this.fixedargs;
            if (i >= coercionArr.length) {
                break;
            }
            length += coercionArr[i].score(varargs.getLuaValue37(i + 1));
            i++;
        }
        CoerceLuaToJava.Coercion coercion = this.varargs;
        if (coercion == null) {
            return length;
        }
        if (u == coercionArr.length + 1) {
            return length + Math.min(coercion.score(varargs.getLuaValue37(coercionArr.length + 1)), this.vararg2.score(varargs.getLuaValue37(this.fixedargs.length + 1)));
        }
        for (int length2 = coercionArr.length; length2 < u; length2++) {
            length += this.vararg2.score(varargs.getLuaValue37(length2 + 1));
        }
        return length;
    }
}
