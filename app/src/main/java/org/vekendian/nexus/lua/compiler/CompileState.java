package org.vekendian.nexus.lua.compiler;


import java.io.InputStream;
import java.util.Hashtable;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;


public class CompileState {

    int nestedCallCount = 0;

    private Hashtable hashtable = new Hashtable();

    public CompileState() {
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public LuaString cachedLuaString(LuaString luaString) {
        xm_aState st = new xm_aState();
        st.v1o = this;
        st.v2o = luaString;
        return xm_a_run(st);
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
        Object v1o;
        Object v2o;
    }

    private static LuaString xm_a_run(xm_aState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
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
                    v0o = ((CompileState) v1o).hashtable;
                    pc = 1;
                    tmpO = ((Hashtable) v0o).get(v2o);
                    v0o = tmpO;
                    v0o = (LuaString) v0o;
                    v0i = 0;
                    if ((v0o == null && v0i == 0)) {
                        pc = 6;
                        v0o = ((CompileState) v1o).hashtable;
                        pc = 7;
                        tmpO = ((Hashtable) v0o).put(v2o, v2o);
                        resultO = v2o;
                        return (LuaString) resultO;
                    } else {
                        resultO = v0o;
                        return (LuaString) resultO;
                    }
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public LuaStringHelper4 parse(InputStream inputStream, String v6o) {
        xm_bState st = new xm_bState();
        st.v4o = this;
        st.v5o = inputStream;
        st.v6o = v6o;
        return xm_b_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_b_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_bState {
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

    private static LuaStringHelper4 xm_b_run(xm_bState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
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
                    pc = 1;
                    v0o = new LuaStringHelper2((CompileState) v4o, (InputStream) v5o);
                    pc = 3;
                    v1o = new LuaValueHelper2();
                    pc = 4;
                    ((LuaStringHelper2) v0o).luaValueHelper22 = (LuaValueHelper2) v1o;
                    pc = 5;
                    tmpI = ((InputStream) v5o).read();
                    v2i = tmpI;
                    pc = 7;
                    tmpO = LuaValue.getLuaString11((String) v6o);
                    v3o = tmpO;
                    pc = 9;
                    ((LuaStringHelper2) v0o).handleXmY1((CompileState) v4o, v2i, (InputStream) v5o, (LuaString) v3o);
                    pc = 11;
                    v5o = new LuaStringHelper4();
                    pc = 12;
                    ((LuaValueHelper2) v1o).luaStringHelper4 = (LuaStringHelper4) v5o;
                    pc = 13;
                    tmpO = LuaValue.getLuaString11((String) v6o);
                    v6o = tmpO;
                    pc = 15;
                    ((LuaStringHelper4) v5o).luaString2 = (LuaString) v6o;
                    pc = 16;
                    ((LuaStringHelper2) v0o).handleXmA1((LuaValueHelper2) v1o);
                    pc = 17;
                    v5o = ((LuaValueHelper2) v1o).luaValueHelper2;
                    v5i = 0;
                    v6i = 0;
                    M24: {
                        if ((v5o != null || v5i != 0)) {
                            v5i = 0;
                            break M24;
                        } else {
                            v5i = 1;
                            break M24;
                        }
                    }
                    pc = 24;
                    CompilerConstants.compilerAssert((v5i != 0));
                    pc = 25;
                    v5o = ((LuaStringHelper2) v0o).luaStringXmTo;
                    v5i = 0;
                    M34: {
                        M33: {
                            if ((v5o == null && v5i == 0)) {
                                break M33;
                            } else {
                                pc = 27;
                                v0i = ((DynData) v5o).activeVarCount;
                                v0o = null;
                                if (v0i != 0 || v0o != null) {
                                    break M34;
                                } else {
                                    pc = 29;
                                    v0i = ((DynData) v5o).pendingGotoCount;
                                    v0o = null;
                                    if (v0i != 0 || v0o != null) {
                                        break M34;
                                    } else {
                                        pc = 31;
                                        v5i = ((DynData) v5o).labelCount;
                                        v5o = null;
                                        if (v5i != 0 || v5o != null) {
                                            break M34;
                                        } else {
                                            break M33;
                                        }
                                    }
                                }
                            }
                        }
                        v6i = 1;
                        break M34;
                    }
                    pc = 34;
                    CompilerConstants.compilerAssert((v6i != 0));
                    pc = 35;
                    v5o = ((LuaValueHelper2) v1o).luaStringHelper4;
                    resultO = v5o;
                    return (LuaStringHelper4) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_b_handler(pc, e);
                if (h < 0) {
                    xm_b_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_b_ctypes = {
    };
    private static final int[] xm_b_handlers = {
        
    };
    private static int xm_b_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_b_handlers.length; i += 4) {
            if (pc < xm_b_handlers[i] || pc >= xm_b_handlers[i + 1]) {
                continue;
            }
            int ti = xm_b_handlers[i + 3];
            if (ti < 0 || xm_b_ctypes[ti].isInstance(obj)) {
                return xm_b_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public LuaString internString(String v1o) {
        xm_cState st = new xm_cState();
        st.v0o = this;
        st.v1o = v1o;
        return xm_c_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_c_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_cState {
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

    private static LuaString xm_c_run(xm_cState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = LuaString.getBytes((String) v1o);
                    v1o = tmpO;
                    pc = 2;
                    tmpO = ((CompileState) v0o).cachedLuaString((LuaString) v1o);
                    v1o = tmpO;
                    resultO = v1o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_c_handler(pc, e);
                if (h < 0) {
                    xm_c_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_c_ctypes = {
    };
    private static final int[] xm_c_handlers = {
        
    };
    private static int xm_c_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_c_handlers.length; i += 4) {
            if (pc < xm_c_handlers[i] || pc >= xm_c_handlers[i + 1]) {
                continue;
            }
            int ti = xm_c_handlers[i + 3];
            if (ti < 0 || xm_c_ctypes[ti].isInstance(obj)) {
                return xm_c_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public LuaString internLuaString(LuaString luaString) {
        xm_dState st = new xm_dState();
        st.v0o = this;
        st.v1o = luaString;
        return xm_d_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_dState {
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

    private static LuaString xm_d_run(xm_dState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((CompileState) v0o).cachedLuaString((LuaString) v1o);
                    v1o = tmpO;
                    resultO = v1o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_d_handler(pc, e);
                if (h < 0) {
                    xm_d_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_d_ctypes = {
    };
    private static final int[] xm_d_handlers = {
        
    };
    private static int xm_d_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_d_handlers.length; i += 4) {
            if (pc < xm_d_handlers[i] || pc >= xm_d_handlers[i + 1]) {
                continue;
            }
            int ti = xm_d_handlers[i + 3];
            if (ti < 0 || xm_d_ctypes[ti].isInstance(obj)) {
                return xm_d_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine (dex: public e(Ljava/lang/String;)Ljava/lang/String;); original bytecode is overlaid at build time (tools/overlay).
    public String formatMessage(String v1o) {
        xm_eState st = new xm_eState();
        st.v0o = this;
        st.v1o = v1o;
        return xm_e_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_eState {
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
        Object v1o;
    }

    private static String xm_e_run(xm_eState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    resultO = v1o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_e_handler(pc, e);
                if (h < 0) {
                    xm_e_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_e_ctypes = {
    };
    private static final int[] xm_e_handlers = {
        
    };
    private static int xm_e_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_e_handlers.length; i += 4) {
            if (pc < xm_e_handlers[i] || pc >= xm_e_handlers[i + 1]) {
                continue;
            }
            int ti = xm_e_handlers[i + 3];
            if (ti < 0 || xm_e_ctypes[ti].isInstance(obj)) {
                return xm_e_handlers[i + 2];
            }
        }
        return -1;
    }
}
