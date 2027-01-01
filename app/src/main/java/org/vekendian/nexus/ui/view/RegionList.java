package org.vekendian.nexus.ui.view;

import android.app.AlertDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ListView;

import org.vekendian.nexus.R;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import android.content.DialogInterface;

import org.vekendian.nexus.concurrent.FastScrollerFix;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.GgNoopHelper6;
import org.vekendian.nexus.core.HelperE;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper6;
import org.vekendian.nexus.widget.ImageButtonView;


public class RegionList extends ImageButtonView implements View.OnClickListener {

    private static volatile List allRegions = new ArrayList();

    private static volatile RegionListPointerUnknown regionListPointerUnknown = null;

    private static volatile SparseIntArray sparseIntArray2 = new SparseIntArray();

    private static int[] intArray;

    static CharSequence[] charSequenceArr2;

    static int[] intArray2;

    public RegionList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        runIcArrowDown2();
    }

    public static CharSequence getCharSequence(long address) {
        RegionListPointerUnknown region = getRegionListPointer(address);
        return region == null ? "?" : region.getCharSequence();
    }

    public static RegionListPointerUnknown getRegionListPointer(long address) {
        long normalized = HelperE.getA(address, ToolsHelper6.isM());
        RegionListPointerUnknown cached = regionListPointerUnknown;
        if (cached != null && Tools.isT1(cached.longValue, normalized) && Tools.isS1(normalized, cached.longValue2)) {
            return cached;
        }
        List regions = allRegions;
        int high = regions.size() - 1;
        int low = 0;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            RegionListPointerUnknown region = (RegionListPointerUnknown) regions.get(mid);
            if (Tools.isT1(region.longValue2, normalized)) {
                low = mid + 1;
            } else {
                if (!Tools.isS1(normalized, region.longValue)) {
                    regionListPointerUnknown = region;
                    return region;
                }
                high = mid - 1;
            }
        }
        return null;
    }

    public static RegionListPointerUnknown getEndsWith(String permissions, String path, long minSize) {
        int i;
        String perms = permissions.trim();
        String pathname = path.trim();
        if (pathname.length() > 0 && minSize >= 0) {
            List regions = allRegions;
            RegionListPointerUnknown[] candidates = new RegionListPointerUnknown[6];
            int[] candidateDiffs = new int[6];
            File file = new File(pathname);
            String suffix = '/' + file.getName();
            String suffix2 = file.getParentFile() != null ? '/' + file.getParentFile().getName() + suffix : null;
            int permFlags = getCharAt2(perms);
            Iterator it = regions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RegionListPointerUnknown region = (RegionListPointerUnknown) it.next();
                if (region != null) {
                    String name = region.getA();
                    if (name.length() != 0 && region.longValue2 - region.longValue > minSize) {
                        int permDiff = (region.intValue2 ^ permFlags) & 3840;
                        if (permDiff != 0) {
                            permDiff = Integer.bitCount(permDiff);
                        }
                        if (name.equals(pathname)) {
                            if (permDiff == 0) {
                                candidates[0] = region;
                                break;
                            }
                            if (candidates[1] == null || candidateDiffs[1] > permDiff) {
                                candidates[1] = region;
                                candidateDiffs[1] = permDiff;
                            }
                        }
                        if (suffix2 != null && name.endsWith(suffix2)) {
                            if (permDiff == 0) {
                                candidates[2] = region;
                            } else if (candidates[3] == null || candidateDiffs[3] > permDiff) {
                                candidates[3] = region;
                                candidateDiffs[3] = permDiff;
                            }
                        }
                        if (name.endsWith(suffix)) {
                            if (permDiff == 0) {
                                candidates[4] = region;
                            } else if (candidates[5] == null || candidateDiffs[5] > permDiff) {
                                candidates[5] = region;
                                candidateDiffs[5] = permDiff;
                            }
                        }
                    }
                }
            }
            for (i = 0; i < 6; i++) {
                RegionListPointerUnknown candidate = candidates[i];
                if (candidate != null) {
                    return candidate;
                }
            }
        }
        return null;
    }

    public static long getD(int key) {
        return ((long) sparseIntArray2.get(key)) * 4096;
    }

    private static int getE(int flags) {
        int length = intArray.length;
        int typeIndex = 0;
        for (int index = 0; index < length; index++) {
            if ((intArray[index] & flags) == flags) {
                typeIndex = index;
            }
        }
        return typeIndex;
    }

    public static int getCharAt2(String permissions) {
        if (permissions.length() != 4) {
            return 0;
        }
        int flags = permissions.charAt(0) == 'r' ? 256 : 0;
        if (permissions.charAt(1) == 'w') {
            flags |= 512;
        }
        if (permissions.charAt(2) == 'x') {
            flags |= 1024;
        }
        return permissions.charAt(3) == 's' ? flags | 2048 : flags;
    }

    private void runIcArrowDown2() {
        setOnClickListener(this);
        if (isInEditMode()) {
            return;
        }
        setImageResource(R.drawable.ic_arrow_down_drop_circle_white_24dp);
        Config.fitIcon(this);
    }

    public static List<RegionListPointerUnknown> getList() {
        return allRegions;
    }

    public static void handleEnsureCapacity(GgNoopHelper6 reader) {
        reader.runPosition();
        ArrayList newRegions = new ArrayList();
        SparseIntArray pagesByType = new SparseIntArray();
        List oldRegions = allRegions;
        if (oldRegions != null) {
            newRegions.ensureCapacity(oldRegions.size());
        }
        runConfigRanges();
        String previousName = "";
        /* the original dex leaves the loop in three places: the end of the map,
           a name length outside of 0..1024 and an IOException of the reader. */
        boolean done = false;
        while (!done) {try {

            try {                if (GgNoop.never) {
                        throw new IOException();
                    }

                    int regionFlags = reader.getInt();
                    if (regionFlags != 0) {
                        int typeIndex = getE(regionFlags);
                        long start = reader.getLong2();
                        long end = reader.getLong2();
                        int flags = typeIndex | (reader.getInt() << 8);
                        if ((regionFlags & 2064) == 0) {
                            previousName = null;
                        }
                        int nameLength = reader.getInt();
                        if (nameLength < 0 || nameLength > 1024) {
                            /* cond_9d of the original dex */
                            WriteHelper.getL("Bad name length: " + nameLength, new RuntimeException());
                            done = true;
                        } else {
                            RegionListPointerUnknown region = getRegionListPointer(start);
                            String name = reader.getPosition4(nameLength, region == null ? null : region.text).trim().intern();
                            if (region == null || region.intValue2 != flags || region.longValue != start || region.longValue2 != end) {
                                region = new RegionListPointerUnknown(flags, start, end);
                            }
                            region.text = name;
                            region.text2 = previousName;
                            newRegions.add(region);
                            long pages = (region.longValue2 - region.longValue) / 4096;
                            if (pages < 0) {
                                pages = 0;
                            }
                            pagesByType.put(typeIndex, pagesByType.get(typeIndex) + ((int) pages));
                            previousName = name;
                        }
                    } else {
                        /* the dex leaves the loop here: the flags of the
                           region are zero, the map of the process ends */
                        done = true;
                    }
            } catch (IOException e) {
                WriteHelper.getL("???", e);
                done = true;
            };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        }
        allRegions = newRegions;
        sparseIntArray2 = pagesByType;
        regionListPointerUnknown = null;
        MainService.instance.serviceMemoryItemAdapter.refreshRegionNames();
    }

    private static void runConfigRanges() {
        Config.getOption(R.id.config_ranges).getDisplayText();
    }

    public static void handleArray(int[] typeMasks, CharSequence[] typeNames, int[] typeColors) {
        intArray = typeMasks;
        charSequenceArr2 = typeNames;
        intArray2 = typeColors;
    }

    public void handleNoRegions(View view, int rangeMask) {
        long currentAddress;
        Object tag = getTag();
        if (tag instanceof EditText) {
            EditText editText = (EditText) tag;
            editText.requestFocus();
            boolean useRegionEnd = (view == null ? this : view).getId() == 2131034378;
            String input = editText.getText().toString().trim();
            if (input.length() > 0) {
                try {
                    currentAddress = TextHelper.getR(input, 16);
                } catch (NumberFormatException e) {
                    WriteHelper.getS("RegionList failed parse: " + input, e);
                    currentAddress = 0;
                }
            } else {
                currentAddress = 0;
            }
            List regions = allRegions;
            ArrayList labels = new ArrayList(regions.size());
            SparseIntArray itemToRegion = new SparseIntArray();
            int checkedItem = -1;
            for (int index = 0; index < regions.size(); index++) {
                RegionListPointerUnknown region = (RegionListPointerUnknown) regions.get(index);
                if (rangeMask != 0) {
                    int typeIndex = region.intValue2 & 255;
                    int[] typeMasks = intArray;
                    if (typeIndex >= typeMasks.length || (typeMasks[typeIndex] & rangeMask) != 0) {
                        itemToRegion.append(labels.size(), index);
                        labels.add(region.getCharSequence2());
                        if (Tools.isT1(region.longValue, currentAddress)) {
                            checkedItem = index;
                        }
                    }
                } else {
                    itemToRegion.append(labels.size(), index);
                    labels.add(region.getCharSequence2());
                    if (Tools.isT1(region.longValue, currentAddress)) {
                        checkedItem = index;
                    }
                }
            }
            if (labels.size() != 0) {
                AlertDialog dialog = KeyboardHelper.getBuilder().setSingleChoiceItems((CharSequence[]) labels.toArray(new CharSequence[labels.size()]), checkedItem, new EditTextClickListener(this, editText, useRegionEnd, regions, itemToRegion)).create();
                ListView listView = dialog.getListView();
                if (listView != null) {
                    Tools.handleOnHierarchyChange(listView, R.style.SmallText);
                    FastScrollerFix.applyInsetFastScroll(listView, true);
                }
                KeyboardHelper.getAlertDialog(dialog);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(DHelper.getF(R.string.no_regions));
            if (rangeMask != 0) {
                int[] typeMasks = intArray;
                CharSequence[] typeNames = charSequenceArr2;
                int length = typeMasks.length;
                boolean anyListed = false;
                for (int index = 0; index < length; index++) {
                    if ((rangeMask & typeMasks[index]) != 0) {
                        sb.append(anyListed ? ", " : "\n[");
                        sb.append(typeNames[index]);
                        anyListed = true;
                    }
                }
                if (anyListed) {
                    sb.append(']');
                }
            }
            Tools.handleJ1(sb.toString());
        }
    }

    @Override
    public void onClick(View v) {
        handleNoRegions(v, this instanceof RegionListFiltered ? Config.searchRanges : 0);
    }

    /** Writes the start (or end - 1) address of the picked region into the address field. */
    static class EditTextClickListener implements DialogInterface.OnClickListener {

        final EditText editText2;

        final boolean flag;

        final List list2;

        final SparseIntArray sparseIntArray2;

        final RegionList regionList2;

        EditTextClickListener(RegionList regionList, EditText editText, boolean useRegionEnd, List regions, SparseIntArray itemToRegion) {
            this.regionList2 = regionList;
            this.editText2 = editText;
            this.flag = useRegionEnd;
            this.list2 = regions;
            this.sparseIntArray2 = itemToRegion;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            try {
                RegionListPointerUnknown region = (RegionListPointerUnknown) this.list2.get(this.sparseIntArray2.get(which));
                this.editText2.setText(NumberNameHelper.getG(this.flag ? region.longValue2 - 1 : region.longValue, 4));
                this.editText2.requestFocus();
            } catch (Throwable e) {
                WriteHelper.getG("RegionList failed with " + which, e);
            }
            Tools.handleClass(dialog);
        }
    }

}
