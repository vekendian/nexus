package org.vekendian.nexus.util;

import java.util.LinkedHashMap;
import java.util.Map;

class ToolsHelperData extends LinkedHashMap {
    ToolsHelperData(int initialCapacity, float loadFactor, boolean accessOrder) {
        super(initialCapacity, loadFactor, accessOrder);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry eldest) {
        return size() > 128;
    }
}
