package org.vekendian.nexus.ui.edit;

import android.content.Context;
import android.util.AttributeSet;

/** Value input that always wraps over multiple lines (horizontal scrolling and line limits are ignored). */
public class EditTextMulti extends EditText {

    public EditTextMulti(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setInputType(getInputType() | 262144);
        setHorizontallyScrolling(false);
        setMaxLines(Integer.MAX_VALUE);
    }

    @Override
    public void setHorizontallyScrolling(boolean whether) {
        super.setHorizontallyScrolling(false);
    }

    @Override
    public void setMaxLines(int maxLines) {
        super.setMaxLines(Integer.MAX_VALUE);
    }
}
