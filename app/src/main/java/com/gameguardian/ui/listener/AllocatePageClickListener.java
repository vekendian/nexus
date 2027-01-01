package com.gameguardian.ui.listener;

import android.view.View;

import com.gameguardian.R;

import com.gameguardian.util.ToolsClickListener;


/** Toolbar tool "Allocate page": opens the dialog that allocates a new memory page in the target process. */
public class AllocatePageClickListener extends ToolsClickListener {
    public AllocatePageClickListener() {
        super(R.string.allocate_page, R.drawable.ic_code_braces_white_24dp);
    }

    public static void handleH(String address) {
        new AllocatePageClickListener2(null).showAlloc(address);
    }

    @Override
    public void onClick(View v) {
        new AllocatePageClickListener2(null).onClick(v);
    }
}
