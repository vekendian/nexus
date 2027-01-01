package org.vekendian.nexus.ui.listener;

import android.view.View;

import org.vekendian.nexus.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.TextView;

import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


public class Goto1ClickListener extends ToolsClickListener {
    public Goto1ClickListener() {
        super(R.string.goto1, R.drawable.ic_forward_white_24dp);
    }

    @Override
    public void onClick(View v) {
        new Goto1ServiceGotoClickListener_2(null).onClick(v);
    }

    /** "Go to" dialog of the memory editor: accepts an address expression (hex, offsets, library name) and jumps there. */
    public static class Goto1ServiceGotoClickListener_2 implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnShowListener {

        private static String lastAddressText = "";

        private AlertDialog gotoDialog;

        private EditText addressEdit;

        private Goto1ServiceGotoClickListener_2() {
        }

        Goto1ServiceGotoClickListener_2(Goto1Helper_2 unused) {
            this();
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which == -1) {
                onClick(((AlertDialog) dialog).getButton(which));
            }
        }

        @Override
        public void onClick(View v) {
            if (v == null || v.getTag() instanceof ToolsClickListener) {
                showDialog();
                return;
            }
            if (v.getId() == R.id.history) {
                Tools.handleClass(gotoDialog);
                MainService.instance.historyEmptyClickListener.runCancel();
                return;
            }
            if (v.getId() == R.id.addr) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                        .setMessage(DHelper.getF(R.string.examples) + ":\nBAFE890\nBAFE890+3F0\nBAFE890-A40\nBAFE890+FE-CD7+44-3E\n\nlibc.so\nlibc.so+E0\nlibc.so-32C")
                        .setPositiveButton(DHelper.getF(R.string.help), SettingsListAdapter.getHelpClickListener())
                        .setNegativeButton(DHelper.getF(R.string.cancel), null));
                return;
            }
            try {
                EditText edit = addressEdit;
                if (edit != null) {
                    String address = ErrorClickListener.getCharAt(edit.getText().toString().trim());
                    ClickEditHelper.handleB(address, 1);
                    MainService.instance.handleEndsWith(null, address, Tools.getN1(R.string.from_goto));
                }
                Tools.handleClass(gotoDialog);
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, addressEdit);
            }
        }

        private void showDialog() {
            View layout = TabIndicatorHoloInflater.getInflate(R.layout.service_goto, null);
            TextView examplesLabel = (TextView) layout.findViewById(R.id.addr);
            Tools.handleIcInformationWhite(examplesLabel);
            examplesLabel.setOnClickListener(this);
            EditText addressInput = (EditText) layout.findViewById(R.id.mem_edit_addr);
            addressEdit = addressInput;
            RegionList regionList = (RegionList) layout.findViewById(R.id.region_from);
            regionList.setTag(addressInput);
            Goto1RegionListClickListener_2 regionButtonListener = new Goto1RegionListClickListener_2(this, regionList);
            layout.findViewById(R.id.cd).setOnClickListener(regionButtonListener);
            layout.findViewById(R.id.cb).setOnClickListener(regionButtonListener);
            layout.findViewById(R.id.ps).setOnClickListener(regionButtonListener);
            layout.findViewById(R.id.xa).setOnClickListener(regionButtonListener);
            layout.findViewById(R.id.history).setOnClickListener(this);
            addressInput.setText(lastAddressText);
            addressInput.setDataType(1);
            AlertDialog dialog = KeyboardHelper.getBuilder()
                    .setView(InternalKeyboard.getView2(layout))
                    .setPositiveButton(DHelper.getF(R.string.goto1), this)
                    .setNegativeButton(DHelper.getF(R.string.cancel), null)
                    .create();
            gotoDialog = dialog;
            KeyboardHelper.handleOnDismissListener(dialog, this);
            KeyboardHelper.handleOnShowListener(dialog, this);
            KeyboardHelper.applyOnEditorAction(dialog, addressInput);
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            EditText edit = addressEdit;
            if (edit != null) {
                lastAddressText = edit.getText().toString().trim();
            }
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.isRequestFocus(dialog, -1, null, this, addressEdit);
        }

        static abstract class Goto1Helper_2 {
        }

        /** Quick region buttons of the go-to dialog (Cd, Cb, Ps, Xa): fill the address field with the start of that memory range. */
        static class Goto1RegionListClickListener_2 implements View.OnClickListener {

            final RegionList regionList2;

            final Goto1ServiceGotoClickListener_2 u0_b2;

            Goto1RegionListClickListener_2(Goto1ServiceGotoClickListener_2 gotoDialog, RegionList regionList) {
                this.u0_b2 = gotoDialog;
                this.regionList2 = regionList;
            }

            @Override
            public void onClick(View v) {
                int id = v.getId();
                int rangeMask;
                if (id == R.id.cb) {
                    rangeMask = 16;
                } else if (id == R.id.ps) {
                    rangeMask = 262144;
                } else if (id == R.id.xa) {
                    rangeMask = 16384;
                } else {
                    rangeMask = 8;
                }
                RegionList regionList = this.regionList2;
                regionList.handleNoRegions(regionList, rangeMask);
            }
        }

    }

}
