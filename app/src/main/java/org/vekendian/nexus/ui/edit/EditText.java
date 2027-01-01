package org.vekendian.nexus.ui.edit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.lang.reflect.Field;

import org.vekendian.nexus.core.CallbackK0;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


public class EditText extends org.vekendian.nexus.widget.EditText implements CallbackK0 {

    private static volatile Helper[] editTextHelperArray = new Helper[0];

    private int intValue;

    public EditText(Context context) {
        super(context);
        this.intValue = -1;
        if (!isInEditMode()) {
            setInputType((org.vekendian.nexus.config.Config.intValue2 & 8) != 0 ? 1 : 524289);
        }
        setSingleLine(true);
        setSelectAllOnFocus(true);
        setMinEms(10);
        setCursorVisible(true);
        setFocusableInTouchMode(true);
        try {
            Field cursorDrawableField = TextView.class.getDeclaredField("mCursorDrawableRes");
            cursorDrawableField.setAccessible(true);
            cursorDrawableField.set(this, 0);
        } catch (Exception unused) {
        }
        if (isInEditMode()) {
            return;
        }
        handleAbcTextfieldDefault(this);
    }

    public EditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.intValue = -1;
        if (!isInEditMode()) {
            setInputType((org.vekendian.nexus.config.Config.intValue2 & 8) != 0 ? 1 : 524289);
        }
        setSingleLine(true);
        setSelectAllOnFocus(true);
        setMinEms(10);
        setCursorVisible(true);
        setFocusableInTouchMode(true);
        try {
            Field cursorDrawableField = TextView.class.getDeclaredField("mCursorDrawableRes");
            cursorDrawableField.setAccessible(true);
            cursorDrawableField.set(this, 0);
        } catch (Exception unused) {
        }
        if (isInEditMode()) {
            return;
        }
        handleAbcTextfieldDefault(this);
    }

    static void handleAbcTextfieldDefault(android.widget.EditText editText) {
        int pixel;
        int[] stateSet = View.ENABLED_FOCUSED_SELECTED_WINDOW_FOCUSED_STATE_SET;
        Drawable background = editText.getBackground();
        if (background != null) {
            int sizePx = (int) Tools.getDisplayMetrics(36.0f);
            Rect originalBounds = background.copyBounds();
            int[] state = background.getState();
            background.setBounds(0, 0, sizePx, sizePx);
            background.setState(stateSet);
            try {
                Bitmap bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
                background.draw(new Canvas(bitmap));
                int center = sizePx / 2;
                pixel = bitmap.getPixel(center, center);
                background.setBounds(originalBounds);
                background.setState(state);
            } catch (OutOfMemoryError e) {
                WriteHelper.getS("Failed checkContrast", e);
                return;
            }
        } else {
            pixel = -16777216;
        }
        if (isB(getAlpha2(editText.getTextColors().getColorForState(stateSet, editText.getCurrentTextColor()), pixel), pixel, getAlpha2(getDeclaredField(editText), pixel))) {
            editText.setTextColor(-1);
            editText.setHighlightColor(-6262672);
            editText.setBackgroundResource(R.drawable.abc_textfield_default_mtrl_alpha);
        }
    }

    private static boolean isB(int textColor, int backgroundColor, int highlightColor) {
        float[] highlightThresholds = {2.0f, 50.0f, 150.0f};
        return isArraycopy(textColor, backgroundColor, new float[]{4.5f, 125.0f, 500.0f}) || isArraycopy(textColor, highlightColor, highlightThresholds) || isArraycopy(highlightColor, backgroundColor, highlightThresholds);
    }

    private static boolean isArraycopy(int foreground, int background, float[] thresholds) {
        Helper entry;
        Helper[] cache = editTextHelperArray;
        int length = cache.length;
        int index = 0;
        while (true) {
            if (index >= length) {
                entry = null;
                break;
            }
            entry = cache[index];
            if (entry.intValue == foreground && entry.intValue2 == background) {
                break;
            }
            index++;
        }
        if (entry == null) {
            entry = new Helper();
            entry.intValue = foreground;
            entry.intValue2 = background;
            handleToHexString(entry);
            int oldLength = cache.length;
            Helper[] dest = new Helper[oldLength + 1];
            System.arraycopy(cache, 0, dest, 0, oldLength);
            dest[oldLength] = entry;
            editTextHelperArray = dest;
        }
        return entry.floatValue < thresholds[0] || entry.floatValue2 < thresholds[1] || entry.floatValue3 < thresholds[2];
    }

    private static void handleToHexString(Helper entry) {
        int foreground = entry.intValue;
        int background = entry.intValue2;
        WriteHelper.getD("checkContrast(fg, bg): " + Integer.toHexString(foreground) + ' ' + Integer.toHexString(background));
        entry.floatValue = (float) getG(foreground, background);
        entry.floatValue2 = (float) Math.abs(getBlue(foreground) - getBlue(background));
        entry.floatValue3 = (float) getBlue2(foreground, background);
        try {
            WriteHelper.getD("checkContrast(fg, bg): " + entry.floatValue + ", " + entry.floatValue2 + ", " + entry.floatValue3);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private static double getBlue(int color) {
        return ((double) (((Color.red(color) * 299) + (Color.green(color) * 587)) + (Color.blue(color) * 114))) / 1000.0d;
    }

    private static double getBlue2(int color, int color2) {
        int red = Color.red(color);
        int green = Color.green(color);
        int blue = Color.blue(color);
        int red2 = Color.red(color2);
        int green2 = Color.green(color2);
        int blue2 = Color.blue(color2);
        return (Math.max(red, red2) - Math.min(red, red2)) + (Math.max(green, green2) - Math.min(green, green2)) + (Math.max(blue, blue2) - Math.min(blue, blue2));
    }

    private static double getG(int color, int color2) {
        double luminance = getBlue3(color) + 0.05d;
        double luminance2 = getBlue3(color2) + 0.05d;
        return luminance > luminance2 ? luminance / luminance2 : luminance2 / luminance;
    }

    private static int getDeclaredField(android.widget.EditText editText) {
        try {
            return editText.getHighlightColor();
        } catch (Throwable e) {
            WriteHelper.getL("Failed getHighlightColor", e);
            try {
                Field highlightColorField = TextView.class.getDeclaredField("mHighlightColor");
                highlightColorField.setAccessible(true);
                return highlightColorField.getInt(editText);
            } catch (Throwable e2) {
                WriteHelper.getL("Failed getHighlightColor2", e2);
                return 0;
            }
        }
    }

    private static double getBlue3(int color) {
        double dRed = ((double) Color.red(color)) / 255.0d;
        double dGreen = ((double) Color.green(color)) / 255.0d;
        double dBlue = ((double) Color.blue(color)) / 255.0d;
        return ((dRed <= 0.03928d ? dRed / 12.92d : Math.pow((dRed + 0.055d) / 1.055d, 2.4d)) * 0.2126d) + ((dGreen <= 0.03928d ? dGreen / 12.92d : Math.pow((dGreen + 0.055d) / 1.055d, 2.4d)) * 0.7152d) + ((dBlue <= 0.03928d ? dBlue / 12.92d : Math.pow((dBlue + 0.055d) / 1.055d, 2.4d)) * 0.0722d);
    }

    private static int getAlpha2(int color, int backgroundColor) {
        int alpha = Color.alpha(color);
        int blended = -16777216;
        for (int channel = 0; channel < 3; channel++) {
            int shift = channel * 8;
            blended |= (((((color >> shift) & 255) * alpha) + (((backgroundColor >> shift) & 255) * (255 - alpha))) / 255) << shift;
        }
        return blended;
    }

    @Override
    public int getDataType() {
        return this.intValue;
    }

    @Override
    public void setDataType(int dataType) {
        this.intValue = dataType;
    }

    /** Cached contrast metrics of one (foreground, background) color pair, see EditText. */
    static class Helper {

        /** Foreground color. */
        int intValue;

        /** Background color. */
        int intValue2;

        /** WCAG contrast ratio. */
        float floatValue;

        /** Brightness difference. */
        float floatValue2;

        /** Color difference. */
        float floatValue3;

        Helper() {
        }
    }

}
