package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;

import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.widget.Button;



/** Button that displays a dialog for selecting a value by key. */
public class SystemSpinner extends Button implements View.OnClickListener, DialogInterface.OnClickListener {

    private int selectedValue;

    private DialogInterface.OnClickListener selectionListener;

    protected DeclaredFieldHelper options;

    public SystemSpinner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected void showChoiceDialog() {
        int checkedPosition = optionIndex(options.indexOfKey(selectedValue));
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(getContext())
                .setSingleChoiceItems(optionLabels(), checkedPosition, this));
    }

    protected final int optionIndex(int dialogPosition) {
        return options.size() - 1 - dialogPosition;
    }

    protected final CharSequence[] optionLabels() {
        CharSequence[] labels = new CharSequence[options.size()];
        for (int position = 0; position < labels.length; position++)
            labels[position] = (CharSequence) options.valueAt(optionIndex(position));
        return labels;
    }

    public int getSelected() { return selectedValue; }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        setSelected(options.keyAt(optionIndex(which)));
        Tools.handleClass(dialog);
    }

    @Override
    public void onClick(View view) {
        if (options != null && options.size() > 0)
            showChoiceDialog();
    }

    public void setData(DeclaredFieldHelper items) {
        if (items == null)
            return;
        options = items;
        if (items.size() == 0)
            return;
        selectedValue = items.keyAt(optionIndex(0));
        setOnClickListener(this);
    }

    public void setOnItemSelectedListener(DialogInterface.OnClickListener listener) {
        selectionListener = listener;
    }

    public void setSelected(int key) {
        if (options == null)
            return;
        CharSequence label = (CharSequence) options.get(key);
        if (label == null) {
            if (options.size() == 1) {
                label = (CharSequence) options.valueAt(0);
                key = options.keyAt(0);
            } else {
                label = "???";
            }
        }
        applySelection(key, label);
    }

    protected final void applySelection(int value, CharSequence label) {
        setText(label);
        selectedValue = value;
        if (selectionListener != null)
            selectionListener.onClick(null, value);
    }
}
