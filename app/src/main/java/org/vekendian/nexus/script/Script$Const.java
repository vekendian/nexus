package org.vekendian.nexus.script;

/** A named {@code gg.*} constant, used to print flag arguments symbolically in the debug log. */
class Script$Const {

    final String text;

    final int intValue;

    public Script$Const(String name, int value) {
        this.text = name;
        this.intValue = value;
    }
}
