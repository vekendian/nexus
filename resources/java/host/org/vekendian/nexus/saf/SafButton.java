package org.vekendian.nexus.saf;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/**
 * The execute dialog's SAF button.
 *
 * <p>It does not open the picker itself. GameGuardian's activities are
 * {@code singleInstance}, so {@code startActivityForResult} from one can never
 * deliver a result; {@link org.vekendian.nexus.ScriptPicker} is the standard
 * launch-mode proxy that opens the picker on its own behalf. This listener only
 * starts that proxy, which is why it has no result plumbing to get wrong.
 */
public final class SafButton implements View.OnClickListener {

    /** Named rather than referenced: the proxy is hand-written smali. */
    private static final String PICKER = "org.vekendian.nexus.ScriptPicker";

    public void onClick(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setClassName(context, PICKER);
            // The dialog's context is the activity, but a themed dialog can
            // hand back a wrapper; the flag makes a non-activity context work
            // and is harmless from an activity.
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Throwable t) {
            // No picker to open is a broken build, not something to crash the
            // dialog for.
            android.util.Log.e("NexusSaf", "cannot start ScriptPicker", t);
        }
    }
}
