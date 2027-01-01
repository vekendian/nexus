package org.vekendian.nexus.ui.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/** Header and owning item for a submenu of the custom action mode bar. */
public class ActionBarSubMenu extends ActionBarMenu implements SubMenu {

    private final MenuItem ownerItem;
    private final ActionBarMenu parentMenu;
    private CharSequence headerTitle = "";
    private Drawable headerIcon;
    private Drawable icon;
    private View headerView;

    public ActionBarSubMenu(Context context, ActionBarMenu parentMenu, MenuItem ownerItem) {
        super(context);
        this.parentMenu = parentMenu;
        this.ownerItem = ownerItem;
    }

    @Override
    public void clearHeader() {
        headerView = null;
        headerTitle = "";
        headerIcon = null;
    }

    @Override
    public MenuItem getItem() {
        return ownerItem;
    }

    @Override
    public SubMenu setHeaderIcon(int iconRes) {
        return setHeaderIcon(resources.getDrawable(iconRes));
    }

    @Override
    public SubMenu setHeaderIcon(Drawable icon) {
        headerIcon = icon;
        return this;
    }

    @Override
    public SubMenu setHeaderTitle(int titleRes) {
        return setHeaderTitle(resources.getString(titleRes));
    }

    @Override
    public SubMenu setHeaderTitle(CharSequence title) {
        headerTitle = title;
        return this;
    }

    @Override
    public SubMenu setHeaderView(View view) {
        headerView = view;
        return this;
    }

    @Override
    public SubMenu setIcon(int iconRes) {
        return setIcon(resources.getDrawable(iconRes));
    }

    @Override
    public SubMenu setIcon(Drawable icon) {
        this.icon = icon;
        return this;
    }
}
