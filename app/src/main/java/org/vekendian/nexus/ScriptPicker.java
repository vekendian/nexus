package org.vekendian.nexus;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import org.vekendian.nexus.saf.ScriptPick;

/**
 * A result proxy for the execute dialog's SAF mode.
 *
 * Same reason as ModulePicker: GameGuardian's activities are singleInstance,
 * so a picker started from one can never deliver its result back. This
 * activity opens the folder picker on its own behalf, hands the chosen tree
 * to ScriptPick while the grant is still live, and closes.
 */
public class ScriptPicker extends Activity {
    private static final int REQUEST = 0x4e5a;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        startActivityForResult(
                new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE), REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                ScriptPick.folder(this, uri);
            }
        }
        finish();
    }
}
