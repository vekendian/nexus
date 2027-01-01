package org.vekendian.nexus.util;

import java.util.ArrayList;
import java.util.List;

/** Collects CharSequence parts (keeping spans) and concatenates them; supports "%s" templates. */
public class ToolsHelper16 {

    private final List parts = new ArrayList();

    public ToolsHelper16 getToolsHelper16(CharSequence part) {
        parts.add(part);
        return this;
    }

    public ToolsHelper16 getSubstring(String format, CharSequence... args) {
        int fromIndex = 0;
        int argIndex = 0;
        while (true) {
            int placeholderIndex = format.indexOf("%s", fromIndex);
            if (placeholderIndex < 0) {
                parts.add(format.substring(fromIndex, format.length()));
                return this;
            }
            parts.add(format.substring(fromIndex, placeholderIndex));
            parts.add(args[argIndex]);
            fromIndex = placeholderIndex + 2;
            argIndex++;
        }
    }

    public int getC() {
        return parts.size();
    }

    public CharSequence getToArray() {
        return Tools.getConcat((CharSequence[]) parts.toArray(new CharSequence[parts.size()]));
    }
}
