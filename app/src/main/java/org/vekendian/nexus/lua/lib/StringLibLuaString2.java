package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.runtime.LuaBuffer;



class StringLibLuaString2 {

    final LuaString luaString3;

    final LuaString luaString22;

    final Varargs varargs2;

    int intValue = 0;

    int[] intArray = new int[32];

    int[] intArray2 = new int[32];

    int intValue2 = 200;

    StringLibLuaString2(Varargs args, LuaString source, LuaString pattern) {
        this.luaString3 = source;
        this.luaString22 = pattern;
        this.varargs2 = args;
    }

    private void handleXmARun(LuaBuffer v10o, LuaString luaString, int v12i, int v13i) {
        xm_aState st = new xm_aState();
        st.v9o = this;
        st.v10o = v10o;
        st.v11o = luaString;
        st.v12i = v12i;
        st.v13i = v13i;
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
        Object v10o;
        Object v11o;
        int v12i;
        int v13i;
    }

    private static void xm_a_run(xm_aState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
        int v7i = st.v7i;
        Object v7o = st.v7o;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        int v13i = st.v13i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaString) v11o).getIntValue262();
                    v0i = tmpI;
                    v2i = 0;
                    L4: while (true) {
                        if (v2i >= v0i) {
                            return;
                        } else {
                            pc = 5;
                            tmpI = ((LuaString) v11o).getG3(v2i);
                            v3i = tmpI;
                            v3i = (byte) v3i;
                            v3o = null;
                            v4i = 37;
                            v4o = null;
                            M65: {
                                if ((v3i == v4i && v3o == v4o)) {
                                    v3i = v2i + 1;
                                    M18: {
                                        if (v3i >= v0i) {
                                            v5i = 0;
                                            break M18;
                                        } else {
                                            pc = 14;
                                            tmpI = ((LuaString) v11o).getG3(v3i);
                                            v5i = tmpI;
                                            break M18;
                                        }
                                    }
                                    v5i = (byte) v5i;
                                    v5o = null;
                                    v6i = (char) v5i;
                                    pc = 20;
                                    tmpI = (Character.isDigit((char) v6i)) ? 1 : 0;
                                    v7i = tmpI;
                                    v7o = null;
                                    M64: {
                                        if (v7i != 0 || v7o != null) {
                                            v2i = 48;
                                            v2o = null;
                                            M56: {
                                                if ((v5i != v2i || v5o != v2o)) {
                                                    v5i = v5i + 0xffffffcf;
                                                    pc = 59;
                                                    tmpO = ((StringLibLuaString2) v9o).getXmORun(v5i, v12i, v13i);
                                                    v2o = tmpO;
                                                    pc = 61;
                                                    tmpO = ((LuaValue) v2o).getThis9();
                                                    v2o = tmpO;
                                                    break M56;
                                                } else {
                                                    pc = 53;
                                                    v2o = ((StringLibLuaString2) v9o).luaString3;
                                                    pc = 54;
                                                    tmpO = ((LuaString) v2o).getLuaString10(v12i, v13i);
                                                    v2o = tmpO;
                                                    break M56;
                                                }
                                            }
                                            pc = 56;
                                            tmpO = ((LuaBuffer) v10o).appendLuaString((LuaString) v2o);
                                            break M64;
                                        } else {
                                            M49: {
                                                if ((v5i == v4i && v5o == v4o)) {
                                                    break M49;
                                                } else {
                                                    pc = 25;
                                                    v4o = new StringBuilder();
                                                    v7o = "invalid use of '%' in replacement string: after '%' must be '0'-'9' or '%', but found ";
                                                    pc = 27;
                                                    tmpO = ((StringBuilder) v4o).append((String) v7o);
                                                    M45: {
                                                        if (v3i >= v0i) {
                                                            v2o = "end of string";
                                                            break M45;
                                                        } else {
                                                            pc = 30;
                                                            v7o = new StringBuilder();
                                                            v8o = "symbol '";
                                                            pc = 32;
                                                            tmpO = ((StringBuilder) v7o).append((String) v8o);
                                                            pc = 33;
                                                            tmpO = ((StringBuilder) v7o).append((char) v6i);
                                                            v6o = "' with code ";
                                                            pc = 35;
                                                            tmpO = ((StringBuilder) v7o).append((String) v6o);
                                                            pc = 36;
                                                            tmpO = ((StringBuilder) v7o).append(v5i);
                                                            v6o = " at pos ";
                                                            pc = 38;
                                                            tmpO = ((StringBuilder) v7o).append((String) v6o);
                                                            v2i = v2i + 2;
                                                            pc = 40;
                                                            tmpO = ((StringBuilder) v7o).append(v2i);
                                                            pc = 41;
                                                            tmpO = ((StringBuilder) v7o).toString();
                                                            v2o = tmpO;
                                                            break M45;
                                                        }
                                                    }
                                                    pc = 45;
                                                    tmpO = ((StringBuilder) v4o).append((String) v2o);
                                                    pc = 46;
                                                    tmpO = ((StringBuilder) v4o).toString();
                                                    v2o = tmpO;
                                                    pc = 48;
                                                    tmpO = LuaValue.getLuaValue19((String) v2o);
                                                    break M49;
                                                }
                                            }
                                            pc = 49;
                                            tmpO = ((LuaBuffer) v10o).appendByte((byte) v5i);
                                            break M64;
                                        }
                                    }
                                    v2i = v3i;
                                    break M65;
                                } else {
                                    pc = 10;
                                    tmpO = ((LuaBuffer) v10o).appendByte((byte) v3i);
                                    break M65;
                                }
                            }
                            v2i = v2i + 1;
                            continue L4;
                        }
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

    private int getXmCRun() {
        xm_cState st = new xm_cState();
        st.v3o = this;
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

    private static int xm_c_run(xm_cState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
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
                    v0i = ((StringLibLuaString2) v3o).intValue;
                    v1i = 0xffffffff;
                    v1o = null;
                    v0i = v0i + v1i;
                    L3: while (true) {
                        if (v0i < 0) {
                            v0o = "invalid pattern capture";
                            pc = 11;
                            tmpO = LuaValue.getLuaValue19((String) v0o);
                            v0i = 0;
                            resultI = v0i;
                            return resultI;
                        } else {
                            pc = 4;
                            v2o = ((StringLibLuaString2) v3o).intArray2;
                            pc = 5;
                            v2i = ((int[]) v2o)[v0i];
                            v2o = null;
                            if ((v2i != v1i || v2o != v1o)) {
                                v0i = v0i + 0xffffffff;
                                continue L3;
                            } else {
                                resultI = v0i;
                                return resultI;
                            }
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

    private int getXmDRun(int v4i) {
        xm_dState st = new xm_dState();
        st.v3o = this;
        st.v4i = v4i;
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

    private static int xm_d_run(xm_dState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
                    v0i = v4i + 0xffffffcf;
                    M17: {
                        M8: {
                            if (v0i < 0) {
                                break M8;
                            } else {
                                pc = 2;
                                v1i = ((StringLibLuaString2) v3o).intValue;
                                if (v0i >= v1i) {
                                    break M8;
                                } else {
                                    pc = 4;
                                    v1o = ((StringLibLuaString2) v3o).intArray2;
                                    pc = 5;
                                    v1i = ((int[]) v1o)[v0i];
                                    v1o = null;
                                    v2i = 0xffffffff;
                                    v2o = null;
                                    if ((v1i != v2i || v1o != v2o)) {
                                        break M17;
                                    } else {
                                        break M8;
                                    }
                                }
                            }
                        }
                        pc = 9;
                        v1o = new StringBuilder();
                        v2o = "invalid capture index %";
                        pc = 11;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        v4i = v4i + 0xffffffd0;
                        pc = 13;
                        tmpO = ((StringBuilder) v1o).append(v4i);
                        pc = 14;
                        tmpO = ((StringBuilder) v1o).toString();
                        v4o = tmpO;
                        pc = 16;
                        tmpO = LuaValue.getLuaValue19((String) v4o);
                        break M17;
                    }
                    resultI = v0i;
                    return resultI;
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

    /* JADX WARN: Code duplicated, block: B:29:0x003f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0041  */
    static boolean isXmIRun(int v5i, int v6i) {
        xm_iState st = new xm_iState();
        st.v5i = v5i;
        st.v6i = v6i;
        return xm_i_run(st);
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
        Object v6o;
    }

    private static boolean xm_i_run(xm_iState st) {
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
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = (char) v6i;
                    pc = 1;
                    tmpI = (int) Character.toLowerCase((char) v0i);
                    v0i = tmpI;
                    v0o = null;
                    pc = 3;
                    v1o = StringLib.BYTE_ARRAY;
                    pc = 4;
                    v1i = ((byte[]) v1o)[v5i];
                    v2i = 97;
                    v2o = null;
                    v3i = 0;
                    M67: {
                        M36: {
                            M34: {
                                if ((v0i == v2i && v0o == v2o)) {
                                    v5i = v1i & 1;
                                    v5o = null;
                                    if (v5i == 0 && v5o == null) {
                                        break M36;
                                    } else {
                                        break M34;
                                    }
                                } else {
                                    v2i = 103;
                                    v2o = null;
                                    if ((v0i == v2i && v0o == v2o)) {
                                        v5i = v1i & 25;
                                        v5o = null;
                                        if (v5i == 0 && v5o == null) {
                                            break M36;
                                        } else {
                                            break M34;
                                        }
                                    } else {
                                        v2i = 108;
                                        v2o = null;
                                        if ((v0i == v2i && v0o == v2o)) {
                                            v5i = v1i & 2;
                                            v5o = null;
                                            if (v5i == 0 && v5o == null) {
                                                break M36;
                                            } else {
                                                break M34;
                                            }
                                        } else {
                                            v2i = 112;
                                            v2o = null;
                                            if ((v0i == v2i && v0o == v2o)) {
                                                v5i = v1i & 16;
                                                v5o = null;
                                                if (v5i == 0 && v5o == null) {
                                                    break M36;
                                                } else {
                                                    break M34;
                                                }
                                            } else {
                                                v2i = 115;
                                                v2o = null;
                                                if ((v0i == v2i && v0o == v2o)) {
                                                    v5i = v1i & 32;
                                                    v5o = null;
                                                    if (v5i == 0 && v5o == null) {
                                                        break M36;
                                                    } else {
                                                        break M34;
                                                    }
                                                } else {
                                                    v2i = 117;
                                                    v2o = null;
                                                    if ((v0i == v2i && v0o == v2o)) {
                                                        v5i = v1i & 4;
                                                        v5o = null;
                                                        if (v5i == 0 && v5o == null) {
                                                            break M36;
                                                        } else {
                                                            break M34;
                                                        }
                                                    } else {
                                                        v2i = 122;
                                                        v2o = null;
                                                        if ((v0i == v2i && v0o == v2o)) {
                                                            if (v5i != 0 || v5o != null) {
                                                                break M36;
                                                            } else {
                                                                break M34;
                                                            }
                                                        } else {
                                                            v2i = 99;
                                                            v2o = null;
                                                            if ((v0i == v2i && v0o == v2o)) {
                                                                v5i = v1i & 64;
                                                                v5o = null;
                                                                if (v5i == 0 && v5o == null) {
                                                                    break M36;
                                                                } else {
                                                                    break M34;
                                                                }
                                                            } else {
                                                                v2i = 100;
                                                                v2o = null;
                                                                if ((v0i == v2i && v0o == v2o)) {
                                                                    v5i = v1i & 8;
                                                                    v5o = null;
                                                                    if (v5i == 0 && v5o == null) {
                                                                        break M36;
                                                                    } else {
                                                                        break M34;
                                                                    }
                                                                } else {
                                                                    v2i = 119;
                                                                    v2o = null;
                                                                    if ((v0i == v2i && v0o == v2o)) {
                                                                        v5i = v1i & 9;
                                                                        v5o = null;
                                                                        if (v5i == 0 && v5o == null) {
                                                                            break M36;
                                                                        } else {
                                                                            break M34;
                                                                        }
                                                                    } else {
                                                                        v2i = 120;
                                                                        v2o = null;
                                                                        if ((v0i == v2i && v0o == v2o)) {
                                                                            v5i = v1i & 0xffffff80;
                                                                            v5o = null;
                                                                            if (v5i == 0 && v5o == null) {
                                                                                break M36;
                                                                            } else {
                                                                                break M34;
                                                                            }
                                                                        } else {
                                                                            M31: {
                                                                                if ((v6i != v5i || v6o != v5o)) {
                                                                                    break M31;
                                                                                } else {
                                                                                    v3i = 1;
                                                                                    break M31;
                                                                                }
                                                                            }
                                                                            resultI = v3i;
                                                                            return resultI != 0;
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
                            v5i = 1;
                            v5o = null;
                            break M67;
                        }
                        v5i = 0;
                        v5o = null;
                        break M67;
                    }
                    M72: {
                        if ((v0i != v6i || v0o != v6o)) {
                            if (v5i != 0 || v5o != null) {
                                break M72;
                            } else {
                                v3i = 1;
                                break M72;
                            }
                        } else {
                            v3i = v5i;
                            break M72;
                        }
                    }
                    resultI = v3i;
                    return resultI != 0;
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

    private LuaValue getXmORun(int v2i, int v3i, int v4i) {
        xm_oState st = new xm_oState();
        st.v1o = this;
        st.v2i = v2i;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_o_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_oState {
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
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static LuaValue xm_o_run(xm_oState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        long v2j = st.v2j;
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
                    v0i = ((StringLibLuaString2) v1o).intValue;
                    if (v2i < v0i) {
                        pc = 18;
                        v3o = ((StringLibLuaString2) v1o).intArray2;
                        pc = 19;
                        v3i = ((int[]) v3o)[v2i];
                        v3o = null;
                        v4i = 0xffffffff;
                        v4o = null;
                        if ((v3i != v4i || v3o != v4o)) {
                            v4i = 0xfffffffe;
                            v4o = null;
                            if ((v3i != v4i || v3o != v4o)) {
                                pc = 35;
                                v4o = ((StringLibLuaString2) v1o).intArray;
                                pc = 36;
                                v2i = ((int[]) v4o)[v2i];
                                pc = 37;
                                v4o = ((StringLibLuaString2) v1o).luaString3;
                                v3i = v3i + v2i;
                                pc = 39;
                                tmpO = ((LuaString) v4o).getLuaString10(v2i, v3i);
                                v2o = tmpO;
                                resultO = v2o;
                                return (LuaValue) resultO;
                            } else {
                                pc = 28;
                                v3o = ((StringLibLuaString2) v1o).intArray;
                                pc = 29;
                                v2i = ((int[]) v3o)[v2i];
                                v2i = v2i + 1;
                                v2j = v2i;
                                pc = 32;
                                tmpO = LuaValue.getLuaLong(v2j);
                                v2o = tmpO;
                                resultO = v2o;
                                return (LuaValue) resultO;
                            }
                        } else {
                            v2o = "unfinished capture";
                            pc = 23;
                            tmpO = LuaValue.getLuaValue19((String) v2o);
                            v2o = tmpO;
                            resultO = v2o;
                            return (LuaValue) resultO;
                        }
                    } else {
                        if (v2i != 0 || v2o != null) {
                            pc = 8;
                            v3o = new StringBuilder();
                            v4o = "invalid capture index %";
                            pc = 10;
                            tmpO = ((StringBuilder) v3o).append((String) v4o);
                            v2i = v2i + 1;
                            pc = 12;
                            tmpO = ((StringBuilder) v3o).append(v2i);
                            pc = 13;
                            tmpO = ((StringBuilder) v3o).toString();
                            v2o = tmpO;
                            pc = 15;
                            tmpO = LuaValue.getLuaValue19((String) v2o);
                            v2o = tmpO;
                            resultO = v2o;
                            return (LuaValue) resultO;
                        } else {
                            pc = 3;
                            v2o = ((StringLibLuaString2) v1o).luaString3;
                            pc = 4;
                            tmpO = ((LuaString) v2o).getLuaString10(v3i, v4i);
                            v2o = tmpO;
                            resultO = v2o;
                            return (LuaValue) resultO;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_o_handler(pc, e);
                if (h < 0) {
                    xm_o_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_o_ctypes = {
    };
    private static final int[] xm_o_handlers = {
        
    };
    private static int xm_o_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o_handlers.length; i += 4) {
            if (pc < xm_o_handlers[i] || pc >= xm_o_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o_handlers[i + 3];
            if (ti < 0 || xm_o_ctypes[ti].isInstance(obj)) {
                return xm_o_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmBRun(LuaBuffer v3o, int v4i, int v5i, LuaValue luaValue) {
        xm_bState st = new xm_bState();
        st.v2o = this;
        st.v3o = v3o;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6o = luaValue;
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_b_run(xm_bState st) {
        int pc = st.intValue;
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
        int v5i = st.v5i;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValue) v6o).getIntValue13();
                    v0i = tmpI;
                    v0o = null;
                    v1i = 3;
                    v1o = null;
                    M52: {
                        if ((v0i == v1i && v0o == v1o)) {
                            break M52;
                        } else {
                            v1i = 4;
                            v1o = null;
                            if ((v0i == v1i && v0o == v1o)) {
                                break M52;
                            } else {
                                v1i = 5;
                                v1o = null;
                                M26: {
                                    if ((v0i == v1i && v0o == v1o)) {
                                        v0i = 0;
                                        pc = 22;
                                        tmpO = ((StringLibLuaString2) v2o).getXmORun(v0i, v4i, v5i);
                                        v0o = tmpO;
                                        pc = 24;
                                        tmpO = ((LuaValue) v6o).getXmU0((LuaValue) v0o);
                                        v6o = tmpO;
                                        break M26;
                                    } else {
                                        v1i = 6;
                                        v1o = null;
                                        if ((v0i == v1i && v0o == v1o)) {
                                            v0i = 1;
                                            pc = 14;
                                            tmpO = ((StringLibLuaString2) v2o).getXmNRun((v0i != 0), v4i, v5i);
                                            v0o = tmpO;
                                            pc = 16;
                                            tmpO = ((LuaValue) v6o).invoke((Varargs) v0o);
                                            v6o = tmpO;
                                            pc = 18;
                                            tmpO = ((Varargs) v6o).getThis14();
                                            v6o = tmpO;
                                            break M26;
                                        } else {
                                            v3o = "bad argument: string/function/table expected";
                                            pc = 11;
                                            tmpO = LuaValue.getLuaValue19((String) v3o);
                                            return;
                                        }
                                    }
                                }
                                pc = 26;
                                tmpI = (((LuaValue) v6o).isFlag122()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                M48: {
                                    if (v0i != 0 || v0o != null) {
                                        pc = 33;
                                        tmpI = (((LuaValue) v6o).isN1()) ? 1 : 0;
                                        v4i = tmpI;
                                        v4o = null;
                                        if (v4i != 0 || v4o != null) {
                                            break M48;
                                        } else {
                                            pc = 37;
                                            v4o = new StringBuilder();
                                            v5o = "invalid replacement value (a ";
                                            pc = 39;
                                            tmpO = ((StringBuilder) v4o).append((String) v5o);
                                            pc = 40;
                                            tmpO = ((LuaValue) v6o).getXmD2();
                                            v5o = tmpO;
                                            pc = 42;
                                            tmpO = ((StringBuilder) v4o).append((String) v5o);
                                            v5i = 41;
                                            pc = 44;
                                            tmpO = ((StringBuilder) v4o).append((char) v5i);
                                            pc = 45;
                                            tmpO = ((StringBuilder) v4o).toString();
                                            v4o = tmpO;
                                            pc = 47;
                                            tmpO = LuaValue.getLuaValue19((String) v4o);
                                            break M48;
                                        }
                                    } else {
                                        pc = 29;
                                        v6o = ((StringLibLuaString2) v2o).luaString3;
                                        pc = 30;
                                        tmpO = ((LuaString) v6o).getLuaString10(v4i, v5i);
                                        v6o = tmpO;
                                        break M48;
                                    }
                                }
                                pc = 48;
                                tmpO = ((LuaValue) v6o).getThis9();
                                v4o = tmpO;
                                pc = 50;
                                tmpO = ((LuaBuffer) v3o).appendLuaString((LuaString) v4o);
                                return;
                            }
                        }
                    }
                    pc = 52;
                    tmpO = ((LuaValue) v6o).getThis9();
                    v6o = tmpO;
                    pc = 54;
                    ((StringLibLuaString2) v2o).handleXmARun((LuaBuffer) v3o, (LuaString) v6o, v4i, v5i);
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

    int getXmERun(int v5i) {
        xm_eState st = new xm_eState();
        st.v4o = this;
        st.v5i = v5i;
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

    private static int xm_e_run(xm_eState st) {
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
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((StringLibLuaString2) v4o).luaString22;
                    v1i = v5i + 1;
                    v1o = null;
                    pc = 2;
                    tmpI = ((LuaString) v0o).getG3(v5i);
                    v0i = tmpI;
                    v0o = null;
                    v2i = 37;
                    v2o = null;
                    if ((v0i == v2i && v0o == v2o)) {
                        pc = 48;
                        v0o = ((StringLibLuaString2) v4o).luaString22;
                        pc = 49;
                        tmpI = ((LuaString) v0o).getIntValue262();
                        v0i = tmpI;
                        v0o = null;
                        M54: {
                            if ((v1i != v0i || v1o != v0o)) {
                                break M54;
                            } else {
                                v0o = "malformed pattern (ends with '%')";
                                pc = 53;
                                tmpO = LuaValue.getLuaValue19((String) v0o);
                                break M54;
                            }
                        }
                        v5i = v5i + 2;
                        resultI = v5i;
                        return resultI;
                    } else {
                        v3i = 91;
                        v3o = null;
                        if ((v0i == v3i && v0o == v3o)) {
                            pc = 9;
                            v0o = ((StringLibLuaString2) v4o).luaString22;
                            pc = 10;
                            tmpI = ((LuaString) v0o).getIntValue262();
                            v0i = tmpI;
                            v0o = null;
                            M19: {
                                if ((v1i == v0i && v1o == v0o)) {
                                    break M19;
                                } else {
                                    pc = 13;
                                    v0o = ((StringLibLuaString2) v4o).luaString22;
                                    pc = 14;
                                    tmpI = ((LuaString) v0o).getG3(v1i);
                                    v0i = tmpI;
                                    v0o = null;
                                    v3i = 94;
                                    v3o = null;
                                    if ((v0i != v3i || v0o != v3o)) {
                                        break M19;
                                    } else {
                                        v1i = v5i + 2;
                                        v1o = null;
                                        break M19;
                                    }
                                }
                            }
                            L19: while (true) {
                                pc = 19;
                                v5o = ((StringLibLuaString2) v4o).luaString22;
                                pc = 20;
                                tmpI = ((LuaString) v5o).getIntValue262();
                                v5i = tmpI;
                                v5o = null;
                                M25: {
                                    if ((v1i != v5i || v1o != v5o)) {
                                        break M25;
                                    } else {
                                        v5o = "malformed pattern (missing ']')";
                                        pc = 24;
                                        tmpO = LuaValue.getLuaValue19((String) v5o);
                                        break M25;
                                    }
                                }
                                pc = 25;
                                v5o = ((StringLibLuaString2) v4o).luaString22;
                                v0i = v1i + 1;
                                pc = 27;
                                tmpI = ((LuaString) v5o).getG3(v1i);
                                v5i = tmpI;
                                v5o = null;
                                M37: {
                                    M36: {
                                        if ((v5i != v2i || v5o != v2o)) {
                                            break M36;
                                        } else {
                                            pc = 30;
                                            v5o = ((StringLibLuaString2) v4o).luaString22;
                                            pc = 31;
                                            tmpI = ((LuaString) v5o).getIntValue262();
                                            v5i = tmpI;
                                            if (v0i >= v5i) {
                                                break M36;
                                            } else {
                                                v1i = v1i + 2;
                                                v1o = null;
                                                break M37;
                                            }
                                        }
                                    }
                                    v1i = v0i;
                                    v1o = null;
                                    break M37;
                                }
                                pc = 37;
                                v5o = ((StringLibLuaString2) v4o).luaString22;
                                pc = 38;
                                tmpI = ((LuaString) v5o).getIntValue262();
                                v5i = tmpI;
                                v5o = null;
                                if ((v1i == v5i && v1o == v5o)) {
                                    continue L19;
                                } else {
                                    pc = 41;
                                    v5o = ((StringLibLuaString2) v4o).luaString22;
                                    pc = 42;
                                    tmpI = ((LuaString) v5o).getG3(v1i);
                                    v5i = tmpI;
                                    v5o = null;
                                    v0i = 93;
                                    v0o = null;
                                    if ((v5i != v0i || v5o != v0o)) {
                                        continue L19;
                                    } else {
                                        v1i = v1i + 1;
                                        resultI = v1i;
                                        return resultI;
                                    }
                                }
                            }
                        } else {
                            resultI = v1i;
                            return resultI;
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

    int getXmFRun(int v4i, int v5i) {
        xm_fState st = new xm_fState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        return xm_f_run(st);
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

    private static int xm_f_run(xm_fState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
                    tmpI = ((StringLibLuaString2) v3o).getXmCRun();
                    v0i = tmpI;
                    pc = 2;
                    v1o = ((StringLibLuaString2) v3o).intArray2;
                    pc = 3;
                    v2o = ((StringLibLuaString2) v3o).intArray;
                    pc = 4;
                    v2i = ((int[]) v2o)[v0i];
                    v2i = v4i - v2i;
                    pc = 6;
                    ((int[]) v1o)[v0i] = v2i;
                    pc = 7;
                    tmpI = ((StringLibLuaString2) v3o).getXmGRun(v4i, v5i);
                    v4i = tmpI;
                    v4o = null;
                    v5i = 0xffffffff;
                    v5o = null;
                    M13: {
                        if ((v4i != v5i || v4o != v5o)) {
                            break M13;
                        } else {
                            pc = 11;
                            v1o = ((StringLibLuaString2) v3o).intArray2;
                            pc = 12;
                            ((int[]) v1o)[v0i] = v5i;
                            break M13;
                        }
                    }
                    resultI = v4i;
                    return resultI;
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

    /* JADX WARN: Code duplicated, block: B:113:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:6:0x000e, B:10:0x001c, B:71:0x010a, B:73:0x0116, B:77:0x0125, B:79:0x012d, B:90:0x0147, B:92:0x014c, B:97:0x0160, B:99:0x0168, B:100:0x016f, B:18:0x0036, B:21:0x003f, B:23:0x0049, B:25:0x0051, B:26:0x0059, B:27:0x005e, B:29:0x0068, B:30:0x006d, B:34:0x007b, B:36:0x0088, B:41:0x0096, B:42:0x009c, B:44:0x00a6, B:47:0x00b5, B:51:0x00c5, B:55:0x00d4, B:57:0x00dc, B:54:0x00ce, B:50:0x00bd, B:46:0x00b0, B:61:0x00e6, B:64:0x00ef, B:65:0x00f3, B:67:0x00fd), top: B:104:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:84:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0147 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:6:0x000e, B:10:0x001c, B:71:0x010a, B:73:0x0116, B:77:0x0125, B:79:0x012d, B:90:0x0147, B:92:0x014c, B:97:0x0160, B:99:0x0168, B:100:0x016f, B:18:0x0036, B:21:0x003f, B:23:0x0049, B:25:0x0051, B:26:0x0059, B:27:0x005e, B:29:0x0068, B:30:0x006d, B:34:0x007b, B:36:0x0088, B:41:0x0096, B:42:0x009c, B:44:0x00a6, B:47:0x00b5, B:51:0x00c5, B:55:0x00d4, B:57:0x00dc, B:54:0x00ce, B:50:0x00bd, B:46:0x00b0, B:61:0x00e6, B:64:0x00ef, B:65:0x00f3, B:67:0x00fd), top: B:104:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0168 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:6:0x000e, B:10:0x001c, B:71:0x010a, B:73:0x0116, B:77:0x0125, B:79:0x012d, B:90:0x0147, B:92:0x014c, B:97:0x0160, B:99:0x0168, B:100:0x016f, B:18:0x0036, B:21:0x003f, B:23:0x0049, B:25:0x0051, B:26:0x0059, B:27:0x005e, B:29:0x0068, B:30:0x006d, B:34:0x007b, B:36:0x0088, B:41:0x0096, B:42:0x009c, B:44:0x00a6, B:47:0x00b5, B:51:0x00c5, B:55:0x00d4, B:57:0x00dc, B:54:0x00ce, B:50:0x00bd, B:46:0x00b0, B:61:0x00e6, B:64:0x00ef, B:65:0x00f3, B:67:0x00fd), top: B:104:0x000e }] */
    int getXmGRun(int v7i, int v8i) {
        xm_gState st = new xm_gState();
        st.v6o = this;
        st.v7i = v7i;
        st.v8i = v8i;
        return xm_g_run(st);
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

    private static int xm_g_run(xm_gState st) {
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
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                case 33: {
                    v7o = throwable;
                    pc = 199;
                    v8i = ((StringLibLuaString2) v6o).intValue2;
                    v8i = v8i + v0i;
                    pc = 201;
                    ((StringLibLuaString2) v6o).intValue2 = v8i;
                    pc = 202;
                    throw (Throwable) v7o;
                }
                default: {
                    pc = 0;
                    v0i = ((StringLibLuaString2) v6o).intValue2;
                    v0o = null;
                    v1i = v0i + 0xffffffff;
                    pc = 2;
                    ((StringLibLuaString2) v6o).intValue2 = v1i;
                    M6: {
                        if (v0i != 0 || v0o != null) {
                            break M6;
                        } else {
                            v0o = "pattern too complex";
                            pc = 5;
                            tmpO = LuaValue.getLuaValue19((String) v0o);
                            break M6;
                        }
                    }
                    L6: while (true) {
                        v0i = 1;
                        pc = 7;
                        v1o = ((StringLibLuaString2) v6o).luaString22;
                        pc = 8;
                        tmpI = ((LuaString) v1o).getIntValue262();
                        v1i = tmpI;
                        v1o = null;
                        M11: {
                            if ((v8i != v1i || v8o != v1o)) {
                                pc = 15;
                                v1o = ((StringLibLuaString2) v6o).luaString22;
                                pc = 16;
                                tmpI = ((LuaString) v1o).getG3(v8i);
                                v1i = tmpI;
                                v1o = null;
                                v2i = 36;
                                v2o = null;
                                v3i = 0;
                                v3o = null;
                                v4i = 0xffffffff;
                                v4o = null;
                                M76: {
                                    M121: {
                                        M142: {
                                            M130: {
                                                if ((v1i == v2i && v1o == v2o)) {
                                                    break M130;
                                                } else {
                                                    v2i = 37;
                                                    v2o = null;
                                                    if ((v1i == v2i && v1o == v2o)) {
                                                        v1i = v8i + 1;
                                                        v1o = null;
                                                        pc = 53;
                                                        v2o = ((StringLibLuaString2) v6o).luaString22;
                                                        pc = 54;
                                                        tmpI = ((LuaString) v2o).getIntValue262();
                                                        v2i = tmpI;
                                                        v2o = null;
                                                        M59: {
                                                            if ((v1i != v2i || v1o != v2o)) {
                                                                break M59;
                                                            } else {
                                                                v2o = "malformed pattern (ends with '%')";
                                                                pc = 58;
                                                                tmpO = LuaValue.getLuaValue19((String) v2o);
                                                                break M59;
                                                            }
                                                        }
                                                        pc = 59;
                                                        v2o = ((StringLibLuaString2) v6o).luaString22;
                                                        pc = 60;
                                                        tmpI = ((LuaString) v2o).getG3(v1i);
                                                        v2i = tmpI;
                                                        v2o = null;
                                                        v5i = 98;
                                                        v5o = null;
                                                        if ((v2i == v5i && v2o == v5o)) {
                                                            v1i = v8i + 2;
                                                            pc = 124;
                                                            tmpI = ((StringLibLuaString2) v6o).getXmJRun(v7i, v1i);
                                                            v7i = tmpI;
                                                            v7o = null;
                                                            if ((v7i != v4i || v7o != v4o)) {
                                                                v8i = v8i + 4;
                                                                v8o = null;
                                                                continue L6;
                                                            } else {
                                                                break M76;
                                                            }
                                                        } else {
                                                            v5i = 102;
                                                            v5o = null;
                                                            if ((v2i == v5i && v2o == v5o)) {
                                                                v8i = v8i + 2;
                                                                v8o = null;
                                                                pc = 85;
                                                                v1o = ((StringLibLuaString2) v6o).luaString22;
                                                                pc = 86;
                                                                tmpI = ((LuaString) v1o).getIntValue262();
                                                                v1i = tmpI;
                                                                v1o = null;
                                                                M96: {
                                                                    M94: {
                                                                        if ((v8i == v1i && v8o == v1o)) {
                                                                            break M94;
                                                                        } else {
                                                                            pc = 89;
                                                                            v1o = ((StringLibLuaString2) v6o).luaString22;
                                                                            pc = 90;
                                                                            tmpI = ((LuaString) v1o).getG3(v8i);
                                                                            v1i = tmpI;
                                                                            v1o = null;
                                                                            v2i = 91;
                                                                            v2o = null;
                                                                            if ((v1i == v2i && v1o == v2o)) {
                                                                                break M96;
                                                                            } else {
                                                                                break M94;
                                                                            }
                                                                        }
                                                                    }
                                                                    v1o = "missing '[' after '%f' in pattern";
                                                                    pc = 95;
                                                                    tmpO = LuaValue.getLuaValue19((String) v1o);
                                                                    break M96;
                                                                }
                                                                pc = 96;
                                                                tmpI = ((StringLibLuaString2) v6o).getXmERun(v8i);
                                                                v1i = tmpI;
                                                                M105: {
                                                                    if (v7i != 0 || v7o != null) {
                                                                        pc = 101;
                                                                        v2o = ((StringLibLuaString2) v6o).luaString3;
                                                                        v5i = v7i + 0xffffffff;
                                                                        pc = 103;
                                                                        tmpI = ((LuaString) v2o).getG3(v5i);
                                                                        v2i = tmpI;
                                                                        break M105;
                                                                    } else {
                                                                        v2i = 0;
                                                                        break M105;
                                                                    }
                                                                }
                                                                pc = 105;
                                                                v5o = ((StringLibLuaString2) v6o).luaString3;
                                                                pc = 106;
                                                                tmpI = ((LuaString) v5o).getIntValue262();
                                                                v5i = tmpI;
                                                                v5o = null;
                                                                M113: {
                                                                    if ((v7i != v5i || v7o != v5o)) {
                                                                        pc = 110;
                                                                        v3o = ((StringLibLuaString2) v6o).luaString3;
                                                                        pc = 111;
                                                                        tmpI = ((LuaString) v3o).getG3(v7i);
                                                                        v3i = tmpI;
                                                                        break M113;
                                                                    } else {
                                                                        break M113;
                                                                    }
                                                                }
                                                                v5i = v1i + 0xffffffff;
                                                                pc = 114;
                                                                tmpI = (((StringLibLuaString2) v6o).isXmKRun(v2i, v8i, v5i)) ? 1 : 0;
                                                                v2i = tmpI;
                                                                v2o = null;
                                                                if (v2i != 0 || v2o != null) {
                                                                    break M76;
                                                                } else {
                                                                    pc = 117;
                                                                    tmpI = (((StringLibLuaString2) v6o).isXmKRun(v3i, v8i, v5i)) ? 1 : 0;
                                                                    v8i = tmpI;
                                                                    v8o = null;
                                                                    if (v8i != 0 || v8o != null) {
                                                                        break M121;
                                                                    } else {
                                                                        break M76;
                                                                    }
                                                                }
                                                            } else {
                                                                pc = 66;
                                                                v2o = ((StringLibLuaString2) v6o).luaString22;
                                                                pc = 67;
                                                                tmpI = ((LuaString) v2o).getG3(v1i);
                                                                v1i = tmpI;
                                                                v2i = (char) v1i;
                                                                pc = 70;
                                                                tmpI = (Character.isDigit((char) v2i)) ? 1 : 0;
                                                                v2i = tmpI;
                                                                v2o = null;
                                                                if (v2i == 0 && v2o == null) {
                                                                    break M130;
                                                                } else {
                                                                    pc = 73;
                                                                    tmpI = ((StringLibLuaString2) v6o).getXmHRun(v7i, v1i);
                                                                    v7i = tmpI;
                                                                    v7o = null;
                                                                    if ((v7i != v4i || v7o != v4o)) {
                                                                        v8i = v8i + 2;
                                                                        pc = 81;
                                                                        tmpI = ((StringLibLuaString2) v6o).getXmGRun(v7i, v8i);
                                                                        v7i = tmpI;
                                                                        break M11;
                                                                    } else {
                                                                        break M76;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        v2i = 40;
                                                        v2o = null;
                                                        v5i = 41;
                                                        v5o = null;
                                                        if ((v1i == v2i && v1o == v2o)) {
                                                            v1i = v8i + 1;
                                                            pc = 36;
                                                            v2o = ((StringLibLuaString2) v6o).luaString22;
                                                            pc = 37;
                                                            tmpI = ((LuaString) v2o).getIntValue262();
                                                            v2i = tmpI;
                                                            M49: {
                                                                if (v1i >= v2i) {
                                                                    break M49;
                                                                } else {
                                                                    pc = 40;
                                                                    v2o = ((StringLibLuaString2) v6o).luaString22;
                                                                    pc = 41;
                                                                    tmpI = ((LuaString) v2o).getG3(v1i);
                                                                    v2i = tmpI;
                                                                    v2o = null;
                                                                    if ((v2i != v5i || v2o != v5o)) {
                                                                        break M49;
                                                                    } else {
                                                                        v8i = v8i + 2;
                                                                        v1i = 0xfffffffe;
                                                                        pc = 46;
                                                                        tmpI = ((StringLibLuaString2) v6o).getXmRRun(v7i, v8i, v1i);
                                                                        v7i = tmpI;
                                                                        break M11;
                                                                    }
                                                                }
                                                            }
                                                            pc = 49;
                                                            tmpI = ((StringLibLuaString2) v6o).getXmRRun(v7i, v1i, v4i);
                                                            v7i = tmpI;
                                                            break M11;
                                                        } else {
                                                            if ((v1i == v5i && v1o == v5o)) {
                                                                v8i = v8i + v0i;
                                                                pc = 30;
                                                                tmpI = ((StringLibLuaString2) v6o).getXmFRun(v7i, v8i);
                                                                v7i = tmpI;
                                                                break M11;
                                                            } else {
                                                                break M142;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v1i = v8i + 1;
                                            v1o = null;
                                            pc = 131;
                                            v2o = ((StringLibLuaString2) v6o).luaString22;
                                            pc = 132;
                                            tmpI = ((LuaString) v2o).getIntValue262();
                                            v2i = tmpI;
                                            v2o = null;
                                            if ((v1i != v2i || v1o != v2o)) {
                                                break M142;
                                            } else {
                                                pc = 135;
                                                v8o = ((StringLibLuaString2) v6o).luaString3;
                                                pc = 136;
                                                tmpI = ((LuaString) v8o).getIntValue262();
                                                v8i = tmpI;
                                                v8o = null;
                                                if ((v7i != v8i || v7o != v8o)) {
                                                    v7i = 0xffffffff;
                                                    break M11;
                                                } else {
                                                    break M11;
                                                }
                                            }
                                        }
                                        pc = 142;
                                        tmpI = ((StringLibLuaString2) v6o).getXmERun(v8i);
                                        v1i = tmpI;
                                        pc = 144;
                                        v2o = ((StringLibLuaString2) v6o).luaString3;
                                        pc = 145;
                                        tmpI = ((LuaString) v2o).getIntValue262();
                                        v2i = tmpI;
                                        M157: {
                                            M156: {
                                                if (v7i >= v2i) {
                                                    break M156;
                                                } else {
                                                    pc = 148;
                                                    v2o = ((StringLibLuaString2) v6o).luaString3;
                                                    pc = 149;
                                                    tmpI = ((LuaString) v2o).getG3(v7i);
                                                    v2i = tmpI;
                                                    pc = 151;
                                                    tmpI = (((StringLibLuaString2) v6o).isXmQRun(v2i, v8i, v1i)) ? 1 : 0;
                                                    v2i = tmpI;
                                                    v2o = null;
                                                    if (v2i == 0 && v2o == null) {
                                                        break M156;
                                                    } else {
                                                        v2i = 1;
                                                        v2o = null;
                                                        break M157;
                                                    }
                                                }
                                            }
                                            v2i = 0;
                                            v2o = null;
                                            break M157;
                                        }
                                        pc = 157;
                                        v5o = ((StringLibLuaString2) v6o).luaString22;
                                        pc = 158;
                                        tmpI = ((LuaString) v5o).getIntValue262();
                                        v5i = tmpI;
                                        M164: {
                                            if (v1i >= v5i) {
                                                break M164;
                                            } else {
                                                pc = 161;
                                                v3o = ((StringLibLuaString2) v6o).luaString22;
                                                pc = 162;
                                                tmpI = ((LuaString) v3o).getG3(v1i);
                                                v3i = tmpI;
                                                v3o = null;
                                                break M164;
                                            }
                                        }
                                        v5i = 42;
                                        v5o = null;
                                        if ((v3i == v5i && v3o == v5o)) {
                                            pc = 196;
                                            tmpI = ((StringLibLuaString2) v6o).getXmLRun(v7i, v8i, v1i);
                                            v7i = tmpI;
                                            break M11;
                                        } else {
                                            v5i = 43;
                                            v5o = null;
                                            if ((v3i == v5i && v3o == v5o)) {
                                                if (v2i == 0 && v2o == null) {
                                                    break M76;
                                                } else {
                                                    v7i = v7i + v0i;
                                                    pc = 193;
                                                    tmpI = ((StringLibLuaString2) v6o).getXmLRun(v7i, v8i, v1i);
                                                    v4i = tmpI;
                                                    break M76;
                                                }
                                            } else {
                                                v5i = 45;
                                                v5o = null;
                                                if ((v3i == v5i && v3o == v5o)) {
                                                    pc = 188;
                                                    tmpI = ((StringLibLuaString2) v6o).getXmMRun(v7i, v8i, v1i);
                                                    v7i = tmpI;
                                                    break M11;
                                                } else {
                                                    v8i = 63;
                                                    v8o = null;
                                                    if ((v3i == v8i && v3o == v8o)) {
                                                        M186: {
                                                            if (v2i == 0 && v2o == null) {
                                                                break M186;
                                                            } else {
                                                                v8i = v7i + 1;
                                                                v2i = v1i + 1;
                                                                pc = 179;
                                                                tmpI = ((StringLibLuaString2) v6o).getXmGRun(v8i, v2i);
                                                                v8i = tmpI;
                                                                v8o = null;
                                                                if ((v8i == v4i && v8o == v4o)) {
                                                                    break M186;
                                                                } else {
                                                                    pc = 182;
                                                                    v7i = ((StringLibLuaString2) v6o).intValue2;
                                                                    v7i = v7i + v0i;
                                                                    pc = 184;
                                                                    ((StringLibLuaString2) v6o).intValue2 = v7i;
                                                                    resultI = v8i;
                                                                    return resultI;
                                                                }
                                                            }
                                                        }
                                                        v8i = v1i + 1;
                                                        v8o = null;
                                                        continue L6;
                                                    } else {
                                                        if (v2i != 0 || v2o != null) {
                                                            v7i = v7i + 1;
                                                            v7o = null;
                                                            break M121;
                                                        } else {
                                                            break M76;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    v8i = v1i;
                                    v8o = null;
                                    continue L6;
                                }
                                pc = 76;
                                v7i = ((StringLibLuaString2) v6o).intValue2;
                                v7i = v7i + v0i;
                                pc = 78;
                                ((StringLibLuaString2) v6o).intValue2 = v7i;
                                resultI = v4i;
                                return resultI;
                            } else {
                                break M11;
                            }
                        }
                        pc = 11;
                        v8i = ((StringLibLuaString2) v6o).intValue2;
                        v8i = v8i + v0i;
                        pc = 13;
                        ((StringLibLuaString2) v6o).intValue2 = v8i;
                        resultI = v7i;
                        return resultI;
                    }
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
        7, 10, 33, -1, 15, 75, 33, -1, 81, 181, 33, -1, 188, 198, 33, -1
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

    int getXmHRun(int v4i, int v5i) {
        xm_hState st = new xm_hState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        return xm_h_run(st);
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

    private static int xm_h_run(xm_hState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((StringLibLuaString2) v3o).getXmDRun(v5i);
                    v5i = tmpI;
                    pc = 2;
                    v0o = ((StringLibLuaString2) v3o).intArray2;
                    pc = 3;
                    v0i = ((int[]) v0o)[v5i];
                    pc = 4;
                    v1o = ((StringLibLuaString2) v3o).luaString3;
                    pc = 5;
                    tmpI = ((LuaString) v1o).getIntValue262();
                    v1i = tmpI;
                    v1i = v1i - v4i;
                    M17: {
                        if (v1i < v0i) {
                            break M17;
                        } else {
                            pc = 9;
                            v1o = ((StringLibLuaString2) v3o).luaString3;
                            pc = 10;
                            v2o = ((StringLibLuaString2) v3o).intArray;
                            pc = 11;
                            v5i = ((int[]) v2o)[v5i];
                            pc = 12;
                            tmpI = (LuaString.isLuaString((LuaString) v1o, v5i, (LuaString) v1o, v4i, v0i)) ? 1 : 0;
                            v5i = tmpI;
                            v5o = null;
                            if (v5i == 0 && v5o == null) {
                                break M17;
                            } else {
                                v4i = v4i + v0i;
                                resultI = v4i;
                                return resultI;
                            }
                        }
                    }
                    v4i = 0xffffffff;
                    resultI = v4i;
                    return resultI;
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

    int getXmJRun(int v7i, int v8i) {
        xm_jState st = new xm_jState();
        st.v6o = this;
        st.v7i = v7i;
        st.v8i = v8i;
        return xm_j_run(st);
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

    private static int xm_j_run(xm_jState st) {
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
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((StringLibLuaString2) v6o).luaString22;
                    pc = 1;
                    tmpI = ((LuaString) v0o).getIntValue262();
                    v0i = tmpI;
                    v0o = null;
                    M8: {
                        M6: {
                            if ((v8i == v0i && v8o == v0o)) {
                                break M6;
                            } else {
                                v1i = v8i + 1;
                                v1o = null;
                                if ((v1i != v0i || v1o != v0o)) {
                                    break M8;
                                } else {
                                    break M6;
                                }
                            }
                        }
                        v0o = "malformed pattern (missing arguments to '%b')";
                        pc = 7;
                        tmpO = LuaValue.getLuaValue19((String) v0o);
                        break M8;
                    }
                    pc = 8;
                    v0o = ((StringLibLuaString2) v6o).luaString3;
                    pc = 9;
                    tmpI = ((LuaString) v0o).getIntValue262();
                    v0i = tmpI;
                    v1i = 0xffffffff;
                    if (v7i < v0i) {
                        pc = 14;
                        v2o = ((StringLibLuaString2) v6o).luaString22;
                        pc = 15;
                        tmpI = ((LuaString) v2o).getG3(v8i);
                        v2i = tmpI;
                        v2o = null;
                        pc = 17;
                        v3o = ((StringLibLuaString2) v6o).luaString3;
                        pc = 18;
                        tmpI = ((LuaString) v3o).getG3(v7i);
                        v3i = tmpI;
                        v3o = null;
                        if ((v3i == v2i && v3o == v2o)) {
                            pc = 22;
                            v3o = ((StringLibLuaString2) v6o).luaString22;
                            v4i = 1;
                            v8i = v8i + v4i;
                            pc = 25;
                            tmpI = ((LuaString) v3o).getG3(v8i);
                            v8i = tmpI;
                            v8o = null;
                            L27: while (true) {
                                v3i = v7i + 1;
                                if (v3i >= v0i) {
                                    resultI = v1i;
                                    return resultI;
                                } else {
                                    pc = 29;
                                    v5o = ((StringLibLuaString2) v6o).luaString3;
                                    pc = 30;
                                    tmpI = ((LuaString) v5o).getG3(v3i);
                                    v5i = tmpI;
                                    v5o = null;
                                    M37: {
                                        if ((v5i != v8i || v5o != v8o)) {
                                            pc = 39;
                                            v7o = ((StringLibLuaString2) v6o).luaString3;
                                            pc = 40;
                                            tmpI = ((LuaString) v7o).getG3(v3i);
                                            v7i = tmpI;
                                            v7o = null;
                                            if ((v7i != v2i || v7o != v2o)) {
                                                break M37;
                                            } else {
                                                v4i = v4i + 1;
                                                break M37;
                                            }
                                        } else {
                                            v4i = v4i + 0xffffffff;
                                            v4o = null;
                                            if (v4i != 0 || v4o != null) {
                                                break M37;
                                            } else {
                                                v7i = v7i + 2;
                                                resultI = v7i;
                                                return resultI;
                                            }
                                        }
                                    }
                                    v7i = v3i;
                                    continue L27;
                                }
                            }
                        } else {
                            resultI = v1i;
                            return resultI;
                        }
                    } else {
                        resultI = v1i;
                        return resultI;
                    }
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

    boolean isXmKRun(int v6i, int v7i, int v8i) {
        xm_kState st = new xm_kState();
        st.v5o = this;
        st.v6i = v6i;
        st.v7i = v7i;
        st.v8i = v8i;
        return xm_k_run(st);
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
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
    }

    private static boolean xm_k_run(xm_kState st) {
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
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((StringLibLuaString2) v5o).luaString22;
                    v1i = v7i + 1;
                    pc = 2;
                    tmpI = ((LuaString) v0o).getG3(v1i);
                    v0i = tmpI;
                    v0o = null;
                    v2i = 94;
                    v2o = null;
                    M12: {
                        if ((v0i != v2i || v0o != v2o)) {
                            v0i = 1;
                            break M12;
                        } else {
                            v7i = v1i;
                            v0i = 0;
                            break M12;
                        }
                    }
                    L12: while (true) {
                        v1i = v7i + 1;
                        if (v1i >= v8i) {
                            v6i = v0i ^ 1;
                            resultI = v6i;
                            return resultI != 0;
                        } else {
                            pc = 14;
                            v2o = ((StringLibLuaString2) v5o).luaString22;
                            pc = 15;
                            tmpI = ((LuaString) v2o).getG3(v1i);
                            v2i = tmpI;
                            v2o = null;
                            v4i = 37;
                            v4o = null;
                            if ((v2i != v4i || v2o != v4o)) {
                                pc = 27;
                                v2o = ((StringLibLuaString2) v5o).luaString22;
                                v4i = v7i + 2;
                                pc = 29;
                                tmpI = ((LuaString) v2o).getG3(v4i);
                                v2i = tmpI;
                                v2o = null;
                                v4i = 45;
                                v4o = null;
                                M47: {
                                    if ((v2i != v4i || v2o != v4o)) {
                                        break M47;
                                    } else {
                                        v2i = v7i + 3;
                                        if (v2i >= v8i) {
                                            break M47;
                                        } else {
                                            pc = 35;
                                            v1o = ((StringLibLuaString2) v5o).luaString22;
                                            v7i = v7i + 1;
                                            pc = 37;
                                            tmpI = ((LuaString) v1o).getG3(v7i);
                                            v7i = tmpI;
                                            M45: {
                                                if (v7i > v6i) {
                                                    break M45;
                                                } else {
                                                    pc = 40;
                                                    v7o = ((StringLibLuaString2) v5o).luaString22;
                                                    pc = 41;
                                                    tmpI = ((LuaString) v7o).getG3(v2i);
                                                    v7i = tmpI;
                                                    if (v6i > v7i) {
                                                        break M45;
                                                    } else {
                                                        resultI = v0i;
                                                        return resultI != 0;
                                                    }
                                                }
                                            }
                                            v7i = v2i;
                                            continue L12;
                                        }
                                    }
                                }
                                pc = 47;
                                v7o = ((StringLibLuaString2) v5o).luaString22;
                                pc = 48;
                                tmpI = ((LuaString) v7o).getG3(v1i);
                                v7i = tmpI;
                                v7o = null;
                                if ((v7i != v6i || v7o != v6o)) {
                                    v7i = v1i;
                                    continue L12;
                                } else {
                                    resultI = v0i;
                                    return resultI != 0;
                                }
                            } else {
                                v7i = v7i + 2;
                                pc = 20;
                                v1o = ((StringLibLuaString2) v5o).luaString22;
                                pc = 21;
                                tmpI = ((LuaString) v1o).getG3(v7i);
                                v1i = tmpI;
                                pc = 23;
                                tmpI = (StringLibLuaString2.isXmIRun(v6i, v1i)) ? 1 : 0;
                                v1i = tmpI;
                                v1o = null;
                                if (v1i == 0 && v1o == null) {
                                    continue L12;
                                } else {
                                    resultI = v0i;
                                    return resultI != 0;
                                }
                            }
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

    int getXmLRun(int v4i, int v5i, int v6i) {
        xm_lState st = new xm_lState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6i = v6i;
        return xm_l_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_l_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_lState {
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
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
    }

    private static int xm_l_run(xm_lState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    L1: while (true) {
                        v1i = v4i + v0i;
                        pc = 2;
                        v2o = ((StringLibLuaString2) v3o).luaString3;
                        pc = 3;
                        tmpI = ((LuaString) v2o).getIntValue262();
                        v2i = tmpI;
                        M14: {
                            if (v1i >= v2i) {
                                break M14;
                            } else {
                                pc = 6;
                                v2o = ((StringLibLuaString2) v3o).luaString3;
                                pc = 7;
                                tmpI = ((LuaString) v2o).getG3(v1i);
                                v1i = tmpI;
                                pc = 9;
                                tmpI = (((StringLibLuaString2) v3o).isXmQRun(v1i, v5i, v6i)) ? 1 : 0;
                                v1i = tmpI;
                                v1o = null;
                                if (v1i == 0 && v1o == null) {
                                    break M14;
                                } else {
                                    v0i = v0i + 1;
                                    continue L1;
                                }
                            }
                        }
                        L14: while (true) {
                            v5i = 0xffffffff;
                            v5o = null;
                            if (v0i < 0) {
                                resultI = v5i;
                                return resultI;
                            } else {
                                v1i = v4i + v0i;
                                v2i = v6i + 1;
                                pc = 18;
                                tmpI = ((StringLibLuaString2) v3o).getXmGRun(v1i, v2i);
                                v1i = tmpI;
                                v1o = null;
                                if ((v1i == v5i && v1o == v5o)) {
                                    v0i = v0i + 0xffffffff;
                                    continue L14;
                                } else {
                                    resultI = v1i;
                                    return resultI;
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_l_handler(pc, e);
                if (h < 0) {
                    xm_l_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_l_ctypes = {
    };
    private static final int[] xm_l_handlers = {
        
    };
    private static int xm_l_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_l_handlers.length; i += 4) {
            if (pc < xm_l_handlers[i] || pc >= xm_l_handlers[i + 1]) {
                continue;
            }
            int ti = xm_l_handlers[i + 3];
            if (ti < 0 || xm_l_ctypes[ti].isInstance(obj)) {
                return xm_l_handlers[i + 2];
            }
        }
        return -1;
    }

    int getXmMRun(int v3i, int v4i, int v5i) {
        xm_mState st = new xm_mState();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        st.v5i = v5i;
        return xm_m_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_m_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_mState {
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

    private static int xm_m_run(xm_mState st) {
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
        int v4i = st.v4i;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        v0i = v5i + 1;
                        pc = 1;
                        tmpI = ((StringLibLuaString2) v2o).getXmGRun(v3i, v0i);
                        v0i = tmpI;
                        v0o = null;
                        v1i = 0xffffffff;
                        v1o = null;
                        if ((v0i == v1i && v0o == v1o)) {
                            pc = 6;
                            v0o = ((StringLibLuaString2) v2o).luaString3;
                            pc = 7;
                            tmpI = ((LuaString) v0o).getIntValue262();
                            v0i = tmpI;
                            M18: {
                                if (v3i >= v0i) {
                                    break M18;
                                } else {
                                    pc = 10;
                                    v0o = ((StringLibLuaString2) v2o).luaString3;
                                    pc = 11;
                                    tmpI = ((LuaString) v0o).getG3(v3i);
                                    v0i = tmpI;
                                    pc = 13;
                                    tmpI = (((StringLibLuaString2) v2o).isXmQRun(v0i, v4i, v5i)) ? 1 : 0;
                                    v0i = tmpI;
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        break M18;
                                    } else {
                                        v3i = v3i + 1;
                                        continue L0;
                                    }
                                }
                            }
                            resultI = v1i;
                            return resultI;
                        } else {
                            resultI = v0i;
                            return resultI;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_m_handler(pc, e);
                if (h < 0) {
                    xm_m_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_m_ctypes = {
    };
    private static final int[] xm_m_handlers = {
        
    };
    private static int xm_m_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_m_handlers.length; i += 4) {
            if (pc < xm_m_handlers[i] || pc >= xm_m_handlers[i + 1]) {
                continue;
            }
            int ti = xm_m_handlers[i + 3];
            if (ti < 0 || xm_m_ctypes[ti].isInstance(obj)) {
                return xm_m_handlers[i + 2];
            }
        }
        return -1;
    }

    Varargs getXmNRun(boolean z, int v5i, int v6i) {
        xm_nState st = new xm_nState();
        st.v3o = this;
        st.v4i = (z ? 1 : 0);
        st.v5i = v5i;
        st.v6i = v6i;
        return xm_n_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_n_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_nState {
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
        int v6i;
    }

    private static Varargs xm_n_run(xm_nState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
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
        int v5i = st.v5i;
        int v6i = st.v6i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((StringLibLuaString2) v3o).intValue;
                    v0o = null;
                    v1i = 1;
                    v1o = null;
                    M5: {
                        if (v0i != 0 || v0o != null) {
                            break M5;
                        } else {
                            if (v4i == 0 && v4o == null) {
                                break M5;
                            } else {
                                v0i = 1;
                                v0o = null;
                                break M5;
                            }
                        }
                    }
                    if (v0i == 0 && v0o == null) {
                        pc = 21;
                        v4o = LuaValue.LUA_VALUE6;
                        resultO = v4o;
                        return (Varargs) resultO;
                    } else {
                        v4i = 0;
                        if ((v0i == v1i && v0o == v1o)) {
                            pc = 18;
                            tmpO = ((StringLibLuaString2) v3o).getXmORun(v4i, v5i, v6i);
                            v4o = tmpO;
                            resultO = v4o;
                            return (Varargs) resultO;
                        } else {
                            pc = 8;
                            v1o = new LuaValue[v0i];
                            L9: while (true) {
                                if (v4i >= v0i) {
                                    pc = 15;
                                    tmpO = LuaValue.getVarargs24((LuaValue[]) v1o);
                                    v4o = tmpO;
                                    resultO = v4o;
                                    return (Varargs) resultO;
                                } else {
                                    pc = 10;
                                    tmpO = ((StringLibLuaString2) v3o).getXmORun(v4i, v5i, v6i);
                                    v2o = tmpO;
                                    pc = 12;
                                    ((Object[]) v1o)[v4i] = v2o;
                                    v4i = v4i + 1;
                                    continue L9;
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_n_handler(pc, e);
                if (h < 0) {
                    xm_n_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_n_ctypes = {
    };
    private static final int[] xm_n_handlers = {
        
    };
    private static int xm_n_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_n_handlers.length; i += 4) {
            if (pc < xm_n_handlers[i] || pc >= xm_n_handlers[i + 1]) {
                continue;
            }
            int ti = xm_n_handlers[i + 3];
            if (ti < 0 || xm_n_ctypes[ti].isInstance(obj)) {
                return xm_n_handlers[i + 2];
            }
        }
        return -1;
    }

    void runXmPRun() {
        xm_pState st = new xm_pState();
        st.v1o = this;
        xm_p_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_p_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_pState {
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

    private static void xm_p_run(xm_pState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    pc = 1;
                    ((StringLibLuaString2) v1o).intValue = v0i;
                    v0i = 200;
                    pc = 3;
                    ((StringLibLuaString2) v1o).intValue2 = v0i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_p_handler(pc, e);
                if (h < 0) {
                    xm_p_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_p_ctypes = {
    };
    private static final int[] xm_p_handlers = {
        
    };
    private static int xm_p_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_p_handlers.length; i += 4) {
            if (pc < xm_p_handlers[i] || pc >= xm_p_handlers[i + 1]) {
                continue;
            }
            int ti = xm_p_handlers[i + 3];
            if (ti < 0 || xm_p_ctypes[ti].isInstance(obj)) {
                return xm_p_handlers[i + 2];
            }
        }
        return -1;
    }

    boolean isXmQRun(int v4i, int v5i, int v6i) {
        xm_qState st = new xm_qState();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6i = v6i;
        return xm_q_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_qState {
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

    private static boolean xm_q_run(xm_qState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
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
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((StringLibLuaString2) v3o).luaString22;
                    pc = 1;
                    tmpI = ((LuaString) v0o).getG3(v5i);
                    v0i = tmpI;
                    v0o = null;
                    v1i = 37;
                    v1o = null;
                    v2i = 1;
                    if ((v0i == v1i && v0o == v1o)) {
                        pc = 22;
                        v6o = ((StringLibLuaString2) v3o).luaString22;
                        v5i = v5i + v2i;
                        pc = 24;
                        tmpI = ((LuaString) v6o).getG3(v5i);
                        v5i = tmpI;
                        pc = 26;
                        tmpI = (StringLibLuaString2.isXmIRun(v4i, v5i)) ? 1 : 0;
                        v4i = tmpI;
                        resultI = v4i;
                        return resultI != 0;
                    } else {
                        v1i = 46;
                        v1o = null;
                        if ((v0i == v1i && v0o == v1o)) {
                            resultI = v2i;
                            return resultI != 0;
                        } else {
                            v1i = 91;
                            v1o = null;
                            if ((v0i == v1i && v0o == v1o)) {
                                v6i = v6i - v2i;
                                pc = 18;
                                tmpI = (((StringLibLuaString2) v3o).isXmKRun(v4i, v5i, v6i)) ? 1 : 0;
                                v4i = tmpI;
                                resultI = v4i;
                                return resultI != 0;
                            } else {
                                pc = 10;
                                v6o = ((StringLibLuaString2) v3o).luaString22;
                                pc = 11;
                                tmpI = ((LuaString) v6o).getG3(v5i);
                                v5i = tmpI;
                                v5o = null;
                                M16: {
                                    if ((v5i != v4i || v5o != v4o)) {
                                        v2i = 0;
                                        break M16;
                                    } else {
                                        break M16;
                                    }
                                }
                                resultI = v2i;
                                return resultI != 0;
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_q_handler(pc, e);
                if (h < 0) {
                    xm_q_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q_ctypes = {
    };
    private static final int[] xm_q_handlers = {
        
    };
    private static int xm_q_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q_handlers.length; i += 4) {
            if (pc < xm_q_handlers[i] || pc >= xm_q_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q_handlers[i + 3];
            if (ti < 0 || xm_q_ctypes[ti].isInstance(obj)) {
                return xm_q_handlers[i + 2];
            }
        }
        return -1;
    }

    /* ------------------------------------------------------------- *
     *  .method r(III)I
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    int getXmRRun(int v3i, int v4i, int v5i) {
        xm_rState st = new xm_rState();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        st.v5i = v5i;
        return xm_r_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_rState {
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
        int v5i;
    }

    private static int xm_r_run(xm_rState st) {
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
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((StringLibLuaString2) v2o).intValue;
                    v1i = 32;
                    M5: {
                        if (v0i < v1i) {
                            break M5;
                        } else {
                            v1o = "too many captures";
                            pc = 4;
                            tmpO = LuaValue.getLuaValue19((String) v1o);
                            break M5;
                        }
                    }
                    pc = 5;
                    v1o = ((StringLibLuaString2) v2o).intArray;
                    pc = 6;
                    ((int[]) v1o)[v0i] = v3i;
                    pc = 7;
                    v1o = ((StringLibLuaString2) v2o).intArray2;
                    pc = 8;
                    ((int[]) v1o)[v0i] = v5i;
                    v0i = v0i + 1;
                    pc = 10;
                    ((StringLibLuaString2) v2o).intValue = v0i;
                    pc = 11;
                    tmpI = ((StringLibLuaString2) v2o).getXmGRun(v3i, v4i);
                    v3i = tmpI;
                    v3o = null;
                    v4i = 0xffffffff;
                    v4o = null;
                    M18: {
                        if ((v3i != v4i || v3o != v4o)) {
                            break M18;
                        } else {
                            pc = 15;
                            v4i = ((StringLibLuaString2) v2o).intValue;
                            v4i = v4i + 0xffffffff;
                            pc = 17;
                            ((StringLibLuaString2) v2o).intValue = v4i;
                            break M18;
                        }
                    }
                    resultI = v3i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_r_handler(pc, e);
                if (h < 0) {
                    xm_r_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_r_ctypes = {
    };
    private static final int[] xm_r_handlers = {
        
    };
    private static int xm_r_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r_handlers.length; i += 4) {
            if (pc < xm_r_handlers[i] || pc >= xm_r_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r_handlers[i + 3];
            if (ti < 0 || xm_r_ctypes[ti].isInstance(obj)) {
                return xm_r_handlers[i + 2];
            }
        }
        return -1;
    }
}
