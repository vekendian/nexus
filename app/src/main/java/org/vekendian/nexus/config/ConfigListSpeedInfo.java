package org.vekendian.nexus.config;

import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.edit.EditTextCallback;
import org.vekendian.nexus.ui.edit.EditTextSpeeds;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper4;
import org.vekendian.nexus.util.ToolsHelper5;


class ConfigListSpeedInfo implements EditTextCallback {

    final EditTextSpeeds editTextSpeeds2;

    final TextView textView2;

    final SettingsListAdapter configListAdapter2;

    ConfigListSpeedInfo(SettingsListAdapter configListAdapter, EditTextSpeeds editTextSpeeds, TextView textView) {
        this.configListAdapter2 = configListAdapter;
        this.editTextSpeeds2 = editTextSpeeds;
        this.textView2 = textView;
    }

    @Override
    public void handleEditText(EditText editText, int i, int i2) {
        runSpeedInfo();
    }

    @Override
    public void handleEditText2(EditText editText, CharSequence charSequence, int i, int i2, int i3) {
        runSpeedInfo();
    }

    public void runSpeedInfo() {
        String text;
        EditTextSpeeds editTextSpeeds = this.editTextSpeeds2;
        if (editTextSpeeds == null || this.textView2 == null) {
            text = "?";
        } else {
            try {
                String speeds = editTextSpeeds.getText().toString().trim();
                int cursor = this.editTextSpeeds2.getSelectionStart();
                if (cursor < 0) {
                    cursor = 0;
                }
                if (cursor >= speeds.length()) {
                    cursor = speeds.length() - 1;
                }
                int start = -1;
                int prevSeparator = cursor <= 0 ? -1 : speeds.lastIndexOf(59, cursor - 1);
                if (prevSeparator >= 0) {
                    start = prevSeparator;
                }
                int end = speeds.indexOf(59, cursor);
                if (end < 0) {
                    end = speeds.length();
                }
                double speed = Tools.getLongBitsTo(speeds.substring(start + 1, end));
                if (speed > 0.0d) {
                    ToolsHelper5 speedInfo = ToolsHelper4.getCeil(speed);
                    text = Tools.getConfigNumberLocale(DHelper.getF(R.string.speed_info), Tools.getInsert2(speedInfo.intValue2), Tools.getInsert2(speedInfo.intValue));
                } else {
                    text = "??";
                }
            } catch (NumberFormatException unused) {
                text = "???";
            }
        }
        this.textView2.setText(text);
    }
}
