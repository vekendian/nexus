package org.vekendian.nexus.system.process;

/** Environment string paired with its platform bytes; equality and hashing are byte-based. */
abstract class ProcessEnvironment2 {

    protected final String text;

    protected final byte[] byteArray;

    protected ProcessEnvironment2(String text, byte[] byteArray) {
        this.text = text;
        this.byteArray = byteArray;
    }

    public byte[] getByteArray() {
        return byteArray;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ProcessEnvironment2) && ProcessEnvironment.isArray(getByteArray(), ((ProcessEnvironment2) obj).getByteArray());
    }

    public int hashCode() {
        return ProcessEnvironment.getArray2(getByteArray());
    }

    public String toString() {
        return text;
    }
}
