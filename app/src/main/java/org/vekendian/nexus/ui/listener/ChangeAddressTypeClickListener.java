package org.vekendian.nexus.ui.listener;

import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.util.ToolsClickListener;


public class ChangeAddressTypeClickListener extends ToolsClickListener {
    public ChangeAddressTypeClickListener() {
        super(R.string.change_address_type, R.drawable.ic_cursor_mover_white_24dp);
    }

    public static void handleOnClick(String baseAddress) {
        new ChangeAddressServiceAddressTextWatcher(baseAddress).onClick(null);
    }

    @Override
    public void onClick(View v) {
        new ChangeAddressServiceAddressTextWatcher(null).onClick(v);
    }
}
