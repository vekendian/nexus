package org.vekendian.nexus.ui.edit;

import android.view.View;
import android.widget.AdapterView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.util.ToolsClickListener;


/**
 * "Edit selected" toolbar action and item-click handler of the result/saved/memory lists; each click starts a
 * fresh EditorListenerTypeChangeClickListener session that shows the value edit dialog.
 */
public class EditorListener extends ToolsClickListener implements AdapterView.OnItemClickListener {

    /** True for the memory editor list: "Goto" from the edit dialog then jumps relative to the item address. */
    final boolean flag;

    public EditorListener() {
        this(false);
    }

    public EditorListener(boolean inMemoryEditor) {
        super(R.string.edit_selected, R.drawable.ic_tooltip_edit_white_24dp);
        flag = inMemoryEditor;
    }

    @Override
    public void onClick(View v) {
        new EditorListenerTypeChangeClickListener(this, null).onClick(v);
    }

    @Override
    public void onItemClick(AdapterView parent, View view, int position, long id) {
        new EditorListenerTypeChangeClickListener(this, null).onItemClick(parent, view, position, id);
    }
}
