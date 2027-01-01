package org.vekendian.nexus.system.process;

import java.util.Iterator;
import java.util.Map;

/** Iterator of {@link ProcessEnvironmentClear} wrapping each byte-level entry as a String entry. */
class ProcessEnvironmentRemove implements Iterator {

    Iterator iterator;

    final ProcessEnvironmentClear processEnvironment$c2;

    ProcessEnvironmentRemove(ProcessEnvironmentClear entrySet) {
        this.processEnvironment$c2 = entrySet;
        this.iterator = entrySet.set2.iterator();
    }

    @Override
    public Map.Entry next() {
        return new ProcessEnvironmentKey((Map.Entry) iterator.next());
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
