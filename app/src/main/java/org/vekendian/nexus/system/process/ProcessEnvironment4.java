package org.vekendian.nexus.system.process;

/** Environment variable name ({@code java.lang.ProcessEnvironment.Variable}). */
class ProcessEnvironment4 extends ProcessEnvironment2 implements Comparable<ProcessEnvironment4> {
    protected ProcessEnvironment4(String text, byte[] bytes) {
        super(text, bytes);
    }

    /** Validated name: rejects strings containing '=' or NUL. */
    public static ProcessEnvironment4 getProcessEnvironment4(String name) {
        ProcessEnvironment.handleIndexOf2(name);
        return getBytes2(name);
    }

    public static ProcessEnvironment4 getProcessEnvironment42(byte[] bytes) {
        return new ProcessEnvironment4(new String(bytes), bytes);
    }

    /** Unvalidated name used only for lookups. */
    public static ProcessEnvironment4 getProcessEnvironment43(Object name) {
        return getBytes2((String) name);
    }

    public static ProcessEnvironment4 getBytes2(String name) {
        return new ProcessEnvironment4(name, name.getBytes());
    }

    @Override
    public int compareTo(ProcessEnvironment4 other) {
        return ProcessEnvironment.getArray(getByteArray(), other.getByteArray());
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof ProcessEnvironment4) && super.equals(obj);
    }
}
