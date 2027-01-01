package org.vekendian.nexus.ui.edit;

import android.content.Context;
import android.util.AttributeSet;

/** Multi-line input (speed-hack speeds list) that reports selection and text changes to a listener. */
public class EditTextSpeeds extends EditTextMulti {

    private EditTextCallback changeListener;

    public EditTextSpeeds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        changeListener = null;
    }

    @Override
    protected void onSelectionChanged(int selStart, int selEnd) {
        super.onSelectionChanged(selStart, selEnd);
        EditTextCallback listener = changeListener;
        if (listener != null)
            listener.handleEditText(this, selStart, selEnd);
    }

    @Override
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        EditTextCallback listener = changeListener;
        if (listener != null)
            listener.handleEditText2(this, text, start, lengthBefore, lengthAfter);
    }

    public void setOnChangedListener(EditTextCallback listener) {
        changeListener = listener;
    }
}
