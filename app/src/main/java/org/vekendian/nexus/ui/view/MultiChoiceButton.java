package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper16;


public class MultiChoiceButton extends SystemSpinner implements DialogInterface.OnMultiChoiceClickListener {

    private int checkedPositions;

    public MultiChoiceButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected void showChoiceDialog() {
        CharSequence[] labels = optionLabels();
        boolean[] checkedItems = new boolean[labels.length];
        checkedPositions = 0;
        for (int position = 0; position < labels.length; position++) {
            int key = options.keyAt(optionIndex(position));
            boolean checked = (getSelected() & key) != 0;
            checkedItems[position] = checked;
            onClick(null, position, checked);
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext4(getContext()))
                .setMultiChoiceItems(labels, checkedItems, this)
                .setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null)
                .setNeutralButton(DHelper.getF(R.string.reset_button), this)
                .setPositiveButton(DHelper.getF(R.string.ok), this));
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        int selectedKeys = 0;
        if (which == DialogInterface.BUTTON_POSITIVE) {
            for (int position = 0; position < options.size(); position++) {
                if ((checkedPositions & (1 << position)) != 0)
                    selectedKeys |= options.keyAt(optionIndex(position));
            }
        }
        setSelected(selectedKeys);
        Tools.handleClass(dialog);
    }

    @Override
    public void onClick(DialogInterface dialog, int which, boolean isChecked) {
        int positionMask = 1 << which;
        checkedPositions = isChecked ? checkedPositions | positionMask : checkedPositions & ~positionMask;
    }

    @Override
    public void setSelected(int keys) {
        if (options == null)
            return;
        ToolsHelper16 text = new ToolsHelper16();
        for (int position = 0; position < options.size(); position++) {
            int index = optionIndex(position);
            if ((options.keyAt(index) & keys) == 0)
                continue;
            if (text.getC() != 0)
                text.getToolsHelper16(",");
            CharSequence label = (CharSequence) options.valueAt(index);
            text.getToolsHelper16(label.subSequence(0, label.toString().indexOf(':')));
        }
        applySelection(keys, text.getToArray());
    }
}
