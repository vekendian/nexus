package org.vekendian.nexus.ui.listener;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;

import org.vekendian.nexus.concurrent.FastScrollerFix;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/**
 * Editor of a per-process table of switches (rows x 4 columns: app, java, system, other), used for the
 * time-jump timers and the unrandomizer. Settings are stored in shared preferences per process; cells the
 * daemon reports as used are highlighted.
 */
public class HookTableEditor implements DialogInterface.OnClickListener, View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private static final int[] COLUMN_IDS = {R.id.app, R.id.java, R.id.system, R.id.other};
    private static final int COLUMNS = 4;

    // Each cell keeps three flags at cellStates[cell * 3 + offset].
    private static final int STATE_SAVED = 0;
    private static final int STATE_USED = 1;
    private static final int STATE_EDITED = 2;

    private final boolean[] rowToggles;
    private final boolean[] cellStates;
    final int intValue;
    private final String logTag;
    private final String prefsKey;
    private final boolean[] defaults;
    private final int editorKind;
    private WeakReference adapterRef = new WeakReference(null);
    private final boolean[] columnToggles = new boolean[COLUMNS];

    public HookTableEditor(String logName, String prefsKey, int rowCount, boolean[] defaults, int editorKind) {
        logTag = logName;
        this.prefsKey = prefsKey;
        intValue = rowCount;
        this.defaults = defaults;
        this.editorKind = editorKind;
        rowToggles = new boolean[rowCount];
        cellStates = new boolean[rowCount * 12];
        WriteHelper.getD(logName + ':');
        getEnabledCells();
    }

    private View inflateTimerTable() {
        for (int cell = 0; cell < intValue * COLUMNS; cell++) {
            int base = cell * 3;
            cellStates[base + STATE_EDITED] = cellStates[base + STATE_SAVED];
        }
        View table = TabIndicatorHoloInflater.getInflate(R.layout.timer_table, null);
        ListView listView = (ListView) table;
        new FastScrollerFix(listView);
        listView.setItemsCanFocus(true);
        Adapter adapter = new Adapter(this);
        listView.setAdapter((ListAdapter) adapter);
        adapterRef = new WeakReference(adapter);
        return table;
    }

    private void saveToPreferences() {
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        if (process == null) return;
        ToolsHelper7 prefsEditor = new ToolsHelper7();
        String keyPrefix = prefsKey + '-' + process.text3 + '-';
        for (int cell = 0; cell < intValue * COLUMNS; cell++) {
            prefsEditor.getPutBoolean(keyPrefix + cell, cellStates[cell * 3 + STATE_SAVED], defaults[cell]);
        }
        prefsEditor.commit();
    }

    private void refreshTable() {
        BaseAdapter adapter = (BaseAdapter) adapterRef.get();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /** Returns the saved switch per cell (row-major) and logs them. */
    public boolean[] getEnabledCells() {
        boolean[] enabled = new boolean[intValue * COLUMNS];
        StringBuilder log = new StringBuilder();
        for (int cell = 0; cell < intValue * COLUMNS; cell++) {
            if (cell % COLUMNS == 0) {
                log.append(' ');
                log.append((cell / COLUMNS) + 1);
                log.append(':');
            }
            if (cellStates[cell * 3 + STATE_SAVED]) {
                enabled[cell] = true;
                log.append('1');
            } else {
                log.append('0');
            }
        }
        WriteHelper.getD(logTag + " get:" + log.toString());
        return enabled;
    }

    View inflateTimerHeader(View convertView, ViewGroup parent) {
        if (convertView != null && convertView.getId() == R.layout.timer_header) return convertView;
        View header = TabIndicatorHoloInflater.getInflate2(R.layout.timer_header, parent, false);
        header.setId(R.layout.timer_header);
        for (int column = 0; column < COLUMNS; column++) {
            TextView columnHeader = (TextView) header.findViewById(COLUMN_IDS[column]);
            columnHeader.setTag(Integer.valueOf(column));
            columnHeader.setOnClickListener(this);
            columnHeader.setPaintFlags(columnHeader.getPaintFlags() | 8);
            columnHeader.setFocusable(true);
        }
        return header;
    }

    View inflateTimerRow(int position, View convertView, ViewGroup parent) {
        TabIndicatorHoloInflater inflater = TabIndicatorHoloInflater.getFrom();
        int row = position - 1;
        if (convertView == null || convertView.getId() != R.layout.timer_row) {
            convertView = inflater.inflate(R.layout.timer_row, parent, false);
            convertView.setId(R.layout.timer_row);
            // Holder: the 4 cell check boxes followed by the row label.
            View[] rowViews = new View[COLUMNS + 1];
            for (int column = 0; column < COLUMNS; column++) {
                CheckBox cellCheckBox = (CheckBox) convertView.findViewById(COLUMN_IDS[column]);
                cellCheckBox.setFocusable(true);
                cellCheckBox.setOnCheckedChangeListener(this);
                rowViews[column] = cellCheckBox;
            }
            TextView rowLabel = (TextView) convertView.findViewById(R.id.name);
            rowLabel.setPaintFlags(rowLabel.getPaintFlags() | 8);
            rowLabel.setOnClickListener(this);
            rowLabel.setFocusable(true);
            rowViews[COLUMNS] = rowLabel;
            convertView.setTag(rowViews);
        }
        View[] holder = (View[]) convertView.getTag();
        for (int column = 0; column < COLUMNS; column++) {
            CheckBox cellCheckBox = (CheckBox) holder[column];
            int cell = row * COLUMNS + column;
            // Clear the tag first so setChecked does not write back into cellStates.
            cellCheckBox.setTag(null);
            int base = cell * 3;
            cellCheckBox.setChecked(cellStates[base + STATE_EDITED]);
            cellCheckBox.setTag(Integer.valueOf(cell));
            cellCheckBox.setBackgroundColor(cellStates[base + STATE_USED] ? -16755456 : -11206656);
        }
        TextView rowLabel = (TextView) holder[COLUMNS];
        rowLabel.setTag(Integer.valueOf(row));
        rowLabel.setText(Integer.toString(position));
        return convertView;
    }

    /** Loads the saved switches of the current process (accepting legacy int values). */
    public void loadFromPreferences() {
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        if (process == null) return;
        SharedPreferences prefs = Tools.getSharedPreferences2();
        String keyPrefix = prefsKey + '-' + process.text3 + '-';
        for (int cell = 0; cell < intValue * COLUMNS; cell++) {
            int base = cell * 3;
            try {
                cellStates[base + STATE_SAVED] = prefs.getBoolean(keyPrefix + cell, defaults[cell]);
            } catch (Throwable unused) {
                int legacyValue = prefs.getInt(keyPrefix + cell, defaults[cell] ? 1 : 0);
                boolean enabled;
                if (legacyValue == 1) {
                    enabled = true;
                } else if (legacyValue == 0) {
                    enabled = false;
                } else {
                    enabled = defaults[cell];
                }
                cellStates[base + STATE_SAVED] = enabled;
            }
        }
        getEnabledCells();
    }

    /** Loads the settings, asks the daemon for the cell usage and shows the editor dialog. */
    public void showDialog() {
        loadFromPreferences();
        MainService.instance.exitHelper.handleJ0(editorKind);
        KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder().setView(Tools.getParent3(inflateTimerTable())).setNeutralButton(DHelper.getF(R.string.reset_button), this).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).setPositiveButton(DHelper.getF(R.string.save), this).create());
    }

    /** Applies the usage reported by the daemon (one flag per cell) and redraws the table. */
    public void setUsage(boolean[] usage) {
        StringBuilder log = new StringBuilder();
        for (int cell = 0; cell < intValue * COLUMNS; cell++) {
            if (cell % COLUMNS == 0) {
                log.append(' ');
                log.append((cell / COLUMNS) + 1);
                log.append(':');
            }
            boolean used = usage[cell];
            cellStates[cell * 3 + STATE_USED] = used;
            log.append(used ? '1' : '0');
        }
        WriteHelper.getD(logTag + " usage:" + log.toString());
        refreshTable();
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (buttonView == null) return;
        Object tag = buttonView.getTag();
        if (!(tag instanceof Integer)) return;
        cellStates[(Integer) tag * 3 + STATE_EDITED] = isChecked;
    }

    /** Save (or Reset to defaults, then save). */
    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which == DialogInterface.BUTTON_NEUTRAL) {
            for (int cell = 0; cell < intValue * COLUMNS; cell++) {
                cellStates[cell * 3 + STATE_EDITED] = defaults[cell];
            }
        }
        for (int cell = 0; cell < intValue * COLUMNS; cell++) {
            int base = cell * 3;
            cellStates[base + STATE_SAVED] = cellStates[base + STATE_EDITED];
        }
        saveToPreferences();
        MainService.instance.exitHelper.handleH0(editorKind);
    }

    /** A row label or a column header toggles the whole row / column. */
    @Override
    public void onClick(View v) {
        int index = (Integer) v.getTag();
        if (v.getId() == R.id.name) {
            rowToggles[index] = !rowToggles[index];
            for (int column = 0; column < COLUMNS; column++) {
                cellStates[(index * COLUMNS + column) * 3 + STATE_EDITED] = rowToggles[index];
            }
        } else {
            columnToggles[index] = !columnToggles[index];
            for (int row = 0; row < intValue; row++) {
                cellStates[(row * COLUMNS + index) * 3 + STATE_EDITED] = columnToggles[index];
            }
        }
        refreshTable();
    }

    /** List adapter of the {@link TimersEditor} table: a header row followed by one row per timer. */
    static class Adapter extends BaseAdapter {

        final HookTableEditor timersEditor2;

        Adapter(HookTableEditor editor) {
            this.timersEditor2 = editor;
        }

        @Override
        public int getCount() {
            return timersEditor2.intValue + 1;
        }

        @Override
        public Object getItem(int position) {
            return Integer.valueOf(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (position == 0) return timersEditor2.inflateTimerHeader(convertView, parent);
            return timersEditor2.inflateTimerRow(position, convertView, parent);
        }
    }

}
