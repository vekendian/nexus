package org.vekendian.nexus.service;

import android.content.Context;

import org.vekendian.nexus.ui.view.FloatPanel;



class MainServiceView extends FloatPanel {
    final String text2;
    final int intValue10;
    final int intValue11;
    final MainService mainService2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainServiceView(MainService mainService, Context context, String str, int i, int i2) {
        super(context);
        this.mainService2 = mainService;
        this.text2 = str;
        this.intValue10 = i;
        this.intValue11 = i2;
    }

    @Override
    protected boolean isF() {
        return true;
    }

    @Override
    protected int getDefX() {
        return this.intValue10;
    }

    @Override
    protected int getDefY() {
        return this.intValue11;
    }

    @Override
    protected String getPrefName() {
        return this.text2;
    }
}
