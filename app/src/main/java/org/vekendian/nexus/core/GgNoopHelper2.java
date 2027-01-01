package org.vekendian.nexus.core;

public final class GgNoopHelper2 {

    public final String text;

    final boolean flag;

    final boolean flag2;

    GgNoopHelper2(String output, boolean timedOut, boolean started) {
        this.text = output;
        this.flag = timedOut;
        this.flag2 = started;
    }
}
