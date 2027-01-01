package org.vekendian.nexus.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;



public class TextView extends android.widget.TextView {

    private Rect rect2;

    private Paint.FontMetricsInt fontMetricsInt;

    public TextView(Context context) {
        super(context);
    }

    public TextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static int getMode(int i, int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i : size;
        }
        return Math.min(i, size);
    }

    @Override
    protected void drawableStateChanged() {
        try {
            super.drawableStateChanged();
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    public boolean getSecClipboardEnabled() {
        return false;
    }

    @Override
    public void invalidateDrawable(Drawable drawable) {
        try {
            super.invalidateDrawable(drawable);
        } catch (NoSuchFieldError e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        Tools.handleViewTreeObserver(this);
        super.onDetachedFromWindow();
    }

    @Override
    public boolean onDragEvent(DragEvent event) {
        try {
            return super.onDragEvent(event);
        } catch (ClassCastException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        try {
            super.onInitializeAccessibilityNodeInfo(info);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean onKeyShortcut(int keyCode, KeyEvent event) {
        try {
            return super.onKeyShortcut(keyCode, event);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        try {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            try {
                int suggestedMinimumWidth = getSuggestedMinimumWidth();
                int suggestedMinimumHeight = getSuggestedMinimumHeight();
                int i3 = Integer.MAX_VALUE;
                int size = View.MeasureSpec.getMode(widthMeasureSpec) == Integer.MIN_VALUE ? View.MeasureSpec.getSize(widthMeasureSpec) : Integer.MAX_VALUE;
                if (size != 0) {
                    i3 = size;
                }
                TextPaint paint = getPaint();
                CharSequence text = getText();
                int iG = (int) (((double) Tools.getDisplayMetrics(1.0f)) + 0.99d);
                int length = text.length();
                int i4 = 0;
                int start = 0;
                for (int i = 0; i <= length; i++) {
                    if (i == length || text.charAt(i) == '\n') {
                        i4++;
                        if (i > start) {
                            int iMeasureText = (int) (((double) paint.measureText(text, start, i)) + 0.99d);
                            if (iG < iMeasureText) {
                                iG = iMeasureText;
                            }
                            i4 += iMeasureText / i3;
                        }
                        start = i + 1;
                    }
                }
                if (this.rect2 == null) {
                    this.rect2 = new Rect();
                }
                if (this.fontMetricsInt == null) {
                    this.fontMetricsInt = new Paint.FontMetricsInt();
                }
                paint.getTextBounds("!\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~", 0, 94, this.rect2);
                Rect rect = this.rect2;
                int iMax = Math.max((rect.bottom - rect.top) + 1, paint.getFontMetricsInt(this.fontMetricsInt));
                if (iMax <= 5) {
                    iMax = Math.max(iMax, (int) ((((double) getTextSize()) * 1.5d) + 0.99d));
                }
                int iMax2 = Math.max(suggestedMinimumWidth, iG + getCompoundPaddingLeft() + getCompoundPaddingRight());
                int compoundPaddingTop = (iMax * i4) + getCompoundPaddingTop() + getCompoundPaddingBottom();
                Paint.FontMetricsInt fontMetricsInt = this.fontMetricsInt;
                setMeasuredDimension(getMode(iMax2, widthMeasureSpec), getMode(Math.max(suggestedMinimumHeight, compoundPaddingTop + ((fontMetricsInt.bottom - fontMetricsInt.top) - (fontMetricsInt.descent - fontMetricsInt.ascent))), heightMeasureSpec));
            } catch (Throwable e2) {
                WriteHelper.getThrowable(e2);
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e2, false);
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int id) {
        try {
            return super.onTextContextMenuItem(id);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        try {
            return super.onTouchEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        try {
            super.onWindowFocusChanged(hasWindowFocus);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public void playSoundEffect(int soundConstant) {
        try {
            super.playSoundEffect(soundConstant);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void refreshDrawableState() {
        try {
            super.refreshDrawableState();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void sendAccessibilityEvent(int eventType) {
        try {
            super.sendAccessibilityEvent(eventType);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
        try {
            super.setCompoundDrawables(left, top, right, bottom);
        } catch (StringIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setText(CharSequence text, android.widget.TextView.BufferType type) {
        try {
            super.setText(text, type);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setVisibility(int visibility) {
        try {
            super.setVisibility(visibility);
        } catch (StackOverflowError e) {
            WriteHelper.getThrowable(e);
        }
    }
}
