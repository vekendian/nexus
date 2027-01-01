package org.vekendian.nexus.util;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;


import java.lang.ref.WeakReference;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.widget.ToolbarButton;


/**
 * Base class for a titled toolbar action with an optional icon. Each action may own a bit in a
 * persisted "used features" bitmap (3 x 64 bits, prefs keys "m-0".."m-2") that is set on first use.
 */
public abstract class ToolsClickListener implements View.OnClickListener {

    public static final long[] LONG_ARRAY = new long[3];

    protected String text7;

    private int iconResId;

    private WeakReference cachedIcon;

    private int usageBit;

    public ToolsClickListener(int titleResId, int iconResId) {
        this.iconResId = 0;
        this.cachedIcon = new WeakReference(null);
        this.usageBit = -1;
        this.text7 = DHelper.getF(titleResId);
        this.iconResId = iconResId;
    }

    public ToolsClickListener(String title) {
        this.iconResId = 0;
        this.cachedIcon = new WeakReference(null);
        this.usageBit = -1;
        this.text7 = title;
    }

    /** Reads and removes the persisted usage bitmap, returning it as "&mN=hex" query fragments. */
    public static String getCommit() {
        SharedPreferences prefs = Tools.getSharedPreferences2();
        SharedPreferences.Editor editor = prefs.edit();
        StringBuilder query = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            String key = "m-" + i;
            long bits = prefs.getLong(key, 0L);
            editor.remove(key);
            if (bits != 0) {
                query.append("&m");
                query.append(i);
                query.append('=');
                query.append(Long.toHexString(bits));
            }
        }
        editor.commit();
        return query.toString();
    }

    private static void saveUsageBits() {
        ToolsHelper7 editor = new ToolsHelper7();
        for (int i = 0; i < 3; i++) {
            editor.getPutLong("m-" + i, LONG_ARRAY[i], 0L);
        }
        editor.commit();
    }

    public final ImageView getImageView() {
        return applyOnLongClick(false);
    }

    public ImageView applyOnLongClick(boolean trackUsage) {
        ToolbarButton toolbarButton = new ToolbarButton(Tools.getContext2());
        toolbarButton.setIconResource(iconResId);
        toolbarButton.setOnClickListener(trackUsage ? new ToolsClickClickListener_2(this) : this);
        toolbarButton.setTag(this);
        return toolbarButton;
    }

    public Drawable getDrawable2() {
        if (iconResId == 0) {
            return null;
        }
        Drawable cached = (Drawable) cachedIcon.get();
        if (cached != null) {
            return cached;
        }
        Drawable icon = Tools.getDrawable2(iconResId);
        cachedIcon = new WeakReference(icon);
        return icon;
    }

    /** Marks this action as used (persisting the bitmap on first use), then performs the click. */
    public void handleOnClick2(View view) {
        int word;
        int bitIndex = usageBit;
        if (bitIndex != -1 && (word = bitIndex / 64) >= 0 && word < 3) {
            long mask = 1L << (bitIndex % 64);
            long[] usedBits = LONG_ARRAY;
            long bits = usedBits[word];
            if ((bits & mask) == 0) {
                usedBits[word] = mask | bits;
                saveUsageBits();
            }
        }
        onClick(view);
    }

    public void handleG(int group, int index) {
        usageBit = (group * 64) + index;
    }

    @Override
    public abstract void onClick(View v);

    public String toString() {
        return text7;
    }

    /** Click listener that routes clicks through the usage-tracking path of a toolbar action. */
    static class ToolsClickClickListener_2 implements View.OnClickListener {

        final ToolsClickListener p1Var2;

        ToolsClickClickListener_2(ToolsClickListener action) {
            this.p1Var2 = action;
        }

        @Override
        public void onClick(View v) {
            p1Var2.handleOnClick2(v);
        }
    }

}
