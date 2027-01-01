package org.vekendian.nexus.core;

class AsmFailedHelper2 implements Comparable<AsmFailedHelper2> {

    long longValue;

    int intValue;

    public AsmFailedHelper2(long immediate, int encoding) {
        this.longValue = immediate;
        this.intValue = encoding;
    }

    @Override
    public int compareTo(AsmFailedHelper2 o) {
        long immediate = this.longValue;
        long otherImmediate = o.longValue;
        if (immediate < otherImmediate) {
            return -1;
        }
        return immediate == otherImmediate ? 0 : 1;
    }
}
