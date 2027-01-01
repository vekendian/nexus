package org.vekendian.nexus.config;

import android.content.Context;
import android.content.DialogInterface;

import org.vekendian.nexus.R;

import java.util.Arrays;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.util.Tools;


/** "Memory ranges" option: multi-choice of memory regions with colored labels and per-region sizes; records gg.setRanges. */
/** "Memory ranges" option: multi-choice of memory regions with colored labels and per-region sizes; records gg.setRanges. */
class ConfigRegionGoodMultiChoiceClickListener extends ConfigOptionMultiChoice {
    private CharSequence[] charSequenceArray;
    private CharSequence[] charSequenceArray2;
    private int[] intArray;

    ConfigRegionGoodMultiChoiceClickListener(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
        super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
    }

    @Override
    public CharSequence getDisplayText() {
        if (this.itemValues == null) {
            buildItems();
        }
        CharSequence[] parts = new CharSequence[this.itemValues.length * 2];
        int i = 0;
        int partCount = 0;
        while (true) {
            int[] ranges = this.itemValues;
            if (i >= ranges.length) {
                return Tools.getConcat((CharSequence[]) Arrays.copyOf(parts, partCount));
            }
            int range = ranges[i];
            if ((this.intValue6 & range) == range) {
                if (partCount > 0) {
                    parts[partCount] = ",";
                    partCount++;
                }
                parts[partCount] = this.charSequenceArray[i];
                partCount++;
            }
            i++;
        }
    }

    @Override
    protected void applyValue() {
        this.intValue5 = 262207;
    }

    @Override
    public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
        boolean saved = super.saveFromDialog(dialogInterface, which);
        if (!saved) {
            return false;
        }
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.setRanges(");
            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray, this.intValue6);
            recorder.write(")\n");
        }
        return true;
    }

    @Override
    protected void buildItems() {
        super.buildItems();
        if (this.itemValues == null) {
            int javaHeapColor = Tools.getD0(R.color.region_good);
            int cHeapColor = Tools.getD0(R.color.region_good);
            int cAllocColor = Tools.getD0(R.color.region_good);
            int cDataColor = Tools.getD0(R.color.region_good);
            int cBssColor = Tools.getD0(R.color.region_good);
            int ppssppColor = Tools.getD0(R.color.region_good);
            int anonymousColor = Tools.getD0(R.color.region_good);
            int javaColor = Tools.getD0(R.color.region_other);
            int stackColor = Tools.getD0(R.color.region_other);
            int ashmemColor = Tools.getD0(R.color.region_other);
            int videoColor = Tools.getD0(R.color.region_other);
            int[] ranges = {2, 1, 4, 8, 16, 262144, 32, 65536, 64, 524288, 1048576, -2080896, 131072, 16384, 32768};
            int[] colors = {javaHeapColor, cHeapColor, cAllocColor, cDataColor, cBssColor, ppssppColor, anonymousColor, javaColor, stackColor, ashmemColor, videoColor, Tools.getD0(R.color.region_slow), Tools.getD0(R.color.region_bad), Tools.getD0(R.color.region_code), Tools.getD0(R.color.region_system_code)};
            CharSequence[] labels = {Tools.applySpan("Jh: Java heap", javaHeapColor), Tools.applySpan("Ch: C++ heap", cHeapColor), Tools.applySpan("Ca: C++ alloc", cAllocColor), Tools.applySpan("Cd: C++ .data", cDataColor), Tools.applySpan("Cb: C++ .bss", cBssColor), Tools.applySpan("PS: PPSSPP", ppssppColor), Tools.applySpan("A: Anonymous", anonymousColor), Tools.applySpan("J: Java", javaColor), Tools.applySpan("S: Stack", stackColor), Tools.applySpan("As: Ashmem", ashmemColor), Tools.applySpan("V: Video", videoColor), Tools.applySpan(DHelper.getG("O: Other (__slow__)"), colors[11]), Tools.applySpan(DHelper.getG("B: Bad (__dangerous__)"), colors[12]), Tools.applySpan(DHelper.getG("Xa: Code app (__dangerous__)"), colors[13]), Tools.applySpan(DHelper.getG("Xs: Code system (__dangerous__)"), colors[14])};
            CharSequence[] shortLabels = new CharSequence[15];
            for (int i = 0; i < 15; i++) {
                shortLabels[i] = Tools.applySpan(labels[i].toString().split(":")[0], colors[i]);
            }
            this.intArray = colors;
            this.itemValues = ranges;
            this.charSequenceArray2 = labels;
            this.charSequenceArray = shortLabels;
            this.intArray2 = null;
            RegionList.handleArray(ranges, shortLabels, colors);
        }
        CharSequence[] labelsWithSize = new CharSequence[this.itemValues.length];
        CharSequence[] baseLabels = this.charSequenceArray2;
        Context context = Tools.getContext2();
        for (int i = 0; i < baseLabels.length; i++) {
            String label = baseLabels[i].toString();
            try {
                label = label + " [" + Tools.getFormatFileSize(context, RegionList.getD(i)) + ']';
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
            }
            labelsWithSize[i] = Tools.applySpan(label, this.intArray[i]);
        }
        this.charSequenceArray3 = labelsWithSize;
    }
}
