package org.vekendian.nexus.ui.listener;

import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.util.ToolsClickListener;


/** Tool "Execute script": opens the script launch dialog; the static flags keep its debug options between openings. */
public class ExecuteScriptClickListener extends ToolsClickListener {

    static boolean flag4 = false;

    static boolean flag5 = true;
    static boolean flag6 = true;
    static boolean flag7 = true;

    public ExecuteScriptClickListener() {
        super(R.string.execute_script, R.drawable.ic_play_white_24dp);
    }

    @Override
    public void onClick(View v) {
        new ExecuteScriptClickListener2(this, null).onClick(v);
    }
}
