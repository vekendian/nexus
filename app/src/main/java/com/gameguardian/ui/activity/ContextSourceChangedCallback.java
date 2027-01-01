package com.gameguardian.ui.activity;

import com.gameguardian.config.ConfigOption;
import com.gameguardian.config.ConfigOptionChangeListener;



/** Callback for the context-source setting dialog: detaches itself and restarts the app. */
class ContextSourceChangedCallback implements ConfigOptionChangeListener {

    final ConfigOption contextSourceOption;

    final MainActivity rVar2;

    ContextSourceChangedCallback(MainActivity activity, ConfigOption configItem) {
        this.rVar2 = activity;
        this.contextSourceOption = configItem;
    }

    @Override
    public void onOptionChanged(int value) {
        this.contextSourceOption.setChangeListener(null);
        MainActivity.restartApp();
    }
}
