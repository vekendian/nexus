package org.vekendian.nexus.widget;

import android.content.Context;
import android.util.AttributeSet;

import org.vekendian.nexus.util.Tools;



/** Crash-safe ImageView styled as a clickable button (selectable background applied on creation). */
public class ImageButtonView extends ImageView {
    public ImageButtonView(Context context) {
        super(context);
        Tools.handleBackground(this);
    }

    public ImageButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Tools.handleBackground(this);
    }
}
