package org.vekendian.nexus.saf;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/**
 * Bold text for everything Nexus draws.
 *
 * <p>The theme carries {@code android:textViewStyle} so new views arrive bold,
 * but a dialog built from GameGuardian's own layouts is inflated before any of
 * Nexus's code runs and many of its views name a textAppearance of their own.
 * Walking the tree once, at the moment a Nexus-owned screen is shown, is the
 * only way to make the whole surface agree.
 *
 * <p>{@link Typeface#BOLD} is applied to the family the view already has, so a
 * monospace field stays monospace and only its weight changes.
 */
final class Bold {

    private Bold() {
    }

    static void apply(View root) {
        walk(root);
    }

    private static void walk(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof TextView) {
            TextView text = (TextView) view;
            text.setTypeface(text.getTypeface(), Typeface.BOLD);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                walk(group.getChildAt(i));
            }
        }
    }
}
