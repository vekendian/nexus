package org.vekendian.nexus.widget;

import android.content.Context;
import android.util.AttributeSet;

import org.vekendian.nexus.util.Tools;



/** Crash-safe TextView styled as a clickable button (selectable background applied on creation). */
public class TextButtonView extends TextView {
    public TextButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Tools.handleBackground(this);
    }
}
