package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;

import org.vekendian.nexus.R;

import java.util.Collection;
import java.util.LinkedList;
import java.util.ListIterator;
import android.content.DialogInterface;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;


public abstract class ClickEditHelper {

    static final LinkedList LINKED_LIST = new LinkedList();

    static int intValue = 0;

    public static void handleAddFirst(String value, byte stickMode, int dataType) {
        if (value == null || value.length() == 0 || "0".equals(value) || "-1".equals(value) || "1".equals(value)) {
            return;
        }
        ClickEditCharAt entry = new ClickEditCharAt(value, dataType, "...");
        ListIterator listIterator = LINKED_LIST.listIterator();
        int index = 0;
        while (listIterator.hasNext()) {
            ClickEditCharAt existing = (ClickEditCharAt) listIterator.next();
            if (existing.equals(entry)) {
                entry.text2 = existing.text2;
                listIterator.remove();
                int stickyCount = intValue;
                if (index >= stickyCount) {
                    break;
                }
                intValue = stickyCount - 1;
                if (stickMode != 0) {
                    break;
                }
                stickMode = 1;
                break;
            }
            index++;
        }
        if (stickMode != 0 && stickMode == 1) {
            LINKED_LIST.addFirst(entry);
            intValue++;
        } else {
            runD();
            LINKED_LIST.add(intValue, entry);
        }
        runRemoveLast();
        runCommit();
    }

    public static void handleB(String value, int dataType) {
        handleAddFirst(value, (byte) 0, dataType);
    }

    public static void runClear() {
        LINKED_LIST.clear();
        runD();
    }

    static void runD() {
        int stickyCount = intValue;
        if (stickyCount < 0) {
            intValue = 0;
            return;
        }
        int size = LINKED_LIST.size();
        if (stickyCount > size) {
            intValue = size;
        }
    }

    public static void runE() {
        runInt();
    }

    private static void runInt() {
        SharedPreferences preferences = Tools.getSharedPreferences2();
        if (preferences == null) {
            return;
        }
        LinkedList linkedList = LINKED_LIST;
        int savedSize = preferences.getInt("history-size", 0);
        int maxSize = savedSize > Config.historyLimit ? Config.historyLimit : savedSize;
        int tableSize = getG(maxSize);
        boolean[] seenSlots = new boolean[tableSize];
        int slotMask = tableSize - 1;
        for (int index = 0; index < savedSize; index++) {
            String value = preferences.getString("history-" + index, null);
            if (value != null && value.length() != 0) {
                int dataType = preferences.getInt("h-" + index, 1);
                if (dataType == 0) {
                    dataType = 1;
                }
                ClickEditCharAt entry = new ClickEditCharAt(value, dataType, preferences.getString("hi-" + index, "..."));
                int slot = entry.hashCode() & slotMask;
                if (!seenSlots[slot]) {
                    seenSlots[slot] = true;
                } else if (linkedList.indexOf(entry) != -1) {
                    continue;
                }
                linkedList.addLast(entry);
                if (linkedList.size() >= maxSize) {
                    break;
                }
            }
        }
        intValue = preferences.getInt("history-sticked", 0);
        runD();
        runRemoveLast();
    }

    private static int getG(int value) {
        int i2 = value | (value >> 1);
        int i3 = i2 | (i2 >> 2);
        int i4 = i3 | (i3 >> 4);
        int i5 = i4 | (i4 >> 8);
        return (i5 | (i5 >> 16)) + 1;
    }

