package org.vekendian.nexus.config;

import org.vekendian.nexus.service.MainService;



class ConfigMultiMainService implements ConfigOptionChangeListener {

    final ConfigMultiChoiceClickListener2 config$c2;

    ConfigMultiMainService(ConfigMultiChoiceClickListener2 option) {
        this.config$c2 = option;
    }

    @Override
    public void onOptionChanged(int newValue) {
        MainService.instance.runE02();
    }
}
