package org.vekendian.nexus.modules;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import org.vekendian.nexus.api.ModuleInfo;

/**
 * Inflates nexus_extension_card.xml and fills it in.
 *
 * <p>Card v2: type tile, title + version chip, meta (type · file · size ·
 * autostart · deps), the author's own description, and a status pill whose
 * text/colour come from the module state — status and description are
 * separate lines now, so running a module no longer hides what it is.
 * Tapping the card (or long-pressing it) opens the detail dialog; the
 * remove control keeps its confirm dialog.
 */
final class ModuleCards {

    private ModuleCards() {
    }

    static void bind(LayoutInflater inflater, ViewGroup parent, int[] r,
                     String title, String meta, String desc,
                     String statusText, int statusColor, String versionText,
                     int iconRes, final ModuleInfo module) {
        View card;
        try {
            card = inflater.inflate(r[2], parent, false);
        } catch (Throwable t) {
            NexusHost.log("card inflate failed: " + ModuleLoader.describe(t));
            return;
        }
        if (card == null) {
            return;
        }
        parent.addView(card);
        setText(card, r[3], title);
        setText(card, r[4], meta);
        TextView descView = textView(card, r[5]);
        if (descView != null) {
            descView.setText(desc == null ? "" : desc);
            descView.setVisibility(desc == null || desc.length() == 0
                    ? View.GONE : View.VISIBLE);
        }
        TextView status = textViewByName(card, "nexus_extension_status");
        if (status != null) {
            status.setText(statusText == null ? "" : statusText);
            if (statusColor != 0) {
                status.setTextColor(statusColor);
            }
            status.setVisibility(statusText == null || statusText.length() == 0
                    ? View.GONE : View.VISIBLE);
        }
        TextView version = textViewByName(card, "nexus_extension_version");
        if (version != null) {
            version.setText(versionText == null ? "" : versionText);
            version.setVisibility(versionText == null || versionText.length() == 0
                    ? View.GONE : View.VISIBLE);
        }
        ImageView icon = imageViewByName(card, "nexus_extension_icon");
        if (icon != null && iconRes != 0) {
            icon.setImageResource(iconRes);
        }
        if (module != null) {
            card.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    NexusHost.onModuleClicked(module);
                }
            });
            card.setOnLongClickListener(new View.OnLongClickListener() {
                public boolean onLongClick(View v) {
                    NexusHost.onModuleClicked(module);
                    return true;
                }
            });
        }

        View del = card.findViewById(r[6]);
        if (module == null) {
            if (del != null) {
                del.setVisibility(View.GONE);
            }
            return;
        }
        if (del != null) {
            del.setContentDescription("Remove " + (title == null ? "module" : title));
            del.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    NexusHost.onRemoveClicked(module);
                }
            });
        }
    }

    private static TextView textView(View card, int id) {
        if (id == 0) {
            return null;
        }
        View v = card.findViewById(id);
        return v instanceof TextView ? (TextView) v : null;
    }

    private static TextView textViewByName(View card, String name) {
        int id = NexusHost.resourceId(card.getContext(), name, "id");
        return id == 0 ? null : textView(card, id);
    }

    private static ImageView imageViewByName(View card, String name) {
        int id = NexusHost.resourceId(card.getContext(), name, "id");
        if (id == 0) {
            return null;
        }
        View v = card.findViewById(id);
        return v instanceof ImageView ? (ImageView) v : null;
    }

    private static void setText(View card, int id, String text) {
        TextView view = textView(card, id);
        if (view != null && text != null) {
            view.setText(text);
        }
    }
}