    static void runCommit() {
        SharedPreferences preferences = Tools.getSharedPreferences2();
        if (preferences == null) {
            return;
        }
        ToolsHelper7 editor = new ToolsHelper7(preferences.edit());
        int index = 0;
        for (ClickEditCharAt entry : (Collection<ClickEditCharAt>) LINKED_LIST) {
            editor.putString("history-" + index, entry.text);
            editor.getPutInt("h-" + index, entry.intValue, 1);
            editor.getPutString("hi-" + index, entry.text2, "...");
            index++;
        }
        editor.getPutInt("history-size", index, 0);
        editor.getPutInt("history-sticked", intValue, 0);
        editor.commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void handleClickEdit(EditText editText) {
        ClickEditHistoryItemAdapter_2 adapter = new ClickEditHistoryItemAdapter_2(Tools.getContext3(), editText instanceof CallbackK0 ? ((CallbackK0) editText).getDataType() : -1);
        if (adapter.getCount() == 0) {
            Tools.handleH1(R.string.history_empty);
            return;
        }
        ClickEditHistoryItemAdapter_2.flag = false;
        View customTitleView = Tools.getView4(DHelper.getF(R.string.history), DHelper.getF(R.string.click_edit));
        customTitleView.setOnClickListener(adapter);
        AlertDialog dialog = KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(customTitleView).setAdapter(adapter, new ClickEditSelectionEndClickListener_2(adapter, editText)).create();
        adapter.alertDialog2 = dialog;
        KeyboardHelper.getAlertDialog(dialog);
    }

    private static void runRemoveLast() {
        LinkedList linkedList = LINKED_LIST;
        int maxSize = Config.historyLimit;
        if (linkedList.size() <= maxSize) {
            return;
        }
        for (int excess = linkedList.size() - maxSize; excess > 0; excess--) {
            linkedList.removeLast();
        }
        runD();
    }

    static class ClickEditSelectionEndClickListener_2 implements DialogInterface.OnClickListener {

        final ClickEditHistoryItemAdapter_2 y0_b2;

        final EditText editText2;

        ClickEditSelectionEndClickListener_2(ClickEditHistoryItemAdapter_2 adapter, EditText editText) {
            this.y0_b2 = adapter;
            this.editText2 = editText;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            String item = this.y0_b2.getItem(which).toString();
            int selectionStart = Math.max(this.editText2.getSelectionStart(), 0);
            int selectionEnd = Math.max(this.editText2.getSelectionEnd(), 0);
            this.editText2.getText().replace(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd), item, 0, item.length());
            EditText editText = this.editText2;
            editText.setSelection(Math.max(editText.getSelectionStart(), this.editText2.getSelectionEnd()));
        }
    }

    /**
     * Adapter of the input-history dialog: lists entries matching a data type, lets the user pin/unpin, delete and
     * annotate entries (edit mode is toggled by tapping the dialog title).
     */
    static class ClickEditHistoryItemAdapter_2 extends BaseAdapter implements View.OnClickListener, View.OnLongClickListener, View.OnFocusChangeListener {

        static boolean flag = false;

        final ArrayList arrayList2;

        final Context context2;

        AlertDialog alertDialog2 = null;

        private boolean windowFocusable = false;

        public ClickEditHistoryItemAdapter_2(Context context, int dataTypeMask) {
            this.context2 = context;
            ClickEditHelper.runD();
            ArrayList rows = new ArrayList();
            this.arrayList2 = rows;
            int pinnedCount = ClickEditHelper.intValue;
            int index = 0;
            for (ClickEditCharAt entry : (Collection<ClickEditCharAt>) ClickEditHelper.LINKED_LIST) {
                if (entry != null && (entry.intValue & dataTypeMask) != 0) {
                    rows.add(new ClickEditHelper2(entry, index < pinnedCount));
                }
                index++;
            }
        }

