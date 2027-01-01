package org.vekendian.nexus.ui.listener;

/** Parsed range search query ("from~to"): bounds, value types and the equal/not-equal sign. */
public class BusyDialogHelper2 {

    public long longValue = 0;

    public long longValue2 = 0;

    public int intValue = 0;

    public int intValue2 = 536870912;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(": ");
        sb.append(this.longValue);
        sb.append(this.intValue2 == 536870912 ? "~" : "~~");
        sb.append(this.longValue2);
        sb.append(' ');
        sb.append(this.intValue);
        return sb.toString();
    }
}
