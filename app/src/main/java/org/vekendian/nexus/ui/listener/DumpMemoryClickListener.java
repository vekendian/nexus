package org.vekendian.nexus.ui.listener;

import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.util.ToolsClickListener;


public class DumpMemoryClickListener extends ToolsClickListener {
    public DumpMemoryClickListener() {
        super(R.string.dump_memory, R.drawable.ic_folder_download_white_24dp);
    }

    @Override
    public void onClick(View v) {
        new DumpMemoryClickListener2(null).onClick(v);
    }
}