        private void showNoteEditor(ClickEditCharAt entry, Context context) {
            org.vekendian.nexus.ui.edit.EditText editText = new org.vekendian.nexus.ui.edit.EditText(context);
            editText.setText(getEditableNote(entry.text2));
            AlertDialog dialog = KeyboardHelper.getBuilder2(context).setCustomTitle(Tools.getView3(entry.text)).setView(editText).setPositiveButton(DHelper.getF(R.string.ok), new ClickEditEditTextClickListener_2(this, entry, editText)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
            KeyboardHelper.handleOnShowListener(dialog, new ClickEditEditTextShowListener_2(this, editText));
            KeyboardHelper.applyOnEditorAction(dialog, editText);
        }

        /** The note as shown in the editor; the "..." placeholder means no note. */
        private String getEditableNote(String note) {
            String trimmed = note.trim();
            return "...".equals(trimmed) ? "" : trimmed;
        }

        private void setWindowFocusable(View view, boolean focusable) {
            if (this.windowFocusable == focusable) {
                return;
            }
            AlertDialog dialog = this.alertDialog2;
            if (dialog == null) {
                return;
            }
            Window window = dialog.getWindow();
            if (window == null) {
                return;
            }
            Tools.handleWindowToken(window, view, focusable);
            this.windowFocusable = focusable;
        }

        private void updatePinIcon(ClickEditEditText holder) {
            if (holder.clickEditHelper2.flag) {
                applyPinState(holder, R.drawable.ic_pin_off_white_24dp, org.vekendian.nexus.modules.NexusHost.rowSelectedColor(holder.view2.getContext()));
            } else {
                applyPinState(holder, R.drawable.ic_pin_white_24dp, 0);
            }
        }

        private void applyPinState(ClickEditEditText holder, int iconRes, int backgroundColor) {
            holder.imageView.setImageResource(iconRes);
            holder.view2.setBackgroundColor(backgroundColor);
        }

        /** Stores {@code note} on the history entry equal to {@code entry} and saves the history if it changed. */
        void handleNotifyDataSet(ClickEditCharAt entry, String note, boolean notify) {
            ClickEditCharAt stored = entry;
            Iterator iterator = ClickEditHelper.LINKED_LIST.iterator();
            while (iterator.hasNext()) {
                ClickEditCharAt candidate = (ClickEditCharAt) iterator.next();
                if (entry.equals(candidate)) {
                    stored = candidate;
                    break;
                }
            }
            String trimmed = note.trim();
            if (trimmed.length() == 0) {
                trimmed = "...";
            }
            if (trimmed.equals(stored.text2)) {
                return;
            }
            stored.text2 = trimmed;
            if (entry != stored) {
                entry.text2 = trimmed;
            }
            if (notify) {
                notifyDataSetChanged();
            }
            ClickEditHelper.runCommit();
        }

        @Override
        public int getCount() {
            return this.arrayList2.size();
        }

        @Override
        public Object getItem(int position) {
            return this.arrayList2.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null || !(convertView.getTag() instanceof ClickEditEditText)) {
                convertView = LayoutInflater.from(this.context2).inflate(R.layout.history_item, parent, false);
                ClickEditEditText newHolder = new ClickEditEditText();
                newHolder.textView = (TextView) convertView.findViewById(R.id.value);
                newHolder.textView2 = (TextView) convertView.findViewById(R.id.note);
                org.vekendian.nexus.ui.edit.EditText noteEdit = (org.vekendian.nexus.ui.edit.EditText) convertView.findViewById(R.id.note_edit);
                newHolder.editText2 = noteEdit;
                noteEdit.addTextChangedListener(new ClickEditTextTextWatcher_2(this, newHolder));
                Tools.showMemoryRange(newHolder.editText2, this);
                ImageView pinButton = Config.fitIcon((ImageView) convertView.findViewById(R.id.pin));
                newHolder.imageView = pinButton;
                pinButton.setOnClickListener(this);
                pinButton.setOnLongClickListener(this);
                pinButton.setTag(newHolder);
                ImageView deleteButton = Config.fitIcon((ImageView) convertView.findViewById(R.id.delete));
                newHolder.imageView2 = deleteButton;
                deleteButton.setOnClickListener(this);
                deleteButton.setOnLongClickListener(this);
                deleteButton.setTag(newHolder);
                newHolder.view2 = convertView;
                convertView.setTag(newHolder);
                convertView.setOnLongClickListener(this);
                convertView.setOnClickListener(this);
            }
            ClickEditEditText holder = (ClickEditEditText) convertView.getTag();
            ClickEditHelper2 row = (ClickEditHelper2) this.arrayList2.get(position);
            holder.clickEditHelper2 = row;
            holder.textView.setText(row.y0_c3.text);
            String note = row.y0_c3.text2;
            holder.textView2.setText(note);
            holder.editText2.setText(getEditableNote(note));
            holder.intValue = position;
            boolean editMode = flag;
            holder.textView2.setVisibility(editMode ? View.GONE : View.VISIBLE);
            int editVisibility = editMode ? View.VISIBLE : View.GONE;
            holder.editText2.setVisibility(editVisibility);
            holder.imageView2.setVisibility(editVisibility);
            ((ViewGroup) convertView).setDescendantFocusability(editMode ? ViewGroup.FOCUS_AFTER_DESCENDANTS : ViewGroup.FOCUS_BLOCK_DESCENDANTS);
            updatePinIcon(holder);
            return convertView;
        }

