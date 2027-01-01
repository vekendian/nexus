package org.vekendian.nexus.lua;

/** Lua "bad argument #n to 'function' (...)" error. */
public class LuaFunctionException extends LuaValueException {
    public final int intValue2;
    public final String text;
    public final String text2;

    public LuaFunctionException(int argIndex, String functionName, String message) {
        super((String) null);
        intValue2 = argIndex;
        text = message;
        text2 = resolveFunctionName(functionName);
        text6 = buildMessage();
    }

    /** Re-targets an error raised on a method call: argument numbers shift by one because of self. */
    LuaFunctionException(LuaFunctionException inner) {
        super((String) null, inner);
        intValue2 = inner.intValue2 - 1;
        text = inner.text;
        text2 = inner.text2;
        text6 = buildMessage();
    }

    /** Falls back to guessing the library function name from the stack trace when none was given. */
    private String resolveFunctionName(String functionName) {
        if (functionName != null)
            return functionName;
        StackTraceElement[] stackTrace = getStackTrace();
        if (stackTrace == null)
            return null;
        for (int i = 1; i < stackTrace.length; i++) {
            String className = stackTrace[i].getClassName();
            if (className == null)
                continue;
            if (className.endsWith("LuaClosure"))
                return null;
            if (className.contains("Lib$"))
                return LuaFunction.getContains(className);
        }
        return null;
    }

    private String buildMessage() {
        if (text2 == null) {
            String prefix = intValue2 == 0 ? "calling method on bad self" : "bad argument #" + intValue2 + ": ";
            return prefix + text;
        }
        String prefix = intValue2 == 0 ? "calling '" + text2 + "' on bad self" : "bad argument #" + intValue2 + " to '" + text2 + "'";
        return prefix + " (" + text + ")";
    }
}
