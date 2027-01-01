package org.vekendian.nexus.lua.compiler;


import java.io.DataOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;

import org.vekendian.nexus.lua.ExpectedFoundHelper;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper2;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;


public class DumpState {

    DataOutputStream writer;

    boolean flag;

    boolean flag2;

    private boolean flag3 = true;

    private int intValue = 0;

    private int intValue2 = 8;

    int status = 0;

    public DumpState(OutputStream outputStream, boolean strip, boolean rewriteCode) {
        this.writer = new DataOutputStream(outputStream);
        this.flag = strip;
        this.flag2 = rewriteCode;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public static int dump(LuaStringHelper4 v1o, OutputStream outputStream, boolean z, boolean z2) {
        xm_aState st = new xm_aState();
        st.v1o = v1o;
        st.v2o = outputStream;
        st.v3i = (z ? 1 : 0);
        st.v4i = (z2 ? 1 : 0);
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
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        int v4i;
    }

    private static int xm_a_run(xm_aState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new DumpState((OutputStream) v2o, (v3i != 0), (v4i != 0));
                    pc = 2;
                    ((DumpState) v0o).dumpHeader();
                    v2o = null;
                    pc = 4;
                    ((DumpState) v0o).dumpFunction((LuaStringHelper4) v1o, (LuaString) v2o);
                    pc = 5;
                    v1i = ((DumpState) v0o).status;
                    resultI = v1i;
                    return resultI;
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
    void dumpChar(int v2i) {
        xm_bState st = new xm_bState();
        st.v1o = this;
        st.v2i = v2i;
        xm_b_run(st);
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
    }

    private static void xm_b_run(xm_bState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((DumpState) v1o).writer;
                    pc = 1;
                    ((DataOutputStream) v0o).write(v2i);
                    return;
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
    void dumpCode(LuaStringHelper4 v4o) {
        xm_cState st = new xm_cState();
        st.v3o = this;
        st.v4o = v4o;
        xm_c_run(st);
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

    private static void xm_c_run(xm_cState st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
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
                    v0o = ((LuaStringHelper4) v4o).intArray;
                    pc = 1;
                    v1i = Array.getLength(v0o);
                    pc = 2;
                    ((DumpState) v3o).dumpInt(v1i);
                    pc = 3;
                    v2i = (((DumpState) v3o).flag2 ? 1 : 0);
                    v2o = null;
                    M6: {
                        if (v2i == 0 && v2o == null) {
                            break M6;
                        } else {
                            pc = 5;
                            v0o = new int[v1i];
                            break M6;
                        }
                    }
                    M8: {
                        if (v2i == 0 && v2o == null) {
                            break M8;
                        } else {
                            pc = 7;
                            tmpO = LuaStringHelper2.getXmXRun2((LuaStringHelper4) v4o, (int[]) v0o);
                            break M8;
                        }
                    }
                    v4i = 0;
                    L9: while (true) {
                        if (v4i >= v1i) {
                            return;
                        } else {
                            pc = 10;
                            v2i = ((int[]) v0o)[v4i];
                            pc = 11;
                            ((DumpState) v3o).dumpInt(v2i);
                            v4i = v4i + 1;
                            continue L9;
                        }
                    }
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

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpConstants(LuaStringHelper4 v11o) {
        xm_dState st = new xm_dState();
        st.v10o = this;
        st.v11o = v11o;
        xm_d_run(st);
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
    }

    private static void xm_d_run(xm_dState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        double tmpD = st.tmpD;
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
        int v5i = st.v5i;
        Object v5o = st.v5o;
        double v5d = st.v5d;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((DumpState) v10o).writer;
                    pc = 1;
                    v1o = ((LuaStringHelper4) v11o).luaValueArray;
                    pc = 2;
                    v2i = Array.getLength(v1o);
                    pc = 3;
                    ((DumpState) v10o).dumpInt(v2i);
                    v3i = 0;
                    v4i = 0;
                    L6: while (true) {
                        if (v4i >= v2i) {
                            pc = 83;
                            v0o = ((LuaStringHelper4) v11o).luaStringHelper4Array;
                            pc = 84;
                            v0i = Array.getLength(v0o);
                            pc = 85;
                            ((DumpState) v10o).dumpInt(v0i);
                            L86: while (true) {
                                if (v3i >= v0i) {
                                    return;
                                } else {
                                    pc = 87;
                                    v1o = ((LuaStringHelper4) v11o).luaStringHelper4Array;
                                    pc = 88;
                                    v1o = ((Object[]) v1o)[v3i];
                                    pc = 89;
                                    v2o = ((LuaStringHelper4) v11o).luaString2;
                                    pc = 90;
                                    ((DumpState) v10o).dumpFunction((LuaStringHelper4) v1o, (LuaString) v2o);
                                    v3i = v3i + 1;
                                    continue L86;
                                }
                            }
                        } else {
                            pc = 7;
                            v5o = ((Object[]) v1o)[v4i];
                            pc = 8;
                            tmpI = ((LuaValue) v5o).getIntValue13();
                            v6i = tmpI;
                            v6o = null;
                            M81: {
                                if (v6i == 0 && v6o == null) {
                                    pc = 80;
                                    ((DataOutputStream) v0o).write(v3i);
                                    break M81;
                                } else {
                                    v7i = 1;
                                    v7o = null;
                                    if ((v6i == v7i && v6o == v7o)) {
                                        pc = 75;
                                        ((DataOutputStream) v0o).write(v7i);
                                        pc = 76;
                                        tmpI = (((LuaValue) v5o).isFlag122()) ? 1 : 0;
                                        v5i = tmpI;
                                        pc = 78;
                                        ((DumpState) v10o).dumpChar(v5i);
                                        break M81;
                                    } else {
                                        v8i = 4;
                                        v8o = null;
                                        v9i = 3;
                                        v9o = null;
                                        if ((v6i == v9i && v6o == v9o)) {
                                            pc = 31;
                                            v6i = ((DumpState) v10o).intValue;
                                            v6o = null;
                                            M44: {
                                                if (v6i == 0 && v6o == null) {
                                                    break M44;
                                                } else {
                                                    M40: {
                                                        if ((v6i == v7i && v6o == v7o)) {
                                                            pc = 60;
                                                            tmpI = (((LuaValue) v5o).isXmH1()) ? 1 : 0;
                                                            v6i = tmpI;
                                                            v6o = null;
                                                            if (v6i == 0 && v6o == null) {
                                                                pc = 67;
                                                                v0o = new StringBuilder();
                                                                v1o = "not an integer: ";
                                                                pc = 69;
                                                                tmpO = ((StringBuilder) v0o).append((String) v1o);
                                                                pc = 70;
                                                                tmpO = ((StringBuilder) v0o).append(v5o);
                                                                pc = 71;
                                                                tmpO = ((StringBuilder) v0o).toString();
                                                                v0o = tmpO;
                                                                pc = 73;
                                                                v11o = new IllegalArgumentException((String) v0o);
                                                                pc = 74;
                                                                throw (Throwable) v11o;
                                                            } else {
                                                                pc = 63;
                                                                ((DataOutputStream) v0o).write(v9i);
                                                                break M40;
                                                            }
                                                        } else {
                                                            if ((v6i != v8i || v6o != v8o)) {
                                                                pc = 51;
                                                                v0o = new StringBuilder();
                                                                v1o = "number format not supported: ";
                                                                pc = 53;
                                                                tmpO = ((StringBuilder) v0o).append((String) v1o);
                                                                pc = 54;
                                                                v1i = ((DumpState) v10o).intValue;
                                                                pc = 55;
                                                                tmpO = ((StringBuilder) v0o).append(v1i);
                                                                pc = 56;
                                                                tmpO = ((StringBuilder) v0o).toString();
                                                                v0o = tmpO;
                                                                pc = 58;
                                                                v11o = new IllegalArgumentException((String) v0o);
                                                                pc = 59;
                                                                throw (Throwable) v11o;
                                                            } else {
                                                                pc = 35;
                                                                tmpI = (((LuaValue) v5o).isXmH1()) ? 1 : 0;
                                                                v6i = tmpI;
                                                                v6o = null;
                                                                if (v6i == 0 && v6o == null) {
                                                                    break M44;
                                                                } else {
                                                                    v6i = 0xfffffffe;
                                                                    pc = 39;
                                                                    ((DataOutputStream) v0o).write(v6i);
                                                                    break M40;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    pc = 40;
                                                    tmpI = ((LuaValue) v5o).getXmY22();
                                                    v5i = tmpI;
                                                    pc = 42;
                                                    ((DumpState) v10o).dumpInt(v5i);
                                                    break M81;
                                                }
                                            }
                                            pc = 44;
                                            ((DataOutputStream) v0o).write(v9i);
                                            pc = 45;
                                            tmpD = ((LuaValue) v5o).getDoubleValue2();
                                            v5d = tmpD;
                                            pc = 47;
                                            ((DumpState) v10o).dumpDouble(v5d);
                                            break M81;
                                        } else {
                                            if ((v6i != v8i || v6o != v8o)) {
                                                pc = 23;
                                                v0o = new StringBuilder();
                                                v1o = "bad type for ";
                                                pc = 25;
                                                tmpO = ((StringBuilder) v0o).append((String) v1o);
                                                pc = 26;
                                                tmpO = ((StringBuilder) v0o).append(v5o);
                                                pc = 27;
                                                tmpO = ((StringBuilder) v0o).toString();
                                                v0o = tmpO;
                                                pc = 29;
                                                v11o = new IllegalArgumentException((String) v0o);
                                                pc = 30;
                                                throw (Throwable) v11o;
                                            } else {
                                                pc = 17;
                                                ((DataOutputStream) v0o).write(v8i);
                                                v5o = (LuaString) v5o;
                                                pc = 19;
                                                ((DumpState) v10o).dumpString((LuaString) v5o);
                                                break M81;
                                            }
                                        }
                                    }
                                }
                            }
                            v4i = v4i + 1;
                            continue L6;
                        }
                    }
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpDebug(LuaStringHelper4 v6o, LuaString luaString) {
        xm_eState st = new xm_eState();
        st.v5o = this;
        st.v6o = v6o;
        st.v7o = luaString;
        xm_e_run(st);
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
        long v7j;
        Object v7o;
        double v7d;
    }

    private static void xm_e_run(xm_eState st) {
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
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = (((DumpState) v5o).flag ? 1 : 0);
                    v0o = null;
                    v1i = 0;
                    M13: {
                        M12: {
                            if (v0i != 0 || v0o != null) {
                                break M12;
                            } else {
                                M9: {
                                    if ((v7o == null && v7i == 0)) {
                                        break M9;
                                    } else {
                                        pc = 4;
                                        v0o = ((LuaStringHelper4) v6o).luaString2;
                                        pc = 5;
                                        tmpI = (((LuaString) v7o).isXmP0((LuaValue) v0o)) ? 1 : 0;
                                        v7i = tmpI;
                                        v7o = null;
                                        if (v7i == 0 && v7o == null) {
                                            break M9;
                                        } else {
                                            break M12;
                                        }
                                    }
                                }
                                pc = 9;
                                v7o = ((LuaStringHelper4) v6o).luaString2;
                                pc = 10;
                                ((DumpState) v5o).dumpString((LuaString) v7o);
                                break M13;
                            }
                        }
                        pc = 12;
                        ((DumpState) v5o).dumpInt(v1i);
                        break M13;
                    }
                    pc = 13;
                    v7o = ((LuaStringHelper4) v6o).intArray2;
                    pc = 14;
                    v0i = (((DumpState) v5o).flag ? 1 : 0);
                    v0o = null;
                    M19: {
                        if (v0i == 0 && v0o == null) {
                            pc = 18;
                            v0i = Array.getLength(v7o);
                            break M19;
                        } else {
                            v0i = 0;
                            break M19;
                        }
                    }
                    pc = 19;
                    ((DumpState) v5o).dumpInt(v0i);
                    v2i = 0;
                    L21: while (true) {
                        if (v2i >= v0i) {
                            pc = 26;
                            v7o = ((LuaStringHelper4) v6o).luaStringHelperArray;
                            pc = 27;
                            v0i = (((DumpState) v5o).flag ? 1 : 0);
                            v0o = null;
                            M32: {
                                if (v0i == 0 && v0o == null) {
                                    pc = 31;
                                    v0i = Array.getLength(v7o);
                                    break M32;
                                } else {
                                    v0i = 0;
                                    break M32;
                                }
                            }
                            pc = 32;
                            ((DumpState) v5o).dumpInt(v0i);
                            v2i = 0;
                            L34: while (true) {
                                if (v2i >= v0i) {
                                    pc = 44;
                                    v6o = ((LuaStringHelper4) v6o).luaStringHelper2Array;
                                    pc = 45;
                                    v7i = (((DumpState) v5o).flag ? 1 : 0);
                                    v7o = null;
                                    M50: {
                                        if (v7i == 0 && v7o == null) {
                                            pc = 49;
                                            v7i = Array.getLength(v6o);
                                            break M50;
                                        } else {
                                            v7i = 0;
                                            break M50;
                                        }
                                    }
                                    pc = 50;
                                    ((DumpState) v5o).dumpInt(v7i);
                                    L51: while (true) {
                                        if (v1i >= v7i) {
                                            return;
                                        } else {
                                            pc = 52;
                                            v0o = ((Object[]) v6o)[v1i];
                                            pc = 53;
                                            v0o = ((UpvalueDescriptor) v0o).luaString2;
                                            pc = 54;
                                            ((DumpState) v5o).dumpString((LuaString) v0o);
                                            v1i = v1i + 1;
                                            continue L51;
                                        }
                                    }
                                } else {
                                    pc = 35;
                                    v3o = ((Object[]) v7o)[v2i];
                                    pc = 36;
                                    v4o = ((LocalVariableInfo) v3o).varName;
                                    pc = 37;
                                    ((DumpState) v5o).dumpString((LuaString) v4o);
                                    pc = 38;
                                    v4i = ((LocalVariableInfo) v3o).intValue;
                                    pc = 39;
                                    ((DumpState) v5o).dumpInt(v4i);
                                    pc = 40;
                                    v3i = ((LocalVariableInfo) v3o).intValue2;
                                    pc = 41;
                                    ((DumpState) v5o).dumpInt(v3i);
                                    v2i = v2i + 1;
                                    continue L34;
                                }
                            }
                        } else {
                            pc = 22;
                            v3i = ((int[]) v7o)[v2i];
                            pc = 23;
                            ((DumpState) v5o).dumpInt(v3i);
                            v2i = v2i + 1;
                            continue L21;
                        }
                    }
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpDouble(double v3d) {
        xm_fState st = new xm_fState();
        st.v2o = this;
        st.v3d = v3d;
        xm_f_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_fState {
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_f_run(xm_fState st) {
        int pc = st.intValue;
        long tmpJ = st.tmpJ;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        long v3j = st.v3j;
        double v3d = st.v3d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpJ = Double.doubleToLongBits(v3d);
                    v3j = tmpJ;
                    pc = 2;
                    v0i = (((DumpState) v2o).flag3 ? 1 : 0);
                    v0o = null;
                    M6: {
                        if (v0i == 0 && v0o == null) {
                            break M6;
                        } else {
                            pc = 4;
                            tmpJ = Long.reverseBytes(v3j);
                            v3j = tmpJ;
                            break M6;
                        }
                    }
                    pc = 6;
                    v0o = ((DumpState) v2o).writer;
                    pc = 7;
                    ((DataOutputStream) v0o).writeLong(v3j);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_f_handler(pc, e);
                if (h < 0) {
                    xm_f_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_f_ctypes = {
    };
    private static final int[] xm_f_handlers = {
        
    };
    private static int xm_f_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_f_handlers.length; i += 4) {
            if (pc < xm_f_handlers[i] || pc >= xm_f_handlers[i + 1]) {
                continue;
            }
            int ti = xm_f_handlers[i + 3];
            if (ti < 0 || xm_f_ctypes[ti].isInstance(obj)) {
                return xm_f_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpFunction(LuaStringHelper4 v2o, LuaString luaString) {
        xm_gState st = new xm_gState();
        st.v1o = this;
        st.v2o = v2o;
        st.v3o = luaString;
        xm_g_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_gState {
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
        Object v3o;
    }

    private static void xm_g_run(xm_gState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaStringHelper4) v2o).intValue10;
                    pc = 1;
                    ((DumpState) v1o).dumpInt(v0i);
                    pc = 2;
                    v0i = ((LuaStringHelper4) v2o).intValue11;
                    pc = 3;
                    ((DumpState) v1o).dumpInt(v0i);
                    pc = 4;
                    v0i = ((LuaStringHelper4) v2o).intValue12;
                    pc = 5;
                    ((DumpState) v1o).dumpChar(v0i);
                    pc = 6;
                    v0i = ((LuaStringHelper4) v2o).intValue13;
                    pc = 7;
                    ((DumpState) v1o).dumpChar(v0i);
                    pc = 8;
                    v0i = ((LuaStringHelper4) v2o).intValue14;
                    pc = 9;
                    ((DumpState) v1o).dumpChar(v0i);
                    pc = 10;
                    ((DumpState) v1o).dumpCode((LuaStringHelper4) v2o);
                    pc = 11;
                    ((DumpState) v1o).dumpConstants((LuaStringHelper4) v2o);
                    pc = 12;
                    ((DumpState) v1o).dumpUpvalues((LuaStringHelper4) v2o);
                    pc = 13;
                    ((DumpState) v1o).dumpDebug((LuaStringHelper4) v2o, (LuaString) v3o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_g_handler(pc, e);
                if (h < 0) {
                    xm_g_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_g_ctypes = {
    };
    private static final int[] xm_g_handlers = {
        
    };
    private static int xm_g_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_g_handlers.length; i += 4) {
            if (pc < xm_g_handlers[i] || pc >= xm_g_handlers[i + 1]) {
                continue;
            }
            int ti = xm_g_handlers[i + 3];
            if (ti < 0 || xm_g_ctypes[ti].isInstance(obj)) {
                return xm_g_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpHeader() {
        xm_hState st = new xm_hState();
        st.v2o = this;
        xm_h_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_hState {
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

    private static void xm_h_run(xm_hState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((DumpState) v2o).writer;
                    pc = 1;
                    v1o = ExpectedFoundHelper.BYTE_ARRAY;
                    pc = 2;
                    ((OutputStream) v0o).write((byte[]) v1o);
                    v1i = 82;
                    pc = 4;
                    ((DataOutputStream) v0o).write(v1i);
                    v1i = 0;
                    pc = 6;
                    ((DataOutputStream) v0o).write(v1i);
                    pc = 7;
                    v1i = (((DumpState) v2o).flag3 ? 1 : 0);
                    pc = 8;
                    ((DataOutputStream) v0o).write(v1i);
                    v1i = 4;
                    pc = 10;
                    ((DataOutputStream) v0o).write(v1i);
                    pc = 11;
                    ((DataOutputStream) v0o).write(v1i);
                    pc = 12;
                    ((DataOutputStream) v0o).write(v1i);
                    pc = 13;
                    v1i = ((DumpState) v2o).intValue2;
                    pc = 14;
                    ((DataOutputStream) v0o).write(v1i);
                    pc = 15;
                    v1i = ((DumpState) v2o).intValue;
                    pc = 16;
                    ((DataOutputStream) v0o).write(v1i);
                    pc = 17;
                    v1o = ExpectedFoundHelper.BYTE_ARRAY2;
                    pc = 18;
                    ((OutputStream) v0o).write((byte[]) v1o);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_h_handler(pc, e);
                if (h < 0) {
                    xm_h_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_h_ctypes = {
    };
    private static final int[] xm_h_handlers = {
        
    };
    private static int xm_h_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_h_handlers.length; i += 4) {
            if (pc < xm_h_handlers[i] || pc >= xm_h_handlers[i + 1]) {
                continue;
            }
            int ti = xm_h_handlers[i + 3];
            if (ti < 0 || xm_h_ctypes[ti].isInstance(obj)) {
                return xm_h_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpInt(int v3i) {
        xm_iState st = new xm_iState();
        st.v2o = this;
        st.v3i = v3i;
        xm_i_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_iState {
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

    private static void xm_i_run(xm_iState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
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
                    v0o = ((DumpState) v2o).writer;
                    pc = 1;
                    v1i = (((DumpState) v2o).flag3 ? 1 : 0);
                    v1o = null;
                    M5: {
                        if (v1i == 0 && v1o == null) {
                            break M5;
                        } else {
                            pc = 3;
                            tmpI = Integer.reverseBytes(v3i);
                            v3i = tmpI;
                            break M5;
                        }
                    }
                    pc = 5;
                    ((DataOutputStream) v0o).writeInt(v3i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_i_handler(pc, e);
                if (h < 0) {
                    xm_i_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_i_ctypes = {
    };
    private static final int[] xm_i_handlers = {
        
    };
    private static int xm_i_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_i_handlers.length; i += 4) {
            if (pc < xm_i_handlers[i] || pc >= xm_i_handlers[i + 1]) {
                continue;
            }
            int ti = xm_i_handlers[i + 3];
            if (ti < 0 || xm_i_ctypes[ti].isInstance(obj)) {
                return xm_i_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void dumpString(LuaString luaString) {
        xm_jState st = new xm_jState();
        st.v3o = this;
        st.v4o = luaString;
        xm_j_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_jState {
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

    private static void xm_j_run(xm_jState st) {
        int pc = st.intValue;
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
        while (true) {
            try {
            switch (pc) {
                default: {
                    M4: {
                        if ((v4o != null || v4i != 0)) {
                            break M4;
                        } else {
                            v4o = "";
                            pc = 2;
                            tmpO = LuaValue.getLuaString11((String) v4o);
                            v4o = tmpO;
                            break M4;
                        }
                    }
                    pc = 4;
                    tmpO = ((LuaString) v4o).getCall10();
                    v0o = tmpO;
                    pc = 6;
                    tmpI = ((LuaValue) v0o).getXmY22();
                    v0i = tmpI;
                    v1i = v0i + 1;
                    pc = 9;
                    ((DumpState) v3o).dumpInt(v1i);
                    pc = 10;
                    v1o = ((DumpState) v3o).writer;
                    v2i = 0;
                    pc = 12;
                    ((LuaString) v4o).handleWrite6((DataOutputStream) v1o, v2i, v0i);
                    pc = 13;
                    v4o = ((DumpState) v3o).writer;
                    pc = 14;
                    ((DataOutputStream) v4o).write(v2i);
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_j_handler(pc, e);
                if (h < 0) {
                    xm_j_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_j_ctypes = {
    };
    private static final int[] xm_j_handlers = {
        
    };
    private static int xm_j_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j_handlers.length; i += 4) {
            if (pc < xm_j_handlers[i] || pc >= xm_j_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j_handlers[i + 3];
            if (ti < 0 || xm_j_ctypes[ti].isInstance(obj)) {
                return xm_j_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine (dex: k(Lluaj/h;)V); original bytecode is overlaid at build time (tools/overlay).
    void dumpUpvalues(LuaStringHelper4 v6o) {
        xm_kState st = new xm_kState();
        st.v5o = this;
        st.v6o = v6o;
        xm_k_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_kState {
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

    private static void xm_k_run(xm_kState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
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
                    v0o = ((DumpState) v5o).writer;
                    pc = 1;
                    v6o = ((LuaStringHelper4) v6o).luaStringHelper2Array;
                    pc = 2;
                    v1i = Array.getLength(v6o);
                    pc = 3;
                    ((DumpState) v5o).dumpInt(v1i);
                    v2i = 0;
                    L5: while (true) {
                        if (v2i >= v1i) {
                            return;
                        } else {
                            pc = 6;
                            v3o = ((Object[]) v6o)[v2i];
                            pc = 7;
                            v4i = (((UpvalueDescriptor) v3o).flag ? 1 : 0);
                            pc = 8;
                            ((DataOutputStream) v0o).writeByte(v4i);
                            pc = 9;
                            v3i = ((UpvalueDescriptor) v3o).shortValue;
                            pc = 10;
                            ((DataOutputStream) v0o).writeByte(v3i);
                            v2i = v2i + 1;
                            continue L5;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_k_handler(pc, e);
                if (h < 0) {
                    xm_k_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_k_ctypes = {
    };
    private static final int[] xm_k_handlers = {
        
    };
    private static int xm_k_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k_handlers.length; i += 4) {
            if (pc < xm_k_handlers[i] || pc >= xm_k_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k_handlers[i + 3];
            if (ti < 0 || xm_k_ctypes[ti].isInstance(obj)) {
                return xm_k_handlers[i + 2];
            }
        }
        return -1;
    }
}
