package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.EMaxShowHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.SkipHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.ui.view.RegionListPointerUnknown;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper14;
import org.vekendian.nexus.util.ToolsHelperProcessName;


public class SaveClickListener implements DialogInterface.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, View.OnClickListener, View.OnLongClickListener {
    private static int intValue = -1;

    private EditText editText2;

    private RadioGroup radioGroup2;

    private CheckBox checkBox2;

    private AlertDialog alertDialog;

    private ToolsHelperProcessName z1_d2;

    private NumberNameHelper4[] h2VarArr2;

    public boolean flag = false;

    public SaveClickListener(ToolsHelperProcessName process, NumberNameHelper4[] items) {
        if (process == null) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.load_list)).setMessage(DHelper.getF(R.string.no_application)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            return;
        }
        if (items != null && items.length == 0) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.empty_save)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            return;
        }
        MainService.instance.exitHelper.runW();
        this.z1_d2 = process;
        this.h2VarArr2 = items;
        boolean isLoad = items == null;
        View inflate = TabIndicatorHoloInflater.getInflate(R.layout.save, null);
        ((TextView) inflate.findViewById(R.id.message)).setText(DHelper.getF(isLoad ? R.string.load_saved_list : R.string.save_saved_list));
        EditTextPath editTextPath = (EditTextPath) inflate.findViewById(R.id.file);
        this.editText2 = editTextPath;
        editTextPath.setText(ToolsHelper14.getString2("save-path", "-list", ".txt"));
        editTextPath.setDataType(4);
        editTextPath.setPathType(isLoad ? 1 : 2);
        inflate.findViewById(R.id.path_selector).setTag(editTextPath);
        inflate.findViewById(isLoad ? R.id.load_stuff : R.id.save_stuff).setVisibility(0);
        RadioGroup modeGroup = (RadioGroup) inflate.findViewById(R.id.mode);
        this.radioGroup2 = modeGroup;
        int lastModeId = intValue;
        if (lastModeId > 0) {
            modeGroup.check(lastModeId);
        }
        ((RadioButton) inflate.findViewById(R.id.mode_0)).setText(DHelper.getF(R.string.load_0));
        ((RadioButton) inflate.findViewById(R.id.mode_1)).setText(DHelper.getF(R.string.load_1));
        ((RadioButton) inflate.findViewById(R.id.mode_2)).setText(DHelper.getF(R.string.load_2));
        CheckBox asTextCheckBox = (CheckBox) inflate.findViewById(R.id.as_text);
        this.checkBox2 = asTextCheckBox;
        Tools.handleIcInformationWhite(asTextCheckBox);
        asTextCheckBox.setOnLongClickListener(this);
        AlertDialog.Builder builder = KeyboardHelper.getBuilder().setView(InternalKeyboard.inflateKeyboard2(inflate, false)).setPositiveButton(DHelper.getF(isLoad ? R.string.load : R.string.save), this).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null);
        if (isLoad && MainService.instance.savedListAdapter5.getCount() != 0) {
            builder.setNeutralButton(DHelper.getF(R.string.append), this);
        }
        AlertDialog fileDialog = builder.create();
        this.alertDialog = fileDialog;
        KeyboardHelper.handleOnShowListener(fileDialog, this);
        KeyboardHelper.handleOnDismissListener(fileDialog, this);
        KeyboardHelper.applyOnEditorAction(fileDialog, editTextPath);
    }

    private static String getReplace(String text) {
        return text.replace('|', '/');
    }

    public static void handleExists(int pid, String pathname, int flags) throws IOException {
        File file = new File(pathname);
        if (file.exists()) {
            handleLoadList(new BufferedReader(new FileReader(file)), pid, flags);
        }
    }

    public static void handleLoadList(BufferedReader reader, int pid, int flags) throws IOException {
/* gg-shared-throwable */ Throwable th = null;
        boolean z = false;
        NumberNameHelper4 item = null;
        char c2 = 0;
        int i3 = 1;
        boolean loadFreeze = (flags & 1) != 0;
        boolean z3 = (flags & 2) != 0;
        SavedListAdapter savedListAdapter = MainService.instance.savedListAdapter5;
        if ((flags & 8) == 0) {
            savedListAdapter.clearAll();
        }
        int lineNumber = 0;
        boolean samePid = false;
        while (true) {
            try {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                int nextLineNumber = lineNumber + 1;
                if (nextLineNumber == i3) {
                    try {
                        samePid = Integer.parseInt(line) == pid;
                        lineNumber = nextLineNumber;
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed parse pid: '" + line + '\'', e);
                        z = loadFreeze;
                        nextLineNumber = nextLineNumber;
                        lineNumber = nextLineNumber;
                        loadFreeze = z;
                        i3 = 1;
                    }
                } else {
                    String[] fields = line.split("\\|");
                    if (fields.length < 10) {
                        WriteHelper.getP("Failed parse line: '" + line + "' " + fields.length);
                    } else {
                        try {
                            NumberNameHelper4 parsedItem = new NumberNameHelper4(TextHelper.getR(fields[i3], 16), TextHelper.getR(fields[3], 16), Integer.parseInt(fields[2], 16), fields[c2], loadFreeze ? fields[4].equals("1") : false, Byte.parseByte(fields[5]), TextHelper.getR(fields[6], 16), TextHelper.getR(fields[7], 16));
                            long regionOffset = TextHelper.getR(fields[10], 16);
                            if (samePid) {
                                z = loadFreeze;
                                item = parsedItem;
                            } else {
                                try {
                                    RegionListPointerUnknown region = RegionList.getRegionListPointer(parsedItem.longValue);
                                    if (region != null && region.getF().equals(fields[8]) && region.getA().equals(fields[9]) && parsedItem.longValue == region.longValue + regionOffset) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("ASLR: ");
                                        item = parsedItem;
                                        sb.append(Long.toHexString(item.longValue));
                                        sb.append(" ??? ");
                                        sb.append(Long.toHexString(region.longValue + regionOffset));
                                        sb.append("; ");
                                        sb.append(fields[8]);
                                        sb.append(' ');
                                        sb.append(fields[9]);
                                        sb.append(' ');
                                        sb.append(Long.toHexString(regionOffset));
                                        sb.append("; ");
                                        sb.append(region.getF());
                                        sb.append(' ');
                                        sb.append(region.getA());
                                        WriteHelper.getD(sb.toString());
                                    } else {
                                        item = parsedItem;
                                        RegionListPointerUnknown matchingRegion = RegionList.getEndsWith(fields[8], fields[9], regionOffset);
                                        if (matchingRegion != null) {
                                            long fixedAddress = matchingRegion.longValue + regionOffset;
                                            StringBuilder fixLog = new StringBuilder();
                                            z = loadFreeze;
                                            try {
                                                fixLog.append("Fix: ");
                                                fixLog.append(Long.toHexString(item.longValue));
                                                fixLog.append(" -> ");
                                                fixLog.append(Long.toHexString(fixedAddress));
                                                fixLog.append("; ");
                                                fixLog.append(fields[8]);
                                                fixLog.append(' ');
                                                fixLog.append(fields[9]);
                                                fixLog.append(' ');
                                                fixLog.append(Long.toHexString(regionOffset));
                                                fixLog.append("; ");
                                                fixLog.append(matchingRegion.getF());
                                                fixLog.append(' ');
                                                fixLog.append(matchingRegion.getA());
                                                WriteHelper.getD(fixLog.toString());
                                                item.longValue = fixedAddress;
                                            } catch (Throwable e) {
                                                th = e;
                                                line = line;
                                                nextLineNumber = nextLineNumber;
                                                c2 = 0;
                                                WriteHelper.getS("Failed parse line: '" + line + '\'', th);
                                                lineNumber = nextLineNumber;
                                                loadFreeze = z;
                                                i3 = 1;
                                            }
                                        }
                                    }
                                    z = loadFreeze;
                                } catch (Throwable e) {
                                    th = e;
                                    z = loadFreeze;
                                }
                            }
                            if (z3) {
                                try {
                                    item.runA();
                                } catch (Throwable e) {
                                    th = e;
                                    c2 = 0;
                                    WriteHelper.getS("Failed parse line: '" + line + '\'', th);
                                    lineNumber = nextLineNumber;
                                    loadFreeze = z;
                                    i3 = 1;
                                }
                            }
                            c2 = 0;
                            try {
                                savedListAdapter.putItem(item, (byte) 0, false);
                            } catch (Throwable e) {
                                th = e;
                                WriteHelper.getS("Failed parse line: '" + line + '\'', th);
                            }
                        } catch (Throwable e) {
                            th = e;
                            z = loadFreeze;
                            line = line;
                            nextLineNumber = nextLineNumber;
                        }
                    }
                    lineNumber = nextLineNumber;
                    loadFreeze = z;
                    i3 = 1;
                }
                z = loadFreeze;
                nextLineNumber = nextLineNumber;
                lineNumber = nextLineNumber;
                loadFreeze = z;
                i3 = 1;
            } catch (OutOfMemoryError e) {
                WriteHelper.getS("OOM on load list", e);
            }
        }
        reader.close();
        savedListAdapter.notifyDataSetChanged();
        savedListAdapter.reloadValues();
        if (samePid || (flags & 4) != 0) {
            return;
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.load_list)).setMessage(DHelper.getF(R.string.load_warning)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
    }

    public static void handleParentFile(int pid, NumberNameHelper4[] items, String pathname, int flags) throws IOException {
        File file = new File(pathname);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        handleToHexString(new FileWriter(file), pid, items, flags);
    }

    public static void handleToHexString(Writer writer, int pid, NumberNameHelper4[] items, int flags) throws IOException {
        String strF;
        long regionOffset;
        String strA;
        boolean asText = (flags & 1) != 0;
        if (!asText) {
            writer.write(pid + "\n");
        }
        for (NumberNameHelper4 item : items) {
            if (item != null) {
                RegionListPointerUnknown region = RegionList.getRegionListPointer(item.longValue);
                if (region == null || region.getA().length() == 0) {
                    strF = "";
                    regionOffset = 0;
                    strA = "";
                } else {
                    strF = region.getF();
                    strA = region.getA();
                    regionOffset = item.longValue - region.longValue;
                }
                StringBuilder sb = new StringBuilder();
                if (asText) {
                    sb.append(RegionList.getCharSequence(item.longValue));
                    sb.append("; ");
                    sb.append(item.getF());
                    sb.append("; ");
                    sb.append(item.getB0());
                    sb.append("; ");
                    sb.append(item.getJ2());
                    sb.append("; ");
                    sb.append(item.getCharSequence3());
                } else {
                    sb.append(getReplace(item.getB0()));
                    sb.append('|');
                    sb.append(Long.toHexString(item.longValue));
                    sb.append('|');
                    sb.append(Integer.toHexString(item.intValue));
                    sb.append('|');
                    sb.append(Long.toHexString(item.longValue2));
                    sb.append('|');
                    sb.append(item.flag ? '1' : '0');
                    sb.append('|');
                    sb.append((int) item.byteValue);
                    sb.append('|');
                    sb.append(Long.toHexString(item.longValue3));
                    sb.append('|');
                    sb.append(Long.toHexString(item.longValue4));
                    sb.append('|');
                    sb.append(getReplace(strF));
                    sb.append('|');
                    sb.append(getReplace(strA));
                    sb.append('|');
                    sb.append(Long.toHexString(regionOffset));
                }
                sb.append("\n");
                writer.write(sb.toString());
            }
        }
        writer.close();
    }

    private static boolean isInt(String prefsName) {
        try {
            SharedPreferences prefs = MainService.instance.getSharedPreferences2(prefsName, 0);
            int size = prefs.getInt("size", 0);
            NumberNameHelper4[] items = new NumberNameHelper4[size];
            for (int index = 0; index < size; index++) {
                try {
                    items[index] = new NumberNameHelper4(prefs.getLong(index + "-address", 0L), prefs.getLong(index + "-data", 0L), prefs.getInt(index + "-flags", 4), prefs.getString(index + "-name", null), prefs.getBoolean(index + "-freeze", false), (byte) prefs.getInt(index + "-freezeType", 0), prefs.getLong(index + "-freezeFrom", 0L), prefs.getLong(index + "-freezeTo", 0L));
                } catch (Exception e) {
                    WriteHelper.getS("Failed load item: " + index, e);
                }
            }
            int pid = prefs.getInt("pid", 0);
            int attempt = 0;
            while (attempt < 10) {
                String saveDir = ToolsHelper14.getCommit(null, "save-path");
                StringBuilder sb = new StringBuilder();
                sb.append(prefsName);
                sb.append(attempt == 0 ? "" : Integer.valueOf(attempt + 45));
                sb.append(".txt");
                File file = new File(saveDir, sb.toString());
                if (!file.exists()) {
                    try {
                        handleParentFile(pid, items, file.getAbsolutePath(), 0);
                        if (file.exists()) {
                            return true;
                        }
                    } catch (IOException e) {
                        WriteHelper.getS("Failed save saved list", e);
                    }
                }
                attempt++;
            }
        } catch (Exception e) {
            WriteHelper.getS("Failed load saved list", e);
        }
        return false;
    }

    public static void runEndsWith() {
        String[] fileNames;
        File parentFile = SkipHelper.getClass2("tmp").getParentFile();
        if (parentFile.exists() && (fileNames = parentFile.list()) != null) {
            for (String fileName : fileNames) {
                if (fileName != null && !fileName.endsWith("_preferences.xml") && fileName.endsWith(".xml")) {
                    String prefsName = fileName.substring(0, fileName.length() - 4);
                    if (!prefsName.equals(MainService.TEXT) && !prefsName.equals("DefaultStorage")) {
                        WriteHelper.getD("Try convert '" + prefsName + "'.");
                        if (isInt(prefsName)) {
                            WriteHelper.getD("All ok - remove '" + prefsName + "'.");
                            new File(parentFile, fileName).delete();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        Button button = ((AlertDialog) dialog).getButton(which);
        if (button != null) {
            onClick(button);
        }
    }

    @Override
    public void onClick(View v) {
/* gg-shared-throwable */ Throwable e = null;
        String errorMessage;
        EditText pathEdit = this.editText2;
        if (v == null || pathEdit == null) {
            return;
        }
        String path = pathEdit.getText().toString().trim();
        if (Tools.isError2(path)) {
            int loadFlags = 0;
            boolean isLoad = this.h2VarArr2 == null;try {

            if (!isLoad || Tools.isError(path)) {
                ClickEditHelper.handleB(path, 4);
                if (isLoad) {
                    MainService.instance.runQ();
                    RadioGroup modeGroup = this.radioGroup2;
                    if (modeGroup == null) {
                        return;
                    }
                    int checkedModeId = modeGroup.getCheckedRadioButtonId();
                    intValue = checkedModeId;
                    switch (checkedModeId) {
                        case R.id.mode_1 /* 2131034332 */:
                            loadFlags = 2;
                            break;
                        case R.id.mode_2 /* 2131034333 */:
                            break;
                        default:
                            loadFlags = 3;
                            break;
                    }
                    if (v.getTag() instanceof Integer) {
                        loadFlags |= 8;
                    }
                    try {
                        handleExists(this.z1_d2.intValue, path, loadFlags);
                        Tools.handleClass(this.alertDialog);
                        ScriptRecorder recorder = MainService.instance.c2Var3;
                        if (recorder != null) {
                            recorder.write("gg.loadList(");
                            Script$Consts.isWrite3(recorder, path);
                            recorder.write(", ");
                            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray5, loadFlags);
                            recorder.write(")\n");
                            return;
                        }
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        errorMessage = "Failed load list";
                    }
                } else {
                    CheckBox asTextCheckBox = this.checkBox2;
                    if (asTextCheckBox == null) {
                        return;
                    }
                    try {
                        boolean asText = asTextCheckBox.isChecked();
                        handleParentFile(this.z1_d2.intValue, this.h2VarArr2, path, asText ? 1 : 0);
                        Tools.handleClass(this.alertDialog);
                        ScriptRecorder recorder = MainService.instance.c2Var3;
                        if (recorder != null) {
                            if (this.flag) {
                                recorder.write("\nlocal prev = gg.getListItems()\n");
                                recorder.write("gg.clearList()\n");
                                recorder.write("local t = ");
                                EMaxShowHelper.handleWrite(recorder, true);
                                recorder.write("gg.addListItems(t)\n");
                                recorder.write("t = nil\n");
                            }
                            recorder.write("gg.saveList(");
                            Script$Consts.isWrite3(recorder, path);
                            recorder.write(", ");
                            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray6, asText ? 1 : 0);
                            recorder.write(")");
                            if (this.flag) {
                                recorder.write("\ngg.clearList()\n");
                                recorder.write("gg.addListItems(prev)\n");
                                recorder.write("prev = nil\n");
                            }
                            recorder.write("\n");
                            return;
                        }
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        errorMessage = "Failed save list";
                    }
                }
                WriteHelper.getS(errorMessage, e);
                Tools.handleJ1(e.getMessage());
            };
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        EditText pathEdit = this.editText2;
        if (pathEdit != null) {
            ToolsHelper14.handleCommit(pathEdit.getText().toString(), "save-path", "-list", ".txt");
        }
    }

    @Override
    public boolean onLongClick(View v) {
        if (v == null || v.getId() != 2131034130) {
            return false;
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.as_text_help)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
        return true;
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(dialog, -1, null, this);
        Tools.isButton(dialog, -3, -3, this);
    }
}
