package org.vekendian.nexus.ui.base;

import android.content.Context;
import android.view.View;

public abstract class ViewG extends View {

    protected ViewG(Context context) {
        super(context);
    }

    public static final int[] INT_ARRAY = View.FOCUSED_STATE_SET;

    public static final int[] INT_ARRAY2 = View.SELECTED_STATE_SET;

    public static final int[] INT_ARRAY3 = View.PRESSED_STATE_SET;
}
