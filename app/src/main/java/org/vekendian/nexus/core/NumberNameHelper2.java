package org.vekendian.nexus.core;

/** One entry of a value type chooser: type flags, display label and an optional hit count prefix. */
public class NumberNameHelper2 {

    public int intValue;

    CharSequence charSequence2;

    public int intValue2;

    public NumberNameHelper2(int flags, CharSequence label, int count) {
        this.intValue = flags;
        this.charSequence2 = label;
        this.intValue2 = count;
    }

    public String toString() {
        if (this.intValue2 <= 0) {
            return this.charSequence2.toString();
        }
        return this.intValue2 + ": " + this.charSequence2.toString();
    }
}
