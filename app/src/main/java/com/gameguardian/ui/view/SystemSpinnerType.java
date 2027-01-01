package com.gameguardian.ui.view;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.gameguardian.core.KeyboardHelper;
import com.gameguardian.core.NumberNameHelper;
import com.gameguardian.core.NumberNameHelper2;
import com.gameguardian.service.MainService;
import com.gameguardian.ui.adapter.IconArrayAdapter;
import com.gameguardian.util.Tools;


public class SystemSpinnerType extends SystemSpinner {

    private NumberNameHelper2[] displayedTypes;

    public SystemSpinnerType(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected void showChoiceDialog() {
        displayedTypes = NumberNameHelper.getValueAt(options, null);
        int checkedItem = 0;
        for (int index = 0; index < displayedTypes.length; index++) {
            if (displayedTypes[index].intValue == getSelected()) {
                checkedItem = index;
                break;
            }
        }
        TypeChoiceAdapter_2 adapter = new TypeChoiceAdapter_2(MainService.context, displayedTypes);
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext4(getContext()))
                .setSingleChoiceItems(adapter, checkedItem, this));
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        setSelected(displayedTypes[which].intValue);
        Tools.handleClass(dialog);
    }

    @Override
    public void setSelected(int key) {
        super.setSelected(key);
        setTextColor(NumberNameHelper.getTypeByte(key));
    }

    /** Displays compact, color-coded option labels in the type chooser. */
    static final class TypeChoiceAdapter_2 extends IconArrayAdapter<NumberNameHelper2> {

        TypeChoiceAdapter_2(Context context, NumberNameHelper2[] types) {
            super(context, R.layout.select_dialog_singlechoice, R.id.text1, types);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = super.getView(position, convertView, parent);
            TextView textView = view.findViewById(R.id.text1);
            if (textView == null)
                return view;
            Tools.handleTextAppearance(textView, com.gameguardian.R.style.SmallText);
            NumberNameHelper2 type = getItem(position);
            if (position > 0 && type != null)
                textView.setTextColor(NumberNameHelper.getTypeByte(type.intValue));
            return view;
        }
    }

}
