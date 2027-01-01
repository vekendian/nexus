package org.vekendian.nexus.core;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;


public class AddrItemInfoHelper extends AddrItemRegionHelper {
    public final TextView textView2;
    public final LinearLayout linearLayout;
    public final TextView textView3;
    public final ImageView imageView2;

    public AddrItemInfoHelper(View view, AddrItemClickListener listener) {
        super(view, listener);
        this.textView2 = (TextView) view.findViewById(R.id.addr_item_value);
        this.linearLayout = (LinearLayout) view.findViewById(R.id.addr_item_info);
        this.textView3 = (TextView) view.findViewById(R.id.addr_item_type);
        ImageView removeButton = Config.fitIcon((ImageView) view.findViewById(R.id.addr_item_remove));
        this.imageView2 = removeButton;
        removeButton.setOnClickListener(listener);
        removeButton.setOnLongClickListener(listener);
    }
}
