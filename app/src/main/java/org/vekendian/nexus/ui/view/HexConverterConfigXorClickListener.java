package org.vekendian.nexus.ui.view;

import android.content.DialogInterface;
import android.text.Editable;

import org.vekendian.nexus.R;

import java.util.ArrayList;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.ConfigOption;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.ui.edit.EditText;


/** Handles a pick in the converter dialog: replaces the text range, or (null entry) edits the XOR key first. */
class HexConverterConfigXorClickListener implements DialogInterface.OnClickListener {

    final ArrayList arrayList2;

    final long longValue;

    final EditText editText2;

    final int intValue;

    final int intValue2;

    final Editable editable2;

    final HexConverter hexConverter2;

    HexConverterConfigXorClickListener(HexConverter hexConverter, ArrayList values, long value, EditText editText, int replaceStart, int replaceEnd, Editable editable) {
        this.hexConverter2 = hexConverter;
        this.arrayList2 = values;
        this.longValue = value;
        this.editText2 = editText;
        this.intValue = replaceStart;
        this.intValue2 = replaceEnd;
        this.editable2 = editable;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which >= 0) {
            try {
                if (which < this.arrayList2.size())
                    applyChoice((String) this.arrayList2.get(which));
            } catch (Throwable e) {
                WriteHelper.getG("HexConverter failed with " + which, e);
                return;
            }
        }
        this.editText2.requestFocus();
    }

    private void applyChoice(String replacement) {
        if (replacement == null) {
            ConfigOption xorKeyListener = Config.getOption(R.id.config_xor_key);
            xorKeyListener.setChangeListener(new HexConverterConfig(this, xorKeyListener));
            xorKeyListener.showDialog();
            return;
        }
        try {
            this.editText2.setSelection(this.intValue, this.intValue2);
            this.editable2.replace(this.intValue, this.intValue2, replacement);
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getS("Failed replace text", e);
            this.editText2.setText(replacement);
        }
    }
}
