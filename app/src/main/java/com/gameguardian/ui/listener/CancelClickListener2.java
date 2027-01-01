package com.gameguardian.ui.listener;

import android.content.DialogInterface;
import android.util.SparseIntArray;

import com.gameguardian.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.gameguardian.core.DHelper;
import com.gameguardian.core.KeyboardHelper;
import com.gameguardian.core.NumberNameHelper;
import com.gameguardian.core.NumberNameHelper2;
import com.gameguardian.service.MainService;
import com.gameguardian.ui.adapter.IconArrayAdapter;
import com.gameguardian.ui.base.DeclaredFieldHelper;
import com.gameguardian.util.Tools;


/**
 * Value type chooser: lists the candidate types (skipped when there is only one), validates the value text for
 * the chosen type and passes the type to the callback as the {@code which} argument.
 */
public class CancelClickListener2 implements DialogInterface.OnClickListener {

    final NumberNameHelper2[] numberNameHelper2Array;

    private final String valueText;

    private final DialogInterface.OnClickListener onTypeChosen;

    public CancelClickListener2(DeclaredFieldHelper types, SparseIntArray typeCounts, String valueText, String title, DialogInterface.OnClickListener onTypeChosen) {
        NumberNameHelper2[] choices = NumberNameHelper.getValueAt(types, typeCounts);
        this.numberNameHelper2Array = choices;
        this.valueText = valueText;
        this.onTypeChosen = onTypeChosen;
        if (types.size() == 1) {
            onClick(null, 0);
            return;
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3())
                .setCustomTitle(Tools.getView3(title))
                .setAdapter(new CancelClickSmallTextAdapter_2(this, MainService.context, choices), this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null));
    }

    public CancelClickListener2(DeclaredFieldHelper types, String valueText, String title, DialogInterface.OnClickListener onTypeChosen) {
        this(types, null, valueText, title, onTypeChosen);
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        try {
            int type = numberNameHelper2Array[which].intValue;
            if (!"0".equals(valueText)) {
                // Throws NumberFormatException when the value does not fit the chosen type.
                NumberNameHelper.getNumberName2(0L, valueText, type);
            }
            if (dialog != null) {
                Tools.handleClass(dialog);
            }
            onTypeChosen.onClick(dialog, type);
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, null);
        }
    }

    /** List adapter of the value type chooser: small text, each type drawn in its type colour. */
    static class CancelClickSmallTextAdapter_2 extends IconArrayAdapter {

        final CancelClickListener2 u2Var2;

        CancelClickSmallTextAdapter_2(CancelClickListener2 typeDialog, Context context, NumberNameHelper2[] choices) {
            super(context, choices);
            this.u2Var2 = typeDialog;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = super.getView(position, convertView, parent);
            TextView textView = (TextView) view.findViewById(android.R.id.text1);
            if (textView == null) {
                return view;
            }
            Tools.handleTextAppearance(textView, R.style.SmallText);
            NumberNameHelper2[] choices = this.u2Var2.numberNameHelper2Array;
            if (position >= 0 && position < choices.length) {
                NumberNameHelper2 choice = choices[position];
                if (choice != null) {
                    textView.setTextColor(NumberNameHelper.getTypeByte(choice.intValue));
                }
            }
            return view;
        }
    }

}
