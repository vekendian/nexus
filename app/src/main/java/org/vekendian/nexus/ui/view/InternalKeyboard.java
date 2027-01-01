package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.inputmethodservice.Keyboard;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ScrollView;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;
import android.inputmethodservice.KeyboardView;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.InternalKeyboardCallback;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.CurrentThreadKeyboardView;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;


public class InternalKeyboard extends CurrentThreadKeyboardView {

    private boolean flag;

    private boolean flag2;

    private boolean flag3;

    private boolean flag4;

    private int intValue;

    private WeakReference weakReference;
    private boolean flag5;
    private int intValue2;

    public InternalKeyboard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flag3 = true;
        this.flag4 = false;
        this.intValue = 0;
        this.weakReference = new WeakReference(null);
        this.flag5 = false;
        this.intValue2 = -1;
        handleInEditMode(context);
    }

    public static boolean inflateKeyboard() {
        try {
            return TabIndicatorHoloInflater.getInflate(R.layout.keyboard, null) != null;
        } catch (Throwable e) {
            WriteHelper.getL("Check internal keyboard fail", e);
            return false;
        }
    }

    private void handleMeasuredWidth(Window window, boolean landscape) {
        int keyboardWidth = 0;
        WindowManager.LayoutParams attributes = window.getAttributes();
        View decorView = window.getDecorView();
        int width = decorView.getWidth();
        try {
            decorView.measure(-2, -2);
            width = Math.max(width, decorView.getMeasuredWidth());
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        if (landscape) {
            int currentWidth = getWidth();
            try {
                measure(-2, -2);
                keyboardWidth = Math.max(currentWidth, getMeasuredWidth());
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        } else {
            keyboardWidth = Tools.getH();
        }
        width += keyboardWidth;
        attributes.width = width;
        if (width >= MainService.context.getResources().getDisplayMetrics().widthPixels) {
            attributes.width = -1;
        }
        window.setAttributes(attributes);
    }

    private int getKExt(boolean internal, boolean hex, boolean fn, boolean small) {
        if (!internal) {
            return R.id.k_ext;
        }
        if (hex) {
            return R.id.k_hex;
        }
        if (fn) {
            return R.id.k_fn;
        }
        return small ? R.id.k_small : R.id.k_num;
    }

    public static View getView2(View view) {
        return inflateKeyboard2(view, true);
    }

    public static View inflateKeyboard2(View view, boolean allowUseInternal) {
        if (!inflateKeyboard()) {
            return view;
        }
        KeyboardLayout keyboardLayout = (KeyboardLayout) TabIndicatorHoloInflater.getInflate(R.layout.keyboard, null);
        ViewGroup container = (ViewGroup) keyboardLayout.findViewById(view instanceof ScrollView ? R.id.kbd_frame : R.id.kbd_scroll);
        container.addView(view);
        container.setVisibility(0);
        InternalKeyboard internalKeyboard = (InternalKeyboard) keyboardLayout.findViewById(R.id.keyboard);
        internalKeyboard.setAllowUseInternal(allowUseInternal);
        Object tag = view.getTag();
        if (tag instanceof InternalKeyboardHelper) {
            internalKeyboard.setFlags(((InternalKeyboardHelper) tag).intValue);
        }
        keyboardLayout.runConfiguration();
        return keyboardLayout;
    }

    private void handleInEditMode(Context context) {
        this.flag = false;
        this.flag2 = false;
        if (isInEditMode()) {
            return;
        }
        try {
            setPreviewEnabled(false);
            setOnKeyboardActionListener(new KeyboardActionListener(this));
        } catch (Throwable e) {
            WriteHelper.getL("Failed init internal keyboard", e);
        }
    }

    private Window getWindow() {
        return (Window) this.weakReference.get();
    }

    public static void handleKeyboard(View view, boolean show) {
        InternalKeyboard internalKeyboard = (InternalKeyboard) view.getRootView().findViewById(R.id.keyboard);
        if (internalKeyboard != null) {
            internalKeyboard.handleWindow(view, show);
            if (show) {
                return;
            }
            Tools.handleView4(view);
        }
    }

    private void handleKey(Keyboard.Key key) {
        if ((this.intValue & 1) != 0 && ":".equals(key.label)) {
            handleCharAt(key, "?");
        }
        if ((this.intValue & 2) != 0 && ";".equals(key.label)) {
            handleCharAt(key, "*");
        }
        if ((this.intValue & 4) != 0 && "~".equals(key.label)) {
            handleCharAt(key, "^");
        }
        if ((this.intValue & 8) == 0 || !"r".equals(key.label)) {
            return;
        }
        handleCharAt(key, "$");
    }

    private void handleCharAt(Keyboard.Key key, String label) {
        key.label = label;
        if (key.codes == null) {
            key.codes = new int[1];
        }
        key.codes[0] = label.charAt(0);
    }

    public static void handleView(View view, int flags) {
        Tools.showMemoryRange(view, new FocusChangeListener(flags));
    }

    private void runP() {
        this.flag2 = !this.flag2;
        runKeyboard();
    }

    private void runQ() {
        this.flag = !this.flag;
        runKeyboard();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000b  */
    private void runKeyboard() {
        boolean internal = false;
        if (this.flag3) {
            internal = (Config.intValue2 & 1) != 0;
        }
        setKeyboard(internal);
    }

    private void runConfigKbdSmall() {
        Config.getOption(R.id.config_kbd_small).intValue6 = (Config.intValue2 & 64) == 0 ? 1 : 0;
        Config.save();
        runKeyboard();
    }

    private void setKeyboard(boolean internal) {
        boolean hex = this.flag;
        boolean fn = this.flag2;
        boolean small = (Config.intValue2 & 64) != 0;
        int xmlLayoutId = this.flag4 ? R.xml.empty : R.xml.keyboard;
        Keyboard keyboard = new Keyboard(MainService.context, xmlLayoutId, getKExt(internal, hex, fn, small));
        if (!this.flag4) {
            if (hex && keyboard.getKeys().size() == 0) {
                keyboard = new Keyboard(MainService.context, xmlLayoutId, getKExt(internal, false, fn, small));
                hex = false;
            }
            if (fn && keyboard.getKeys().size() == 0) {
                keyboard = new Keyboard(MainService.context, xmlLayoutId, getKExt(internal, hex, false, small));
                fn = false;
            }
            if (small && keyboard.getKeys().size() == 0) {
                keyboard = new Keyboard(MainService.context, xmlLayoutId, getKExt(internal, hex, fn, false));
            }
        }
        SparseIntArray keysPerRow = new SparseIntArray();
        for (Keyboard.Key key : keyboard.getKeys()) {
            if (key != null) {
                int rowY = key.y;
                keysPerRow.put(rowY, keysPerRow.get(rowY, 0) + 1);
                if (!fn) {
                    handleKey(key);
                }
                int[] codes = key.codes;
                if (codes != null && codes.length != 0) {
                    int code = codes[0];
                    if (code == 5002) {
                        key.label = TextHelper.text;
                    }
                    if (code == 5003) {
                        key.label = String.valueOf(TextHelper.charValue);
                    }
                }
            }
        }
        Resources resources = getContext().getResources();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && keysPerRow.size() > 0) {
            layoutParams.width = Math.round(resources.getDimension(R.dimen.key_width) * keysPerRow.valueAt(0));
            layoutParams.height = Math.round(resources.getDimension(R.dimen.key_height) * keysPerRow.size());
            setLayoutParams(layoutParams);
            WriteHelper.getD("Kbd: " + keysPerRow.valueAt(0) + " x " + keysPerRow.size() + "; " + layoutParams.width + 'x' + layoutParams.height + "; " + keyboard.getMinWidth() + 'x' + keyboard.getHeight());
        }
        if (this.flag5) {
            post(new Task(this, keyboard));
        } else {
            setKeyboard(keyboard);
        }
    }

    public void handleAddFlags(Window window) {
        this.weakReference = new WeakReference(window);
        if (!this.flag3 || (Config.intValue2 & 1) == 0) {
            window.clearFlags(131072);
        } else {
            window.addFlags(131072);
        }
        runKeyboard();
        View decorView = window.getDecorView();
        Window.Callback callback = window.getCallback();
        if ((callback instanceof InternalKeyboardCallback) && decorView.getWidth() == 0) {
            ((InternalKeyboardCallback) callback).setInternalKeyboard2(this);
        } else {
            runConfiguration();
        }
    }

    public int getFlags() {
        return this.intValue;
    }

    public void handleWindow(View view, boolean show) {
        if (view != null) {
            try {
                Window window = getWindow();
                if (window != null) {
                    Tools.handleWindowToken(window, view, show);
                }
                if (show) {
                    setKeyboard(false);
                } else {
                    runKeyboard();
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed show/hide kbd: " + show, e);
            }
        }
    }

    public void runConfiguration() {
        int orientation;
        Window window = getWindow();
        if (window == null || this.intValue2 == (orientation = MainService.context.getResources().getConfiguration().orientation)) {
            return;
        }
        this.intValue2 = orientation;
        handleMeasuredWidth(window, orientation != 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0030. Please report as an issue. */
    void handleText(int primaryCode) {
        String source = null;
        int code = 0;
        String strValueOf;
        char c2;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        View currentFocus = window.getCurrentFocus();
        if (currentFocus instanceof EditText) {
            EditText editText = (EditText) currentFocus;
            int selectionStart = Math.max(editText.getSelectionStart(), 0);
            int selectionEnd = Math.max(editText.getSelectionEnd(), 0);
            if (primaryCode >= 5000) {
                switch (primaryCode) {
                    case 5000:
                        code = 67;
                        break;
                    case 5001:
                        code = 112;
                        break;
                    case 5002:
                        source = TextHelper.text;
                        break;
                    case 5003:
                        source = String.valueOf(TextHelper.charValue);
                        break;
                    case 5004:
                    case 5005:
                        boolean sendKey;
                        if (selectionStart != selectionEnd) {
                            sendKey = true;
                        } else if (selectionStart == 0) {
                            sendKey = primaryCode == 5005 && editText.getText().length() != 0;
                        } else {
                            sendKey = selectionStart != editText.getText().length() || primaryCode != 5005;
                        }
                        if (sendKey) {
                            code = primaryCode == 5004 ? 21 : 22;
                        }
                        break;
                    case 5006:
                        runQ();
                        break;
                    case 5007:
                        ClickEditHelper.handleClickEdit(editText);
                        break;
                    case 5008:
                        Tools.handleEditText(editText);
                        break;
                    case 5009:
                        runConfigKbdSmall();
                        break;
                    case 5010:
                        runP();
                        break;
                    default:
                        break;
                }
            }
            else {
                source = String.valueOf((char) primaryCode);
            }
            if (source != null) {
                editText.getText().replace(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd), source, 0, source.length());
                editText.setSelection(Math.max(editText.getSelectionStart(), editText.getSelectionEnd()));
            }
            if (code != 0) {
                try {
                    editText.dispatchKeyEvent(new KeyEvent(0, code));
                    editText.dispatchKeyEvent(new KeyEvent(1, code));
                } catch (Throwable e) {
                    WriteHelper.getL("Failed send key to app", e);
                    return;
                }
            }
        }
    }

    void handleL(int primaryCode, int[] keyCodes) {
        this.flag5 = true;
        try {
            handleText(primaryCode);
            this.flag5 = false;
        } catch (Throwable e) {
            this.flag5 = false;
            throw e;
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
    public void sendAccessibilityEvent(int eventType) {
        try {
            super.sendAccessibilityEvent(eventType);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public void setAllowUseInternal(boolean allow) {
        this.flag3 = allow;
    }

    public void setFlags(int flags) {
        this.intValue = flags;
    }

    public void setHideKeyboard(boolean hide) {
        boolean wasHidden = this.flag4;
        this.flag4 = hide;
        if (wasHidden != hide) {
            runKeyboard();
        }
    }

    public void runT() {
        runKeyboard();
        runConfiguration();
    }

    /** While its view is focused, adds extra wildcard-key flags to the internal keyboard. */
    static class FocusChangeListener implements View.OnFocusChangeListener {

        int intValue = -1;

        final int intValue2;

        FocusChangeListener(int flags) {
            this.intValue2 = flags;
        }

        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            if ((Config.intValue2 & 1) == 0)
                return;
            InternalKeyboard internalKeyboard = (InternalKeyboard) v.getRootView().findViewById(R.id.keyboard);
            if (internalKeyboard == null)
                return;
            // Remember the keyboard's own flags on first focus change.
            if (this.intValue == -1)
                this.intValue = internalKeyboard.getFlags();
            internalKeyboard.setFlags((hasFocus ? this.intValue2 : 0) | this.intValue);
            internalKeyboard.runT();
        }
    }

    /** Forwards key presses of the internal keyboard to InternalKeyboard; other events are ignored. */
    static class KeyboardActionListener implements KeyboardView.OnKeyboardActionListener {

        final InternalKeyboard internalKeyboard2;

        KeyboardActionListener(InternalKeyboard internalKeyboard) {
            this.internalKeyboard2 = internalKeyboard;
        }

        @Override
        public void onKey(int primaryCode, int[] keyCodes) {
            this.internalKeyboard2.handleL(primaryCode, keyCodes);
        }

        @Override
        public void onPress(int primaryCode) {
        }

        @Override
        public void onRelease(int primaryCode) {
        }

        @Override
        public void onText(CharSequence text) {
        }

        @Override
        public void swipeDown() {
        }

        @Override
        public void swipeLeft() {
        }

        @Override
        public void swipeRight() {
        }

        @Override
        public void swipeUp() {
        }
    }

    /** Sets a keyboard layout after the current key event (changing it inside onKey is unsafe). */
    static class Task implements Runnable {

        final Keyboard keyboard2;

        final InternalKeyboard internalKeyboard2;

        Task(InternalKeyboard internalKeyboard, Keyboard keyboard) {
            this.internalKeyboard2 = internalKeyboard;
            this.keyboard2 = keyboard;
        }

        @Override
        public void run() {
            this.internalKeyboard2.setKeyboard(this.keyboard2);
        }
    }

}
