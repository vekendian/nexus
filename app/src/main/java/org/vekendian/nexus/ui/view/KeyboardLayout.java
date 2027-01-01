package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.widget.FrameLayout;
import org.vekendian.nexus.widget.LinearLayout;


/** Root of a dialog with the internal keyboard; lays content and keyboard out per orientation. */
public class KeyboardLayout extends LinearLayout {

    private ScrollView scrollView;

    private FrameLayout frameLayout;

    private InternalKeyboard internalKeyboard;

    private int lastOrientation;

    public KeyboardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void bindViews() {
        if (this.scrollView != null) {
            return;
        }
        this.lastOrientation = 0;
        this.scrollView = (ScrollView) findViewById(R.id.kbd_scroll);
        this.frameLayout = (FrameLayout) findViewById(R.id.kbd_frame);
        this.internalKeyboard = (InternalKeyboard) findViewById(R.id.keyboard);
    }

    private void setSize(View view, int width, int height) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }

    public void runConfiguration() {
        Configuration configuration = Tools.getContext2().getResources().getConfiguration();
        int orientation = configuration.orientation;
        if (orientation == this.lastOrientation) {
            return;
        }
        this.lastOrientation = orientation;
        WriteHelper.getD("Screen: " + configuration.screenWidthDp + "dp x " + configuration.screenHeightDp + "dp");
        bindViews();
        // Portrait: content above the keyboard; landscape: side by side. {orientation, width, height}
        int[] layoutSpec = orientation == 1 ? new int[]{1, -1, 0} : new int[]{0, -1, -2};
        setOrientation(layoutSpec[0]);
        setSize(this.scrollView.getVisibility() == 0 ? this.scrollView : this.frameLayout, layoutSpec[1], layoutSpec[2]);
        this.internalKeyboard.runT();
    }

    @Override
    protected void onConfigurationChanged(Configuration newConfig) {
        WriteHelper.getD("KeyboardLayout onConfigurationChanged: " + newConfig);
        Configuration fixedConfig = FixThemeThemeContext.getConfiguration2(newConfig);
        super.onConfigurationChanged(fixedConfig);
        runConfiguration();
        MainService.handleDefault(fixedConfig);
    }
}
