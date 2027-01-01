package org.vekendian.nexus.core;

public class HelperV0 {

    long longValue;

    long longValue2;

    public HelperV0(long j, long j2) {
        this.longValue = j;
        this.longValue2 = j2;
    }

    public String getA() {
        return NumberNameHelper.getG(this.longValue, 32);
    }

    public long getLongValue2() {
        return this.longValue2;
    }
}
