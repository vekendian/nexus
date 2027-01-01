package org.vekendian.nexus.core;

public abstract class HelperE {
    public static long getA(long address, boolean stripTag) {
        return stripTag ? address & 72057594037927935L : address;
    }
}
