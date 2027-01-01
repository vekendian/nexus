package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import org.vekendian.nexus.R;

import java.util.Locale;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.listener.ErrorClickListener;
import org.vekendian.nexus.widget.LinearLayout;


/** Search range selector: all memory, an explicit from/to range, or nearby an address. */
public class MemoryRange extends LinearLayout implements View.OnClickListener {

    private Runnable typeChangeListener;

    private int rangeType;

    private Button rangeButton;

    private View rangeRow;

    private EditText fromEdit;

    private EditText toEdit;

    private View nearbyRow;
    private EditText addressEdit;
    private CheckBox beforeCheck;
    private CheckBox afterCheck;
    private EditText distanceEdit;

    public MemoryRange(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.typeChangeListener = null;
        this.rangeType = 0;
        this.rangeButton = null;
    }

    /**
     * Parses the hex address of a range bound (0 = from, otherwise to). A "?" wildcard in the
     * from field expands to 0 (from) or F (to). Saves the inputs to the edit history.
     */
    public static long getText2(int bound, EditText fromEdit, String defaultFrom, EditText boundEdit, String defaultTo) {
        if (bound == 0) {
            boundEdit = fromEdit;
        }
        String text = ErrorClickListener.getCharAt(boundEdit.getText().toString().trim());
        if (text.length() == 0) {
            if (bound != 0) {
                defaultFrom = defaultTo;
            }
            text = defaultFrom;
        }
        String fromText = ErrorClickListener.getCharAt(fromEdit.getText().toString().trim());
        boolean hasWildcard = fromText.contains("?");
        if (hasWildcard) {
            text = fromText.replace("?", bound == 0 ? "0" : "F");
            if (bound != 0) {
                boundEdit.setText(text);
            }
        }
        try {
            long address = TextHelper.getR(text, 16);
            if (bound == 0 && hasWildcard) {
                ClickEditHelper.handleB(fromText, 1);
            }
            ClickEditHelper.handleB(text, 1);
            return address;
        } catch (NumberFormatException e) {
            boundEdit.requestFocus();
            throw e;
        }
    }

    private void updateTypeViews() {
        int type = this.rangeType;
        int labelRes;
        if (type == 1)
            labelRes = R.string.only_memory;
        else
            labelRes = type == 2 ? R.string.nearby : R.string.all_memory;
        this.rangeButton.setText(DHelper.getF(labelRes));
        this.rangeRow.setVisibility(type == 1 ? 0 : 8);
        this.nearbyRow.setVisibility(type == 2 ? 0 : 8);
    }

    /** Returns the from (bound 0) or to address of the selected range type, persisting it to Config. */
    public long getText3(int bound) {
        int type = this.rangeType;
        if (type == 1) {
            long rangeAddress = getText2(bound, this.fromEdit, "0", this.toEdit, "-1");
            if (bound == 0) {
                Config.memoryFrom = rangeAddress;
            } else {
                Config.memoryTo = rangeAddress;
            }
            Config.save();
            return rangeAddress;
        }
        if (type != 2) {
            return bound == 0 ? 0L : -1L;
        }
        String addressText = ErrorClickListener.getCharAt(this.addressEdit.getText().toString().trim());
        try {
            long nearbyAddress = TextHelper.getR(addressText, 16);
            ClickEditHelper.handleB(addressText, 1);
            if (!(bound == 0 ? this.beforeCheck : this.afterCheck).isChecked()) {
                return nearbyAddress;
            }
            String distanceText = ErrorClickListener.getCharAt(this.distanceEdit.getText().toString().trim());
            try {
                long distance = TextHelper.getR(distanceText, 16);
                ClickEditHelper.handleB(distanceText, 1);
                Config.nearbyDistance = distance;
                Config.save();
                if (bound == 0) {
                    distance = -distance;
                }
                return nearbyAddress + distance;
            } catch (NumberFormatException e) {
                this.distanceEdit.requestFocus();
                throw e;
            }
        } catch (NumberFormatException e) {
            this.addressEdit.requestFocus();
            throw e;
        }
    }

    public void showMemoryRange() {
        if (this.rangeButton != null) {
            return;
        }
        TabIndicatorHoloInflater.getInflate(R.layout.memory_range, this);
        this.rangeButton = (Button) findViewById(R.id.range);
        this.rangeRow = findViewById(R.id.range_row);
        this.fromEdit = (EditText) findViewById(R.id.memory_from);
        this.fromEdit.setDataType(1);
        findViewById(R.id.region_from).setTag(this.fromEdit);
        this.toEdit = (EditText) findViewById(R.id.memory_to);
        this.toEdit.setDataType(1);
        findViewById(R.id.region_to).setTag(this.toEdit);
        this.fromEdit.setText(NumberNameHelper.getG(Config.memoryFrom, 4));
        this.toEdit.setText(NumberNameHelper.getG(Config.memoryTo, 4));
        this.nearbyRow = findViewById(R.id.nearby_row);
        this.addressEdit = (EditText) findViewById(R.id.address);
        this.addressEdit.setDataType(1);
        this.beforeCheck = (CheckBox) findViewById(R.id.before);
        this.afterCheck = (CheckBox) findViewById(R.id.after);
        this.distanceEdit = (EditText) findViewById(R.id.distance);
        this.distanceEdit.setDataType(1);
        this.distanceEdit.setText(Long.toHexString(Config.nearbyDistance).toUpperCase(Locale.US));
        this.rangeButton.setOnClickListener(this);
        InternalKeyboard.handleView(this.fromEdit, 1);
        updateTypeViews();
    }

    public int getType() {
        return this.rangeType;
    }

    @Override
    public void onClick(View v) {
        setType((this.rangeType + 1) % 3);
    }

    public void setAddress(String text) {
        this.addressEdit.setText(text);
    }

    public void setType(int type) {
        int oldType = this.rangeType;
        this.rangeType = type;
        updateTypeViews();
        Runnable listener = this.typeChangeListener;
        if (oldType == type || listener == null)
            return;
        listener.run();
    }

    public void setTypeChangeListener(Runnable listener) {
        this.typeChangeListener = listener;
    }
}
