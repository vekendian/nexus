package org.vekendian.nexus.ui.adapter;

import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;

import org.vekendian.nexus.util.Tools;



/** Adapter base that forwards long clicks on item child views to the parent list's item long-click listener. */
public abstract class LongClickForwardingAdapter extends BaseAdapter implements View.OnLongClickListener {
    @Override
    public boolean onLongClick(View v) {
        if (v == null) {
            return false;
        }
        AdapterView<?> parent = Tools.getParent4(v);
        if (parent == null) {
            return false;
        }
        int position = parent.getPositionForView(v);
        if (position == AdapterView.INVALID_POSITION) {
            return false;
        }
        AdapterView.OnItemLongClickListener onItemLongClickListener = parent.getOnItemLongClickListener();
        if (onItemLongClickListener != null) {
            onItemLongClickListener.onItemLongClick(parent, v, position, getItemId(position));
        }
        return true;
    }
}
