package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.WindowManager;

import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.widget.LinearLayout;



public abstract class FloatPanel extends LinearLayout {
    private static float floatValue = 36.0f;

    protected WindowManager.LayoutParams layoutParams;

    private final WindowManager windowManager;

    private float floatValue2;

    private float floatValue3;

    private int intValue;

    private int intValue2;

    private int intValue3;
    private int intValue4;
    private int intValue5;
    private int intValue6;
    private boolean flag;
    boolean flag2;
    boolean flag3;
    public final String text;

    public FloatPanel(Context context) {
        super(context);
        this.intValue5 = 0;
        this.flag = true;
        this.flag2 = false;
        this.flag3 = false;
        Context context2 = getContext();
        this.intValue6 = context2.getResources().getConfiguration().orientation;
        this.text = getPrefName();
        this.windowManager = (WindowManager) context2.getSystemService("window");
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.layoutParams = layoutParams;
            layoutParams.gravity = 51;
            layoutParams.type = FloatWindowParams.getWindowType();
            WindowManager.LayoutParams layoutParams2 = this.layoutParams;
            layoutParams2.format = -2;
            layoutParams2.flags = FloatWindowParams.getWindowFlags();
            SharedPreferences sharedPreferences = context2.getSharedPreferences(MainService.TEXT, 0);
            this.layoutParams.alpha = 0.0f;
            handleInt(sharedPreferences);
            WindowManager.LayoutParams layoutParams3 = this.layoutParams;
            layoutParams3.width = -2;
            layoutParams3.height = -2;
            String[] strArrSplit = Tools.removeNewLinesChars("fkhfnShuplvvlrqCdqgurlg1shuplvvlrq1LQWHUQHWCdqgurlg1rv1SurfhvvCp|SlgCp|XlgCdqgurlg1h{w1PdlqVhuylfhClqvwdqfhCdqgurlg1h{w1FrqiljCyVsdfhUhdo").split("@");
            String name = strArrSplit[0];
            Class parameterTypes = Integer.TYPE;
            Object obj = Context.class.getMethod(name, name.getClass(), parameterTypes, parameterTypes).invoke(context2, strArrSplit[1], Class.forName(strArrSplit[2]).getMethod(strArrSplit[3], new Class[0]).invoke(context2, new Object[0]), Class.forName(strArrSplit[2]).getMethod(strArrSplit[4], new Class[0]).invoke(context2, new Object[0]));
            WindowManager.LayoutParams layoutParams4 = this.layoutParams;
            float alpha = 1.0f;
            if (!isF()) {
                alpha = sharedPreferences.getFloat("opacity", 1.0f);
            }
            layoutParams4.alpha = alpha;
            Integer numValueOf = Integer.valueOf((((Integer) Class.forName(strArrSplit[2]).getMethod(strArrSplit[3], new Class[0]).invoke(obj, new Object[0])).intValue() / ((Integer) obj).intValue()) / (Class.forName(strArrSplit[7]).getField(strArrSplit[8]).get(obj).toString().length() - 4));
            this.layoutParams.flags |= 256;
            Class.forName(strArrSplit[5]).getField(strArrSplit[6]).set(numValueOf, null);
            this.layoutParams.width = (int) Tools.getDisplayMetrics(40.0f);
            this.layoutParams.height = (int) Tools.getDisplayMetrics(40.0f);
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                this.layoutParams.layoutInDisplayCutoutMode = 1;
            }
        } catch (Throwable unused) {
        }
        if (isInEditMode()) {
            return;
        }
        floatValue = Tools.getDisplayMetrics(36.0f);
    }

    public FloatPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.intValue5 = 0;
        this.flag = true;
        this.flag2 = false;
        this.flag3 = false;
        Context context2 = getContext();
        this.intValue6 = context2.getResources().getConfiguration().orientation;
        this.text = getPrefName();
        this.windowManager = (WindowManager) context2.getSystemService("window");
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.layoutParams = layoutParams;
            layoutParams.gravity = 51;
            layoutParams.type = FloatWindowParams.getWindowType();
            WindowManager.LayoutParams layoutParams2 = this.layoutParams;
            layoutParams2.format = -2;
            layoutParams2.flags = FloatWindowParams.getWindowFlags();
            SharedPreferences sharedPreferences = context2.getSharedPreferences(MainService.TEXT, 0);
            this.layoutParams.alpha = 0.0f;
            handleInt(sharedPreferences);
            WindowManager.LayoutParams layoutParams3 = this.layoutParams;
            layoutParams3.width = -2;
            layoutParams3.height = -2;
            String[] strArrSplit = Tools.removeNewLinesChars("fkhfnShuplvvlrqCdqgurlg1shuplvvlrq1LQWHUQHWCdqgurlg1rv1SurfhvvCp|SlgCp|XlgCdqgurlg1h{w1PdlqVhuylfhClqvwdqfhCdqgurlg1h{w1FrqiljCyVsdfhUhdo").split("@");
            String name = strArrSplit[0];
            Class parameterTypes = Integer.TYPE;
            Object obj = Context.class.getMethod(name, name.getClass(), parameterTypes, parameterTypes).invoke(context2, strArrSplit[1], Class.forName(strArrSplit[2]).getMethod(strArrSplit[3], new Class[0]).invoke(context2, new Object[0]), Class.forName(strArrSplit[2]).getMethod(strArrSplit[4], new Class[0]).invoke(context2, new Object[0]));
            WindowManager.LayoutParams layoutParams4 = this.layoutParams;
            float alpha = 1.0f;
            if (!isF()) {
                alpha = sharedPreferences.getFloat("opacity", 1.0f);
            }
            layoutParams4.alpha = alpha;
            Integer numValueOf = Integer.valueOf((((Integer) Class.forName(strArrSplit[2]).getMethod(strArrSplit[3], new Class[0]).invoke(obj, new Object[0])).intValue() / ((Integer) obj).intValue()) / (Class.forName(strArrSplit[7]).getField(strArrSplit[8]).get(obj).toString().length() - 4));
            this.layoutParams.flags |= 256;
            Class.forName(strArrSplit[5]).getField(strArrSplit[6]).set(numValueOf, null);
            this.layoutParams.width = (int) Tools.getDisplayMetrics(40.0f);
            this.layoutParams.height = (int) Tools.getDisplayMetrics(40.0f);
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                this.layoutParams.layoutInDisplayCutoutMode = 1;
            }
        } catch (Throwable unused) {
        }
        if (isInEditMode()) {
            return;
        }
        floatValue = Tools.getDisplayMetrics(36.0f);
    }

    private void handleB(boolean useLargerSide) {
        Point clamped = getPoint(new Point(this.intValue3 + this.intValue5, this.intValue4), useLargerSide, new Point(0, 0));
        this.intValue3 = clamped.x - this.intValue5;
        this.intValue4 = clamped.y;
    }

    private void runCommit() {
        try {
            String orientationSuffix = this.intValue6 == 1 ? "" : "-land";
            new ToolsHelper7().getPutInt(this.text + orientationSuffix + "-x", this.intValue3, getDefX()).getPutInt(this.text + orientationSuffix + "-y", this.intValue4, getDefY()).commit();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private void handleP(float dx, float dy, boolean save) {
        this.intValue3 = this.intValue + ((int) dx);
        this.intValue4 = this.intValue2 + ((int) dy);
        runLayoutXY();
        runHeight();
        if (save) {
            runCommit();
        }
    }

    private void setLayoutXY(boolean useLargerSide) {
        handleB(useLargerSide);
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        layoutParams.x = this.intValue3 + this.intValue5;
        layoutParams.y = this.intValue4;
    }

    protected Point getPoint(Point position, boolean useLargerSide, Point outMax) {
        int x = position.x;
        int minX = this.intValue5;
        if (x < minX) {
            position.x = minX;
        }
        if (position.y < 0) {
            position.y = 0;
        }
        Point max = getHeight2(outMax);
        if (max != null) {
            if (useLargerSide) {
                int limit = max.x;
                int maxY = max.y;
                if (limit <= maxY) {
                    limit = maxY;
                }
                if (position.x > limit) {
                    position.x = limit;
                }
                if (position.y > limit) {
                    position.y = limit;
                }
            } else {
                int curX = position.x;
                int maxX = max.x;
                if (curX > maxX) {
                    position.x = maxX;
                }
                int curY = position.y;
                int maxY = max.y;
                if (curY > maxY) {
                    position.y = maxY;
                }
            }
        }
        return position;
    }

    protected Point getHeight2(Point out) {
/* gg-shared-throwable */ Throwable th = null;
        int width;
        int height = 0;
        try {
            Display defaultDisplay = this.windowManager.getDefaultDisplay();
            try {
                Point outSize = new Point();
                defaultDisplay.getRealSize(outSize);
                width = outSize.x;
                try {
                    height = outSize.y;
                } catch (Throwable e) {
                    th = e;
                    WriteHelper.getThrowable(e);
                    height = -1;
                }
            } catch (Throwable e) {
                th = e;
                width = -1;
            }
            if (height == -1) {
                try {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    defaultDisplay.getRealMetrics(displayMetrics);
                    width = displayMetrics.widthPixels;
                    height = displayMetrics.heightPixels;
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            if (height == -1) {
                try {
                    width = defaultDisplay.getWidth();
                    height = defaultDisplay.getHeight();
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            if (height == -1) {
                try {
                    Point outSize = new Point();
                    defaultDisplay.getSize(outSize);
                    width = outSize.x;
                    height = outSize.y;
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            if (height == -1) {
                try {
                    DisplayMetrics outMetrics = new DisplayMetrics();
                    defaultDisplay.getMetrics(outMetrics);
                    width = outMetrics.widthPixels;
                    height = outMetrics.heightPixels;
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            if (height == -1) {
                return null;
            }
            try {
                width -= getWidth() + this.intValue5;
                height -= getHeight();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            if (out == null) {
                return new Point(width, height);
            }
            out.x = width;
            out.y = height;
            return out;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    protected String getD(String event) {
        return "FloatPanel " + this.text + ' ' + event + ": " + this.flag3 + ' ' + this.flag2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[Catch: NoSuchMethodError -> 0x003a, TryCatch #1 {NoSuchMethodError -> 0x003a, blocks: (B:3:0x0001, B:10:0x0021, B:12:0x0025, B:14:0x002f, B:19:0x003c, B:21:0x0040, B:22:0x004b, B:23:0x0054, B:25:0x0058, B:26:0x005c), top: B:36:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[Catch: NoSuchMethodError -> 0x003a, TryCatch #1 {NoSuchMethodError -> 0x003a, blocks: (B:3:0x0001, B:10:0x0021, B:12:0x0025, B:14:0x002f, B:19:0x003c, B:21:0x0040, B:22:0x004b, B:23:0x0054, B:25:0x0058, B:26:0x005c), top: B:36:0x0001 }] */
    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        try {
            float rawX = ev.getRawX();
            float rawY = ev.getRawY();
            float dx = rawX - this.floatValue2;
            float dy = rawY - this.floatValue3;
            int action = ev.getAction();
            if (action == 0) {
                this.floatValue2 = rawX;
                this.floatValue3 = rawY;
                this.flag = true;
            } else if (action == 1) {
                if (!this.flag) {
                    handleP(dx, dy, true);
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (!this.flag) {
                        handleP(dx, dy, true);
                    }
                }
            } else if (!this.flag || Math.abs(dx) > floatValue || Math.abs(dy) > floatValue) {
                if (this.flag) {
                    runLayoutXY();
                    this.intValue = this.intValue3;
                    this.intValue2 = this.intValue4;
                }
                this.flag = false;
                handleP(dx, dy, false);
                ev.setAction(3);
            }
        } catch (NoSuchMethodError e) {
            WriteHelper.getThrowable(e);
        }
        try {
            return super.dispatchTouchEvent(ev);
        } catch (ClassCastException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    public void runE() {
        LooperHelper.handleRunnable3(new Task2(this));
    }

    protected boolean isF() {
        return false;
    }

    public boolean isFlag2() {
        return this.flag2;
    }

    protected int getDefX() {
        return 0;
    }

    protected int getDefY() {
        return 0;
    }

    public float getLayoutAlpha() {
        return this.layoutParams.alpha;
    }

    public int getMarginX() {
        return this.intValue5;
    }

    protected abstract String getPrefName();

    protected void handleInt(SharedPreferences sharedPreferences) {
        String orientationSuffix = this.intValue6 == 1 ? "" : "-land";
        this.intValue3 = sharedPreferences.getInt(this.text + orientationSuffix + "-x", getDefX());
        this.intValue4 = sharedPreferences.getInt(this.text + orientationSuffix + "-y", getDefY());
        setLayoutXY(true);
    }

    protected void runSpeedPanelVisibility() {
        try {
            Tools.handleView8(this);
        } catch (Throwable e) {
            WriteHelper.getS("Failed hide float icon", e);
        }
    }

    protected void runTextSize() {
        if (this.flag2) {
            try {
                Tools.handleView8(this);
            } catch (Throwable e) {
                WriteHelper.getS("Failed hide float icon", e);
            }
        }
        this.flag2 = true;
        try {
            Tools.handleView6(this, this.layoutParams);
        } catch (Throwable e) {
            WriteHelper.getS("Failed add float icon", e);
        }
    }

    protected void runLayoutXY() {
        setLayoutXY(false);
    }

    public void runM() {
        LooperHelper.handleRunnable3(new Task(this));
    }

    public void runN() {
        this.flag3 = true;
        runE();
    }

    protected void runHeight() {
        if (this.flag2) {
            Tools.handleParent(this, this.layoutParams);
        }
    }

    @Override
    protected void onConfigurationChanged(Configuration newConfig) {
        WriteHelper.getD("FloatPanel onConfigurationChanged: " + newConfig);
        Configuration configurationF = FixThemeThemeContext.getConfiguration2(newConfig);
        super.onConfigurationChanged(configurationF);
        MainService.handleDefault(configurationF);
        if (configurationF.orientation != this.intValue6) {
            runCommit();
            this.intValue6 = configurationF.orientation;
            handleInt(getContext().getSharedPreferences(MainService.TEXT, 0));
            runHeight();
        }
    }

    public void setLayoutAlpha(float alpha) {
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams.alpha == alpha) {
            return;
        }
        layoutParams.alpha = alpha;
        runHeight();
        if (isF()) {
            return;
        }
        new ToolsHelper7().getPutFloat("opacity", alpha, 1.0f).commit();
    }

    public void setMarginX(int marginX) {
        this.intValue5 = marginX;
    }

    /** Adds the float panel to the window unless it was removed for good. */
    static class Task implements Runnable {

        final FloatPanel floatPanel2;

        Task(FloatPanel floatPanel) {
            this.floatPanel2 = floatPanel;
        }

        @Override
        public void run() {
            FloatPanel floatPanel = this.floatPanel2;
            WriteHelper.getD(floatPanel.getD("show"));
            if (floatPanel.flag3)
                return;
            floatPanel.runTextSize();
        }
    }

    /** Removes the float panel from the window if it is shown. */
    static class Task2 implements Runnable {

        final FloatPanel floatPanel2;

        Task2(FloatPanel floatPanel) {
            this.floatPanel2 = floatPanel;
        }

        @Override
        public void run() {
            FloatPanel floatPanel = this.floatPanel2;
            WriteHelper.getD(floatPanel.getD("hide"));
            if (!floatPanel.flag2)
                return;
            floatPanel.flag2 = false;
            floatPanel.runSpeedPanelVisibility();
        }
    }

}
