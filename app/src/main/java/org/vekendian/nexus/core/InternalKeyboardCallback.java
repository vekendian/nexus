package org.vekendian.nexus.core;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MenuInflater;

import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.menu.ActionBarMenu;
import org.vekendian.nexus.ui.menu.ActionBarMenuItem;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.widget.Button;


/** Window.Callback wrapper for overlay dialogs: swallows crashes of the wrapped callback, guards action-mode re-entry, notifies the internal keyboard. */
/** Window.Callback wrapper for overlay dialogs: swallows crashes of the wrapped callback, guards action-mode re-entry, notifies the internal keyboard. */
public class InternalKeyboardCallback implements Window.Callback {

    Window.Callback window$Callback2;

    private InternalKeyboard keyboard = null;

    private boolean creatingActionMode = false;

    private boolean startingActionMode = false;

    private boolean finishingActionMode = false;

    public InternalKeyboardCallback(Window.Callback wrappedCallback) {
        this.window$Callback2 = wrappedCallback;
    }

    public void setInternalKeyboard2(InternalKeyboard internalKeyboard) {
        this.keyboard = internalKeyboard;
    }

    @Override
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        try {
            return this.window$Callback2.dispatchGenericMotionEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        try {
            return this.window$Callback2.dispatchKeyEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean dispatchKeyShortcutEvent(KeyEvent event) {
        try {
            return this.window$Callback2.dispatchKeyShortcutEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        return this.window$Callback2.dispatchPopulateAccessibilityEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        try {
            return this.window$Callback2.dispatchTouchEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean dispatchTrackballEvent(MotionEvent event) {
        return this.window$Callback2.dispatchTrackballEvent(event);
    }

    @Override
    public void onActionModeFinished(ActionMode mode) {
        if (this.finishingActionMode) {
            return;
        }
        this.finishingActionMode = true;
        try {
            this.window$Callback2.onActionModeFinished(mode);
            mode.finish();
            this.finishingActionMode = false;
        } catch (Throwable e) {
            this.finishingActionMode = false;
            throw e;
        }
    }

    @Override
    public void onActionModeStarted(ActionMode mode) {
        if (this.startingActionMode) {
            return;
        }
        this.startingActionMode = true;
        try {
            this.window$Callback2.onActionModeStarted(mode);
            this.startingActionMode = false;
        } catch (Throwable e) {
            this.startingActionMode = false;
            throw e;
        }
    }

    @Override
    public void onAttachedToWindow() {
        this.window$Callback2.onAttachedToWindow();
    }

    @Override
    public void onContentChanged() {
        this.window$Callback2.onContentChanged();
    }

    @Override
    public boolean onCreatePanelMenu(int featureId, Menu menu) {
        return this.window$Callback2.onCreatePanelMenu(featureId, menu);
    }

    @Override
    public View onCreatePanelView(int featureId) {
        return this.window$Callback2.onCreatePanelView(featureId);
    }

    @Override
    public void onDetachedFromWindow() {
        this.window$Callback2.onDetachedFromWindow();
    }

    @Override
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        return this.window$Callback2.onMenuItemSelected(featureId, item);
    }

    @Override
    public boolean onMenuOpened(int featureId, Menu menu) {
        return this.window$Callback2.onMenuOpened(featureId, menu);
    }

    @Override
    public void onPanelClosed(int featureId, Menu menu) {
        this.window$Callback2.onPanelClosed(featureId, menu);
    }

    @Override
    public boolean onPreparePanel(int featureId, View view, Menu menu) {
        return this.window$Callback2.onPreparePanel(featureId, view, menu);
    }

    @Override
    public boolean onSearchRequested() {
        return this.window$Callback2.onSearchRequested();
    }

    @Override
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.window$Callback2.onSearchRequested(searchEvent);
    }

    @Override
    public void onWindowAttributesChanged(WindowManager.LayoutParams attrs) {
        try {
            this.window$Callback2.onWindowAttributesChanged(attrs);
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        try {
            this.window$Callback2.onWindowFocusChanged(hasFocus);
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
        }
        InternalKeyboard internalKeyboard = this.keyboard;
        if (internalKeyboard != null) {
            internalKeyboard.runConfiguration();
        }
    }

    @Override
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (creatingActionMode) {
            return null;
        }
        creatingActionMode = true;
        ActionMode actionMode = null;
        try {
            actionMode = this.window$Callback2.onWindowStartingActionMode(callback);
            if (actionMode == null) {
                // The wrapped callback offers no action mode: fall back to our own one.
                ButtonClickListener_2 fallbackMode = new ButtonClickListener_2(callback);
                actionMode = fallbackMode;
                try {
                    if (callback.onCreateActionMode(fallbackMode, fallbackMode.getMenu())) {
                        fallbackMode.invalidate();
                        fallbackMode.runB();
                    }
                } catch (Throwable e) {
                    WriteHelper.getL("Fail on onWindowStartingActionMode", e);
                }
            }
        } catch (Throwable ignored) {
            // Any failure leaves the mode obtained so far.
        }
        creatingActionMode = false;
        return actionMode;
    }

    @Override
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int type) {
        try {
            ActionMode actionModeOnWindowStartingActionMode = this.window$Callback2.onWindowStartingActionMode(callback, type);
            return (actionModeOnWindowStartingActionMode == null && type == 0) ? onWindowStartingActionMode(callback) : actionModeOnWindowStartingActionMode;
        } catch (Throwable e) {
            WriteHelper.getL("Fail on onWindowStartingActionMode", e);
            return null;
        }
    }

    /** ActionMode replacement for the floating service UI: shows the action items as a button bar in an overlay window. */
    public static class ButtonClickListener_2 extends ActionMode implements View.OnClickListener {

        private final android.widget.LinearLayout barLayout;

        private final ActionBarMenu menu;

        private final Context context;
        private final WindowManager.LayoutParams layoutParams;
        private final ActionMode.Callback callback;

        private CharSequence title = null;

        private CharSequence subtitle = null;

        private View customView = null;

        private boolean barShown = false;
        private boolean finished = false;

        public ButtonClickListener_2(ActionMode.Callback callback) {
            context = MainService.context;
            menu = new ActionBarMenu(context);
            org.vekendian.nexus.widget.LinearLayout bar = new org.vekendian.nexus.widget.LinearLayout(context);
            barLayout = bar;
            bar.setAlpha(1.0f);
            Drawable background = bar.getBackground();
            // Force the bar background to be fully opaque.
            bar.setBackgroundColor((background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0) | 0xFF000000);
            WindowManager.LayoutParams params = new WindowManager.LayoutParams();
            layoutParams = params;
            params.type = FloatWindowParams.getWindowType();
            params.width = -1;
            params.height = -2;
            params.format = -2;
            params.flags = FloatWindowParams.getWindowFlags();
            params.gravity = 55;
            params.y = 0;
            params.alpha = 1.0f;
            this.callback = callback;
        }

        public void runA() {
            if (!barShown) {
                return;
            }
            try {
                Tools.handleView7(barLayout);
            } catch (Throwable e) {
                WriteHelper.getL("removeView failed", e);
            }
            barShown = false;
        }

        public void runB() {
            if (barShown) {
                return;
            }
            try {
                Tools.handleView5(barLayout, layoutParams);
                barShown = true;
            } catch (Throwable e) {
                WriteHelper.getL("addView failed", e);
            }
        }

        @Override
        public void finish() {
            if (finished) {
                return;
            }
            finished = true;
            runA();
            callback.onDestroyActionMode(this);
        }

        @Override
        public View getCustomView() {
            return customView;
        }

        @Override
        public Menu getMenu() {
            return menu;
        }

        @Override
        public MenuInflater getMenuInflater() {
            return new MenuInflater(context);
        }

        @Override
        public CharSequence getSubtitle() {
            return subtitle;
        }

        @Override
        public CharSequence getTitle() {
            return title;
        }

        @Override
        public void invalidate() {
            try {
                callback.onPrepareActionMode(this, menu);
                rebuildBar();
            } catch (Throwable e) {
                rebuildBar();
                throw e;
            }
        }

        /** Recreates one button per menu item (icon, or title when there is no icon) plus the custom view. */
        private void rebuildBar() {
            barLayout.removeAllViews();
            int size = menu.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = menu.getItem(i);
                Button button = new Button(context);
                button.setAlpha(1.0f);
                button.setFocusable(false);
                Drawable icon = item.getIcon();
                Tools.handleTextView(button, icon, 32);
                if (icon == null) {
                    button.setText(item.getTitle());
                }
                button.setTag(item);
                button.setOnClickListener(this);
                barLayout.addView(button);
            }
            View custom = customView;
            if (custom != null) {
                barLayout.addView(custom);
            }
            barLayout.invalidate();
            WriteHelper.getD("invalidate");
        }

        @Override
        public void onClick(View v) {
            MenuItem menuItem = (MenuItem) v.getTag();
            if (menuItem instanceof ActionBarMenuItem) ((ActionBarMenuItem) menuItem).invoke();
            callback.onActionItemClicked(this, menuItem);
        }

        @Override
        public void setCustomView(View view) {
            customView = view;
            invalidate();
        }

        @Override
        public void setSubtitle(int resId) {
            subtitle = DHelper.getF(resId);
        }

        @Override
        public void setSubtitle(CharSequence subtitle) {
            this.subtitle = subtitle;
        }

        @Override
        public void setTitle(int resId) {
            title = DHelper.getF(resId);
        }

        @Override
        public void setTitle(CharSequence title) {
            this.title = title;
        }
    }

}
