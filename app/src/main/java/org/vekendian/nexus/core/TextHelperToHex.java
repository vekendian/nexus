package org.vekendian.nexus.core;

/** Result of parsing a user number: raw value bits, negative-sign flag and the matching value type flags. */
public class TextHelperToHex {

    public long longValue = 0;

    public boolean flag = false;

    public int intValue = 0;

    public String toString() {
        return super.toString() + ": " + this.longValue + " 0x" + Integer.toHexString(this.intValue);
    }
}
