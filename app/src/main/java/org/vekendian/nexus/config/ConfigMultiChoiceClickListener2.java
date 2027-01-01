package org.vekendian.nexus.config;

class ConfigMultiChoiceClickListener2 extends ConfigOptionMultiChoice {
    ConfigMultiChoiceClickListener2(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess, int helpRes) {
        super(id, titleRes, itemNameRes, defaultValue, key, perProcess, helpRes);
    }

    @Override
    protected void buildItems() {
        super.buildItems();
        if (this.config$p$b2 == null) {
            this.config$p$b2 = new ConfigMultiMainService(this);
        }
        buildScreenItems(true);
    }
}
