package org.vekendian.nexus.system.process;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/** String view of the byte-level environment entry set ({@code ProcessEnvironment.StringEntrySet}). */
class ProcessEnvironmentClear extends AbstractSet {

    final Set set2;

    public ProcessEnvironmentClear(Set backingEntrySet) {
        this.set2 = backingEntrySet;
    }

    /** Converts a String entry back to the byte-level entry stored in the backing set. */
    private static Map.Entry toBackingEntry(Object entry) {
        return entry instanceof ProcessEnvironmentKey ? ((ProcessEnvironmentKey) entry).map$Entry2 : new ProcessEnvironmentKey2_2(entry);
    }

    @Override
    public void clear() {
        set2.clear();
    }

    @Override
    public boolean contains(Object o) {
        return set2.contains(toBackingEntry(o));
    }

    @Override
    public boolean equals(Object o) {
        return (o instanceof ProcessEnvironmentClear) && set2.equals(((ProcessEnvironmentClear) o).set2);
    }

    @Override
    public int hashCode() {
        return set2.hashCode();
    }

    @Override
    public boolean isEmpty() {
        return set2.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new ProcessEnvironmentRemove(this);
    }

    @Override
    public boolean remove(Object o) {
        return set2.remove(toBackingEntry(o));
    }

    @Override
    public int size() {
        return set2.size();
    }

    /** Read-only byte-level view of a foreign String entry, used for entry-set lookups. */
    static class ProcessEnvironmentKey2_2 implements Map.Entry<ProcessEnvironment4, ProcessEnvironment3> {

        final Object object;

        ProcessEnvironmentKey2_2(Object stringEntry) {
            this.object = stringEntry;
        }

        @Override
        public ProcessEnvironment4 getKey() {
            return ProcessEnvironment4.getProcessEnvironment43(((Map.Entry) object).getKey());
        }

        @Override
        public ProcessEnvironment3 getValue() {
            return ProcessEnvironment3.getProcessEnvironment33(((Map.Entry) object).getValue());
        }

        @Override
        public ProcessEnvironment3 setValue(ProcessEnvironment3 value) {
            throw new UnsupportedOperationException();
        }
    }

}
