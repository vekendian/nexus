package com.gameguardian.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.gameguardian.R;

import com.gameguardian.config.Config;
import com.gameguardian.core.AddrItemClickListener;
import com.gameguardian.core.AddrItemInfoHelper;


/** View holder of a saved-list row: the address item views plus the freeze toggle and the item name. */
class SavedItemViewHolder extends AddrItemInfoHelper {
    final ImageView imageView3;
    final TextView nameView;

    SavedItemViewHolder(View view, AddrItemClickListener itemClickListener) {
        super(view, itemClickListener);
        ImageView freezeView = Config.fitIcon((ImageView) view.findViewById(R.id.freeze));
        this.imageView3 = freezeView;
        freezeView.setOnClickListener(itemClickListener);
        freezeView.setOnLongClickListener(itemClickListener);
        this.nameView = (TextView) view.findViewById(R.id.name);
    }
}
