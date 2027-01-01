package org.vekendian.nexus.util;

import android.view.View;
import android.view.WindowManager;

class ToolsTask5 implements Runnable {

    final WindowManager.LayoutParams windowManager$LayoutParams2;

    final View view2;

    ToolsTask5(WindowManager.LayoutParams layoutParams, View view) {
        this.windowManager$LayoutParams2 = layoutParams;
        this.view2 = view;
    }

    @Override
    public void run() {
        Tools.handleView8(this.view2);
        Tools$ViewWrapper wrapper = new Tools$ViewWrapper(this.view2.getContext());
        wrapper.addView(this.view2);
        Tools.handleView5(wrapper, this.windowManager$LayoutParams2);
    }
}
