package org.vekendian.nexus.ui.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

import java.util.ArrayList;
import java.util.List;

/** List-backed menu for the custom action mode bar. */
public class ActionBarMenu implements Menu {

    private final Context context;
    protected final Resources resources;
    private boolean qwertyMode;
    private final ArrayList<ActionBarMenuItem> items = new ArrayList<>();

    public ActionBarMenu(Context context) {
        this.context = context;
        resources = context.getResources();
    }

    private int indexOfItemId(int id) {
        int size = items.size();
        for (int index = 0; index < size; index++) {
            if (items.get(index).getItemId() == id) return index;
        }
        return -1;
    }

    private ActionBarMenuItem findItemByShortcut(int keyCode, KeyEvent event) {
        for (ActionBarMenuItem item : items) {
            char shortcut = qwertyMode ? item.getAlphabeticShortcut() : item.getNumericShortcut();
            if (keyCode == shortcut) return item;
        }
        return null;
    }

    @Override
    public MenuItem add(int titleRes) {
        return add(0, 0, 0, titleRes);
    }

    @Override
    public MenuItem add(int groupId, int itemId, int order, int titleRes) {
        return add(groupId, itemId, order, resources.getString(titleRes));
    }

    /** Inserts the item at position {@code order}. */
    @Override
    public MenuItem add(int groupId, int itemId, int order, CharSequence title) {
        ActionBarMenuItem item = new ActionBarMenuItem(context(), groupId, itemId, 0, order, title);
        items.add(order, item);
        return item;
    }

    @Override
    public MenuItem add(CharSequence title) {
        return add(0, 0, 0, title);
    }

    @Override
    public int addIntentOptions(int groupId, int itemId, int order, ComponentName caller, Intent[] specifics, Intent intent, int flags, MenuItem[] outSpecificItems) {
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> resolveInfos = packageManager.queryIntentActivityOptions(caller, specifics, intent, 0);
        int size = resolveInfos != null ? resolveInfos.size() : 0;
        if ((flags & Menu.FLAG_APPEND_TO_GROUP) == 0) {
            removeGroup(groupId);
        }
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = resolveInfos.get(i);
            int specificIndex = resolveInfo.specificIndex;
            Intent itemIntent = new Intent(specificIndex < 0 ? intent : specifics[specificIndex]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            itemIntent.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem item = add(groupId, itemId, order, resolveInfo.loadLabel(packageManager))
                    .setIcon(resolveInfo.loadIcon(packageManager))
                    .setIntent(itemIntent);
            if (outSpecificItems != null && specificIndex >= 0) {
                outSpecificItems[specificIndex] = item;
            }
        }
        return size;
    }

    @Override
    public SubMenu addSubMenu(int titleRes) {
        return addSubMenu(0, 0, 0, resources.getString(titleRes));
    }

    @Override
    public SubMenu addSubMenu(int groupId, int itemId, int order, int titleRes) {
        return addSubMenu(groupId, itemId, order, resources.getString(titleRes));
    }

    @Override
    public SubMenu addSubMenu(int groupId, int itemId, int order, CharSequence title) {
        return new ActionBarSubMenu(context, this, add(groupId, itemId, order, title));
    }

    @Override
    public SubMenu addSubMenu(CharSequence title) {
        return addSubMenu(0, 0, 0, title);
    }

    public Context context() { return context; }

    @Override
    public void clear() {
        items.clear();
        items.trimToSize();
    }

    @Override
    public void close() {
    }

    @Override
    public MenuItem findItem(int id) {
        int index = indexOfItemId(id);
        if (index < 0) return null;
        return items.get(index);
    }

    @Override
    public MenuItem getItem(int index) {
        return items.get(index);
    }

    @Override
    public boolean hasVisibleItems() {
        for (ActionBarMenuItem item : items)
            if (item.isVisible()) return true;
        return false;
    }

    @Override
    public boolean isShortcutKey(int keyCode, KeyEvent event) {
        return findItemByShortcut(keyCode, event) != null;
    }

    @Override
    public boolean performIdentifierAction(int id, int flags) {
        int index = indexOfItemId(id);
        if (index < 0) return false;
        return items.get(index).invoke();
    }

    @Override
    public boolean performShortcut(int keyCode, KeyEvent event, int flags) {
        ActionBarMenuItem item = findItemByShortcut(keyCode, event);
        if (item == null) return false;
        return item.invoke();
    }

    @Override
    public void removeGroup(int groupId) {
        for (int index = items.size() - 1; index >= 0; index--)
            if (items.get(index).getGroupId() == groupId) items.remove(index);
    }

    /** Note: an unknown id makes {@code remove(-1)} throw, as in the original. */
    @Override
    public void removeItem(int id) {
        items.remove(indexOfItemId(id));
    }

    @Override
    public void setGroupCheckable(int groupId, boolean checkable, boolean exclusive) {
        for (ActionBarMenuItem item : items) {
            if (item.getGroupId() != groupId) continue;
            item.setCheckable(checkable);
            item.exclusiveCheckable(exclusive);
        }
    }

    @Override
    public void setGroupEnabled(int groupId, boolean enabled) {
        for (ActionBarMenuItem item : items)
            if (item.getGroupId() == groupId) item.setEnabled(enabled);
    }

    @Override
    public void setGroupVisible(int groupId, boolean visible) {
        for (ActionBarMenuItem item : items)
            if (item.getGroupId() == groupId) item.setVisible(visible);
    }

    @Override
    public void setQwertyMode(boolean isQwerty) {
        qwertyMode = isQwerty;
    }

    @Override
    public int size() {
        return items.size();
    }
}
