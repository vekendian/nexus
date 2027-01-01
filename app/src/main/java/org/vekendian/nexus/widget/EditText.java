package org.vekendian.nexus.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;



/** Framework EditText that never uses the fullscreen/extract IME UI and swallows (and logs) vendor-ROM crashes from its callbacks. */
public class EditText extends android.widget.EditText {
    /** IME flags forced on every field: no enter/accessory action, no extract UI, no fullscreen. */
    private static final int FORCED_IME_FLAGS = EditorInfo.IME_FLAG_NO_ENTER_ACTION | EditorInfo.IME_FLAG_NO_ACCESSORY_ACTION
            | EditorInfo.IME_FLAG_NO_EXTRACT_UI | EditorInfo.IME_FLAG_NO_FULLSCREEN;

    public EditText(Context context) {
        super(context);
    }

    public EditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    public void dispatchWindowFocusChanged(boolean hasFocus) {
        try {
            super.dispatchWindowFocusChanged(hasFocus);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void drawableStateChanged() {
        try {
            super.drawableStateChanged();
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    // Samsung TextView hook: disables the Samsung clipboard integration.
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
    public boolean onDragEvent(DragEvent event) {
        try {
            return super.onDragEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        try {
            int imeOptions = super.getImeOptions();
            if ((imeOptions & FORCED_IME_FLAGS) != FORCED_IME_FLAGS) {
                super.setImeOptions(imeOptions | FORCED_IME_FLAGS);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            super.onFocusChanged(focused, direction, previouslyFocusedRect);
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
            LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
        }
    }

    @Override
    public boolean onTextContextMenuItem(int id) {
        try {
            return super.onTextContextMenuItem(id);
        } catch (Throwable e) {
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
        } catch (Throwable e) {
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
    public void setImeOptions(int imeOptions) {
        try {
            super.setImeOptions(imeOptions | FORCED_IME_FLAGS);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setText(CharSequence text, android.widget.TextView.BufferType type) {
        try {
            super.setText(text, type);
        } catch (NullPointerException | SecurityException e) {
            WriteHelper.getThrowable(e);
        }
    }
}
