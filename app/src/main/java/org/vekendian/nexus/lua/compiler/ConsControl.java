package org.vekendian.nexus.lua.compiler;

public class ConsControl {

    ExpDesc lastItem = new ExpDesc();

    ExpDesc table;

    int hashCount;

    int arrayCount;

    int pendingStore;

    ConsControl() {
    }
}
