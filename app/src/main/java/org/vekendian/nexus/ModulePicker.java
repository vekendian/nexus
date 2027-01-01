package org.vekendian.nexus;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import org.vekendian.nexus.modules.NexusHost;

/**
 * A result proxy for the extension picker.
 *
 * GameGuardian's activities are both launchMode="singleInstance", so a picker
 * started from them can never deliver its result back. This standard-launch
 * activity calls startActivityForResult() on itself, parks the chosen Uri in
 * the module system, and finishes. The host drains it on the next onPostResume.
 */
public class ModulePicker extends Activity {
    private static final int REQUEST = 0x4e58;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[] {
                "application/octet-stream",
                "application/vnd.android.dex-archive",
                "text/plain",
                "application/x-lua",
                "application/java-archive",
                "application/zip"
        });
        startActivityForResult(intent, REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Log.e("NexusPick", "onActivityResult req=" + requestCode
                + " res=" + resultCode + " data=" + data);
        if (requestCode == REQUEST && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                NexusHost.parkFromActivity(this, uri);
                Log.e("NexusPick", "parked ".concat(uri.toString()));
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
        finish();
    }
}
