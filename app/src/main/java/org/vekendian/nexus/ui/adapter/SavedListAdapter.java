package org.vekendian.nexus.ui.adapter;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.AddrItemClickListener;
import org.vekendian.nexus.core.AddrItemRegionHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.ExitHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.GgNoopHelper6;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.service.MainServiceHelper2;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;


public class SavedListAdapter extends SectionedBaseAdapter implements ListAdapter, AddrItemClickListener {

    public static volatile int savedListFormat;

    private final MainServiceHelper2 mainServiceHelper23 = new MainServiceHelper2();

    private final CheckedLongSparseArray ggNoopHelper = new CheckedLongSparseArray();

    public SavedListAdapter() {
        savedListFormat = Tools.getSharedPreferences2().getInt("saved-list-format", 0);
    }

    private View inflateServiceSavedItem(ViewGroup parent) {
        View itemView = TabIndicatorHoloInflater.getInflate2(R.layout.service_saved_item, parent, false);
        new SavedItemViewHolder(itemView, this);
        return itemView;
    }

    static void setSavedListFormat(int format) {
        savedListFormat = format;
        new ToolsHelper7().getPutInt("saved-list-format", format, 0).commit();
        updateFormatLabel();
        MainService.instance.savedListAdapter5.notifyDataSetChanged();
    }

