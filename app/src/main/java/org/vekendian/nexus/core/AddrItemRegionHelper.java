package org.vekendian.nexus.core;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.service.MainService;


public abstract class AddrItemRegionHelper {

    public final CheckBox checkBox2;

    public final TextView textView6;

    public final TextView textView7;

    public final TextView textView8;

    public final TextView textView9;

    public final TextView textView10;

    public final TextView textView11;
    public final TextView textView12;
    public final TextView textView13;
    public final TextView textView14;
    final View view2;
    final int intValue;
    public int intValue2;

    public AddrItemRegionHelper(View view, AddrItemCheckedChangeListener listener) {
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.ch);
        this.checkBox2 = checkBox;
        this.textView6 = (TextView) view.findViewById(R.id.address);
        this.textView7 = (TextView) view.findViewById(R.id.value_hex);
        this.textView8 = (TextView) view.findViewById(R.id.value_rhex);
        this.textView9 = (TextView) view.findViewById(R.id.value_string);
        this.textView10 = (TextView) view.findViewById(R.id.value_java);
        this.textView11 = (TextView) view.findViewById(R.id.value_arm);
        this.textView12 = (TextView) view.findViewById(R.id.value_thumb);
        this.textView13 = (TextView) view.findViewById(R.id.value_arm8);
        this.textView14 = (TextView) view.findViewById(R.id.addr_item_region);
        this.view2 = view;
        this.intValue = MainService.context.getResources().getConfiguration().orientation;
        view.setTag(this);
        checkBox.setOnCheckedChangeListener(listener);
        checkBox.setOnLongClickListener(listener);
        checkBox.setTag(this);
    }

    /** Checked rows get the selection tint, the row at {@code highlightPosition} the highlight tint. */
    public void handleBackgroundColor(boolean checked, int highlightPosition) {
        int color;
        if (checked) {
            color = org.vekendian.nexus.modules.NexusHost.rowSelectedColor(MainService.context);
        } else {
            color = this.intValue2 == highlightPosition
                    ? org.vekendian.nexus.modules.NexusHost.rowHighlightColor(MainService.context) : 0;
        }
        this.view2.setBackgroundColor(color);
        org.vekendian.nexus.modules.NexusHost.tintRowTexts(this.view2);
    }

    /** True when the screen orientation changed since this row was inflated. */
    public boolean isConfiguration() {
        return this.intValue != MainService.context.getResources().getConfiguration().orientation;
    }
}
