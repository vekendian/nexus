package com.gameguardian.widget;

import android.content.Context;
import android.util.AttributeSet;

import com.gameguardian.util.Tools;



/** Crash-safe TextView styled as a clickable button (selectable background applied on creation). */
public class TextButtonView extends TextView {
    public TextButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Tools.handleBackground(this);
    }
}