    public static void sizeIcon(ImageView imageView, boolean horizontal) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int sizeDp = horizontal ? 24 : 48;
        int iD = Config.getIconSizeDp();
        if (iD > sizeDp) {
            sizeDp = iD;
        }
        int sizePx = (int) Tools.getDisplayMetrics(sizeDp);
        layoutParams.height = sizePx;
        Config.fitIconInBoxWithSize(imageView, sizePx, sizePx, iD);
    }

    private void runQ() {
        this.ggNoopHelper.clear();
        MainService.instance.exitHelper.inOut2.runR();
    }

    public static void updateFormatLabel() {
        String padding;
        TextView textView = MainService.instance.textView10;
        if (textView != null) {
            if (savedListFormat == 0) {
                padding = "   ";
            } else {
                padding = Integer.bitCount(savedListFormat) == 1 ? "  " : "";
            }
            textView.setText(Tools.getConcat("F: ", MemoryEditorAdapter.formatSummary(savedListFormat), padding));
        }
    }

    public void putItem(NumberNameHelper4 item) {
        putItem(item, (byte) 0, true);
    }

    public void putItem(NumberNameHelper4 item, byte b2, boolean notify) {
        ExitHelper exitHelper = MainService.instance.exitHelper;
        if ((item.intValue & 1073741824) == 1073741824) {
            item = item.getNumberNameHelper();
        }
        if (item.flag) {
            item.intValue &= -1073741825;
            exitHelper.handleNumberNameHelper2(item);
        } else {
            int flags = item.intValue;
            if ((flags & 1073741824) == 1073741824) {
                item.intValue = flags & (-1073741825);
            }
        }
        NumberNameHelper4 previous = (NumberNameHelper4) this.ggNoopHelper.put(item.getI2(), item, b2);
        if (previous != null && previous.flag && !item.flag) {
            exitHelper.handleNumberNameHelper3(item);
        }
        if (notify) {
            notifyDataSetChanged();
        }
    }

    public void clearAll() {
        MainService.instance.exitHelper.runN();
        runQ();
        notifyDataSetChanged();
    }

    @Override
    public NumberNameHelper4 getItem(int position) {
        return (NumberNameHelper4) this.ggNoopHelper.valueAt(position);
    }

    public NumberNameHelper4 findByAddress(long address) {
        NumberNameHelper4 item = (NumberNameHelper4) this.ggNoopHelper.get(address);
        if (item == null) {
            return null;
        }
        return item;
    }

    public CheckedLongSparseArray getSavedItems() {
        return this.ggNoopHelper;
    }

    @Override
    public int getCount() {
        return this.ggNoopHelper.size();
    }

    @Override
    public long getItemId(int position) {
        NumberNameHelper4 item = (NumberNameHelper4) this.ggNoopHelper.valueAt(position);
        if (item == null) {
            return 0L;
        }
        return item.getI2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        NumberNameHelper4 item;
        if (convertView == null) {
            convertView = inflateServiceSavedItem(parent);
        }
        SavedItemViewHolder holder = (SavedItemViewHolder) convertView.getTag();
        if (holder.isConfiguration()) {
            convertView = inflateServiceSavedItem(parent);
            holder = (SavedItemViewHolder) convertView.getTag();
        }
        boolean checked = false;
        boolean horizontal = (Config.smallListItems & (1 << (Tools.getD1() + 2))) != 0;
        if (position >= this.ggNoopHelper.size()) {
            item = new NumberNameHelper4(0L, 0L, 4, "null for " + position);
        } else {
            item = (NumberNameHelper4) this.ggNoopHelper.valueAt(position);
            checked = this.ggNoopHelper.isCheckedAt(position);
        }
        holder.intValue2 = position;
        sizeIcon(holder.imageView3, horizontal);
        holder.nameView.getLayoutParams().width = horizontal ? -2 : -1;
        holder.linearLayout.setOrientation((!horizontal ? 1 : 0));
        sizeIcon(holder.imageView2, horizontal);
        holder.checkBox2.getLayoutParams().height = horizontal ? -2 : Tools.getH();
        holder.imageView3.setTag(item);
        if (holder.checkBox2.isChecked() != checked) {
            holder.checkBox2.setOnCheckedChangeListener(null);
            holder.checkBox2.setChecked(checked);
        }
        holder.checkBox2.setOnCheckedChangeListener(this);
        holder.textView3.setTag(item);
        holder.imageView2.setTag(item);
        holder.handleBackgroundColor(checked, -2);
        int color = item.getM2();
        holder.textView2.setTextColor(color);
        holder.textView3.setTextColor(color);
        String text = item.getJ2();
        MainServiceHelper2 offsetInfo = this.mainServiceHelper23;
        MainService.instance.mainServiceHelper.handleNumberOfTrailing(item.longValue, item.intValue, offsetInfo);
        if (offsetInfo.flag2) {
            text = text + " (" + NumberNameHelper.getI(item.longValue, offsetInfo.longValue, item.intValue) + ')';
        }
        holder.nameView.setText(item.getB0());
        holder.textView3.setText(item.getCharSequence4());
        holder.textView14.setText(RegionList.getCharSequence(item.longValue));
        holder.textView6.setText(item.getF() + ": ");
        holder.textView2.setText(text);
        holder.imageView3.setImageResource(item.getIcBetween24());
        MemoryEditorAdapter.bindValueFormats(holder, item.longValue, item.longValue2, savedListFormat, true, item.getD());
        return convertView;
    }

    public void applyValueUpdates(GgNoopHelper6 updates) {
        NumberNameHelper4 item;
        updates.runPosition();
        ListView listView = MainService.instance.listView3;
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        CheckedLongSparseArray savedItems = this.ggNoopHelper;
        boolean visibleChanged = false;
        while (updates.getInt() != 0) {try {

            try {                if (GgNoop.never) {
                        throw new IOException();
                    }

                long address = updates.getLong();
                long newValue = updates.getLong2();
                int index = savedItems.indexOfKey(address);
                if (index >= 0 && (item = (NumberNameHelper4) savedItems.valueAt(index)) != null && item.longValue2 != newValue) {
                    if (firstVisiblePosition <= index && index <= lastVisiblePosition) {
                        visibleChanged = true;
                    }
                    item.longValue2 = newValue;
                }
            } catch (IOException e) {
                WriteHelper.getL("???", e);
            };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        }
        if (visibleChanged) {
            notifyDataSetChanged();
        }
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    public void reloadValues() {
        ExitHelper exitHelper = MainService.instance.exitHelper;
        exitHelper.runB();
        CheckedLongSparseArray savedItems = this.ggNoopHelper;
        if (savedItems.size() == 0) {
            return;
        }
        try {
            ArrayList items = new ArrayList(savedItems.size());
            for (int i = 0; i < savedItems.size(); i++) {
                try {
                    NumberNameHelper4 item = (NumberNameHelper4) savedItems.valueAt(i);
                    if (item != null) {
                        items.add(item);
                    }
                } catch (IndexOutOfBoundsException e) {
                    WriteHelper.getS("list changed", e);
                }
            }
            if (items.size() == 0) {
                return;
            }
            int size = items.size();
            int[] types = new int[size];
            long[] addresses = new long[size];
            for (int i = 0; i < size; i++) {
                NumberNameHelper item = (NumberNameHelper) items.get(i);
                types[i] = item.intValue;
                addresses[i] = item.longValue;
            }
            exitHelper.handleArray(types, addresses);
        } catch (OutOfMemoryError e) {
            WriteHelper.getS("OOM in reloadData", e);
        }
    }

    public void removeAt(int index) {
        NumberNameHelper4 removed = (NumberNameHelper4) this.ggNoopHelper.removeAt(index);
        if (removed != null) {
            if (removed.flag) {
                ExitHelper exitHelper = MainService.instance.exitHelper;
                exitHelper.handleNumberNameHelper3(removed);
                exitHelper.runB();
            }
            if (this.ggNoopHelper.size() == 0) {
                runQ();
            }
            notifyDataSetChanged();
        }
    }

    public void removeItem(NumberNameHelper4 item) {
        removeAddress(item.getI2());
    }

    public void removeItems(List items) {
        NumberNameHelper4 removed;
        CheckedLongSparseArray savedItems = this.ggNoopHelper;
        ExitHelper exitHelper = MainService.instance.exitHelper;
        Iterator it = items.iterator();
        while (it.hasNext()) {
            NumberNameHelper4 item = (NumberNameHelper4) it.next();
            if (item != null && (removed = (NumberNameHelper4) savedItems.remove(item.getI2())) != null && removed.flag) {
                exitHelper.handleNumberNameHelper3(removed);
            }
        }
        exitHelper.runB();
        if (savedItems.size() == 0) {
            runQ();
        }
        notifyDataSetChanged();
    }

    public void removeAddresses(long[] addresses, int count) {
        CheckedLongSparseArray savedItems = this.ggNoopHelper;
        ExitHelper exitHelper = MainService.instance.exitHelper;
        for (int i2 = 0; i2 < count; i2++) {
            NumberNameHelper4 removed = (NumberNameHelper4) savedItems.remove(addresses[i2]);
            if (removed != null && removed.flag) {
                exitHelper.handleNumberNameHelper3(removed);
            }
        }
        exitHelper.runB();
        if (savedItems.size() == 0) {
            runQ();
        }
        notifyDataSetChanged();
    }

    public void removeAddress(long address) {
        int index = this.ggNoopHelper.indexOfKey(address);
        if (index >= 0) {
            removeAt(index);
        }
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        AddrItemRegionHelper holder = (AddrItemRegionHelper) buttonView.getTag();
        if (holder == null) {
            return;
        }
        try {
            this.ggNoopHelper.setCheckedAt(holder.intValue2, isChecked);
            MainService.instance.runP1();
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getL("ArrayAdapter onCheckedChanged failed", e);
        }
        holder.handleBackgroundColor(isChecked, -2);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == 2131034119) {
            NumberNameHelper4 item = (NumberNameHelper4) v.getTag();
            if (item == null) {
                return;
            }
            try {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(item.getB0())).setMessage(DHelper.getF(R.string.delete_prompt)).setPositiveButton(DHelper.getF(R.string.yes), new SavedItemDeleteClickListener(this, item)).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
                return;
            } catch (IndexOutOfBoundsException e) {
                WriteHelper.getL("SavedListAdapter onClick Failed", e);
                return;
            }
        }
        if (id == 2131034123) {
            AddrItemRegionHelper holder = (AddrItemRegionHelper) v.getTag();
            if (holder != null) {
                Tools.isCallOnClick(holder.checkBox2);
                return;
            }
            return;
        }
        if (id != 2131034265) {
            return;
        }
        NumberNameHelper4 item = ((NumberNameHelper4) v.getTag()).getNumberNameHelper();
        item.flag = !item.flag;
        putItem(item);
        if (v instanceof ImageButton) {
            ((ImageButton) v).setImageResource(item.getIcBetween24());
        }
        MainService.instance.exitHelper.runB();
    }

    /** Confirms deletion of a saved item from the saved list. */
    static class SavedItemDeleteClickListener implements DialogInterface.OnClickListener {

        final NumberNameHelper4 h2Var2;

        final SavedListAdapter savedListAdapter2;

        SavedItemDeleteClickListener(SavedListAdapter savedListAdapter, NumberNameHelper4 savedItem) {
            this.savedListAdapter2 = savedListAdapter;
            this.h2Var2 = savedItem;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.savedListAdapter2.removeItem(this.h2Var2);
        }
    }

}
