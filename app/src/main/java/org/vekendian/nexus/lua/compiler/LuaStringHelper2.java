package org.vekendian.nexus.lua.compiler;


import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.Hashtable;

import org.vekendian.nexus.lua.LuaDouble;
import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.SubstringHelper;
import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;


public class LuaStringHelper2 extends CompilerConstants {
    protected static final String[] STRING_ARRAY = {"(for control)", "(for generator)", "(for index)", "(for limit)", "(for state)", "(for step)", "break"};
    private static final Hashtable HASHTABLE = new Hashtable();
    static final String[] STRING_ARRAY2;
    static final Hashtable HASHTABLE2;
    static OperatorPriority[] luaStringHelper6Array;

    int intValue6;

    int intValue7;

    int intValue8;

    LuaValueHelper2 luaValueHelper22;
    CompileState globalsHelperLuaString;
    InputStream inputStream2;
    int intValue9;
    LuaString luaString2;
    LuaString luaString3;
    byte byteValue;

    final LexToken luaString32 = new LexToken(null);

    final LexToken luaString33 = new LexToken(null);
    DynData luaStringXmTo = new DynData();
    private CharBufferSequence luaStringInstanceText = new CharBufferSequence();
    private final int[] intArray = new int[24];
    char[] charArray = new char[32];

    static {
        int i = 0;
        while (true) {
            String[] reservedLocalNames = STRING_ARRAY;
            if (i >= reservedLocalNames.length) {
                break;
            }
            HASHTABLE.put(reservedLocalNames[i], Boolean.TRUE);
            i++;
        }
        STRING_ARRAY2 = new String[]{"and", "break", "do", "else", "elseif", "end", "false", "for", "function", "goto", "if", "in", "local", "nil", "not", "or", "repeat", "return", "then", "true", "until", "while", "//", "..", "...", "==", ">=", "<=", "~=", "<<", ">>", "::", "<eof>", "<number>", "<integer>", "<name>", "<string>"};
        HASHTABLE2 = new Hashtable();
        for (int keyword = 0; keyword < 22; keyword++) {
            HASHTABLE2.put(LuaValue.getLuaString11(STRING_ARRAY2[keyword]), Integer.valueOf(keyword + 257));
        }
        luaStringHelper6Array = new OperatorPriority[]{new OperatorPriority(60, 60), new OperatorPriority(60, 60), new OperatorPriority(70, 70), new OperatorPriority(70, 70), new OperatorPriority(70, 70), new OperatorPriority(100, 90), new OperatorPriority(50, 40), new OperatorPriority(30, 30), new OperatorPriority(30, 30), new OperatorPriority(30, 30), new OperatorPriority(30, 30), new OperatorPriority(30, 30), new OperatorPriority(30, 30), new OperatorPriority(20, 20), new OperatorPriority(10, 10), new OperatorPriority(70, 70), new OperatorPriority(36, 36), new OperatorPriority(32, 32), new OperatorPriority(34, 34), new OperatorPriority(38, 38), new OperatorPriority(38, 38)};
    }

    public LuaStringHelper2(CompileState globalsHelperLuaString, InputStream inputStream) {
        this.inputStream2 = inputStream;
        this.globalsHelperLuaString = globalsHelperLuaString;
    }

