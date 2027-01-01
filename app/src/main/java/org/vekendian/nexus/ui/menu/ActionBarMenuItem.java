package org.vekendian.nexus.ui.menu;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public class ActionBarMenuItem implements MenuItem {

    private static final int CHECKABLE = 1;
    private static final int CHECKED = 1 << 1;
    private static final int EXCLUSIVE = 1 << 2;
    private static final int HIDDEN = 1 << 3;
    private static final int ENABLED = 1 << 4;

    private final Context context;
    private final int itemId;
    private final int groupId;
    private final int order;
    private CharSequence title;
    private CharSequence condensedTitle;
    private Intent intent;
    private char numericShortcut;
    private char alphabeticShortcut;
    private Drawable icon;
    private OnMenuItemClickListener clickListener;
    private int state = ENABLED;

    public ActionBarMenuItem(Context context, int groupId, int itemId, int ordering, int order, CharSequence title) {
        this.context = context;
        this.itemId = itemId;
        this.groupId = groupId;
        this.order = order;
        this.title = title;
    }

    public boolean invoke() {
        OnMenuItemClickListener listener = clickListener;
        if (listener != null && listener.onMenuItemClick(this)) return true;
        Intent actionIntent = intent;
        if (actionIntent == null) return false;
        context.startActivity(actionIntent);
        return true;
    }

    ActionBarMenuItem exclusiveCheckable(boolean exclusive) {
        setState(EXCLUSIVE, exclusive);
        return this;
    }

    private void setState(int flag, boolean value) {
        state = (state & ~flag) | (value ? flag : 0);
    }

    @Override
    public boolean collapseActionView() {
        return false;
    }

    @Override
    public boolean expandActionView() {
        return false;
    }

    @Override
    public ActionProvider getActionProvider() {
        return null;
    }

    @Override
    public View getActionView() {
        return null;
    }

    @Override
    public char getAlphabeticShortcut() {
        return alphabeticShortcut;
    }

    @Override
    public int getGroupId() {
        return groupId;
    }

    @Override
    public Drawable getIcon() {
        return icon;
    }

    @Override
    public Intent getIntent() {
        return intent;
    }

    @Override
    public int getItemId() {
        return itemId;
    }

    @Override
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override
    public char getNumericShortcut() {
        return numericShortcut;
    }

    @Override
    public int getOrder() {
        return order;
    }

    @Override
    public SubMenu getSubMenu() {
        return null;
    }

    @Override
    public CharSequence getTitle() {
        return title;
    }

    @Override
    public CharSequence getTitleCondensed() {
        return condensedTitle;
    }

    @Override
    public boolean hasSubMenu() {
        return false;
    }

    @Override
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override
    public boolean isCheckable() {
        return (state & CHECKABLE) != 0;
    }

    @Override
    public boolean isChecked() {
        return (state & CHECKED) != 0;
    }

    @Override
    public boolean isEnabled() {
        return (state & ENABLED) != 0;
    }

    @Override
    public boolean isVisible() {
        return (state & HIDDEN) == 0;
    }

    @Override
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuItem setActionView(int resId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuItem setAlphabeticShortcut(char alphaChar) {
        alphabeticShortcut = alphaChar;
        return this;
    }

    @Override
    public MenuItem setCheckable(boolean checkable) {
        setState(CHECKABLE, checkable);
        return this;
    }

    @Override
    public MenuItem setChecked(boolean checked) {
        setState(CHECKED, checked);
        return this;
    }

    @Override
    public MenuItem setEnabled(boolean enabled) {
        setState(ENABLED, enabled);
        return this;
    }

    @Override
    public MenuItem setIcon(int iconRes) {
        try {
            icon = context.getDrawable(iconRes);
        } catch (Throwable unused) {
        }
        return this;
    }

    @Override
    public MenuItem setIcon(Drawable icon) {
        this.icon = icon;
        return this;
    }

    @Override
    public MenuItem setIntent(Intent intent) {
        this.intent = intent;
        return this;
    }

    @Override
    public MenuItem setNumericShortcut(char numericChar) {
        numericShortcut = numericChar;
        return this;
    }

    @Override
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener listener) {
        return this;
    }

    @Override
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItemClickListener) {
        clickListener = menuItemClickListener;
        return this;
    }

    @Override
    public MenuItem setShortcut(char numericChar, char alphaChar) {
        numericShortcut = numericChar;
        alphabeticShortcut = alphaChar;
        return this;
    }

    @Override
    public void setShowAsAction(int actionEnum) {
    }

    @Override
    public MenuItem setShowAsActionFlags(int actionEnum) {
        setShowAsAction(actionEnum);
        return this;
    }

    @Override
    public MenuItem setTitle(int titleRes) {
        return setTitle(context.getString(titleRes));
    }

    @Override
    public MenuItem setTitle(CharSequence title) {
        this.title = title;
        return this;
    }

    @Override
    public MenuItem setTitleCondensed(CharSequence title) {
        condensedTitle = title;
        return this;
    }

    @Override
    public MenuItem setVisible(boolean visible) {
        // Keep the original menu state transition for callers that depend on it.
        state = (state & HIDDEN) | (visible ? 0 : HIDDEN);
        return this;
    }
}
