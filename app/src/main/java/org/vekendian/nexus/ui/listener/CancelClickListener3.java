package org.vekendian.nexus.ui.listener;

import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


/** "Typical values" button of path dialogs: offers a list of labelled paths and puts the chosen one into the tagged EditText. */
public class CancelClickListener3 implements View.OnClickListener, DialogInterface.OnClickListener {

    private final String[] labels;

    private final String[] paths;

    private EditText targetEdit;

    public CancelClickListener3(String[] labels, String[] paths) {
        this.labels = labels;
        this.paths = paths;
        if (labels.length != paths.length) {
            throw new IllegalArgumentException("Params must be with same length: " + labels.length + " != " + paths.length);
        }
    }

    public static void handleExternalStorage(Button button, EditText targetEdit) {
        String internalPath;
        String externalPath = "error";
        try {
            internalPath = Tools.getContext2().getFilesDir().getAbsolutePath();
        } catch (Throwable e) {
            WriteHelper.getS("Failed get files dir", e);
            internalPath = "error";
        }
        try {
            externalPath = Tools.getContext2().getExternalFilesDir(null).getAbsolutePath();
        } catch (Throwable e) {
            WriteHelper.getS("Failed get ext files dir", e);
        }
        button.setOnClickListener(new CancelClickListener3(new String[]{DHelper.getF(R.string.internal_storage), DHelper.getF(R.string.external_storage)}, new String[]{internalPath, externalPath}));
        button.setTag(targetEdit);
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which < 0 || which >= paths.length) {
            WriteHelper.getS("Bad index: " + which + " for " + paths.length, new IndexOutOfBoundsException());
            return;
        }
        EditText edit = targetEdit;
        if (edit == null) {
            WriteHelper.getS("Unkwnon edit", new NullPointerException());
            return;
        }
        edit.setText(paths[which]);
    }

    @Override
    public void onClick(View v) {
        if (v == null) {
            WriteHelper.getS("Unkwnon view", new NullPointerException());
            return;
        }
        Object tag = v.getTag();
        if (!(tag instanceof EditText)) {
            WriteHelper.getS("Unkwnon tag: " + tag, new IllegalArgumentException());
            return;
        }
        targetEdit = (EditText) tag;
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                .setCustomTitle(Tools.getView2(R.string.typical_values))
                .setItems(labels, this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null));
    }
}
