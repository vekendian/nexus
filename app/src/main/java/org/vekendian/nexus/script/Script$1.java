package org.vekendian.nexus.script;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;


/** Restores the memory-ranges setting saved before the script ran and commits the config (UI thread). */
class Script$1 implements Runnable {

    final Script$SavedState script$SavedState2;

    final Script script2;

    Script$1(Script script, Script$SavedState savedState) {
        this.script2 = script;
        this.script$SavedState2 = savedState;
    }

    @Override
    public void run() {
        Config.getOption(R.id.config_ranges).intValue6 = this.script$SavedState2.intValue;
        Config.save();
    }
}
