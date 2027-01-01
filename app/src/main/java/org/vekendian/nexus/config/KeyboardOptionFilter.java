package org.vekendian.nexus.config;

import android.content.DialogInterface;

import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.view.InternalKeyboard;



/** Keyboard option filter: falls back to the external keyboard when the internal one cannot be inflated. */
class KeyboardOptionFilter implements ConfigOptionWhichFilter {

    final SettingsListAdapter configListAdapter2;

    KeyboardOptionFilter(SettingsListAdapter configListAdapter) {
        this.configListAdapter2 = configListAdapter;
    }

    @Override
    public int filterWhich(DialogInterface dialogInterface, int which) {
        if (which != 1 || InternalKeyboard.inflateKeyboard()) {
            return which;
        }
        MainService.runBadFirmware();
        return 0;
    }
}
