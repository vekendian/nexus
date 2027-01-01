package org.vekendian.nexus.ui.view;

import android.util.SparseIntArray;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


/** One memory region of the target process: type index and permission flags, start/end and mapped name. */
public class RegionListPointerUnknown {

    private static SparseIntArray pointerColors = null;

    private static int unknownPointerColor = 16777215;

    final int intValue2;

    public final long longValue;

    public final long longValue2;

    public String text;

    String text2;

    public RegionListPointerUnknown(int flags, long start, long end) {
        this.intValue2 = flags;
        this.longValue = start;
        this.longValue2 = end;
    }

    /** Text color for a pointer into region, by its permissions. */
    public static int getPointerUnknown(RegionListPointerUnknown region) {
        try {
            SparseIntArray colors = pointerColors;
            if (colors == null) {
                colors = new SparseIntArray(8);
                colors.append(4, Tools.getD0(R.color.pointer_unknown));
                colors.append(1, Tools.getD0(R.color.pointer_executable_writable));
                colors.append(2, Tools.getD0(R.color.pointer_executable));
                colors.append(16, Tools.getD0(R.color.pointer_writable));
                colors.append(8, Tools.getD0(R.color.pointer_readable));
                pointerColors = colors;
                unknownPointerColor = Tools.getD0(R.color.pointer_unknown);
            }
            int color = region != null ? colors.get(region.getPointerKind()) : 4;
            return color == 4 ? unknownPointerColor : color;
        } catch (Throwable e) {
            WriteHelper.getL("Failed getPointerColor for: " + region, e);
            return unknownPointerColor;
        }
    }

    /** Pointer kind key for the color table: 1 rwx-ish (w+x), 2 x, 16 w, 8 r, 4 unknown. */
    private int getPointerKind() {
        int flags = this.intValue2;
        if ((flags & 1536) == 1536) {
            return 1;
        }
        if ((flags & 1024) == 1024) {
            return 2;
        }
        if ((flags & 512) == 512) {
            return 16;
        }
        return (flags & 256) == 256 ? 8 : 4;
    }

    /** Mapped name; for an anonymous bss region the name of the preceding mapping plus ":bss". */
    public String getA() {
        if (this.text2 == null) {
            return this.text;
        }
        return this.text2 + ":bss";
    }

    public String getText2() {
        return this.text;
    }

    public CharSequence getCharSequence() {
        return RegionList.charSequenceArr2[this.intValue2 & 255];
    }

    public String getF() {
        int flags = this.intValue2;
        StringBuilder permissions = new StringBuilder();
        permissions.append((flags & 256) == 256 ? "r" : "-");
        permissions.append((flags & 512) == 512 ? "w" : "-");
        permissions.append((flags & 1024) == 1024 ? "x" : "-");
        permissions.append((flags & 2048) == 2048 ? "s" : "p");
        return permissions.toString();
    }

    public CharSequence getCharSequence2() {
        return Tools.applySpan(toString(), RegionList.intArray2[this.intValue2 & 255]);
    }

    @Override
    public String toString() {
        return ((Object) RegionList.charSequenceArr2[this.intValue2 & 255]) + ": " + NumberNameHelper.getG(this.longValue, 4) + '-' + NumberNameHelper.getG(this.longValue2, 4) + ' ' + getF() + " '" + this.text + '\'';
    }
}
