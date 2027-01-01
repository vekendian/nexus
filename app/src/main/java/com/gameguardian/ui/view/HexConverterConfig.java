package com.gameguardian.ui.view;

import com.gameguardian.config.Config;
import com.gameguardian.config.ConfigOption;
import com.gameguardian.config.ConfigOptionChangeListener;
import com.gameguardian.core.WriteHelper;
import com.gameguardian.util.Tools;



/** Called when the XOR key was edited from the converter: replaces the value with value XOR new key. */
class HexConverterConfig implements ConfigOptionChangeListener {

    final ConfigOption config$p2;

    final HexConverterConfigXorClickListener hexConverter$a3;

    HexConverterConfig(HexConverterConfigXorClickListener resultListener, ConfigOption xorKeyListener) {
        this.hexConverter$a3 = resultListener;
        this.config$p2 = xorKeyListener;
    }

    @Override
    public void onOptionChanged(int newValue) {
        this.config$p2.setChangeListener(null);
        HexConverterConfigXorClickListener resultListener = this.hexConverter$a3;
        String xorText = Tools.getConfigNumberLocale("%,d", Long.valueOf(resultListener.longValue ^ Config.xorKey));
        try {
            resultListener.editText2.setSelection(resultListener.intValue, resultListener.intValue2);
            resultListener.editable2.replace(resultListener.intValue, resultListener.intValue2, xorText);
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getS("Failed replace text", e);
            resultListener.editText2.setText(xorText);
        }
        resultListener.editText2.requestFocus();
    }
}
