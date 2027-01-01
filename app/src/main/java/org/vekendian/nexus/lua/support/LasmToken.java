package org.vekendian.nexus.lua.support;

import java.io.Serializable;

/** Lua assembler parser token: kind, source position, image text and links to the next and special tokens. */
public class LasmToken implements Serializable {

    public int intValue;

    public int intValue2;

    public int intValue3;

    public int intValue4;

    public int intValue5;

    public String text;

    public LasmToken dataF;
    public LasmToken dataF2;

    public LasmToken() {
    }

    public LasmToken(int kind, String image) {
        this.intValue = kind;
        this.text = image;
    }

    public static LasmToken newToken(int kind, String image) {
        return new LasmToken(kind, image);
    }

    public String toString() {
        return this.text;
    }
}
