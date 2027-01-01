package org.vekendian.nexus.ui.edit;

/** Listener for EditTextSpeeds: selection changes and text changes. */
public interface EditTextCallback {
    void handleEditText(EditText editText, int selStart, int selEnd);

    void handleEditText2(EditText editText, CharSequence text, int start, int lengthBefore, int lengthAfter);
}
