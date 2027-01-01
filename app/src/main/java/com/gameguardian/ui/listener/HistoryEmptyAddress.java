package com.gameguardian.ui.listener;

import com.gameguardian.R;

import com.gameguardian.core.NumberNameHelper;
import com.gameguardian.util.Tools;


/** One jump history entry: address, label, package of the process it belongs to and the list scroll offset. */
public class HistoryEmptyAddress {

    long longValue;

    private final CharSequence label;

    String text;

    int intValue;

    public HistoryEmptyAddress(long address, CharSequence label, String packageName, int scrollTop) {
        this.longValue = address;
        this.label = label;
        this.text = packageName;
        this.intValue = scrollTop;
    }

    /** Coloured "address: label" text for the history list. */
    public CharSequence getAddress() {
        return Tools.getConcat(Tools.applySpan(NumberNameHelper.getG(longValue, 0), Tools.getD0(R.color.address)), Tools.applySpan(": " + label, -1));
    }
}
