package org.vekendian.nexus.lua.compiler;


import java.lang.reflect.Array;

import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.SubstringHelper;
import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;


/** Lua compiler constants base (luaj Constants): instruction encoding/patching helpers, compiler assert and array grow/realloc utilities. */
public abstract class CompilerConstants extends SubstringHelper {
    protected CompilerConstants() {
    }

    public static void setArgSBx(InstructionPtr instruction, int signedBx) {
        xm_AState st = new xm_AState();
        st.v1o = instruction;
        st.v2i = signedBx;
        xm_A_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_A_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_AState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_A_run(xm_AState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 131071;
                    v2i = v2i + v0i;
                    pc = 2;
                    CompilerConstants.setArgBx((InstructionPtr) v1o, v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_A_handler(pc, e);
                if (h < 0) {
                    xm_A_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_A_ctypes = {
    };
    private static final int[] xm_A_handlers = {
        
    };
    private static int xm_A_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_A_handlers.length; i += 4) {
            if (pc < xm_A_handlers[i] || pc >= xm_A_handlers[i + 1]) {
                continue;
            }
            int ti = xm_A_handlers[i + 3];
            if (ti < 0 || xm_A_ctypes[ti].isInstance(obj)) {
                return xm_A_handlers[i + 2];
            }
        }
        return -1;
    }

    public static void setOpcode(InstructionPtr instruction, int opcode) {
        xm_BState st = new xm_BState();
        st.v1o = instruction;
        st.v2i = opcode;
        xm_B_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_B_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_BState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_B_run(xm_BState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((InstructionPtr) v1o).get();
                    v0i = tmpI;
                    v0i = v0i & 0xffffffc0;
                    v2i = v2i & 63;
                    v2i = v2i | v0i;
                    pc = 5;
                    ((InstructionPtr) v1o).set(v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_B_handler(pc, e);
                if (h < 0) {
                    xm_B_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_B_ctypes = {
    };
    private static final int[] xm_B_handlers = {
        
    };
    private static int xm_B_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_B_handlers.length; i += 4) {
            if (pc < xm_B_handlers[i] || pc >= xm_B_handlers[i + 1]) {
                continue;
            }
            int ti = xm_B_handlers[i + 3];
            if (ti < 0 || xm_B_ctypes[ti].isInstance(obj)) {
                return xm_B_handlers[i + 2];
            }
        }
        return -1;
    }

    protected static void compilerAssert(boolean condition) {
        xm_CState st = new xm_CState();
        st.v1i = (condition ? 1 : 0);
        xm_C_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_C_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_CState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_C_run(xm_CState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    if (v1i == 0 && v1o == null) {
                        v0o = "compiler assert failed";
                        pc = 4;
                        v1o = new LuaValueException((String) v0o);
                        pc = 5;
                        throw (Throwable) v1o;
                    } else {
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_C_handler(pc, e);
                if (h < 0) {
                    xm_C_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_C_ctypes = {
    };
    private static final int[] xm_C_handlers = {
        
    };
    private static int xm_C_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_C_handlers.length; i += 4) {
            if (pc < xm_C_handlers[i] || pc >= xm_C_handlers[i + 1]) {
                continue;
            }
            int ti = xm_C_handlers[i + 3];
            if (ti < 0 || xm_C_ctypes[ti].isInstance(obj)) {
                return xm_C_handlers[i + 2];
            }
        }
        return -1;
    }

    static LabelDesc[] grow(LabelDesc[] array, int minSize) {
        xm_DState st = new xm_DState();
        st.v2o = array;
        st.v3i = minSize;
        return xm_D_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_D_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_DState {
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
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LabelDesc[] xm_D_run(xm_DState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 2;
                    M10: {
                        if ((v2o != null || v2i != 0)) {
                            pc = 4;
                            v1i = Array.getLength(v2o);
                            if (v1i >= v3i) {
                                break M10;
                            } else {
                                pc = 6;
                                v3i = Array.getLength(v2o);
                                v3i = v3i * 2;
                                pc = 8;
                                tmpO = CompilerConstants.realloc((LabelDesc[]) v2o, v3i);
                                v2o = tmpO;
                                break M10;
                            }
                        } else {
                            pc = 2;
                            v2o = new LabelDesc[v0i];
                            break M10;
                        }
                    }
                    resultO = v2o;
                    return (LabelDesc[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_D_handler(pc, e);
                if (h < 0) {
                    xm_D_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_D_ctypes = {
    };
    private static final int[] xm_D_handlers = {
        
    };
    private static int xm_D_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_D_handlers.length; i += 4) {
            if (pc < xm_D_handlers[i] || pc >= xm_D_handlers[i + 1]) {
                continue;
            }
            int ti = xm_D_handlers[i + 3];
            if (ti < 0 || xm_D_ctypes[ti].isInstance(obj)) {
                return xm_D_handlers[i + 2];
            }
        }
        return -1;
    }

    static char[] realloc(char[] array, int newSize) {
        xm_EState st = new xm_EState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_E_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_E_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_EState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static char[] xm_E_run(xm_EState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new char[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (char[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_E_handler(pc, e);
                if (h < 0) {
                    xm_E_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_E_ctypes = {
    };
    private static final int[] xm_E_handlers = {
        
    };
    private static int xm_E_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_E_handlers.length; i += 4) {
            if (pc < xm_E_handlers[i] || pc >= xm_E_handlers[i + 1]) {
                continue;
            }
            int ti = xm_E_handlers[i + 3];
            if (ti < 0 || xm_E_ctypes[ti].isInstance(obj)) {
                return xm_E_handlers[i + 2];
            }
        }
        return -1;
    }

    static int[] realloc(int[] array, int newSize) {
        xm_FState st = new xm_FState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_F_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_F_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_FState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int[] xm_F_run(xm_FState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new int[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (int[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_F_handler(pc, e);
                if (h < 0) {
                    xm_F_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_F_ctypes = {
    };
    private static final int[] xm_F_handlers = {
        
    };
    private static int xm_F_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_F_handlers.length; i += 4) {
            if (pc < xm_F_handlers[i] || pc >= xm_F_handlers[i + 1]) {
                continue;
            }
            int ti = xm_F_handlers[i + 3];
            if (ti < 0 || xm_F_ctypes[ti].isInstance(obj)) {
                return xm_F_handlers[i + 2];
            }
        }
        return -1;
    }

    static LocalVariableInfo[] realloc(LocalVariableInfo[] array, int newSize) {
        xm_GState st = new xm_GState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_G_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_G_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_GState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LocalVariableInfo[] xm_G_run(xm_GState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new LocalVariableInfo[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (LocalVariableInfo[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_G_handler(pc, e);
                if (h < 0) {
                    xm_G_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_G_ctypes = {
    };
    private static final int[] xm_G_handlers = {
        
    };
    private static int xm_G_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_G_handlers.length; i += 4) {
            if (pc < xm_G_handlers[i] || pc >= xm_G_handlers[i + 1]) {
                continue;
            }
            int ti = xm_G_handlers[i + 3];
            if (ti < 0 || xm_G_ctypes[ti].isInstance(obj)) {
                return xm_G_handlers[i + 2];
            }
        }
        return -1;
    }

    static UpvalueDescriptor[] realloc(UpvalueDescriptor[] array, int newSize) {
        xm_HState st = new xm_HState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_H_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_H_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_HState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static UpvalueDescriptor[] xm_H_run(xm_HState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new UpvalueDescriptor[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (UpvalueDescriptor[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_H_handler(pc, e);
                if (h < 0) {
                    xm_H_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_H_ctypes = {
    };
    private static final int[] xm_H_handlers = {
        
    };
    private static int xm_H_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_H_handlers.length; i += 4) {
            if (pc < xm_H_handlers[i] || pc >= xm_H_handlers[i + 1]) {
                continue;
            }
            int ti = xm_H_handlers[i + 3];
            if (ti < 0 || xm_H_ctypes[ti].isInstance(obj)) {
                return xm_H_handlers[i + 2];
            }
        }
        return -1;
    }

    static LabelDesc[] realloc(LabelDesc[] array, int newSize) {
        xm_IState st = new xm_IState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_I_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_I_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_IState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LabelDesc[] xm_I_run(xm_IState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new LabelDesc[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (LabelDesc[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_I_handler(pc, e);
                if (h < 0) {
                    xm_I_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_I_ctypes = {
    };
    private static final int[] xm_I_handlers = {
        
    };
    private static int xm_I_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_I_handlers.length; i += 4) {
            if (pc < xm_I_handlers[i] || pc >= xm_I_handlers[i + 1]) {
                continue;
            }
            int ti = xm_I_handlers[i + 3];
            if (ti < 0 || xm_I_ctypes[ti].isInstance(obj)) {
                return xm_I_handlers[i + 2];
            }
        }
        return -1;
    }

    static VarDesc[] realloc(VarDesc[] array, int newSize) {
        xm_JState st = new xm_JState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_J_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_J_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_JState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static VarDesc[] xm_J_run(xm_JState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new VarDesc[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (VarDesc[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_J_handler(pc, e);
                if (h < 0) {
                    xm_J_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_J_ctypes = {
    };
    private static final int[] xm_J_handlers = {
        
    };
    private static int xm_J_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_J_handlers.length; i += 4) {
            if (pc < xm_J_handlers[i] || pc >= xm_J_handlers[i + 1]) {
                continue;
            }
            int ti = xm_J_handlers[i + 3];
            if (ti < 0 || xm_J_ctypes[ti].isInstance(obj)) {
                return xm_J_handlers[i + 2];
            }
        }
        return -1;
    }

    static LuaValue[] realloc(LuaValue[] array, int newSize) {
        xm_KState st = new xm_KState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_K_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_K_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_KState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LuaValue[] xm_K_run(xm_KState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new LuaValue[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (LuaValue[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_K_handler(pc, e);
                if (h < 0) {
                    xm_K_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_K_ctypes = {
    };
    private static final int[] xm_K_handlers = {
        
    };
    private static int xm_K_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_K_handlers.length; i += 4) {
            if (pc < xm_K_handlers[i] || pc >= xm_K_handlers[i + 1]) {
                continue;
            }
            int ti = xm_K_handlers[i + 3];
            if (ti < 0 || xm_K_ctypes[ti].isInstance(obj)) {
                return xm_K_handlers[i + 2];
            }
        }
        return -1;
    }

    static LuaStringHelper4[] realloc(LuaStringHelper4[] array, int newSize) {
        xm_LState st = new xm_LState();
        st.v2o = array;
        st.v3i = newSize;
        return xm_L_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_L_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_LState {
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
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LuaStringHelper4[] xm_L_run(xm_LState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = new LuaStringHelper4[v3i];
                    M7: {
                        if ((v2o == null && v2i == 0)) {
                            break M7;
                        } else {
                            pc = 2;
                            v1i = Array.getLength(v2o);
                            pc = 3;
                            tmpI = Math.min(v1i, v3i);
                            v3i = tmpI;
                            v1i = 0;
                            pc = 6;
                            System.arraycopy(v2o, v1i, v0o, v1i, v3i);
                            break M7;
                        }
                    }
                    resultO = v0o;
                    return (LuaStringHelper4[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_L_handler(pc, e);
                if (h < 0) {
                    xm_L_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_L_ctypes = {
    };
    private static final int[] xm_L_handlers = {
        
    };
    private static int xm_L_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_L_handlers.length; i += 4) {
            if (pc < xm_L_handlers[i] || pc >= xm_L_handlers[i + 1]) {
                continue;
            }
            int ti = xm_L_handlers[i + 3];
            if (ti < 0 || xm_L_ctypes[ti].isInstance(obj)) {
                return xm_L_handlers[i + 2];
            }
        }
        return -1;
    }

    public static int createABC(int opcode, int a, int b, int c) {
        xm_sState st = new xm_sState();
        st.v0i = opcode;
        st.v1i = a;
        st.v2i = b;
        st.v3i = c;
        return xm_s_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_s_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_sState {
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
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_s_run(xm_sState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = v0i & 63;
                    v1i = v1i << 6;
                    v1i = v1i & 16320;
                    v0i = v0i | v1i;
                    v1i = v2i << 23;
                    v2i = 0xff800000;
                    v1i = v1i & v2i;
                    v0i = v0i | v1i;
                    v1i = v3i << 14;
                    v2i = 8372224;
                    v1i = v1i & v2i;
                    v0i = v0i | v1i;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_s_handler(pc, e);
                if (h < 0) {
                    xm_s_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_s_ctypes = {
    };
    private static final int[] xm_s_handlers = {
        
    };
    private static int xm_s_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_s_handlers.length; i += 4) {
            if (pc < xm_s_handlers[i] || pc >= xm_s_handlers[i + 1]) {
                continue;
            }
            int ti = xm_s_handlers[i + 3];
            if (ti < 0 || xm_s_ctypes[ti].isInstance(obj)) {
                return xm_s_handlers[i + 2];
            }
        }
        return -1;
    }

    public static int createABx(int opcode, int a, int bx) {
        xm_tState st = new xm_tState();
        st.v0i = opcode;
        st.v1i = a;
        st.v2i = bx;
        return xm_t_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_t_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_tState {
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
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_t_run(xm_tState st) {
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
                    v0i = v0i & 63;
                    v1i = v1i << 6;
                    v1i = v1i & 16320;
                    v0i = v0i | v1i;
                    v1i = v2i << 14;
                    v1i = v1i & 0xffffc000;
                    v0i = v0i | v1i;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_t_handler(pc, e);
                if (h < 0) {
                    xm_t_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_t_ctypes = {
    };
    private static final int[] xm_t_handlers = {
        
    };
    private static int xm_t_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_t_handlers.length; i += 4) {
            if (pc < xm_t_handlers[i] || pc >= xm_t_handlers[i + 1]) {
                continue;
            }
            int ti = xm_t_handlers[i + 3];
            if (ti < 0 || xm_t_ctypes[ti].isInstance(obj)) {
                return xm_t_handlers[i + 2];
            }
        }
        return -1;
    }

    public static int createAx(int opcode, int ax) {
        xm_uState st = new xm_uState();
        st.v0i = opcode;
        st.v1i = ax;
        return xm_u_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_u_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_uState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_u_run(xm_uState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = v0i & 63;
                    v1i = v1i << 6;
                    v1i = v1i & 0xffffffc0;
                    v0i = v0i | v1i;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_u_handler(pc, e);
                if (h < 0) {
                    xm_u_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_u_ctypes = {
    };
    private static final int[] xm_u_handlers = {
        
    };
    private static int xm_u_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_u_handlers.length; i += 4) {
            if (pc < xm_u_handlers[i] || pc >= xm_u_handlers[i + 1]) {
                continue;
            }
            int ti = xm_u_handlers[i + 3];
            if (ti < 0 || xm_u_ctypes[ti].isInstance(obj)) {
                return xm_u_handlers[i + 2];
            }
        }
        return -1;
    }

    public static void setArgA(InstructionPtr instruction, int a) {
        xm_vState st = new xm_vState();
        st.v1o = instruction;
        st.v2i = a;
        xm_v_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_v_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_vState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_v_run(xm_vState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((InstructionPtr) v1o).get();
                    v0i = tmpI;
                    v0i = v0i & 0xffffc03f;
                    v2i = v2i << 6;
                    v2i = v2i & 16320;
                    v2i = v2i | v0i;
                    pc = 6;
                    ((InstructionPtr) v1o).set(v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_v_handler(pc, e);
                if (h < 0) {
                    xm_v_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_v_ctypes = {
    };
    private static final int[] xm_v_handlers = {
        
    };
    private static int xm_v_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_v_handlers.length; i += 4) {
            if (pc < xm_v_handlers[i] || pc >= xm_v_handlers[i + 1]) {
                continue;
            }
            int ti = xm_v_handlers[i + 3];
            if (ti < 0 || xm_v_ctypes[ti].isInstance(obj)) {
                return xm_v_handlers[i + 2];
            }
        }
        return -1;
    }

    public static void setArgA(int[] code, int index, int a) {
        xm_wState st = new xm_wState();
        st.v1o = code;
        st.v2i = index;
        st.v3i = a;
        xm_w_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_w_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_wState {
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
        long v3j;
        Object v3o;
        double v3d;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_w_run(xm_wState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((int[]) v1o)[v2i];
                    v0i = v0i & 0xffffc03f;
                    v3i = v3i << 6;
                    v3i = v3i & 16320;
                    v3i = v3i | v0i;
                    pc = 5;
                    ((int[]) v1o)[v2i] = v3i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_w_handler(pc, e);
                if (h < 0) {
                    xm_w_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_w_ctypes = {
    };
    private static final int[] xm_w_handlers = {
        
    };
    private static int xm_w_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_w_handlers.length; i += 4) {
            if (pc < xm_w_handlers[i] || pc >= xm_w_handlers[i + 1]) {
                continue;
            }
            int ti = xm_w_handlers[i + 3];
            if (ti < 0 || xm_w_ctypes[ti].isInstance(obj)) {
                return xm_w_handlers[i + 2];
            }
        }
        return -1;
    }

    public static void setArgB(InstructionPtr instruction, int b) {
        xm_xState st = new xm_xState();
        st.v2o = instruction;
        st.v3i = b;
        xm_x_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_x_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_xState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_x_run(xm_xState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((InstructionPtr) v2o).get();
                    v0i = tmpI;
                    v1i = 8388607;
                    v0i = v0i & v1i;
                    v3i = v3i << 23;
                    v1i = 0xff800000;
                    v3i = v3i & v1i;
                    v3i = v3i | v0i;
                    pc = 8;
                    ((InstructionPtr) v2o).set(v3i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_x_handler(pc, e);
                if (h < 0) {
                    xm_x_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_x_ctypes = {
    };
    private static final int[] xm_x_handlers = {
        
    };
    private static int xm_x_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_x_handlers.length; i += 4) {
            if (pc < xm_x_handlers[i] || pc >= xm_x_handlers[i + 1]) {
                continue;
            }
            int ti = xm_x_handlers[i + 3];
            if (ti < 0 || xm_x_ctypes[ti].isInstance(obj)) {
                return xm_x_handlers[i + 2];
            }
        }
        return -1;
    }

    public static void setArgBx(InstructionPtr instruction, int bx) {
        xm_yState st = new xm_yState();
        st.v1o = instruction;
        st.v2i = bx;
        xm_y_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_y_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_yState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_y_run(xm_yState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((InstructionPtr) v1o).get();
                    v0i = tmpI;
                    v0i = v0i & 16383;
                    v2i = v2i << 14;
                    v2i = v2i & 0xffffc000;
                    v2i = v2i | v0i;
                    pc = 6;
                    ((InstructionPtr) v1o).set(v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_y_handler(pc, e);
                if (h < 0) {
                    xm_y_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_y_ctypes = {
    };
    private static final int[] xm_y_handlers = {
        
    };
    private static int xm_y_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_y_handlers.length; i += 4) {
            if (pc < xm_y_handlers[i] || pc >= xm_y_handlers[i + 1]) {
                continue;
            }
            int ti = xm_y_handlers[i + 3];
            if (ti < 0 || xm_y_ctypes[ti].isInstance(obj)) {
                return xm_y_handlers[i + 2];
            }
        }
        return -1;
    }

    /* ------------------------------------------------------------- *
     *  .method public static z(Lgg_g/d;I)V
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    public static void setArgC(InstructionPtr instruction, int c) {
        xm_zState st = new xm_zState();
        st.v2o = instruction;
        st.v3i = c;
        xm_z_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_z_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_zState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_z_run(xm_zState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((InstructionPtr) v2o).get();
                    v0i = tmpI;
                    v1i = 0xff803fff;
                    v0i = v0i & v1i;
                    v3i = v3i << 14;
                    v1i = 8372224;
                    v3i = v3i & v1i;
                    v3i = v3i | v0i;
                    pc = 8;
                    ((InstructionPtr) v2o).set(v3i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_z_handler(pc, e);
                if (h < 0) {
                    xm_z_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_z_ctypes = {
    };
    private static final int[] xm_z_handlers = {
        
    };
    private static int xm_z_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_z_handlers.length; i += 4) {
            if (pc < xm_z_handlers[i] || pc >= xm_z_handlers[i + 1]) {
                continue;
            }
            int ti = xm_z_handlers[i + 3];
            if (ti < 0 || xm_z_ctypes[ti].isInstance(obj)) {
                return xm_z_handlers[i + 2];
            }
        }
        return -1;
    }
}
