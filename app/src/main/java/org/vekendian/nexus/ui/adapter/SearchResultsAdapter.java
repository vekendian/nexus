package org.vekendian.nexus.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;

import org.vekendian.nexus.R;

import java.util.ArrayList;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.AddrItemClickListener;
import org.vekendian.nexus.core.AddrItemInfoHelper;
import org.vekendian.nexus.core.AddrItemRegionHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.service.MainServiceHelper2;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;


/** Adapter of the search results list: renders each found address in the selected search-results format. */
public class SearchResultsAdapter extends SectionedBaseAdapter implements AddrItemClickListener {

    public static volatile int resultsFormat;

    private SearchResultList searchResults;

    private final MainServiceHelper2 offsetInfo = new MainServiceHelper2();

    private NumberNameHelper reusableItem = new NumberNameHelper();

    public SearchResultsAdapter(SearchResultList searchResults) {
        this.searchResults = searchResults;
        resultsFormat = Tools.getSharedPreferences2().getInt("search-results-format", 0);
    }

    private View inflateServiceAddressItem(ViewGroup parent) {
        View itemView = TabIndicatorHoloInflater.getInflate2(R.layout.service_address_item, parent, false);
        new AddrItemInfoHelper(itemView, this);
        return itemView;
    }

    public static void setResultsFormat(int format) {
        resultsFormat = format;
        new ToolsHelper7().getPutInt("search-results-format", format, 0).commit();
    }

    @Override
    public int getCount() {
        return this.searchResults.size();
    }

    @Override
    public Object getItem(int position) {
        try {
            return this.searchResults.get(position, null);
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getS("Failed get item in memory list", e);
            return null;
        }
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null || convertView.getTag() == null) {
            convertView = inflateServiceAddressItem(parent);
        }
        boolean horizontal = (Config.smallListItems & (1 << Tools.getD1())) != 0;
        AddrItemInfoHelper holder = (AddrItemInfoHelper) convertView.getTag();
        if (holder.isConfiguration()) {
            convertView = inflateServiceAddressItem(parent);
            holder = (AddrItemInfoHelper) convertView.getTag();
        }
        holder.intValue2 = position;
        holder.imageView2.setTag(Integer.valueOf(position));
        holder.textView3.setTag(Integer.valueOf(position));
        SearchResultList results = this.searchResults;
        NumberNameHelper item = null;
        boolean checked = false;
        if (results.size() > position) {
            try {
                NumberNameHelper loadedItem = results.get(position, this.reusableItem);
                checked = results.isSelected(position);
                item = loadedItem;
            } catch (IndexOutOfBoundsException ignored) {
                // The results list shrank while drawing; show a placeholder row.
            }
        }
        holder.linearLayout.setOrientation(horizontal ? 0 : 1);
        SavedListAdapter.sizeIcon(holder.imageView2, horizontal);
        holder.checkBox2.setChecked(checked);
        holder.checkBox2.getLayoutParams().height = horizontal ? -2 : Tools.getH();
        holder.handleBackgroundColor(checked, -2);
        if (item == null) {
            holder.textView6.setText("null");
            holder.textView2.setText("null");
            holder.textView3.setText("null");
            holder.textView14.setText("null");
            MemoryEditorAdapter.bindValueFormats(holder, 0, 0, 0, false, 0);
            org.vekendian.nexus.modules.NexusHost.tintRowTexts(convertView);
            return convertView;
        }
        int color = item.getM2();
        holder.textView2.setTextColor(color);
        holder.textView3.setTextColor(color);
        String valueText = item.getH();
        MainServiceHelper2 offsetInfo = this.offsetInfo;
        MainService.instance.mainServiceHelper.handleNumberOfTrailing(item.longValue, item.intValue, offsetInfo);
        if (offsetInfo.flag2) {
            valueText = valueText + " (" + NumberNameHelper.getI(item.longValue, offsetInfo.longValue, item.intValue) + ')';
        }
        holder.textView6.setText(item.getF());
        holder.textView2.setText(valueText);
        holder.textView3.setText(item.getCharSequence4());
        holder.textView14.setText(RegionList.getCharSequence(item.longValue));
        MemoryEditorAdapter.bindValueFormats(holder, item.longValue, item.longValue2, resultsFormat, true, item.getD());
        org.vekendian.nexus.modules.NexusHost.tintRowTexts(convertView);
        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        AddrItemRegionHelper holder = (AddrItemRegionHelper) buttonView.getTag();
        if (holder == null) {
            return;
        }
        try {
            this.searchResults.setSelected(holder.intValue2, isChecked);
            MainService.instance.runP1();
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getL("ArrayAdapter onCheckedChanged failed", e);
        }
        holder.handleBackgroundColor(isChecked, -2);
    }

    @Override
    public void onClick(View v) {
        Integer position = (Integer) v.getTag();
        if (position == null) {
            return;
        }
        try {
            NumberNameHelper item = this.searchResults.get(position.intValue(), this.reusableItem);
            ArrayList items = new ArrayList();
            items.add(item);
            MainService.instance.exitHelper.handleList(items);
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getL("ArrayAdapter onClick Failed", e);
        }
        MainService.instance.handleVisibility(false);
    }
}