        @Override
        public void onClick(View v) {
            if (v == null) {
                return;
            }
            int id = v.getId();
            if (id == R.id.custom_title) {
                boolean editMode = !flag;
                flag = editMode;
                if (!editMode) {
                    setWindowFocusable(v, false);
                }
                notifyDataSetChanged();
                return;
            }
            ClickEditEditText holder = (ClickEditEditText) v.getTag();
            if (holder == null) {
                return;
            }
            if (id == R.id.delete) {
                deleteEntry(holder);
                return;
            }
            if (id == R.id.pin) {
                ClickEditHelper2 row = holder.clickEditHelper2;
                boolean pinned = !row.flag;
                row.flag = pinned;
                updatePinIcon(holder);
                ClickEditCharAt entry = holder.clickEditHelper2.y0_c3;
                ClickEditHelper.handleAddFirst(entry.text, pinned ? (byte) 1 : (byte) 2, entry.intValue);
                return;
            }
            // A tap on the row itself selects the entry, like a regular list item click.
            int position = holder.intValue;
            AdapterView<?> list = Tools.getParent4(v);
            if (list == null) {
                return;
            }
            AdapterView.OnItemClickListener itemClickListener = list.getOnItemClickListener();
            if (itemClickListener == null) {
                return;
            }
            itemClickListener.onItemClick(list, v, position, getItemId(position));
        }

        private void deleteEntry(ClickEditEditText holder) {
            ClickEditCharAt entry = holder.clickEditHelper2.y0_c3;
            ListIterator iterator = ClickEditHelper.LINKED_LIST.listIterator();
            int index = 0;
            while (iterator.hasNext()) {
                if (((ClickEditCharAt) iterator.next()).equals(entry)) {
                    iterator.remove();
                    int pinnedCount = ClickEditHelper.intValue;
                    if (index < pinnedCount) {
                        ClickEditHelper.intValue = pinnedCount - 1;
                    }
                    this.arrayList2.remove(holder.clickEditHelper2);
                    notifyDataSetChanged();
                    ClickEditHelper.runCommit();
                    return;
                }
                index++;
            }
        }

        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            boolean editMode = flag;
            if (!hasFocus && editMode) {
                return;
            }
            setWindowFocusable(v, hasFocus & editMode);
        }

        @Override
        public boolean onLongClick(View v) {
            if (flag || v == null) {
                return false;
            }
            Object tag = v.getTag();
            if (!(tag instanceof ClickEditEditText)) {
                return false;
            }
            showNoteEditor(((ClickEditEditText) tag).clickEditHelper2.y0_c3, v.getContext());
            return true;
        }

        static class ClickEditEditTextClickListener_2 implements DialogInterface.OnClickListener {

            final ClickEditCharAt y0_c2;

            final org.vekendian.nexus.ui.edit.EditText editText2;

            final ClickEditHistoryItemAdapter_2 y0_b2;

            ClickEditEditTextClickListener_2(ClickEditHistoryItemAdapter_2 adapter, ClickEditCharAt entry, org.vekendian.nexus.ui.edit.EditText editText) {
                this.y0_b2 = adapter;
                this.y0_c2 = entry;
                this.editText2 = editText;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                this.y0_b2.handleNotifyDataSet(this.y0_c2, this.editText2.getText().toString(), true);
            }
        }

        static class ClickEditEditTextShowListener_2 implements DialogInterface.OnShowListener {

            final org.vekendian.nexus.ui.edit.EditText editText2;

            final ClickEditHistoryItemAdapter_2 y0_b2;

            ClickEditEditTextShowListener_2(ClickEditHistoryItemAdapter_2 adapter, org.vekendian.nexus.ui.edit.EditText editText) {
                this.y0_b2 = adapter;
                this.editText2 = editText;
            }

            @Override
            public void onShow(DialogInterface dialog) {
                Tools.handleEditText(this.editText2);
                this.editText2.requestFocus();
            }
        }

        static class ClickEditTextTextWatcher_2 implements TextWatcher {

            final ClickEditEditText y0_b_e2;

            final ClickEditHistoryItemAdapter_2 y0_b2;

            ClickEditTextTextWatcher_2(ClickEditHistoryItemAdapter_2 adapter, ClickEditEditText holder) {
                this.y0_b2 = adapter;
                this.y0_b_e2 = holder;
            }

            @Override
            public void afterTextChanged(Editable s) {
                ClickEditEditText holder = this.y0_b_e2;
                ClickEditHelper2 row = holder.clickEditHelper2;
                if (row == null) {
                    return;
                }
                this.y0_b2.handleNotifyDataSet(row.y0_c3, holder.editText2.getText().toString(), false);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        }

    }

}
