package org.vekendian.nexus.system.process;

/** Environment variable value ({@code java.lang.ProcessEnvironment.Value}). */
class ProcessEnvironment3 extends ProcessEnvironment2 implements Comparable<ProcessEnvironment3> {
    protected ProcessEnvironment3(String text, byte[] bytes) {
        super(text, bytes);
    }

    /** Validated value: rejects strings containing NUL. */
    public static ProcessEnvironment3 getProcessEnvironment3(String value) {
        ProcessEnvironment.handleIndexOf(value);
        return getBytes(value);
    }

    public static ProcessEnvironment3 getProcessEnvironment32(byte[] bytes) {
        return new ProcessEnvironment3(new String(bytes), bytes);
    }

    /** Unvalidated value used only for lookups. */
    public static ProcessEnvironment3 getProcessEnvironment33(Object value) {
        return getBytes((String) value);
    }

    public static ProcessEnvironment3 getBytes(String value) {
        return new ProcessEnvironment3(value, value.getBytes());
    }

    @Override
    public int compareTo(ProcessEnvironment3 other) {
        return ProcessEnvironment.getArray(getByteArray(), other.getByteArray());
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof ProcessEnvironment3) && super.equals(obj);
    }
}
