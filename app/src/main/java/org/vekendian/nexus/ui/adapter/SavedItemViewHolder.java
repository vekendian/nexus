package org.vekendian.nexus.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.AddrItemClickListener;
import org.vekendian.nexus.core.AddrItemInfoHelper;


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
