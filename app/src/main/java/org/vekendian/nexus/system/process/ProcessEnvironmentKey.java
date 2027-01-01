package org.vekendian.nexus.system.process;

import java.util.Map;

/** String view of one byte-level environment entry ({@code ProcessEnvironment.StringEntry}). */
class ProcessEnvironmentKey implements Map.Entry<String, String> {

    final Map.Entry map$Entry2;

    public ProcessEnvironmentKey(Map.Entry backingEntry) {
        this.map$Entry2 = backingEntry;
    }

    @Override
    public String getKey() {
        return ((ProcessEnvironment4) map$Entry2.getKey()).toString();
    }

    @Override
    public String getValue() {
        return ((ProcessEnvironment3) map$Entry2.getValue()).toString();
    }

    @Override
    public String setValue(String value) {
        return ((ProcessEnvironment3) map$Entry2.setValue(ProcessEnvironment3.getProcessEnvironment3(value))).toString();
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof ProcessEnvironmentKey) && map$Entry2.equals(((ProcessEnvironmentKey) obj).map$Entry2);
    }

    @Override
    public int hashCode() {
        return map$Entry2.hashCode();
    }

    public String toString() {
        return getKey() + '=' + getValue();
    }
}
