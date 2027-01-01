package org.vekendian.nexus.config;

class ConfigTimeText implements ConfigOptionChangeListener {

    final ConfigOption config$p3;

    final ConfigTimeTimeJumpTextWatcher o2_b2;

    ConfigTimeText(ConfigTimeTimeJumpTextWatcher timeJumpDialog, ConfigOption panelOption) {
        this.o2_b2 = timeJumpDialog;
        this.config$p3 = panelOption;
    }

    @Override
    public void onOptionChanged(int newValue) {
        this.config$p3.setChangeListener(null);
        this.o2_b2.textView3.setText(this.config$p3.toString());
    }
}
