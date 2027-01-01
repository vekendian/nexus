package com.gameguardian.ui.listener;

import android.view.View;

import com.gameguardian.R;

import com.gameguardian.util.ToolsClickListener;


public class CopyMemoryClickListener extends ToolsClickListener {
    public CopyMemoryClickListener() {
        super(R.string.copy_memory, R.drawable.ic_content_duplicate_white_24dp);
    }

    @Override
    public void onClick(View v) {
        new CopyMemoryMemoryCopyClickListener(null).onClick(v);
    }
}
