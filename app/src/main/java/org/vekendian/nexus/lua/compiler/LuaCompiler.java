package org.vekendian.nexus.lua.compiler;


import java.io.InputStream;

import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.GlobalsCallback;
import org.vekendian.nexus.lua.GlobalsLuaFunctionCallback;
import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;


public class LuaCompiler extends CompilerConstants implements GlobalsCallback, GlobalsLuaFunctionCallback {

    public static final LuaCompiler INSTANCE = new LuaCompiler();

    protected LuaCompiler() {
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public static void install(Globals globals) {
        xm_MState st = new xm_MState();
        st.v1o = globals;
        xm_M_run(st);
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
        Object v1o;
    }

    private static void xm_M_run(xm_MState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = LuaCompiler.INSTANCE;
                    pc = 1;
                    ((Globals) v1o).globalsCallback = (GlobalsCallback) v0o;
                    pc = 2;
                    ((Globals) v1o).globalsLuaFunctionCallback = (GlobalsLuaFunctionCallback) v0o;
                    return;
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public LuaFunction load(LuaStringHelper4 v2o, String v3o, LuaValue luaValue) {
        xm_aState st = new xm_aState();
        st.v1o = this;
        st.v2o = v2o;
        st.v3o = v3o;
        st.v4o = luaValue;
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
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
    }

    private static LuaFunction xm_a_run(xm_aState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 1;
                    pc = 2;
                    v3o = new LuaClosure((LuaStringHelper4) v2o, (LuaValue) v4o, (v0i != 0));
                    resultO = v3o;
                    return (LuaFunction) resultO;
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

    // Translated state machine (dex: public b(Ljava/io/InputStream;Ljava/lang/String;)Lluaj/h;); original bytecode is overlaid at build time (tools/overlay).
    @Override
    public LuaStringHelper4 compile(InputStream inputStream, String v3o) {
        xm_bState st = new xm_bState();
        st.v1o = this;
        st.v2o = inputStream;
        st.v3o = v3o;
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static LuaStringHelper4 xm_b_run(xm_bState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new CompileState();
                    pc = 2;
                    tmpO = ((CompileState) v0o).parse((InputStream) v2o, (String) v3o);
                    v2o = tmpO;
                    resultO = v2o;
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
}
