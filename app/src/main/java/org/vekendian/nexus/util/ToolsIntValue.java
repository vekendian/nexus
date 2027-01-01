package org.vekendian.nexus.util;

class ToolsIntValue {

    private static final ThreadLocal THREAD_LOCAL = new ToolsIntHelper_2();

    private ToolsIntValue() {
    }

    ToolsIntValue(ToolsTask5 tools$j) {
        this();
    }

    public void handleIntValue(int bit) {
        ThreadLocal threadLocal = THREAD_LOCAL;
        threadLocal.set(Integer.valueOf((~bit) & ((Integer) threadLocal.get()).intValue()));
    }

    public boolean isIntValue(int bit) {
        ThreadLocal threadLocal = THREAD_LOCAL;
        int activeBits = ((Integer) threadLocal.get()).intValue();
        if ((activeBits & bit) != 0) {
            return false;
        }
        threadLocal.set(Integer.valueOf(bit | activeBits));
        return true;
    }

    static class ToolsIntHelper_2 extends ThreadLocal {
        ToolsIntHelper_2() {
        }

        @Override
        protected Integer initialValue() {
            return 0;
        }
    }

}