    private void runXmB1() {
        xm_B1State st = new xm_B1State();
        st.v2o = this;
        xm_B1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_B1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_B1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_B1_run(xm_B1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v2o).intValue6;
                    v0o = null;
                    v1i = 35;
                    v1o = null;
                    M11: {
                        if ((v0i != v1i || v0o != v1o)) {
                            break M11;
                        } else {
                            L3: while (true) {
                                pc = 3;
                                tmpI = (((LuaStringHelper2) v2o).isXmJ0()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i != 0 || v0o != null) {
                                    break M11;
                                } else {
                                    pc = 6;
                                    v0i = ((LuaStringHelper2) v2o).intValue6;
                                    v0o = null;
                                    v1i = 0xffffffff;
                                    v1o = null;
                                    if ((v0i == v1i && v0o == v1o)) {
                                        break M11;
                                    } else {
                                        pc = 9;
                                        ((LuaStringHelper2) v2o).runXmH1();
                                        continue L3;
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_B1_handler(pc, e);
                if (h < 0) {
                    xm_B1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_B1_ctypes = {
    };
    private static final int[] xm_B1_handlers = {
        
    };
    private static int xm_B1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_B1_handlers.length; i += 4) {
            if (pc < xm_B1_handlers[i] || pc >= xm_B1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_B1_handlers[i + 3];
            if (ti < 0 || xm_B1_ctypes[ti].isInstance(obj)) {
                return xm_B1_handlers[i + 2];
            }
        }
        return -1;
    }

    public static int getXmH0(int v1i) {
        xm_H0State st = new xm_H0State();
        st.v1i = v1i;
        return xm_H0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_H0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_H0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static int xm_H0_run(xm_H0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 57;
                    M9: {
                        if (v1i > v0i) {
                            v0i = 70;
                            if (v1i > v0i) {
                                v1i = v1i + 0xffffffa9;
                                break M9;
                            } else {
                                v1i = v1i + 0xffffffc9;
                                break M9;
                            }
                        } else {
                            v1i = v1i + 0xffffffd0;
                            break M9;
                        }
                    }
                    resultI = v1i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_H0_handler(pc, e);
                if (h < 0) {
                    xm_H0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_H0_ctypes = {
    };
    private static final int[] xm_H0_handlers = {
        
    };
    private static int xm_H0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_H0_handlers.length; i += 4) {
            if (pc < xm_H0_handlers[i] || pc >= xm_H0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_H0_handlers[i + 3];
            if (ti < 0 || xm_H0_ctypes[ti].isInstance(obj)) {
                return xm_H0_handlers[i + 2];
            }
        }
        return -1;
    }

    public static boolean isXmK0(String v1o) {
        xm_K0State st = new xm_K0State();
        st.v1o = v1o;
        return xm_K0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_K0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_K0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_K0_run(xm_K0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = LuaStringHelper2.HASHTABLE;
                    pc = 1;
                    tmpI = (((Hashtable) v0o).containsKey(v1o)) ? 1 : 0;
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_K0_handler(pc, e);
                if (h < 0) {
                    xm_K0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_K0_ctypes = {
    };
    private static final int[] xm_K0_handlers = {
        
    };
    private static int xm_K0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_K0_handlers.length; i += 4) {
            if (pc < xm_K0_handlers[i] || pc >= xm_K0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_K0_handlers[i + 3];
            if (ti < 0 || xm_K0_ctypes[ti].isInstance(obj)) {
                return xm_K0_handlers[i + 2];
            }
        }
        return -1;
    }

    public static boolean isXmL0(int v1i) {
        xm_L0State st = new xm_L0State();
        st.v1i = v1i;
        return xm_L0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_L0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_L0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_L0_run(xm_L0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 48;
                    M17: {
                        M14: {
                            M4: {
                                if (v1i < v0i) {
                                    break M4;
                                } else {
                                    v0i = 57;
                                    if (v1i <= v0i) {
                                        break M14;
                                    } else {
                                        break M4;
                                    }
                                }
                            }
                            v0i = 97;
                            M8: {
                                if (v1i < v0i) {
                                    break M8;
                                } else {
                                    v0i = 122;
                                    if (v1i <= v0i) {
                                        break M14;
                                    } else {
                                        break M8;
                                    }
                                }
                            }
                            v0i = 65;
                            M12: {
                                if (v1i < v0i) {
                                    break M12;
                                } else {
                                    v0i = 90;
                                    if (v1i <= v0i) {
                                        break M14;
                                    } else {
                                        break M12;
                                    }
                                }
                            }
                            v0i = 95;
                            v0o = null;
                            if ((v1i != v0i || v1o != v0o)) {
                                v1i = 0;
                                break M17;
                            } else {
                                break M14;
                            }
                        }
                        v1i = 1;
                        break M17;
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_L0_handler(pc, e);
                if (h < 0) {
                    xm_L0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_L0_ctypes = {
    };
    private static final int[] xm_L0_handlers = {
        
    };
    private static int xm_L0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_L0_handlers.length; i += 4) {
            if (pc < xm_L0_handlers[i] || pc >= xm_L0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_L0_handlers[i + 3];
            if (ti < 0 || xm_L0_ctypes[ti].isInstance(obj)) {
                return xm_L0_handlers[i + 2];
            }
        }
        return -1;
    }

    private static final String getXmMRun(Object v0o) {
        xm_MState st = new xm_MState();
        st.v0o = v0o;
        return xm_M_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_M_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_MState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
    }

    private static String xm_M_run(xm_MState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = String.valueOf(v0o);
                    v0o = tmpO;
                    pc = 2;
                    tmpO = LuaStringHelper2.getXmNRun((String) v0o);
                    v0o = tmpO;
                    resultO = v0o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_M_handler(pc, e);
                if (h < 0) {
                    xm_M_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_M_ctypes = {
    };
    private static final int[] xm_M_handlers = {
        
    };
    private static int xm_M_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_M_handlers.length; i += 4) {
            if (pc < xm_M_handlers[i] || pc >= xm_M_handlers[i + 1]) {
                continue;
            }
            int ti = xm_M_handlers[i + 3];
            if (ti < 0 || xm_M_ctypes[ti].isInstance(obj)) {
                return xm_M_handlers[i + 2];
            }
        }
        return -1;
    }

    public static boolean isXmM0(int v1i) {
        xm_M0State st = new xm_M0State();
        st.v1i = v1i;
        return xm_M0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_M0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_M0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_M0_run(xm_M0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 97;
                    M11: {
                        M8: {
                            M4: {
                                if (v1i < v0i) {
                                    break M4;
                                } else {
                                    v0i = 122;
                                    if (v1i <= v0i) {
                                        break M8;
                                    } else {
                                        break M4;
                                    }
                                }
                            }
                            v0i = 65;
                            M10: {
                                if (v1i < v0i) {
                                    break M10;
                                } else {
                                    v0i = 90;
                                    if (v1i > v0i) {
                                        break M10;
                                    } else {
                                        break M8;
                                    }
                                }
                            }
                            v1i = 0;
                            break M11;
                        }
                        v1i = 1;
                        break M11;
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_M0_handler(pc, e);
                if (h < 0) {
                    xm_M0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_M0_ctypes = {
    };
    private static final int[] xm_M0_handlers = {
        
    };
    private static int xm_M0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_M0_handlers.length; i += 4) {
            if (pc < xm_M0_handlers[i] || pc >= xm_M0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_M0_handlers[i + 3];
            if (ti < 0 || xm_M0_ctypes[ti].isInstance(obj)) {
                return xm_M0_handlers[i + 2];
            }
        }
        return -1;
    }

    private static final String getXmNRun(String v2o) {
        xm_NState st = new xm_NState();
        st.v2o = v2o;
        return xm_N_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_N_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_NState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static String xm_N_run(xm_NState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new StringBuilder();
                    v1i = 39;
                    pc = 3;
                    tmpO = ((StringBuilder) v0o).append((char) v1i);
                    pc = 4;
                    tmpO = ((StringBuilder) v0o).append((String) v2o);
                    pc = 5;
                    tmpO = ((StringBuilder) v0o).append((char) v1i);
                    pc = 6;
                    tmpO = ((StringBuilder) v0o).toString();
                    v2o = tmpO;
                    resultO = v2o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_N_handler(pc, e);
                if (h < 0) {
                    xm_N_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_N_ctypes = {
    };
    private static final int[] xm_N_handlers = {
        
    };
    private static int xm_N_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_N_handlers.length; i += 4) {
            if (pc < xm_N_handlers[i] || pc >= xm_N_handlers[i + 1]) {
                continue;
            }
            int ti = xm_N_handlers[i + 3];
            if (ti < 0 || xm_N_ctypes[ti].isInstance(obj)) {
                return xm_N_handlers[i + 2];
            }
        }
        return -1;
    }

    private static boolean isXmN02(int v1i) {
        xm_N0State st = new xm_N0State();
        st.v1i = v1i;
        return xm_N0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_N0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_N0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_N0_run(xm_N0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 32;
                    M8: {
                        M7: {
                            if (v1i < v0i) {
                                break M7;
                            } else {
                                v0i = 255;
                                v0o = null;
                                if ((v1i != v0i || v1o != v0o)) {
                                    v1i = 0;
                                    break M8;
                                } else {
                                    break M7;
                                }
                            }
                        }
                        v1i = 1;
                        break M8;
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_N0_handler(pc, e);
                if (h < 0) {
                    xm_N0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_N0_ctypes = {
    };
    private static final int[] xm_N0_handlers = {
        
    };
    private static int xm_N0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_N0_handlers.length; i += 4) {
            if (pc < xm_N0_handlers[i] || pc >= xm_N0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_N0_handlers[i + 3];
            if (ti < 0 || xm_N0_ctypes[ti].isInstance(obj)) {
                return xm_N0_handlers[i + 2];
            }
        }
        return -1;
    }

    public static boolean isXmO0(int v1i) {
        xm_O0State st = new xm_O0State();
        st.v1i = v1i;
        return xm_O0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_O0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_O0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_O0_run(xm_O0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 48;
                    M7: {
                        M6: {
                            if (v1i < v0i) {
                                break M6;
                            } else {
                                v0i = 57;
                                if (v1i > v0i) {
                                    break M6;
                                } else {
                                    v1i = 1;
                                    break M7;
                                }
                            }
                        }
                        v1i = 0;
                        break M7;
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_O0_handler(pc, e);
                if (h < 0) {
                    xm_O0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_O0_ctypes = {
    };
    private static final int[] xm_O0_handlers = {
        
    };
    private static int xm_O0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_O0_handlers.length; i += 4) {
            if (pc < xm_O0_handlers[i] || pc >= xm_O0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_O0_handlers[i + 3];
            if (ti < 0 || xm_O0_ctypes[ti].isInstance(obj)) {
                return xm_O0_handlers[i + 2];
            }
        }
        return -1;
    }

    public static boolean isXmP0(int v1i) {
        xm_P0State st = new xm_P0State();
        st.v1i = v1i;
        return xm_P0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_P0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_P0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_P0_run(xm_P0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M6: {
                        M5: {
                            if (v1i < 0) {
                                break M5;
                            } else {
                                v0i = 32;
                                if (v1i > v0i) {
                                    break M5;
                                } else {
                                    v1i = 1;
                                    break M6;
                                }
                            }
                        }
                        v1i = 0;
                        break M6;
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_P0_handler(pc, e);
                if (h < 0) {
                    xm_P0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_P0_ctypes = {
    };
    private static final int[] xm_P0_handlers = {
        
    };
    private static int xm_P0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_P0_handlers.length; i += 4) {
            if (pc < xm_P0_handlers[i] || pc >= xm_P0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_P0_handlers[i + 3];
            if (ti < 0 || xm_P0_ctypes[ti].isInstance(obj)) {
                return xm_P0_handlers[i + 2];
            }
        }
        return -1;
    }

    public static boolean isXmQ0(int v1i) {
        xm_Q0State st = new xm_Q0State();
        st.v1i = v1i;
        return xm_Q0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Q0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Q0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static boolean xm_Q0_run(xm_Q0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 48;
                    M15: {
                        M12: {
                            M4: {
                                if (v1i < v0i) {
                                    break M4;
                                } else {
                                    v0i = 57;
                                    if (v1i <= v0i) {
                                        break M12;
                                    } else {
                                        break M4;
                                    }
                                }
                            }
                            v0i = 97;
                            M8: {
                                if (v1i < v0i) {
                                    break M8;
                                } else {
                                    v0i = 102;
                                    if (v1i <= v0i) {
                                        break M12;
                                    } else {
                                        break M8;
                                    }
                                }
                            }
                            v0i = 65;
                            M14: {
                                if (v1i < v0i) {
                                    break M14;
                                } else {
                                    v0i = 70;
                                    if (v1i > v0i) {
                                        break M14;
                                    } else {
                                        break M12;
                                    }
                                }
                            }
                            v1i = 0;
                            break M15;
                        }
                        v1i = 1;
                        break M15;
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_Q0_handler(pc, e);
                if (h < 0) {
                    xm_Q0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Q0_ctypes = {
    };
    private static final int[] xm_Q0_handlers = {
        
    };
    private static int xm_Q0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Q0_handlers.length; i += 4) {
            if (pc < xm_Q0_handlers[i] || pc >= xm_Q0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Q0_handlers[i + 3];
            if (ti < 0 || xm_Q0_ctypes[ti].isInstance(obj)) {
                return xm_Q0_handlers[i + 2];
            }
        }
        return -1;
    }

    static int getXmZ02(int v2i) {
        xm_Z0State st = new xm_Z0State();
        st.v2i = v2i;
        return xm_Z0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Z0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Z0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_Z0_run(xm_Z0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    L1: while (true) {
                        v1i = 16;
                        if (v2i < v1i) {
                            v1i = 8;
                            if (v2i >= v1i) {
                                v0i = v0i + 1;
                                v0i = v0i << 3;
                                v2i = v2i - v1i;
                                v2i = v2i | v0i;
                                resultI = v2i;
                                return resultI;
                            } else {
                                resultI = v2i;
                                return resultI;
                            }
                        } else {
                            v2i = v2i + 1;
                            v2i = v2i >> 1;
                            v0i = v0i + 1;
                            continue L1;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_Z0_handler(pc, e);
                if (h < 0) {
                    xm_Z0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Z0_ctypes = {
    };
    private static final int[] xm_Z0_handlers = {
        
    };
    private static int xm_Z0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Z0_handlers.length; i += 4) {
            if (pc < xm_Z0_handlers[i] || pc >= xm_Z0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Z0_handlers[i + 3];
            if (ti < 0 || xm_Z0_ctypes[ti].isInstance(obj)) {
                return xm_Z0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmA0(ExpDesc v7o, int v8i) {
        xm_A0State st = new xm_A0State();
        st.v6o = this;
        st.v7o = v7o;
        st.v8i = v8i;
        xm_A0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_A0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_A0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
    }

    private static void xm_A0_run(xm_A0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v6o).luaValueHelper22;
                    pc = 2;
                    v1o = new ExpDesc();
                    pc = 3;
                    v2o = ((LuaStringHelper2) v6o).luaString32;
                    pc = 4;
                    v3i = ((LexToken) v2o).kind;
                    v3o = null;
                    v4i = 0;
                    v5i = 40;
                    v5o = null;
                    M32: {
                        if ((v3i == v5i && v3o == v5o)) {
                            pc = 22;
                            ((LuaStringHelper2) v6o).runXmG1();
                            pc = 23;
                            v2o = ((LuaStringHelper2) v6o).luaString32;
                            pc = 24;
                            v2i = ((LexToken) v2o).kind;
                            v2o = null;
                            v3i = 41;
                            v3o = null;
                            M31: {
                                if ((v2i != v3i || v2o != v3o)) {
                                    pc = 29;
                                    tmpI = ((LuaStringHelper2) v6o).getXmQ02((ExpDesc) v1o);
                                    pc = 30;
                                    ((LuaValueHelper2) v0o).handleXmH1((ExpDesc) v1o);
                                    break M31;
                                } else {
                                    pc = 27;
                                    ((ExpDesc) v1o).kind = v4i;
                                    break M31;
                                }
                            }
                            pc = 31;
                            ((LuaStringHelper2) v6o).handleXmZRun2(v3i, v5i, v8i);
                            break M32;
                        } else {
                            v5i = 123;
                            v5o = null;
                            if ((v3i == v5i && v3o == v5o)) {
                                pc = 20;
                                ((LuaStringHelper2) v6o).handleXmI03((ExpDesc) v1o);
                                break M32;
                            } else {
                                v5i = 293;
                                v5o = null;
                                if ((v3i == v5i && v3o == v5o)) {
                                    pc = 15;
                                    v2o = ((LexToken) v2o).semInfo;
                                    pc = 16;
                                    v2o = ((SemInfo) v2o).stringValue;
                                    pc = 17;
                                    ((LuaStringHelper2) v6o).handleXmG02((ExpDesc) v1o, (LuaString) v2o);
                                    pc = 18;
                                    ((LuaStringHelper2) v6o).runXmG1();
                                    break M32;
                                } else {
                                    v7o = "function arguments expected";
                                    pc = 13;
                                    ((LuaStringHelper2) v6o).handleXmJ12((String) v7o);
                                    return;
                                }
                            }
                        }
                    }
                    pc = 32;
                    v2i = ((ExpDesc) v7o).kind;
                    v2o = null;
                    v3i = 6;
                    v3o = null;
                    v5i = 1;
                    M37: {
                        if ((v2i != v3i || v2o != v3o)) {
                            break M37;
                        } else {
                            v4i = 1;
                            break M37;
                        }
                    }
                    pc = 37;
                    CompilerConstants.compilerAssert((v4i != 0));
                    pc = 38;
                    v2o = ((ExpDesc) v7o).value;
                    pc = 39;
                    v2i = ((ExpDescValue) v2o).info;
                    pc = 40;
                    v3i = ((ExpDesc) v1o).kind;
                    pc = 41;
                    tmpI = (((LuaStringHelper2) v6o).isXmG0(v3i)) ? 1 : 0;
                    v3i = tmpI;
                    v3o = null;
                    M52: {
                        if (v3i == 0 && v3o == null) {
                            pc = 46;
                            v3i = ((ExpDesc) v1o).kind;
                            v3o = null;
                            M49: {
                                if (v3i == 0 && v3o == null) {
                                    break M49;
                                } else {
                                    pc = 48;
                                    ((LuaValueHelper2) v0o).handleXmO0((ExpDesc) v1o);
                                    break M49;
                                }
                            }
                            pc = 49;
                            v1i = ((LuaValueHelper2) v0o).shortValue4;
                            v3i = v2i + 1;
                            v1i = v1i - v3i;
                            break M52;
                        } else {
                            v1i = 0xffffffff;
                            break M52;
                        }
                    }
                    v1i = v1i + v5i;
                    v3i = 2;
                    v4i = 29;
                    pc = 55;
                    tmpI = ((LuaValueHelper2) v0o).codeABC(v4i, v2i, v1i, v3i);
                    v1i = tmpI;
                    v3i = 12;
                    pc = 58;
                    ((ExpDesc) v7o).init(v3i, v1i);
                    pc = 59;
                    ((LuaValueHelper2) v0o).handleXmS02(v8i);
                    v2i = v2i + v5i;
                    v7i = (short) v2i;
                    pc = 62;
                    ((LuaValueHelper2) v0o).shortValue4 = (short) v7i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_A0_handler(pc, e);
                if (h < 0) {
                    xm_A0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_A0_ctypes = {
    };
    private static final int[] xm_A0_handlers = {
        
    };
    private static int xm_A0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_A0_handlers.length; i += 4) {
            if (pc < xm_A0_handlers[i] || pc >= xm_A0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_A0_handlers[i + 3];
            if (ti < 0 || xm_A0_ctypes[ti].isInstance(obj)) {
                return xm_A0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmA12(ExpDesc v7o) {
        xm_A1State st = new xm_A1State();
        st.v6o = this;
        st.v7o = v7o;
        xm_A1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_A1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_A1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        Object v7o;
    }

    private static void xm_A1_run(xm_A1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaStringHelper2) v6o).getXmG1();
                    v0o = tmpO;
                    pc = 2;
                    v1o = ((LuaStringHelper2) v6o).luaValueHelper22;
                    v2i = 1;
                    pc = 4;
                    tmpI = LuaValueHelper2.getXmK1((LuaValueHelper2) v1o, (LuaString) v0o, (ExpDesc) v7o, v2i);
                    v3i = tmpI;
                    v3o = null;
                    M21: {
                        if (v3i != 0 || v3o != null) {
                            break M21;
                        } else {
                            pc = 8;
                            v3o = new ExpDesc();
                            pc = 9;
                            v4o = ((LuaStringHelper2) v6o).luaString3;
                            pc = 10;
                            tmpI = LuaValueHelper2.getXmK1((LuaValueHelper2) v1o, (LuaString) v4o, (ExpDesc) v7o, v2i);
                            pc = 11;
                            v4i = ((ExpDesc) v7o).kind;
                            v4o = null;
                            v5i = 7;
                            v5o = null;
                            M18: {
                                if ((v4i == v5i && v4o == v5o)) {
                                    break M18;
                                } else {
                                    v5i = 8;
                                    v5o = null;
                                    if ((v4i != v5i || v4o != v5o)) {
                                        v2i = 0;
                                        break M18;
                                    } else {
                                        break M18;
                                    }
                                }
                            }
                            pc = 18;
                            CompilerConstants.compilerAssert((v2i != 0));
                            pc = 19;
                            ((LuaStringHelper2) v6o).handleXmG02((ExpDesc) v3o, (LuaString) v0o);
                            pc = 20;
                            ((LuaValueHelper2) v1o).handleXmE0((ExpDesc) v7o, (ExpDesc) v3o);
                            break M21;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_A1_handler(pc, e);
                if (h < 0) {
                    xm_A1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_A1_ctypes = {
    };
    private static final int[] xm_A1_handlers = {
        
    };
    private static int xm_A1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_A1_handlers.length; i += 4) {
            if (pc < xm_A1_handlers[i] || pc >= xm_A1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_A1_handlers[i + 3];
            if (ti < 0 || xm_A1_ctypes[ti].isInstance(obj)) {
                return xm_A1_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmB0(ExpDesc v3o) {
        xm_B0State st = new xm_B0State();
        st.v2o = this;
        st.v3o = v3o;
        return xm_B0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_B0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_B0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static boolean xm_B0_run(xm_B0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v2o).handleXmA12((ExpDesc) v3o);
                    L1: while (true) {
                        pc = 1;
                        v0o = ((LuaStringHelper2) v2o).luaString32;
                        pc = 2;
                        v0i = ((LexToken) v0o).kind;
                        v0o = null;
                        v1i = 46;
                        v1o = null;
                        if ((v0i != v1i || v0o != v1o)) {
                            v1i = 58;
                            v1o = null;
                            M13: {
                                if ((v0i != v1i || v0o != v1o)) {
                                    v3i = 0;
                                    break M13;
                                } else {
                                    pc = 9;
                                    ((LuaStringHelper2) v2o).handleXmT03((ExpDesc) v3o);
                                    v3i = 1;
                                    break M13;
                                }
                            }
                            resultI = v3i;
                            return resultI != 0;
                        } else {
                            pc = 5;
                            ((LuaStringHelper2) v2o).handleXmT03((ExpDesc) v3o);
                            continue L1;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_B0_handler(pc, e);
                if (h < 0) {
                    xm_B0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_B0_ctypes = {
    };
    private static final int[] xm_B0_handlers = {
        
    };
    private static int xm_B0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_B0_handlers.length; i += 4) {
            if (pc < xm_B0_handlers[i] || pc >= xm_B0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_B0_handlers[i + 3];
            if (ti < 0 || xm_B0_ctypes[ti].isInstance(obj)) {
                return xm_B0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmC0(int v4i) {
        xm_C0State st = new xm_C0State();
        st.v3o = this;
        st.v4i = v4i;
        xm_C0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_C0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_C0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
    }

    private static void xm_C0_run(xm_C0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    pc = 3;
                    v1o = new ExpDesc();
                    pc = 4;
                    ((LuaStringHelper2) v3o).runXmG1();
                    pc = 5;
                    tmpI = (((LuaStringHelper2) v3o).isXmB0((ExpDesc) v0o)) ? 1 : 0;
                    v2i = tmpI;
                    pc = 7;
                    ((LuaStringHelper2) v3o).handleXmURun((ExpDesc) v1o, (v2i != 0), v4i);
                    pc = 8;
                    v2o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 9;
                    ((LuaValueHelper2) v2o).handleXmL1((ExpDesc) v0o, (ExpDesc) v1o);
                    pc = 10;
                    v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 11;
                    ((LuaValueHelper2) v0o).handleXmS02(v4i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_C0_handler(pc, e);
                if (h < 0) {
                    xm_C0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_C0_ctypes = {
    };
    private static final int[] xm_C0_handlers = {
        
    };
    private static int xm_C0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_C0_handlers.length; i += 4) {
            if (pc < xm_C0_handlers[i] || pc >= xm_C0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_C0_handlers[i + 3];
            if (ti < 0 || xm_C0_ctypes[ti].isInstance(obj)) {
                return xm_C0_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmC1() {
        xm_C1State st = new xm_C1State();
        st.v4o = this;
        return xm_C1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_C1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_C1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
    }

    private static int xm_C1_run(xm_C1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v4o).intValue6;
                    v0o = null;
                    pc = 1;
                    ((LuaStringHelper2) v4o).runXmW1();
                    v1i = 0;
                    L3: while (true) {
                        pc = 3;
                        v2i = ((LuaStringHelper2) v4o).intValue6;
                        v2o = null;
                        v3i = 61;
                        v3o = null;
                        if ((v2i != v3i || v2o != v3o)) {
                            M13: {
                                if ((v2i != v0i || v2o != v0o)) {
                                    v0i = -v1i;
                                    v1i = v0i + 0xffffffff;
                                    break M13;
                                } else {
                                    break M13;
                                }
                            }
                            resultI = v1i;
                            return resultI;
                        } else {
                            pc = 6;
                            ((LuaStringHelper2) v4o).runXmW1();
                            v1i = v1i + 1;
                            continue L3;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_C1_handler(pc, e);
                if (h < 0) {
                    xm_C1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_C1_ctypes = {
    };
    private static final int[] xm_C1_handlers = {
        
    };
    private static int xm_C1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_C1_handlers.length; i += 4) {
            if (pc < xm_C1_handlers[i] || pc >= xm_C1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_C1_handlers[i + 3];
            if (ti < 0 || xm_C1_ctypes[ti].isInstance(obj)) {
                return xm_C1_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmD02(int v2i) {
        xm_D0State st = new xm_D0State();
        st.v1o = this;
        st.v2i = v2i;
        return xm_D0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_D0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_D0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_D0_run(xm_D0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 37;
                    v0o = null;
                    if ((v2i == v0i && v2o == v0o)) {
                        v2i = 4;
                        resultI = v2i;
                        return resultI;
                    } else {
                        v0i = 38;
                        v0o = null;
                        if ((v2i == v0i && v2o == v0o)) {
                            v2i = 16;
                            resultI = v2i;
                            return resultI;
                        } else {
                            v0i = 42;
                            v0o = null;
                            if ((v2i == v0i && v2o == v0o)) {
                                v2i = 2;
                                resultI = v2i;
                                return resultI;
                            } else {
                                v0i = 43;
                                v0o = null;
                                if ((v2i == v0i && v2o == v0o)) {
                                    v2i = 0;
                                    resultI = v2i;
                                    return resultI;
                                } else {
                                    v0i = 45;
                                    v0o = null;
                                    if ((v2i == v0i && v2o == v0o)) {
                                        v2i = 1;
                                        resultI = v2i;
                                        return resultI;
                                    } else {
                                        v0i = 47;
                                        v0o = null;
                                        if ((v2i == v0i && v2o == v0o)) {
                                            v2i = 3;
                                            resultI = v2i;
                                            return resultI;
                                        } else {
                                            v0i = 60;
                                            v0o = null;
                                            if ((v2i == v0i && v2o == v0o)) {
                                                v2i = 9;
                                                resultI = v2i;
                                                return resultI;
                                            } else {
                                                v0i = 62;
                                                v0o = null;
                                                if ((v2i == v0i && v2o == v0o)) {
                                                    v2i = 11;
                                                    resultI = v2i;
                                                    return resultI;
                                                } else {
                                                    v0i = 94;
                                                    v0o = null;
                                                    if ((v2i == v0i && v2o == v0o)) {
                                                        v2i = 5;
                                                        resultI = v2i;
                                                        return resultI;
                                                    } else {
                                                        v0i = 124;
                                                        v0o = null;
                                                        if ((v2i == v0i && v2o == v0o)) {
                                                            v2i = 17;
                                                            resultI = v2i;
                                                            return resultI;
                                                        } else {
                                                            v0i = 126;
                                                            v0o = null;
                                                            if ((v2i == v0i && v2o == v0o)) {
                                                                v2i = 18;
                                                                resultI = v2i;
                                                                return resultI;
                                                            } else {
                                                                v0i = 257;
                                                                v0o = null;
                                                                if ((v2i == v0i && v2o == v0o)) {
                                                                    v2i = 13;
                                                                    resultI = v2i;
                                                                    return resultI;
                                                                } else {
                                                                    v0i = 272;
                                                                    v0o = null;
                                                                    if ((v2i == v0i && v2o == v0o)) {
                                                                        v2i = 14;
                                                                        resultI = v2i;
                                                                        return resultI;
                                                                    } else {
                                                                        v0i = 279;
                                                                        v0o = null;
                                                                        if ((v2i == v0i && v2o == v0o)) {
                                                                            v2i = 15;
                                                                            resultI = v2i;
                                                                            return resultI;
                                                                        } else {
                                                                            v0i = 280;
                                                                            v0o = null;
                                                                            if ((v2i == v0i && v2o == v0o)) {
                                                                                v2i = 6;
                                                                                resultI = v2i;
                                                                                return resultI;
                                                                            } else {
                                                                                switch (v2i) {
                                                                                    case 282: {
                                                                                        v2i = 8;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                    case 283: {
                                                                                        v2i = 12;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                    case 284: {
                                                                                        v2i = 10;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                    case 285: {
                                                                                        v2i = 7;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                    case 286: {
                                                                                        v2i = 19;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                    case 287: {
                                                                                        v2i = 20;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                    default: {
                                                                                        v2i = 21;
                                                                                        resultI = v2i;
                                                                                        return resultI;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_D0_handler(pc, e);
                if (h < 0) {
                    xm_D0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_D0_ctypes = {
    };
    private static final int[] xm_D0_handlers = {
        
    };
    private static int xm_D0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_D0_handlers.length; i += 4) {
            if (pc < xm_D0_handlers[i] || pc >= xm_D0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_D0_handlers[i + 3];
            if (ti < 0 || xm_D0_ctypes[ti].isInstance(obj)) {
                return xm_D0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmD1() {
        xm_D1State st = new xm_D1State();
        st.v2o = this;
        xm_D1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_D1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_D1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_D1_run(xm_D1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        pc = 0;
                        v0o = ((LuaStringHelper2) v2o).luaString32;
                        pc = 1;
                        v0i = ((LexToken) v0o).kind;
                        v0o = null;
                        v1i = 59;
                        v1o = null;
                        M8: {
                            if ((v0i == v1i && v0o == v1o)) {
                                break M8;
                            } else {
                                v1i = 288;
                                v1o = null;
                                if ((v0i != v1i || v0o != v1o)) {
                                    return;
                                } else {
                                    break M8;
                                }
                            }
                        }
                        pc = 8;
                        ((LuaStringHelper2) v2o).runXmE1();
                        continue L0;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_D1_handler(pc, e);
                if (h < 0) {
                    xm_D1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_D1_ctypes = {
    };
    private static final int[] xm_D1_handlers = {
        
    };
    private static int xm_D1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_D1_handlers.length; i += 4) {
            if (pc < xm_D1_handlers[i] || pc >= xm_D1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_D1_handlers[i + 3];
            if (ti < 0 || xm_D1_ctypes[ti].isInstance(obj)) {
                return xm_D1_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmE0(int v2i) {
        xm_E0State st = new xm_E0State();
        st.v1o = this;
        st.v2i = v2i;
        return xm_E0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_E0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_E0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_E0_run(xm_E0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 35;
                    v0o = null;
                    if ((v2i == v0i && v2o == v0o)) {
                        v2i = 2;
                        resultI = v2i;
                        return resultI;
                    } else {
                        v0i = 45;
                        v0o = null;
                        if ((v2i == v0i && v2o == v0o)) {
                            v2i = 0;
                            resultI = v2i;
                            return resultI;
                        } else {
                            v0i = 126;
                            v0o = null;
                            if ((v2i == v0i && v2o == v0o)) {
                                v2i = 4;
                                resultI = v2i;
                                return resultI;
                            } else {
                                v0i = 271;
                                v0o = null;
                                if ((v2i == v0i && v2o == v0o)) {
                                    v2i = 1;
                                    resultI = v2i;
                                    return resultI;
                                } else {
                                    v2i = 3;
                                    resultI = v2i;
                                    return resultI;
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_E0_handler(pc, e);
                if (h < 0) {
                    xm_E0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_E0_ctypes = {
    };
    private static final int[] xm_E0_handlers = {
        
    };
    private static int xm_E0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_E0_handlers.length; i += 4) {
            if (pc < xm_E0_handlers[i] || pc >= xm_E0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_E0_handlers[i + 3];
            if (ti < 0 || xm_E0_ctypes[ti].isInstance(obj)) {
                return xm_E0_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    void runXmE1() {
        xm_E1State st = new xm_E1State();
        st.v3o = this;
        xm_E1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_E1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_E1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static void xm_E1_run(xm_E1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v3o).intValue7;
                    pc = 1;
                    ((LuaStringHelper2) v3o).runXmK02();
                    pc = 2;
                    v1o = ((LuaStringHelper2) v3o).luaString32;
                    pc = 3;
                    v1i = ((LexToken) v1o).kind;
                    v1o = null;
                    v2i = 59;
                    v2o = null;
                    M61: {
                        if ((v1i == v2i && v1o == v2o)) {
                            pc = 60;
                            ((LuaStringHelper2) v3o).runXmG1();
                            break M61;
                        } else {
                            v2i = 269;
                            v2o = null;
                            if ((v1i == v2i && v1o == v2o)) {
                                pc = 51;
                                ((LuaStringHelper2) v3o).runXmG1();
                                v0i = 265;
                                pc = 53;
                                tmpI = (((LuaStringHelper2) v3o).isXmL1(v0i)) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    pc = 58;
                                    ((LuaStringHelper2) v3o).runXmX0();
                                    break M61;
                                } else {
                                    pc = 56;
                                    ((LuaStringHelper2) v3o).runXmW0();
                                    break M61;
                                }
                            } else {
                                v2i = 278;
                                v2o = null;
                                if ((v1i == v2i && v1o == v2o)) {
                                    pc = 49;
                                    ((LuaStringHelper2) v3o).handleXmP1(v0i);
                                    break M61;
                                } else {
                                    v2i = 288;
                                    v2o = null;
                                    if ((v1i == v2i && v1o == v2o)) {
                                        pc = 44;
                                        ((LuaStringHelper2) v3o).runXmG1();
                                        pc = 45;
                                        tmpO = ((LuaStringHelper2) v3o).getXmG1();
                                        v1o = tmpO;
                                        pc = 47;
                                        ((LuaStringHelper2) v3o).handleXmR02((LuaString) v1o, v0i);
                                        break M61;
                                    } else {
                                        v2i = 258;
                                        v2o = null;
                                        M39: {
                                            if ((v1i == v2i && v1o == v2o)) {
                                                break M39;
                                            } else {
                                                v2i = 259;
                                                v2o = null;
                                                if ((v1i == v2i && v1o == v2o)) {
                                                    pc = 34;
                                                    ((LuaStringHelper2) v3o).runXmG1();
                                                    pc = 35;
                                                    ((LuaStringHelper2) v3o).runXmSRun();
                                                    v1i = 262;
                                                    pc = 37;
                                                    ((LuaStringHelper2) v3o).handleXmZRun2(v1i, v2i, v0i);
                                                    break M61;
                                                } else {
                                                    v2i = 273;
                                                    v2o = null;
                                                    if ((v1i == v2i && v1o == v2o)) {
                                                        pc = 32;
                                                        ((LuaStringHelper2) v3o).handleXmT1(v0i);
                                                        break M61;
                                                    } else {
                                                        v2i = 274;
                                                        v2o = null;
                                                        if ((v1i == v2i && v1o == v2o)) {
                                                            pc = 29;
                                                            ((LuaStringHelper2) v3o).runXmG1();
                                                            pc = 30;
                                                            ((LuaStringHelper2) v3o).runXmU1();
                                                            break M61;
                                                        } else {
                                                            switch (v1i) {
                                                                case 264: {
                                                                    pc = 27;
                                                                    ((LuaStringHelper2) v3o).handleXmZ02(v0i);
                                                                    break M61;
                                                                }
                                                                case 265: {
                                                                    pc = 25;
                                                                    ((LuaStringHelper2) v3o).handleXmC0(v0i);
                                                                    break M61;
                                                                }
                                                                case 266: {
                                                                    break M39;
                                                                }
                                                                case 267: {
                                                                    pc = 23;
                                                                    ((LuaStringHelper2) v3o).handleXmI02(v0i);
                                                                    break M61;
                                                                }
                                                                default: {
                                                                    pc = 21;
                                                                    ((LuaStringHelper2) v3o).runXmS02();
                                                                    break M61;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        pc = 39;
                                        v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                                        pc = 40;
                                        tmpI = ((LuaValueHelper2) v0o).getXmH0();
                                        v0i = tmpI;
                                        pc = 42;
                                        ((LuaStringHelper2) v3o).handleXmF0(v0i);
                                        break M61;
                                    }
                                }
                            }
                        }
                    }
                    pc = 61;
                    v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 62;
                    v1o = ((LuaValueHelper2) v0o).luaStringHelper4;
                    pc = 63;
                    v1i = ((LuaStringHelper4) v1o).intValue14;
                    pc = 64;
                    v2i = ((LuaValueHelper2) v0o).shortValue4;
                    M71: {
                        M70: {
                            if (v1i < v2i) {
                                break M70;
                            } else {
                                pc = 66;
                                v0i = ((LuaValueHelper2) v0o).shortValue2;
                                if (v2i < v0i) {
                                    break M70;
                                } else {
                                    v0i = 1;
                                    break M71;
                                }
                            }
                        }
                        v0i = 0;
                        break M71;
                    }
                    pc = 71;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 72;
                    v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 73;
                    v1i = ((LuaValueHelper2) v0o).shortValue2;
                    pc = 74;
                    ((LuaValueHelper2) v0o).shortValue4 = (short) v1i;
                    pc = 75;
                    ((LuaStringHelper2) v3o).runXmS0();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_E1_handler(pc, e);
                if (h < 0) {
                    xm_E1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_E1_ctypes = {
    };
    private static final int[] xm_E1_handlers = {
        
    };
    private static int xm_E1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_E1_handlers.length; i += 4) {
            if (pc < xm_E1_handlers[i] || pc >= xm_E1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_E1_handlers[i + 3];
            if (ti < 0 || xm_E1_ctypes[ti].isInstance(obj)) {
                return xm_E1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmF0(int v7i) {
        xm_F0State st = new xm_F0State();
        st.v6o = this;
        st.v7i = v7i;
        xm_F0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_F0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_F0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
    }

    private static void xm_F0_run(xm_F0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v4i = ((LuaStringHelper2) v6o).intValue7;
                    v0i = 266;
                    pc = 2;
                    tmpI = (((LuaStringHelper2) v6o).isXmL1(v0i)) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M7: {
                        if (v0i == 0 && v0o == null) {
                            pc = 9;
                            ((LuaStringHelper2) v6o).runXmG1();
                            v0o = "break";
                            pc = 11;
                            tmpO = LuaString.getBytes((String) v0o);
                            v0o = tmpO;
                            break M7;
                        } else {
                            pc = 5;
                            tmpO = ((LuaStringHelper2) v6o).getXmG1();
                            v0o = tmpO;
                            break M7;
                        }
                    }
                    v3o = v0o;
                    pc = 14;
                    v0o = ((LuaStringHelper2) v6o).luaStringXmTo;
                    pc = 15;
                    v1o = ((DynData) v0o).pendingGotos;
                    pc = 16;
                    v2i = ((DynData) v0o).pendingGotoCount;
                    v2i = v2i + 1;
                    pc = 18;
                    tmpO = CompilerConstants.grow((LabelDesc[]) v1o, v2i);
                    v1o = tmpO;
                    pc = 20;
                    ((DynData) v0o).pendingGotos = (LabelDesc[]) v1o;
                    pc = 21;
                    v0o = ((LuaStringHelper2) v6o).luaStringXmTo;
                    pc = 22;
                    v2i = ((DynData) v0o).pendingGotoCount;
                    v5i = v2i + 1;
                    pc = 24;
                    ((DynData) v0o).pendingGotoCount = v5i;
                    v0o = v6o;
                    v5i = v7i;
                    pc = 27;
                    tmpI = ((LuaStringHelper2) v0o).getXmD1((LabelDesc[]) v1o, v2i, (LuaString) v3o, v4i, v5i);
                    v7i = tmpI;
                    pc = 29;
                    tmpI = (((LuaStringHelper2) v6o).isXmV02(v7i)) ? 1 : 0;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_F0_handler(pc, e);
                if (h < 0) {
                    xm_F0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_F0_ctypes = {
    };
    private static final int[] xm_F0_handlers = {
        
    };
    private static int xm_F0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_F0_handlers.length; i += 4) {
            if (pc < xm_F0_handlers[i] || pc >= xm_F0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_F0_handlers[i + 3];
            if (ti < 0 || xm_F0_ctypes[ti].isInstance(obj)) {
                return xm_F0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmF1() {
        xm_F1State st = new xm_F1State();
        st.v2o = this;
        xm_F1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_F1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_F1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_F1_run(xm_F1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        v0i = 1;
                        pc = 1;
                        tmpI = (((LuaStringHelper2) v2o).isXmTRun((v0i != 0))) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        M9: {
                            if (v0i != 0 || v0o != null) {
                                break M9;
                            } else {
                                pc = 4;
                                v0o = ((LuaStringHelper2) v2o).luaString32;
                                pc = 5;
                                v0i = ((LexToken) v0o).kind;
                                v0o = null;
                                v1i = 274;
                                v1o = null;
                                pc = 7;
                                ((LuaStringHelper2) v2o).runXmE1();
                                if ((v0i != v1i || v0o != v1o)) {
                                    continue L0;
                                } else {
                                    break M9;
                                }
                            }
                        }
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_F1_handler(pc, e);
                if (h < 0) {
                    xm_F1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_F1_ctypes = {
    };
    private static final int[] xm_F1_handlers = {
        
    };
    private static int xm_F1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_F1_handlers.length; i += 4) {
            if (pc < xm_F1_handlers[i] || pc >= xm_F1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_F1_handlers[i + 3];
            if (ti < 0 || xm_F1_ctypes[ti].isInstance(obj)) {
                return xm_F1_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmG0(int v2i) {
        xm_G0State st = new xm_G0State();
        st.v1o = this;
        st.v2i = v2i;
        return xm_G0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_G0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_G0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static boolean xm_G0_run(xm_G0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 12;
                    v0o = null;
                    M8: {
                        M7: {
                            if ((v2i == v0i && v2o == v0o)) {
                                break M7;
                            } else {
                                v0i = 13;
                                v0o = null;
                                if ((v2i != v0i || v2o != v0o)) {
                                    v2i = 0;
                                    break M8;
                                } else {
                                    break M7;
                                }
                            }
                        }
                        v2i = 1;
                        break M8;
                    }
                    resultI = v2i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_G0_handler(pc, e);
                if (h < 0) {
                    xm_G0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_G0_ctypes = {
    };
    private static final int[] xm_G0_handlers = {
        
    };
    private static int xm_G0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_G0_handlers.length; i += 4) {
            if (pc < xm_G0_handlers[i] || pc >= xm_G0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_G0_handlers[i + 3];
            if (ti < 0 || xm_G0_ctypes[ti].isInstance(obj)) {
                return xm_G0_handlers[i + 2];
            }
        }
        return -1;
    }

    LuaString getXmG1() {
        xm_G1State st = new xm_G1State();
        st.v1o = this;
        return xm_G1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_G1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_G1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static LuaString xm_G1_run(xm_G1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 292;
                    pc = 1;
                    ((LuaStringHelper2) v1o).handleXmWRun2(v0i);
                    pc = 2;
                    v0o = ((LuaStringHelper2) v1o).luaString32;
                    pc = 3;
                    v0o = ((LexToken) v0o).semInfo;
                    pc = 4;
                    v0o = ((SemInfo) v0o).stringValue;
                    pc = 5;
                    ((LuaStringHelper2) v1o).runXmG1();
                    resultO = v0o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_G1_handler(pc, e);
                if (h < 0) {
                    xm_G1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_G1_ctypes = {
    };
    private static final int[] xm_G1_handlers = {
        
    };
    private static int xm_G1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_G1_handlers.length; i += 4) {
            if (pc < xm_G1_handlers[i] || pc >= xm_G1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_G1_handlers[i + 3];
            if (ti < 0 || xm_G1_ctypes[ti].isInstance(obj)) {
                return xm_G1_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmH1(ExpDesc v6o, int v7i) {
        xm_H1State st = new xm_H1State();
        st.v5o = this;
        st.v6o = v6o;
        st.v7i = v7i;
        return xm_H1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_H1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_H1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        Object v6o;
        int v7i;
    }

    private static int xm_H1_run(xm_H1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v5o).runXmK02();
                    pc = 1;
                    v0o = ((LuaStringHelper2) v5o).luaString32;
                    pc = 2;
                    v0i = ((LexToken) v0o).kind;
                    pc = 3;
                    tmpI = ((LuaStringHelper2) v5o).getXmE0(v0i);
                    v0i = tmpI;
                    v0o = null;
                    v1i = 3;
                    v1o = null;
                    M15: {
                        if ((v0i == v1i && v0o == v1o)) {
                            pc = 14;
                            ((LuaStringHelper2) v5o).handleXmZ1((ExpDesc) v6o);
                            break M15;
                        } else {
                            pc = 7;
                            v1i = ((LuaStringHelper2) v5o).intValue7;
                            pc = 8;
                            ((LuaStringHelper2) v5o).runXmG1();
                            v2i = 80;
                            pc = 10;
                            tmpI = ((LuaStringHelper2) v5o).getXmH1((ExpDesc) v6o, v2i);
                            pc = 11;
                            v2o = ((LuaStringHelper2) v5o).luaValueHelper22;
                            pc = 12;
                            ((LuaValueHelper2) v2o).handleXmY0(v0i, (ExpDesc) v6o, v1i);
                            break M15;
                        }
                    }
                    pc = 15;
                    v0o = ((LuaStringHelper2) v5o).luaString32;
                    pc = 16;
                    v0i = ((LexToken) v0o).kind;
                    pc = 17;
                    tmpI = ((LuaStringHelper2) v5o).getXmD02(v0i);
                    v0i = tmpI;
                    v0o = null;
                    L19: while (true) {
                        v1i = 21;
                        v1o = null;
                        M40: {
                            if ((v0i == v1i && v0o == v1o)) {
                                break M40;
                            } else {
                                pc = 21;
                                v1o = LuaStringHelper2.luaStringHelper6Array;
                                pc = 22;
                                v1o = ((Object[]) v1o)[v0i];
                                pc = 23;
                                v1i = ((OperatorPriority) v1o).byteValue;
                                if (v1i <= v7i) {
                                    break M40;
                                } else {
                                    pc = 26;
                                    v1o = new ExpDesc();
                                    pc = 27;
                                    v2i = ((LuaStringHelper2) v5o).intValue7;
                                    pc = 28;
                                    ((LuaStringHelper2) v5o).runXmG1();
                                    pc = 29;
                                    v3o = ((LuaStringHelper2) v5o).luaValueHelper22;
                                    pc = 30;
                                    ((LuaValueHelper2) v3o).handleXmF0(v0i, (ExpDesc) v6o);
                                    pc = 31;
                                    v3o = LuaStringHelper2.luaStringHelper6Array;
                                    pc = 32;
                                    v3o = ((Object[]) v3o)[v0i];
                                    pc = 33;
                                    v3i = ((OperatorPriority) v3o).byteValue2;
                                    pc = 34;
                                    tmpI = ((LuaStringHelper2) v5o).getXmH1((ExpDesc) v1o, v3i);
                                    v3i = tmpI;
                                    pc = 36;
                                    v4o = ((LuaStringHelper2) v5o).luaValueHelper22;
                                    pc = 37;
                                    ((LuaValueHelper2) v4o).handleXmX0(v0i, (ExpDesc) v6o, (ExpDesc) v1o, v2i);
                                    v0i = v3i;
                                    v0o = null;
                                    continue L19;
                                }
                            }
                        }
                        pc = 40;
                        ((LuaStringHelper2) v5o).runXmS0();
                        resultI = v0i;
                        return resultI;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_H1_handler(pc, e);
                if (h < 0) {
                    xm_H1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_H1_ctypes = {
    };
    private static final int[] xm_H1_handlers = {
        
    };
    private static int xm_H1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_H1_handlers.length; i += 4) {
            if (pc < xm_H1_handlers[i] || pc >= xm_H1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_H1_handlers[i + 3];
            if (ti < 0 || xm_H1_ctypes[ti].isInstance(obj)) {
                return xm_H1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmI02(int v4i) {
        xm_I0State st = new xm_I0State();
        st.v3o = this;
        st.v4i = v4i;
        xm_I0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_I0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_I0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_I0_run(xm_I0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v1i = 0xffffffff;
                    pc = 2;
                    v0o = new IntPtr(v1i);
                    L3: while (true) {
                        pc = 3;
                        ((LuaStringHelper2) v3o).handleXmK1((IntPtr) v0o);
                        pc = 4;
                        v1o = ((LuaStringHelper2) v3o).luaString32;
                        pc = 5;
                        v1i = ((LexToken) v1o).kind;
                        v1o = null;
                        v2i = 261;
                        v2o = null;
                        if ((v1i != v2i || v1o != v2o)) {
                            v1i = 260;
                            pc = 10;
                            tmpI = (((LuaStringHelper2) v3o).isXmL1(v1i)) ? 1 : 0;
                            v1i = tmpI;
                            v1o = null;
                            M14: {
                                if (v1i == 0 && v1o == null) {
                                    break M14;
                                } else {
                                    pc = 13;
                                    ((LuaStringHelper2) v3o).runXmSRun();
                                    break M14;
                                }
                            }
                            v1i = 262;
                            v2i = 267;
                            pc = 16;
                            ((LuaStringHelper2) v3o).handleXmZRun2(v1i, v2i, v4i);
                            pc = 17;
                            v4o = ((LuaStringHelper2) v3o).luaValueHelper22;
                            pc = 18;
                            v0i = ((IntPtr) v0o).intValue;
                            pc = 19;
                            ((LuaValueHelper2) v4o).handleXmW0(v0i);
                            return;
                        } else {
                            continue L3;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_I0_handler(pc, e);
                if (h < 0) {
                    xm_I0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_I0_ctypes = {
    };
    private static final int[] xm_I0_handlers = {
        
    };
    private static int xm_I0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_I0_handlers.length; i += 4) {
            if (pc < xm_I0_handlers[i] || pc >= xm_I0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_I0_handlers[i + 3];
            if (ti < 0 || xm_I0_ctypes[ti].isInstance(obj)) {
                return xm_I0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmI12(ExpDesc v4o) {
        xm_I1State st = new xm_I1State();
        st.v3o = this;
        st.v4o = v4o;
        xm_I1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_I1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_I1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        Object v4o;
    }

    private static void xm_I1_run(xm_I1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v3o).intValue7;
                    pc = 1;
                    ((LuaStringHelper2) v3o).handleXmK12((ExpDesc) v4o);
                    L2: while (true) {
                        pc = 2;
                        v1o = ((LuaStringHelper2) v3o).luaString32;
                        pc = 3;
                        v1i = ((LexToken) v1o).kind;
                        v1o = null;
                        v2i = 40;
                        v2o = null;
                        M31: {
                            M35: {
                                if ((v1i == v2i && v1o == v2o)) {
                                    break M35;
                                } else {
                                    v2i = 46;
                                    v2o = null;
                                    if ((v1i == v2i && v1o == v2o)) {
                                        pc = 33;
                                        ((LuaStringHelper2) v3o).handleXmT03((ExpDesc) v4o);
                                        continue L2;
                                    } else {
                                        v2i = 58;
                                        v2o = null;
                                        if ((v1i == v2i && v1o == v2o)) {
                                            pc = 26;
                                            v1o = new ExpDesc();
                                            pc = 27;
                                            ((LuaStringHelper2) v3o).runXmG1();
                                            pc = 28;
                                            ((LuaStringHelper2) v3o).handleXmB03((ExpDesc) v1o);
                                            pc = 29;
                                            v2o = ((LuaStringHelper2) v3o).luaValueHelper22;
                                            pc = 30;
                                            ((LuaValueHelper2) v2o).handleXmF1((ExpDesc) v4o, (ExpDesc) v1o);
                                            break M31;
                                        } else {
                                            v2i = 91;
                                            v2o = null;
                                            if ((v1i == v2i && v1o == v2o)) {
                                                pc = 18;
                                                v1o = new ExpDesc();
                                                pc = 19;
                                                v2o = ((LuaStringHelper2) v3o).luaValueHelper22;
                                                pc = 20;
                                                ((LuaValueHelper2) v2o).handleXmN0((ExpDesc) v4o);
                                                pc = 21;
                                                ((LuaStringHelper2) v3o).handleXmQ1((ExpDesc) v1o);
                                                pc = 22;
                                                v2o = ((LuaStringHelper2) v3o).luaValueHelper22;
                                                pc = 23;
                                                ((LuaValueHelper2) v2o).handleXmE0((ExpDesc) v4o, (ExpDesc) v1o);
                                                continue L2;
                                            } else {
                                                v2i = 123;
                                                v2o = null;
                                                if ((v1i == v2i && v1o == v2o)) {
                                                    break M35;
                                                } else {
                                                    v2i = 293;
                                                    v2o = null;
                                                    if ((v1i == v2i && v1o == v2o)) {
                                                        break M35;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            pc = 35;
                            v1o = ((LuaStringHelper2) v3o).luaValueHelper22;
                            pc = 36;
                            ((LuaValueHelper2) v1o).handleXmO0((ExpDesc) v4o);
                            break M31;
                        }
                        pc = 31;
                        ((LuaStringHelper2) v3o).handleXmA0((ExpDesc) v4o, v0i);
                        continue L2;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_I1_handler(pc, e);
                if (h < 0) {
                    xm_I1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_I1_ctypes = {
    };
    private static final int[] xm_I1_handlers = {
        
    };
    private static int xm_I1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_I1_handlers.length; i += 4) {
            if (pc < xm_I1_handlers[i] || pc >= xm_I1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_I1_handlers[i + 3];
            if (ti < 0 || xm_I1_ctypes[ti].isInstance(obj)) {
                return xm_I1_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmJ0() {
        xm_J0State st = new xm_J0State();
        st.v2o = this;
        xm_J0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_J0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_J0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_J0_run(xm_J0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v2o).intValue6;
                    v0o = null;
                    pc = 1;
                    tmpI = (((LuaStringHelper2) v2o).isXmJ0()) ? 1 : 0;
                    v1i = tmpI;
                    pc = 3;
                    CompilerConstants.compilerAssert((v1i != 0));
                    pc = 4;
                    ((LuaStringHelper2) v2o).runXmH1();
                    pc = 5;
                    tmpI = (((LuaStringHelper2) v2o).isXmJ0()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    M11: {
                        if (v1i == 0 && v1o == null) {
                            break M11;
                        } else {
                            pc = 8;
                            v1i = ((LuaStringHelper2) v2o).intValue6;
                            v1o = null;
                            if ((v1i == v0i && v1o == v0o)) {
                                break M11;
                            } else {
                                pc = 10;
                                ((LuaStringHelper2) v2o).runXmH1();
                                break M11;
                            }
                        }
                    }
                    pc = 11;
                    v0i = ((LuaStringHelper2) v2o).intValue7;
                    v0i = v0i + 1;
                    pc = 13;
                    ((LuaStringHelper2) v2o).intValue7 = v0i;
                    v1i = 2147483645;
                    M18: {
                        if (v0i < v1i) {
                            break M18;
                        } else {
                            v0o = "chunk has too many lines (> 2147483645)";
                            pc = 17;
                            ((LuaStringHelper2) v2o).handleXmJ12((String) v0o);
                            break M18;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_J0_handler(pc, e);
                if (h < 0) {
                    xm_J0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_J0_ctypes = {
    };
    private static final int[] xm_J0_handlers = {
        
    };
    private static int xm_J0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_J0_handlers.length; i += 4) {
            if (pc < xm_J0_handlers[i] || pc >= xm_J0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_J0_handlers[i + 3];
            if (ti < 0 || xm_J0_ctypes[ti].isInstance(obj)) {
                return xm_J0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmJ12(String v2o) {
        xm_J1State st = new xm_J1State();
        st.v1o = this;
        st.v2o = v2o;
        xm_J1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_J1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_J1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        Object v2o;
    }

    private static void xm_J1_run(xm_J1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v1o).luaString32;
                    pc = 1;
                    v0i = ((LexToken) v0o).kind;
                    pc = 2;
                    ((LuaStringHelper2) v1o).handleXmT0((String) v2o, v0i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_J1_handler(pc, e);
                if (h < 0) {
                    xm_J1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_J1_ctypes = {
    };
    private static final int[] xm_J1_handlers = {
        
    };
    private static int xm_J1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_J1_handlers.length; i += 4) {
            if (pc < xm_J1_handlers[i] || pc >= xm_J1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_J1_handlers[i + 3];
            if (ti < 0 || xm_J1_ctypes[ti].isInstance(obj)) {
                return xm_J1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmK1(IntPtr v6o) {
        xm_K1State st = new xm_K1State();
        st.v5o = this;
        st.v6o = v6o;
        xm_K1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_K1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_K1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_K1_run(xm_K1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    pc = 3;
                    v1o = new BlockCount();
                    pc = 4;
                    ((LuaStringHelper2) v5o).runXmG1();
                    pc = 5;
                    ((LuaStringHelper2) v5o).handleXmR0((ExpDesc) v0o);
                    v2i = 275;
                    pc = 7;
                    ((LuaStringHelper2) v5o).handleXmC02(v2i);
                    pc = 8;
                    v2o = ((LuaStringHelper2) v5o).luaString32;
                    pc = 9;
                    v2i = ((LexToken) v2o).kind;
                    v2o = null;
                    v3i = 266;
                    v3o = null;
                    v4i = 0;
                    M40: {
                        M23: {
                            if ((v2i == v3i && v2o == v3o)) {
                                break M23;
                            } else {
                                v3i = 258;
                                v3o = null;
                                if ((v2i != v3i || v2o != v3o)) {
                                    pc = 16;
                                    v2o = ((LuaStringHelper2) v5o).luaValueHelper22;
                                    pc = 17;
                                    ((LuaValueHelper2) v2o).handleXmC0((ExpDesc) v0o);
                                    pc = 18;
                                    v2o = ((LuaStringHelper2) v5o).luaValueHelper22;
                                    pc = 19;
                                    ((LuaValueHelper2) v2o).handleXmJ02((BlockCount) v1o, (v4i != 0));
                                    pc = 20;
                                    v0o = ((ExpDesc) v0o).falseJumps;
                                    pc = 21;
                                    v0i = ((IntPtr) v0o).intValue;
                                    break M40;
                                } else {
                                    break M23;
                                }
                            }
                        }
                        pc = 23;
                        v2o = ((LuaStringHelper2) v5o).luaValueHelper22;
                        pc = 24;
                        ((LuaValueHelper2) v2o).handleXmB0((ExpDesc) v0o);
                        pc = 25;
                        v2o = ((LuaStringHelper2) v5o).luaValueHelper22;
                        pc = 26;
                        ((LuaValueHelper2) v2o).handleXmJ02((BlockCount) v1o, (v4i != 0));
                        pc = 27;
                        v0o = ((ExpDesc) v0o).trueJumps;
                        pc = 28;
                        v0i = ((IntPtr) v0o).intValue;
                        pc = 29;
                        ((LuaStringHelper2) v5o).handleXmF0(v0i);
                        pc = 30;
                        ((LuaStringHelper2) v5o).runXmD1();
                        pc = 31;
                        tmpI = (((LuaStringHelper2) v5o).isXmTRun((v4i != 0))) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        if (v0i == 0 && v0o == null) {
                            pc = 37;
                            v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                            pc = 38;
                            tmpI = ((LuaValueHelper2) v0o).getXmH0();
                            v0i = tmpI;
                            break M40;
                        } else {
                            pc = 34;
                            v6o = ((LuaStringHelper2) v5o).luaValueHelper22;
                            pc = 35;
                            ((LuaValueHelper2) v6o).runXmK0();
                            return;
                        }
                    }
                    pc = 40;
                    ((LuaStringHelper2) v5o).runXmF1();
                    pc = 41;
                    v1o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 42;
                    ((LuaValueHelper2) v1o).runXmK0();
                    pc = 43;
                    v1o = ((LuaStringHelper2) v5o).luaString32;
                    pc = 44;
                    v1i = ((LexToken) v1o).kind;
                    v1o = null;
                    v2i = 260;
                    v2o = null;
                    M53: {
                        M49: {
                            if ((v1i == v2i && v1o == v2o)) {
                                break M49;
                            } else {
                                v2i = 261;
                                v2o = null;
                                if ((v1i != v2i || v1o != v2o)) {
                                    break M53;
                                } else {
                                    break M49;
                                }
                            }
                        }
                        pc = 49;
                        v1o = ((LuaStringHelper2) v5o).luaValueHelper22;
                        pc = 50;
                        tmpI = ((LuaValueHelper2) v1o).getXmH0();
                        v2i = tmpI;
                        pc = 52;
                        ((LuaValueHelper2) v1o).handleXmC02((IntPtr) v6o, v2i);
                        break M53;
                    }
                    pc = 53;
                    v6o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 54;
                    ((LuaValueHelper2) v6o).handleXmW0(v0i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_K1_handler(pc, e);
                if (h < 0) {
                    xm_K1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_K1_ctypes = {
    };
    private static final int[] xm_K1_handlers = {
        
    };
    private static int xm_K1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_K1_handlers.length; i += 4) {
            if (pc < xm_K1_handlers[i] || pc >= xm_K1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_K1_handlers[i + 3];
            if (ti < 0 || xm_K1_ctypes[ti].isInstance(obj)) {
                return xm_K1_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmL1(int v2i) {
        xm_L1State st = new xm_L1State();
        st.v1o = this;
        st.v2i = v2i;
        return xm_L1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_L1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_L1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static boolean xm_L1_run(xm_L1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v1o).luaString32;
                    pc = 1;
                    v0i = ((LexToken) v0o).kind;
                    v0o = null;
                    if ((v0i != v2i || v0o != v2o)) {
                        v2i = 0;
                        resultI = v2i;
                        return resultI != 0;
                    } else {
                        pc = 3;
                        ((LuaStringHelper2) v1o).runXmG1();
                        v2i = 1;
                        resultI = v2i;
                        return resultI != 0;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_L1_handler(pc, e);
                if (h < 0) {
                    xm_L1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_L1_ctypes = {
    };
    private static final int[] xm_L1_handlers = {
        
    };
    private static int xm_L1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_L1_handlers.length; i += 4) {
            if (pc < xm_L1_handlers[i] || pc >= xm_L1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_L1_handlers[i + 3];
            if (ti < 0 || xm_L1_ctypes[ti].isInstance(obj)) {
                return xm_L1_handlers[i + 2];
            }
        }
        return -1;
    }

    String getXmM12(int v4i) {
        xm_M1State st = new xm_M1State();
        st.v3o = this;
        st.v4i = v4i;
        return xm_M1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_M1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_M1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static String xm_M1_run(xm_M1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 257;
                    if (v4i >= v0i) {
                        pc = 32;
                        v0o = LuaStringHelper2.STRING_ARRAY2;
                        v1i = v4i + 0xfffffeff;
                        pc = 34;
                        v0o = ((Object[]) v0o)[v1i];
                        switch (v4i) {
                            case 289: {
                                resultO = v0o;
                                return (String) resultO;
                            }
                            case 290: {
                                resultO = v0o;
                                return (String) resultO;
                            }
                            case 291: {
                                resultO = v0o;
                                return (String) resultO;
                            }
                            case 292: {
                                resultO = v0o;
                                return (String) resultO;
                            }
                            case 293: {
                                resultO = v0o;
                                return (String) resultO;
                            }
                            default: {
                                pc = 37;
                                v4o = new StringBuilder();
                                v1i = 39;
                                pc = 39;
                                tmpO = ((StringBuilder) v4o).append((char) v1i);
                                pc = 40;
                                tmpO = ((StringBuilder) v4o).append((String) v0o);
                                pc = 41;
                                tmpO = ((StringBuilder) v4o).append((char) v1i);
                                pc = 42;
                                tmpO = ((StringBuilder) v4o).toString();
                                v4o = tmpO;
                                resultO = v4o;
                                return (String) resultO;
                            }
                        }
                    } else {
                        pc = 2;
                        tmpI = (LuaStringHelper2.isXmN02(v4i)) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        M23: {
                            if (v0i == 0 && v0o == null) {
                                pc = 26;
                                v0o = ((LuaStringHelper2) v3o).globalsHelperLuaString;
                                v4i = (char) v4i;
                                pc = 28;
                                tmpO = String.valueOf((char) v4i);
                                v4o = tmpO;
                                break M23;
                            } else {
                                pc = 5;
                                v0o = ((LuaStringHelper2) v3o).globalsHelperLuaString;
                                pc = 7;
                                v1o = new StringBuilder();
                                v2o = "'<\\";
                                pc = 9;
                                tmpO = ((StringBuilder) v1o).append((String) v2o);
                                pc = 10;
                                tmpO = ((StringBuilder) v1o).append(v4i);
                                v2o = ">' (symbol with decimal code ";
                                pc = 12;
                                tmpO = ((StringBuilder) v1o).append((String) v2o);
                                pc = 13;
                                tmpO = ((StringBuilder) v1o).append(v4i);
                                v2o = " or 0x";
                                pc = 15;
                                tmpO = ((StringBuilder) v1o).append((String) v2o);
                                pc = 16;
                                tmpO = Integer.toHexString(v4i);
                                v4o = tmpO;
                                pc = 18;
                                tmpO = ((StringBuilder) v1o).append((String) v4o);
                                v4o = ")";
                                pc = 20;
                                tmpO = ((StringBuilder) v1o).append((String) v4o);
                                pc = 21;
                                tmpO = ((StringBuilder) v1o).toString();
                                v4o = tmpO;
                                break M23;
                            }
                        }
                        pc = 23;
                        tmpO = ((CompileState) v0o).formatMessage((String) v4o);
                        v4o = tmpO;
                        resultO = v4o;
                        return (String) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_M1_handler(pc, e);
                if (h < 0) {
                    xm_M1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_M1_ctypes = {
    };
    private static final int[] xm_M1_handlers = {
        
    };
    private static int xm_M1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_M1_handlers.length; i += 4) {
            if (pc < xm_M1_handlers[i] || pc >= xm_M1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_M1_handlers[i + 3];
            if (ti < 0 || xm_M1_ctypes[ti].isInstance(obj)) {
                return xm_M1_handlers[i + 2];
            }
        }
        return -1;
    }

    String getXmN1(int v6i) {
        xm_N1State st = new xm_N1State();
        st.v5o = this;
        st.v6i = v6i;
        return xm_N1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_N1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_N1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static String xm_N1_run(xm_N1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    switch (v6i) {
                        case 290: {
                            pc = 5;
                            v6o = new StringBuilder();
                            v0i = 39;
                            pc = 7;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 9;
                            v2o = ((LuaStringHelper2) v5o).charArray;
                            v3i = 0;
                            pc = 11;
                            v4i = ((LuaStringHelper2) v5o).intValue9;
                            pc = 12;
                            v1o = new String((char[]) v2o, v3i, v4i);
                            pc = 13;
                            tmpO = ((StringBuilder) v6o).append((String) v1o);
                            pc = 14;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 15;
                            tmpO = ((StringBuilder) v6o).toString();
                            v6o = tmpO;
                            resultO = v6o;
                            return (String) resultO;
                        }
                        case 291: {
                            pc = 5;
                            v6o = new StringBuilder();
                            v0i = 39;
                            pc = 7;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 9;
                            v2o = ((LuaStringHelper2) v5o).charArray;
                            v3i = 0;
                            pc = 11;
                            v4i = ((LuaStringHelper2) v5o).intValue9;
                            pc = 12;
                            v1o = new String((char[]) v2o, v3i, v4i);
                            pc = 13;
                            tmpO = ((StringBuilder) v6o).append((String) v1o);
                            pc = 14;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 15;
                            tmpO = ((StringBuilder) v6o).toString();
                            v6o = tmpO;
                            resultO = v6o;
                            return (String) resultO;
                        }
                        case 292: {
                            pc = 5;
                            v6o = new StringBuilder();
                            v0i = 39;
                            pc = 7;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 9;
                            v2o = ((LuaStringHelper2) v5o).charArray;
                            v3i = 0;
                            pc = 11;
                            v4i = ((LuaStringHelper2) v5o).intValue9;
                            pc = 12;
                            v1o = new String((char[]) v2o, v3i, v4i);
                            pc = 13;
                            tmpO = ((StringBuilder) v6o).append((String) v1o);
                            pc = 14;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 15;
                            tmpO = ((StringBuilder) v6o).toString();
                            v6o = tmpO;
                            resultO = v6o;
                            return (String) resultO;
                        }
                        case 293: {
                            pc = 5;
                            v6o = new StringBuilder();
                            v0i = 39;
                            pc = 7;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 9;
                            v2o = ((LuaStringHelper2) v5o).charArray;
                            v3i = 0;
                            pc = 11;
                            v4i = ((LuaStringHelper2) v5o).intValue9;
                            pc = 12;
                            v1o = new String((char[]) v2o, v3i, v4i);
                            pc = 13;
                            tmpO = ((StringBuilder) v6o).append((String) v1o);
                            pc = 14;
                            tmpO = ((StringBuilder) v6o).append((char) v0i);
                            pc = 15;
                            tmpO = ((StringBuilder) v6o).toString();
                            v6o = tmpO;
                            resultO = v6o;
                            return (String) resultO;
                        }
                        default: {
                            pc = 1;
                            tmpO = ((LuaStringHelper2) v5o).getXmM12(v6i);
                            v6o = tmpO;
                            resultO = v6o;
                            return (String) resultO;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_N1_handler(pc, e);
                if (h < 0) {
                    xm_N1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_N1_ctypes = {
    };
    private static final int[] xm_N1_handlers = {
        
    };
    private static int xm_N1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_N1_handlers.length; i += 4) {
            if (pc < xm_N1_handlers[i] || pc >= xm_N1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_N1_handlers[i + 3];
            if (ti < 0 || xm_N1_ctypes[ti].isInstance(obj)) {
                return xm_N1_handlers[i + 2];
            }
        }
        return -1;
    }

    LuaStringHelper4 getXmORun() {
        xm_OState st = new xm_OState();
        st.v5o = this;
        return xm_O_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_O_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_OState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static LuaStringHelper4 xm_O_run(xm_OState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 1;
                    v1o = ((LuaValueHelper2) v0o).luaStringHelper4;
                    pc = 2;
                    v2o = ((LuaStringHelper4) v1o).luaStringHelper4Array;
                    v2i = 0;
                    M15: {
                        M7: {
                            if ((v2o == null && v2i == 0)) {
                                break M7;
                            } else {
                                pc = 4;
                                v3i = ((LuaValueHelper2) v0o).intValue4;
                                pc = 5;
                                v4i = Array.getLength(v2o);
                                if (v3i < v4i) {
                                    break M15;
                                } else {
                                    break M7;
                                }
                            }
                        }
                        pc = 7;
                        v0i = ((LuaValueHelper2) v0o).intValue4;
                        v0i = v0i * 2;
                        v3i = 1;
                        pc = 10;
                        tmpI = Math.max(v3i, v0i);
                        v0i = tmpI;
                        pc = 12;
                        tmpO = CompilerConstants.realloc((LuaStringHelper4[]) v2o, v0i);
                        v0o = tmpO;
                        pc = 14;
                        ((LuaStringHelper4) v1o).luaStringHelper4Array = (LuaStringHelper4[]) v0o;
                        break M15;
                    }
                    pc = 15;
                    v0o = ((LuaStringHelper4) v1o).luaStringHelper4Array;
                    pc = 16;
                    v1o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 17;
                    v2i = ((LuaValueHelper2) v1o).intValue4;
                    v3i = v2i + 1;
                    pc = 19;
                    ((LuaValueHelper2) v1o).intValue4 = v3i;
                    pc = 21;
                    v1o = new LuaStringHelper4();
                    pc = 22;
                    ((Object[]) v0o)[v2i] = v1o;
                    resultO = v1o;
                    return (LuaStringHelper4) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_O_handler(pc, e);
                if (h < 0) {
                    xm_O_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_O_ctypes = {
    };
    private static final int[] xm_O_handlers = {
        
    };
    private static int xm_O_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_O_handlers.length; i += 4) {
            if (pc < xm_O_handlers[i] || pc >= xm_O_handlers[i + 1]) {
                continue;
            }
            int ti = xm_O_handlers[i + 3];
            if (ti < 0 || xm_O_ctypes[ti].isInstance(obj)) {
                return xm_O_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmO12(LabelDesc v5o, LuaValueHelper2 v6o, BlockCount v7o) {
        xm_O1State st = new xm_O1State();
        st.v4o = this;
        st.v5o = v5o;
        st.v6o = v6o;
        st.v7o = v7o;
        xm_O1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_O1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_O1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
    }

    private static void xm_O1_run(xm_O1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v6i = ((LabelDesc) v5o).intValue2;
                    pc = 1;
                    ((LuaStringHelper2) v4o).intValue7 = v6i;
                    pc = 2;
                    v6o = ((LabelDesc) v5o).luaString2;
                    pc = 3;
                    tmpO = ((LuaString) v6o).getIndexOf4();
                    v6o = tmpO;
                    pc = 5;
                    tmpI = (LuaStringHelper2.isXmK0((String) v6o)) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    pc = 7;
                    v1o = ((LuaStringHelper2) v4o).globalsHelperLuaString;
                    M21: {
                        if (v0i == 0 && v0o == null) {
                            pc = 24;
                            v2o = new StringBuilder();
                            v3o = "no visible label '";
                            pc = 26;
                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                            pc = 27;
                            v3o = ((LabelDesc) v5o).luaString2;
                            pc = 28;
                            tmpO = ((StringBuilder) v2o).append(v3o);
                            v3o = "' for <goto> at line ";
                            pc = 30;
                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                            pc = 31;
                            v5i = ((LabelDesc) v5o).intValue2;
                            pc = 32;
                            tmpO = ((StringBuilder) v2o).append(v5i);
                            break M21;
                        } else {
                            pc = 10;
                            v2o = new StringBuilder();
                            v3o = "<";
                            pc = 12;
                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                            pc = 13;
                            v3o = ((LabelDesc) v5o).luaString2;
                            pc = 14;
                            tmpO = ((StringBuilder) v2o).append(v3o);
                            v3o = "> at line ";
                            pc = 16;
                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                            pc = 17;
                            v5i = ((LabelDesc) v5o).intValue2;
                            pc = 18;
                            tmpO = ((StringBuilder) v2o).append(v5i);
                            v5o = " not inside a loop";
                            pc = 20;
                            tmpO = ((StringBuilder) v2o).append((String) v5o);
                            break M21;
                        }
                    }
                    pc = 21;
                    tmpO = ((StringBuilder) v2o).toString();
                    v5o = tmpO;
                    pc = 34;
                    tmpO = ((CompileState) v1o).formatMessage((String) v5o);
                    v5o = tmpO;
                    M68: {
                        if (v0i != 0 || v0o != null) {
                            break M68;
                        } else {
                            pc = 37;
                            v0o = ((LuaStringHelper2) v4o).luaStringXmTo;
                            pc = 38;
                            v7i = ((BlockCount) v7o).firstLabel;
                            L39: while (true) {
                                pc = 39;
                                v1i = ((DynData) v0o).labelCount;
                                if (v7i >= v1i) {
                                    break M68;
                                } else {
                                    pc = 41;
                                    v1o = ((DynData) v0o).labels;
                                    pc = 42;
                                    v1o = ((Object[]) v1o)[v7i];
                                    v1i = 0;
                                    M66: {
                                        if ((v1o == null && v1i == 0)) {
                                            break M66;
                                        } else {
                                            pc = 44;
                                            v2o = ((LabelDesc) v1o).luaString2;
                                            v2i = 0;
                                            if ((v2o != null || v2i != 0)) {
                                                pc = 47;
                                                tmpO = ((LuaString) v2o).getIndexOf4();
                                                v2o = tmpO;
                                                pc = 49;
                                                tmpI = (((String) v2o).equalsIgnoreCase((String) v6o)) ? 1 : 0;
                                                v3i = tmpI;
                                                v3o = null;
                                                if (v3i == 0 && v3o == null) {
                                                    break M66;
                                                } else {
                                                    pc = 53;
                                                    v3o = new StringBuilder();
                                                    pc = 54;
                                                    tmpO = ((StringBuilder) v3o).append((String) v5o);
                                                    v5o = "\ndid you mean label '";
                                                    pc = 56;
                                                    tmpO = ((StringBuilder) v3o).append((String) v5o);
                                                    pc = 57;
                                                    tmpO = ((StringBuilder) v3o).append((String) v2o);
                                                    v5o = "' at line ";
                                                    pc = 59;
                                                    tmpO = ((StringBuilder) v3o).append((String) v5o);
                                                    pc = 60;
                                                    v5i = ((LabelDesc) v1o).intValue2;
                                                    pc = 61;
                                                    tmpO = ((StringBuilder) v3o).append(v5i);
                                                    v5i = 63;
                                                    pc = 63;
                                                    tmpO = ((StringBuilder) v3o).append((char) v5i);
                                                    pc = 64;
                                                    tmpO = ((StringBuilder) v3o).toString();
                                                    v5o = tmpO;
                                                    break M66;
                                                }
                                            } else {
                                                break M66;
                                            }
                                        }
                                    }
                                    v7i = v7i + 1;
                                    continue L39;
                                }
                            }
                        }
                    }
                    pc = 68;
                    ((LuaStringHelper2) v4o).handleXmX1((String) v5o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_O1_handler(pc, e);
                if (h < 0) {
                    xm_O1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_O1_ctypes = {
    };
    private static final int[] xm_O1_handlers = {
        
    };
    private static int xm_O1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_O1_handlers.length; i += 4) {
            if (pc < xm_O1_handlers[i] || pc >= xm_O1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_O1_handlers[i + 3];
            if (ti < 0 || xm_O1_ctypes[ti].isInstance(obj)) {
                return xm_O1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmPRun(int v2i, int v3i, ExpDesc v4o) {
        xm_PState st = new xm_PState();
        st.v1o = this;
        st.v2i = v2i;
        st.v3i = v3i;
        st.v4o = v4o;
        xm_P_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_P_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_PState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
    }

    private static void xm_P_run(xm_PState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v1o).luaValueHelper22;
                    v2i = v2i - v3i;
                    pc = 2;
                    v3i = ((ExpDesc) v4o).kind;
                    pc = 3;
                    tmpI = (((LuaStringHelper2) v1o).isXmG0(v3i)) ? 1 : 0;
                    v3i = tmpI;
                    v3o = null;
                    M22: {
                        if (v3i == 0 && v3o == null) {
                            pc = 15;
                            v3i = ((ExpDesc) v4o).kind;
                            v3o = null;
                            M18: {
                                if (v3i == 0 && v3o == null) {
                                    break M18;
                                } else {
                                    pc = 17;
                                    ((LuaValueHelper2) v0o).handleXmO0((ExpDesc) v4o);
                                    break M18;
                                }
                            }
                            if (v2i <= 0) {
                                break M22;
                            } else {
                                pc = 19;
                                v3i = ((LuaValueHelper2) v0o).shortValue4;
                                pc = 20;
                                ((LuaValueHelper2) v0o).handleXmB1(v2i);
                                pc = 21;
                                ((LuaValueHelper2) v0o).handleXmP0(v3i, v2i);
                                break M22;
                            }
                        } else {
                            v3i = 1;
                            v2i = v2i + v3i;
                            M10: {
                                if (v2i >= 0) {
                                    break M10;
                                } else {
                                    v2i = 0;
                                    break M10;
                                }
                            }
                            pc = 10;
                            ((LuaValueHelper2) v0o).handleXmJ1((ExpDesc) v4o, v2i);
                            if (v2i <= v3i) {
                                break M22;
                            } else {
                                v2i = v2i - v3i;
                                pc = 13;
                                ((LuaValueHelper2) v0o).handleXmB1(v2i);
                                break M22;
                            }
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_P_handler(pc, e);
                if (h < 0) {
                    xm_P_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_P_ctypes = {
    };
    private static final int[] xm_P_handlers = {
        
    };
    private static int xm_P_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_P_handlers.length; i += 4) {
            if (pc < xm_P_handlers[i] || pc >= xm_P_handlers[i + 1]) {
                continue;
            }
            int ti = xm_P_handlers[i + 3];
            if (ti < 0 || xm_P_ctypes[ti].isInstance(obj)) {
                return xm_P_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmP1(int v6i) {
        xm_P1State st = new xm_P1State();
        st.v5o = this;
        st.v6i = v6i;
        xm_P1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_P1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_P1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
    }

    private static void xm_P1_run(xm_P1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 2;
                    v1o = new BlockCount();
                    pc = 3;
                    ((LuaStringHelper2) v5o).runXmG1();
                    pc = 4;
                    tmpI = ((LuaValueHelper2) v0o).getXmZ0();
                    v2i = tmpI;
                    pc = 6;
                    tmpI = ((LuaStringHelper2) v5o).getXmH02();
                    v3i = tmpI;
                    v4i = 1;
                    pc = 9;
                    ((LuaValueHelper2) v0o).handleXmJ02((BlockCount) v1o, (v4i != 0));
                    v1i = 259;
                    pc = 11;
                    ((LuaStringHelper2) v5o).handleXmC02(v1i);
                    pc = 12;
                    ((LuaStringHelper2) v5o).runXmSRun();
                    pc = 13;
                    tmpI = ((LuaValueHelper2) v0o).getXmH0();
                    v1i = tmpI;
                    pc = 15;
                    ((LuaValueHelper2) v0o).handleXmT0(v1i, v2i);
                    v1i = 262;
                    v2i = 278;
                    pc = 18;
                    ((LuaStringHelper2) v5o).handleXmZRun2(v1i, v2i, v6i);
                    pc = 19;
                    ((LuaValueHelper2) v0o).runXmK0();
                    pc = 20;
                    ((LuaValueHelper2) v0o).handleXmW0(v3i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_P1_handler(pc, e);
                if (h < 0) {
                    xm_P1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_P1_ctypes = {
    };
    private static final int[] xm_P1_handlers = {
        
    };
    private static int xm_P1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_P1_handlers.length; i += 4) {
            if (pc < xm_P1_handlers[i] || pc >= xm_P1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_P1_handlers[i + 3];
            if (ti < 0 || xm_P1_ctypes[ti].isInstance(obj)) {
                return xm_P1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmQRun2(int v4i) {
        xm_QState st = new xm_QState();
        st.v3o = this;
        st.v4i = v4i;
        xm_Q_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Q_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_QState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_Q_run(xm_QState st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 1;
                    v1i = ((LuaValueHelper2) v0o).shortValue2;
                    v1i = v1i + v4i;
                    v1i = (short) v1i;
                    pc = 4;
                    ((LuaValueHelper2) v0o).shortValue2 = (short) v1i;
                    L5: while (true) {
                        if (v4i <= 0) {
                            return;
                        } else {
                            pc = 6;
                            v1i = ((LuaValueHelper2) v0o).shortValue2;
                            v1i = v1i - v4i;
                            pc = 8;
                            tmpO = ((LuaValueHelper2) v0o).getXmA0(v1i);
                            v1o = tmpO;
                            pc = 10;
                            v2i = ((LuaValueHelper2) v0o).intValue;
                            pc = 11;
                            ((LocalVariableInfo) v1o).intValue = v2i;
                            v4i = v4i + 0xffffffff;
                            continue L5;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_Q_handler(pc, e);
                if (h < 0) {
                    xm_Q_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Q_ctypes = {
    };
    private static final int[] xm_Q_handlers = {
        
    };
    private static int xm_Q_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Q_handlers.length; i += 4) {
            if (pc < xm_Q_handlers[i] || pc >= xm_Q_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Q_handlers[i + 3];
            if (ti < 0 || xm_Q_ctypes[ti].isInstance(obj)) {
                return xm_Q_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmQ1(ExpDesc v2o) {
        xm_Q1State st = new xm_Q1State();
        st.v1o = this;
        st.v2o = v2o;
        xm_Q1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Q1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Q1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static void xm_Q1_run(xm_Q1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v1o).runXmG1();
                    pc = 1;
                    ((LuaStringHelper2) v1o).handleXmR0((ExpDesc) v2o);
                    pc = 2;
                    v0o = ((LuaStringHelper2) v1o).luaValueHelper22;
                    pc = 3;
                    ((LuaValueHelper2) v0o).handleXmQ0((ExpDesc) v2o);
                    v2i = 93;
                    pc = 5;
                    ((LuaStringHelper2) v1o).handleXmC02(v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_Q1_handler(pc, e);
                if (h < 0) {
                    xm_Q1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Q1_ctypes = {
    };
    private static final int[] xm_Q1_handlers = {
        
    };
    private static int xm_Q1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Q1_handlers.length; i += 4) {
            if (pc < xm_Q1_handlers[i] || pc >= xm_Q1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Q1_handlers[i + 3];
            if (ti < 0 || xm_Q1_ctypes[ti].isInstance(obj)) {
                return xm_Q1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmRRun(LhsAssign v7o, int v8i) {
        xm_RState st = new xm_RState();
        st.v6o = this;
        st.v7o = v7o;
        st.v8i = v8i;
        xm_R_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_R_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_RState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static void xm_R_run(xm_RState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    pc = 2;
                    v1o = ((LhsAssign) v7o).target;
                    pc = 3;
                    v1i = ((ExpDesc) v1o).kind;
                    v2i = 9;
                    v2o = null;
                    v3i = 1;
                    v4i = 7;
                    M12: {
                        M11: {
                            if (v4i > v1i) {
                                break M11;
                            } else {
                                if (v1i > v2i) {
                                    break M11;
                                } else {
                                    v1i = 1;
                                    break M12;
                                }
                            }
                        }
                        v1i = 0;
                        break M12;
                    }
                    v4o = "syntax error";
                    pc = 13;
                    ((LuaStringHelper2) v6o).handleXmXRun2((v1i != 0), (String) v4o);
                    v1i = 44;
                    pc = 15;
                    tmpI = (((LuaStringHelper2) v6o).isXmL1(v1i)) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    M48: {
                        M43: {
                            if (v1i == 0 && v1o == null) {
                                v1i = 61;
                                pc = 31;
                                ((LuaStringHelper2) v6o).handleXmC02(v1i);
                                pc = 32;
                                tmpI = ((LuaStringHelper2) v6o).getXmQ02((ExpDesc) v0o);
                                v1i = tmpI;
                                v1o = null;
                                if ((v1i == v8i && v1o == v8o)) {
                                    pc = 52;
                                    v8o = ((LuaStringHelper2) v6o).luaValueHelper22;
                                    pc = 53;
                                    ((LuaValueHelper2) v8o).handleXmI1((ExpDesc) v0o);
                                    break M48;
                                } else {
                                    pc = 35;
                                    ((LuaStringHelper2) v6o).handleXmPRun(v8i, v1i, (ExpDesc) v0o);
                                    if (v1i <= v8i) {
                                        break M43;
                                    } else {
                                        pc = 37;
                                        v2o = ((LuaStringHelper2) v6o).luaValueHelper22;
                                        pc = 38;
                                        v4i = ((LuaValueHelper2) v2o).shortValue4;
                                        v1i = v1i - v8i;
                                        v4i = v4i - v1i;
                                        v8i = (short) v4i;
                                        pc = 42;
                                        ((LuaValueHelper2) v2o).shortValue4 = (short) v8i;
                                        break M43;
                                    }
                                }
                            } else {
                                pc = 19;
                                v1o = new LhsAssign();
                                pc = 20;
                                ((LhsAssign) v1o).prev = (LhsAssign) v7o;
                                pc = 21;
                                v4o = ((LhsAssign) v1o).target;
                                pc = 22;
                                ((LuaStringHelper2) v6o).handleXmI12((ExpDesc) v4o);
                                pc = 23;
                                v4o = ((LhsAssign) v1o).target;
                                pc = 24;
                                v5i = ((ExpDesc) v4o).kind;
                                v5o = null;
                                M27: {
                                    if ((v5i == v2i && v5o == v2o)) {
                                        break M27;
                                    } else {
                                        pc = 26;
                                        ((LuaStringHelper2) v6o).handleXmYRun2((LhsAssign) v7o, (ExpDesc) v4o);
                                        break M27;
                                    }
                                }
                                v8i = v8i + v3i;
                                pc = 28;
                                ((LuaStringHelper2) v6o).handleXmRRun((LhsAssign) v1o, v8i);
                                break M43;
                            }
                        }
                        pc = 43;
                        v8o = ((LuaStringHelper2) v6o).luaValueHelper22;
                        pc = 44;
                        v8i = ((LuaValueHelper2) v8o).shortValue4;
                        v8i = v8i - v3i;
                        v1i = 6;
                        pc = 47;
                        ((ExpDesc) v0o).init(v1i, v8i);
                        break M48;
                    }
                    pc = 48;
                    v8o = ((LuaStringHelper2) v6o).luaValueHelper22;
                    pc = 49;
                    v7o = ((LhsAssign) v7o).target;
                    pc = 50;
                    ((LuaValueHelper2) v8o).handleXmL1((ExpDesc) v7o, (ExpDesc) v0o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_R_handler(pc, e);
                if (h < 0) {
                    xm_R_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_R_ctypes = {
    };
    private static final int[] xm_R_handlers = {
        
    };
    private static int xm_R_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_R_handlers.length; i += 4) {
            if (pc < xm_R_handlers[i] || pc >= xm_R_handlers[i + 1]) {
                continue;
            }
            int ti = xm_R_handlers[i + 3];
            if (ti < 0 || xm_R_ctypes[ti].isInstance(obj)) {
                return xm_R_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmR02(LuaString luaString, int v11i) {
        xm_R0State st = new xm_R0State();
        st.v9o = this;
        st.v10o = luaString;
        st.v11i = v11i;
        xm_R0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_R0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_R0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        Object v9o;
        int v10i;
        long v10j;
        Object v10o;
        double v10d;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
    }

    private static void xm_R0_run(xm_R0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        int v8i = st.v8i;
        Object v9o = st.v9o;
        int v10i = st.v10i;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        Object v11o = st.v11o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v9o).luaValueHelper22;
                    pc = 1;
                    v1o = ((LuaStringHelper2) v9o).luaStringXmTo;
                    pc = 2;
                    v2o = ((DynData) v1o).labels;
                    pc = 3;
                    v1i = ((DynData) v1o).labelCount;
                    pc = 4;
                    ((LuaValueHelper2) v0o).handleXmPRun((LabelDesc[]) v2o, v1i, (LuaString) v10o);
                    v0i = 288;
                    pc = 6;
                    ((LuaStringHelper2) v9o).handleXmC02(v0i);
                    pc = 7;
                    v0o = ((LuaStringHelper2) v9o).luaStringXmTo;
                    pc = 8;
                    v1o = ((DynData) v0o).labels;
                    pc = 9;
                    v2i = ((DynData) v0o).labelCount;
                    v2i = v2i + 1;
                    pc = 11;
                    tmpO = CompilerConstants.grow((LabelDesc[]) v1o, v2i);
                    v4o = tmpO;
                    pc = 13;
                    ((DynData) v0o).labels = (LabelDesc[]) v4o;
                    pc = 14;
                    v0o = ((LuaStringHelper2) v9o).luaStringXmTo;
                    pc = 15;
                    v5i = ((DynData) v0o).labelCount;
                    v1i = v5i + 1;
                    pc = 17;
                    ((DynData) v0o).labelCount = v1i;
                    pc = 18;
                    v0o = ((LuaStringHelper2) v9o).luaValueHelper22;
                    pc = 19;
                    tmpI = ((LuaValueHelper2) v0o).getXmZ0();
                    v8i = tmpI;
                    v3o = v9o;
                    v6o = v10o;
                    v7i = v11i;
                    pc = 24;
                    tmpI = ((LuaStringHelper2) v3o).getXmD1((LabelDesc[]) v4o, v5i, (LuaString) v6o, v7i, v8i);
                    v10i = tmpI;
                    pc = 26;
                    ((LuaStringHelper2) v9o).runXmD1();
                    v11i = 0;
                    pc = 28;
                    tmpI = (((LuaStringHelper2) v9o).isXmTRun((v11i != 0))) ? 1 : 0;
                    v11i = tmpI;
                    v11o = null;
                    M38: {
                        if (v11i == 0 && v11o == null) {
                            break M38;
                        } else {
                            pc = 31;
                            v11o = ((LuaStringHelper2) v9o).luaStringXmTo;
                            pc = 32;
                            v11o = ((DynData) v11o).labels;
                            pc = 33;
                            v11o = ((Object[]) v11o)[v10i];
                            pc = 34;
                            v0o = ((LuaStringHelper2) v9o).luaValueHelper22;
                            pc = 35;
                            v0o = ((LuaValueHelper2) v0o).luaValueXmTo;
                            pc = 36;
                            v0i = ((BlockCount) v0o).activeLocalCount;
                            pc = 37;
                            ((LabelDesc) v11o).shortValue = (short) v0i;
                            break M38;
                        }
                    }
                    pc = 38;
                    v11o = ((LuaStringHelper2) v9o).luaStringXmTo;
                    pc = 39;
                    v11o = ((DynData) v11o).labels;
                    pc = 40;
                    v10o = ((Object[]) v11o)[v10i];
                    pc = 41;
                    ((LuaStringHelper2) v9o).handleXmU02((LabelDesc) v10o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_R0_handler(pc, e);
                if (h < 0) {
                    xm_R0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_R0_ctypes = {
    };
    private static final int[] xm_R0_handlers = {
        
    };
    private static int xm_R0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_R0_handlers.length; i += 4) {
            if (pc < xm_R0_handlers[i] || pc >= xm_R0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_R0_handlers[i + 3];
            if (ti < 0 || xm_R0_ctypes[ti].isInstance(obj)) {
                return xm_R0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmSRun() {
        xm_SState st = new xm_SState();
        st.v3o = this;
        xm_S_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_S_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_SState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static void xm_S_run(xm_SState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 2;
                    v1o = new BlockCount();
                    v2i = 0;
                    pc = 4;
                    ((LuaValueHelper2) v0o).handleXmJ02((BlockCount) v1o, (v2i != 0));
                    pc = 5;
                    ((LuaStringHelper2) v3o).runXmF1();
                    pc = 6;
                    ((LuaValueHelper2) v0o).runXmK0();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_S_handler(pc, e);
                if (h < 0) {
                    xm_S_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_S_ctypes = {
    };
    private static final int[] xm_S_handlers = {
        
    };
    private static int xm_S_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_S_handlers.length; i += 4) {
            if (pc < xm_S_handlers[i] || pc >= xm_S_handlers[i + 1]) {
                continue;
            }
            int ti = xm_S_handlers[i + 3];
            if (ti < 0 || xm_S_ctypes[ti].isInstance(obj)) {
                return xm_S_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmS0() {
        xm_S0State st = new xm_S0State();
        st.v2o = this;
        xm_S0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_S0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_S0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_S0_run(xm_S0State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).globalsHelperLuaString;
                    pc = 1;
                    v1i = ((CompileState) v0o).nestedCallCount;
                    v1i = v1i + 0xffffffff;
                    pc = 3;
                    ((CompileState) v0o).nestedCallCount = v1i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_S0_handler(pc, e);
                if (h < 0) {
                    xm_S0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_S0_ctypes = {
    };
    private static final int[] xm_S0_handlers = {
        
    };
    private static int xm_S0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_S0_handlers.length; i += 4) {
            if (pc < xm_S0_handlers[i] || pc >= xm_S0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_S0_handlers[i + 3];
            if (ti < 0 || xm_S0_ctypes[ti].isInstance(obj)) {
                return xm_S0_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmTRun(boolean z) {
        xm_TState st = new xm_TState();
        st.v2o = this;
        st.v3i = (z ? 1 : 0);
        return xm_T_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_T_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_TState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static boolean xm_T_run(xm_TState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).luaString32;
                    pc = 1;
                    v0i = ((LexToken) v0o).kind;
                    v0o = null;
                    v1i = 277;
                    v1o = null;
                    M10: {
                        if ((v0i == v1i && v0o == v1o)) {
                            break M10;
                        } else {
                            v3i = 289;
                            v3o = null;
                            M9: {
                                if ((v0i == v3i && v0o == v3o)) {
                                    break M9;
                                } else {
                                    switch (v0i) {
                                        case 260: {
                                            break M9;
                                        }
                                        case 261: {
                                            break M9;
                                        }
                                        case 262: {
                                            break M9;
                                        }
                                        default: {
                                            v3i = 0;
                                            resultI = v3i;
                                            return resultI != 0;
                                        }
                                    }
                                }
                            }
                            v3i = 1;
                            break M10;
                        }
                    }
                    resultI = v3i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_T_handler(pc, e);
                if (h < 0) {
                    xm_T_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_T_ctypes = {
    };
    private static final int[] xm_T_handlers = {
        
    };
    private static int xm_T_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_T_handlers.length; i += 4) {
            if (pc < xm_T_handlers[i] || pc >= xm_T_handlers[i + 1]) {
                continue;
            }
            int ti = xm_T_handlers[i + 3];
            if (ti < 0 || xm_T_ctypes[ti].isInstance(obj)) {
                return xm_T_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmT0(String v5o, int v6i) {
        xm_T0State st = new xm_T0State();
        st.v4o = this;
        st.v5o = v5o;
        st.v6i = v6i;
        xm_T0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_T0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_T0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_T0_run(xm_T0State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v4o).luaString2;
                    pc = 1;
                    tmpO = ((LuaString) v0o).getIndexOf4();
                    v0o = tmpO;
                    pc = 3;
                    tmpO = SubstringHelper.getSubstring((String) v0o);
                    v0o = tmpO;
                    pc = 5;
                    v1o = ((LuaStringHelper2) v4o).globalsHelperLuaString;
                    pc = 7;
                    v2o = new StringBuilder();
                    pc = 8;
                    tmpO = ((StringBuilder) v2o).append((String) v0o);
                    v3i = 58;
                    pc = 10;
                    tmpO = ((StringBuilder) v2o).append((char) v3i);
                    pc = 11;
                    v3i = ((LuaStringHelper2) v4o).intValue7;
                    pc = 12;
                    tmpO = ((StringBuilder) v2o).append(v3i);
                    v3o = ": ";
                    pc = 14;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 15;
                    tmpO = ((StringBuilder) v2o).append((String) v5o);
                    pc = 16;
                    tmpO = ((StringBuilder) v2o).toString();
                    v2o = tmpO;
                    pc = 18;
                    tmpO = ((CompileState) v1o).formatMessage((String) v2o);
                    M39: {
                        if (v6i == 0 && v6o == null) {
                            break M39;
                        } else {
                            pc = 21;
                            v1o = new StringBuilder();
                            pc = 22;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            v5o = " near ";
                            pc = 24;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            pc = 25;
                            tmpO = ((LuaStringHelper2) v4o).getXmN1(v6i);
                            v5o = tmpO;
                            pc = 27;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            pc = 28;
                            tmpO = ((StringBuilder) v1o).toString();
                            v5o = tmpO;
                            pc = 30;
                            v6o = ((LuaStringHelper2) v4o).globalsHelperLuaString;
                            pc = 32;
                            v1o = new StringBuilder();
                            v2o = "syntax error: ";
                            pc = 34;
                            tmpO = ((StringBuilder) v1o).append((String) v2o);
                            pc = 35;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            pc = 36;
                            tmpO = ((StringBuilder) v1o).toString();
                            v1o = tmpO;
                            pc = 38;
                            tmpO = ((CompileState) v6o).formatMessage((String) v1o);
                            break M39;
                        }
                    }
                    pc = 40;
                    v1i = ((LuaStringHelper2) v4o).intValue7;
                    pc = 41;
                    v6o = new LuaValueException((String) v0o, v1i, (String) v5o);
                    pc = 42;
                    throw (Throwable) v6o;
                }
            }
            } catch (Throwable e) {
                int h = xm_T0_handler(pc, e);
                if (h < 0) {
                    xm_T0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_T0_ctypes = {
    };
    private static final int[] xm_T0_handlers = {
        
    };
    private static int xm_T0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_T0_handlers.length; i += 4) {
            if (pc < xm_T0_handlers[i] || pc >= xm_T0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_T0_handlers[i + 3];
            if (ti < 0 || xm_T0_ctypes[ti].isInstance(obj)) {
                return xm_T0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmURun(ExpDesc v4o, boolean z, int v6i) {
        xm_UState st = new xm_UState();
        st.v3o = this;
        st.v4o = v4o;
        st.v5i = (z ? 1 : 0);
        st.v6i = v6i;
        xm_U_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_U_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_UState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
    }

    private static void xm_U_run(xm_UState st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new LuaValueHelper2();
                    pc = 3;
                    v1o = new BlockCount();
                    pc = 4;
                    tmpO = ((LuaStringHelper2) v3o).getXmORun();
                    v2o = tmpO;
                    pc = 6;
                    ((LuaValueHelper2) v0o).luaStringHelper4 = (LuaStringHelper4) v2o;
                    pc = 7;
                    ((LuaStringHelper4) v2o).intValue10 = v6i;
                    pc = 8;
                    ((LuaStringHelper2) v3o).handleXmI1((LuaValueHelper2) v0o, (BlockCount) v1o);
                    v1i = 40;
                    pc = 10;
                    ((LuaStringHelper2) v3o).handleXmC02(v1i);
                    M16: {
                        if (v5i == 0 && v5o == null) {
                            break M16;
                        } else {
                            v5o = "self";
                            pc = 13;
                            ((LuaStringHelper2) v3o).handleXmC1((String) v5o);
                            v5i = 1;
                            pc = 15;
                            ((LuaStringHelper2) v3o).handleXmQRun2(v5i);
                            break M16;
                        }
                    }
                    pc = 16;
                    ((LuaStringHelper2) v3o).runXmJ1();
                    v5i = 41;
                    pc = 18;
                    ((LuaStringHelper2) v3o).handleXmC02(v5i);
                    pc = 19;
                    ((LuaStringHelper2) v3o).runXmF1();
                    pc = 20;
                    v5o = ((LuaValueHelper2) v0o).luaStringHelper4;
                    pc = 21;
                    v0i = ((LuaStringHelper2) v3o).intValue7;
                    pc = 22;
                    ((LuaStringHelper4) v5o).intValue11 = v0i;
                    v5i = 262;
                    v0i = 265;
                    pc = 25;
                    ((LuaStringHelper2) v3o).handleXmZRun2(v5i, v0i, v6i);
                    pc = 26;
                    ((LuaStringHelper2) v3o).handleXmF03((ExpDesc) v4o);
                    pc = 27;
                    ((LuaStringHelper2) v3o).runXmD0();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_U_handler(pc, e);
                if (h < 0) {
                    xm_U_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_U_ctypes = {
    };
    private static final int[] xm_U_handlers = {
        
    };
    private static int xm_U_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_U_handlers.length; i += 4) {
            if (pc < xm_U_handlers[i] || pc >= xm_U_handlers[i + 1]) {
                continue;
            }
            int ti = xm_U_handlers[i + 3];
            if (ti < 0 || xm_U_ctypes[ti].isInstance(obj)) {
                return xm_U_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmU0(ConsControl v5o) {
        xm_U0State st = new xm_U0State();
        st.v4o = this;
        st.v5o = v5o;
        xm_U0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_U0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_U0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        Object v5o;
    }

    private static void xm_U0_run(xm_U0State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((ConsControl) v5o).lastItem;
                    pc = 1;
                    ((LuaStringHelper2) v4o).handleXmR0((ExpDesc) v0o);
                    pc = 2;
                    v0o = ((LuaStringHelper2) v4o).luaValueHelper22;
                    pc = 3;
                    v1i = ((ConsControl) v5o).arrayCount;
                    v2i = 2147483645;
                    v3o = "items in a constructor";
                    pc = 6;
                    ((LuaValueHelper2) v0o).handleXmORun(v1i, v2i, (String) v3o);
                    pc = 7;
                    v0i = ((ConsControl) v5o).arrayCount;
                    v0i = v0i + 1;
                    pc = 9;
                    ((ConsControl) v5o).arrayCount = v0i;
                    pc = 10;
                    v0i = ((ConsControl) v5o).pendingStore;
                    v0i = v0i + 1;
                    pc = 12;
                    ((ConsControl) v5o).pendingStore = v0i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_U0_handler(pc, e);
                if (h < 0) {
                    xm_U0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_U0_ctypes = {
    };
    private static final int[] xm_U0_handlers = {
        
    };
    private static int xm_U0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_U0_handlers.length; i += 4) {
            if (pc < xm_U0_handlers[i] || pc >= xm_U0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_U0_handlers[i + 3];
            if (ti < 0 || xm_U0_ctypes[ti].isInstance(obj)) {
                return xm_U0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmVRun() {
        xm_VState st = new xm_VState();
        st.v7o = this;
        xm_V_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_V_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_VState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        Object v7o;
    }

    private static void xm_V_run(xm_VState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        int v6i = st.v6i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0o = "break";
                    pc = 1;
                    tmpO = LuaString.getBytes((String) v0o);
                    v4o = tmpO;
                    pc = 3;
                    v0o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 4;
                    v1o = ((DynData) v0o).labels;
                    pc = 5;
                    v2i = ((DynData) v0o).labelCount;
                    v2i = v2i + 1;
                    pc = 7;
                    tmpO = CompilerConstants.grow((LabelDesc[]) v1o, v2i);
                    v2o = tmpO;
                    pc = 9;
                    ((DynData) v0o).labels = (LabelDesc[]) v2o;
                    pc = 10;
                    v0o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 11;
                    v3i = ((DynData) v0o).labelCount;
                    v1i = v3i + 1;
                    pc = 13;
                    ((DynData) v0o).labelCount = v1i;
                    v5i = 0;
                    pc = 15;
                    v0o = ((LuaStringHelper2) v7o).luaValueHelper22;
                    pc = 16;
                    v6i = ((LuaValueHelper2) v0o).intValue;
                    v1o = v7o;
                    pc = 18;
                    tmpI = ((LuaStringHelper2) v1o).getXmD1((LabelDesc[]) v2o, v3i, (LuaString) v4o, v5i, v6i);
                    v0i = tmpI;
                    pc = 20;
                    v1o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 21;
                    v1o = ((DynData) v1o).labels;
                    pc = 22;
                    v0o = ((Object[]) v1o)[v0i];
                    pc = 23;
                    ((LuaStringHelper2) v7o).handleXmU02((LabelDesc) v0o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_V_handler(pc, e);
                if (h < 0) {
                    xm_V_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_V_ctypes = {
    };
    private static final int[] xm_V_handlers = {
        
    };
    private static int xm_V_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_V_handlers.length; i += 4) {
            if (pc < xm_V_handlers[i] || pc >= xm_V_handlers[i + 1]) {
                continue;
            }
            int ti = xm_V_handlers[i + 3];
            if (ti < 0 || xm_V_ctypes[ti].isInstance(obj)) {
                return xm_V_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmV02(SemInfo v7o) {
        xm_V0State st = new xm_V0State();
        st.v6o = this;
        st.v7o = v7o;
        return xm_V0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_V0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_V0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
    }

    private static int xm_V0_run(xm_V0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    L1: while (true) {
                        pc = 1;
                        ((LuaStringHelper2) v6o).intValue9 = v0i;
                        L2: while (true) {
                            pc = 2;
                            v1i = ((LuaStringHelper2) v6o).intValue6;
                            v1o = null;
                            v2i = 0xffffffff;
                            v2o = null;
                            if ((v1i == v2i && v1o == v2o)) {
                                v7i = 289;
                                resultI = v7i;
                                return resultI;
                            } else {
                                v3i = 32;
                                v3o = null;
                                M162: {
                                    if ((v1i == v3i && v1o == v3o)) {
                                        break M162;
                                    } else {
                                        v3i = 34;
                                        v3o = null;
                                        v4i = 293;
                                        M160: {
                                            if ((v1i == v3i && v1o == v3o)) {
                                                break M160;
                                            } else {
                                                v3i = 39;
                                                v3o = null;
                                                if ((v1i == v3i && v1o == v3o)) {
                                                    break M160;
                                                } else {
                                                    v3i = 91;
                                                    v3o = null;
                                                    v5i = 61;
                                                    v5o = null;
                                                    M153: {
                                                        if ((v1i == v3i && v1o == v3o)) {
                                                            pc = 144;
                                                            tmpI = ((LuaStringHelper2) v6o).getXmC1();
                                                            v0i = tmpI;
                                                            v0o = null;
                                                            if ((v0i != v2i || v0o != v2o)) {
                                                                if (v0i < 0) {
                                                                    v7o = "invalid long string delimiter";
                                                                    pc = 152;
                                                                    ((LuaStringHelper2) v6o).handleXmT0((String) v7o, v4i);
                                                                    break M153;
                                                                } else {
                                                                    pc = 149;
                                                                    ((LuaStringHelper2) v6o).handleXmL1((SemInfo) v7o, v0i);
                                                                    resultI = v4i;
                                                                    return resultI;
                                                                }
                                                            } else {
                                                                resultI = v3i;
                                                                return resultI;
                                                            }
                                                        } else {
                                                            v4i = 126;
                                                            v4o = null;
                                                            if ((v1i == v4i && v1o == v4o)) {
                                                                pc = 137;
                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                pc = 138;
                                                                v7i = ((LuaStringHelper2) v6o).intValue6;
                                                                v7o = null;
                                                                if ((v7i != v5i || v7o != v5o)) {
                                                                    resultI = v4i;
                                                                    return resultI;
                                                                } else {
                                                                    pc = 140;
                                                                    ((LuaStringHelper2) v6o).runXmH1();
                                                                    v7i = 285;
                                                                    resultI = v7i;
                                                                    return resultI;
                                                                }
                                                            } else {
                                                                switch (v1i) {
                                                                    case 9: {
                                                                        break M162;
                                                                    }
                                                                    case 10: {
                                                                        pc = 135;
                                                                        ((LuaStringHelper2) v6o).runXmJ0();
                                                                        continue L2;
                                                                    }
                                                                    case 11: {
                                                                        break M162;
                                                                    }
                                                                    case 12: {
                                                                        break M162;
                                                                    }
                                                                    case 13: {
                                                                        pc = 135;
                                                                        ((LuaStringHelper2) v6o).runXmJ0();
                                                                        continue L2;
                                                                    }
                                                                    default: {
                                                                        v4i = 290;
                                                                        switch (v1i) {
                                                                            case 45: {
                                                                                pc = 113;
                                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                                pc = 114;
                                                                                v1i = ((LuaStringHelper2) v6o).intValue6;
                                                                                v1o = null;
                                                                                v4i = 45;
                                                                                v4o = null;
                                                                                if ((v1i == v4i && v1o == v4o)) {
                                                                                    pc = 118;
                                                                                    ((LuaStringHelper2) v6o).runXmH1();
                                                                                    pc = 119;
                                                                                    v1i = ((LuaStringHelper2) v6o).intValue6;
                                                                                    v1o = null;
                                                                                    M128: {
                                                                                        if ((v1i != v3i || v1o != v3o)) {
                                                                                            break M128;
                                                                                        } else {
                                                                                            pc = 121;
                                                                                            tmpI = ((LuaStringHelper2) v6o).getXmC1();
                                                                                            v1i = tmpI;
                                                                                            pc = 123;
                                                                                            ((LuaStringHelper2) v6o).intValue9 = v0i;
                                                                                            if (v1i < 0) {
                                                                                                break M128;
                                                                                            } else {
                                                                                                v2o = null;
                                                                                                pc = 126;
                                                                                                ((LuaStringHelper2) v6o).handleXmL1((SemInfo) v2o, v1i);
                                                                                                continue L1;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    L128: while (true) {
                                                                                        pc = 128;
                                                                                        tmpI = (((LuaStringHelper2) v6o).isXmJ0()) ? 1 : 0;
                                                                                        v1i = tmpI;
                                                                                        v1o = null;
                                                                                        if (v1i != 0 || v1o != null) {
                                                                                            continue L2;
                                                                                        } else {
                                                                                            pc = 131;
                                                                                            v1i = ((LuaStringHelper2) v6o).intValue6;
                                                                                            v1o = null;
                                                                                            if ((v1i == v2i && v1o == v2o)) {
                                                                                                continue L2;
                                                                                            } else {
                                                                                                pc = 133;
                                                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                                                continue L128;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    resultI = v4i;
                                                                                    return resultI;
                                                                                }
                                                                            }
                                                                            case 46: {
                                                                                pc = 93;
                                                                                ((LuaStringHelper2) v6o).runXmW1();
                                                                                v1o = ".";
                                                                                pc = 95;
                                                                                tmpI = (((LuaStringHelper2) v6o).isXmA0((String) v1o)) ? 1 : 0;
                                                                                v2i = tmpI;
                                                                                v2o = null;
                                                                                if (v2i == 0 && v2o == null) {
                                                                                    pc = 105;
                                                                                    v1i = ((LuaStringHelper2) v6o).intValue6;
                                                                                    pc = 106;
                                                                                    tmpI = (LuaStringHelper2.isXmO0(v1i)) ? 1 : 0;
                                                                                    v1i = tmpI;
                                                                                    v1o = null;
                                                                                    if (v1i != 0 || v1o != null) {
                                                                                        pc = 111;
                                                                                        ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                        resultI = v4i;
                                                                                        return resultI;
                                                                                    } else {
                                                                                        v7i = 46;
                                                                                        resultI = v7i;
                                                                                        return resultI;
                                                                                    }
                                                                                } else {
                                                                                    pc = 98;
                                                                                    tmpI = (((LuaStringHelper2) v6o).isXmA0((String) v1o)) ? 1 : 0;
                                                                                    v7i = tmpI;
                                                                                    v7o = null;
                                                                                    if (v7i == 0 && v7o == null) {
                                                                                        v7i = 280;
                                                                                        resultI = v7i;
                                                                                        return resultI;
                                                                                    } else {
                                                                                        v7i = 281;
                                                                                        resultI = v7i;
                                                                                        return resultI;
                                                                                    }
                                                                                }
                                                                            }
                                                                            case 47: {
                                                                                pc = 85;
                                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                                pc = 86;
                                                                                v7i = ((LuaStringHelper2) v6o).intValue6;
                                                                                v7o = null;
                                                                                v0i = 47;
                                                                                v0o = null;
                                                                                if ((v7i != v0i || v7o != v0o)) {
                                                                                    resultI = v0i;
                                                                                    return resultI;
                                                                                } else {
                                                                                    pc = 89;
                                                                                    ((LuaStringHelper2) v6o).runXmH1();
                                                                                    v7i = 279;
                                                                                    resultI = v7i;
                                                                                    return resultI;
                                                                                }
                                                                            }
                                                                            case 48: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 49: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 50: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 51: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 52: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 53: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 54: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 55: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 56: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 57: {
                                                                                v0i = 1;
                                                                                pc = 83;
                                                                                ((LuaStringHelper2) v6o).handleXmM1((SemInfo) v7o, (v0i != 0));
                                                                                resultI = v4i;
                                                                                return resultI;
                                                                            }
                                                                            case 58: {
                                                                                pc = 74;
                                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                                pc = 75;
                                                                                v7i = ((LuaStringHelper2) v6o).intValue6;
                                                                                v7o = null;
                                                                                v0i = 58;
                                                                                v0o = null;
                                                                                if ((v7i == v0i && v7o == v0o)) {
                                                                                    pc = 79;
                                                                                    ((LuaStringHelper2) v6o).runXmH1();
                                                                                    v7i = 288;
                                                                                    resultI = v7i;
                                                                                    return resultI;
                                                                                } else {
                                                                                    resultI = v0i;
                                                                                    return resultI;
                                                                                }
                                                                            }
                                                                            default: {
                                                                                switch (v1i) {
                                                                                    case 60: {
                                                                                        pc = 62;
                                                                                        ((LuaStringHelper2) v6o).runXmH1();
                                                                                        pc = 63;
                                                                                        v7i = ((LuaStringHelper2) v6o).intValue6;
                                                                                        v7o = null;
                                                                                        if ((v7i != v5i || v7o != v5o)) {
                                                                                            v0i = 60;
                                                                                            v0o = null;
                                                                                            if ((v7i != v0i || v7o != v0o)) {
                                                                                                resultI = v0i;
                                                                                                return resultI;
                                                                                            } else {
                                                                                                pc = 70;
                                                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                                                v7i = 286;
                                                                                                resultI = v7i;
                                                                                                return resultI;
                                                                                            }
                                                                                        } else {
                                                                                            pc = 65;
                                                                                            ((LuaStringHelper2) v6o).runXmH1();
                                                                                            v7i = 284;
                                                                                            resultI = v7i;
                                                                                            return resultI;
                                                                                        }
                                                                                    }
                                                                                    case 61: {
                                                                                        break M153;
                                                                                    }
                                                                                    case 62: {
                                                                                        pc = 50;
                                                                                        ((LuaStringHelper2) v6o).runXmH1();
                                                                                        pc = 51;
                                                                                        v7i = ((LuaStringHelper2) v6o).intValue6;
                                                                                        v7o = null;
                                                                                        if ((v7i != v5i || v7o != v5o)) {
                                                                                            v0i = 62;
                                                                                            v0o = null;
                                                                                            if ((v7i != v0i || v7o != v0o)) {
                                                                                                resultI = v0i;
                                                                                                return resultI;
                                                                                            } else {
                                                                                                pc = 58;
                                                                                                ((LuaStringHelper2) v6o).runXmH1();
                                                                                                v7i = 287;
                                                                                                resultI = v7i;
                                                                                                return resultI;
                                                                                            }
                                                                                        } else {
                                                                                            pc = 53;
                                                                                            ((LuaStringHelper2) v6o).runXmH1();
                                                                                            v7i = 283;
                                                                                            resultI = v7i;
                                                                                            return resultI;
                                                                                        }
                                                                                    }
                                                                                    default: {
                                                                                        pc = 21;
                                                                                        tmpI = (LuaStringHelper2.isXmM0(v1i)) ? 1 : 0;
                                                                                        v1i = tmpI;
                                                                                        v1o = null;
                                                                                        M30: {
                                                                                            if (v1i != 0 || v1o != null) {
                                                                                                break M30;
                                                                                            } else {
                                                                                                pc = 24;
                                                                                                v1i = ((LuaStringHelper2) v6o).intValue6;
                                                                                                v1o = null;
                                                                                                v2i = 95;
                                                                                                v2o = null;
                                                                                                if ((v1i != v2i || v1o != v2o)) {
                                                                                                    pc = 28;
                                                                                                    ((LuaStringHelper2) v6o).runXmH1();
                                                                                                    resultI = v1i;
                                                                                                    return resultI;
                                                                                                } else {
                                                                                                    break M30;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        L30: while (true) {
                                                                                            pc = 30;
                                                                                            ((LuaStringHelper2) v6o).runXmW1();
                                                                                            pc = 31;
                                                                                            v1i = ((LuaStringHelper2) v6o).intValue6;
                                                                                            pc = 32;
                                                                                            tmpI = (LuaStringHelper2.isXmL0(v1i)) ? 1 : 0;
                                                                                            v1i = tmpI;
                                                                                            v1o = null;
                                                                                            if (v1i != 0 || v1o != null) {
                                                                                                continue L30;
                                                                                            } else {
                                                                                                pc = 35;
                                                                                                v1o = ((LuaStringHelper2) v6o).charArray;
                                                                                                pc = 36;
                                                                                                v2i = ((LuaStringHelper2) v6o).intValue9;
                                                                                                pc = 37;
                                                                                                tmpO = ((LuaStringHelper2) v6o).getXmF1((char[]) v1o, v0i, v2i);
                                                                                                v0o = tmpO;
                                                                                                pc = 39;
                                                                                                v1o = LuaStringHelper2.HASHTABLE2;
                                                                                                pc = 40;
                                                                                                tmpO = ((Hashtable) v1o).get(v0o);
                                                                                                v1o = tmpO;
                                                                                                pc = 42;
                                                                                                v1o = (Integer) v1o;
                                                                                                v1i = 0;
                                                                                                if ((v1o == null && v1i == 0)) {
                                                                                                    pc = 47;
                                                                                                    ((SemInfo) v7o).stringValue = (LuaString) v0o;
                                                                                                    v7i = 292;
                                                                                                    resultI = v7i;
                                                                                                    return resultI;
                                                                                                } else {
                                                                                                    pc = 44;
                                                                                                    tmpI = ((Integer) v1o).intValue();
                                                                                                    v7i = tmpI;
                                                                                                    resultI = v7i;
                                                                                                    return resultI;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    pc = 153;
                                                    ((LuaStringHelper2) v6o).runXmH1();
                                                    pc = 154;
                                                    v7i = ((LuaStringHelper2) v6o).intValue6;
                                                    v7o = null;
                                                    if ((v7i == v5i && v7o == v5o)) {
                                                        pc = 157;
                                                        ((LuaStringHelper2) v6o).runXmH1();
                                                        v7i = 282;
                                                        resultI = v7i;
                                                        return resultI;
                                                    } else {
                                                        resultI = v5i;
                                                        return resultI;
                                                    }
                                                }
                                            }
                                        }
                                        pc = 160;
                                        ((LuaStringHelper2) v6o).handleXmN1(v1i, (SemInfo) v7o);
                                        resultI = v4i;
                                        return resultI;
                                    }
                                }
                                pc = 162;
                                ((LuaStringHelper2) v6o).runXmH1();
                                continue L2;
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_V0_handler(pc, e);
                if (h < 0) {
                    xm_V0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_V0_ctypes = {
    };
    private static final int[] xm_V0_handlers = {
        
    };
    private static int xm_V0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_V0_handlers.length; i += 4) {
            if (pc < xm_V0_handlers[i] || pc >= xm_V0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_V0_handlers[i + 3];
            if (ti < 0 || xm_V0_ctypes[ti].isInstance(obj)) {
                return xm_V0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmWRun2(int v2i) {
        xm_WState st = new xm_WState();
        st.v1o = this;
        st.v2i = v2i;
        xm_W_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_W_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_WState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        Object v2o;
    }

    private static void xm_W_run(xm_WState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v1o).luaString32;
                    pc = 1;
                    v0i = ((LexToken) v0o).kind;
                    v0o = null;
                    M4: {
                        if ((v0i == v2i && v0o == v2o)) {
                            break M4;
                        } else {
                            pc = 3;
                            ((LuaStringHelper2) v1o).handleXmL02(v2i);
                            break M4;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_W_handler(pc, e);
                if (h < 0) {
                    xm_W_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_W_ctypes = {
    };
    private static final int[] xm_W_handlers = {
        
    };
    private static int xm_W_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_W_handlers.length; i += 4) {
            if (pc < xm_W_handlers[i] || pc >= xm_W_handlers[i + 1]) {
                continue;
            }
            int ti = xm_W_handlers[i + 3];
            if (ti < 0 || xm_W_ctypes[ti].isInstance(obj)) {
                return xm_W_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmW0() {
        xm_W0State st = new xm_W0State();
        st.v5o = this;
        xm_W0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_W0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_W0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static void xm_W0_run(xm_W0State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    pc = 2;
                    v1o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 3;
                    tmpO = ((LuaStringHelper2) v5o).getXmG1();
                    v2o = tmpO;
                    pc = 5;
                    ((LuaStringHelper2) v5o).handleXmB1((LuaString) v2o);
                    v2i = 1;
                    pc = 7;
                    ((LuaStringHelper2) v5o).handleXmQRun2(v2i);
                    v3i = 0;
                    pc = 9;
                    v4i = ((LuaStringHelper2) v5o).intValue7;
                    pc = 10;
                    ((LuaStringHelper2) v5o).handleXmURun((ExpDesc) v0o, (v3i != 0), v4i);
                    pc = 11;
                    v0i = ((LuaValueHelper2) v1o).shortValue2;
                    v0i = v0i - v2i;
                    pc = 13;
                    tmpO = ((LuaValueHelper2) v1o).getXmA0(v0i);
                    v0o = tmpO;
                    pc = 15;
                    v1i = ((LuaValueHelper2) v1o).intValue;
                    pc = 16;
                    ((LocalVariableInfo) v0o).intValue = v1i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_W0_handler(pc, e);
                if (h < 0) {
                    xm_W0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_W0_ctypes = {
    };
    private static final int[] xm_W0_handlers = {
        
    };
    private static int xm_W0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_W0_handlers.length; i += 4) {
            if (pc < xm_W0_handlers[i] || pc >= xm_W0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_W0_handlers[i + 3];
            if (ti < 0 || xm_W0_ctypes[ti].isInstance(obj)) {
                return xm_W0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmXRun2(boolean z, String v2o) {
        xm_XState st = new xm_XState();
        st.v0o = this;
        st.v1i = (z ? 1 : 0);
        st.v2o = v2o;
        xm_X_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_X_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_XState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
        Object v2o;
    }

    private static void xm_X_run(xm_XState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M2: {
                        if (v1i != 0) {
                            break M2;
                        } else {
                            pc = 1;
                            ((LuaStringHelper2) v0o).handleXmJ12((String) v2o);
                            break M2;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_X_handler(pc, e);
                if (h < 0) {
                    xm_X_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_X_ctypes = {
    };
    private static final int[] xm_X_handlers = {
        
    };
    private static int xm_X_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_X_handlers.length; i += 4) {
            if (pc < xm_X_handlers[i] || pc >= xm_X_handlers[i + 1]) {
                continue;
            }
            int ti = xm_X_handlers[i + 3];
            if (ti < 0 || xm_X_ctypes[ti].isInstance(obj)) {
                return xm_X_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmX0() {
        xm_X0State st = new xm_X0State();
        st.v4o = this;
        xm_X0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_X0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_X0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
    }

    private static void xm_X0_run(xm_X0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    v1i = 0;
                    v2i = 0;
                    L4: while (true) {
                        pc = 4;
                        tmpO = ((LuaStringHelper2) v4o).getXmG1();
                        v3o = tmpO;
                        pc = 6;
                        ((LuaStringHelper2) v4o).handleXmB1((LuaString) v3o);
                        v2i = v2i + 1;
                        v3i = 44;
                        pc = 9;
                        tmpI = (((LuaStringHelper2) v4o).isXmL1(v3i)) ? 1 : 0;
                        v3i = tmpI;
                        v3o = null;
                        if (v3i != 0 || v3o != null) {
                            continue L4;
                        } else {
                            v3i = 61;
                            pc = 13;
                            tmpI = (((LuaStringHelper2) v4o).isXmL1(v3i)) ? 1 : 0;
                            v3i = tmpI;
                            v3o = null;
                            M20: {
                                if (v3i == 0 && v3o == null) {
                                    pc = 19;
                                    ((ExpDesc) v0o).kind = v1i;
                                    break M20;
                                } else {
                                    pc = 16;
                                    tmpI = ((LuaStringHelper2) v4o).getXmQ02((ExpDesc) v0o);
                                    v1i = tmpI;
                                    break M20;
                                }
                            }
                            pc = 20;
                            ((LuaStringHelper2) v4o).handleXmPRun(v2i, v1i, (ExpDesc) v0o);
                            pc = 21;
                            ((LuaStringHelper2) v4o).handleXmQRun2(v2i);
                            return;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_X0_handler(pc, e);
                if (h < 0) {
                    xm_X0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_X0_ctypes = {
    };
    private static final int[] xm_X0_handlers = {
        
    };
    private static int xm_X0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_X0_handlers.length; i += 4) {
            if (pc < xm_X0_handlers[i] || pc >= xm_X0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_X0_handlers[i + 3];
            if (ti < 0 || xm_X0_ctypes[ti].isInstance(obj)) {
                return xm_X0_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void handleXmYRun2(LhsAssign v11o, ExpDesc v12o) {
        xm_YState st = new xm_YState();
        st.v10o = this;
        st.v11o = v11o;
        st.v12o = v12o;
        xm_Y_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Y_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_YState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
        Object v10o;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
    }

    private static void xm_Y_run(xm_YState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        Object v12o = st.v12o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v10o).luaValueHelper22;
                    pc = 1;
                    v1i = ((LuaValueHelper2) v0o).shortValue4;
                    v2i = 0;
                    v3i = 0;
                    v3o = null;
                    L4: while (true) {
                        v4i = 7;
                        v4o = null;
                        v5i = 1;
                        if ((v11o == null && v11i == 0)) {
                            M41: {
                                if (v3i == 0 && v3o == null) {
                                    break M41;
                                } else {
                                    pc = 32;
                                    v11i = ((ExpDesc) v12o).kind;
                                    v11o = null;
                                    M37: {
                                        if ((v11i != v4i || v11o != v4o)) {
                                            v11i = 5;
                                            break M37;
                                        } else {
                                            v11i = 0;
                                            break M37;
                                        }
                                    }
                                    pc = 37;
                                    v12o = ((ExpDesc) v12o).value;
                                    pc = 38;
                                    v12i = ((ExpDescValue) v12o).info;
                                    pc = 39;
                                    tmpI = ((LuaValueHelper2) v0o).codeABC(v11i, v1i, v12i, v2i);
                                    pc = 40;
                                    ((LuaValueHelper2) v0o).handleXmB1(v5i);
                                    break M41;
                                }
                            }
                            return;
                        } else {
                            pc = 7;
                            v6o = ((LhsAssign) v11o).target;
                            pc = 8;
                            v7i = ((ExpDesc) v6o).kind;
                            v7o = null;
                            v8i = 9;
                            v8o = null;
                            M29: {
                                if ((v7i != v8i || v7o != v8o)) {
                                    break M29;
                                } else {
                                    pc = 11;
                                    v6o = ((ExpDesc) v6o).value;
                                    pc = 12;
                                    v7i = ((ExpDescValue) v6o).indexTableKind;
                                    v7o = null;
                                    pc = 13;
                                    v8i = ((ExpDesc) v12o).kind;
                                    v8o = null;
                                    M22: {
                                        if ((v7i != v8i || v7o != v8o)) {
                                            break M22;
                                        } else {
                                            pc = 15;
                                            v7i = ((ExpDescValue) v6o).indexTable;
                                            v7o = null;
                                            pc = 16;
                                            v9o = ((ExpDesc) v12o).value;
                                            pc = 17;
                                            v9i = ((ExpDescValue) v9o).info;
                                            v9o = null;
                                            if ((v7i != v9i || v7o != v9o)) {
                                                break M22;
                                            } else {
                                                pc = 19;
                                                ((ExpDescValue) v6o).indexTableKind = (short) v4i;
                                                pc = 20;
                                                ((ExpDescValue) v6o).indexTable = (short) v1i;
                                                v3i = 1;
                                                v3o = null;
                                                break M22;
                                            }
                                        }
                                    }
                                    if ((v8i != v4i || v8o != v4o)) {
                                        break M29;
                                    } else {
                                        pc = 23;
                                        v4i = ((ExpDescValue) v6o).indexKey;
                                        v4o = null;
                                        pc = 24;
                                        v7o = ((ExpDesc) v12o).value;
                                        pc = 25;
                                        v7i = ((ExpDescValue) v7o).info;
                                        v7o = null;
                                        if ((v4i != v7i || v4o != v7o)) {
                                            break M29;
                                        } else {
                                            pc = 27;
                                            ((ExpDescValue) v6o).indexKey = (short) v1i;
                                            v3i = 1;
                                            v3o = null;
                                            break M29;
                                        }
                                    }
                                }
                            }
                            pc = 29;
                            v11o = ((LhsAssign) v11o).prev;
                            v11i = 0;
                            continue L4;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_Y_handler(pc, e);
                if (h < 0) {
                    xm_Y_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Y_ctypes = {
    };
    private static final int[] xm_Y_handlers = {
        
    };
    private static int xm_Y_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Y_handlers.length; i += 4) {
            if (pc < xm_Y_handlers[i] || pc >= xm_Y_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Y_handlers[i + 3];
            if (ti < 0 || xm_Y_ctypes[ti].isInstance(obj)) {
                return xm_Y_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmY0() {
        xm_Y0State st = new xm_Y0State();
        st.v2o = this;
        xm_Y0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Y0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Y0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_Y0_run(xm_Y0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).luaString33;
                    pc = 1;
                    v0i = ((LexToken) v0o).kind;
                    v0o = null;
                    v1i = 289;
                    v1o = null;
                    M7: {
                        if ((v0i != v1i || v0o != v1o)) {
                            v0i = 0;
                            break M7;
                        } else {
                            v0i = 1;
                            break M7;
                        }
                    }
                    pc = 7;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 8;
                    v0o = ((LuaStringHelper2) v2o).luaString33;
                    pc = 9;
                    v1o = ((LexToken) v0o).semInfo;
                    pc = 10;
                    tmpI = ((LuaStringHelper2) v2o).getXmV02((SemInfo) v1o);
                    v1i = tmpI;
                    pc = 12;
                    ((LexToken) v0o).kind = v1i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_Y0_handler(pc, e);
                if (h < 0) {
                    xm_Y0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Y0_ctypes = {
    };
    private static final int[] xm_Y0_handlers = {
        
    };
    private static int xm_Y0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Y0_handlers.length; i += 4) {
            if (pc < xm_Y0_handlers[i] || pc >= xm_Y0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Y0_handlers[i + 3];
            if (ti < 0 || xm_Y0_ctypes[ti].isInstance(obj)) {
                return xm_Y0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmZRun2(int v3i, int v4i, int v5i) {
        xm_ZState st = new xm_ZState();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        st.v5i = v5i;
        xm_Z_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Z_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_ZState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        int v5i;
        Object v5o;
    }

    private static void xm_Z_run(xm_ZState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaStringHelper2) v2o).isXmL1(v3i)) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M32: {
                        if (v0i != 0 || v0o != null) {
                            break M32;
                        } else {
                            pc = 3;
                            v0i = ((LuaStringHelper2) v2o).intValue7;
                            v0o = null;
                            if ((v5i != v0i || v5o != v0o)) {
                                pc = 7;
                                v0o = ((LuaStringHelper2) v2o).globalsHelperLuaString;
                                pc = 9;
                                v1o = new StringBuilder();
                                pc = 10;
                                tmpO = ((LuaStringHelper2) v2o).getXmM12(v3i);
                                v3o = tmpO;
                                pc = 12;
                                tmpO = LuaStringHelper2.getXmNRun((String) v3o);
                                v3o = tmpO;
                                pc = 14;
                                tmpO = ((StringBuilder) v1o).append((String) v3o);
                                v3o = " expected (to close ";
                                pc = 16;
                                tmpO = ((StringBuilder) v1o).append((String) v3o);
                                pc = 17;
                                tmpO = ((LuaStringHelper2) v2o).getXmM12(v4i);
                                v3o = tmpO;
                                pc = 19;
                                tmpO = LuaStringHelper2.getXmNRun((String) v3o);
                                v3o = tmpO;
                                pc = 21;
                                tmpO = ((StringBuilder) v1o).append((String) v3o);
                                v3o = " at line ";
                                pc = 23;
                                tmpO = ((StringBuilder) v1o).append((String) v3o);
                                pc = 24;
                                tmpO = ((StringBuilder) v1o).append(v5i);
                                v3i = 41;
                                pc = 26;
                                tmpO = ((StringBuilder) v1o).append((char) v3i);
                                pc = 27;
                                tmpO = ((StringBuilder) v1o).toString();
                                v3o = tmpO;
                                pc = 29;
                                tmpO = ((CompileState) v0o).formatMessage((String) v3o);
                                v3o = tmpO;
                                pc = 31;
                                ((LuaStringHelper2) v2o).handleXmJ12((String) v3o);
                                break M32;
                            } else {
                                pc = 5;
                                ((LuaStringHelper2) v2o).handleXmL02(v3i);
                                break M32;
                            }
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_Z_handler(pc, e);
                if (h < 0) {
                    xm_Z_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Z_ctypes = {
    };
    private static final int[] xm_Z_handlers = {
        
    };
    private static int xm_Z_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Z_handlers.length; i += 4) {
            if (pc < xm_Z_handlers[i] || pc >= xm_Z_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Z_handlers[i + 3];
            if (ti < 0 || xm_Z_ctypes[ti].isInstance(obj)) {
                return xm_Z_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmA0(String v2o) {
        xm_a0StateLc st = new xm_a0StateLc();
        st.v1o = this;
        st.v2o = v2o;
        return xm_a0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_a0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_a0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static boolean xm_a0_run(xm_a0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v1o).intValue6;
                    pc = 1;
                    tmpI = ((String) v2o).indexOf(v0i);
                    v2i = tmpI;
                    if (v2i >= 0) {
                        pc = 6;
                        ((LuaStringHelper2) v1o).runXmW1();
                        v2i = 1;
                        resultI = v2i;
                        return resultI != 0;
                    } else {
                        v2i = 0;
                        resultI = v2i;
                        return resultI != 0;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_a0_handler(pc, e);
                if (h < 0) {
                    xm_a0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_a0_ctypes = {
    };
    private static final int[] xm_a0_handlers = {
        
    };
    private static int xm_a0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_a0_handlers.length; i += 4) {
            if (pc < xm_a0_handlers[i] || pc >= xm_a0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_a0_handlers[i + 3];
            if (ti < 0 || xm_a0_ctypes[ti].isInstance(obj)) {
                return xm_a0_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmA1(LuaValueHelper2 v3o) {
        xm_a1StateLc st = new xm_a1StateLc();
        st.v2o = this;
        st.v3o = v3o;
        xm_a1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_a1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_a1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_a1_run(xm_a1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new BlockCount();
                    pc = 2;
                    ((LuaStringHelper2) v2o).handleXmI1((LuaValueHelper2) v3o, (BlockCount) v0o);
                    pc = 3;
                    v3o = ((LuaStringHelper2) v2o).luaValueHelper22;
                    pc = 4;
                    v3o = ((LuaValueHelper2) v3o).luaStringHelper4;
                    v0i = 1;
                    pc = 6;
                    ((LuaStringHelper4) v3o).intValue13 = v0i;
                    pc = 8;
                    v3o = new ExpDesc();
                    v0i = 7;
                    v1i = 0;
                    pc = 11;
                    ((ExpDesc) v3o).init(v0i, v1i);
                    pc = 12;
                    v0o = ((LuaStringHelper2) v2o).luaValueHelper22;
                    pc = 13;
                    v1o = ((LuaStringHelper2) v2o).luaString3;
                    pc = 14;
                    tmpI = ((LuaValueHelper2) v0o).getXmO0((LuaString) v1o, (ExpDesc) v3o);
                    pc = 15;
                    ((LuaStringHelper2) v2o).runXmG1();
                    pc = 16;
                    ((LuaStringHelper2) v2o).runXmF1();
                    v3i = 289;
                    pc = 18;
                    ((LuaStringHelper2) v2o).handleXmWRun2(v3i);
                    pc = 19;
                    ((LuaStringHelper2) v2o).runXmD0();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_a1_handler(pc, e);
                if (h < 0) {
                    xm_a1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_a1_ctypes = {
    };
    private static final int[] xm_a1_handlers = {
        
    };
    private static int xm_a1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_a1_handlers.length; i += 4) {
            if (pc < xm_a1_handlers[i] || pc >= xm_a1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_a1_handlers[i + 3];
            if (ti < 0 || xm_a1_ctypes[ti].isInstance(obj)) {
                return xm_a1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmB03(ExpDesc v2o) {
        xm_b0StateLc st = new xm_b0StateLc();
        st.v1o = this;
        st.v2o = v2o;
        xm_b0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_b0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_b0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        Object v2o;
    }

    private static void xm_b0_run(xm_b0StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaStringHelper2) v1o).getXmG1();
                    v0o = tmpO;
                    pc = 2;
                    ((LuaStringHelper2) v1o).handleXmG02((ExpDesc) v2o, (LuaString) v0o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_b0_handler(pc, e);
                if (h < 0) {
                    xm_b0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_b0_ctypes = {
    };
    private static final int[] xm_b0_handlers = {
        
    };
    private static int xm_b0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_b0_handlers.length; i += 4) {
            if (pc < xm_b0_handlers[i] || pc >= xm_b0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_b0_handlers[i + 3];
            if (ti < 0 || xm_b0_ctypes[ti].isInstance(obj)) {
                return xm_b0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmB1(LuaString luaString) {
        xm_b1StateLc st = new xm_b1StateLc();
        st.v5o = this;
        st.v6o = luaString;
        xm_b1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_b1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_b1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_b1_run(xm_b1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaStringHelper2) v5o).getXmS1((LuaString) v6o);
                    v6i = tmpI;
                    pc = 2;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 3;
                    v1o = ((LuaStringHelper2) v5o).luaStringXmTo;
                    pc = 4;
                    v1i = ((DynData) v1o).activeVarCount;
                    v2i = 1;
                    v1i = v1i + v2i;
                    v3i = 200;
                    v4o = "local variables";
                    pc = 9;
                    ((LuaValueHelper2) v0o).handleXmORun(v1i, v3i, (String) v4o);
                    pc = 10;
                    v0o = ((LuaStringHelper2) v5o).luaStringXmTo;
                    pc = 11;
                    v1o = ((DynData) v0o).activeVars;
                    v1i = 0;
                    M24: {
                        M17: {
                            if ((v1o == null && v1i == 0)) {
                                break M17;
                            } else {
                                pc = 13;
                                v3i = ((DynData) v0o).activeVarCount;
                                v3i = v3i + v2i;
                                pc = 15;
                                v4i = Array.getLength(v1o);
                                if (v3i <= v4i) {
                                    break M24;
                                } else {
                                    break M17;
                                }
                            }
                        }
                        pc = 17;
                        v3i = ((DynData) v0o).activeVarCount;
                        v3i = v3i * 2;
                        pc = 19;
                        tmpI = Math.max(v2i, v3i);
                        v2i = tmpI;
                        pc = 21;
                        tmpO = CompilerConstants.realloc((VarDesc[]) v1o, v2i);
                        v1o = tmpO;
                        pc = 23;
                        ((DynData) v0o).activeVars = (VarDesc[]) v1o;
                        break M24;
                    }
                    pc = 24;
                    v0o = ((LuaStringHelper2) v5o).luaStringXmTo;
                    pc = 25;
                    v1o = ((DynData) v0o).activeVars;
                    pc = 26;
                    v2i = ((DynData) v0o).activeVarCount;
                    v3i = v2i + 1;
                    pc = 28;
                    ((DynData) v0o).activeVarCount = v3i;
                    pc = 30;
                    v0o = new VarDesc(v6i);
                    pc = 31;
                    ((Object[]) v1o)[v2i] = v0o;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_b1_handler(pc, e);
                if (h < 0) {
                    xm_b1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_b1_ctypes = {
    };
    private static final int[] xm_b1_handlers = {
        
    };
    private static int xm_b1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_b1_handlers.length; i += 4) {
            if (pc < xm_b1_handlers[i] || pc >= xm_b1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_b1_handlers[i + 3];
            if (ti < 0 || xm_b1_ctypes[ti].isInstance(obj)) {
                return xm_b1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmC02(int v1i) {
        xm_c0StateLc st = new xm_c0StateLc();
        st.v0o = this;
        st.v1i = v1i;
        xm_c0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_c0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_c0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
    }

    private static void xm_c0_run(xm_c0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v0o).handleXmWRun2(v1i);
                    pc = 1;
                    ((LuaStringHelper2) v0o).runXmG1();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_c0_handler(pc, e);
                if (h < 0) {
                    xm_c0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_c0_ctypes = {
    };
    private static final int[] xm_c0_handlers = {
        
    };
    private static int xm_c0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_c0_handlers.length; i += 4) {
            if (pc < xm_c0_handlers[i] || pc >= xm_c0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_c0_handlers[i + 3];
            if (ti < 0 || xm_c0_ctypes[ti].isInstance(obj)) {
                return xm_c0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmC1(String v1o) {
        xm_c1StateLc st = new xm_c1StateLc();
        st.v0o = this;
        st.v1o = v1o;
        xm_c1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_c1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_c1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static void xm_c1_run(xm_c1StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaStringHelper2) v0o).getXmE1((String) v1o);
                    v1o = tmpO;
                    pc = 2;
                    ((LuaStringHelper2) v0o).handleXmB1((LuaString) v1o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_c1_handler(pc, e);
                if (h < 0) {
                    xm_c1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_c1_ctypes = {
    };
    private static final int[] xm_c1_handlers = {
        
    };
    private static int xm_c1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_c1_handlers.length; i += 4) {
            if (pc < xm_c1_handlers[i] || pc >= xm_c1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_c1_handlers[i + 3];
            if (ti < 0 || xm_c1_ctypes[ti].isInstance(obj)) {
                return xm_c1_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmD0() {
        xm_d0StateLc st = new xm_d0StateLc();
        st.v5o = this;
        xm_d0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_d0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static void xm_d0_run(xm_d0StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 1;
                    v1o = ((LuaValueHelper2) v0o).luaStringHelper4;
                    v2i = 0;
                    pc = 3;
                    ((LuaValueHelper2) v0o).handleXmC1(v2i, v2i);
                    pc = 4;
                    ((LuaValueHelper2) v0o).runXmK0();
                    pc = 5;
                    v3o = ((LuaStringHelper4) v1o).intArray;
                    pc = 6;
                    v4i = ((LuaValueHelper2) v0o).intValue;
                    pc = 7;
                    tmpO = CompilerConstants.realloc((int[]) v3o, v4i);
                    v3o = tmpO;
                    pc = 9;
                    ((LuaStringHelper4) v1o).intArray = (int[]) v3o;
                    pc = 10;
                    v3o = ((LuaStringHelper4) v1o).intArray2;
                    pc = 11;
                    v4i = ((LuaValueHelper2) v0o).intValue;
                    pc = 12;
                    tmpO = CompilerConstants.realloc((int[]) v3o, v4i);
                    v3o = tmpO;
                    pc = 14;
                    ((LuaStringHelper4) v1o).intArray2 = (int[]) v3o;
                    pc = 15;
                    v3o = ((LuaStringHelper4) v1o).luaValueArray;
                    pc = 16;
                    v4i = ((LuaValueHelper2) v0o).intValue3;
                    pc = 17;
                    tmpO = CompilerConstants.realloc((LuaValue[]) v3o, v4i);
                    v3o = tmpO;
                    pc = 19;
                    ((LuaStringHelper4) v1o).luaValueArray = (LuaValue[]) v3o;
                    pc = 20;
                    v3o = ((LuaStringHelper4) v1o).luaStringHelper4Array;
                    pc = 21;
                    v4i = ((LuaValueHelper2) v0o).intValue4;
                    pc = 22;
                    tmpO = CompilerConstants.realloc((LuaStringHelper4[]) v3o, v4i);
                    v3o = tmpO;
                    pc = 24;
                    ((LuaStringHelper4) v1o).luaStringHelper4Array = (LuaStringHelper4[]) v3o;
                    pc = 25;
                    v3o = ((LuaStringHelper4) v1o).luaStringHelperArray;
                    pc = 26;
                    v4i = ((LuaValueHelper2) v0o).shortValue;
                    pc = 27;
                    tmpO = CompilerConstants.realloc((LocalVariableInfo[]) v3o, v4i);
                    v3o = tmpO;
                    pc = 29;
                    ((LuaStringHelper4) v1o).luaStringHelperArray = (LocalVariableInfo[]) v3o;
                    pc = 30;
                    v3o = ((LuaStringHelper4) v1o).luaStringHelper2Array;
                    pc = 31;
                    v4i = ((LuaValueHelper2) v0o).shortValue3;
                    pc = 32;
                    tmpO = CompilerConstants.realloc((UpvalueDescriptor[]) v3o, v4i);
                    v3o = tmpO;
                    pc = 34;
                    ((LuaStringHelper4) v1o).luaStringHelper2Array = (UpvalueDescriptor[]) v3o;
                    pc = 35;
                    v1o = ((LuaValueHelper2) v0o).luaValueXmTo;
                    v1i = 0;
                    M38: {
                        if ((v1o != null || v1i != 0)) {
                            break M38;
                        } else {
                            v2i = 1;
                            break M38;
                        }
                    }
                    pc = 38;
                    CompilerConstants.compilerAssert((v2i != 0));
                    pc = 39;
                    v0o = ((LuaValueHelper2) v0o).luaValueHelper2;
                    pc = 40;
                    ((LuaStringHelper2) v5o).luaValueHelper22 = (LuaValueHelper2) v0o;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_d0_handler(pc, e);
                if (h < 0) {
                    xm_d0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_d0_ctypes = {
    };
    private static final int[] xm_d0_handlers = {
        
    };
    private static int xm_d0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_d0_handlers.length; i += 4) {
            if (pc < xm_d0_handlers[i] || pc >= xm_d0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_d0_handlers[i + 3];
            if (ti < 0 || xm_d0_ctypes[ti].isInstance(obj)) {
                return xm_d0_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmD1(LabelDesc[] v3o, int v4i, LuaString luaString, int v6i, int v7i) {
        xm_d1StateLc st = new xm_d1StateLc();
        st.v2o = this;
        st.v3o = v3o;
        st.v4i = v4i;
        st.v5o = luaString;
        st.v6i = v6i;
        st.v7i = v7i;
        return xm_d1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_d1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
        int v4i;
        Object v5o;
        int v6i;
        int v7i;
    }

    private static int xm_d1_run(xm_d1StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v1o = ((LuaStringHelper2) v2o).luaValueHelper22;
                    pc = 2;
                    v1i = ((LuaValueHelper2) v1o).shortValue2;
                    pc = 3;
                    v0o = new LabelDesc((LuaString) v5o, v7i, v6i, (short) v1i);
                    pc = 4;
                    ((Object[]) v3o)[v4i] = v0o;
                    resultI = v4i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_d1_handler(pc, e);
                if (h < 0) {
                    xm_d1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_d1_ctypes = {
    };
    private static final int[] xm_d1_handlers = {
        
    };
    private static int xm_d1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_d1_handlers.length; i += 4) {
            if (pc < xm_d1_handlers[i] || pc >= xm_d1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_d1_handlers[i + 3];
            if (ti < 0 || xm_d1_ctypes[ti].isInstance(obj)) {
                return xm_d1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmE02(int v8i, LabelDesc v9o) {
        xm_e0StateLc st = new xm_e0StateLc();
        st.v7o = this;
        st.v8i = v8i;
        st.v9o = v9o;
        xm_e0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_e0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
    }

    private static void xm_e0_run(xm_e0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v7o).luaValueHelper22;
                    pc = 1;
                    v1o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 2;
                    v1o = ((DynData) v1o).pendingGotos;
                    pc = 3;
                    v2o = ((Object[]) v1o)[v8i];
                    pc = 4;
                    v3o = ((LabelDesc) v2o).luaString2;
                    pc = 5;
                    v4o = ((LabelDesc) v9o).luaString2;
                    pc = 6;
                    tmpI = (((LuaString) v3o).isXmP0((LuaValue) v4o)) ? 1 : 0;
                    v3i = tmpI;
                    pc = 8;
                    CompilerConstants.compilerAssert((v3i != 0));
                    pc = 9;
                    v3i = ((LabelDesc) v2o).shortValue;
                    pc = 10;
                    v4i = ((LabelDesc) v9o).shortValue;
                    M38: {
                        if (v3i >= v4i) {
                            break M38;
                        } else {
                            pc = 12;
                            tmpO = ((LuaValueHelper2) v0o).getXmA0(v3i);
                            v3o = tmpO;
                            pc = 14;
                            v3o = ((LocalVariableInfo) v3o).varName;
                            pc = 15;
                            v4o = ((LuaStringHelper2) v7o).globalsHelperLuaString;
                            pc = 17;
                            v5o = new StringBuilder();
                            v6o = "<goto ";
                            pc = 19;
                            tmpO = ((StringBuilder) v5o).append((String) v6o);
                            pc = 20;
                            v6o = ((LabelDesc) v2o).luaString2;
                            pc = 21;
                            tmpO = ((StringBuilder) v5o).append(v6o);
                            v6o = "> at line ";
                            pc = 23;
                            tmpO = ((StringBuilder) v5o).append((String) v6o);
                            pc = 24;
                            v6i = ((LabelDesc) v2o).intValue2;
                            pc = 25;
                            tmpO = ((StringBuilder) v5o).append(v6i);
                            v6o = " jumps into the scope of local '";
                            pc = 27;
                            tmpO = ((StringBuilder) v5o).append((String) v6o);
                            pc = 28;
                            tmpO = ((LuaString) v3o).getIndexOf4();
                            v3o = tmpO;
                            pc = 30;
                            tmpO = ((StringBuilder) v5o).append((String) v3o);
                            v3i = 39;
                            pc = 32;
                            tmpO = ((StringBuilder) v5o).append((char) v3i);
                            pc = 33;
                            tmpO = ((StringBuilder) v5o).toString();
                            v3o = tmpO;
                            pc = 35;
                            tmpO = ((CompileState) v4o).formatMessage((String) v3o);
                            v3o = tmpO;
                            pc = 37;
                            ((LuaStringHelper2) v7o).handleXmX1((String) v3o);
                            break M38;
                        }
                    }
                    pc = 38;
                    v2i = ((LabelDesc) v2o).intValue;
                    pc = 39;
                    v9i = ((LabelDesc) v9o).intValue;
                    pc = 40;
                    ((LuaValueHelper2) v0o).handleXmT0(v2i, v9i);
                    v9i = v8i + 1;
                    pc = 42;
                    v0o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 43;
                    v0i = ((DynData) v0o).pendingGotoCount;
                    v0i = v0i - v8i;
                    v0i = v0i + 0xffffffff;
                    pc = 46;
                    System.arraycopy(v1o, v9i, v1o, v8i, v0i);
                    pc = 47;
                    v8o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 48;
                    v9i = ((DynData) v8o).pendingGotoCount;
                    v9i = v9i + 0xffffffff;
                    pc = 50;
                    ((DynData) v8o).pendingGotoCount = v9i;
                    v8o = null;
                    pc = 52;
                    ((Object[]) v1o)[v9i] = v8o;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_e0_handler(pc, e);
                if (h < 0) {
                    xm_e0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_e0_ctypes = {
    };
    private static final int[] xm_e0_handlers = {
        
    };
    private static int xm_e0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_e0_handlers.length; i += 4) {
            if (pc < xm_e0_handlers[i] || pc >= xm_e0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_e0_handlers[i + 3];
            if (ti < 0 || xm_e0_ctypes[ti].isInstance(obj)) {
                return xm_e0_handlers[i + 2];
            }
        }
        return -1;
    }

    LuaString getXmE1(String v2o) {
        xm_e1StateLc st = new xm_e1StateLc();
        st.v1o = this;
        st.v2o = v2o;
        return xm_e1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_e1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static LuaString xm_e1_run(xm_e1StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v1o).globalsHelperLuaString;
                    pc = 1;
                    tmpO = ((CompileState) v0o).internString((String) v2o);
                    v2o = tmpO;
                    resultO = v2o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_e1_handler(pc, e);
                if (h < 0) {
                    xm_e1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_e1_ctypes = {
    };
    private static final int[] xm_e1_handlers = {
        
    };
    private static int xm_e1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_e1_handlers.length; i += 4) {
            if (pc < xm_e1_handlers[i] || pc >= xm_e1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_e1_handlers[i + 3];
            if (ti < 0 || xm_e1_ctypes[ti].isInstance(obj)) {
                return xm_e1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmF03(ExpDesc v5o) {
        xm_f0StateLc st = new xm_f0StateLc();
        st.v4o = this;
        st.v5o = v5o;
        xm_f0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_f0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        Object v5o;
    }

    private static void xm_f0_run(xm_f0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v4o).luaValueHelper22;
                    pc = 1;
                    v0o = ((LuaValueHelper2) v0o).luaValueHelper2;
                    pc = 2;
                    v1i = ((LuaValueHelper2) v0o).intValue4;
                    v1i = v1i + 0xffffffff;
                    v2i = 37;
                    v3i = 0;
                    pc = 6;
                    tmpI = ((LuaValueHelper2) v0o).codeABx(v2i, v3i, v1i);
                    v1i = tmpI;
                    v2i = 11;
                    pc = 9;
                    ((ExpDesc) v5o).init(v2i, v1i);
                    pc = 10;
                    ((LuaValueHelper2) v0o).handleXmO0((ExpDesc) v5o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_f0_handler(pc, e);
                if (h < 0) {
                    xm_f0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_f0_ctypes = {
    };
    private static final int[] xm_f0_handlers = {
        
    };
    private static int xm_f0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_f0_handlers.length; i += 4) {
            if (pc < xm_f0_handlers[i] || pc >= xm_f0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_f0_handlers[i + 3];
            if (ti < 0 || xm_f0_ctypes[ti].isInstance(obj)) {
                return xm_f0_handlers[i + 2];
            }
        }
        return -1;
    }

    LuaString getXmF1(char[] v3o, int v4i, int v5i) {
        xm_f1StateLc st = new xm_f1StateLc();
        st.v2o = this;
        st.v3o = v3o;
        st.v4i = v4i;
        st.v5i = v5i;
        return xm_f1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_f1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        int v5i;
    }

    private static LuaString xm_f1_run(xm_f1StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).globalsHelperLuaString;
                    pc = 2;
                    v1o = new String((char[]) v3o, v4i, v5i);
                    pc = 3;
                    tmpO = ((CompileState) v0o).internString((String) v1o);
                    v3o = tmpO;
                    resultO = v3o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_f1_handler(pc, e);
                if (h < 0) {
                    xm_f1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_f1_ctypes = {
    };
    private static final int[] xm_f1_handlers = {
        
    };
    private static int xm_f1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_f1_handlers.length; i += 4) {
            if (pc < xm_f1_handlers[i] || pc >= xm_f1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_f1_handlers[i + 3];
            if (ti < 0 || xm_f1_ctypes[ti].isInstance(obj)) {
                return xm_f1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmG02(ExpDesc v2o, LuaString luaString) {
        xm_g0StateLc st = new xm_g0StateLc();
        st.v1o = this;
        st.v2o = v2o;
        st.v3o = luaString;
        xm_g0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_g0_run(xm_g0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v1o).luaValueHelper22;
                    pc = 1;
                    tmpI = ((LuaValueHelper2) v0o).getXmM1((LuaString) v3o);
                    v3i = tmpI;
                    v0i = 4;
                    pc = 4;
                    ((ExpDesc) v2o).init(v0i, v3i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_g0_handler(pc, e);
                if (h < 0) {
                    xm_g0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_g0_ctypes = {
    };
    private static final int[] xm_g0_handlers = {
        
    };
    private static int xm_g0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_g0_handlers.length; i += 4) {
            if (pc < xm_g0_handlers[i] || pc >= xm_g0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_g0_handlers[i + 3];
            if (ti < 0 || xm_g0_ctypes[ti].isInstance(obj)) {
                return xm_g0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmG1() {
        xm_g1StateLc st = new xm_g1StateLc();
        st.v3o = this;
        xm_g1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static void xm_g1_run(xm_g1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v3o).intValue7;
                    pc = 1;
                    ((LuaStringHelper2) v3o).intValue8 = v0i;
                    pc = 2;
                    v0o = ((LuaStringHelper2) v3o).luaString33;
                    pc = 3;
                    v1i = ((LexToken) v0o).kind;
                    v1o = null;
                    v2i = 289;
                    v2o = null;
                    M16: {
                        if ((v1i == v2i && v1o == v2o)) {
                            pc = 11;
                            v0o = ((LuaStringHelper2) v3o).luaString32;
                            pc = 12;
                            v1o = ((LexToken) v0o).semInfo;
                            pc = 13;
                            tmpI = ((LuaStringHelper2) v3o).getXmV02((SemInfo) v1o);
                            v1i = tmpI;
                            pc = 15;
                            ((LexToken) v0o).kind = v1i;
                            break M16;
                        } else {
                            pc = 6;
                            v1o = ((LuaStringHelper2) v3o).luaString32;
                            pc = 7;
                            ((LexToken) v1o).handleXmARun((LexToken) v0o);
                            pc = 8;
                            v0o = ((LuaStringHelper2) v3o).luaString33;
                            pc = 9;
                            ((LexToken) v0o).kind = v2i;
                            break M16;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_g1_handler(pc, e);
                if (h < 0) {
                    xm_g1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_g1_ctypes = {
    };
    private static final int[] xm_g1_handlers = {
        
    };
    private static int xm_g1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_g1_handlers.length; i += 4) {
            if (pc < xm_g1_handlers[i] || pc >= xm_g1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_g1_handlers[i + 3];
            if (ti < 0 || xm_g1_ctypes[ti].isInstance(obj)) {
                return xm_g1_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmH02() {
        xm_h0StateLc st = new xm_h0StateLc();
        st.v3o = this;
        return xm_h0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_h0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static int xm_h0_run(xm_h0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    pc = 2;
                    ((LuaStringHelper2) v3o).handleXmR0((ExpDesc) v0o);
                    pc = 3;
                    v1i = ((ExpDesc) v0o).kind;
                    v1o = null;
                    v2i = 1;
                    v2o = null;
                    M8: {
                        if ((v1i != v2i || v1o != v2o)) {
                            break M8;
                        } else {
                            v1i = 3;
                            pc = 7;
                            ((ExpDesc) v0o).kind = v1i;
                            break M8;
                        }
                    }
                    pc = 8;
                    v1o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 9;
                    ((LuaValueHelper2) v1o).handleXmC0((ExpDesc) v0o);
                    pc = 10;
                    v0o = ((ExpDesc) v0o).falseJumps;
                    pc = 11;
                    v0i = ((IntPtr) v0o).intValue;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_h0_handler(pc, e);
                if (h < 0) {
                    xm_h0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_h0_ctypes = {
    };
    private static final int[] xm_h0_handlers = {
        
    };
    private static int xm_h0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_h0_handlers.length; i += 4) {
            if (pc < xm_h0_handlers[i] || pc >= xm_h0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_h0_handlers[i + 3];
            if (ti < 0 || xm_h0_ctypes[ti].isInstance(obj)) {
                return xm_h0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmH1() {
        xm_h1StateLc st = new xm_h1StateLc();
        st.v1o = this;
        xm_h1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_h1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static void xm_h1_run(xm_h1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            M9: {
                switch (pc) {
                    case 5: {
                        v0o = throwable;
                        pc = 6;
                        ((Throwable) v0o).printStackTrace();
                        v0i = 0xffffffff;
                        pc = 8;
                        ((LuaStringHelper2) v1o).intValue6 = v0i;
                        break M9;
                    }
                    default: {
                        pc = 0;
                        v0o = ((LuaStringHelper2) v1o).inputStream2;
                        pc = 1;
                        tmpI = ((InputStream) v0o).read();
                        v0i = tmpI;
                        pc = 3;
                        ((LuaStringHelper2) v1o).intValue6 = v0i;
                        break M9;
                    }
                }
            }
            return;
            } catch (Throwable e) {
                int h = xm_h1_handler(pc, e);
                if (h < 0) {
                    xm_h1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_h1_ctypes = {
        IOException.class
    };
    private static final int[] xm_h1_handlers = {
        0, 4, 5, 0
    };
    private static int xm_h1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_h1_handlers.length; i += 4) {
            if (pc < xm_h1_handlers[i] || pc >= xm_h1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_h1_handlers[i + 3];
            if (ti < 0 || xm_h1_ctypes[ti].isInstance(obj)) {
                return xm_h1_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    void handleXmI03(ExpDesc v9o) {
        xm_i0StateLc st = new xm_i0StateLc();
        st.v8o = this;
        st.v9o = v9o;
        xm_i0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_i0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        Object v8o;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
    }

    private static void xm_i0_run(xm_i0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v8o).luaValueHelper22;
                    pc = 1;
                    v1i = ((LuaStringHelper2) v8o).intValue7;
                    v2i = 11;
                    v3i = 0;
                    pc = 4;
                    tmpI = ((LuaValueHelper2) v0o).codeABC(v2i, v3i, v3i, v3i);
                    v4i = tmpI;
                    pc = 7;
                    v5o = new ConsControl();
                    pc = 8;
                    ((ConsControl) v5o).pendingStore = v3i;
                    pc = 9;
                    ((ConsControl) v5o).hashCount = v3i;
                    pc = 10;
                    ((ConsControl) v5o).arrayCount = v3i;
                    pc = 11;
                    ((ConsControl) v5o).table = (ExpDesc) v9o;
                    pc = 12;
                    ((ExpDesc) v9o).init(v2i, v4i);
                    pc = 13;
                    v2o = ((ConsControl) v5o).lastItem;
                    pc = 14;
                    ((ExpDesc) v2o).init(v3i, v3i);
                    pc = 15;
                    ((LuaValueHelper2) v0o).handleXmO0((ExpDesc) v9o);
                    v9i = 123;
                    pc = 17;
                    ((LuaStringHelper2) v8o).handleXmC02(v9i);
                    L18: while (true) {
                        pc = 18;
                        v2o = ((ConsControl) v5o).lastItem;
                        pc = 19;
                        v2i = ((ExpDesc) v2o).kind;
                        v2o = null;
                        M27: {
                            M26: {
                                if (v2i == 0 && v2o == null) {
                                    break M26;
                                } else {
                                    pc = 21;
                                    v2i = ((ConsControl) v5o).pendingStore;
                                    if (v2i <= 0) {
                                        v2i = 0;
                                        break M27;
                                    } else {
                                        break M26;
                                    }
                                }
                            }
                            v2i = 1;
                            break M27;
                        }
                        pc = 27;
                        CompilerConstants.compilerAssert((v2i != 0));
                        pc = 28;
                        v2o = ((LuaStringHelper2) v8o).luaString32;
                        pc = 29;
                        v2i = ((LexToken) v2o).kind;
                        v2o = null;
                        v6i = 125;
                        v6o = null;
                        M57: {
                            if ((v2i != v6i || v2o != v6o)) {
                                pc = 33;
                                ((LuaValueHelper2) v0o).handleXmRRun((ConsControl) v5o);
                                pc = 34;
                                v2o = ((LuaStringHelper2) v8o).luaString32;
                                pc = 35;
                                v2i = ((LexToken) v2o).kind;
                                v2o = null;
                                v7i = 91;
                                v7o = null;
                                M49: {
                                    M48: {
                                        if ((v2i == v7i && v2o == v7o)) {
                                            break M48;
                                        } else {
                                            v7i = 292;
                                            v7o = null;
                                            M40: {
                                                if ((v2i == v7i && v2o == v7o)) {
                                                    pc = 42;
                                                    ((LuaStringHelper2) v8o).runXmY0();
                                                    pc = 43;
                                                    v2o = ((LuaStringHelper2) v8o).luaString33;
                                                    pc = 44;
                                                    v2i = ((LexToken) v2o).kind;
                                                    v2o = null;
                                                    v7i = 61;
                                                    v7o = null;
                                                    if ((v2i == v7i && v2o == v7o)) {
                                                        break M48;
                                                    } else {
                                                        break M40;
                                                    }
                                                } else {
                                                    break M40;
                                                }
                                            }
                                            pc = 40;
                                            ((LuaStringHelper2) v8o).handleXmU0((ConsControl) v5o);
                                            break M49;
                                        }
                                    }
                                    pc = 48;
                                    ((LuaStringHelper2) v8o).handleXmR1((ConsControl) v5o);
                                    break M49;
                                }
                                v2i = 44;
                                pc = 50;
                                tmpI = (((LuaStringHelper2) v8o).isXmL1(v2i)) ? 1 : 0;
                                v2i = tmpI;
                                v2o = null;
                                if (v2i != 0 || v2o != null) {
                                    continue L18;
                                } else {
                                    v2i = 59;
                                    pc = 54;
                                    tmpI = (((LuaStringHelper2) v8o).isXmL1(v2i)) ? 1 : 0;
                                    v2i = tmpI;
                                    v2o = null;
                                    if (v2i != 0 || v2o != null) {
                                        continue L18;
                                    } else {
                                        break M57;
                                    }
                                }
                            } else {
                                break M57;
                            }
                        }
                        pc = 57;
                        ((LuaStringHelper2) v8o).handleXmZRun2(v6i, v9i, v1i);
                        pc = 58;
                        ((LuaValueHelper2) v0o).handleXmJ0((ConsControl) v5o);
                        pc = 60;
                        v0o = ((LuaValueHelper2) v0o).luaStringHelper4;
                        pc = 61;
                        v0o = ((LuaStringHelper4) v0o).intArray;
                        pc = 62;
                        v9o = new InstructionPtr((int[]) v0o, v4i);
                        pc = 63;
                        v0i = ((ConsControl) v5o).arrayCount;
                        pc = 64;
                        tmpI = LuaStringHelper2.getXmZ02(v0i);
                        v0i = tmpI;
                        pc = 66;
                        CompilerConstants.setArgB((InstructionPtr) v9o, v0i);
                        pc = 67;
                        v0i = ((ConsControl) v5o).hashCount;
                        pc = 68;
                        tmpI = LuaStringHelper2.getXmZ02(v0i);
                        v0i = tmpI;
                        pc = 70;
                        CompilerConstants.setArgC((InstructionPtr) v9o, v0i);
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_i0_handler(pc, e);
                if (h < 0) {
                    xm_i0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_i0_ctypes = {
    };
    private static final int[] xm_i0_handlers = {
        
    };
    private static int xm_i0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_i0_handlers.length; i += 4) {
            if (pc < xm_i0_handlers[i] || pc >= xm_i0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_i0_handlers[i + 3];
            if (ti < 0 || xm_i0_ctypes[ti].isInstance(obj)) {
                return xm_i0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmI1(LuaValueHelper2 v4o, BlockCount v5o) {
        xm_i1StateLc st = new xm_i1StateLc();
        st.v3o = this;
        st.v4o = v4o;
        st.v5o = v5o;
        xm_i1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_i1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        Object v4o;
        Object v5o;
    }

    private static void xm_i1_run(xm_i1StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 1;
                    ((LuaValueHelper2) v4o).luaValueHelper2 = (LuaValueHelper2) v0o;
                    pc = 2;
                    ((LuaValueHelper2) v4o).luaStringHelper2 = (LuaStringHelper2) v3o;
                    pc = 3;
                    ((LuaStringHelper2) v3o).luaValueHelper22 = (LuaValueHelper2) v4o;
                    v0i = 0;
                    pc = 5;
                    ((LuaValueHelper2) v4o).intValue = v0i;
                    v1i = 0xffffffff;
                    pc = 7;
                    ((LuaValueHelper2) v4o).intValue2 = v1i;
                    pc = 9;
                    v2o = new IntPtr(v1i);
                    pc = 10;
                    ((LuaValueHelper2) v4o).helperE = (IntPtr) v2o;
                    pc = 11;
                    ((LuaValueHelper2) v4o).shortValue4 = (short) v0i;
                    pc = 12;
                    ((LuaValueHelper2) v4o).intValue3 = v0i;
                    pc = 13;
                    ((LuaValueHelper2) v4o).intValue4 = v0i;
                    pc = 14;
                    ((LuaValueHelper2) v4o).shortValue3 = (short) v0i;
                    pc = 15;
                    ((LuaValueHelper2) v4o).shortValue = (short) v0i;
                    pc = 16;
                    ((LuaValueHelper2) v4o).shortValue2 = (short) v0i;
                    pc = 17;
                    v1o = ((LuaStringHelper2) v3o).luaStringXmTo;
                    pc = 18;
                    v1i = ((DynData) v1o).activeVarCount;
                    pc = 19;
                    ((LuaValueHelper2) v4o).intValue5 = v1i;
                    v1o = null;
                    pc = 21;
                    ((LuaValueHelper2) v4o).luaValueXmTo = (BlockCount) v1o;
                    pc = 22;
                    v1o = ((LuaValueHelper2) v4o).luaStringHelper4;
                    pc = 23;
                    v2o = ((LuaStringHelper2) v3o).luaString2;
                    pc = 24;
                    ((LuaStringHelper4) v1o).luaString2 = (LuaString) v2o;
                    v2i = 2;
                    pc = 26;
                    ((LuaStringHelper4) v1o).intValue14 = v2i;
                    pc = 27;
                    ((LuaValueHelper2) v4o).handleXmJ02((BlockCount) v5o, (v0i != 0));
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_i1_handler(pc, e);
                if (h < 0) {
                    xm_i1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_i1_ctypes = {
    };
    private static final int[] xm_i1_handlers = {
        
    };
    private static int xm_i1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_i1_handlers.length; i += 4) {
            if (pc < xm_i1_handlers[i] || pc >= xm_i1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_i1_handlers[i + 3];
            if (ti < 0 || xm_i1_ctypes[ti].isInstance(obj)) {
                return xm_i1_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmJ0() {
        xm_j0StateLc st = new xm_j0StateLc();
        st.v2o = this;
        return xm_j0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static boolean xm_j0_run(xm_j0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v2o).intValue6;
                    v0o = null;
                    v1i = 10;
                    v1o = null;
                    M9: {
                        M8: {
                            if ((v0i == v1i && v0o == v1o)) {
                                break M8;
                            } else {
                                v1i = 13;
                                v1o = null;
                                if ((v0i != v1i || v0o != v1o)) {
                                    v0i = 0;
                                    break M9;
                                } else {
                                    break M8;
                                }
                            }
                        }
                        v0i = 1;
                        break M9;
                    }
                    resultI = v0i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_j0_handler(pc, e);
                if (h < 0) {
                    xm_j0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_j0_ctypes = {
    };
    private static final int[] xm_j0_handlers = {
        
    };
    private static int xm_j0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j0_handlers.length; i += 4) {
            if (pc < xm_j0_handlers[i] || pc >= xm_j0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j0_handlers[i + 3];
            if (ti < 0 || xm_j0_ctypes[ti].isInstance(obj)) {
                return xm_j0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmJ1() {
        xm_j1StateLc st = new xm_j1StateLc();
        st.v5o = this;
        xm_j1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static void xm_j1_run(xm_j1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 1;
                    v1o = ((LuaValueHelper2) v0o).luaStringHelper4;
                    v2i = 0;
                    pc = 3;
                    ((LuaStringHelper4) v1o).intValue13 = v2i;
                    pc = 4;
                    v3o = ((LuaStringHelper2) v5o).luaString32;
                    pc = 5;
                    v3i = ((LexToken) v3o).kind;
                    v3o = null;
                    v4i = 41;
                    v4o = null;
                    M42: {
                        if ((v3i == v4i && v3o == v4o)) {
                            break M42;
                        } else {
                            L8: while (true) {
                                pc = 8;
                                v3o = ((LuaStringHelper2) v5o).luaString32;
                                pc = 9;
                                v3i = ((LexToken) v3o).kind;
                                v3o = null;
                                v4i = 281;
                                v4o = null;
                                M36: {
                                    if ((v3i == v4i && v3o == v4o)) {
                                        pc = 33;
                                        ((LuaStringHelper2) v5o).runXmG1();
                                        v3i = 1;
                                        pc = 35;
                                        ((LuaStringHelper4) v1o).intValue13 = v3i;
                                        break M36;
                                    } else {
                                        v4i = 292;
                                        v4o = null;
                                        if ((v3i == v4i && v3o == v4o)) {
                                            pc = 28;
                                            tmpO = ((LuaStringHelper2) v5o).getXmG1();
                                            v3o = tmpO;
                                            pc = 30;
                                            ((LuaStringHelper2) v5o).handleXmB1((LuaString) v3o);
                                            v2i = v2i + 1;
                                            break M36;
                                        } else {
                                            pc = 15;
                                            v3o = new StringBuilder();
                                            v4o = "<name> or ";
                                            pc = 17;
                                            tmpO = ((StringBuilder) v3o).append((String) v4o);
                                            v4o = "...";
                                            pc = 19;
                                            tmpO = LuaStringHelper2.getXmMRun(v4o);
                                            v4o = tmpO;
                                            pc = 21;
                                            tmpO = ((StringBuilder) v3o).append((String) v4o);
                                            v4o = " expected";
                                            pc = 23;
                                            tmpO = ((StringBuilder) v3o).append((String) v4o);
                                            pc = 24;
                                            tmpO = ((StringBuilder) v3o).toString();
                                            v3o = tmpO;
                                            pc = 26;
                                            ((LuaStringHelper2) v5o).handleXmJ12((String) v3o);
                                            break M36;
                                        }
                                    }
                                }
                                pc = 36;
                                v3i = ((LuaStringHelper4) v1o).intValue13;
                                v3o = null;
                                if (v3i != 0 || v3o != null) {
                                    break M42;
                                } else {
                                    v3i = 44;
                                    pc = 39;
                                    tmpI = (((LuaStringHelper2) v5o).isXmL1(v3i)) ? 1 : 0;
                                    v3i = tmpI;
                                    v3o = null;
                                    if (v3i != 0 || v3o != null) {
                                        continue L8;
                                    } else {
                                        break M42;
                                    }
                                }
                            }
                        }
                    }
                    pc = 42;
                    ((LuaStringHelper2) v5o).handleXmQRun2(v2i);
                    pc = 43;
                    v2i = ((LuaValueHelper2) v0o).shortValue2;
                    pc = 44;
                    ((LuaStringHelper4) v1o).intValue12 = v2i;
                    pc = 45;
                    ((LuaValueHelper2) v0o).handleXmB1(v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_j1_handler(pc, e);
                if (h < 0) {
                    xm_j1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_j1_ctypes = {
    };
    private static final int[] xm_j1_handlers = {
        
    };
    private static int xm_j1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j1_handlers.length; i += 4) {
            if (pc < xm_j1_handlers[i] || pc >= xm_j1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j1_handlers[i + 3];
            if (ti < 0 || xm_j1_ctypes[ti].isInstance(obj)) {
                return xm_j1_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmK02() {
        xm_k0StateLc st = new xm_k0StateLc();
        st.v2o = this;
        xm_k0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_k0_run(xm_k0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).globalsHelperLuaString;
                    pc = 1;
                    v1i = ((CompileState) v0o).nestedCallCount;
                    v1i = v1i + 1;
                    pc = 3;
                    ((CompileState) v0o).nestedCallCount = v1i;
                    v0i = 200;
                    M9: {
                        if (v1i <= v0i) {
                            break M9;
                        } else {
                            v0o = "chunk has too many syntax levels";
                            v1i = 0;
                            pc = 8;
                            ((LuaStringHelper2) v2o).handleXmT0((String) v0o, v1i);
                            break M9;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_k0_handler(pc, e);
                if (h < 0) {
                    xm_k0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_k0_ctypes = {
    };
    private static final int[] xm_k0_handlers = {
        
    };
    private static int xm_k0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k0_handlers.length; i += 4) {
            if (pc < xm_k0_handlers[i] || pc >= xm_k0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k0_handlers[i + 3];
            if (ti < 0 || xm_k0_ctypes[ti].isInstance(obj)) {
                return xm_k0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmK12(ExpDesc v4o) {
        xm_k1StateLc st = new xm_k1StateLc();
        st.v3o = this;
        st.v4o = v4o;
        xm_k1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_k1_run(xm_k1StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v3o).luaString32;
                    pc = 1;
                    v0i = ((LexToken) v0o).kind;
                    v0o = null;
                    v1i = 40;
                    v1o = null;
                    if ((v0i == v1i && v0o == v1o)) {
                        pc = 11;
                        v0i = ((LuaStringHelper2) v3o).intValue7;
                        pc = 12;
                        ((LuaStringHelper2) v3o).runXmG1();
                        pc = 13;
                        ((LuaStringHelper2) v3o).handleXmR0((ExpDesc) v4o);
                        v2i = 41;
                        pc = 15;
                        ((LuaStringHelper2) v3o).handleXmZRun2(v2i, v1i, v0i);
                        pc = 16;
                        v0o = ((LuaStringHelper2) v3o).luaValueHelper22;
                        pc = 17;
                        ((LuaValueHelper2) v0o).handleXmI0((ExpDesc) v4o);
                        return;
                    } else {
                        v1i = 292;
                        v1o = null;
                        if ((v0i == v1i && v0o == v1o)) {
                            pc = 9;
                            ((LuaStringHelper2) v3o).handleXmA12((ExpDesc) v4o);
                            return;
                        } else {
                            v4o = "unexpected symbol";
                            pc = 7;
                            ((LuaStringHelper2) v3o).handleXmJ12((String) v4o);
                            return;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_k1_handler(pc, e);
                if (h < 0) {
                    xm_k1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_k1_ctypes = {
    };
    private static final int[] xm_k1_handlers = {
        
    };
    private static int xm_k1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k1_handlers.length; i += 4) {
            if (pc < xm_k1_handlers[i] || pc >= xm_k1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k1_handlers[i + 3];
            if (ti < 0 || xm_k1_ctypes[ti].isInstance(obj)) {
                return xm_k1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmL02(int v3i) {
        xm_l0StateLc st = new xm_l0StateLc();
        st.v2o = this;
        st.v3i = v3i;
        xm_l0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_l0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_l0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_l0_run(xm_l0StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).globalsHelperLuaString;
                    pc = 2;
                    v1o = new StringBuilder();
                    pc = 3;
                    tmpO = ((LuaStringHelper2) v2o).getXmM12(v3i);
                    v3o = tmpO;
                    pc = 5;
                    tmpO = LuaStringHelper2.getXmNRun((String) v3o);
                    v3o = tmpO;
                    pc = 7;
                    tmpO = ((StringBuilder) v1o).append((String) v3o);
                    v3o = " expected";
                    pc = 9;
                    tmpO = ((StringBuilder) v1o).append((String) v3o);
                    pc = 10;
                    tmpO = ((StringBuilder) v1o).toString();
                    v3o = tmpO;
                    pc = 12;
                    tmpO = ((CompileState) v0o).formatMessage((String) v3o);
                    v3o = tmpO;
                    pc = 14;
                    ((LuaStringHelper2) v2o).handleXmJ12((String) v3o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_l0_handler(pc, e);
                if (h < 0) {
                    xm_l0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_l0_ctypes = {
    };
    private static final int[] xm_l0_handlers = {
        
    };
    private static int xm_l0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_l0_handlers.length; i += 4) {
            if (pc < xm_l0_handlers[i] || pc >= xm_l0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_l0_handlers[i + 3];
            if (ti < 0 || xm_l0_ctypes[ti].isInstance(obj)) {
                return xm_l0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmL1(SemInfo v6o, int v7i) {
        xm_l1StateLc st = new xm_l1StateLc();
        st.v5o = this;
        st.v6o = v6o;
        st.v7i = v7i;
        xm_l1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_l1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_l1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v6i;
    }

    private static void xm_l1_run(xm_l1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v5o).runXmW1();
                    pc = 1;
                    tmpI = (((LuaStringHelper2) v5o).isXmJ0()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M5: {
                        if (v0i == 0 && v0o == null) {
                            break M5;
                        } else {
                            pc = 4;
                            ((LuaStringHelper2) v5o).runXmJ0();
                            break M5;
                        }
                    }
                    v0i = 0;
                    v1i = 0;
                    v1o = null;
                    L7: while (true) {
                        if (v1i != 0 || v1o != null) {
                            M61: {
                                if ((v6o == null && v6i == 0)) {
                                    break M61;
                                } else {
                                    pc = 50;
                                    v0o = ((LuaStringHelper2) v5o).globalsHelperLuaString;
                                    pc = 51;
                                    v1o = ((LuaStringHelper2) v5o).charArray;
                                    v7i = v7i + 2;
                                    pc = 53;
                                    v2i = ((LuaStringHelper2) v5o).intValue9;
                                    v3i = v7i * 2;
                                    v2i = v2i - v3i;
                                    pc = 56;
                                    tmpO = LuaString.getLuaString4((char[]) v1o, v7i, v2i);
                                    v7o = tmpO;
                                    pc = 58;
                                    tmpO = ((CompileState) v0o).internLuaString((LuaString) v7o);
                                    v7o = tmpO;
                                    pc = 60;
                                    ((SemInfo) v6o).stringValue = (LuaString) v7o;
                                    break M61;
                                }
                            }
                            return;
                        } else {
                            pc = 8;
                            v2i = ((LuaStringHelper2) v5o).intValue6;
                            v2o = null;
                            v3i = 0xffffffff;
                            v3o = null;
                            M36: {
                                if ((v2i == v3i && v2o == v3o)) {
                                    M47: {
                                        if ((v6o == null && v6i == 0)) {
                                            v2o = "unfinished long comment";
                                            break M47;
                                        } else {
                                            v2o = "unfinished long string";
                                            break M47;
                                        }
                                    }
                                    v3i = 289;
                                    break M36;
                                } else {
                                    v3i = 10;
                                    v3o = null;
                                    M38: {
                                        if ((v2i == v3i && v2o == v3o)) {
                                            break M38;
                                        } else {
                                            v4i = 13;
                                            v4o = null;
                                            if ((v2i == v4i && v2o == v4o)) {
                                                break M38;
                                            } else {
                                                v3i = 91;
                                                v3o = null;
                                                if ((v2i == v3i && v2o == v3o)) {
                                                    pc = 30;
                                                    tmpI = ((LuaStringHelper2) v5o).getXmC1();
                                                    v2i = tmpI;
                                                    v2o = null;
                                                    if ((v2i != v7i || v2o != v7o)) {
                                                        continue L7;
                                                    } else {
                                                        pc = 33;
                                                        ((LuaStringHelper2) v5o).runXmW1();
                                                        if (v7i != 0 || v7o != null) {
                                                            continue L7;
                                                        } else {
                                                            v2o = "nesting of [[...]] is deprecated";
                                                            break M36;
                                                        }
                                                    }
                                                } else {
                                                    v3i = 93;
                                                    v3o = null;
                                                    if ((v2i == v3i && v2o == v3o)) {
                                                        pc = 24;
                                                        tmpI = ((LuaStringHelper2) v5o).getXmC1();
                                                        v2i = tmpI;
                                                        v2o = null;
                                                        if ((v2i != v7i || v2o != v7o)) {
                                                            continue L7;
                                                        } else {
                                                            pc = 27;
                                                            ((LuaStringHelper2) v5o).runXmW1();
                                                            v1i = 1;
                                                            v1o = null;
                                                            continue L7;
                                                        }
                                                    } else {
                                                        if ((v6o == null && v6i == 0)) {
                                                            pc = 22;
                                                            ((LuaStringHelper2) v5o).runXmH1();
                                                            continue L7;
                                                        } else {
                                                            pc = 20;
                                                            ((LuaStringHelper2) v5o).runXmW1();
                                                            continue L7;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    pc = 38;
                                    ((LuaStringHelper2) v5o).handleXmV1(v3i);
                                    pc = 39;
                                    ((LuaStringHelper2) v5o).runXmJ0();
                                    if ((v6o != null || v6i != 0)) {
                                        continue L7;
                                    } else {
                                        pc = 41;
                                        ((LuaStringHelper2) v5o).intValue9 = v0i;
                                        continue L7;
                                    }
                                }
                            }
                            pc = 36;
                            ((LuaStringHelper2) v5o).handleXmT0((String) v2o, v3i);
                            continue L7;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_l1_handler(pc, e);
                if (h < 0) {
                    xm_l1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_l1_ctypes = {
    };
    private static final int[] xm_l1_handlers = {
        
    };
    private static int xm_l1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_l1_handlers.length; i += 4) {
            if (pc < xm_l1_handlers[i] || pc >= xm_l1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_l1_handlers[i + 3];
            if (ti < 0 || xm_l1_ctypes[ti].isInstance(obj)) {
                return xm_l1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmM02(int v4i, String v5o) {
        xm_m0StateLc st = new xm_m0StateLc();
        st.v3o = this;
        st.v4i = v4i;
        st.v5o = v5o;
        xm_m0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_m0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_m0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static void xm_m0_run(xm_m0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 92;
                    pc = 1;
                    ((LuaStringHelper2) v3o).handleXmV1(v0i);
                    v0i = 0;
                    L3: while (true) {
                        M11: {
                            if (v0i >= v4i) {
                                break M11;
                            } else {
                                pc = 4;
                                v1o = ((LuaStringHelper2) v3o).intArray;
                                pc = 5;
                                v1i = ((int[]) v1o)[v0i];
                                v1o = null;
                                v2i = 0xffffffff;
                                v2o = null;
                                if ((v1i == v2i && v1o == v2o)) {
                                    break M11;
                                } else {
                                    pc = 8;
                                    ((LuaStringHelper2) v3o).handleXmV1(v1i);
                                    v0i = v0i + 1;
                                    continue L3;
                                }
                            }
                        }
                        v4i = 293;
                        pc = 12;
                        ((LuaStringHelper2) v3o).handleXmT0((String) v5o, v4i);
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_m0_handler(pc, e);
                if (h < 0) {
                    xm_m0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_m0_ctypes = {
    };
    private static final int[] xm_m0_handlers = {
        
    };
    private static int xm_m0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_m0_handlers.length; i += 4) {
            if (pc < xm_m0_handlers[i] || pc >= xm_m0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_m0_handlers[i + 3];
            if (ti < 0 || xm_m0_ctypes[ti].isInstance(obj)) {
                return xm_m0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmM1(SemInfo v11o, boolean z) {
        xm_m1StateLc st = new xm_m1StateLc();
        st.v10o = this;
        st.v11o = v11o;
        st.v12i = (z ? 1 : 0);
        xm_m1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_m1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_m1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        Object v10o;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
    }

    private static void xm_m1_run(xm_m1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        double tmpD = st.tmpD;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        double v0d = st.v0d;
        int v1i = st.v1i;
        int v2i = st.v2i;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        long v4j = st.v4j;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        long v6j = st.v6j;
        int v8i = st.v8i;
        long v8j = st.v8j;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        Object v12o = st.v12o;
        while (true) {
            try {
            M125: {
                switch (pc) {
                    case 57: {
                        v11o = throwable;
                        pc = 113;
                        v12o = new StringBuilder();
                        v0o = "malformed number (";
                        pc = 115;
                        tmpO = ((StringBuilder) v12o).append((String) v0o);
                        pc = 116;
                        tmpO = ((Throwable) v11o).getMessage();
                        v11o = tmpO;
                        pc = 118;
                        tmpO = ((StringBuilder) v12o).append((String) v11o);
                        v11o = ")";
                        pc = 120;
                        tmpO = ((StringBuilder) v12o).append((String) v11o);
                        pc = 121;
                        tmpO = ((StringBuilder) v12o).toString();
                        v11o = tmpO;
                        v12i = 290;
                        pc = 124;
                        ((LuaStringHelper2) v10o).handleXmT0((String) v11o, v12i);
                        break M125;
                    }
                    default: {
                        pc = 0;
                        v0i = ((LuaStringHelper2) v10o).intValue6;
                        v0o = null;
                        pc = 1;
                        ((LuaStringHelper2) v10o).runXmW1();
                        v1i = 0;
                        v2i = 48;
                        v2o = null;
                        M12: {
                            M11: {
                                if ((v0i != v2i || v0o != v2o)) {
                                    break M11;
                                } else {
                                    v0o = "Xx";
                                    pc = 6;
                                    tmpI = (((LuaStringHelper2) v10o).isXmA0((String) v0o)) ? 1 : 0;
                                    v0i = tmpI;
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        break M11;
                                    } else {
                                        v0i = 1;
                                        v0o = null;
                                        break M12;
                                    }
                                }
                            }
                            v0i = 0;
                            v0o = null;
                            break M12;
                        }
                        M16: {
                            if (v0i == 0 && v0o == null) {
                                v3o = "Ee";
                                break M16;
                            } else {
                                v3o = "Pp";
                                break M16;
                            }
                        }
                        L16: while (true) {
                            pc = 16;
                            tmpI = (((LuaStringHelper2) v10o).isXmA0((String) v3o)) ? 1 : 0;
                            v4i = tmpI;
                            v4o = null;
                            M22: {
                                if (v4i == 0 && v4o == null) {
                                    break M22;
                                } else {
                                    v12o = "+-";
                                    pc = 20;
                                    tmpI = (((LuaStringHelper2) v10o).isXmA0((String) v12o)) ? 1 : 0;
                                    v12i = 0;
                                    v12o = null;
                                    break M22;
                                }
                            }
                            pc = 22;
                            v4i = ((LuaStringHelper2) v10o).intValue6;
                            v4o = null;
                            M35: {
                                M26: {
                                    if (v4i < v2i) {
                                        break M26;
                                    } else {
                                        v5i = 57;
                                        if (v4i <= v5i) {
                                            break M35;
                                        } else {
                                            break M26;
                                        }
                                    }
                                }
                                M37: {
                                    if (v0i == 0 && v0o == null) {
                                        break M37;
                                    } else {
                                        v5i = 97;
                                        M31: {
                                            if (v4i < v5i) {
                                                break M31;
                                            } else {
                                                v5i = 102;
                                                if (v4i <= v5i) {
                                                    break M35;
                                                } else {
                                                    break M31;
                                                }
                                            }
                                        }
                                        v5i = 65;
                                        if (v4i < v5i) {
                                            break M37;
                                        } else {
                                            v5i = 70;
                                            if (v4i > v5i) {
                                                break M37;
                                            } else {
                                                break M35;
                                            }
                                        }
                                    }
                                }
                                v5i = 46;
                                v5o = null;
                                if ((v4i != v5i || v4o != v5o)) {
                                    v3i = 19;
                                    v3o = null;
                                    M48: {
                                        if (v0i != 0 || v0o != null) {
                                            break M48;
                                        } else {
                                            if (v12i == 0 && v12o == null) {
                                                break M48;
                                            } else {
                                                pc = 45;
                                                v4i = ((LuaStringHelper2) v10o).intValue9;
                                                if (v4i <= v3i) {
                                                    break M48;
                                                } else {
                                                    v12i = 0;
                                                    v12o = null;
                                                    break M48;
                                                }
                                            }
                                        }
                                    }
                                    M110: {
                                        if (v0i == 0 && v0o == null) {
                                            M97: {
                                                if (v12i == 0 && v12o == null) {
                                                    pc = 104;
                                                    v0o = ((LuaStringHelper2) v10o).charArray;
                                                    pc = 105;
                                                    v2i = ((LuaStringHelper2) v10o).intValue9;
                                                    pc = 106;
                                                    v12o = new String((char[]) v0o, v1i, v2i);
                                                    pc = 107;
                                                    tmpD = Double.parseDouble((String) v12o);
                                                    v0d = tmpD;
                                                    break M97;
                                                } else {
                                                    pc = 60;
                                                    v12o = ((LuaStringHelper2) v10o).charArray;
                                                    pc = 61;
                                                    v0i = ((LuaStringHelper2) v10o).intValue9;
                                                    v0o = null;
                                                    v4j = 10L;
                                                    v6j = 0L;
                                                    if ((v0i == v3i && v0o == v3o)) {
                                                        v3i = 0;
                                                        L77: while (true) {
                                                            v8i = 18;
                                                            if (v3i >= v8i) {
                                                                v4j = v4j * v6j;
                                                                pc = 87;
                                                                v3i = ((char[]) v12o)[v8i];
                                                                v3i = v3i - v2i;
                                                                v2j = v3i;
                                                                v4j = v4j + v2j;
                                                                v2i = Long.compare(v4j, v6j);
                                                                if (v2i >= 0) {
                                                                    pc = 100;
                                                                    tmpO = LuaLong.getXmI2(v4j);
                                                                    v12o = tmpO;
                                                                    break M110;
                                                                } else {
                                                                    pc = 94;
                                                                    v2o = new String((char[]) v12o, v1i, v0i);
                                                                    pc = 95;
                                                                    tmpD = Double.parseDouble((String) v2o);
                                                                    v0d = tmpD;
                                                                    break M97;
                                                                }
                                                            } else {
                                                                v6j = v6j * v4j;
                                                                pc = 80;
                                                                v8i = ((char[]) v12o)[v3i];
                                                                v8i = v8i - v2i;
                                                                v8j = v8i;
                                                                v6j = v6j + v8j;
                                                                v3i = v3i + 1;
                                                                continue L77;
                                                            }
                                                        }
                                                    } else {
                                                        L65: while (true) {
                                                            if (v1i >= v0i) {
                                                                pc = 73;
                                                                tmpO = LuaLong.getXmI2(v6j);
                                                                v12o = tmpO;
                                                                break M110;
                                                            } else {
                                                                v6j = v6j * v4j;
                                                                pc = 67;
                                                                v3i = ((char[]) v12o)[v1i];
                                                                v3i = v3i - v2i;
                                                                v8j = v3i;
                                                                v6j = v6j + v8j;
                                                                v1i = v1i + 1;
                                                                continue L65;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            pc = 97;
                                            tmpO = LuaDouble.getLuaNumber(v0d);
                                            v12o = tmpO;
                                            break M110;
                                        } else {
                                            pc = 49;
                                            v12o = ((LuaStringHelper2) v10o).luaStringInstanceText;
                                            pc = 50;
                                            v0o = ((LuaStringHelper2) v10o).charArray;
                                            pc = 51;
                                            ((CharBufferSequence) v12o).chars = (char[]) v0o;
                                            pc = 52;
                                            v0i = ((LuaStringHelper2) v10o).intValue9;
                                            pc = 53;
                                            ((CharBufferSequence) v12o).count = v0i;
                                            pc = 54;
                                            tmpO = LuaValue.getCharAt7((CharSequence) v12o);
                                            v12o = tmpO;
                                            break M110;
                                        }
                                    }
                                    pc = 110;
                                    ((SemInfo) v11o).numberValue = (LuaValue) v12o;
                                    break M125;
                                } else {
                                    pc = 39;
                                    ((LuaStringHelper2) v10o).runXmW1();
                                    v12i = 0;
                                    v12o = null;
                                    continue L16;
                                }
                            }
                            pc = 35;
                            ((LuaStringHelper2) v10o).runXmW1();
                            continue L16;
                        }
                    }
                }
            }
            return;
            } catch (Throwable e) {
                int h = xm_m1_handler(pc, e);
                if (h < 0) {
                    xm_m1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_m1_ctypes = {
        NumberFormatException.class
    };
    private static final int[] xm_m1_handlers = {
        49, 111, 57, 0
    };
    private static int xm_m1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_m1_handlers.length; i += 4) {
            if (pc < xm_m1_handlers[i] || pc >= xm_m1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_m1_handlers[i + 3];
            if (ti < 0 || xm_m1_ctypes[ti].isInstance(obj)) {
                return xm_m1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmN0(int v4i, int v5i, String v6o) {
        xm_n0StateLc st = new xm_n0StateLc();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6o = v6o;
        xm_n0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_n0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_n0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        int v5i;
        Object v6o;
    }

    private static void xm_n0_run(xm_n0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v3o).intArray;
                    v1i = 0;
                    v2i = 117;
                    pc = 3;
                    ((int[]) v0o)[v1i] = v2i;
                    v1i = 1;
                    pc = 5;
                    ((int[]) v0o)[v1i] = v4i;
                    pc = 6;
                    ((LuaStringHelper2) v3o).handleXmM02(v5i, (String) v6o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_n0_handler(pc, e);
                if (h < 0) {
                    xm_n0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_n0_ctypes = {
    };
    private static final int[] xm_n0_handlers = {
        
    };
    private static int xm_n0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_n0_handlers.length; i += 4) {
            if (pc < xm_n0_handlers[i] || pc >= xm_n0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_n0_handlers[i + 3];
            if (ti < 0 || xm_n0_ctypes[ti].isInstance(obj)) {
                return xm_n0_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:5:0x0008  */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x001f. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:3:0x0003 for B:15:0x001f already processed. Defaulting to fallback option. */
    void handleXmN1(int v6i, SemInfo v7o) {
        xm_n1StateLc st = new xm_n1StateLc();
        st.v5o = this;
        st.v6i = v6i;
        st.v7o = v7o;
        xm_n1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_n1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_n1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        Object v7o;
    }

    private static void xm_n1_run(xm_n1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        pc = 0;
                        ((LuaStringHelper2) v5o).runXmW1();
                        L1: while (true) {
                            pc = 1;
                            v0i = ((LuaStringHelper2) v5o).intValue6;
                            v0o = null;
                            v1i = 1;
                            if ((v0i == v6i && v0o == v6o)) {
                                pc = 68;
                                ((LuaStringHelper2) v5o).runXmW1();
                                pc = 69;
                                v6o = ((LuaStringHelper2) v5o).globalsHelperLuaString;
                                pc = 70;
                                v0o = ((LuaStringHelper2) v5o).charArray;
                                pc = 71;
                                v2i = ((LuaStringHelper2) v5o).intValue9;
                                v2i = v2i + 0xfffffffe;
                                pc = 73;
                                tmpO = LuaString.getLuaString4((char[]) v0o, v1i, v2i);
                                v0o = tmpO;
                                pc = 75;
                                tmpO = ((CompileState) v6o).internLuaString((LuaString) v0o);
                                v6o = tmpO;
                                pc = 77;
                                ((SemInfo) v7o).stringValue = (LuaString) v6o;
                                return;
                            } else {
                                v2i = 0xffffffff;
                                v2o = null;
                                v3o = "unfinished string";
                                M64: {
                                    if ((v0i == v2i && v0o == v2o)) {
                                        v0i = 289;
                                        break M64;
                                    } else {
                                        v2i = 10;
                                        v2o = null;
                                        M63: {
                                            if ((v0i == v2i && v0o == v2o)) {
                                                break M63;
                                            } else {
                                                v4i = 13;
                                                v4o = null;
                                                if ((v0i == v4i && v0o == v4o)) {
                                                    break M63;
                                                } else {
                                                    v3i = 92;
                                                    v3o = null;
                                                    if ((v0i == v3i && v0o == v3o)) {
                                                        pc = 14;
                                                        ((LuaStringHelper2) v5o).runXmH1();
                                                        pc = 15;
                                                        v0i = ((LuaStringHelper2) v5o).intValue6;
                                                        M57: {
                                                            switch (v0i) {
                                                                case -1: {
                                                                    continue L1;
                                                                }
                                                                case 10: {
                                                                    pc = 60;
                                                                    ((LuaStringHelper2) v5o).handleXmV1(v2i);
                                                                    pc = 61;
                                                                    ((LuaStringHelper2) v5o).runXmJ0();
                                                                    continue L1;
                                                                }
                                                                case 13: {
                                                                    pc = 60;
                                                                    ((LuaStringHelper2) v5o).handleXmV1(v2i);
                                                                    pc = 61;
                                                                    ((LuaStringHelper2) v5o).runXmJ0();
                                                                    continue L1;
                                                                }
                                                                case 34: {
                                                                    continue L0;
                                                                }
                                                                case 39: {
                                                                    continue L0;
                                                                }
                                                                case 92: {
                                                                    continue L0;
                                                                }
                                                                case 97: {
                                                                    v2i = 7;
                                                                    break M57;
                                                                }
                                                                case 98: {
                                                                    v2i = 8;
                                                                    break M57;
                                                                }
                                                                case 102: {
                                                                    v2i = 12;
                                                                    break M57;
                                                                }
                                                                case 110: {
                                                                    break M57;
                                                                }
                                                                case 114: {
                                                                    v2i = 13;
                                                                    break M57;
                                                                }
                                                                case 116: {
                                                                    v2i = 9;
                                                                    break M57;
                                                                }
                                                                case 117: {
                                                                    pc = 46;
                                                                    ((LuaStringHelper2) v5o).runXmQ1();
                                                                    continue L1;
                                                                }
                                                                case 118: {
                                                                    v2i = 11;
                                                                    break M57;
                                                                }
                                                                case 120: {
                                                                    pc = 41;
                                                                    tmpI = ((LuaStringHelper2) v5o).getXmP1();
                                                                    v2i = tmpI;
                                                                    break M57;
                                                                }
                                                                case 122: {
                                                                    L31: while (true) {
                                                                        pc = 31;
                                                                        ((LuaStringHelper2) v5o).runXmH1();
                                                                        L32: while (true) {
                                                                            pc = 32;
                                                                            v0i = ((LuaStringHelper2) v5o).intValue6;
                                                                            pc = 33;
                                                                            tmpI = (LuaStringHelper2.isXmP0(v0i)) ? 1 : 0;
                                                                            v0i = tmpI;
                                                                            v0o = null;
                                                                            if (v0i == 0 && v0o == null) {
                                                                                continue L1;
                                                                            } else {
                                                                                pc = 36;
                                                                                tmpI = (((LuaStringHelper2) v5o).isXmJ0()) ? 1 : 0;
                                                                                v0i = tmpI;
                                                                                v0o = null;
                                                                                if (v0i == 0 && v0o == null) {
                                                                                    continue L31;
                                                                                } else {
                                                                                    pc = 39;
                                                                                    ((LuaStringHelper2) v5o).runXmJ0();
                                                                                    continue L32;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                default: {
                                                                    pc = 17;
                                                                    tmpI = (LuaStringHelper2.isXmO0(v0i)) ? 1 : 0;
                                                                    v0i = tmpI;
                                                                    v0o = null;
                                                                    if (v0i != 0 || v0o != null) {
                                                                        pc = 27;
                                                                        tmpI = ((LuaStringHelper2) v5o).getXmO1();
                                                                        v0i = tmpI;
                                                                        pc = 29;
                                                                        ((LuaStringHelper2) v5o).handleXmV1(v0i);
                                                                        continue L1;
                                                                    } else {
                                                                        pc = 20;
                                                                        v0o = ((LuaStringHelper2) v5o).intArray;
                                                                        v2i = 0;
                                                                        pc = 22;
                                                                        v3i = ((LuaStringHelper2) v5o).intValue6;
                                                                        pc = 23;
                                                                        ((int[]) v0o)[v2i] = v3i;
                                                                        v0o = "invalid escape sequence";
                                                                        pc = 25;
                                                                        ((LuaStringHelper2) v5o).handleXmM02(v1i, (String) v0o);
                                                                        continue L1;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        pc = 57;
                                                        ((LuaStringHelper2) v5o).handleXmV1(v2i);
                                                        pc = 58;
                                                        ((LuaStringHelper2) v5o).runXmH1();
                                                        continue L1;
                                                    } else {
                                                        continue L0;
                                                    }
                                                }
                                            }
                                        }
                                        v0i = 293;
                                        break M64;
                                    }
                                }
                                pc = 64;
                                ((LuaStringHelper2) v5o).handleXmT0((String) v3o, v0i);
                                continue L1;
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_n1_handler(pc, e);
                if (h < 0) {
                    xm_n1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_n1_ctypes = {
    };
    private static final int[] xm_n1_handlers = {
        
    };
    private static int xm_n1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_n1_handlers.length; i += 4) {
            if (pc < xm_n1_handlers[i] || pc >= xm_n1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_n1_handlers[i + 3];
            if (ti < 0 || xm_n1_ctypes[ti].isInstance(obj)) {
                return xm_n1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmO0(int v2i, String v3o) {
        xm_o0StateLc st = new xm_o0StateLc();
        st.v1o = this;
        st.v2i = v2i;
        st.v3o = v3o;
        xm_o0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_o0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        Object v3o;
    }

    private static void xm_o0_run(xm_o0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 123;
                    pc = 1;
                    ((LuaStringHelper2) v1o).handleXmN0(v0i, v2i, (String) v3o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_o0_handler(pc, e);
                if (h < 0) {
                    xm_o0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_o0_ctypes = {
    };
    private static final int[] xm_o0_handlers = {
        
    };
    private static int xm_o0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o0_handlers.length; i += 4) {
            if (pc < xm_o0_handlers[i] || pc >= xm_o0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o0_handlers[i + 3];
            if (ti < 0 || xm_o0_ctypes[ti].isInstance(obj)) {
                return xm_o0_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmO1() {
        xm_o1StateLc st = new xm_o1StateLc();
        st.v5o = this;
        return xm_o1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_o1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static int xm_o1_run(xm_o1StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    v1i = 0;
                    L2: while (true) {
                        v2i = 3;
                        M17: {
                            if (v0i >= v2i) {
                                break M17;
                            } else {
                                pc = 4;
                                v2i = ((LuaStringHelper2) v5o).intValue6;
                                pc = 5;
                                tmpI = (LuaStringHelper2.isXmO0(v2i)) ? 1 : 0;
                                v2i = tmpI;
                                v2o = null;
                                if (v2i == 0 && v2o == null) {
                                    break M17;
                                } else {
                                    pc = 8;
                                    v2o = ((LuaStringHelper2) v5o).intArray;
                                    pc = 9;
                                    v3i = ((LuaStringHelper2) v5o).intValue6;
                                    pc = 10;
                                    ((int[]) v2o)[v0i] = v3i;
                                    v1i = v1i * 10;
                                    v1i = v1i + v3i;
                                    v1i = v1i + 0xffffffd0;
                                    pc = 14;
                                    ((LuaStringHelper2) v5o).runXmH1();
                                    v0i = v0i + 1;
                                    continue L2;
                                }
                            }
                        }
                        v2i = 255;
                        M25: {
                            if (v1i <= v2i) {
                                break M25;
                            } else {
                                pc = 19;
                                v2o = ((LuaStringHelper2) v5o).intArray;
                                v3i = v0i + 1;
                                pc = 21;
                                v4i = ((LuaStringHelper2) v5o).intValue6;
                                pc = 22;
                                ((int[]) v2o)[v0i] = v4i;
                                v0o = "decimal escape too large";
                                pc = 24;
                                ((LuaStringHelper2) v5o).handleXmM02(v3i, (String) v0o);
                                break M25;
                            }
                        }
                        resultI = v1i;
                        return resultI;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_o1_handler(pc, e);
                if (h < 0) {
                    xm_o1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_o1_ctypes = {
    };
    private static final int[] xm_o1_handlers = {
        
    };
    private static int xm_o1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o1_handlers.length; i += 4) {
            if (pc < xm_o1_handlers[i] || pc >= xm_o1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o1_handlers[i + 3];
            if (ti < 0 || xm_o1_ctypes[ti].isInstance(obj)) {
                return xm_o1_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmP0() {
        xm_p0StateLc st = new xm_p0StateLc();
        st.v3o = this;
        return xm_p0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_p0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_p0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static int xm_p0_run(xm_p0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    pc = 2;
                    ((LuaStringHelper2) v3o).handleXmR0((ExpDesc) v0o);
                    pc = 3;
                    v1i = ((ExpDesc) v0o).kind;
                    pc = 4;
                    v2o = ((LuaStringHelper2) v3o).luaValueHelper22;
                    pc = 5;
                    ((LuaValueHelper2) v2o).handleXmO0((ExpDesc) v0o);
                    resultI = v1i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_p0_handler(pc, e);
                if (h < 0) {
                    xm_p0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_p0_ctypes = {
    };
    private static final int[] xm_p0_handlers = {
        
    };
    private static int xm_p0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_p0_handlers.length; i += 4) {
            if (pc < xm_p0_handlers[i] || pc >= xm_p0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_p0_handlers[i + 3];
            if (ti < 0 || xm_p0_ctypes[ti].isInstance(obj)) {
                return xm_p0_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmP1() {
        xm_p1StateLc st = new xm_p1StateLc();
        st.v6o = this;
        return xm_p1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_p1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_p1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
    }

    private static int xm_p1_run(xm_p1StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    v1i = 1;
                    v2i = 0;
                    L3: while (true) {
                        v3i = 3;
                        if (v1i >= v3i) {
                            resultI = v2i;
                            return resultI;
                        } else {
                            pc = 5;
                            ((LuaStringHelper2) v6o).runXmH1();
                            pc = 6;
                            v3o = ((LuaStringHelper2) v6o).intArray;
                            pc = 7;
                            v4i = ((LuaStringHelper2) v6o).intValue6;
                            pc = 8;
                            ((int[]) v3o)[v1i] = v4i;
                            pc = 9;
                            tmpI = (LuaStringHelper2.isXmQ0(v4i)) ? 1 : 0;
                            v3i = tmpI;
                            v3o = null;
                            M18: {
                                if (v3i != 0 || v3o != null) {
                                    break M18;
                                } else {
                                    pc = 12;
                                    v3o = ((LuaStringHelper2) v6o).intArray;
                                    v5i = 120;
                                    pc = 14;
                                    ((int[]) v3o)[v0i] = v5i;
                                    v3i = v1i + 1;
                                    v5o = "hexadecimal digit expected";
                                    pc = 17;
                                    ((LuaStringHelper2) v6o).handleXmM02(v3i, (String) v5o);
                                    break M18;
                                }
                            }
                            v2i = v2i << 4;
                            pc = 19;
                            tmpI = LuaStringHelper2.getXmH0(v4i);
                            v3i = tmpI;
                            v2i = v2i + v3i;
                            v1i = v1i + 1;
                            continue L3;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_p1_handler(pc, e);
                if (h < 0) {
                    xm_p1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_p1_ctypes = {
    };
    private static final int[] xm_p1_handlers = {
        
    };
    private static int xm_p1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_p1_handlers.length; i += 4) {
            if (pc < xm_p1_handlers[i] || pc >= xm_p1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_p1_handlers[i + 3];
            if (ti < 0 || xm_p1_ctypes[ti].isInstance(obj)) {
                return xm_p1_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmQ02(ExpDesc v3o) {
        xm_q0StateLc st = new xm_q0StateLc();
        st.v2o = this;
        st.v3o = v3o;
        return xm_q0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_q0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
    }

    private static int xm_q0_run(xm_q0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v2o).handleXmR0((ExpDesc) v3o);
                    v0i = 1;
                    L2: while (true) {
                        v1i = 44;
                        pc = 3;
                        tmpI = (((LuaStringHelper2) v2o).isXmL1(v1i)) ? 1 : 0;
                        v1i = tmpI;
                        v1o = null;
                        if (v1i == 0 && v1o == null) {
                            resultI = v0i;
                            return resultI;
                        } else {
                            pc = 6;
                            v1o = ((LuaStringHelper2) v2o).luaValueHelper22;
                            pc = 7;
                            ((LuaValueHelper2) v1o).handleXmO0((ExpDesc) v3o);
                            pc = 8;
                            ((LuaStringHelper2) v2o).handleXmR0((ExpDesc) v3o);
                            v0i = v0i + 1;
                            continue L2;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_q0_handler(pc, e);
                if (h < 0) {
                    xm_q0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q0_ctypes = {
    };
    private static final int[] xm_q0_handlers = {
        
    };
    private static int xm_q0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q0_handlers.length; i += 4) {
            if (pc < xm_q0_handlers[i] || pc >= xm_q0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q0_handlers[i + 3];
            if (ti < 0 || xm_q0_ctypes[ti].isInstance(obj)) {
                return xm_q0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmQ1() {
        xm_q1StateLc st = new xm_q1StateLc();
        st.v9o = this;
        xm_q1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_q1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        Object v9o;
    }

    private static void xm_q1_run(xm_q1StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaStringHelper2) v9o).runXmH1();
                    pc = 1;
                    v0i = ((LuaStringHelper2) v9o).intValue6;
                    v0o = null;
                    v1i = 123;
                    v1o = null;
                    v2o = "'";
                    v3i = 2;
                    v3o = null;
                    M16: {
                        if ((v0i == v1i && v0o == v1o)) {
                            break M16;
                        } else {
                            pc = 7;
                            v1o = new StringBuilder();
                            v4o = "missing '{', got '";
                            pc = 9;
                            tmpO = ((StringBuilder) v1o).append((String) v4o);
                            v4i = (char) v0i;
                            pc = 11;
                            tmpO = ((StringBuilder) v1o).append((char) v4i);
                            pc = 12;
                            tmpO = ((StringBuilder) v1o).append((String) v2o);
                            pc = 13;
                            tmpO = ((StringBuilder) v1o).toString();
                            v1o = tmpO;
                            pc = 15;
                            ((LuaStringHelper2) v9o).handleXmN0(v0i, v3i, (String) v1o);
                            break M16;
                        }
                    }
                    v0i = 0;
                    v1i = 2;
                    v1o = null;
                    v4i = 0;
                    L19: while (true) {
                        pc = 19;
                        ((LuaStringHelper2) v9o).runXmH1();
                        v5i = 23;
                        v5o = null;
                        M24: {
                            if ((v1i != v5i || v1o != v5o)) {
                                break M24;
                            } else {
                                v5o = "unicode escape too long";
                                pc = 23;
                                ((LuaStringHelper2) v9o).handleXmO0(v1i, (String) v5o);
                                break M24;
                            }
                        }
                        pc = 24;
                        v5o = ((LuaStringHelper2) v9o).intArray;
                        pc = 25;
                        v6i = ((LuaStringHelper2) v9o).intValue6;
                        v6o = null;
                        pc = 26;
                        ((int[]) v5o)[v1i] = v6i;
                        pc = 27;
                        tmpI = (LuaStringHelper2.isXmQ0(v6i)) ? 1 : 0;
                        v5i = tmpI;
                        v5o = null;
                        if (v5i != 0 || v5o != null) {
                            v4i = v4i << 4;
                            pc = 70;
                            tmpI = LuaStringHelper2.getXmH0(v6i);
                            v5i = tmpI;
                            v4i = v4i + v5i;
                            v5i = 1114111;
                            M93: {
                                if (v4i <= v5i) {
                                    break M93;
                                } else {
                                    v6i = v1i + 1;
                                    pc = 77;
                                    v7o = new StringBuilder();
                                    v8o = "UTF-8 value too large: 0x";
                                    pc = 79;
                                    tmpO = ((StringBuilder) v7o).append((String) v8o);
                                    pc = 80;
                                    tmpO = Integer.toHexString(v4i);
                                    v8o = tmpO;
                                    pc = 82;
                                    tmpO = ((StringBuilder) v7o).append((String) v8o);
                                    v8o = " (max allowed = 0x";
                                    pc = 84;
                                    tmpO = ((StringBuilder) v7o).append((String) v8o);
                                    pc = 85;
                                    tmpO = Integer.toHexString(v5i);
                                    v5o = tmpO;
                                    pc = 87;
                                    tmpO = ((StringBuilder) v7o).append((String) v5o);
                                    v5o = ")";
                                    pc = 89;
                                    tmpO = ((StringBuilder) v7o).append((String) v5o);
                                    pc = 90;
                                    tmpO = ((StringBuilder) v7o).toString();
                                    v5o = tmpO;
                                    pc = 92;
                                    ((LuaStringHelper2) v9o).handleXmO0(v6i, (String) v5o);
                                    break M93;
                                }
                            }
                            v1i = v1i + 1;
                            v1o = null;
                            continue L19;
                        } else {
                            M42: {
                                if ((v1i != v3i || v1o != v3o)) {
                                    break M42;
                                } else {
                                    pc = 32;
                                    v3o = new StringBuilder();
                                    v5o = "hexadecimal digit expected, got '";
                                    pc = 34;
                                    tmpO = ((StringBuilder) v3o).append((String) v5o);
                                    v5i = (char) v6i;
                                    pc = 36;
                                    tmpO = ((StringBuilder) v3o).append((char) v5i);
                                    pc = 37;
                                    tmpO = ((StringBuilder) v3o).append((String) v2o);
                                    pc = 38;
                                    tmpO = ((StringBuilder) v3o).toString();
                                    v3o = tmpO;
                                    v5i = 3;
                                    pc = 41;
                                    ((LuaStringHelper2) v9o).handleXmO0(v5i, (String) v3o);
                                    break M42;
                                }
                            }
                            v3i = 125;
                            v3o = null;
                            M55: {
                                if ((v6i == v3i && v6o == v3o)) {
                                    break M55;
                                } else {
                                    v1i = v1i + 1;
                                    pc = 46;
                                    v3o = new StringBuilder();
                                    v5o = "missing '}', got '";
                                    pc = 48;
                                    tmpO = ((StringBuilder) v3o).append((String) v5o);
                                    v5i = (char) v6i;
                                    pc = 50;
                                    tmpO = ((StringBuilder) v3o).append((char) v5i);
                                    pc = 51;
                                    tmpO = ((StringBuilder) v3o).append((String) v2o);
                                    pc = 52;
                                    tmpO = ((StringBuilder) v3o).toString();
                                    v2o = tmpO;
                                    pc = 54;
                                    ((LuaStringHelper2) v9o).handleXmO0(v1i, (String) v2o);
                                    break M55;
                                }
                            }
                            pc = 56;
                            tmpO = Character.toChars(v4i);
                            v2o = tmpO;
                            pc = 58;
                            v1o = new String((char[]) v2o);
                            pc = 59;
                            tmpO = ((String) v1o).getBytes();
                            v1o = tmpO;
                            pc = 61;
                            v2i = Array.getLength(v1o);
                            L62: while (true) {
                                if (v0i >= v2i) {
                                    pc = 67;
                                    ((LuaStringHelper2) v9o).runXmH1();
                                    return;
                                } else {
                                    pc = 63;
                                    v3i = ((byte[]) v1o)[v0i];
                                    pc = 64;
                                    ((LuaStringHelper2) v9o).handleXmV1(v3i);
                                    v0i = v0i + 1;
                                    continue L62;
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_q1_handler(pc, e);
                if (h < 0) {
                    xm_q1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q1_ctypes = {
    };
    private static final int[] xm_q1_handlers = {
        
    };
    private static int xm_q1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q1_handlers.length; i += 4) {
            if (pc < xm_q1_handlers[i] || pc >= xm_q1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q1_handlers[i + 3];
            if (ti < 0 || xm_q1_ctypes[ti].isInstance(obj)) {
                return xm_q1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmR0(ExpDesc v2o) {
        xm_r0StateLc st = new xm_r0StateLc();
        st.v1o = this;
        st.v2o = v2o;
        xm_r0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_r0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        Object v2o;
    }

    private static void xm_r0_run(xm_r0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    pc = 1;
                    tmpI = ((LuaStringHelper2) v1o).getXmH1((ExpDesc) v2o, v0i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_r0_handler(pc, e);
                if (h < 0) {
                    xm_r0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_r0_ctypes = {
    };
    private static final int[] xm_r0_handlers = {
        
    };
    private static int xm_r0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r0_handlers.length; i += 4) {
            if (pc < xm_r0_handlers[i] || pc >= xm_r0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r0_handlers[i + 3];
            if (ti < 0 || xm_r0_ctypes[ti].isInstance(obj)) {
                return xm_r0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmR1(ConsControl v8o) {
        xm_r1State st = new xm_r1State();
        st.v7o = this;
        st.v8o = v8o;
        xm_r1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_r1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static void xm_r1_run(xm_r1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v7o).luaValueHelper22;
                    pc = 1;
                    v1i = ((LuaValueHelper2) v0o).shortValue4;
                    pc = 3;
                    v2o = new ExpDesc();
                    pc = 5;
                    v3o = new ExpDesc();
                    pc = 6;
                    v4o = ((LuaStringHelper2) v7o).luaString32;
                    pc = 7;
                    v4i = ((LexToken) v4o).kind;
                    v4o = null;
                    v5i = 292;
                    v5o = null;
                    M17: {
                        if ((v4i != v5i || v4o != v5o)) {
                            pc = 16;
                            ((LuaStringHelper2) v7o).handleXmQ1((ExpDesc) v2o);
                            break M17;
                        } else {
                            pc = 10;
                            v4i = ((ConsControl) v8o).hashCount;
                            v5i = 2147483645;
                            v6o = "items in a constructor";
                            pc = 13;
                            ((LuaValueHelper2) v0o).handleXmORun(v4i, v5i, (String) v6o);
                            pc = 14;
                            ((LuaStringHelper2) v7o).handleXmB03((ExpDesc) v2o);
                            break M17;
                        }
                    }
                    pc = 17;
                    v4i = ((ConsControl) v8o).hashCount;
                    v4i = v4i + 1;
                    pc = 19;
                    ((ConsControl) v8o).hashCount = v4i;
                    v4i = 61;
                    pc = 21;
                    ((LuaStringHelper2) v7o).handleXmC02(v4i);
                    pc = 22;
                    tmpI = ((LuaValueHelper2) v0o).getXmL0((ExpDesc) v2o);
                    v2i = tmpI;
                    pc = 24;
                    ((LuaStringHelper2) v7o).handleXmR0((ExpDesc) v3o);
                    pc = 25;
                    v8o = ((ConsControl) v8o).table;
                    pc = 26;
                    v8o = ((ExpDesc) v8o).value;
                    pc = 27;
                    v8i = ((ExpDescValue) v8o).info;
                    pc = 28;
                    tmpI = ((LuaValueHelper2) v0o).getXmL0((ExpDesc) v3o);
                    v3i = tmpI;
                    v4i = 10;
                    pc = 31;
                    tmpI = ((LuaValueHelper2) v0o).codeABC(v4i, v8i, v2i, v3i);
                    v8i = (short) v1i;
                    pc = 33;
                    ((LuaValueHelper2) v0o).shortValue4 = (short) v8i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_r1_handler(pc, e);
                if (h < 0) {
                    xm_r1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_r1_ctypes = {
    };
    private static final int[] xm_r1_handlers = {
        
    };
    private static int xm_r1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r1_handlers.length; i += 4) {
            if (pc < xm_r1_handlers[i] || pc >= xm_r1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r1_handlers[i + 3];
            if (ti < 0 || xm_r1_ctypes[ti].isInstance(obj)) {
                return xm_r1_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmS02() {
        xm_s0StateLc st = new xm_s0StateLc();
        st.v5o = this;
        xm_s0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_s0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_s0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static void xm_s0_run(xm_s0StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 2;
                    v1o = new LhsAssign();
                    pc = 3;
                    v2o = ((LhsAssign) v1o).target;
                    pc = 4;
                    ((LuaStringHelper2) v5o).handleXmI12((ExpDesc) v2o);
                    pc = 5;
                    v2o = ((LuaStringHelper2) v5o).luaString32;
                    pc = 6;
                    v2i = ((LexToken) v2o).kind;
                    v2o = null;
                    v3i = 61;
                    v3o = null;
                    v4i = 1;
                    M30: {
                        M27: {
                            if ((v2i == v3i && v2o == v3o)) {
                                break M27;
                            } else {
                                v3i = 44;
                                v3o = null;
                                if ((v2i != v3i || v2o != v3o)) {
                                    pc = 13;
                                    v2o = ((LhsAssign) v1o).target;
                                    pc = 14;
                                    v2i = ((ExpDesc) v2o).kind;
                                    v2o = null;
                                    v3i = 12;
                                    v3o = null;
                                    M20: {
                                        if ((v2i != v3i || v2o != v3o)) {
                                            v2i = 0;
                                            break M20;
                                        } else {
                                            v2i = 1;
                                            break M20;
                                        }
                                    }
                                    v3o = "syntax error";
                                    pc = 21;
                                    ((LuaStringHelper2) v5o).handleXmXRun2((v2i != 0), (String) v3o);
                                    pc = 22;
                                    v1o = ((LhsAssign) v1o).target;
                                    pc = 23;
                                    tmpO = ((LuaValueHelper2) v0o).getXmW0((ExpDesc) v1o);
                                    v0o = tmpO;
                                    pc = 25;
                                    CompilerConstants.setArgC((InstructionPtr) v0o, v4i);
                                    break M30;
                                } else {
                                    break M27;
                                }
                            }
                        }
                        v0o = null;
                        pc = 28;
                        ((LhsAssign) v1o).prev = (LhsAssign) v0o;
                        pc = 29;
                        ((LuaStringHelper2) v5o).handleXmRRun((LhsAssign) v1o, v4i);
                        break M30;
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_s0_handler(pc, e);
                if (h < 0) {
                    xm_s0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_s0_ctypes = {
    };
    private static final int[] xm_s0_handlers = {
        
    };
    private static int xm_s0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_s0_handlers.length; i += 4) {
            if (pc < xm_s0_handlers[i] || pc >= xm_s0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_s0_handlers[i + 3];
            if (ti < 0 || xm_s0_ctypes[ti].isInstance(obj)) {
                return xm_s0_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmS1(LuaString luaString) {
        xm_s1State st = new xm_s1State();
        st.v5o = this;
        st.v6o = luaString;
        return xm_s1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_s1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_s1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static int xm_s1_run(xm_s1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 1;
                    v1o = ((LuaValueHelper2) v0o).luaStringHelper4;
                    pc = 2;
                    v2o = ((LuaStringHelper4) v1o).luaStringHelperArray;
                    v2i = 0;
                    M14: {
                        M8: {
                            if ((v2o == null && v2i == 0)) {
                                break M8;
                            } else {
                                pc = 4;
                                v3i = ((LuaValueHelper2) v0o).shortValue;
                                v3i = v3i + 1;
                                pc = 6;
                                v4i = Array.getLength(v2o);
                                if (v3i <= v4i) {
                                    break M14;
                                } else {
                                    break M8;
                                }
                            }
                        }
                        pc = 8;
                        v3i = ((LuaValueHelper2) v0o).shortValue;
                        v3i = v3i * 2;
                        v3i = v3i + 1;
                        pc = 11;
                        tmpO = CompilerConstants.realloc((LocalVariableInfo[]) v2o, v3i);
                        v2o = tmpO;
                        pc = 13;
                        ((LuaStringHelper4) v1o).luaStringHelperArray = (LocalVariableInfo[]) v2o;
                        break M14;
                    }
                    pc = 14;
                    v1o = ((LuaStringHelper4) v1o).luaStringHelperArray;
                    pc = 15;
                    v2i = ((LuaValueHelper2) v0o).shortValue;
                    v4i = 0;
                    pc = 18;
                    v3o = new LocalVariableInfo((LuaString) v6o, v4i, v4i);
                    pc = 19;
                    ((Object[]) v1o)[v2i] = v3o;
                    pc = 20;
                    v6i = ((LuaValueHelper2) v0o).shortValue;
                    v1i = v6i + 1;
                    v1i = (short) v1i;
                    pc = 23;
                    ((LuaValueHelper2) v0o).shortValue = (short) v1i;
                    resultI = v6i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_s1_handler(pc, e);
                if (h < 0) {
                    xm_s1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_s1_ctypes = {
    };
    private static final int[] xm_s1_handlers = {
        
    };
    private static int xm_s1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_s1_handlers.length; i += 4) {
            if (pc < xm_s1_handlers[i] || pc >= xm_s1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_s1_handlers[i + 3];
            if (ti < 0 || xm_s1_ctypes[ti].isInstance(obj)) {
                return xm_s1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmT03(ExpDesc v3o) {
        xm_t0StateLc st = new xm_t0StateLc();
        st.v2o = this;
        st.v3o = v3o;
        xm_t0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_t0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_t0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
    }

    private static void xm_t0_run(xm_t0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).luaValueHelper22;
                    pc = 2;
                    v1o = new ExpDesc();
                    pc = 3;
                    ((LuaValueHelper2) v0o).handleXmN0((ExpDesc) v3o);
                    pc = 4;
                    ((LuaStringHelper2) v2o).runXmG1();
                    pc = 5;
                    ((LuaStringHelper2) v2o).handleXmB03((ExpDesc) v1o);
                    pc = 6;
                    ((LuaValueHelper2) v0o).handleXmE0((ExpDesc) v3o, (ExpDesc) v1o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_t0_handler(pc, e);
                if (h < 0) {
                    xm_t0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_t0_ctypes = {
    };
    private static final int[] xm_t0_handlers = {
        
    };
    private static int xm_t0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_t0_handlers.length; i += 4) {
            if (pc < xm_t0_handlers[i] || pc >= xm_t0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_t0_handlers[i + 3];
            if (ti < 0 || xm_t0_ctypes[ti].isInstance(obj)) {
                return xm_t0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmT1(int v6i) {
        xm_t1State st = new xm_t1State();
        st.v5o = this;
        st.v6i = v6i;
        xm_t1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_t1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_t1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_t1_run(xm_t1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 1;
                    tmpI = ((LuaValueHelper2) v0o).getXmZ0();
                    v1i = tmpI;
                    pc = 4;
                    v2o = new BlockCount();
                    pc = 6;
                    v3o = new BlockCount();
                    v4i = 1;
                    pc = 8;
                    ((LuaValueHelper2) v0o).handleXmJ02((BlockCount) v2o, (v4i != 0));
                    v2i = 0;
                    pc = 10;
                    ((LuaValueHelper2) v0o).handleXmJ02((BlockCount) v3o, (v2i != 0));
                    pc = 11;
                    ((LuaStringHelper2) v5o).runXmG1();
                    pc = 12;
                    ((LuaStringHelper2) v5o).runXmF1();
                    v2i = 277;
                    v4i = 273;
                    pc = 15;
                    ((LuaStringHelper2) v5o).handleXmZRun2(v2i, v4i, v6i);
                    pc = 16;
                    tmpI = ((LuaStringHelper2) v5o).getXmH02();
                    v6i = tmpI;
                    pc = 18;
                    v2i = (((BlockCount) v3o).hasUpvalue ? 1 : 0);
                    v2o = null;
                    M22: {
                        if (v2i == 0 && v2o == null) {
                            break M22;
                        } else {
                            pc = 20;
                            v2i = ((BlockCount) v3o).activeLocalCount;
                            pc = 21;
                            ((LuaValueHelper2) v0o).handleXmS0(v6i, v2i);
                            break M22;
                        }
                    }
                    pc = 22;
                    ((LuaValueHelper2) v0o).runXmK0();
                    pc = 23;
                    ((LuaValueHelper2) v0o).handleXmT0(v6i, v1i);
                    pc = 24;
                    ((LuaValueHelper2) v0o).runXmK0();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_t1_handler(pc, e);
                if (h < 0) {
                    xm_t1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_t1_ctypes = {
    };
    private static final int[] xm_t1_handlers = {
        
    };
    private static int xm_t1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_t1_handlers.length; i += 4) {
            if (pc < xm_t1_handlers[i] || pc >= xm_t1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_t1_handlers[i + 3];
            if (ti < 0 || xm_t1_ctypes[ti].isInstance(obj)) {
                return xm_t1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmU02(LabelDesc v5o) {
        xm_u0StateLc st = new xm_u0StateLc();
        st.v4o = this;
        st.v5o = v5o;
        xm_u0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_u0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_u0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        Object v5o;
    }

    private static void xm_u0_run(xm_u0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v4o).luaStringXmTo;
                    pc = 1;
                    v0o = ((DynData) v0o).pendingGotos;
                    pc = 2;
                    v1o = ((LuaStringHelper2) v4o).luaValueHelper22;
                    pc = 3;
                    v1o = ((LuaValueHelper2) v1o).luaValueXmTo;
                    pc = 4;
                    v1i = ((BlockCount) v1o).firstGoto;
                    L5: while (true) {
                        pc = 5;
                        v2o = ((LuaStringHelper2) v4o).luaStringXmTo;
                        pc = 6;
                        v2i = ((DynData) v2o).pendingGotoCount;
                        if (v1i >= v2i) {
                            return;
                        } else {
                            pc = 8;
                            v2o = ((Object[]) v0o)[v1i];
                            pc = 9;
                            v2o = ((LabelDesc) v2o).luaString2;
                            pc = 10;
                            v3o = ((LabelDesc) v5o).luaString2;
                            pc = 11;
                            tmpI = (((LuaString) v2o).isXmP0((LuaValue) v3o)) ? 1 : 0;
                            v2i = tmpI;
                            v2o = null;
                            if (v2i == 0 && v2o == null) {
                                v1i = v1i + 1;
                                continue L5;
                            } else {
                                pc = 14;
                                ((LuaStringHelper2) v4o).handleXmE02(v1i, (LabelDesc) v5o);
                                continue L5;
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_u0_handler(pc, e);
                if (h < 0) {
                    xm_u0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_u0_ctypes = {
    };
    private static final int[] xm_u0_handlers = {
        
    };
    private static int xm_u0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_u0_handlers.length; i += 4) {
            if (pc < xm_u0_handlers[i] || pc >= xm_u0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_u0_handlers[i + 3];
            if (ti < 0 || xm_u0_ctypes[ti].isInstance(obj)) {
                return xm_u0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmU1() {
        xm_u1State st = new xm_u1State();
        st.v8o = this;
        xm_u1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_u1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_u1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        Object v8o;
    }

    private static void xm_u1_run(xm_u1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v8o).luaValueHelper22;
                    pc = 2;
                    v1o = new ExpDesc();
                    v2i = 1;
                    v2o = null;
                    pc = 4;
                    tmpI = (((LuaStringHelper2) v8o).isXmTRun((v2i != 0))) ? 1 : 0;
                    v3i = tmpI;
                    v3o = null;
                    v4i = 59;
                    v4o = null;
                    v5i = 0;
                    M56: {
                        M55: {
                            if (v3i != 0 || v3o != null) {
                                break M55;
                            } else {
                                pc = 9;
                                v3o = ((LuaStringHelper2) v8o).luaString32;
                                pc = 10;
                                v3i = ((LexToken) v3o).kind;
                                v3o = null;
                                if ((v3i != v4i || v3o != v4o)) {
                                    pc = 13;
                                    tmpI = ((LuaStringHelper2) v8o).getXmQ02((ExpDesc) v1o);
                                    v3i = tmpI;
                                    v3o = null;
                                    pc = 15;
                                    v6i = ((ExpDesc) v1o).kind;
                                    pc = 16;
                                    tmpI = (((LuaStringHelper2) v8o).isXmG0(v6i)) ? 1 : 0;
                                    v6i = tmpI;
                                    v6o = null;
                                    if (v6i == 0 && v6o == null) {
                                        if ((v3i != v2i || v3o != v2o)) {
                                            pc = 45;
                                            ((LuaValueHelper2) v0o).handleXmO0((ExpDesc) v1o);
                                            pc = 46;
                                            v1i = ((LuaValueHelper2) v0o).shortValue2;
                                            pc = 47;
                                            v6i = ((LuaValueHelper2) v0o).shortValue4;
                                            v6i = v6i - v1i;
                                            v6o = null;
                                            M52: {
                                                if ((v3i != v6i || v3o != v6o)) {
                                                    v2i = 0;
                                                    break M52;
                                                } else {
                                                    break M52;
                                                }
                                            }
                                            pc = 52;
                                            CompilerConstants.compilerAssert((v2i != 0));
                                            v5i = v1i;
                                            break M56;
                                        } else {
                                            pc = 42;
                                            tmpI = ((LuaValueHelper2) v0o).getXmM0((ExpDesc) v1o);
                                            v5i = tmpI;
                                            break M56;
                                        }
                                    } else {
                                        pc = 19;
                                        ((LuaValueHelper2) v0o).handleXmH1((ExpDesc) v1o);
                                        pc = 20;
                                        v6i = ((ExpDesc) v1o).kind;
                                        v6o = null;
                                        v7i = 12;
                                        v7o = null;
                                        M37: {
                                            if ((v6i != v7i || v6o != v7o)) {
                                                break M37;
                                            } else {
                                                if ((v3i != v2i || v3o != v2o)) {
                                                    break M37;
                                                } else {
                                                    pc = 24;
                                                    tmpO = ((LuaValueHelper2) v0o).getXmW0((ExpDesc) v1o);
                                                    v3o = tmpO;
                                                    v6i = 30;
                                                    pc = 27;
                                                    CompilerConstants.setOpcode((InstructionPtr) v3o, v6i);
                                                    pc = 28;
                                                    tmpI = ((LuaValueHelper2) v0o).getXmV0((ExpDesc) v1o);
                                                    v1i = tmpI;
                                                    pc = 30;
                                                    tmpI = SubstringHelper.getC(v1i);
                                                    v1i = tmpI;
                                                    v1o = null;
                                                    pc = 32;
                                                    v3i = ((LuaValueHelper2) v0o).shortValue2;
                                                    v3o = null;
                                                    M36: {
                                                        if ((v1i != v3i || v1o != v3o)) {
                                                            v2i = 0;
                                                            break M36;
                                                        } else {
                                                            break M36;
                                                        }
                                                    }
                                                    pc = 36;
                                                    CompilerConstants.compilerAssert((v2i != 0));
                                                    break M37;
                                                }
                                            }
                                        }
                                        pc = 37;
                                        v5i = ((LuaValueHelper2) v0o).shortValue2;
                                        v3i = 0xffffffff;
                                        break M56;
                                    }
                                } else {
                                    break M55;
                                }
                            }
                        }
                        v3i = 0;
                        break M56;
                    }
                    pc = 56;
                    ((LuaValueHelper2) v0o).handleXmC1(v5i, v3i);
                    pc = 57;
                    tmpI = (((LuaStringHelper2) v8o).isXmL1(v4i)) ? 1 : 0;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_u1_handler(pc, e);
                if (h < 0) {
                    xm_u1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_u1_ctypes = {
    };
    private static final int[] xm_u1_handlers = {
        
    };
    private static int xm_u1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_u1_handlers.length; i += 4) {
            if (pc < xm_u1_handlers[i] || pc >= xm_u1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_u1_handlers[i + 3];
            if (ti < 0 || xm_u1_ctypes[ti].isInstance(obj)) {
                return xm_u1_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmV02(int v8i) {
        xm_v0StateLc st = new xm_v0StateLc();
        st.v7o = this;
        st.v8i = v8i;
        return xm_v0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_v0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_v0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static boolean xm_v0_run(xm_v0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v7o).luaValueHelper22;
                    pc = 1;
                    v0o = ((LuaValueHelper2) v0o).luaValueXmTo;
                    pc = 2;
                    v1o = ((LuaStringHelper2) v7o).luaStringXmTo;
                    pc = 3;
                    v2o = ((DynData) v1o).pendingGotos;
                    pc = 4;
                    v2o = ((Object[]) v2o)[v8i];
                    pc = 5;
                    v3i = ((BlockCount) v0o).firstLabel;
                    L6: while (true) {
                        pc = 6;
                        v4i = ((DynData) v1o).labelCount;
                        if (v3i >= v4i) {
                            v8i = 0;
                            resultI = v8i;
                            return resultI != 0;
                        } else {
                            pc = 8;
                            v4o = ((DynData) v1o).labels;
                            pc = 9;
                            v4o = ((Object[]) v4o)[v3i];
                            pc = 10;
                            v5o = ((LabelDesc) v4o).luaString2;
                            pc = 11;
                            v6o = ((LabelDesc) v2o).luaString2;
                            pc = 12;
                            tmpI = (((LuaString) v5o).isXmP0((LuaValue) v6o)) ? 1 : 0;
                            v5i = tmpI;
                            v5o = null;
                            if (v5i == 0 && v5o == null) {
                                v3i = v3i + 1;
                                continue L6;
                            } else {
                                pc = 15;
                                v3i = ((LabelDesc) v2o).shortValue;
                                pc = 16;
                                v5i = ((LabelDesc) v4o).shortValue;
                                M26: {
                                    if (v3i <= v5i) {
                                        break M26;
                                    } else {
                                        pc = 18;
                                        v3i = (((BlockCount) v0o).hasUpvalue ? 1 : 0);
                                        v3o = null;
                                        M23: {
                                            if (v3i != 0 || v3o != null) {
                                                break M23;
                                            } else {
                                                pc = 20;
                                                v1i = ((DynData) v1o).labelCount;
                                                pc = 21;
                                                v0i = ((BlockCount) v0o).firstLabel;
                                                if (v1i <= v0i) {
                                                    break M26;
                                                } else {
                                                    break M23;
                                                }
                                            }
                                        }
                                        pc = 23;
                                        v0o = ((LuaStringHelper2) v7o).luaValueHelper22;
                                        pc = 24;
                                        v1i = ((LabelDesc) v2o).intValue;
                                        pc = 25;
                                        ((LuaValueHelper2) v0o).handleXmS0(v1i, v5i);
                                        break M26;
                                    }
                                }
                                pc = 26;
                                ((LuaStringHelper2) v7o).handleXmE02(v8i, (LabelDesc) v4o);
                                v8i = 1;
                                resultI = v8i;
                                return resultI != 0;
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_v0_handler(pc, e);
                if (h < 0) {
                    xm_v0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_v0_ctypes = {
    };
    private static final int[] xm_v0_handlers = {
        
    };
    private static int xm_v0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_v0_handlers.length; i += 4) {
            if (pc < xm_v0_handlers[i] || pc >= xm_v0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_v0_handlers[i + 3];
            if (ti < 0 || xm_v0_ctypes[ti].isInstance(obj)) {
                return xm_v0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmV1(int v5i) {
        xm_v1State st = new xm_v1State();
        st.v4o = this;
        st.v5i = v5i;
        xm_v1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_v1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_v1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_v1_run(xm_v1State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v4o).charArray;
                    v0i = 0;
                    pc = 1;
                    v1i = ((LuaStringHelper2) v4o).intValue9;
                    M11: {
                        M6: {
                            if ((v0o == null && v0i == 0)) {
                                break M6;
                            } else {
                                v2i = v1i + 1;
                                pc = 4;
                                v3i = Array.getLength(v0o);
                                if (v2i <= v3i) {
                                    break M11;
                                } else {
                                    break M6;
                                }
                            }
                        }
                        v2i = v1i * 2;
                        v2i = v2i + 1;
                        pc = 8;
                        tmpO = CompilerConstants.realloc((char[]) v0o, v2i);
                        v0o = tmpO;
                        pc = 10;
                        ((LuaStringHelper2) v4o).charArray = (char[]) v0o;
                        break M11;
                    }
                    v5i = (char) v5i;
                    pc = 12;
                    ((char[]) v0o)[v1i] = (char) v5i;
                    v1i = v1i + 1;
                    pc = 14;
                    ((LuaStringHelper2) v4o).intValue9 = v1i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_v1_handler(pc, e);
                if (h < 0) {
                    xm_v1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_v1_ctypes = {
    };
    private static final int[] xm_v1_handlers = {
        
    };
    private static int xm_v1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_v1_handlers.length; i += 4) {
            if (pc < xm_v1_handlers[i] || pc >= xm_v1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_v1_handlers[i + 3];
            if (ti < 0 || xm_v1_ctypes[ti].isInstance(obj)) {
                return xm_v1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmW02(int v6i, int v7i, int v8i, boolean z) {
        xm_w0StateLc st = new xm_w0StateLc();
        st.v5o = this;
        st.v6i = v6i;
        st.v7i = v7i;
        st.v8i = v8i;
        st.v9i = (z ? 1 : 0);
        xm_w0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_w0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_w0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
    }

    private static void xm_w0_run(xm_w0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        int v7i = st.v7i;
        int v8i = st.v8i;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new BlockCount();
                    pc = 2;
                    v1o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    v2i = 3;
                    pc = 4;
                    ((LuaStringHelper2) v5o).handleXmQRun2(v2i);
                    v2i = 259;
                    pc = 6;
                    ((LuaStringHelper2) v5o).handleXmC02(v2i);
                    v2i = 0xffffffff;
                    M15: {
                        if (v9i == 0 && v9o == null) {
                            pc = 13;
                            tmpI = ((LuaValueHelper2) v1o).getXmH0();
                            v3i = tmpI;
                            break M15;
                        } else {
                            v3i = 33;
                            pc = 10;
                            tmpI = ((LuaValueHelper2) v1o).codeAsBx(v3i, v6i, v2i);
                            v3i = tmpI;
                            break M15;
                        }
                    }
                    v4i = 0;
                    pc = 16;
                    ((LuaValueHelper2) v1o).handleXmJ02((BlockCount) v0o, (v4i != 0));
                    pc = 17;
                    ((LuaStringHelper2) v5o).handleXmQRun2(v8i);
                    pc = 18;
                    ((LuaValueHelper2) v1o).handleXmB1(v8i);
                    pc = 19;
                    ((LuaStringHelper2) v5o).runXmSRun();
                    pc = 20;
                    ((LuaValueHelper2) v1o).runXmK0();
                    pc = 21;
                    ((LuaValueHelper2) v1o).handleXmW0(v3i);
                    M24: {
                        if (v9i == 0 && v9o == null) {
                            v9i = 34;
                            pc = 28;
                            tmpI = ((LuaValueHelper2) v1o).codeABC(v9i, v6i, v4i, v8i);
                            pc = 29;
                            ((LuaValueHelper2) v1o).handleXmS02(v7i);
                            v6i = v6i + 2;
                            v8i = 35;
                            break M24;
                        } else {
                            v8i = 32;
                            break M24;
                        }
                    }
                    pc = 24;
                    tmpI = ((LuaValueHelper2) v1o).codeAsBx(v8i, v6i, v2i);
                    v6i = tmpI;
                    v3i = v3i + 1;
                    pc = 34;
                    ((LuaValueHelper2) v1o).handleXmT0(v6i, v3i);
                    pc = 35;
                    ((LuaValueHelper2) v1o).handleXmS02(v7i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_w0_handler(pc, e);
                if (h < 0) {
                    xm_w0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_w0_ctypes = {
    };
    private static final int[] xm_w0_handlers = {
        
    };
    private static int xm_w0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_w0_handlers.length; i += 4) {
            if (pc < xm_w0_handlers[i] || pc >= xm_w0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_w0_handlers[i + 3];
            if (ti < 0 || xm_w0_ctypes[ti].isInstance(obj)) {
                return xm_w0_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmW1() {
        xm_w1State st = new xm_w1State();
        st.v1o = this;
        xm_w1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_w1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_w1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static void xm_w1_run(xm_w1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper2) v1o).intValue6;
                    pc = 1;
                    ((LuaStringHelper2) v1o).handleXmV1(v0i);
                    pc = 2;
                    ((LuaStringHelper2) v1o).runXmH1();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_w1_handler(pc, e);
                if (h < 0) {
                    xm_w1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_w1_ctypes = {
    };
    private static final int[] xm_w1_handlers = {
        
    };
    private static int xm_w1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_w1_handlers.length; i += 4) {
            if (pc < xm_w1_handlers[i] || pc >= xm_w1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_w1_handlers[i + 3];
            if (ti < 0 || xm_w1_ctypes[ti].isInstance(obj)) {
                return xm_w1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmX02(LuaString luaString) {
        xm_x0StateLc st = new xm_x0StateLc();
        st.v6o = this;
        st.v7o = luaString;
        xm_x0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_x0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_x0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
    }

    private static void xm_x0_run(xm_x0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v6o).luaValueHelper22;
                    pc = 2;
                    v1o = new ExpDesc();
                    pc = 3;
                    v2i = ((LuaValueHelper2) v0o).shortValue4;
                    v3o = "(for generator)";
                    pc = 5;
                    ((LuaStringHelper2) v6o).handleXmC1((String) v3o);
                    v3o = "(for state)";
                    pc = 7;
                    ((LuaStringHelper2) v6o).handleXmC1((String) v3o);
                    v3o = "(for control)";
                    pc = 9;
                    ((LuaStringHelper2) v6o).handleXmC1((String) v3o);
                    pc = 10;
                    ((LuaStringHelper2) v6o).handleXmB1((LuaString) v7o);
                    v7i = 4;
                    L12: while (true) {
                        v3i = 44;
                        pc = 13;
                        tmpI = (((LuaStringHelper2) v6o).isXmL1(v3i)) ? 1 : 0;
                        v3i = tmpI;
                        v3o = null;
                        if (v3i == 0 && v3o == null) {
                            v3i = 268;
                            pc = 22;
                            ((LuaStringHelper2) v6o).handleXmC02(v3i);
                            pc = 23;
                            v3i = ((LuaStringHelper2) v6o).intValue7;
                            pc = 24;
                            tmpI = ((LuaStringHelper2) v6o).getXmQ02((ExpDesc) v1o);
                            v4i = tmpI;
                            v5i = 3;
                            pc = 27;
                            ((LuaStringHelper2) v6o).handleXmPRun(v5i, v4i, (ExpDesc) v1o);
                            pc = 28;
                            ((LuaValueHelper2) v0o).handleXmQRun(v5i);
                            v7i = v7i - v5i;
                            v0i = 0;
                            pc = 31;
                            ((LuaStringHelper2) v6o).handleXmW02(v2i, v3i, v7i, (v0i != 0));
                            return;
                        } else {
                            pc = 16;
                            tmpO = ((LuaStringHelper2) v6o).getXmG1();
                            v3o = tmpO;
                            pc = 18;
                            ((LuaStringHelper2) v6o).handleXmB1((LuaString) v3o);
                            v7i = v7i + 1;
                            continue L12;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_x0_handler(pc, e);
                if (h < 0) {
                    xm_x0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_x0_ctypes = {
    };
    private static final int[] xm_x0_handlers = {
        
    };
    private static int xm_x0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_x0_handlers.length; i += 4) {
            if (pc < xm_x0_handlers[i] || pc >= xm_x0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_x0_handlers[i + 3];
            if (ti < 0 || xm_x0_ctypes[ti].isInstance(obj)) {
                return xm_x0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmX1(String v3o) {
        xm_x1State st = new xm_x1State();
        st.v2o = this;
        st.v3o = v3o;
        xm_x1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_x1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_x1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
    }

    private static void xm_x1_run(xm_x1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v2o).luaString32;
                    v1i = 0;
                    pc = 2;
                    ((LexToken) v0o).kind = v1i;
                    pc = 3;
                    ((LuaStringHelper2) v2o).handleXmJ12((String) v3o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_x1_handler(pc, e);
                if (h < 0) {
                    xm_x1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_x1_ctypes = {
    };
    private static final int[] xm_x1_handlers = {
        
    };
    private static int xm_x1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_x1_handlers.length; i += 4) {
            if (pc < xm_x1_handlers[i] || pc >= xm_x1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_x1_handlers[i + 3];
            if (ti < 0 || xm_x1_ctypes[ti].isInstance(obj)) {
                return xm_x1_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmY02(LuaString luaString, int v7i) {
        xm_y0StateLc st = new xm_y0StateLc();
        st.v5o = this;
        st.v6o = luaString;
        st.v7i = v7i;
        xm_y0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_y0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_y0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
    }

    private static void xm_y0_run(xm_y0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        long v3j = st.v3j;
        Object v3o = st.v3o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v5o).luaValueHelper22;
                    pc = 1;
                    v1i = ((LuaValueHelper2) v0o).shortValue4;
                    v2o = "(for index)";
                    pc = 3;
                    ((LuaStringHelper2) v5o).handleXmC1((String) v2o);
                    v2o = "(for limit)";
                    pc = 5;
                    ((LuaStringHelper2) v5o).handleXmC1((String) v2o);
                    v2o = "(for step)";
                    pc = 7;
                    ((LuaStringHelper2) v5o).handleXmC1((String) v2o);
                    pc = 8;
                    ((LuaStringHelper2) v5o).handleXmB1((LuaString) v6o);
                    v6i = 61;
                    pc = 10;
                    ((LuaStringHelper2) v5o).handleXmC02(v6i);
                    pc = 11;
                    tmpI = ((LuaStringHelper2) v5o).getXmP0();
                    v6i = 44;
                    pc = 13;
                    ((LuaStringHelper2) v5o).handleXmC02(v6i);
                    pc = 14;
                    tmpI = ((LuaStringHelper2) v5o).getXmP0();
                    pc = 15;
                    tmpI = (((LuaStringHelper2) v5o).isXmL1(v6i)) ? 1 : 0;
                    v6i = tmpI;
                    v6o = null;
                    v2i = 1;
                    M29: {
                        if (v6i == 0 && v6o == null) {
                            pc = 21;
                            v6i = ((LuaValueHelper2) v0o).shortValue4;
                            v3j = 1L;
                            pc = 23;
                            tmpO = LuaLong.getXmI2(v3j);
                            v3o = tmpO;
                            pc = 25;
                            tmpI = ((LuaValueHelper2) v0o).getXmR0((LuaValue) v3o);
                            v3i = tmpI;
                            pc = 27;
                            tmpI = ((LuaValueHelper2) v0o).codeK(v6i, v3i);
                            pc = 28;
                            ((LuaValueHelper2) v0o).handleXmB1(v2i);
                            break M29;
                        } else {
                            pc = 19;
                            tmpI = ((LuaStringHelper2) v5o).getXmP0();
                            break M29;
                        }
                    }
                    pc = 29;
                    ((LuaStringHelper2) v5o).handleXmW02(v1i, v7i, v2i, (v2i != 0));
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_y0_handler(pc, e);
                if (h < 0) {
                    xm_y0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_y0_ctypes = {
    };
    private static final int[] xm_y0_handlers = {
        
    };
    private static int xm_y0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_y0_handlers.length; i += 4) {
            if (pc < xm_y0_handlers[i] || pc >= xm_y0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_y0_handlers[i + 3];
            if (ti < 0 || xm_y0_ctypes[ti].isInstance(obj)) {
                return xm_y0_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmY1(CompileState v2o, int v3i, InputStream inputStream, LuaString luaString) {
        xm_y1State st = new xm_y1State();
        st.v1o = this;
        st.v2o = v2o;
        st.v3i = v3i;
        st.v4o = inputStream;
        st.v5o = luaString;
        xm_y1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_y1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_y1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        Object v4o;
        Object v5o;
    }

    private static void xm_y1_run(xm_y1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 46;
                    pc = 1;
                    ((LuaStringHelper2) v1o).byteValue = (byte) v0i;
                    pc = 2;
                    ((LuaStringHelper2) v1o).globalsHelperLuaString = (CompileState) v2o;
                    pc = 3;
                    v2o = ((LuaStringHelper2) v1o).luaString33;
                    v0i = 289;
                    pc = 5;
                    ((LexToken) v2o).kind = v0i;
                    pc = 6;
                    ((LuaStringHelper2) v1o).inputStream2 = (InputStream) v4o;
                    v2o = null;
                    pc = 8;
                    ((LuaStringHelper2) v1o).luaValueHelper22 = (LuaValueHelper2) v2o;
                    v2i = 1;
                    pc = 10;
                    ((LuaStringHelper2) v1o).intValue7 = v2i;
                    pc = 11;
                    ((LuaStringHelper2) v1o).intValue8 = v2i;
                    pc = 12;
                    ((LuaStringHelper2) v1o).luaString2 = (LuaString) v5o;
                    pc = 13;
                    v2o = LuaValue.LUA_STRING32;
                    pc = 14;
                    ((LuaStringHelper2) v1o).luaString3 = (LuaString) v2o;
                    v2i = 0;
                    pc = 16;
                    ((LuaStringHelper2) v1o).intValue9 = v2i;
                    pc = 17;
                    ((LuaStringHelper2) v1o).intValue6 = v3i;
                    pc = 18;
                    ((LuaStringHelper2) v1o).runXmB1();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_y1_handler(pc, e);
                if (h < 0) {
                    xm_y1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_y1_ctypes = {
    };
    private static final int[] xm_y1_handlers = {
        
    };
    private static int xm_y1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_y1_handlers.length; i += 4) {
            if (pc < xm_y1_handlers[i] || pc >= xm_y1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_y1_handlers[i + 3];
            if (ti < 0 || xm_y1_ctypes[ti].isInstance(obj)) {
                return xm_y1_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    void handleXmZ02(int v5i) {
        xm_z0StateLc st = new xm_z0StateLc();
        st.v4o = this;
        st.v5i = v5i;
        xm_z0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_z0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_z0StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v5i;
    }

    private static void xm_z0_run(xm_z0StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v4o).luaValueHelper22;
                    pc = 2;
                    v1o = new BlockCount();
                    v2i = 1;
                    pc = 4;
                    ((LuaValueHelper2) v0o).handleXmJ02((BlockCount) v1o, (v2i != 0));
                    pc = 5;
                    ((LuaStringHelper2) v4o).runXmG1();
                    pc = 6;
                    tmpO = ((LuaStringHelper2) v4o).getXmG1();
                    v1o = tmpO;
                    pc = 8;
                    v2o = ((LuaStringHelper2) v4o).luaString32;
                    pc = 9;
                    v2i = ((LexToken) v2o).kind;
                    v2o = null;
                    v3i = 44;
                    v3o = null;
                    M37: {
                        M36: {
                            if ((v2i == v3i && v2o == v3o)) {
                                break M36;
                            } else {
                                v3i = 61;
                                v3o = null;
                                if ((v2i == v3i && v2o == v3o)) {
                                    pc = 34;
                                    ((LuaStringHelper2) v4o).handleXmY02((LuaString) v1o, v5i);
                                    break M37;
                                } else {
                                    v3i = 268;
                                    v3o = null;
                                    if ((v2i == v3i && v2o == v3o)) {
                                        break M36;
                                    } else {
                                        pc = 17;
                                        v1o = new StringBuilder();
                                        v2o = "=";
                                        pc = 19;
                                        tmpO = LuaStringHelper2.getXmMRun(v2o);
                                        v2o = tmpO;
                                        pc = 21;
                                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                                        v2o = " or ";
                                        pc = 23;
                                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                                        v2o = "in";
                                        pc = 25;
                                        tmpO = LuaStringHelper2.getXmMRun(v2o);
                                        v2o = tmpO;
                                        pc = 27;
                                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                                        v2o = " expected";
                                        pc = 29;
                                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                                        pc = 30;
                                        tmpO = ((StringBuilder) v1o).toString();
                                        v1o = tmpO;
                                        pc = 32;
                                        ((LuaStringHelper2) v4o).handleXmJ12((String) v1o);
                                        break M37;
                                    }
                                }
                            }
                        }
                        pc = 36;
                        ((LuaStringHelper2) v4o).handleXmX02((LuaString) v1o);
                        break M37;
                    }
                    v1i = 262;
                    v2i = 264;
                    pc = 39;
                    ((LuaStringHelper2) v4o).handleXmZRun2(v1i, v2i, v5i);
                    pc = 40;
                    ((LuaValueHelper2) v0o).runXmK0();
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_z0_handler(pc, e);
                if (h < 0) {
                    xm_z0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_z0_ctypes = {
    };
    private static final int[] xm_z0_handlers = {
        
    };
    private static int xm_z0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_z0_handlers.length; i += 4) {
            if (pc < xm_z0_handlers[i] || pc >= xm_z0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_z0_handlers[i + 3];
            if (ti < 0 || xm_z0_ctypes[ti].isInstance(obj)) {
                return xm_z0_handlers[i + 2];
            }
        }
        return -1;
    }

    /* ------------------------------------------------------------- *
     *  .method z1(Lgg_g/g$k;)V
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    void handleXmZ1(ExpDesc v7o) {
        xm_z1State st = new xm_z1State();
        st.v6o = this;
        st.v7o = v7o;
        xm_z1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_z1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_z1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
    }

    private static void xm_z1_run(xm_z1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaStringHelper2) v6o).luaString32;
                    pc = 1;
                    v1i = ((LexToken) v0o).kind;
                    v1o = null;
                    v2i = 123;
                    v2o = null;
                    if ((v1i == v2i && v1o == v2o)) {
                        pc = 73;
                        ((LuaStringHelper2) v6o).handleXmI03((ExpDesc) v7o);
                        return;
                    } else {
                        v2i = 263;
                        v2o = null;
                        v3i = 0;
                        M71: {
                            M61: {
                                if ((v1i == v2i && v1o == v2o)) {
                                    v0i = 3;
                                    break M61;
                                } else {
                                    v2i = 265;
                                    v2o = null;
                                    if ((v1i == v2i && v1o == v2o)) {
                                        pc = 65;
                                        ((LuaStringHelper2) v6o).runXmG1();
                                        pc = 66;
                                        v0i = ((LuaStringHelper2) v6o).intValue7;
                                        pc = 67;
                                        ((LuaStringHelper2) v6o).handleXmURun((ExpDesc) v7o, (v3i != 0), v0i);
                                        return;
                                    } else {
                                        v2i = 270;
                                        v2o = null;
                                        v4i = 1;
                                        if ((v1i == v2i && v1o == v2o)) {
                                            pc = 63;
                                            ((ExpDesc) v7o).init(v4i, v3i);
                                            break M71;
                                        } else {
                                            v2i = 276;
                                            v2o = null;
                                            if ((v1i == v2i && v1o == v2o)) {
                                                v0i = 2;
                                                break M61;
                                            } else {
                                                v2i = 281;
                                                v2o = null;
                                                if ((v1i == v2i && v1o == v2o)) {
                                                    pc = 34;
                                                    v0o = ((LuaStringHelper2) v6o).luaValueHelper22;
                                                    pc = 35;
                                                    v1o = ((LuaValueHelper2) v0o).luaStringHelper4;
                                                    pc = 36;
                                                    v1i = ((LuaStringHelper4) v1o).intValue13;
                                                    v1o = null;
                                                    M41: {
                                                        if (v1i == 0 && v1o == null) {
                                                            v1i = 0;
                                                            break M41;
                                                        } else {
                                                            v1i = 1;
                                                            break M41;
                                                        }
                                                    }
                                                    pc = 42;
                                                    v2o = new StringBuilder();
                                                    v5o = "cannot use ";
                                                    pc = 44;
                                                    tmpO = ((StringBuilder) v2o).append((String) v5o);
                                                    v5o = "...";
                                                    pc = 46;
                                                    tmpO = LuaStringHelper2.getXmMRun(v5o);
                                                    v5o = tmpO;
                                                    pc = 48;
                                                    tmpO = ((StringBuilder) v2o).append((String) v5o);
                                                    v5o = " outside a vararg function";
                                                    pc = 50;
                                                    tmpO = ((StringBuilder) v2o).append((String) v5o);
                                                    pc = 51;
                                                    tmpO = ((StringBuilder) v2o).toString();
                                                    v2o = tmpO;
                                                    pc = 53;
                                                    ((LuaStringHelper2) v6o).handleXmXRun2((v1i != 0), (String) v2o);
                                                    v1i = 38;
                                                    pc = 55;
                                                    tmpI = ((LuaValueHelper2) v0o).codeABC(v1i, v3i, v4i, v3i);
                                                    v0i = tmpI;
                                                    v1i = 13;
                                                    pc = 58;
                                                    ((ExpDesc) v7o).init(v1i, v0i);
                                                    break M71;
                                                } else {
                                                    v2i = 290;
                                                    v2o = null;
                                                    if ((v1i == v2i && v1o == v2o)) {
                                                        v0i = 5;
                                                        pc = 27;
                                                        ((ExpDesc) v7o).init(v0i, v3i);
                                                        pc = 28;
                                                        v7o = ((ExpDesc) v7o).value;
                                                        pc = 29;
                                                        v0o = ((LuaStringHelper2) v6o).luaString32;
                                                        pc = 30;
                                                        v0o = ((LexToken) v0o).semInfo;
                                                        pc = 31;
                                                        v0o = ((SemInfo) v0o).numberValue;
                                                        pc = 32;
                                                        ((ExpDescValue) v7o).setNumberValue((LuaValue) v0o);
                                                        break M71;
                                                    } else {
                                                        v2i = 293;
                                                        v2o = null;
                                                        if ((v1i == v2i && v1o == v2o)) {
                                                            pc = 22;
                                                            v0o = ((LexToken) v0o).semInfo;
                                                            pc = 23;
                                                            v0o = ((SemInfo) v0o).stringValue;
                                                            pc = 24;
                                                            ((LuaStringHelper2) v6o).handleXmG02((ExpDesc) v7o, (LuaString) v0o);
                                                            break M71;
                                                        } else {
                                                            pc = 20;
                                                            ((LuaStringHelper2) v6o).handleXmI12((ExpDesc) v7o);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            pc = 61;
                            ((ExpDesc) v7o).init(v0i, v3i);
                            break M71;
                        }
                        pc = 71;
                        ((LuaStringHelper2) v6o).runXmG1();
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_z1_handler(pc, e);
                if (h < 0) {
                    xm_z1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_z1_ctypes = {
    };
    private static final int[] xm_z1_handlers = {
        
    };
    private static int xm_z1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_z1_handlers.length; i += 4) {
            if (pc < xm_z1_handlers[i] || pc >= xm_z1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_z1_handlers[i + 3];
            if (ti < 0 || xm_z1_ctypes[ti].isInstance(obj)) {
                return xm_z1_handlers[i + 2];
            }
        }
        return -1;
    }

    static class LexToken {

        int kind;

        final SemInfo semInfo;

        private LexToken() {
            this.semInfo = new SemInfo(null);
        }

        LexToken(LexStateAccessTag accessTag) {
            this();
        }

        // Translated state machine (dex: public a(Lgg_g/g$i;)V); original bytecode is overlaid at build time (tools/overlay).
        public void handleXmARun(LexToken v3o) {
            xm_aState st = new xm_aState();
            st.v2o = this;
            st.v3o = v3o;
            xm_a_run(st);
        }

        @SuppressWarnings("unchecked")
        private static <T extends Throwable> void xm_a_rethrow(Throwable t) throws T {
            throw (T) t;
        }

        private static final class xm_aState {
            int intValue;
            int resultI;
            long resultJ;
            double resultD;
            Object resultO;
            int tmpI;
            long tmpJ;
            double tmpD;
            Object tmpO;
            Throwable throwable;
            int v0i;
            long v0j;
            Object v0o;
            double v0d;
            int v1i;
            long v1j;
            Object v1o;
            double v1d;
            Object v2o;
            int v3i;
            long v3j;
            Object v3o;
            double v3d;
        }

        private static void xm_a_run(xm_aState st) {
            int pc = st.intValue;
            Throwable throwable = st.throwable;
            int v0i = st.v0i;
            Object v0o = st.v0o;
            Object v1o = st.v1o;
            Object v2o = st.v2o;
            Object v3o = st.v3o;
            while (true) {
                try {
                switch (pc) {
                    default: {
                        pc = 0;
                        v0i = ((LexToken) v3o).kind;
                        pc = 1;
                        ((LexToken) v2o).kind = v0i;
                        pc = 2;
                        v0o = ((LexToken) v2o).semInfo;
                        pc = 3;
                        v3o = ((LexToken) v3o).semInfo;
                        pc = 4;
                        v1o = ((SemInfo) v3o).numberValue;
                        pc = 5;
                        ((SemInfo) v0o).numberValue = (LuaValue) v1o;
                        pc = 6;
                        v3o = ((SemInfo) v3o).stringValue;
                        pc = 7;
                        ((SemInfo) v0o).stringValue = (LuaString) v3o;
                        return;
                    }
                }
                } catch (Throwable e) {
                    int h = xm_a_handler(pc, e);
                    if (h < 0) {
                        xm_a_rethrow(e);
                    }
                    throwable = e;
                    pc = h;
                }
            }
        }

        private static final Class<?>[] xm_a_ctypes = {
        };
        private static final int[] xm_a_handlers = {
        
        };
        private static int xm_a_handler(int pc, Throwable obj) {
            for (int i = 0; i < xm_a_handlers.length; i += 4) {
                if (pc < xm_a_handlers[i] || pc >= xm_a_handlers[i + 1]) {
                    continue;
                }
                int ti = xm_a_handlers[i + 3];
                if (ti < 0 || xm_a_ctypes[ti].isInstance(obj)) {
                    return xm_a_handlers[i + 2];
                }
            }
            return -1;
        }
    }

    static class LhsAssign {

        LhsAssign prev;

        ExpDesc target = new ExpDesc();

        LhsAssign() {
        }
    }

    static class OperatorPriority {

        final byte byteValue;

        final byte byteValue2;

        public OperatorPriority(int left, int right) {
            this.byteValue = (byte) left;
            this.byteValue2 = (byte) right;
        }
    }

}
