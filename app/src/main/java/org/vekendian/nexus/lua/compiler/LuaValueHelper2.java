package org.vekendian.nexus.lua.compiler;


import java.lang.reflect.Array;
import java.util.Hashtable;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.SubstringHelper;
import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;


public class LuaValueHelper2 extends CompilerConstants {

    LuaStringHelper4 luaStringHelper4;

    Hashtable hashtable;

    LuaValueHelper2 luaValueHelper2;

    LuaStringHelper2 luaStringHelper2;

    BlockCount luaValueXmTo;

    int intValue;
    int intValue2;
    IntPtr helperE;
    int intValue3;
    int intValue4;
    int intValue5;
    short shortValue;
    short shortValue2;
    short shortValue3;
    short shortValue4;

    public LuaValueHelper2() {
    }

    static int getXmK1(LuaValueHelper2 v2o, LuaString luaString, ExpDesc v4o, int v5i) {
        xm_k1State st = new xm_k1State();
        st.v2o = v2o;
        st.v3o = luaString;
        st.v4o = v4o;
        st.v5i = v5i;
        return xm_k1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k1State {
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

    private static int xm_k1_run(xm_k1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    if ((v2o != null || v2i != 0)) {
                        pc = 3;
                        tmpI = ((LuaValueHelper2) v2o).getXmE1((LuaString) v3o);
                        v1i = tmpI;
                        if (v1i < 0) {
                            pc = 11;
                            tmpI = ((LuaValueHelper2) v2o).getXmD1((LuaString) v3o);
                            v5i = tmpI;
                            M21: {
                                if (v5i >= 0) {
                                    break M21;
                                } else {
                                    pc = 14;
                                    v5o = ((LuaValueHelper2) v2o).luaValueHelper2;
                                    pc = 15;
                                    tmpI = LuaValueHelper2.getXmK1((LuaValueHelper2) v5o, (LuaString) v3o, (ExpDesc) v4o, v0i);
                                    v5i = tmpI;
                                    v5o = null;
                                    if (v5i != 0 || v5o != null) {
                                        pc = 19;
                                        tmpI = ((LuaValueHelper2) v2o).getXmO0((LuaString) v3o, (ExpDesc) v4o);
                                        v5i = tmpI;
                                        break M21;
                                    } else {
                                        resultI = v0i;
                                        return resultI;
                                    }
                                }
                            }
                            v2i = 8;
                            pc = 22;
                            ((ExpDesc) v4o).init(v2i, v5i);
                            resultI = v2i;
                            return resultI;
                        } else {
                            v3i = 7;
                            pc = 7;
                            ((ExpDesc) v4o).init(v3i, v1i);
                            M10: {
                                if (v5i != 0 || v5o != null) {
                                    break M10;
                                } else {
                                    pc = 9;
                                    ((LuaValueHelper2) v2o).handleXmL0(v1i);
                                    break M10;
                                }
                            }
                            resultI = v3i;
                            return resultI;
                        }
                    } else {
                        resultI = v0i;
                        return resultI;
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

    static boolean isXmN1(int v1i) {
        xm_n1State st = new xm_n1State();
        st.v1i = v1i;
        return xm_n1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_n1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_n1State {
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

    private static boolean xm_n1_run(xm_n1State st) {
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
                    v0i = 6;
                    v0o = null;
                    M8: {
                        M7: {
                            if ((v1i == v0i && v1o == v0o)) {
                                break M7;
                            } else {
                                v0i = 7;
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

    LocalVariableInfo getXmA0(int v3i) {
        xm_A0State st = new xm_A0State();
        st.v2o = this;
        st.v3i = v3i;
        return xm_A0_run(st);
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static LocalVariableInfo xm_A0_run(xm_A0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v2o).luaStringHelper2;
                    pc = 1;
                    v0o = ((LuaStringHelper2) v0o).luaStringXmTo;
                    pc = 2;
                    v0o = ((DynData) v0o).activeVars;
                    pc = 3;
                    v1i = ((LuaValueHelper2) v2o).intValue5;
                    v1i = v1i + v3i;
                    pc = 5;
                    v3o = ((Object[]) v0o)[v1i];
                    pc = 6;
                    v3i = ((VarDesc) v3o).shortValue;
                    pc = 7;
                    v0i = ((LuaValueHelper2) v2o).shortValue;
                    M12: {
                        if (v3i >= v0i) {
                            v0i = 0;
                            break M12;
                        } else {
                            v0i = 1;
                            break M12;
                        }
                    }
                    pc = 12;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 13;
                    v0o = ((LuaValueHelper2) v2o).luaStringHelper4;
                    pc = 14;
                    v0o = ((LuaStringHelper4) v0o).luaStringHelperArray;
                    pc = 15;
                    v3o = ((Object[]) v0o)[v3i];
                    resultO = v3o;
                    return (LocalVariableInfo) resultO;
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

    void handleXmB0(ExpDesc v5o) {
        xm_B0State st = new xm_B0State();
        st.v4o = this;
        st.v5o = v5o;
        xm_B0_run(st);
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

    private static void xm_B0_run(xm_B0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v4o).handleXmI0((ExpDesc) v5o);
                    pc = 1;
                    v0i = ((ExpDesc) v5o).kind;
                    v0o = null;
                    v1i = 0xffffffff;
                    v2i = 1;
                    v2o = null;
                    M16: {
                        M15: {
                            if ((v0i == v2i && v0o == v2o)) {
                                break M15;
                            } else {
                                v3i = 3;
                                v3o = null;
                                if ((v0i == v3i && v0o == v3o)) {
                                    break M15;
                                } else {
                                    v3i = 10;
                                    v3o = null;
                                    if ((v0i == v3i && v0o == v3o)) {
                                        pc = 12;
                                        v0o = ((ExpDesc) v5o).value;
                                        pc = 13;
                                        v0i = ((ExpDescValue) v0o).info;
                                        break M16;
                                    } else {
                                        pc = 9;
                                        tmpI = ((LuaValueHelper2) v4o).getXmI0((ExpDesc) v5o, v2i);
                                        v0i = tmpI;
                                        break M16;
                                    }
                                }
                            }
                        }
                        v0i = 0xffffffff;
                        break M16;
                    }
                    pc = 16;
                    v2o = ((ExpDesc) v5o).trueJumps;
                    pc = 17;
                    ((LuaValueHelper2) v4o).handleXmC02((IntPtr) v2o, v0i);
                    pc = 18;
                    v0o = ((ExpDesc) v5o).falseJumps;
                    pc = 19;
                    v0i = ((IntPtr) v0o).intValue;
                    pc = 20;
                    ((LuaValueHelper2) v4o).handleXmW0(v0i);
                    pc = 21;
                    v5o = ((ExpDesc) v5o).falseJumps;
                    pc = 22;
                    ((IntPtr) v5o).intValue = v1i;
                    return;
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

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    void handleXmC0(ExpDesc v4o) {
        xm_C0State st = new xm_C0State();
        st.v3o = this;
        st.v4o = v4o;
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
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_C0_run(xm_C0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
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
                    ((LuaValueHelper2) v3o).handleXmI0((ExpDesc) v4o);
                    pc = 1;
                    v0i = ((ExpDesc) v4o).kind;
                    v0o = null;
                    v1i = 2;
                    v1o = null;
                    v2i = 0xffffffff;
                    M20: {
                        M19: {
                            if ((v0i == v1i && v0o == v1o)) {
                                break M19;
                            } else {
                                v1i = 10;
                                v1o = null;
                                if ((v0i == v1i && v0o == v1o)) {
                                    pc = 15;
                                    ((LuaValueHelper2) v3o).handleXmG0((ExpDesc) v4o);
                                    pc = 16;
                                    v0o = ((ExpDesc) v4o).value;
                                    pc = 17;
                                    v0i = ((ExpDescValue) v0o).info;
                                    break M20;
                                } else {
                                    v1i = 4;
                                    v1o = null;
                                    if ((v0i == v1i && v0o == v1o)) {
                                        break M19;
                                    } else {
                                        v1i = 5;
                                        v1o = null;
                                        if ((v0i == v1i && v0o == v1o)) {
                                            break M19;
                                        } else {
                                            v0i = 0;
                                            pc = 12;
                                            tmpI = ((LuaValueHelper2) v3o).getXmI0((ExpDesc) v4o, v0i);
                                            v0i = tmpI;
                                            break M20;
                                        }
                                    }
                                }
                            }
                        }
                        v0i = 0xffffffff;
                        break M20;
                    }
                    pc = 20;
                    v1o = ((ExpDesc) v4o).falseJumps;
                    pc = 21;
                    ((LuaValueHelper2) v3o).handleXmC02((IntPtr) v1o, v0i);
                    pc = 22;
                    v0o = ((ExpDesc) v4o).trueJumps;
                    pc = 23;
                    v0i = ((IntPtr) v0o).intValue;
                    pc = 24;
                    ((LuaValueHelper2) v3o).handleXmW0(v0i);
                    pc = 25;
                    v4o = ((ExpDesc) v4o).trueJumps;
                    pc = 26;
                    ((IntPtr) v4o).intValue = v2i;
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

    boolean isXmD0(int v2i) {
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

    private static boolean xm_D0_run(xm_D0State st) {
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

    void handleXmE0(ExpDesc v3o, ExpDesc v4o) {
        xm_E0State st = new xm_E0State();
        st.v2o = this;
        st.v3o = v3o;
        st.v4o = v4o;
        xm_E0_run(st);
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
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_E0_run(xm_E0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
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
                    pc = 0;
                    v0o = ((ExpDesc) v3o).value;
                    pc = 1;
                    v1i = ((ExpDescValue) v0o).info;
                    v1i = (short) v1i;
                    pc = 3;
                    ((ExpDescValue) v0o).indexTable = (short) v1i;
                    pc = 4;
                    tmpI = ((LuaValueHelper2) v2o).getXmL0((ExpDesc) v4o);
                    v4i = tmpI;
                    v4i = (short) v4i;
                    pc = 7;
                    ((ExpDescValue) v0o).indexKey = (short) v4i;
                    pc = 8;
                    v4i = ((ExpDesc) v3o).kind;
                    v4o = null;
                    v0i = 8;
                    v0o = null;
                    M18: {
                        M17: {
                            if ((v4i == v0i && v4o == v0o)) {
                                break M17;
                            } else {
                                pc = 11;
                                tmpI = (LuaValueHelper2.isXmN1(v4i)) ? 1 : 0;
                                v4i = tmpI;
                                v4o = null;
                                if (v4i == 0 && v4o == null) {
                                    v4i = 0;
                                    break M18;
                                } else {
                                    break M17;
                                }
                            }
                        }
                        v4i = 1;
                        break M18;
                    }
                    pc = 18;
                    CompilerConstants.compilerAssert((v4i != 0));
                    pc = 19;
                    v4o = ((ExpDesc) v3o).value;
                    pc = 20;
                    v1i = ((ExpDesc) v3o).kind;
                    v1o = null;
                    M24: {
                        if ((v1i != v0i || v1o != v0o)) {
                            v0i = 7;
                            break M24;
                        } else {
                            break M24;
                        }
                    }
                    v0i = (short) v0i;
                    pc = 25;
                    ((ExpDescValue) v4o).indexTableKind = (short) v0i;
                    v4i = 9;
                    pc = 27;
                    ((ExpDesc) v3o).kind = v4i;
                    return;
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    void handleXmF0(int v1i, ExpDesc v2o) {
        xm_F0State st = new xm_F0State();
        st.v0o = this;
        st.v1i = v1i;
        st.v2o = v2o;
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
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static void xm_F0_run(xm_F0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M14: {
                        M2: {
                            M10: {
                                switch (v1i) {
                                    case 0: {
                                        break M10;
                                    }
                                    case 1: {
                                        break M10;
                                    }
                                    case 2: {
                                        break M10;
                                    }
                                    case 3: {
                                        break M10;
                                    }
                                    case 4: {
                                        break M10;
                                    }
                                    case 5: {
                                        break M10;
                                    }
                                    case 6: {
                                        pc = 8;
                                        ((LuaValueHelper2) v0o).handleXmO0((ExpDesc) v2o);
                                        break M14;
                                    }
                                    default: {
                                        switch (v1i) {
                                            case 13: {
                                                pc = 6;
                                                ((LuaValueHelper2) v0o).handleXmC0((ExpDesc) v2o);
                                                break M14;
                                            }
                                            case 14: {
                                                pc = 4;
                                                ((LuaValueHelper2) v0o).handleXmB0((ExpDesc) v2o);
                                                break M14;
                                            }
                                            case 15: {
                                                break M10;
                                            }
                                            case 16: {
                                                break M10;
                                            }
                                            case 17: {
                                                break M10;
                                            }
                                            case 18: {
                                                break M10;
                                            }
                                            case 19: {
                                                break M10;
                                            }
                                            case 20: {
                                                break M10;
                                            }
                                            default: {
                                                break M2;
                                            }
                                        }
                                    }
                                }
                            }
                            pc = 10;
                            tmpI = (((ExpDesc) v2o).isNumeral()) ? 1 : 0;
                            v1i = tmpI;
                            v1o = null;
                            if (v1i != 0 || v1o != null) {
                                break M14;
                            } else {
                                break M2;
                            }
                        }
                        pc = 2;
                        tmpI = ((LuaValueHelper2) v0o).getXmL0((ExpDesc) v2o);
                        break M14;
                    }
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

    void handleXmG0(ExpDesc v5o) {
        xm_G0State st = new xm_G0State();
        st.v4o = this;
        st.v5o = v5o;
        xm_G0_run(st);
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

    private static void xm_G0_run(xm_G0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v5o = ((ExpDesc) v5o).value;
                    pc = 1;
                    v5i = ((ExpDescValue) v5o).info;
                    pc = 2;
                    tmpO = ((LuaValueHelper2) v4o).getXmY0(v5i);
                    v5o = tmpO;
                    pc = 4;
                    tmpI = ((InstructionPtr) v5o).get();
                    v0i = tmpI;
                    pc = 6;
                    tmpI = SubstringHelper.getI(v0i);
                    v0i = tmpI;
                    pc = 8;
                    tmpI = (SubstringHelper.isR(v0i)) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0;
                    M28: {
                        M27: {
                            if (v0i == 0 && v0o == null) {
                                break M27;
                            } else {
                                pc = 13;
                                tmpI = ((InstructionPtr) v5o).get();
                                v0i = tmpI;
                                pc = 15;
                                tmpI = SubstringHelper.getI(v0i);
                                v0i = tmpI;
                                v0o = null;
                                v3i = 28;
                                v3o = null;
                                if ((v0i == v3i && v0o == v3o)) {
                                    break M27;
                                } else {
                                    pc = 19;
                                    tmpI = ((InstructionPtr) v5o).get();
                                    v0i = tmpI;
                                    pc = 21;
                                    tmpI = SubstringHelper.getI(v0i);
                                    v0i = tmpI;
                                    v0o = null;
                                    v3i = 27;
                                    v3o = null;
                                    if ((v0i == v3i && v0o == v3o)) {
                                        break M27;
                                    } else {
                                        v0i = 1;
                                        break M28;
                                    }
                                }
                            }
                        }
                        v0i = 0;
                        break M28;
                    }
                    pc = 28;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 29;
                    tmpI = ((InstructionPtr) v5o).get();
                    v0i = tmpI;
                    pc = 31;
                    tmpI = SubstringHelper.getC(v0i);
                    v0i = tmpI;
                    v0o = null;
                    M36: {
                        if (v0i == 0 && v0o == null) {
                            v1i = 1;
                            break M36;
                        } else {
                            break M36;
                        }
                    }
                    pc = 36;
                    CompilerConstants.setArgA((InstructionPtr) v5o, v1i);
                    return;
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

    int getXmH0() {
        xm_H0State st = new xm_H0State();
        st.v5o = this;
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

    private static int xm_H0_run(xm_H0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v5o).helperE;
                    pc = 1;
                    v1i = ((IntPtr) v0o).intValue;
                    v2i = 0xffffffff;
                    pc = 3;
                    ((IntPtr) v0o).intValue = v2i;
                    v3i = 23;
                    v4i = 0;
                    pc = 7;
                    tmpI = ((LuaValueHelper2) v5o).codeAsBx(v3i, v4i, v2i);
                    v2i = tmpI;
                    pc = 9;
                    v0o = new IntPtr(v2i);
                    pc = 10;
                    ((LuaValueHelper2) v5o).handleXmC02((IntPtr) v0o, v1i);
                    pc = 11;
                    v0i = ((IntPtr) v0o).intValue;
                    resultI = v0i;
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

    int getXmI0(ExpDesc v4o, int v5i) {
        xm_I0State st = new xm_I0State();
        st.v3o = this;
        st.v4o = v4o;
        st.v5i = v5i;
        return xm_I0_run(st);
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static int xm_I0_run(xm_I0State st) {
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
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ExpDesc) v4o).kind;
                    v0o = null;
                    v1i = 11;
                    v1o = null;
                    M22: {
                        if ((v0i != v1i || v0o != v1o)) {
                            break M22;
                        } else {
                            pc = 3;
                            tmpI = ((LuaValueHelper2) v3o).getXmV0((ExpDesc) v4o);
                            v0i = tmpI;
                            pc = 5;
                            tmpI = SubstringHelper.getI(v0i);
                            v1i = tmpI;
                            v1o = null;
                            v2i = 20;
                            v2o = null;
                            if ((v1i != v2i || v1o != v2o)) {
                                break M22;
                            } else {
                                pc = 9;
                                v4i = ((LuaValueHelper2) v3o).intValue;
                                v1i = 1;
                                v4i = v4i - v1i;
                                pc = 12;
                                ((LuaValueHelper2) v3o).intValue = v4i;
                                pc = 13;
                                tmpI = SubstringHelper.getE(v0i);
                                v4i = tmpI;
                                v0i = 0;
                                M18: {
                                    if (v5i == 0 && v5o == null) {
                                        break M18;
                                    } else {
                                        v1i = 0;
                                        break M18;
                                    }
                                }
                                v5i = 27;
                                pc = 19;
                                tmpI = ((LuaValueHelper2) v3o).getXmD0(v5i, v4i, v0i, v1i);
                                v4i = tmpI;
                                resultI = v4i;
                                return resultI;
                            }
                        }
                    }
                    pc = 22;
                    ((LuaValueHelper2) v3o).handleXmF02((ExpDesc) v4o);
                    pc = 23;
                    ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v4o);
                    pc = 24;
                    v4o = ((ExpDesc) v4o).value;
                    pc = 25;
                    v4i = ((ExpDescValue) v4o).info;
                    v0i = 28;
                    v1i = 255;
                    pc = 28;
                    tmpI = ((LuaValueHelper2) v3o).getXmD0(v0i, v1i, v4i, v5i);
                    v4i = tmpI;
                    resultI = v4i;
                    return resultI;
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

    void handleXmJ0(ConsControl v4o) {
        xm_J0State st = new xm_J0State();
        st.v3o = this;
        st.v4o = v4o;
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

    private static void xm_J0_run(xm_J0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ConsControl) v4o).pendingStore;
                    v0o = null;
                    if (v0i != 0 || v0o != null) {
                        pc = 3;
                        v0o = ((ConsControl) v4o).lastItem;
                        pc = 4;
                        v0i = ((ExpDesc) v0o).kind;
                        pc = 5;
                        tmpI = (((LuaValueHelper2) v3o).isXmD0(v0i)) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        M30: {
                            if (v0i == 0 && v0o == null) {
                                pc = 20;
                                v0o = ((ConsControl) v4o).lastItem;
                                pc = 21;
                                v1i = ((ExpDesc) v0o).kind;
                                v1o = null;
                                M24: {
                                    if (v1i == 0 && v1o == null) {
                                        break M24;
                                    } else {
                                        pc = 23;
                                        ((LuaValueHelper2) v3o).handleXmO0((ExpDesc) v0o);
                                        break M24;
                                    }
                                }
                                pc = 24;
                                v0o = ((ConsControl) v4o).table;
                                pc = 25;
                                v0o = ((ExpDesc) v0o).value;
                                pc = 26;
                                v0i = ((ExpDescValue) v0o).info;
                                pc = 27;
                                v1i = ((ConsControl) v4o).arrayCount;
                                pc = 28;
                                v4i = ((ConsControl) v4o).pendingStore;
                                pc = 29;
                                ((LuaValueHelper2) v3o).handleXmG1(v0i, v1i, v4i);
                                break M30;
                            } else {
                                pc = 8;
                                v0o = ((ConsControl) v4o).lastItem;
                                pc = 9;
                                ((LuaValueHelper2) v3o).handleXmH1((ExpDesc) v0o);
                                pc = 10;
                                v0o = ((ConsControl) v4o).table;
                                pc = 11;
                                v0o = ((ExpDesc) v0o).value;
                                pc = 12;
                                v0i = ((ExpDescValue) v0o).info;
                                pc = 13;
                                v1i = ((ConsControl) v4o).arrayCount;
                                v2i = 0xffffffff;
                                pc = 15;
                                ((LuaValueHelper2) v3o).handleXmG1(v0i, v1i, v2i);
                                pc = 16;
                                v0i = ((ConsControl) v4o).arrayCount;
                                v0i = v0i + 0xffffffff;
                                pc = 18;
                                ((ConsControl) v4o).arrayCount = v0i;
                                break M30;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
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

    void runXmK0() {
        xm_K0State st = new xm_K0State();
        st.v5o = this;
        xm_K0_run(st);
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

    private static void xm_K0_run(xm_K0State st) {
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
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v5o).luaValueXmTo;
                    pc = 1;
                    v1o = ((BlockCount) v0o).previous;
                    v1i = 0;
                    M10: {
                        if ((v1o == null && v1i == 0)) {
                            break M10;
                        } else {
                            pc = 3;
                            v1i = (((BlockCount) v0o).hasUpvalue ? 1 : 0);
                            v1o = null;
                            if (v1i == 0 && v1o == null) {
                                break M10;
                            } else {
                                pc = 5;
                                tmpI = ((LuaValueHelper2) v5o).getXmH0();
                                v1i = tmpI;
                                pc = 7;
                                v2i = ((BlockCount) v0o).activeLocalCount;
                                pc = 8;
                                ((LuaValueHelper2) v5o).handleXmS0(v1i, v2i);
                                pc = 9;
                                ((LuaValueHelper2) v5o).handleXmW0(v1i);
                                break M10;
                            }
                        }
                    }
                    pc = 10;
                    v1i = (((BlockCount) v0o).isLoop ? 1 : 0);
                    v1o = null;
                    M14: {
                        if (v1i == 0 && v1o == null) {
                            break M14;
                        } else {
                            pc = 12;
                            v1o = ((LuaValueHelper2) v5o).luaStringHelper2;
                            pc = 13;
                            ((LuaStringHelper2) v1o).runXmVRun();
                            break M14;
                        }
                    }
                    pc = 14;
                    v1o = ((BlockCount) v0o).previous;
                    pc = 15;
                    ((LuaValueHelper2) v5o).luaValueXmTo = (BlockCount) v1o;
                    pc = 16;
                    v1i = ((BlockCount) v0o).activeLocalCount;
                    pc = 17;
                    ((LuaValueHelper2) v5o).handleXmA1(v1i);
                    pc = 18;
                    v1i = ((BlockCount) v0o).activeLocalCount;
                    v1o = null;
                    pc = 19;
                    v2i = ((LuaValueHelper2) v5o).shortValue2;
                    v2o = null;
                    M24: {
                        if ((v1i != v2i || v1o != v2o)) {
                            v1i = 0;
                            break M24;
                        } else {
                            v1i = 1;
                            break M24;
                        }
                    }
                    pc = 24;
                    CompilerConstants.compilerAssert((v1i != 0));
                    pc = 25;
                    v1i = ((LuaValueHelper2) v5o).shortValue2;
                    pc = 26;
                    ((LuaValueHelper2) v5o).shortValue4 = (short) v1i;
                    pc = 27;
                    v1o = ((LuaValueHelper2) v5o).luaStringHelper2;
                    pc = 28;
                    v2o = ((LuaStringHelper2) v1o).luaStringXmTo;
                    pc = 29;
                    v3i = ((BlockCount) v0o).firstLabel;
                    pc = 30;
                    ((DynData) v2o).labelCount = v3i;
                    pc = 31;
                    v3o = ((BlockCount) v0o).previous;
                    v3i = 0;
                    M41: {
                        if ((v3o == null && v3i == 0)) {
                            pc = 35;
                            v3i = ((BlockCount) v0o).firstGoto;
                            pc = 36;
                            v4i = ((DynData) v2o).pendingGotoCount;
                            if (v3i >= v4i) {
                                break M41;
                            } else {
                                pc = 38;
                                v2o = ((DynData) v2o).pendingGotos;
                                pc = 39;
                                v2o = ((Object[]) v2o)[v3i];
                                pc = 40;
                                ((LuaStringHelper2) v1o).handleXmO12((LabelDesc) v2o, (LuaValueHelper2) v5o, (BlockCount) v0o);
                                break M41;
                            }
                        } else {
                            pc = 33;
                            ((LuaValueHelper2) v5o).handleXmM0((BlockCount) v0o);
                            break M41;
                        }
                    }
                    return;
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

    void handleXmL0(int v3i) {
        xm_L0State st = new xm_L0State();
        st.v2o = this;
        st.v3i = v3i;
        xm_L0_run(st);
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_L0_run(xm_L0State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v2o).luaValueXmTo;
                    L1: while (true) {
                        pc = 1;
                        v1i = ((BlockCount) v0o).activeLocalCount;
                        if (v1i <= v3i) {
                            v3i = 1;
                            pc = 6;
                            ((BlockCount) v0o).hasUpvalue = (v3i != 0);
                            return;
                        } else {
                            pc = 3;
                            v0o = ((BlockCount) v0o).previous;
                            continue L1;
                        }
                    }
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

    int getXmMRun(LuaValue luaValue) {
        xm_MState st = new xm_MState();
        st.v5o = this;
        st.v6o = luaValue;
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

    private static int xm_M_run(xm_MState st) {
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
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v5o).hashtable;
                    v0i = 0;
                    M13: {
                        if ((v0o != null || v0i != 0)) {
                            pc = 6;
                            tmpO = ((Hashtable) v0o).get(v6o);
                            v1o = tmpO;
                            pc = 8;
                            v1o = (Integer) v1o;
                            v1i = 0;
                            if ((v1o == null && v1i == 0)) {
                                break M13;
                            } else {
                                pc = 10;
                                tmpI = ((Integer) v1o).intValue();
                                v6i = tmpI;
                                resultI = v6i;
                                return resultI;
                            }
                        } else {
                            pc = 3;
                            v0o = new Hashtable();
                            pc = 4;
                            ((LuaValueHelper2) v5o).hashtable = (Hashtable) v0o;
                            break M13;
                        }
                    }
                    pc = 13;
                    v1i = ((LuaValueHelper2) v5o).intValue3;
                    pc = 14;
                    tmpO = Integer.valueOf(v1i);
                    v2o = tmpO;
                    pc = 16;
                    tmpO = ((Hashtable) v0o).put(v6o, v2o);
                    pc = 17;
                    v0o = ((LuaValueHelper2) v5o).luaStringHelper4;
                    pc = 18;
                    v2o = ((LuaStringHelper4) v0o).luaValueArray;
                    v2i = 0;
                    M30: {
                        M24: {
                            if ((v2o == null && v2i == 0)) {
                                break M24;
                            } else {
                                pc = 20;
                                v3i = ((LuaValueHelper2) v5o).intValue3;
                                v3i = v3i + 1;
                                pc = 22;
                                v4i = Array.getLength(v2o);
                                if (v3i < v4i) {
                                    break M30;
                                } else {
                                    break M24;
                                }
                            }
                        }
                        pc = 24;
                        v3i = ((LuaValueHelper2) v5o).intValue3;
                        v3i = v3i * 2;
                        v3i = v3i + 1;
                        pc = 27;
                        tmpO = CompilerConstants.realloc((LuaValue[]) v2o, v3i);
                        v2o = tmpO;
                        pc = 29;
                        ((LuaStringHelper4) v0o).luaValueArray = (LuaValue[]) v2o;
                        break M30;
                    }
                    pc = 30;
                    v0o = ((LuaStringHelper4) v0o).luaValueArray;
                    pc = 31;
                    v2i = ((LuaValueHelper2) v5o).intValue3;
                    v3i = v2i + 1;
                    pc = 33;
                    ((LuaValueHelper2) v5o).intValue3 = v3i;
                    pc = 34;
                    ((Object[]) v0o)[v2i] = v6o;
                    resultI = v1i;
                    return resultI;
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

    void handleXmM0(BlockCount v6o) {
        xm_M0State st = new xm_M0State();
        st.v5o = this;
        st.v6o = v6o;
        xm_M0_run(st);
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
    }

    private static void xm_M0_run(xm_M0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
                    pc = 0;
                    v0i = ((BlockCount) v6o).firstGoto;
                    pc = 1;
                    v1o = ((LuaValueHelper2) v5o).luaStringHelper2;
                    pc = 2;
                    v1o = ((LuaStringHelper2) v1o).luaStringXmTo;
                    pc = 3;
                    v1o = ((DynData) v1o).pendingGotos;
                    L4: while (true) {
                        pc = 4;
                        v2o = ((LuaValueHelper2) v5o).luaStringHelper2;
                        pc = 5;
                        v2o = ((LuaStringHelper2) v2o).luaStringXmTo;
                        pc = 6;
                        v2i = ((DynData) v2o).pendingGotoCount;
                        if (v0i >= v2i) {
                            return;
                        } else {
                            pc = 8;
                            v2o = ((Object[]) v1o)[v0i];
                            pc = 9;
                            v3i = ((LabelDesc) v2o).shortValue;
                            pc = 10;
                            v4i = ((BlockCount) v6o).activeLocalCount;
                            M18: {
                                if (v3i <= v4i) {
                                    break M18;
                                } else {
                                    pc = 12;
                                    v3i = (((BlockCount) v6o).hasUpvalue ? 1 : 0);
                                    v3o = null;
                                    M16: {
                                        if (v3i == 0 && v3o == null) {
                                            break M16;
                                        } else {
                                            pc = 14;
                                            v3i = ((LabelDesc) v2o).intValue;
                                            pc = 15;
                                            ((LuaValueHelper2) v5o).handleXmS0(v3i, v4i);
                                            break M16;
                                        }
                                    }
                                    pc = 16;
                                    v3i = ((BlockCount) v6o).activeLocalCount;
                                    pc = 17;
                                    ((LabelDesc) v2o).shortValue = (short) v3i;
                                    break M18;
                                }
                            }
                            pc = 18;
                            v2o = ((LuaValueHelper2) v5o).luaStringHelper2;
                            pc = 19;
                            tmpI = (((LuaStringHelper2) v2o).isXmV02(v0i)) ? 1 : 0;
                            v2i = tmpI;
                            v2o = null;
                            if (v2i != 0 || v2o != null) {
                                continue L4;
                            } else {
                                v0i = v0i + 1;
                                continue L4;
                            }
                        }
                    }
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

    int getXmNRun(boolean z) {
        xm_NState st = new xm_NState();
        st.v0o = this;
        st.v1i = (z ? 1 : 0);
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
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static int xm_N_run(xm_NState st) {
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
                    M4: {
                        if (v1i == 0 && v1o == null) {
                            pc = 3;
                            v1o = LuaValue.LUA_BOOLEAN2;
                            break M4;
                        } else {
                            pc = 1;
                            v1o = LuaValue.LUA_BOOLEAN;
                            break M4;
                        }
                    }
                    pc = 4;
                    tmpI = ((LuaValueHelper2) v0o).getXmMRun((LuaValue) v1o);
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI;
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

    boolean isXmN0(int v3i) {
        xm_N0State st = new xm_N0State();
        st.v2o = this;
        st.v3i = v3i;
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static boolean xm_N0_run(xm_N0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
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
                    L0: while (true) {
                        v0i = 0xffffffff;
                        v0o = null;
                        if ((v3i == v0i && v3o == v0o)) {
                            v3i = 0;
                            resultI = v3i;
                            return resultI != 0;
                        } else {
                            pc = 2;
                            tmpO = ((LuaValueHelper2) v2o).getXmY0(v3i);
                            v0o = tmpO;
                            pc = 4;
                            tmpI = ((InstructionPtr) v0o).get();
                            v0i = tmpI;
                            pc = 6;
                            tmpI = SubstringHelper.getI(v0i);
                            v0i = tmpI;
                            v0o = null;
                            v1i = 28;
                            v1o = null;
                            if ((v0i == v1i && v0o == v1o)) {
                                pc = 12;
                                tmpI = ((LuaValueHelper2) v2o).getXmX0(v3i);
                                v3i = tmpI;
                                v3o = null;
                                continue L0;
                            } else {
                                v3i = 1;
                                resultI = v3i;
                                return resultI != 0;
                            }
                        }
                    }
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

    void handleXmORun(int v1i, int v2i, String v3o) {
        xm_OState st = new xm_OState();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        st.v3o = v3o;
        xm_O_run(st);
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
        Object v0o;
        int v1i;
        int v2i;
        Object v3o;
    }

    private static void xm_O_run(xm_OState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M2: {
                        if (v1i <= v2i) {
                            break M2;
                        } else {
                            pc = 1;
                            ((LuaValueHelper2) v0o).handleXmK0(v2i, (String) v3o);
                            break M2;
                        }
                    }
                    return;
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

    int getXmO0(LuaString luaString, ExpDesc v8o) {
        xm_O0State st = new xm_O0State();
        st.v6o = this;
        st.v7o = luaString;
        st.v8o = v8o;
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

    private static int xm_O0_run(xm_O0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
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
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaValueHelper2) v6o).shortValue3;
                    v1i = 1;
                    v0i = v0i + v1i;
                    v2i = 255;
                    v3o = "upvalues";
                    pc = 5;
                    ((LuaValueHelper2) v6o).handleXmORun(v0i, v2i, (String) v3o);
                    pc = 6;
                    v0o = ((LuaValueHelper2) v6o).luaStringHelper4;
                    pc = 7;
                    v2o = ((LuaStringHelper4) v0o).luaStringHelper2Array;
                    v2i = 0;
                    M21: {
                        M13: {
                            if ((v2o == null && v2i == 0)) {
                                break M13;
                            } else {
                                pc = 9;
                                v3i = ((LuaValueHelper2) v6o).shortValue3;
                                v3i = v3i + v1i;
                                pc = 11;
                                v4i = Array.getLength(v2o);
                                if (v3i <= v4i) {
                                    break M21;
                                } else {
                                    break M13;
                                }
                            }
                        }
                        pc = 13;
                        v3i = ((LuaValueHelper2) v6o).shortValue3;
                        M18: {
                            if (v3i <= 0) {
                                v3i = 1;
                                break M18;
                            } else {
                                v3i = v3i * 2;
                                break M18;
                            }
                        }
                        pc = 18;
                        tmpO = CompilerConstants.realloc((UpvalueDescriptor[]) v2o, v3i);
                        v2o = tmpO;
                        pc = 20;
                        ((LuaStringHelper4) v0o).luaStringHelper2Array = (UpvalueDescriptor[]) v2o;
                        break M21;
                    }
                    pc = 21;
                    v0o = ((LuaValueHelper2) v6o).luaStringHelper4;
                    pc = 22;
                    v0o = ((LuaStringHelper4) v0o).luaStringHelper2Array;
                    pc = 23;
                    v2i = ((LuaValueHelper2) v6o).shortValue3;
                    pc = 25;
                    v4i = ((ExpDesc) v8o).kind;
                    v4o = null;
                    v5i = 7;
                    v5o = null;
                    M30: {
                        if ((v4i != v5i || v4o != v5o)) {
                            v1i = 0;
                            break M30;
                        } else {
                            break M30;
                        }
                    }
                    pc = 30;
                    v8o = ((ExpDesc) v8o).value;
                    pc = 31;
                    v8i = ((ExpDescValue) v8o).info;
                    pc = 32;
                    v3o = new UpvalueDescriptor((LuaString) v7o, (v1i != 0), v8i);
                    pc = 33;
                    ((Object[]) v0o)[v2i] = v3o;
                    pc = 34;
                    v7i = ((LuaValueHelper2) v6o).shortValue3;
                    v8i = v7i + 1;
                    v8i = (short) v8i;
                    pc = 37;
                    ((LuaValueHelper2) v6o).shortValue3 = (short) v8i;
                    resultI = v7i;
                    return resultI;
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

    void handleXmPRun(LabelDesc[] v5o, int v6i, LuaString luaString) {
        xm_PState st = new xm_PState();
        st.v4o = this;
        st.v5o = v5o;
        st.v6i = v6i;
        st.v7o = luaString;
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
        int v6i;
        Object v7o;
    }

    private static void xm_P_run(xm_PState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v4o).luaValueXmTo;
                    pc = 1;
                    v0i = ((BlockCount) v0o).firstLabel;
                    L2: while (true) {
                        if (v0i >= v6i) {
                            return;
                        } else {
                            pc = 3;
                            v1o = ((Object[]) v5o)[v0i];
                            pc = 4;
                            v1o = ((LabelDesc) v1o).luaString2;
                            pc = 5;
                            tmpI = (((LuaString) v7o).isXmP0((LuaValue) v1o)) ? 1 : 0;
                            v1i = tmpI;
                            v1o = null;
                            M26: {
                                if (v1i == 0 && v1o == null) {
                                    break M26;
                                } else {
                                    pc = 8;
                                    v1o = ((LuaValueHelper2) v4o).luaStringHelper2;
                                    pc = 9;
                                    v1o = ((LuaStringHelper2) v1o).globalsHelperLuaString;
                                    pc = 11;
                                    v2o = new StringBuilder();
                                    v3o = "label '";
                                    pc = 13;
                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                    pc = 14;
                                    tmpO = ((StringBuilder) v2o).append(v7o);
                                    v3o = "' already defined on line ";
                                    pc = 16;
                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                    pc = 17;
                                    v3o = ((Object[]) v5o)[v0i];
                                    pc = 18;
                                    v3i = ((LabelDesc) v3o).intValue2;
                                    pc = 19;
                                    tmpO = ((StringBuilder) v2o).append(v3i);
                                    pc = 20;
                                    tmpO = ((StringBuilder) v2o).toString();
                                    v2o = tmpO;
                                    pc = 22;
                                    tmpO = ((CompileState) v1o).formatMessage((String) v2o);
                                    v1o = tmpO;
                                    pc = 24;
                                    v2o = ((LuaValueHelper2) v4o).luaStringHelper2;
                                    pc = 25;
                                    ((LuaStringHelper2) v2o).handleXmX1((String) v1o);
                                    break M26;
                                }
                            }
                            v0i = v0i + 1;
                            continue L2;
                        }
                    }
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

    void handleXmP0(int v7i, int v8i) {
        xm_P0State st = new xm_P0State();
        st.v6o = this;
        st.v7i = v7i;
        st.v8i = v8i;
        xm_P0_run(st);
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

    private static void xm_P0_run(xm_P0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = v7i + v8i;
                    v1i = v0i + 0xffffffff;
                    pc = 2;
                    v2i = ((LuaValueHelper2) v6o).intValue;
                    pc = 3;
                    v3i = ((LuaValueHelper2) v6o).intValue2;
                    v4i = 4;
                    v4o = null;
                    M38: {
                        if (v2i <= v3i) {
                            break M38;
                        } else {
                            if (v2i <= 0) {
                                break M38;
                            } else {
                                pc = 7;
                                v3o = ((LuaValueHelper2) v6o).luaStringHelper4;
                                pc = 8;
                                v3o = ((LuaStringHelper4) v3o).intArray;
                                v2i = v2i + 0xffffffff;
                                pc = 10;
                                v2i = ((int[]) v3o)[v2i];
                                pc = 11;
                                tmpI = SubstringHelper.getI(v2i);
                                v3i = tmpI;
                                v3o = null;
                                if ((v3i != v4i || v3o != v4o)) {
                                    break M38;
                                } else {
                                    pc = 14;
                                    tmpI = SubstringHelper.getC(v2i);
                                    v3i = tmpI;
                                    pc = 16;
                                    tmpI = SubstringHelper.getE(v2i);
                                    v2i = tmpI;
                                    v2i = v2i + v3i;
                                    M24: {
                                        M22: {
                                            if (v3i > v7i) {
                                                break M22;
                                            } else {
                                                v5i = v2i + 1;
                                                if (v7i <= v5i) {
                                                    break M24;
                                                } else {
                                                    break M22;
                                                }
                                            }
                                        }
                                        if (v7i > v3i) {
                                            break M38;
                                        } else {
                                            if (v3i > v0i) {
                                                break M38;
                                            } else {
                                                break M24;
                                            }
                                        }
                                    }
                                    M26: {
                                        if (v3i >= v7i) {
                                            break M26;
                                        } else {
                                            v7i = v3i;
                                            break M26;
                                        }
                                    }
                                    M28: {
                                        if (v2i <= v1i) {
                                            break M28;
                                        } else {
                                            v1i = v2i;
                                            break M28;
                                        }
                                    }
                                    pc = 29;
                                    v0o = ((LuaValueHelper2) v6o).luaStringHelper4;
                                    pc = 30;
                                    v0o = ((LuaStringHelper4) v0o).intArray;
                                    pc = 31;
                                    v2i = ((LuaValueHelper2) v6o).intValue;
                                    v2i = v2i + 0xffffffff;
                                    pc = 33;
                                    v8o = new InstructionPtr((int[]) v0o, v2i);
                                    pc = 34;
                                    CompilerConstants.setArgA((InstructionPtr) v8o, v7i);
                                    v1i = v1i - v7i;
                                    pc = 36;
                                    CompilerConstants.setArgB((InstructionPtr) v8o, v1i);
                                    return;
                                }
                            }
                        }
                    }
                    v8i = v8i + 0xffffffff;
                    v0i = 0;
                    pc = 40;
                    tmpI = ((LuaValueHelper2) v6o).codeABC(v4i, v7i, v8i, v0i);
                    return;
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

    void handleXmQRun(int v3i) {
        xm_QState st = new xm_QState();
        st.v2o = this;
        st.v3i = v3i;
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_Q_run(xm_QState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaValueHelper2) v2o).shortValue4;
                    v0i = v0i + v3i;
                    pc = 2;
                    v3o = ((LuaValueHelper2) v2o).luaStringHelper4;
                    pc = 3;
                    v3i = ((LuaStringHelper4) v3o).intValue14;
                    M12: {
                        if (v0i <= v3i) {
                            break M12;
                        } else {
                            v3i = 250;
                            M10: {
                                if (v0i < v3i) {
                                    break M10;
                                } else {
                                    pc = 7;
                                    v3o = ((LuaValueHelper2) v2o).luaStringHelper2;
                                    v1o = "function or expression needs too many registers";
                                    pc = 9;
                                    ((LuaStringHelper2) v3o).handleXmJ12((String) v1o);
                                    break M10;
                                }
                            }
                            pc = 10;
                            v3o = ((LuaValueHelper2) v2o).luaStringHelper4;
                            pc = 11;
                            ((LuaStringHelper4) v3o).intValue14 = v0i;
                            break M12;
                        }
                    }
                    return;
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

    int getXmQ0() {
        xm_Q0State st = new xm_Q0State();
        st.v1o = this;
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
        Object v1o;
    }

    private static int xm_Q0_run(xm_Q0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = LuaValue.LUA_VALUE5;
                    pc = 1;
                    tmpI = ((LuaValueHelper2) v1o).getXmMRun((LuaValue) v0o);
                    v0i = tmpI;
                    resultI = v0i;
                    return resultI;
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

    void handleXmRRun(ConsControl v5o) {
        xm_RState st = new xm_RState();
        st.v4o = this;
        st.v5o = v5o;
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
        Object v4o;
        Object v5o;
    }

    private static void xm_R_run(xm_RState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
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
                    pc = 0;
                    v0o = ((ConsControl) v5o).lastItem;
                    pc = 1;
                    v1i = ((ExpDesc) v0o).kind;
                    v1o = null;
                    if (v1i != 0 || v1o != null) {
                        pc = 4;
                        ((LuaValueHelper2) v4o).handleXmO0((ExpDesc) v0o);
                        pc = 5;
                        v0o = ((ConsControl) v5o).lastItem;
                        v1i = 0;
                        pc = 7;
                        ((ExpDesc) v0o).kind = v1i;
                        pc = 8;
                        v0i = ((ConsControl) v5o).pendingStore;
                        v0o = null;
                        v2i = 50;
                        v2o = null;
                        M17: {
                            if ((v0i != v2i || v0o != v2o)) {
                                break M17;
                            } else {
                                pc = 11;
                                v2o = ((ConsControl) v5o).table;
                                pc = 12;
                                v2o = ((ExpDesc) v2o).value;
                                pc = 13;
                                v2i = ((ExpDescValue) v2o).info;
                                pc = 14;
                                v3i = ((ConsControl) v5o).arrayCount;
                                pc = 15;
                                ((LuaValueHelper2) v4o).handleXmG1(v2i, v3i, v0i);
                                pc = 16;
                                ((ConsControl) v5o).pendingStore = v1i;
                                break M17;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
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

    int getXmR0(LuaValue luaValue) {
        xm_R0State st = new xm_R0State();
        st.v0o = this;
        st.v1o = luaValue;
        return xm_R0_run(st);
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
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static int xm_R0_run(xm_R0State st) {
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
                    tmpI = ((LuaValueHelper2) v0o).getXmMRun((LuaValue) v1o);
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI;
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

    int code(int v5i, int v6i) {
        xm_SState st = new xm_SState();
        st.v4o = this;
        st.v5i = v5i;
        st.v6i = v6i;
        return xm_S_run(st);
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
    }

    private static int xm_S_run(xm_SState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v4o).luaStringHelper4;
                    pc = 1;
                    ((LuaValueHelper2) v4o).runXmH0();
                    pc = 2;
                    v1o = ((LuaStringHelper4) v0o).intArray;
                    v1i = 0;
                    M14: {
                        M8: {
                            if ((v1o == null && v1i == 0)) {
                                break M8;
                            } else {
                                pc = 4;
                                v2i = ((LuaValueHelper2) v4o).intValue;
                                v2i = v2i + 1;
                                pc = 6;
                                v3i = Array.getLength(v1o);
                                if (v2i <= v3i) {
                                    break M14;
                                } else {
                                    break M8;
                                }
                            }
                        }
                        pc = 8;
                        v2i = ((LuaValueHelper2) v4o).intValue;
                        v2i = v2i * 2;
                        v2i = v2i + 1;
                        pc = 11;
                        tmpO = CompilerConstants.realloc((int[]) v1o, v2i);
                        v1o = tmpO;
                        pc = 13;
                        ((LuaStringHelper4) v0o).intArray = (int[]) v1o;
                        break M14;
                    }
                    pc = 14;
                    v1o = ((LuaStringHelper4) v0o).intArray;
                    pc = 15;
                    v2i = ((LuaValueHelper2) v4o).intValue;
                    pc = 16;
                    ((int[]) v1o)[v2i] = v5i;
                    pc = 17;
                    v5o = ((LuaStringHelper4) v0o).intArray2;
                    v5i = 0;
                    M27: {
                        M22: {
                            if ((v5o == null && v5i == 0)) {
                                break M22;
                            } else {
                                v1i = v2i + 1;
                                pc = 20;
                                v3i = Array.getLength(v5o);
                                if (v1i <= v3i) {
                                    break M27;
                                } else {
                                    break M22;
                                }
                            }
                        }
                        v2i = v2i * 2;
                        v2i = v2i + 1;
                        pc = 24;
                        tmpO = CompilerConstants.realloc((int[]) v5o, v2i);
                        v5o = tmpO;
                        pc = 26;
                        ((LuaStringHelper4) v0o).intArray2 = (int[]) v5o;
                        break M27;
                    }
                    pc = 27;
                    v5o = ((LuaStringHelper4) v0o).intArray2;
                    pc = 28;
                    v0i = ((LuaValueHelper2) v4o).intValue;
                    pc = 29;
                    ((int[]) v5o)[v0i] = v6i;
                    v5i = v0i + 1;
                    pc = 31;
                    ((LuaValueHelper2) v4o).intValue = v5i;
                    resultI = v0i;
                    return resultI;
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

    void handleXmS0(int v5i, int v6i) {
        xm_S0State st = new xm_S0State();
        st.v4o = this;
        st.v5i = v5i;
        st.v6i = v6i;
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

    private static void xm_S0_run(xm_S0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 1;
                    v6i = v6i + v0i;
                    L2: while (true) {
                        v1i = 0xffffffff;
                        v1o = null;
                        if ((v5i == v1i && v5o == v1o)) {
                            return;
                        } else {
                            pc = 4;
                            tmpI = ((LuaValueHelper2) v4o).getXmX0(v5i);
                            v1i = tmpI;
                            pc = 6;
                            v2o = ((LuaValueHelper2) v4o).luaStringHelper4;
                            pc = 7;
                            v2o = ((LuaStringHelper4) v2o).intArray;
                            pc = 8;
                            v2i = ((int[]) v2o)[v5i];
                            pc = 9;
                            tmpI = SubstringHelper.getI(v2i);
                            v2i = tmpI;
                            v2o = null;
                            v3i = 23;
                            v3o = null;
                            M28: {
                                M27: {
                                    if ((v2i != v3i || v2o != v3o)) {
                                        break M27;
                                    } else {
                                        pc = 13;
                                        v2o = ((LuaValueHelper2) v4o).luaStringHelper4;
                                        pc = 14;
                                        v2o = ((LuaStringHelper4) v2o).intArray;
                                        pc = 15;
                                        v2i = ((int[]) v2o)[v5i];
                                        pc = 16;
                                        tmpI = SubstringHelper.getC(v2i);
                                        v2i = tmpI;
                                        v2o = null;
                                        M25: {
                                            if (v2i == 0 && v2o == null) {
                                                break M25;
                                            } else {
                                                pc = 19;
                                                v2o = ((LuaValueHelper2) v4o).luaStringHelper4;
                                                pc = 20;
                                                v2o = ((LuaStringHelper4) v2o).intArray;
                                                pc = 21;
                                                v2i = ((int[]) v2o)[v5i];
                                                pc = 22;
                                                tmpI = SubstringHelper.getC(v2i);
                                                v2i = tmpI;
                                                if (v2i < v6i) {
                                                    break M27;
                                                } else {
                                                    break M25;
                                                }
                                            }
                                        }
                                        v2i = 1;
                                        break M28;
                                    }
                                }
                                v2i = 0;
                                break M28;
                            }
                            pc = 28;
                            CompilerConstants.compilerAssert((v2i != 0));
                            pc = 29;
                            v2o = ((LuaValueHelper2) v4o).luaStringHelper4;
                            pc = 30;
                            v2o = ((LuaStringHelper4) v2o).intArray;
                            pc = 31;
                            CompilerConstants.setArgA((int[]) v2o, v5i, v6i);
                            v5i = v1i;
                            v5o = null;
                            continue L2;
                        }
                    }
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

    public int codeABC(int v4i, int v5i, int v6i, int v7i) {
        xm_TState st = new xm_TState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6i = v6i;
        st.v7i = v7i;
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
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        int v7i;
    }

    private static int xm_T_run(xm_TState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = SubstringHelper.getP(v4i);
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0;
                    M8: {
                        if (v0i != 0 || v0o != null) {
                            v0i = 0;
                            break M8;
                        } else {
                            v0i = 1;
                            break M8;
                        }
                    }
                    pc = 8;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 9;
                    tmpI = SubstringHelper.getN(v4i);
                    v0i = tmpI;
                    v0o = null;
                    M17: {
                        M16: {
                            if (v0i != 0 || v0o != null) {
                                break M16;
                            } else {
                                if (v6i != 0) {
                                    v0i = 0;
                                    break M17;
                                } else {
                                    break M16;
                                }
                            }
                        }
                        v0i = 1;
                        break M17;
                    }
                    pc = 17;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 18;
                    tmpI = SubstringHelper.getO(v4i);
                    v0i = tmpI;
                    v0o = null;
                    M23: {
                        M22: {
                            if (v0i != 0 || v0o != null) {
                                break M22;
                            } else {
                                if (v7i != 0) {
                                    break M23;
                                } else {
                                    break M22;
                                }
                            }
                        }
                        v1i = 1;
                        break M23;
                    }
                    pc = 23;
                    CompilerConstants.compilerAssert((v1i != 0));
                    pc = 24;
                    tmpI = CompilerConstants.createABC(v4i, v5i, v6i, v7i);
                    v4i = tmpI;
                    pc = 26;
                    v5o = ((LuaValueHelper2) v3o).luaStringHelper2;
                    pc = 27;
                    v5i = ((LuaStringHelper2) v5o).intValue8;
                    pc = 28;
                    tmpI = ((LuaValueHelper2) v3o).code(v4i, v5i);
                    v4i = tmpI;
                    resultI = v4i;
                    return resultI;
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

    void handleXmT0(int v2i, int v3i) {
        xm_T0State st = new xm_T0State();
        st.v1o = this;
        st.v2i = v2i;
        st.v3i = v3i;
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
        Object v1o;
        int v2i;
        int v3i;
        Object v3o;
    }

    private static void xm_T0_run(xm_T0State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaValueHelper2) v1o).intValue;
                    v0o = null;
                    M11: {
                        if ((v3i != v0i || v3o != v0o)) {
                            M8: {
                                if (v3i >= v0i) {
                                    v0i = 0;
                                    break M8;
                                } else {
                                    v0i = 1;
                                    break M8;
                                }
                            }
                            pc = 8;
                            CompilerConstants.compilerAssert((v0i != 0));
                            v0i = 255;
                            pc = 10;
                            ((LuaValueHelper2) v1o).handleXmU0(v2i, v3i, v0i, v3i);
                            break M11;
                        } else {
                            pc = 2;
                            ((LuaValueHelper2) v1o).handleXmW0(v2i);
                            break M11;
                        }
                    }
                    return;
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

    public int codeABx(int v5i, int v6i, int v7i) {
        xm_UState st = new xm_UState();
        st.v4o = this;
        st.v5i = v5i;
        st.v6i = v6i;
        st.v7i = v7i;
        return xm_U_run(st);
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
    }

    private static int xm_U_run(xm_UState st) {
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
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = SubstringHelper.getP(v5i);
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0;
                    v2i = 1;
                    v2o = null;
                    M13: {
                        M12: {
                            if ((v0i == v2i && v0o == v2o)) {
                                break M12;
                            } else {
                                pc = 5;
                                tmpI = SubstringHelper.getP(v5i);
                                v0i = tmpI;
                                v0o = null;
                                v3i = 2;
                                v3o = null;
                                if ((v0i != v3i || v0o != v3o)) {
                                    v0i = 0;
                                    break M13;
                                } else {
                                    break M12;
                                }
                            }
                        }
                        v0i = 1;
                        break M13;
                    }
                    pc = 13;
                    CompilerConstants.compilerAssert((v0i != 0));
                    pc = 14;
                    tmpI = SubstringHelper.getO(v5i);
                    v0i = tmpI;
                    v0o = null;
                    M20: {
                        if (v0i != 0 || v0o != null) {
                            v0i = 0;
                            break M20;
                        } else {
                            v0i = 1;
                            break M20;
                        }
                    }
                    pc = 20;
                    CompilerConstants.compilerAssert((v0i != 0));
                    M25: {
                        if (v7i < 0) {
                            break M25;
                        } else {
                            v0i = 262143;
                            if (v7i > v0i) {
                                break M25;
                            } else {
                                v1i = 1;
                                break M25;
                            }
                        }
                    }
                    pc = 25;
                    CompilerConstants.compilerAssert((v1i != 0));
                    pc = 26;
                    tmpI = CompilerConstants.createABx(v5i, v6i, v7i);
                    v5i = tmpI;
                    pc = 28;
                    v6o = ((LuaValueHelper2) v4o).luaStringHelper2;
                    pc = 29;
                    v6i = ((LuaStringHelper2) v6o).intValue8;
                    pc = 30;
                    tmpI = ((LuaValueHelper2) v4o).code(v5i, v6i);
                    v5i = tmpI;
                    resultI = v5i;
                    return resultI;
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

    void handleXmU0(int v3i, int v4i, int v5i, int v6i) {
        xm_U0State st = new xm_U0State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6i = v6i;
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        int v5i;
        int v6i;
    }

    private static void xm_U0_run(xm_U0State st) {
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
        int v4i = st.v4i;
        int v5i = st.v5i;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        v0i = 0xffffffff;
                        v0o = null;
                        if ((v3i == v0i && v3o == v0o)) {
                            return;
                        } else {
                            pc = 2;
                            tmpI = ((LuaValueHelper2) v2o).getXmX0(v3i);
                            v0i = tmpI;
                            pc = 4;
                            tmpI = (((LuaValueHelper2) v2o).isXmV0(v3i, v5i)) ? 1 : 0;
                            v1i = tmpI;
                            v1o = null;
                            M10: {
                                if (v1i == 0 && v1o == null) {
                                    pc = 9;
                                    ((LuaValueHelper2) v2o).handleXmR0(v3i, v6i);
                                    break M10;
                                } else {
                                    pc = 7;
                                    ((LuaValueHelper2) v2o).handleXmR0(v3i, v4i);
                                    break M10;
                                }
                            }
                            v3i = v0i;
                            v3o = null;
                            continue L0;
                        }
                    }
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

    public int codeAsBx(int v2i, int v3i, int v4i) {
        xm_VState st = new xm_VState();
        st.v1o = this;
        st.v2i = v2i;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_V_run(st);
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static int xm_V_run(xm_VState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 131071;
                    v4i = v4i + v0i;
                    pc = 2;
                    tmpI = ((LuaValueHelper2) v1o).codeABx(v2i, v3i, v4i);
                    v2i = tmpI;
                    resultI = v2i;
                    return resultI;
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

    boolean isXmV0(int v4i, int v5i) {
        xm_V0State st = new xm_V0State();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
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
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static boolean xm_V0_run(xm_V0State st) {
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
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaValueHelper2) v3o).getXmY0(v4i);
                    v4o = tmpO;
                    pc = 2;
                    tmpI = ((InstructionPtr) v4o).get();
                    v0i = tmpI;
                    pc = 4;
                    tmpI = SubstringHelper.getI(v0i);
                    v0i = tmpI;
                    v0o = null;
                    v1i = 28;
                    v1o = null;
                    v2i = 0;
                    if ((v0i == v1i && v0o == v1o)) {
                        v0i = 255;
                        v0o = null;
                        M31: {
                            M19: {
                                if ((v5i == v0i && v5o == v0o)) {
                                    break M19;
                                } else {
                                    pc = 12;
                                    tmpI = ((InstructionPtr) v4o).get();
                                    v0i = tmpI;
                                    pc = 14;
                                    tmpI = SubstringHelper.getE(v0i);
                                    v0i = tmpI;
                                    v0o = null;
                                    if ((v5i == v0i && v5o == v0o)) {
                                        break M19;
                                    } else {
                                        pc = 17;
                                        CompilerConstants.setArgA((InstructionPtr) v4o, v5i);
                                        break M31;
                                    }
                                }
                            }
                            pc = 19;
                            tmpI = ((InstructionPtr) v4o).get();
                            v5i = tmpI;
                            pc = 21;
                            tmpI = SubstringHelper.getE(v5i);
                            v5i = tmpI;
                            pc = 23;
                            tmpI = ((InstructionPtr) v4o).get();
                            v0i = tmpI;
                            pc = 25;
                            tmpI = SubstringHelper.getG(v0i);
                            v0i = tmpI;
                            v1i = 27;
                            pc = 28;
                            tmpI = CompilerConstants.createABC(v1i, v5i, v2i, v0i);
                            v5i = tmpI;
                            pc = 30;
                            ((InstructionPtr) v4o).set(v5i);
                            break M31;
                        }
                        v4i = 1;
                        resultI = v4i;
                        return resultI != 0;
                    } else {
                        resultI = v2i;
                        return resultI != 0;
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

    public int codeK(int v3i, int v4i) {
        xm_WState st = new xm_WState();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_W_run(st);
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
    }

    private static int xm_W_run(xm_WState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 262143;
                    if (v4i > v0i) {
                        v0i = 2;
                        v1i = 0;
                        pc = 8;
                        tmpI = ((LuaValueHelper2) v2o).codeABx(v0i, v3i, v1i);
                        v3i = tmpI;
                        pc = 10;
                        tmpI = ((LuaValueHelper2) v2o).getXmA02(v4i);
                        resultI = v3i;
                        return resultI;
                    } else {
                        v0i = 1;
                        pc = 3;
                        tmpI = ((LuaValueHelper2) v2o).codeABx(v0i, v3i, v4i);
                        v3i = tmpI;
                        resultI = v3i;
                        return resultI;
                    }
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

    void handleXmW0(int v2i) {
        xm_W0State st = new xm_W0State();
        st.v1o = this;
        st.v2i = v2i;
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
        Object v1o;
        int v2i;
    }

    private static void xm_W0_run(xm_W0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValueHelper2) v1o).getXmZ0();
                    pc = 1;
                    v0o = ((LuaValueHelper2) v1o).helperE;
                    pc = 2;
                    ((LuaValueHelper2) v1o).handleXmC02((IntPtr) v0o, v2i);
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

    int getXmXRun(int v2i, int v3i, int v4i) {
        xm_XState st = new xm_XState();
        st.v1o = this;
        st.v2i = v2i;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_X_run(st);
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
        int v4i;
    }

    private static int xm_X_run(xm_XState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValueHelper2) v1o).getXmZ0();
                    v0i = 3;
                    pc = 2;
                    tmpI = ((LuaValueHelper2) v1o).codeABC(v0i, v2i, v3i, v4i);
                    v2i = tmpI;
                    resultI = v2i;
                    return resultI;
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

    void handleXmX0(int v7i, ExpDesc v8o, ExpDesc v9o, int v10i) {
        xm_X0State st = new xm_X0State();
        st.v6o = this;
        st.v7i = v7i;
        st.v8o = v8o;
        st.v9o = v9o;
        st.v10i = v10i;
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
        Object v9o;
        int v10i;
        long v10j;
        Object v10o;
        double v10d;
    }

    private static void xm_X0_run(xm_X0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        int v10i = st.v10i;
        Object v10o = st.v10o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 24;
                    v1i = 25;
                    v2i = 26;
                    v3i = 0xffffffff;
                    v3o = null;
                    v4i = 1;
                    v5i = 0;
                    M105: {
                        M10: {
                            M31: {
                                switch (v7i) {
                                    case 0: {
                                        v7i = 13;
                                        break M10;
                                    }
                                    case 1: {
                                        v7i = 14;
                                        break M10;
                                    }
                                    case 2: {
                                        v7i = 15;
                                        break M10;
                                    }
                                    case 3: {
                                        v7i = 16;
                                        break M10;
                                    }
                                    case 4: {
                                        v7i = 17;
                                        break M10;
                                    }
                                    case 5: {
                                        v7i = 18;
                                        break M10;
                                    }
                                    case 6: {
                                        pc = 57;
                                        ((LuaValueHelper2) v6o).handleXmQ0((ExpDesc) v9o);
                                        pc = 58;
                                        v7i = ((ExpDesc) v9o).kind;
                                        v7o = null;
                                        v0i = 22;
                                        v0o = null;
                                        v1i = 11;
                                        v1o = null;
                                        M90: {
                                            if ((v7i != v1i || v7o != v1o)) {
                                                break M90;
                                            } else {
                                                pc = 62;
                                                tmpI = ((LuaValueHelper2) v6o).getXmV0((ExpDesc) v9o);
                                                v7i = tmpI;
                                                pc = 64;
                                                tmpI = SubstringHelper.getI(v7i);
                                                v7i = tmpI;
                                                v7o = null;
                                                if ((v7i != v0i || v7o != v0o)) {
                                                    break M90;
                                                } else {
                                                    pc = 67;
                                                    v7o = ((ExpDesc) v8o).value;
                                                    pc = 68;
                                                    v7i = ((ExpDescValue) v7o).info;
                                                    v7o = null;
                                                    pc = 69;
                                                    tmpI = ((LuaValueHelper2) v6o).getXmV0((ExpDesc) v9o);
                                                    v10i = tmpI;
                                                    pc = 71;
                                                    tmpI = SubstringHelper.getE(v10i);
                                                    v10i = tmpI;
                                                    v10i = v10i - v4i;
                                                    v10o = null;
                                                    M77: {
                                                        if ((v7i != v10i || v7o != v10o)) {
                                                            v4i = 0;
                                                            break M77;
                                                        } else {
                                                            break M77;
                                                        }
                                                    }
                                                    pc = 77;
                                                    CompilerConstants.compilerAssert((v4i != 0));
                                                    pc = 78;
                                                    ((LuaValueHelper2) v6o).handleXmT02((ExpDesc) v8o);
                                                    pc = 79;
                                                    tmpO = ((LuaValueHelper2) v6o).getXmW0((ExpDesc) v9o);
                                                    v7o = tmpO;
                                                    pc = 81;
                                                    v10o = ((ExpDesc) v8o).value;
                                                    pc = 82;
                                                    v10i = ((ExpDescValue) v10o).info;
                                                    pc = 83;
                                                    CompilerConstants.setArgB((InstructionPtr) v7o, v10i);
                                                    pc = 84;
                                                    ((ExpDesc) v8o).kind = v1i;
                                                    pc = 85;
                                                    v7o = ((ExpDesc) v8o).value;
                                                    pc = 86;
                                                    v8o = ((ExpDesc) v9o).value;
                                                    pc = 87;
                                                    v8i = ((ExpDescValue) v8o).info;
                                                    pc = 88;
                                                    ((ExpDescValue) v7o).info = v8i;
                                                    break M105;
                                                }
                                            }
                                        }
                                        pc = 90;
                                        ((LuaValueHelper2) v6o).handleXmO0((ExpDesc) v9o);
                                        pc = 91;
                                        ((LuaValueHelper2) v6o).handleXmYRun2(v0i, (ExpDesc) v8o, (ExpDesc) v9o, v10i);
                                        break M105;
                                    }
                                    case 7: {
                                        pc = 55;
                                        ((LuaValueHelper2) v6o).handleXmZRun2(v0i, v5i, (ExpDesc) v8o, (ExpDesc) v9o);
                                        break M105;
                                    }
                                    case 8: {
                                        pc = 53;
                                        ((LuaValueHelper2) v6o).handleXmZRun2(v0i, v4i, (ExpDesc) v8o, (ExpDesc) v9o);
                                        break M105;
                                    }
                                    case 9: {
                                        pc = 51;
                                        ((LuaValueHelper2) v6o).handleXmZRun2(v1i, v4i, (ExpDesc) v8o, (ExpDesc) v9o);
                                        break M105;
                                    }
                                    case 10: {
                                        pc = 49;
                                        ((LuaValueHelper2) v6o).handleXmZRun2(v2i, v4i, (ExpDesc) v8o, (ExpDesc) v9o);
                                        break M105;
                                    }
                                    case 11: {
                                        pc = 47;
                                        ((LuaValueHelper2) v6o).handleXmZRun2(v1i, v5i, (ExpDesc) v8o, (ExpDesc) v9o);
                                        break M105;
                                    }
                                    case 12: {
                                        pc = 45;
                                        ((LuaValueHelper2) v6o).handleXmZRun2(v2i, v5i, (ExpDesc) v8o, (ExpDesc) v9o);
                                        break M105;
                                    }
                                    case 13: {
                                        pc = 35;
                                        v7o = ((ExpDesc) v8o).trueJumps;
                                        pc = 36;
                                        v7i = ((IntPtr) v7o).intValue;
                                        v7o = null;
                                        M40: {
                                            if ((v7i != v3i || v7o != v3o)) {
                                                v4i = 0;
                                                break M40;
                                            } else {
                                                break M40;
                                            }
                                        }
                                        pc = 40;
                                        CompilerConstants.compilerAssert((v4i != 0));
                                        pc = 41;
                                        ((LuaValueHelper2) v6o).handleXmI0((ExpDesc) v9o);
                                        pc = 42;
                                        v7o = ((ExpDesc) v9o).falseJumps;
                                        pc = 43;
                                        v10o = ((ExpDesc) v8o).falseJumps;
                                        break M31;
                                    }
                                    case 14: {
                                        pc = 22;
                                        v7o = ((ExpDesc) v8o).falseJumps;
                                        pc = 23;
                                        v7i = ((IntPtr) v7o).intValue;
                                        v7o = null;
                                        M27: {
                                            if ((v7i != v3i || v7o != v3o)) {
                                                v4i = 0;
                                                break M27;
                                            } else {
                                                break M27;
                                            }
                                        }
                                        pc = 27;
                                        CompilerConstants.compilerAssert((v4i != 0));
                                        pc = 28;
                                        ((LuaValueHelper2) v6o).handleXmI0((ExpDesc) v9o);
                                        pc = 29;
                                        v7o = ((ExpDesc) v9o).trueJumps;
                                        pc = 30;
                                        v10o = ((ExpDesc) v8o).trueJumps;
                                        break M31;
                                    }
                                    case 15: {
                                        v7i = 40;
                                        break M10;
                                    }
                                    case 16: {
                                        v7i = 42;
                                        break M10;
                                    }
                                    case 17: {
                                        v7i = 43;
                                        break M10;
                                    }
                                    case 18: {
                                        v7i = 44;
                                        break M10;
                                    }
                                    case 19: {
                                        v7i = 45;
                                        break M10;
                                    }
                                    case 20: {
                                        v7i = 46;
                                        break M10;
                                    }
                                    default: {
                                        pc = 7;
                                        CompilerConstants.compilerAssert((v5i != 0));
                                        break M105;
                                    }
                                }
                            }
                            pc = 31;
                            v10i = ((IntPtr) v10o).intValue;
                            pc = 32;
                            ((LuaValueHelper2) v6o).handleXmC02((IntPtr) v7o, v10i);
                            pc = 33;
                            ((ExpDesc) v8o).copyFrom((ExpDesc) v9o);
                            break M105;
                        }
                        pc = 10;
                        ((LuaValueHelper2) v6o).handleXmYRun2(v7i, (ExpDesc) v8o, (ExpDesc) v9o, v10i);
                        break M105;
                    }
                    return;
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

    void handleXmYRun2(int v4i, ExpDesc v5o, ExpDesc v6o, int v7i) {
        xm_YState st = new xm_YState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5o = v5o;
        st.v6o = v6o;
        st.v7i = v7i;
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
        Object v3o;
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
    }

    private static void xm_Y_run(xm_YState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValueHelper2) v3o).isXmE0(v4i, (ExpDesc) v5o, (ExpDesc) v6o)) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    if (v0i == 0 && v0o == null) {
                        v0i = 19;
                        v0o = null;
                        v1i = 0;
                        M15: {
                            M14: {
                                if ((v4i == v0i && v4o == v0o)) {
                                    break M14;
                                } else {
                                    v0i = 21;
                                    v0o = null;
                                    if ((v4i == v0i && v4o == v0o)) {
                                        break M14;
                                    } else {
                                        v0i = 41;
                                        v0o = null;
                                        if ((v4i == v0i && v4o == v0o)) {
                                            break M14;
                                        } else {
                                            pc = 11;
                                            tmpI = ((LuaValueHelper2) v3o).getXmL0((ExpDesc) v6o);
                                            v0i = tmpI;
                                            break M15;
                                        }
                                    }
                                }
                            }
                            v0i = 0;
                            break M15;
                        }
                        pc = 15;
                        tmpI = ((LuaValueHelper2) v3o).getXmL0((ExpDesc) v5o);
                        v2i = tmpI;
                        M23: {
                            if (v2i <= v0i) {
                                pc = 21;
                                ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v6o);
                                pc = 22;
                                ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v5o);
                                break M23;
                            } else {
                                pc = 18;
                                ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v5o);
                                pc = 19;
                                ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v6o);
                                break M23;
                            }
                        }
                        pc = 23;
                        v6o = ((ExpDesc) v5o).value;
                        pc = 24;
                        tmpI = ((LuaValueHelper2) v3o).codeABC(v4i, v1i, v2i, v0i);
                        v4i = tmpI;
                        pc = 26;
                        ((ExpDescValue) v6o).info = v4i;
                        v4i = 11;
                        pc = 28;
                        ((ExpDesc) v5o).kind = v4i;
                        pc = 29;
                        ((LuaValueHelper2) v3o).handleXmS02(v7i);
                        return;
                    } else {
                        return;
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

    void handleXmY0(int v4i, ExpDesc v5o, int v6i) {
        xm_Y0State st = new xm_Y0State();
        st.v3o = this;
        st.v4i = v4i;
        st.v5o = v5o;
        st.v6i = v6i;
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
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
    }

    private static void xm_Y0_run(xm_Y0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ExpDesc();
                    v1i = 5;
                    v2i = 0;
                    pc = 4;
                    ((ExpDesc) v0o).init(v1i, v2i);
                    M45: {
                        M26: {
                            M22: {
                                if (v4i == 0 && v4o == null) {
                                    pc = 33;
                                    tmpI = (((ExpDesc) v5o).isNumeral()) ? 1 : 0;
                                    v4i = tmpI;
                                    v4o = null;
                                    if (v4i == 0 && v4o == null) {
                                        pc = 42;
                                        tmpI = ((LuaValueHelper2) v3o).getXmM0((ExpDesc) v5o);
                                        v4i = 19;
                                        break M26;
                                    } else {
                                        pc = 36;
                                        v4o = ((ExpDesc) v5o).value;
                                        pc = 37;
                                        tmpO = ((ExpDescValue) v4o).getNumberValue();
                                        v5o = tmpO;
                                        pc = 39;
                                        tmpO = ((LuaValue) v5o).getCall6();
                                        v5o = tmpO;
                                        break M22;
                                    }
                                } else {
                                    v1i = 1;
                                    v1o = null;
                                    if ((v4i == v1i && v4o == v1o)) {
                                        pc = 31;
                                        ((LuaValueHelper2) v3o).handleXmB02((ExpDesc) v5o);
                                        break M45;
                                    } else {
                                        v1i = 2;
                                        v1o = null;
                                        if ((v4i == v1i && v4o == v1o)) {
                                            pc = 28;
                                            tmpI = ((LuaValueHelper2) v3o).getXmM0((ExpDesc) v5o);
                                            v4i = 21;
                                            break M26;
                                        } else {
                                            v1i = 4;
                                            v1o = null;
                                            if ((v4i == v1i && v4o == v1o)) {
                                                pc = 14;
                                                tmpI = (((ExpDesc) v5o).isNumeral()) ? 1 : 0;
                                                v4i = tmpI;
                                                v4o = null;
                                                if (v4i == 0 && v4o == null) {
                                                    pc = 24;
                                                    tmpI = ((LuaValueHelper2) v3o).getXmM0((ExpDesc) v5o);
                                                    v4i = 41;
                                                    break M26;
                                                } else {
                                                    pc = 17;
                                                    v4o = ((ExpDesc) v5o).value;
                                                    pc = 18;
                                                    tmpO = ((ExpDescValue) v4o).getNumberValue();
                                                    v5o = tmpO;
                                                    pc = 20;
                                                    tmpO = ((LuaValue) v5o).getCall9();
                                                    v5o = tmpO;
                                                    break M22;
                                                }
                                            } else {
                                                pc = 12;
                                                CompilerConstants.compilerAssert((v2i != 0));
                                                break M45;
                                            }
                                        }
                                    }
                                }
                            }
                            pc = 22;
                            ((ExpDescValue) v4o).setNumberValue((LuaValue) v5o);
                            break M45;
                        }
                        pc = 26;
                        ((LuaValueHelper2) v3o).handleXmYRun2(v4i, (ExpDesc) v5o, (ExpDesc) v0o, v6i);
                        break M45;
                    }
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

    void handleXmZRun2(int v4i, int v5i, ExpDesc v6o, ExpDesc v7o) {
        xm_ZState st = new xm_ZState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6o = v6o;
        st.v7o = v7o;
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
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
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

    private static void xm_Z_run(xm_ZState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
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
                    pc = 0;
                    tmpI = ((LuaValueHelper2) v3o).getXmL0((ExpDesc) v6o);
                    v0i = tmpI;
                    pc = 2;
                    tmpI = ((LuaValueHelper2) v3o).getXmL0((ExpDesc) v7o);
                    v1i = tmpI;
                    pc = 4;
                    ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v7o);
                    pc = 5;
                    ((LuaValueHelper2) v3o).handleXmT02((ExpDesc) v6o);
                    M13: {
                        if (v5i != 0 || v5o != null) {
                            break M13;
                        } else {
                            v7i = 24;
                            v7o = null;
                            if ((v4i == v7i && v4o == v7o)) {
                                break M13;
                            } else {
                                v5i = 1;
                                v2i = v1i;
                                v1i = v0i;
                                v0i = v2i;
                                break M13;
                            }
                        }
                    }
                    pc = 13;
                    v7o = ((ExpDesc) v6o).value;
                    pc = 14;
                    tmpI = ((LuaValueHelper2) v3o).getXmD0(v4i, v5i, v0i, v1i);
                    v4i = tmpI;
                    pc = 16;
                    ((ExpDescValue) v7o).info = v4i;
                    v4i = 10;
                    pc = 18;
                    ((ExpDesc) v6o).kind = v4i;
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

    void handleXmZ0(int v2i) {
        xm_Z0State st = new xm_Z0State();
        st.v1o = this;
        st.v2i = v2i;
        xm_Z0_run(st);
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static void xm_Z0_run(xm_Z0State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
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
                    L0: while (true) {
                        v0i = 0xffffffff;
                        v0o = null;
                        if ((v2i == v0i && v2o == v0o)) {
                            return;
                        } else {
                            v0i = 255;
                            pc = 3;
                            tmpI = (((LuaValueHelper2) v1o).isXmV0(v2i, v0i)) ? 1 : 0;
                            pc = 4;
                            tmpI = ((LuaValueHelper2) v1o).getXmX0(v2i);
                            v2i = tmpI;
                            v2o = null;
                            continue L0;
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

    int getXmA02(int v2i) {
        xm_a0StateLc st = new xm_a0StateLc();
        st.v1o = this;
        st.v2i = v2i;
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

    private static int xm_a0_run(xm_a0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 67108863;
                    M5: {
                        if (v2i > v0i) {
                            v0i = 0;
                            break M5;
                        } else {
                            v0i = 1;
                            break M5;
                        }
                    }
                    pc = 5;
                    CompilerConstants.compilerAssert((v0i != 0));
                    v0i = 39;
                    pc = 7;
                    tmpI = CompilerConstants.createAx(v0i, v2i);
                    v2i = tmpI;
                    pc = 9;
                    v0o = ((LuaValueHelper2) v1o).luaStringHelper2;
                    pc = 10;
                    v0i = ((LuaStringHelper2) v0o).intValue8;
                    pc = 11;
                    tmpI = ((LuaValueHelper2) v1o).code(v2i, v0i);
                    v2i = tmpI;
                    resultI = v2i;
                    return resultI;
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

    void handleXmA1(int v4i) {
        xm_a1State st = new xm_a1State();
        st.v3o = this;
        st.v4i = v4i;
        xm_a1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_a1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_a1State {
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

    private static void xm_a1_run(xm_a1State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v3o).luaStringHelper2;
                    pc = 1;
                    v0o = ((LuaStringHelper2) v0o).luaStringXmTo;
                    pc = 2;
                    v1i = ((DynData) v0o).activeVarCount;
                    pc = 3;
                    v2i = ((LuaValueHelper2) v3o).shortValue2;
                    v2i = v2i - v4i;
                    v1i = v1i - v2i;
                    pc = 6;
                    ((DynData) v0o).activeVarCount = v1i;
                    L7: while (true) {
                        pc = 7;
                        v0i = ((LuaValueHelper2) v3o).shortValue2;
                        if (v0i <= v4i) {
                            return;
                        } else {
                            v0i = v0i + 0xffffffff;
                            v0i = (short) v0i;
                            pc = 11;
                            ((LuaValueHelper2) v3o).shortValue2 = (short) v0i;
                            pc = 12;
                            tmpO = ((LuaValueHelper2) v3o).getXmA0(v0i);
                            v0o = tmpO;
                            pc = 14;
                            v1i = ((LuaValueHelper2) v3o).intValue;
                            pc = 15;
                            ((LocalVariableInfo) v0o).intValue2 = v1i;
                            continue L7;
                        }
                    }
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

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    void handleXmB02(ExpDesc v6o) {
        xm_b0StateLc st = new xm_b0StateLc();
        st.v5o = this;
        st.v6o = v6o;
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

    private static void xm_b0_run(xm_b0StateLc st) {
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
        int v4i = st.v4i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v5o).handleXmI0((ExpDesc) v6o);
                    pc = 1;
                    v0i = ((ExpDesc) v6o).kind;
                    v0o = null;
                    v1i = 10;
                    v1o = null;
                    M26: {
                        if ((v0i == v1i && v0o == v1o)) {
                            pc = 25;
                            ((LuaValueHelper2) v5o).handleXmG0((ExpDesc) v6o);
                            break M26;
                        } else {
                            v1i = 11;
                            v1o = null;
                            v2i = 0;
                            M15: {
                                if ((v0i == v1i && v0o == v1o)) {
                                    break M15;
                                } else {
                                    M11: {
                                        switch (v0i) {
                                            case 1: {
                                                v0i = 2;
                                                break M11;
                                            }
                                            case 2: {
                                                v0i = 3;
                                                break M11;
                                            }
                                            case 3: {
                                                v0i = 2;
                                                break M11;
                                            }
                                            case 4: {
                                                v0i = 3;
                                                break M11;
                                            }
                                            case 5: {
                                                v0i = 3;
                                                break M11;
                                            }
                                            case 6: {
                                                break M15;
                                            }
                                            default: {
                                                pc = 8;
                                                CompilerConstants.compilerAssert((v2i != 0));
                                                break M26;
                                            }
                                        }
                                    }
                                    pc = 11;
                                    ((ExpDesc) v6o).kind = v0i;
                                    break M26;
                                }
                            }
                            pc = 15;
                            ((LuaValueHelper2) v5o).handleXmF02((ExpDesc) v6o);
                            pc = 16;
                            ((LuaValueHelper2) v5o).handleXmT02((ExpDesc) v6o);
                            pc = 17;
                            v0o = ((ExpDesc) v6o).value;
                            v3i = 20;
                            pc = 19;
                            v4i = ((ExpDescValue) v0o).info;
                            pc = 20;
                            tmpI = ((LuaValueHelper2) v5o).codeABC(v3i, v2i, v4i, v2i);
                            v2i = tmpI;
                            pc = 22;
                            ((ExpDescValue) v0o).info = v2i;
                            pc = 23;
                            ((ExpDesc) v6o).kind = v1i;
                            break M26;
                        }
                    }
                    pc = 26;
                    v0o = ((ExpDesc) v6o).falseJumps;
                    pc = 27;
                    v1i = ((IntPtr) v0o).intValue;
                    pc = 28;
                    v2o = ((ExpDesc) v6o).trueJumps;
                    pc = 29;
                    v3i = ((IntPtr) v2o).intValue;
                    pc = 30;
                    ((IntPtr) v0o).intValue = v3i;
                    pc = 31;
                    ((IntPtr) v2o).intValue = v1i;
                    pc = 32;
                    v0i = ((IntPtr) v0o).intValue;
                    pc = 33;
                    ((LuaValueHelper2) v5o).handleXmZ0(v0i);
                    pc = 34;
                    v6o = ((ExpDesc) v6o).trueJumps;
                    pc = 35;
                    v6i = ((IntPtr) v6o).intValue;
                    pc = 36;
                    ((LuaValueHelper2) v5o).handleXmZ0(v6i);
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

    void handleXmB1(int v2i) {
        xm_b1State st = new xm_b1State();
        st.v1o = this;
        st.v2i = v2i;
        xm_b1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_b1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_b1State {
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

    private static void xm_b1_run(xm_b1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v1o).handleXmQRun(v2i);
                    pc = 1;
                    v0i = ((LuaValueHelper2) v1o).shortValue4;
                    v0i = v0i + v2i;
                    v2i = (short) v0i;
                    pc = 4;
                    ((LuaValueHelper2) v1o).shortValue4 = (short) v2i;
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

    void handleXmC02(IntPtr v3o, int v4i) {
        xm_c0StateLc st = new xm_c0StateLc();
        st.v2o = this;
        st.v3o = v3o;
        st.v4i = v4i;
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
        Object v4o;
    }

    private static void xm_c0_run(xm_c0StateLc st) {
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
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0xffffffff;
                    v0o = null;
                    if ((v4i != v0i || v4o != v0o)) {
                        pc = 3;
                        v1i = ((IntPtr) v3o).intValue;
                        v1o = null;
                        M13: {
                            if ((v1i != v0i || v1o != v0o)) {
                                L7: while (true) {
                                    pc = 7;
                                    tmpI = ((LuaValueHelper2) v2o).getXmX0(v1i);
                                    v3i = tmpI;
                                    v3o = null;
                                    if ((v3i == v0i && v3o == v0o)) {
                                        pc = 12;
                                        ((LuaValueHelper2) v2o).handleXmR0(v1i, v4i);
                                        break M13;
                                    } else {
                                        v1i = v3i;
                                        continue L7;
                                    }
                                }
                            } else {
                                pc = 5;
                                ((IntPtr) v3o).intValue = v4i;
                                break M13;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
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

    void handleXmC1(int v3i, int v4i) {
        xm_c1State st = new xm_c1State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        xm_c1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_c1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_c1State {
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
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_c1_run(xm_c1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v4i = v4i + 1;
                    v0i = 0;
                    v1i = 31;
                    pc = 3;
                    tmpI = ((LuaValueHelper2) v2o).codeABC(v1i, v3i, v4i, v0i);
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

    int getXmD0(int v1i, int v2i, int v3i, int v4i) {
        xm_d0StateLc st = new xm_d0StateLc();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_d0_run(st);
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
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        int v3i;
        int v4i;
    }

    private static int xm_d0_run(xm_d0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValueHelper2) v0o).codeABC(v1i, v2i, v3i, v4i);
                    pc = 1;
                    tmpI = ((LuaValueHelper2) v0o).getXmH0();
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI;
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

    int getXmD1(LuaString luaString) {
        xm_d1State st = new xm_d1State();
        st.v3o = this;
        st.v4o = luaString;
        return xm_d1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_d1State {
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

    private static int xm_d1_run(xm_d1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v3o).luaStringHelper4;
                    pc = 1;
                    v0o = ((LuaStringHelper4) v0o).luaStringHelper2Array;
                    v1i = 0;
                    L3: while (true) {
                        pc = 3;
                        v2i = ((LuaValueHelper2) v3o).shortValue3;
                        if (v1i >= v2i) {
                            v4i = 0xffffffff;
                            resultI = v4i;
                            return resultI;
                        } else {
                            pc = 5;
                            v2o = ((Object[]) v0o)[v1i];
                            pc = 6;
                            v2o = ((UpvalueDescriptor) v2o).luaString2;
                            pc = 7;
                            tmpI = (((LuaString) v2o).isXmP0((LuaValue) v4o)) ? 1 : 0;
                            v2i = tmpI;
                            v2o = null;
                            if (v2i == 0 && v2o == null) {
                                v1i = v1i + 1;
                                continue L3;
                            } else {
                                resultI = v1i;
                                return resultI;
                            }
                        }
                    }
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

    boolean isXmE0(int v5i, ExpDesc v6o, ExpDesc v7o) {
        xm_e0StateLc st = new xm_e0StateLc();
        st.v4o = this;
        st.v5i = v5i;
        st.v6o = v6o;
        st.v7o = v7o;
        return xm_e0_run(st);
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

    private static boolean xm_e0_run(xm_e0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        double tmpD = st.tmpD;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        double v2d = st.v2d;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((ExpDesc) v6o).isNumeral()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0;
                    M131: {
                        if (v0i == 0 && v0o == null) {
                            break M131;
                        } else {
                            pc = 4;
                            tmpI = (((ExpDesc) v7o).isNumeral()) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            if (v0i != 0 || v0o != null) {
                                v0i = 16;
                                v0o = null;
                                M22: {
                                    M14: {
                                        if ((v5i == v0i && v5o == v0o)) {
                                            break M14;
                                        } else {
                                            v0i = 40;
                                            v0o = null;
                                            if ((v5i == v0i && v5o == v0o)) {
                                                break M14;
                                            } else {
                                                v0i = 17;
                                                v0o = null;
                                                if ((v5i != v0i || v5o != v0o)) {
                                                    break M22;
                                                } else {
                                                    break M14;
                                                }
                                            }
                                        }
                                    }
                                    pc = 14;
                                    v0o = ((ExpDesc) v7o).value;
                                    pc = 15;
                                    tmpO = ((ExpDescValue) v0o).getNumberValue();
                                    v0o = tmpO;
                                    pc = 17;
                                    v2o = LuaValue.LUA_NUMBER;
                                    pc = 18;
                                    tmpI = (((LuaValue) v0o).isXmP0((LuaValue) v2o)) ? 1 : 0;
                                    v0i = tmpI;
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        break M22;
                                    } else {
                                        resultI = v1i;
                                        return resultI != 0;
                                    }
                                }
                                pc = 22;
                                v0o = ((ExpDesc) v6o).value;
                                pc = 23;
                                tmpO = ((ExpDescValue) v0o).getNumberValue();
                                v0o = tmpO;
                                pc = 25;
                                v7o = ((ExpDesc) v7o).value;
                                pc = 26;
                                tmpO = ((ExpDescValue) v7o).getNumberValue();
                                v7o = tmpO;
                                v2i = 21;
                                v2o = null;
                                if ((v5i == v2i && v5o == v2o)) {
                                    break M131;
                                } else {
                                    M120: {
                                        switch (v5i) {
                                            case 13: {
                                                pc = 118;
                                                tmpO = ((LuaValue) v0o).getXmJ0((LuaValue) v7o);
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            case 14: {
                                                pc = 115;
                                                tmpO = ((LuaValue) v0o).getXmR2((LuaValue) v7o);
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            case 15: {
                                                pc = 112;
                                                tmpO = ((LuaValue) v0o).getXmZ1((LuaValue) v7o);
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            case 16: {
                                                pc = 109;
                                                tmpO = ((LuaValue) v0o).getXmO0((LuaValue) v7o);
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            case 17: {
                                                pc = 106;
                                                tmpO = ((LuaValue) v0o).getXmY1((LuaValue) v7o);
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            case 18: {
                                                pc = 103;
                                                tmpO = ((LuaValue) v0o).getXmQ1((LuaValue) v7o);
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            case 19: {
                                                pc = 100;
                                                tmpO = ((LuaValue) v0o).getCall6();
                                                v5o = tmpO;
                                                v5i = 0;
                                                break M120;
                                            }
                                            default: {
                                                switch (v5i) {
                                                    case 40: {
                                                        pc = 97;
                                                        tmpO = ((LuaValue) v0o).getXmZ0((LuaValue) v7o);
                                                        v5o = tmpO;
                                                        v5i = 0;
                                                        break M120;
                                                    }
                                                    case 41: {
                                                        pc = 90;
                                                        tmpI = (((LuaValue) v0o).isXmK1()) ? 1 : 0;
                                                        v5i = tmpI;
                                                        v5o = null;
                                                        if (v5i != 0 || v5o != null) {
                                                            pc = 94;
                                                            tmpO = ((LuaValue) v0o).getCall9();
                                                            v5o = tmpO;
                                                            v5i = 0;
                                                            break M120;
                                                        } else {
                                                            resultI = v1i;
                                                            return resultI != 0;
                                                        }
                                                    }
                                                    case 42: {
                                                        pc = 79;
                                                        tmpI = (((LuaValue) v0o).isXmK1()) ? 1 : 0;
                                                        v5i = tmpI;
                                                        v5o = null;
                                                        M89: {
                                                            if (v5i == 0 && v5o == null) {
                                                                break M89;
                                                            } else {
                                                                pc = 82;
                                                                tmpI = (((LuaValue) v7o).isXmK1()) ? 1 : 0;
                                                                v5i = tmpI;
                                                                v5o = null;
                                                                if (v5i != 0 || v5o != null) {
                                                                    pc = 86;
                                                                    tmpO = ((LuaValue) v0o).getXmO02((LuaValue) v7o);
                                                                    v5o = tmpO;
                                                                    v5i = 0;
                                                                    break M120;
                                                                } else {
                                                                    break M89;
                                                                }
                                                            }
                                                        }
                                                        resultI = v1i;
                                                        return resultI != 0;
                                                    }
                                                    case 43: {
                                                        pc = 68;
                                                        tmpI = (((LuaValue) v0o).isXmK1()) ? 1 : 0;
                                                        v5i = tmpI;
                                                        v5o = null;
                                                        M78: {
                                                            if (v5i == 0 && v5o == null) {
                                                                break M78;
                                                            } else {
                                                                pc = 71;
                                                                tmpI = (((LuaValue) v7o).isXmK1()) ? 1 : 0;
                                                                v5i = tmpI;
                                                                v5o = null;
                                                                if (v5i != 0 || v5o != null) {
                                                                    pc = 75;
                                                                    tmpO = ((LuaValue) v0o).getXmR0((LuaValue) v7o);
                                                                    v5o = tmpO;
                                                                    v5i = 0;
                                                                    break M120;
                                                                } else {
                                                                    break M78;
                                                                }
                                                            }
                                                        }
                                                        resultI = v1i;
                                                        return resultI != 0;
                                                    }
                                                    case 44: {
                                                        pc = 57;
                                                        tmpI = (((LuaValue) v0o).isXmK1()) ? 1 : 0;
                                                        v5i = tmpI;
                                                        v5o = null;
                                                        M67: {
                                                            if (v5i == 0 && v5o == null) {
                                                                break M67;
                                                            } else {
                                                                pc = 60;
                                                                tmpI = (((LuaValue) v7o).isXmK1()) ? 1 : 0;
                                                                v5i = tmpI;
                                                                v5o = null;
                                                                if (v5i != 0 || v5o != null) {
                                                                    pc = 64;
                                                                    tmpO = ((LuaValue) v0o).getXmT0((LuaValue) v7o);
                                                                    v5o = tmpO;
                                                                    v5i = 0;
                                                                    break M120;
                                                                } else {
                                                                    break M67;
                                                                }
                                                            }
                                                        }
                                                        resultI = v1i;
                                                        return resultI != 0;
                                                    }
                                                    case 45: {
                                                        pc = 46;
                                                        tmpI = (((LuaValue) v0o).isXmK1()) ? 1 : 0;
                                                        v5i = tmpI;
                                                        v5o = null;
                                                        M56: {
                                                            if (v5i == 0 && v5o == null) {
                                                                break M56;
                                                            } else {
                                                                pc = 49;
                                                                tmpI = (((LuaValue) v7o).isXmK1()) ? 1 : 0;
                                                                v5i = tmpI;
                                                                v5o = null;
                                                                if (v5i != 0 || v5o != null) {
                                                                    pc = 53;
                                                                    tmpO = ((LuaValue) v0o).getXmM2((LuaValue) v7o);
                                                                    v5o = tmpO;
                                                                    v5i = 0;
                                                                    break M120;
                                                                } else {
                                                                    break M56;
                                                                }
                                                            }
                                                        }
                                                        resultI = v1i;
                                                        return resultI != 0;
                                                    }
                                                    case 46: {
                                                        pc = 35;
                                                        tmpI = (((LuaValue) v0o).isXmK1()) ? 1 : 0;
                                                        v5i = tmpI;
                                                        v5o = null;
                                                        M45: {
                                                            if (v5i == 0 && v5o == null) {
                                                                break M45;
                                                            } else {
                                                                pc = 38;
                                                                tmpI = (((LuaValue) v7o).isXmK1()) ? 1 : 0;
                                                                v5i = tmpI;
                                                                v5o = null;
                                                                if (v5i != 0 || v5o != null) {
                                                                    pc = 42;
                                                                    tmpO = ((LuaValue) v0o).getXmN2((LuaValue) v7o);
                                                                    v5o = tmpO;
                                                                    v5i = 0;
                                                                    break M120;
                                                                } else {
                                                                    break M45;
                                                                }
                                                            }
                                                        }
                                                        resultI = v1i;
                                                        return resultI != 0;
                                                    }
                                                    default: {
                                                        pc = 32;
                                                        CompilerConstants.compilerAssert((v1i != 0));
                                                        v5i = 0;
                                                        v5o = null;
                                                        break M120;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if ((v5o == null && v5i == 0)) {
                                        break M131;
                                    } else {
                                        pc = 121;
                                        tmpD = ((LuaValue) v5o).getDoubleValue2();
                                        v2d = tmpD;
                                        pc = 123;
                                        tmpI = (Double.isNaN(v2d)) ? 1 : 0;
                                        v7i = tmpI;
                                        v7o = null;
                                        if (v7i == 0 && v7o == null) {
                                            pc = 127;
                                            v6o = ((ExpDesc) v6o).value;
                                            pc = 128;
                                            ((ExpDescValue) v6o).setNumberValue((LuaValue) v5o);
                                            v5i = 1;
                                            resultI = v5i;
                                            return resultI != 0;
                                        } else {
                                            break M131;
                                        }
                                    }
                                }
                            } else {
                                break M131;
                            }
                        }
                    }
                    resultI = v1i;
                    return resultI != 0;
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

    int getXmE1(LuaString luaString) {
        xm_e1State st = new xm_e1State();
        st.v2o = this;
        st.v3o = luaString;
        return xm_e1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_e1State {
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

    private static int xm_e1_run(xm_e1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
                    v0i = ((LuaValueHelper2) v2o).shortValue2;
                    v0i = v0i + 0xffffffff;
                    L2: while (true) {
                        if (v0i < 0) {
                            v3i = 0xffffffff;
                            resultI = v3i;
                            return resultI;
                        } else {
                            pc = 3;
                            tmpO = ((LuaValueHelper2) v2o).getXmA0(v0i);
                            v1o = tmpO;
                            pc = 5;
                            v1o = ((LocalVariableInfo) v1o).varName;
                            pc = 6;
                            tmpI = (((LuaString) v3o).isXmP0((LuaValue) v1o)) ? 1 : 0;
                            v1i = tmpI;
                            v1o = null;
                            if (v1i == 0 && v1o == null) {
                                v0i = v0i + 0xffffffff;
                                continue L2;
                            } else {
                                resultI = v0i;
                                return resultI;
                            }
                        }
                    }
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

    void handleXmF02(ExpDesc v3o) {
        xm_f0StateLc st = new xm_f0StateLc();
        st.v2o = this;
        st.v3o = v3o;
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
        Object v2o;
        Object v3o;
    }

    private static void xm_f0_run(xm_f0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ExpDesc) v3o).kind;
                    v0o = null;
                    v1i = 6;
                    v1o = null;
                    M8: {
                        if ((v0i == v1i && v0o == v1o)) {
                            break M8;
                        } else {
                            v0i = 1;
                            pc = 4;
                            ((LuaValueHelper2) v2o).handleXmB1(v0i);
                            pc = 5;
                            v1i = ((LuaValueHelper2) v2o).shortValue4;
                            v1i = v1i - v0i;
                            pc = 7;
                            ((LuaValueHelper2) v2o).handleXmG02((ExpDesc) v3o, v1i);
                            break M8;
                        }
                    }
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

    void handleXmF1(ExpDesc v5o, ExpDesc v6o) {
        xm_f1State st = new xm_f1State();
        st.v4o = this;
        st.v5o = v5o;
        st.v6o = v6o;
        xm_f1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_f1State {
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
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_f1_run(xm_f1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValueHelper2) v4o).getXmM0((ExpDesc) v5o);
                    pc = 1;
                    ((LuaValueHelper2) v4o).handleXmT02((ExpDesc) v5o);
                    pc = 2;
                    v0i = ((LuaValueHelper2) v4o).shortValue4;
                    v1i = 2;
                    pc = 4;
                    ((LuaValueHelper2) v4o).handleXmB1(v1i);
                    pc = 5;
                    v1o = ((ExpDesc) v5o).value;
                    pc = 6;
                    v1i = ((ExpDescValue) v1o).info;
                    pc = 7;
                    tmpI = ((LuaValueHelper2) v4o).getXmL0((ExpDesc) v6o);
                    v2i = tmpI;
                    v3i = 12;
                    pc = 10;
                    tmpI = ((LuaValueHelper2) v4o).codeABC(v3i, v0i, v1i, v2i);
                    pc = 11;
                    ((LuaValueHelper2) v4o).handleXmT02((ExpDesc) v6o);
                    pc = 12;
                    v6o = ((ExpDesc) v5o).value;
                    pc = 13;
                    ((ExpDescValue) v6o).info = v0i;
                    v6i = 6;
                    pc = 15;
                    ((ExpDesc) v5o).kind = v6i;
                    return;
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

    void handleXmG02(ExpDesc v5o, int v6i) {
        xm_g0StateLc st = new xm_g0StateLc();
        st.v4o = this;
        st.v5o = v5o;
        st.v6i = v6i;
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

    private static void xm_g0_run(xm_g0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v4o).handleXmI0((ExpDesc) v5o);
                    pc = 1;
                    v0i = ((ExpDesc) v5o).kind;
                    v0o = null;
                    v1i = 11;
                    v1o = null;
                    M41: {
                        if ((v0i == v1i && v0o == v1o)) {
                            pc = 38;
                            tmpO = ((LuaValueHelper2) v4o).getXmW0((ExpDesc) v5o);
                            v0o = tmpO;
                            pc = 40;
                            CompilerConstants.setArgA((InstructionPtr) v0o, v6i);
                            break M41;
                        } else {
                            v1i = 1;
                            v2i = 0;
                            M24: {
                                switch (v0i) {
                                    case 1: {
                                        pc = 36;
                                        ((LuaValueHelper2) v4o).handleXmP0(v6i, v1i);
                                        break M41;
                                    }
                                    case 2: {
                                        v3i = 2;
                                        v3o = null;
                                        M33: {
                                            if ((v0i != v3i || v0o != v3o)) {
                                                v1i = 0;
                                                break M33;
                                            } else {
                                                break M33;
                                            }
                                        }
                                        v0i = 3;
                                        pc = 34;
                                        tmpI = ((LuaValueHelper2) v4o).codeABC(v0i, v6i, v1i, v2i);
                                        break M41;
                                    }
                                    case 3: {
                                        v3i = 2;
                                        v3o = null;
                                        M33: {
                                            if ((v0i != v3i || v0o != v3o)) {
                                                v1i = 0;
                                                break M33;
                                            } else {
                                                break M33;
                                            }
                                        }
                                        v0i = 3;
                                        pc = 34;
                                        tmpI = ((LuaValueHelper2) v4o).codeABC(v0i, v6i, v1i, v2i);
                                        break M41;
                                    }
                                    case 4: {
                                        pc = 26;
                                        v0o = ((ExpDesc) v5o).value;
                                        pc = 27;
                                        v0i = ((ExpDescValue) v0o).info;
                                        break M24;
                                    }
                                    case 5: {
                                        pc = 19;
                                        v0o = ((ExpDesc) v5o).value;
                                        pc = 20;
                                        tmpO = ((ExpDescValue) v0o).getNumberValue();
                                        v0o = tmpO;
                                        pc = 22;
                                        tmpI = ((LuaValueHelper2) v4o).getXmR0((LuaValue) v0o);
                                        v0i = tmpI;
                                        break M24;
                                    }
                                    case 6: {
                                        pc = 14;
                                        v0o = ((ExpDesc) v5o).value;
                                        pc = 15;
                                        v0i = ((ExpDescValue) v0o).info;
                                        v0o = null;
                                        if ((v6i == v0i && v6o == v0o)) {
                                            break M41;
                                        } else {
                                            pc = 17;
                                            tmpI = ((LuaValueHelper2) v4o).codeABC(v2i, v6i, v0i, v2i);
                                            break M41;
                                        }
                                    }
                                    default: {
                                        M12: {
                                            if (v0i == 0 && v0o == null) {
                                                break M12;
                                            } else {
                                                v5i = 10;
                                                v5o = null;
                                                if ((v0i != v5i || v0o != v5o)) {
                                                    v1i = 0;
                                                    break M12;
                                                } else {
                                                    break M12;
                                                }
                                            }
                                        }
                                        pc = 12;
                                        CompilerConstants.compilerAssert((v1i != 0));
                                        return;
                                    }
                                }
                            }
                            pc = 24;
                            tmpI = ((LuaValueHelper2) v4o).codeK(v6i, v0i);
                            break M41;
                        }
                    }
                    pc = 41;
                    v0o = ((ExpDesc) v5o).value;
                    pc = 42;
                    ((ExpDescValue) v0o).info = v6i;
                    v6i = 6;
                    pc = 44;
                    ((ExpDesc) v5o).kind = v6i;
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

    void handleXmG1(int v4i, int v5i, int v6i) {
        xm_g1State st = new xm_g1State();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6i = v6i;
        xm_g1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_g1_run(xm_g1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v5i = v5i + 0xffffffff;
                    pc = 1;
                    v5i = v5i / 50;
                    v5i = v5i + 1;
                    v0i = 0xffffffff;
                    v0o = null;
                    v1i = 0;
                    M7: {
                        if ((v6i != v0i || v6o != v0o)) {
                            break M7;
                        } else {
                            v6i = 0;
                            break M7;
                        }
                    }
                    v0i = 511;
                    v2i = 36;
                    M16: {
                        if (v5i > v0i) {
                            pc = 12;
                            tmpI = ((LuaValueHelper2) v3o).codeABC(v2i, v4i, v6i, v1i);
                            pc = 13;
                            v6o = ((LuaValueHelper2) v3o).luaStringHelper2;
                            pc = 14;
                            v6i = ((LuaStringHelper2) v6o).intValue8;
                            pc = 15;
                            tmpI = ((LuaValueHelper2) v3o).code(v5i, v6i);
                            break M16;
                        } else {
                            pc = 10;
                            tmpI = ((LuaValueHelper2) v3o).codeABC(v2i, v4i, v6i, v5i);
                            break M16;
                        }
                    }
                    v4i = v4i + 1;
                    v4i = (short) v4i;
                    pc = 18;
                    ((LuaValueHelper2) v3o).shortValue4 = (short) v4i;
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

    void runXmH0() {
        xm_h0StateLc st = new xm_h0StateLc();
        st.v3o = this;
        xm_h0_run(st);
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

    private static void xm_h0_run(xm_h0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v3o).helperE;
                    pc = 1;
                    v0i = ((IntPtr) v0o).intValue;
                    pc = 2;
                    v1i = ((LuaValueHelper2) v3o).intValue;
                    v2i = 255;
                    pc = 4;
                    ((LuaValueHelper2) v3o).handleXmU0(v0i, v1i, v2i, v1i);
                    pc = 5;
                    v0o = ((LuaValueHelper2) v3o).helperE;
                    v1i = 0xffffffff;
                    pc = 7;
                    ((IntPtr) v0o).intValue = v1i;
                    return;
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

    void handleXmH1(ExpDesc v2o) {
        xm_h1State st = new xm_h1State();
        st.v1o = this;
        st.v2o = v2o;
        xm_h1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_h1State {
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

    private static void xm_h1_run(xm_h1State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0xffffffff;
                    pc = 1;
                    ((LuaValueHelper2) v1o).handleXmJ1((ExpDesc) v2o, v0i);
                    return;
                }
            }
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
    };
    private static final int[] xm_h1_handlers = {
        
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

    void handleXmI0(ExpDesc v7o) {
        xm_i0StateLc st = new xm_i0StateLc();
        st.v6o = this;
        st.v7o = v7o;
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
        Object v6o;
        Object v7o;
    }

    private static void xm_i0_run(xm_i0StateLc st) {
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
        int v5i = st.v5i;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ExpDesc) v7o).kind;
                    v0o = null;
                    v1i = 6;
                    v2i = 7;
                    v2o = null;
                    M41: {
                        if ((v0i == v2i && v0o == v2o)) {
                            pc = 40;
                            ((ExpDesc) v7o).kind = v1i;
                            break M41;
                        } else {
                            v3i = 8;
                            v3o = null;
                            v4i = 11;
                            v5i = 0;
                            M31: {
                                if ((v0i == v3i && v0o == v3o)) {
                                    pc = 34;
                                    v0o = ((ExpDesc) v7o).value;
                                    v1i = 5;
                                    pc = 36;
                                    v2i = ((ExpDescValue) v0o).info;
                                    pc = 37;
                                    tmpI = ((LuaValueHelper2) v6o).codeABC(v1i, v5i, v2i, v5i);
                                    v1i = tmpI;
                                    break M31;
                                } else {
                                    v3i = 9;
                                    v3o = null;
                                    if ((v0i == v3i && v0o == v3o)) {
                                        pc = 17;
                                        v0o = ((ExpDesc) v7o).value;
                                        pc = 18;
                                        v0i = ((ExpDescValue) v0o).indexKey;
                                        pc = 19;
                                        ((LuaValueHelper2) v6o).handleXmU02(v0i);
                                        pc = 20;
                                        v0o = ((ExpDesc) v7o).value;
                                        pc = 21;
                                        v3i = ((ExpDescValue) v0o).indexTableKind;
                                        v3o = null;
                                        M26: {
                                            if ((v3i != v2i || v3o != v2o)) {
                                                break M26;
                                            } else {
                                                pc = 23;
                                                v0i = ((ExpDescValue) v0o).indexTable;
                                                pc = 24;
                                                ((LuaValueHelper2) v6o).handleXmU02(v0i);
                                                v1i = 7;
                                                break M26;
                                            }
                                        }
                                        pc = 26;
                                        v0o = ((ExpDesc) v7o).value;
                                        pc = 27;
                                        v2i = ((ExpDescValue) v0o).indexTable;
                                        pc = 28;
                                        v3i = ((ExpDescValue) v0o).indexKey;
                                        pc = 29;
                                        tmpI = ((LuaValueHelper2) v6o).codeABC(v1i, v5i, v2i, v3i);
                                        v1i = tmpI;
                                        break M31;
                                    } else {
                                        v1i = 12;
                                        v1o = null;
                                        M15: {
                                            if ((v0i == v1i && v0o == v1o)) {
                                                break M15;
                                            } else {
                                                v1i = 13;
                                                v1o = null;
                                                if ((v0i == v1i && v0o == v1o)) {
                                                    break M15;
                                                } else {
                                                    break M41;
                                                }
                                            }
                                        }
                                        pc = 15;
                                        ((LuaValueHelper2) v6o).handleXmI1((ExpDesc) v7o);
                                        break M41;
                                    }
                                }
                            }
                            pc = 31;
                            ((ExpDescValue) v0o).info = v1i;
                            pc = 32;
                            ((ExpDesc) v7o).kind = v4i;
                            break M41;
                        }
                    }
                    return;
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

    void handleXmI1(ExpDesc v3o) {
        xm_i1State st = new xm_i1State();
        st.v2o = this;
        st.v3o = v3o;
        xm_i1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_i1State {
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

    private static void xm_i1_run(xm_i1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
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
                    v0i = ((ExpDesc) v3o).kind;
                    v0o = null;
                    v1i = 12;
                    v1o = null;
                    M20: {
                        if ((v0i != v1i || v0o != v1o)) {
                            v1i = 13;
                            v1o = null;
                            if ((v0i != v1i || v0o != v1o)) {
                                break M20;
                            } else {
                                pc = 14;
                                tmpO = ((LuaValueHelper2) v2o).getXmW0((ExpDesc) v3o);
                                v0o = tmpO;
                                v1i = 2;
                                pc = 17;
                                CompilerConstants.setArgB((InstructionPtr) v0o, v1i);
                                v0i = 11;
                                pc = 19;
                                ((ExpDesc) v3o).kind = v0i;
                                break M20;
                            }
                        } else {
                            v0i = 6;
                            pc = 4;
                            ((ExpDesc) v3o).kind = v0i;
                            pc = 5;
                            v0o = ((ExpDesc) v3o).value;
                            pc = 6;
                            tmpI = ((LuaValueHelper2) v2o).getXmV0((ExpDesc) v3o);
                            v3i = tmpI;
                            pc = 8;
                            tmpI = SubstringHelper.getC(v3i);
                            v3i = tmpI;
                            pc = 10;
                            ((ExpDescValue) v0o).info = v3i;
                            break M20;
                        }
                    }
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

    void handleXmJ02(BlockCount v3o, boolean z) {
        xm_j0StateLc st = new xm_j0StateLc();
        st.v2o = this;
        st.v3o = v3o;
        st.v4i = (z ? 1 : 0);
        xm_j0_run(st);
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
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_j0_run(xm_j0StateLc st) {
        int pc = st.intValue;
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
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((BlockCount) v3o).isLoop = (v4i != 0);
                    pc = 1;
                    v4i = ((LuaValueHelper2) v2o).shortValue2;
                    v4o = null;
                    pc = 2;
                    ((BlockCount) v3o).activeLocalCount = (short) v4i;
                    pc = 3;
                    v0o = ((LuaValueHelper2) v2o).luaStringHelper2;
                    pc = 4;
                    v0o = ((LuaStringHelper2) v0o).luaStringXmTo;
                    pc = 5;
                    v1i = ((DynData) v0o).labelCount;
                    v1i = (short) v1i;
                    pc = 7;
                    ((BlockCount) v3o).firstLabel = (short) v1i;
                    pc = 8;
                    v0i = ((DynData) v0o).pendingGotoCount;
                    v0i = (short) v0i;
                    pc = 10;
                    ((BlockCount) v3o).firstGoto = (short) v0i;
                    v0i = 0;
                    pc = 12;
                    ((BlockCount) v3o).hasUpvalue = (v0i != 0);
                    pc = 13;
                    v1o = ((LuaValueHelper2) v2o).luaValueXmTo;
                    pc = 14;
                    ((BlockCount) v3o).previous = (BlockCount) v1o;
                    pc = 15;
                    ((LuaValueHelper2) v2o).luaValueXmTo = (BlockCount) v3o;
                    pc = 16;
                    v3i = ((LuaValueHelper2) v2o).shortValue4;
                    v3o = null;
                    M19: {
                        if ((v3i != v4i || v3o != v4o)) {
                            break M19;
                        } else {
                            v0i = 1;
                            break M19;
                        }
                    }
                    pc = 19;
                    CompilerConstants.compilerAssert((v0i != 0));
                    return;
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

    void handleXmJ1(ExpDesc v4o, int v5i) {
        xm_j1State st = new xm_j1State();
        st.v3o = this;
        st.v4o = v4o;
        st.v5i = v5i;
        xm_j1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_j1_run(xm_j1State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ExpDesc) v4o).kind;
                    v0o = null;
                    v1i = 12;
                    v1o = null;
                    v2i = 1;
                    M20: {
                        if ((v0i != v1i || v0o != v1o)) {
                            v1i = 13;
                            v1o = null;
                            if ((v0i != v1i || v0o != v1o)) {
                                break M20;
                            } else {
                                pc = 11;
                                tmpO = ((LuaValueHelper2) v3o).getXmW0((ExpDesc) v4o);
                                v0o = tmpO;
                                v5i = v5i + v2i;
                                pc = 14;
                                CompilerConstants.setArgB((InstructionPtr) v0o, v5i);
                                pc = 15;
                                tmpO = ((LuaValueHelper2) v3o).getXmW0((ExpDesc) v4o);
                                v4o = tmpO;
                                pc = 17;
                                v5i = ((LuaValueHelper2) v3o).shortValue4;
                                pc = 18;
                                CompilerConstants.setArgA((InstructionPtr) v4o, v5i);
                                pc = 19;
                                ((LuaValueHelper2) v3o).handleXmB1(v2i);
                                break M20;
                            }
                        } else {
                            pc = 4;
                            tmpO = ((LuaValueHelper2) v3o).getXmW0((ExpDesc) v4o);
                            v4o = tmpO;
                            v5i = v5i + v2i;
                            pc = 7;
                            CompilerConstants.setArgC((InstructionPtr) v4o, v5i);
                            break M20;
                        }
                    }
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

    void handleXmK0(int v5i, String v6o) {
        xm_k0StateLc st = new xm_k0StateLc();
        st.v4o = this;
        st.v5i = v5i;
        st.v6o = v6o;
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

    private static void xm_k0_run(xm_k0StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v4o).luaStringHelper4;
                    pc = 1;
                    v0i = ((LuaStringHelper4) v0o).intValue10;
                    v0o = null;
                    v1i = 32;
                    M9: {
                        if (v0i != 0 || v0o != null) {
                            pc = 18;
                            v0o = ((LuaValueHelper2) v4o).luaStringHelper2;
                            pc = 19;
                            v0o = ((LuaStringHelper2) v0o).globalsHelperLuaString;
                            pc = 21;
                            v2o = new StringBuilder();
                            v3o = "function at line ";
                            pc = 23;
                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                            pc = 24;
                            v3o = ((LuaValueHelper2) v4o).luaStringHelper4;
                            pc = 25;
                            v3i = ((LuaStringHelper4) v3o).intValue10;
                            pc = 26;
                            tmpO = ((StringBuilder) v2o).append(v3i);
                            v3o = " has more than ";
                            break M9;
                        } else {
                            pc = 4;
                            v0o = ((LuaValueHelper2) v4o).luaStringHelper2;
                            pc = 5;
                            v0o = ((LuaStringHelper2) v0o).globalsHelperLuaString;
                            pc = 7;
                            v2o = new StringBuilder();
                            v3o = "main function has more than ";
                            break M9;
                        }
                    }
                    pc = 9;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 10;
                    tmpO = ((StringBuilder) v2o).append(v5i);
                    pc = 11;
                    tmpO = ((StringBuilder) v2o).append((char) v1i);
                    pc = 12;
                    tmpO = ((StringBuilder) v2o).append((String) v6o);
                    pc = 13;
                    tmpO = ((StringBuilder) v2o).toString();
                    v5o = tmpO;
                    pc = 15;
                    tmpO = ((CompileState) v0o).formatMessage((String) v5o);
                    v5o = tmpO;
                    pc = 29;
                    v6o = ((LuaValueHelper2) v4o).luaStringHelper2;
                    v0i = 0;
                    pc = 31;
                    ((LuaStringHelper2) v6o).handleXmT0((String) v5o, v0i);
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

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    int getXmL0(ExpDesc v7o) {
        xm_l0StateLc st = new xm_l0StateLc();
        st.v6o = this;
        st.v7o = v7o;
        return xm_l0_run(st);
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

    private static int xm_l0_run(xm_l0StateLc st) {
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
                    pc = 0;
                    ((LuaValueHelper2) v6o).handleXmQ0((ExpDesc) v7o);
                    pc = 1;
                    v0i = ((ExpDesc) v7o).kind;
                    v0o = null;
                    v1i = 255;
                    v2i = 2;
                    v2o = null;
                    v3i = 4;
                    v3o = null;
                    v4i = 1;
                    v4o = null;
                    M46: {
                        M27: {
                            if ((v0i == v4i && v0o == v4o)) {
                                break M27;
                            } else {
                                if ((v0i == v2i && v0o == v2o)) {
                                    break M27;
                                } else {
                                    v5i = 3;
                                    v5o = null;
                                    if ((v0i == v5i && v0o == v5o)) {
                                        break M27;
                                    } else {
                                        M21: {
                                            if ((v0i == v3i && v0o == v3o)) {
                                                break M21;
                                            } else {
                                                v2i = 5;
                                                v2o = null;
                                                if ((v0i == v2i && v0o == v2o)) {
                                                    pc = 14;
                                                    v0o = ((ExpDesc) v7o).value;
                                                    pc = 15;
                                                    tmpO = ((ExpDescValue) v0o).getNumberValue();
                                                    v2o = tmpO;
                                                    pc = 17;
                                                    tmpI = ((LuaValueHelper2) v6o).getXmR0((LuaValue) v2o);
                                                    v2i = tmpI;
                                                    pc = 19;
                                                    ((ExpDescValue) v0o).info = v2i;
                                                    pc = 20;
                                                    ((ExpDesc) v7o).kind = v3i;
                                                    break M21;
                                                } else {
                                                    break M46;
                                                }
                                            }
                                        }
                                        pc = 21;
                                        v0o = ((ExpDesc) v7o).value;
                                        pc = 22;
                                        v0i = ((ExpDescValue) v0o).info;
                                        if (v0i > v1i) {
                                            break M46;
                                        } else {
                                            pc = 24;
                                            tmpI = SubstringHelper.getL(v0i);
                                            v7i = tmpI;
                                            resultI = v7i;
                                            return resultI;
                                        }
                                    }
                                }
                            }
                        }
                        pc = 27;
                        v5i = ((LuaValueHelper2) v6o).intValue3;
                        if (v5i > v1i) {
                            break M46;
                        } else {
                            pc = 29;
                            v1o = ((ExpDesc) v7o).value;
                            M39: {
                                if ((v0i != v4i || v0o != v4o)) {
                                    M37: {
                                        if ((v0i != v2i || v0o != v2o)) {
                                            v4i = 0;
                                            break M37;
                                        } else {
                                            break M37;
                                        }
                                    }
                                    pc = 37;
                                    tmpI = ((LuaValueHelper2) v6o).getXmNRun((v4i != 0));
                                    v0i = tmpI;
                                    break M39;
                                } else {
                                    pc = 31;
                                    tmpI = ((LuaValueHelper2) v6o).getXmQ0();
                                    v0i = tmpI;
                                    break M39;
                                }
                            }
                            pc = 39;
                            ((ExpDescValue) v1o).info = v0i;
                            pc = 40;
                            ((ExpDesc) v7o).kind = v3i;
                            pc = 41;
                            v7o = ((ExpDesc) v7o).value;
                            pc = 42;
                            v7i = ((ExpDescValue) v7o).info;
                            pc = 43;
                            tmpI = SubstringHelper.getL(v7i);
                            v7i = tmpI;
                            resultI = v7i;
                            return resultI;
                        }
                    }
                    pc = 46;
                    tmpI = ((LuaValueHelper2) v6o).getXmM0((ExpDesc) v7o);
                    v7i = tmpI;
                    resultI = v7i;
                    return resultI;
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

    void handleXmL1(ExpDesc v6o, ExpDesc v7o) {
        xm_l1State st = new xm_l1State();
        st.v5o = this;
        st.v6o = v6o;
        st.v7o = v7o;
        xm_l1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_l1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_l1State {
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

    private static void xm_l1_run(xm_l1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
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
                    pc = 0;
                    v0i = ((ExpDesc) v6o).kind;
                    v0o = null;
                    v1i = 7;
                    v1o = null;
                    if ((v0i == v1i && v0o == v1o)) {
                        pc = 28;
                        ((LuaValueHelper2) v5o).handleXmT02((ExpDesc) v7o);
                        pc = 29;
                        v6o = ((ExpDesc) v6o).value;
                        pc = 30;
                        v6i = ((ExpDescValue) v6o).info;
                        pc = 31;
                        ((LuaValueHelper2) v5o).handleXmP02((ExpDesc) v7o, v6i);
                        return;
                    } else {
                        v2i = 0;
                        v3i = 9;
                        v3o = null;
                        v4i = 8;
                        v4o = null;
                        M26: {
                            if ((v0i == v4i && v0o == v4o)) {
                                pc = 21;
                                tmpI = ((LuaValueHelper2) v5o).getXmM0((ExpDesc) v7o);
                                v0i = tmpI;
                                pc = 23;
                                v6o = ((ExpDesc) v6o).value;
                                pc = 24;
                                v6i = ((ExpDescValue) v6o).info;
                                pc = 25;
                                tmpI = ((LuaValueHelper2) v5o).codeABC(v3i, v0i, v6i, v2i);
                                break M26;
                            } else {
                                if ((v0i == v3i && v0o == v3o)) {
                                    pc = 10;
                                    v0o = ((ExpDesc) v6o).value;
                                    pc = 11;
                                    v0i = ((ExpDescValue) v0o).indexTableKind;
                                    v0o = null;
                                    M14: {
                                        if ((v0i != v1i || v0o != v1o)) {
                                            break M14;
                                        } else {
                                            v4i = 10;
                                            break M14;
                                        }
                                    }
                                    pc = 14;
                                    tmpI = ((LuaValueHelper2) v5o).getXmL0((ExpDesc) v7o);
                                    v0i = tmpI;
                                    pc = 16;
                                    v6o = ((ExpDesc) v6o).value;
                                    pc = 17;
                                    v1i = ((ExpDescValue) v6o).indexTable;
                                    pc = 18;
                                    v6i = ((ExpDescValue) v6o).indexKey;
                                    pc = 19;
                                    tmpI = ((LuaValueHelper2) v5o).codeABC(v4i, v1i, v6i, v0i);
                                    break M26;
                                } else {
                                    pc = 8;
                                    CompilerConstants.compilerAssert((v2i != 0));
                                    break M26;
                                }
                            }
                        }
                        pc = 26;
                        ((LuaValueHelper2) v5o).handleXmT02((ExpDesc) v7o);
                        return;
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

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    int getXmM0(ExpDesc v3o) {
        xm_m0StateLc st = new xm_m0StateLc();
        st.v2o = this;
        st.v3o = v3o;
        return xm_m0_run(st);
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static int xm_m0_run(xm_m0StateLc st) {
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
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v2o).handleXmI0((ExpDesc) v3o);
                    pc = 1;
                    v0i = ((ExpDesc) v3o).kind;
                    v0o = null;
                    v1i = 6;
                    v1o = null;
                    M7: {
                        M16: {
                            if ((v0i != v1i || v0o != v1o)) {
                                break M16;
                            } else {
                                pc = 4;
                                tmpI = (((ExpDesc) v3o).hasJumps()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i != 0 || v0o != null) {
                                    pc = 10;
                                    v0o = ((ExpDesc) v3o).value;
                                    pc = 11;
                                    v0i = ((ExpDescValue) v0o).info;
                                    pc = 12;
                                    v1i = ((LuaValueHelper2) v2o).shortValue2;
                                    if (v0i < v1i) {
                                        break M16;
                                    } else {
                                        pc = 14;
                                        ((LuaValueHelper2) v2o).handleXmP02((ExpDesc) v3o, v0i);
                                        break M7;
                                    }
                                } else {
                                    break M7;
                                }
                            }
                        }
                        pc = 16;
                        ((LuaValueHelper2) v2o).handleXmO0((ExpDesc) v3o);
                        break M7;
                    }
                    pc = 7;
                    v3o = ((ExpDesc) v3o).value;
                    pc = 8;
                    v3i = ((ExpDescValue) v3o).info;
                    resultI = v3i;
                    return resultI;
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

    int getXmM1(LuaString luaString) {
        xm_m1State st = new xm_m1State();
        st.v0o = this;
        st.v1o = luaString;
        return xm_m1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_m1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_m1State {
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

    private static int xm_m1_run(xm_m1State st) {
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
                    tmpI = ((LuaValueHelper2) v0o).getXmMRun((LuaValue) v1o);
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI;
                }
            }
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
    };
    private static final int[] xm_m1_handlers = {
        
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

    void handleXmN0(ExpDesc v3o) {
        xm_n0StateLc st = new xm_n0StateLc();
        st.v2o = this;
        st.v3o = v3o;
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
        Object v2o;
        Object v3o;
    }

    private static void xm_n0_run(xm_n0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ExpDesc) v3o).kind;
                    v0o = null;
                    v1i = 8;
                    v1o = null;
                    M7: {
                        M6: {
                            if ((v0i != v1i || v0o != v1o)) {
                                break M6;
                            } else {
                                pc = 3;
                                tmpI = (((ExpDesc) v3o).hasJumps()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    break M7;
                                } else {
                                    break M6;
                                }
                            }
                        }
                        pc = 6;
                        tmpI = ((LuaValueHelper2) v2o).getXmM0((ExpDesc) v3o);
                        break M7;
                    }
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

    void handleXmO0(ExpDesc v3o) {
        xm_o0StateLc st = new xm_o0StateLc();
        st.v2o = this;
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
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
    }

    private static void xm_o0_run(xm_o0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v2o).handleXmI0((ExpDesc) v3o);
                    pc = 1;
                    ((LuaValueHelper2) v2o).handleXmT02((ExpDesc) v3o);
                    v0i = 1;
                    pc = 3;
                    ((LuaValueHelper2) v2o).handleXmB1(v0i);
                    pc = 4;
                    v1i = ((LuaValueHelper2) v2o).shortValue4;
                    v1i = v1i - v0i;
                    pc = 6;
                    ((LuaValueHelper2) v2o).handleXmP02((ExpDesc) v3o, v1i);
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

    void handleXmP02(ExpDesc v6o, int v7i) {
        xm_p0StateLc st = new xm_p0StateLc();
        st.v5o = this;
        st.v6o = v6o;
        st.v7i = v7i;
        xm_p0_run(st);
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
    }

    private static void xm_p0_run(xm_p0StateLc st) {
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
        int v7i = st.v7i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaValueHelper2) v5o).handleXmG02((ExpDesc) v6o, v7i);
                    pc = 1;
                    v0i = ((ExpDesc) v6o).kind;
                    v0o = null;
                    v1i = 10;
                    v1o = null;
                    M8: {
                        if ((v0i != v1i || v0o != v1o)) {
                            break M8;
                        } else {
                            pc = 4;
                            v0o = ((ExpDesc) v6o).trueJumps;
                            pc = 5;
                            v2o = ((ExpDesc) v6o).value;
                            pc = 6;
                            v2i = ((ExpDescValue) v2o).info;
                            pc = 7;
                            ((LuaValueHelper2) v5o).handleXmC02((IntPtr) v0o, v2i);
                            break M8;
                        }
                    }
                    pc = 8;
                    tmpI = (((ExpDesc) v6o).hasJumps()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    v2i = 0xffffffff;
                    M47: {
                        if (v0i == 0 && v0o == null) {
                            break M47;
                        } else {
                            pc = 12;
                            v0o = ((ExpDesc) v6o).trueJumps;
                            pc = 13;
                            v0i = ((IntPtr) v0o).intValue;
                            pc = 14;
                            tmpI = (((LuaValueHelper2) v5o).isXmN0(v0i)) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            M39: {
                                M26: {
                                    if (v0i != 0 || v0o != null) {
                                        break M26;
                                    } else {
                                        pc = 17;
                                        v0o = ((ExpDesc) v6o).falseJumps;
                                        pc = 18;
                                        v0i = ((IntPtr) v0o).intValue;
                                        pc = 19;
                                        tmpI = (((LuaValueHelper2) v5o).isXmN0(v0i)) ? 1 : 0;
                                        v0i = tmpI;
                                        v0o = null;
                                        if (v0i == 0 && v0o == null) {
                                            v1i = 0xffffffff;
                                            v4i = 0xffffffff;
                                            break M39;
                                        } else {
                                            break M26;
                                        }
                                    }
                                }
                                pc = 26;
                                v0i = ((ExpDesc) v6o).kind;
                                v0o = null;
                                M32: {
                                    if ((v0i != v1i || v0o != v1o)) {
                                        pc = 30;
                                        tmpI = ((LuaValueHelper2) v5o).getXmH0();
                                        v0i = tmpI;
                                        break M32;
                                    } else {
                                        v0i = 0xffffffff;
                                        break M32;
                                    }
                                }
                                v1i = 0;
                                v3i = 1;
                                pc = 34;
                                tmpI = ((LuaValueHelper2) v5o).getXmXRun(v7i, v1i, v3i);
                                v4i = tmpI;
                                pc = 36;
                                tmpI = ((LuaValueHelper2) v5o).getXmXRun(v7i, v3i, v1i);
                                v1i = tmpI;
                                pc = 38;
                                ((LuaValueHelper2) v5o).handleXmW0(v0i);
                                break M39;
                            }
                            pc = 39;
                            tmpI = ((LuaValueHelper2) v5o).getXmZ0();
                            v0i = tmpI;
                            pc = 41;
                            v3o = ((ExpDesc) v6o).falseJumps;
                            pc = 42;
                            v3i = ((IntPtr) v3o).intValue;
                            pc = 43;
                            ((LuaValueHelper2) v5o).handleXmU0(v3i, v0i, v7i, v4i);
                            pc = 44;
                            v3o = ((ExpDesc) v6o).trueJumps;
                            pc = 45;
                            v3i = ((IntPtr) v3o).intValue;
                            pc = 46;
                            ((LuaValueHelper2) v5o).handleXmU0(v3i, v0i, v7i, v1i);
                            break M47;
                        }
                    }
                    pc = 47;
                    v0o = ((ExpDesc) v6o).falseJumps;
                    pc = 48;
                    v1o = ((ExpDesc) v6o).trueJumps;
                    pc = 49;
                    ((IntPtr) v1o).intValue = v2i;
                    pc = 50;
                    ((IntPtr) v0o).intValue = v2i;
                    pc = 51;
                    v0o = ((ExpDesc) v6o).value;
                    pc = 52;
                    ((ExpDescValue) v0o).info = v7i;
                    v7i = 6;
                    pc = 54;
                    ((ExpDesc) v6o).kind = v7i;
                    return;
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

    void handleXmQ0(ExpDesc v2o) {
        xm_q0StateLc st = new xm_q0StateLc();
        st.v1o = this;
        st.v2o = v2o;
        xm_q0_run(st);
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
        Object v1o;
        Object v2o;
    }

    private static void xm_q0_run(xm_q0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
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
                    tmpI = (((ExpDesc) v2o).hasJumps()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M6: {
                        if (v0i == 0 && v0o == null) {
                            pc = 5;
                            ((LuaValueHelper2) v1o).handleXmI0((ExpDesc) v2o);
                            break M6;
                        } else {
                            pc = 3;
                            tmpI = ((LuaValueHelper2) v1o).getXmM0((ExpDesc) v2o);
                            break M6;
                        }
                    }
                    return;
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

    void handleXmR0(int v4i, int v5i) {
        xm_r0StateLc st = new xm_r0StateLc();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_r0_run(xm_r0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v1o = ((LuaValueHelper2) v3o).luaStringHelper4;
                    pc = 2;
                    v1o = ((LuaStringHelper4) v1o).intArray;
                    pc = 3;
                    v0o = new InstructionPtr((int[]) v1o, v4i);
                    v1i = 1;
                    v4i = v4i + v1i;
                    v4i = v5i - v4i;
                    v2i = 0xffffffff;
                    v2o = null;
                    M11: {
                        if ((v5i == v2i && v5o == v2o)) {
                            v1i = 0;
                            break M11;
                        } else {
                            break M11;
                        }
                    }
                    pc = 11;
                    CompilerConstants.compilerAssert((v1i != 0));
                    pc = 12;
                    tmpI = Math.abs(v4i);
                    v5i = tmpI;
                    v1i = 131071;
                    M19: {
                        if (v5i <= v1i) {
                            break M19;
                        } else {
                            pc = 16;
                            v5o = ((LuaValueHelper2) v3o).luaStringHelper2;
                            v1o = "control structure too long";
                            pc = 18;
                            ((LuaStringHelper2) v5o).handleXmJ12((String) v1o);
                            break M19;
                        }
                    }
                    pc = 19;
                    CompilerConstants.setArgSBx((InstructionPtr) v0o, v4i);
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

    void handleXmS02(int v3i) {
        xm_s0StateLc st = new xm_s0StateLc();
        st.v2o = this;
        st.v3i = v3i;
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
        Object v2o;
        int v3i;
    }

    private static void xm_s0_run(xm_s0StateLc st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v2o).luaStringHelper4;
                    pc = 1;
                    v0o = ((LuaStringHelper4) v0o).intArray2;
                    pc = 2;
                    v1i = ((LuaValueHelper2) v2o).intValue;
                    v1i = v1i + 0xffffffff;
                    pc = 4;
                    ((int[]) v0o)[v1i] = v3i;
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

    void handleXmT02(ExpDesc v3o) {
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
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_t0_run(xm_t0StateLc st) {
        int pc = st.intValue;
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
                    v0i = ((ExpDesc) v3o).kind;
                    v0o = null;
                    v1i = 6;
                    v1o = null;
                    M6: {
                        if ((v0i != v1i || v0o != v1o)) {
                            break M6;
                        } else {
                            pc = 3;
                            v3o = ((ExpDesc) v3o).value;
                            pc = 4;
                            v3i = ((ExpDescValue) v3o).info;
                            pc = 5;
                            ((LuaValueHelper2) v2o).handleXmU02(v3i);
                            break M6;
                        }
                    }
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

    public String toString() {
        xm_toStringState st = new xm_toStringState();
        st.v2o = this;
        return xm_toString_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_toString_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_toStringState {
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

    private static String xm_toString_run(xm_toStringState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new StringBuilder();
                    v1o = "FuncState [pc=";
                    pc = 3;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 4;
                    v1i = ((LuaValueHelper2) v2o).intValue;
                    pc = 5;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", lasttarget=";
                    pc = 7;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 8;
                    v1i = ((LuaValueHelper2) v2o).intValue2;
                    pc = 9;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", nk=";
                    pc = 11;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 12;
                    v1i = ((LuaValueHelper2) v2o).intValue3;
                    pc = 13;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", np=";
                    pc = 15;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 16;
                    v1i = ((LuaValueHelper2) v2o).intValue4;
                    pc = 17;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", firstlocal=";
                    pc = 19;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 20;
                    v1i = ((LuaValueHelper2) v2o).intValue5;
                    pc = 21;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", nlocvars=";
                    pc = 23;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 24;
                    v1i = ((LuaValueHelper2) v2o).shortValue;
                    pc = 25;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", nactvar=";
                    pc = 27;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 28;
                    v1i = ((LuaValueHelper2) v2o).shortValue2;
                    pc = 29;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", nups=";
                    pc = 31;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 32;
                    v1i = ((LuaValueHelper2) v2o).shortValue3;
                    pc = 33;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1o = ", freereg=";
                    pc = 35;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 36;
                    v1i = ((LuaValueHelper2) v2o).shortValue4;
                    pc = 37;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1i = 93;
                    pc = 39;
                    tmpO = ((StringBuilder) v0o).append((char) v1i);
                    pc = 40;
                    tmpO = ((StringBuilder) v0o).toString();
                    v0o = tmpO;
                    resultO = v0o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_toString_handler(pc, e);
                if (h < 0) {
                    xm_toString_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_toString_ctypes = {
    };
    private static final int[] xm_toString_handlers = {
        
    };
    private static int xm_toString_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_toString_handlers.length; i += 4) {
            if (pc < xm_toString_handlers[i] || pc >= xm_toString_handlers[i + 1]) {
                continue;
            }
            int ti = xm_toString_handlers[i + 3];
            if (ti < 0 || xm_toString_ctypes[ti].isInstance(obj)) {
                return xm_toString_handlers[i + 2];
            }
        }
        return -1;
    }

    void handleXmU02(int v3i) {
        xm_u0StateLc st = new xm_u0StateLc();
        st.v2o = this;
        st.v3i = v3i;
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
        Object v2o;
        int v3i;
        Object v3o;
    }

    private static void xm_u0_run(xm_u0StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (SubstringHelper.isK(v3i)) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M14: {
                        if (v0i != 0 || v0o != null) {
                            break M14;
                        } else {
                            pc = 3;
                            v0i = ((LuaValueHelper2) v2o).shortValue2;
                            if (v3i < v0i) {
                                break M14;
                            } else {
                                pc = 5;
                                v0i = ((LuaValueHelper2) v2o).shortValue4;
                                v1i = 1;
                                v0i = v0i - v1i;
                                v0i = (short) v0i;
                                v0o = null;
                                pc = 9;
                                ((LuaValueHelper2) v2o).shortValue4 = (short) v0i;
                                M13: {
                                    if ((v3i != v0i || v3o != v0o)) {
                                        v1i = 0;
                                        break M13;
                                    } else {
                                        break M13;
                                    }
                                }
                                pc = 13;
                                CompilerConstants.compilerAssert((v1i != 0));
                                break M14;
                            }
                        }
                    }
                    return;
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

    int getXmV0(ExpDesc v2o) {
        xm_v0StateLc st = new xm_v0StateLc();
        st.v1o = this;
        st.v2o = v2o;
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_v0_run(xm_v0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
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
                    v0o = ((LuaValueHelper2) v1o).luaStringHelper4;
                    pc = 1;
                    v0o = ((LuaStringHelper4) v0o).intArray;
                    pc = 2;
                    v2o = ((ExpDesc) v2o).value;
                    pc = 3;
                    v2i = ((ExpDescValue) v2o).info;
                    pc = 4;
                    v2i = ((int[]) v0o)[v2i];
                    resultI = v2i;
                    return resultI;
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

    InstructionPtr getXmW0(ExpDesc v3o) {
        xm_w0StateLc st = new xm_w0StateLc();
        st.v2o = this;
        st.v3o = v3o;
        return xm_w0_run(st);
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static InstructionPtr xm_w0_run(xm_w0StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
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
                    pc = 1;
                    v1o = ((LuaValueHelper2) v2o).luaStringHelper4;
                    pc = 2;
                    v1o = ((LuaStringHelper4) v1o).intArray;
                    pc = 3;
                    v3o = ((ExpDesc) v3o).value;
                    pc = 4;
                    v3i = ((ExpDescValue) v3o).info;
                    pc = 5;
                    v0o = new InstructionPtr((int[]) v1o, v3i);
                    resultO = v0o;
                    return (InstructionPtr) resultO;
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

    int getXmX0(int v3i) {
        xm_x0StateLc st = new xm_x0StateLc();
        st.v2o = this;
        st.v3i = v3i;
        return xm_x0_run(st);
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static int xm_x0_run(xm_x0StateLc st) {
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
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaValueHelper2) v2o).luaStringHelper4;
                    pc = 1;
                    v0o = ((LuaStringHelper4) v0o).intArray;
                    pc = 2;
                    v0i = ((int[]) v0o)[v3i];
                    pc = 3;
                    tmpI = SubstringHelper.getH(v0i);
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0xffffffff;
                    v1o = null;
                    if ((v0i != v1i || v0o != v1o)) {
                        v3i = v3i + 1;
                        v3i = v3i + v0i;
                        resultI = v3i;
                        return resultI;
                    } else {
                        resultI = v1i;
                        return resultI;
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

    InstructionPtr getXmY0(int v4i) {
        xm_y0StateLc st = new xm_y0StateLc();
        st.v3o = this;
        st.v4i = v4i;
        return xm_y0_run(st);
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
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static InstructionPtr xm_y0_run(xm_y0StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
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
                    pc = 1;
                    v1o = ((LuaValueHelper2) v3o).luaStringHelper4;
                    pc = 2;
                    v1o = ((LuaStringHelper4) v1o).intArray;
                    pc = 3;
                    v0o = new InstructionPtr((int[]) v1o, v4i);
                    v1i = 1;
                    M21: {
                        if (v4i < v1i) {
                            break M21;
                        } else {
                            pc = 6;
                            v4o = ((InstructionPtr) v0o).intArray;
                            pc = 7;
                            v2i = ((InstructionPtr) v0o).intValue;
                            v2i = v2i - v1i;
                            pc = 9;
                            v4i = ((int[]) v4o)[v2i];
                            pc = 10;
                            tmpI = SubstringHelper.getI(v4i);
                            v4i = tmpI;
                            pc = 12;
                            tmpI = (SubstringHelper.isR(v4i)) ? 1 : 0;
                            v4i = tmpI;
                            v4o = null;
                            if (v4i == 0 && v4o == null) {
                                break M21;
                            } else {
                                pc = 16;
                                v2o = ((InstructionPtr) v0o).intArray;
                                pc = 17;
                                v0i = ((InstructionPtr) v0o).intValue;
                                v0i = v0i - v1i;
                                pc = 19;
                                v4o = new InstructionPtr((int[]) v2o, v0i);
                                resultO = v4o;
                                return (InstructionPtr) resultO;
                            }
                        }
                    }
                    resultO = v0o;
                    return (InstructionPtr) resultO;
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

    /* ------------------------------------------------------------- *
     *  .method z0()I
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    int getXmZ0() {
        xm_z0StateLc st = new xm_z0StateLc();
        st.v1o = this;
        return xm_z0_run(st);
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
        Object v1o;
    }

    private static int xm_z0_run(xm_z0StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaValueHelper2) v1o).intValue;
                    pc = 1;
                    ((LuaValueHelper2) v1o).intValue2 = v0i;
                    resultI = v0i;
                    return resultI;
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
}
