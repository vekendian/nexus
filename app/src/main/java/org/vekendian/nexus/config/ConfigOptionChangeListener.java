package org.vekendian.nexus.config;

/** Listener notified with the new value after an option has been changed. */
public interface ConfigOptionChangeListener {
    void onOptionChanged(int newValue);
}
