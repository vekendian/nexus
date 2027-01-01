package org.vekendian.nexus.system.process;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Iterator;

/** String-keyed environment map over a byte-level variable/value map ({@code ProcessEnvironment.StringEnvironment}). */
class ProcessEnvironmentEntrySetMap extends AbstractMap<String, String> {

    private Map backingMap;

    public ProcessEnvironmentEntrySetMap(Map backingMap) {
        this.backingMap = backingMap;
    }

    private static String toStringOrNull(ProcessEnvironment3 value) {
        if (value == null) {
            return null;
        }
        return value.toString();
    }

    @Override
    public String get(Object key) {
        return toStringOrNull((ProcessEnvironment3) backingMap.get(ProcessEnvironment4.getProcessEnvironment43(key)));
    }

    @Override
    public String put(String key, String value) {
        return toStringOrNull((ProcessEnvironment3) backingMap.put(ProcessEnvironment4.getProcessEnvironment4(key), ProcessEnvironment3.getProcessEnvironment3(value)));
    }

    @Override
    public String remove(Object key) {
        return toStringOrNull((ProcessEnvironment3) backingMap.remove(ProcessEnvironment4.getProcessEnvironment43(key)));
    }

    @Override
    public void clear() {
        backingMap.clear();
    }

    @Override
    public boolean containsKey(Object key) {
        return backingMap.containsKey(ProcessEnvironment4.getProcessEnvironment43(key));
    }

    @Override
    public boolean containsValue(Object value) {
        return backingMap.containsValue(ProcessEnvironment3.getProcessEnvironment33(value));
    }

    /** Builds the native {@code NAME=value\0...} block and stores the entry count in {@code envCount[0]}. */
    public byte[] getArraycopy(int[] envCount) {
        // Each entry needs '=' and a NUL terminator besides its bytes.
        int size = backingMap.size() * 2;
        for (Map.Entry entry : (Collection<Map.Entry>) backingMap.entrySet()) {
            size = size + ((ProcessEnvironment4) entry.getKey()).getByteArray().length + ((ProcessEnvironment3) entry.getValue()).getByteArray().length;
        }
        byte[] block = new byte[size];
        int offset = 0;
        for (Map.Entry entry : (Collection<Map.Entry>) backingMap.entrySet()) {
            byte[] keyBytes = ((ProcessEnvironment4) entry.getKey()).getByteArray();
            byte[] valueBytes = ((ProcessEnvironment3) entry.getValue()).getByteArray();
            System.arraycopy(keyBytes, 0, block, offset, keyBytes.length);
            int equalsPos = offset + keyBytes.length;
            int valuePos = equalsPos + 1;
            block[equalsPos] = '=';
            System.arraycopy(valueBytes, 0, block, valuePos, valueBytes.length);
            offset = valueBytes.length + 1 + valuePos;
        }
        envCount[0] = backingMap.size();
        return block;
    }

    @Override
    public Set entrySet() {
        return new ProcessEnvironmentClear(backingMap.entrySet());
    }

    @Override
    public boolean isEmpty() {
        return backingMap.isEmpty();
    }

    @Override
    public Set keySet() {
        return new ProcessEnvironmentClear2_2(backingMap.keySet());
    }

    @Override
    public int size() {
        return backingMap.size();
    }

    @Override
    public Collection values() {
        return new ProcessEnvironmentClear3_2(backingMap.values());
    }

    /** String view of the environment's variable-name key set ({@code ProcessEnvironment.StringKeySet}). */
    static class ProcessEnvironmentClear2_2 extends AbstractSet {

        final Set set2;

        public ProcessEnvironmentClear2_2(Set backingKeySet) {
            this.set2 = backingKeySet;
        }

        @Override
        public void clear() {
            set2.clear();
        }

        @Override
        public boolean contains(Object o) {
            return set2.contains(ProcessEnvironment4.getProcessEnvironment43(o));
        }

        @Override
        public boolean isEmpty() {
            return set2.isEmpty();
        }

        @Override
        public Iterator iterator() {
            return new ProcessEnvironmentRemove2_2(this);
        }

        @Override
        public boolean remove(Object o) {
            return set2.remove(ProcessEnvironment4.getProcessEnvironment43(o));
        }

        @Override
        public int size() {
            return set2.size();
        }

        /** Iterator of {@link ProcessEnvironmentClear2} yielding variable names as Strings. */
        static class ProcessEnvironmentRemove2_2 implements Iterator {

            Iterator iterator;

            final ProcessEnvironmentClear2_2 processEnvironment$e2;

            ProcessEnvironmentRemove2_2(ProcessEnvironmentClear2_2 keySet) {
                this.processEnvironment$e2 = keySet;
                this.iterator = keySet.set2.iterator();
            }

            @Override
            public String next() {
                return ((ProcessEnvironment4) iterator.next()).toString();
            }

            @Override
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override
            public void remove() {
                iterator.remove();
            }
        }

    }

    /** String view of the environment's values ({@code ProcessEnvironment.StringValues}). */
    static class ProcessEnvironmentClear3_2 extends AbstractCollection {

        final Collection collection2;

        public ProcessEnvironmentClear3_2(Collection backingValues) {
            this.collection2 = backingValues;
        }

        @Override
        public void clear() {
            collection2.clear();
        }

        @Override
        public boolean contains(Object o) {
            return collection2.contains(ProcessEnvironment3.getProcessEnvironment33(o));
        }

        @Override
        public boolean equals(Object obj) {
            return (obj instanceof ProcessEnvironmentClear3_2) && collection2.equals(((ProcessEnvironmentClear3_2) obj).collection2);
        }

        @Override
        public int hashCode() {
            return collection2.hashCode();
        }

        @Override
        public boolean isEmpty() {
            return collection2.isEmpty();
        }

        @Override
        public Iterator iterator() {
            return new ProcessEnvironmentRemove3_2(this);
        }

        @Override
        public boolean remove(Object o) {
            return collection2.remove(ProcessEnvironment3.getProcessEnvironment33(o));
        }

        @Override
        public int size() {
            return collection2.size();
        }

        /** Iterator of {@link ProcessEnvironmentClear3} yielding values as Strings. */
        static class ProcessEnvironmentRemove3_2 implements Iterator {

            Iterator iterator;

            final ProcessEnvironmentClear3_2 processEnvironment$f2;

            ProcessEnvironmentRemove3_2(ProcessEnvironmentClear3_2 values) {
                this.processEnvironment$f2 = values;
                this.iterator = values.collection2.iterator();
            }

            @Override
            public String next() {
                return ((ProcessEnvironment3) iterator.next()).toString();
            }

            @Override
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override
            public void remove() {
                iterator.remove();
            }
        }

    }

}
