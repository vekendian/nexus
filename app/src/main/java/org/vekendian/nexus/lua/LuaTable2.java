package org.vekendian.nexus.lua;

/** Iterator over a {@link LuaTable}: walks the array part first, then every hash bucket chain. */
public class LuaTable2 {

    /** Combined position: array index, or array length + hash bucket index. */
    private int position = -1;

    private LuaTableLuaValueCallback currentSlot = null;

    private LuaTableLuaValueCallback2 currentEntry = null;

    final LuaTable luaTable2;

    public LuaTable2(LuaTable table) {
        luaTable2 = table;
    }

    /** Returns the 1-based array key of the current element, or 0 when positioned in the hash part. */
    public int getA() {
        if (currentEntry == null)
            return position + 1;
        return 0;
    }

    public LuaValue getLuaValue() {
        return currentEntry != null ? currentEntry.getLuaValue132() : LuaLong.getXmI2(position + 1);
    }

    /** Advances to the next live element; returns false when iteration is finished. */
    public boolean isC() {
        LuaTableLuaValueCallback slot = currentSlot;
        while (slot != null) {
            slot = slot.getLuaTableM3();
            LuaTableLuaValueCallback2 entry;
            if (slot != null && (entry = slot.getThis()) != null) {
                currentSlot = slot;
                currentEntry = entry;
                return true;
            }
        }
        currentSlot = null;
        currentEntry = null;
        LuaTable table = luaTable2;
        int arrayIndex = position + 1;
        for (; arrayIndex < table.luaValueArray.length; arrayIndex++) {
            if (table.luaValueArray[arrayIndex] == null)
                continue;
            LuaValueCallback metatable = table.luaValueCallback;
            if (metatable == null || metatable.getXmORun(table.luaValueArray, arrayIndex) != null) {
                position = arrayIndex;
                return true;
            }
        }
        for (int hashIndex = arrayIndex - table.luaValueArray.length; hashIndex < table.luaTableLuaValueCallbackArray.length; hashIndex++) {
            for (LuaTableLuaValueCallback hashSlot = table.luaTableLuaValueCallbackArray[hashIndex]; hashSlot != null; hashSlot = hashSlot.getLuaTableM3()) {
                LuaTableLuaValueCallback2 hashEntry = hashSlot.getThis();
                if (hashEntry != null) {
                    position = hashIndex + table.luaValueArray.length;
                    currentSlot = hashSlot;
                    currentEntry = hashEntry;
                    return true;
                }
            }
        }
        return false;
    }

    public LuaValue getLuaValue2() {
        if (currentEntry != null)
            return currentEntry.getLuaValue122();
        LuaTable table = luaTable2;
        LuaValueCallback metatable = table.luaValueCallback;
        LuaValue[] array = table.luaValueArray;
        return metatable == null ? array[position] : metatable.getXmORun(array, position);
    }
}
