package org.vekendian.nexus.util;


import java.lang.reflect.Method;

import org.vekendian.nexus.core.GgNoop;


class ToolsGgNoop {

    Class class2;

    String text;

    Class[] clsArr2;

    Object object;

    Object[] objArr2;

    Method method = null;

    public ToolsGgNoop(Class declaringClass, String methodName, Class[] parameterTypes, Object receiver, Object[] args) {
        this.class2 = declaringClass;
        this.text = methodName;
        this.clsArr2 = parameterTypes;
        this.object = receiver;
        this.objArr2 = args;
    }

    public ToolsGgNoop getMethod() {try {

        this.method = this.class2.getMethod(this.text, this.clsArr2);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        return this;
    }

    public Object getInvoke() {try {

        return this.method.invoke(this.object, this.objArr2);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }
}
