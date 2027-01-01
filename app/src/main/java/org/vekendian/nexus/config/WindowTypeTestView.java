package org.vekendian.nexus.config;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.widget.TextView;



/** Test view for one floating window type/flag combination; logs every input event it receives. */
class WindowTypeTestView extends TextView implements View.OnTouchListener {

    String text;

    int intValue;

    int intValue2;

    public WindowTypeTestView(Context context, String text, int windowType, int windowFlags) {
        super(context);
        this.text = text;
        this.intValue = windowType;
        this.intValue2 = windowFlags;
        setTextColor(Color.rgb(255, 255, 255));
        setText(text);
        setOnTouchListener(this);
    }

    @Override
    protected boolean dispatchGenericFocusedEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: dispatchGenericFocusedEvent for " + this.text + ": " + event, new RuntimeException());
        return super.dispatchGenericFocusedEvent(event);
    }

    @Override
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: dispatchGenericMotionEvent for " + this.text + ": " + event, new RuntimeException());
        return super.dispatchGenericMotionEvent(event);
    }

    @Override
    protected boolean dispatchGenericPointerEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: dispatchGenericPointerEvent for " + this.text + ": " + event, new RuntimeException());
        return super.dispatchGenericPointerEvent(event);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        WriteHelper.getG("TestButton: dispatchKeyEvent for " + this.text + ": " + event, new RuntimeException());
        return super.dispatchKeyEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: dispatchTouchEvent for " + this.text + ": " + event, new RuntimeException());
        return super.dispatchTouchEvent(event);
    }

    @Override
    public boolean dispatchTrackballEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: dispatchTrackballEvent for " + this.text + ": " + event, new RuntimeException());
        return super.dispatchTrackballEvent(event);
    }

    @Override
    public boolean onGenericMotionEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: onGenericMotionEvent for " + this.text + ": " + event, new RuntimeException());
        return super.onGenericMotionEvent(event);
    }

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        WriteHelper.getG("TestButton: onTouch for " + this.text + ": " + event, new RuntimeException());
        return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        WriteHelper.getG("TestButton: onTouchEvent for " + this.text + ": " + event, new RuntimeException());
        return super.onTouchEvent(event);
    }
}
