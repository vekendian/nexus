package org.vekendian.nexus.ui.adapter;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import java.util.Collection;
import java.util.List;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


/**
 * {@link android.widget.ArrayAdapter} that survives item-view inflation failures and shows the icon of
 * {@link ToolsClickListener} items next to their text.
 */
public class IconArrayAdapter<T> extends android.widget.ArrayAdapter<T> {

    private TabIndicatorHoloInflater inflater;

    public IconArrayAdapter(Context context, int resource) {
        super(context, resource);
    }

    public IconArrayAdapter(Context context, int resource, int textViewResourceId, Object[] objects) {
        super(context, resource, textViewResourceId, (T[]) objects);
    }

    public IconArrayAdapter(Context context, List<T> objects) {
        super(context, R.layout.select_dialog_item, R.id.text1, objects);
    }

    public IconArrayAdapter(Context context, T[] objects) {
        super(context, R.layout.select_dialog_item, R.id.text1, objects);
    }

    @Override
    public void addAll(Collection collection) {
        super.addAll(collection);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView textView = null;
        Object item = null;
        try {
            convertView = super.getView(position, convertView, parent);
        } catch (Throwable e) {
            WriteHelper.getL("Failed get view for ArrayAdapter", e);
            if (convertView == null) {
                if (this.inflater == null) {
                    this.inflater = TabIndicatorHoloInflater.getFrom();
                }
                convertView = this.inflater.inflate(org.vekendian.nexus.R.layout.select_dialog_item, parent, false);
            }
            textView = (TextView) convertView;
            item = getItem(position);
            textView.setText(item instanceof CharSequence ? (CharSequence) item : item.toString());
        }
        if (item == null && convertView instanceof TextView) {
            item = getItem(position);
            textView = (TextView) convertView;
        }
        if (!(item instanceof ToolsClickListener) || textView == null) {
            org.vekendian.nexus.modules.NexusHost.tintRowTexts(convertView);
            return convertView;
        }
        Drawable icon = ((ToolsClickListener) item).getDrawable2();
        if (icon != null) {
            Tools.handleTextView(textView, icon, Config.getIconSizeDp());
        }
        org.vekendian.nexus.modules.NexusHost.tintRowTexts(convertView);
        return convertView;
    }
}
