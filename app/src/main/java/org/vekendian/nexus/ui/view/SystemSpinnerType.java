package org.vekendian.nexus.ui.view;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper2;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.IconArrayAdapter;
import org.vekendian.nexus.util.Tools;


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
            Tools.handleTextAppearance(textView, org.vekendian.nexus.R.style.SmallText);
            NumberNameHelper2 type = getItem(position);
            if (position > 0 && type != null)
                textView.setTextColor(NumberNameHelper.getTypeByte(type.intValue));
            return view;
        }
    }

}
