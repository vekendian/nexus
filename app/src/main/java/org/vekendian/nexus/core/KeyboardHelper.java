package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListView;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import java.util.Collection;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.ShowApp;
import org.vekendian.nexus.util.Tools;


/** Builds and shows AlertDialogs on the UI thread, turning them into overlay windows while the service runs. */
public abstract class KeyboardHelper {

    static final Runnable RUNNABLE = new Task();

    /** Number of overlay dialogs currently shown. */
    private static volatile int shownDialogCount = 0;

    private static final List SHOW_LISTENER_HOLDERS = new ArrayList();

    private static final List DISMISS_LISTENER_HOLDERS = new ArrayList();

    /** Overlay dialogs that may still be on screen (weak references). */
    private static ArrayList trackedDialogs = new ArrayList();

    public static AlertDialog.Builder getBuilder() {
        return getBuilder2(Tools.getContext2());
    }

    public static AlertDialog.Builder getBuilder2(Context context) {
        return org.vekendian.nexus.modules.NexusHost.dialogBuilder(context);
    }

    private static void nexusStyleDialog(AlertDialog dialog) {
        try {
            Context context = dialog.getContext();
            Window window = dialog.getWindow();
            if (window != null && context != null) {
                window.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.nexus_bg_dialog));
            }
        } catch (Throwable ignored) {
        }
    }

    private static void nexusStylePrimary(AlertDialog dialog) {
        try {
            Button button = dialog.getButton(DialogInterface.BUTTON_POSITIVE);
            if (button != null) {
                button.setBackgroundResource(R.drawable.nexus_bg_primary);
                button.setTextColor(0xff1a1a1c);
            }
        } catch (Throwable ignored) {
        }
    }

    private static void nexusRegisterDialog(AlertDialog dialog) {
        try {
            Object owner = org.vekendian.nexus.modules.JavaGuiCleanup.currentOwner();
            if (owner == null
                    || (owner instanceof Thread
                    && owner == android.os.Looper.getMainLooper().getThread())) {
                // No script is running: an app dialog must survive script teardown.
                return;
            }
            if (org.vekendian.nexus.script.Script.s1 == null) {
                org.vekendian.nexus.script.Script.s1 = new ArrayList();
            }
            org.vekendian.nexus.script.Script.s1.add(new Object[]{dialog, owner});
        } catch (Throwable ignored) {
        }
    }

    /** Dismisses every tracked overlay dialog that is still showing. */
    public static void runShowing() {
        for (Object reference : trackedDialogs) {
            AlertDialog alertDialog = (AlertDialog) ((WeakReference) reference).get();
            if (alertDialog == null) {
                continue;
            }
            try {
                if (alertDialog.isShowing()) {
                    Tools.handleClass(alertDialog);
                }
            } catch (Throwable e) {
                WriteHelper.getS("Failed dismiss dialog: " + alertDialog, e);
            }
        }
        if (MainService.instance != null) {
            MainService.instance.runT2();
        }
    }

    private static void prepareWindow(AlertDialog alertDialog) {
        Window window = alertDialog.getWindow();
        window.setCallback(new InternalKeyboardCallback(window.getCallback()));
        if (isServiceStopped()) {
            window.clearFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
            return;
        }
        window.setType(FloatWindowParams.getWindowType());
        Tools.handleAttributes(window);
        if ((Config.intValue2 & 2) != 0) {
            window.addFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        }
    }

    /** Wraps the list item click listener so a crash in it closes the dialog instead of the app. */
    private static void wrapItemClickListener(AlertDialog alertDialog) {
        ListView listView;
        try {
            listView = alertDialog.getListView();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            listView = null;
        }
        if (listView == null) {
            return;
        }
        try {
            AdapterView.OnItemClickListener listener = listView.getOnItemClickListener();
            if (listener == null || listener instanceof ToolsItemClickListener) {
                return;
            }
            listView.setOnItemClickListener(new ToolsItemClickListener(alertDialog, listener, null));
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    static void runRemoveCallbacks() {
        if (MainService.instance == null) {
            return;
        }
        shownDialogCount--;
        if (shownDialogCount <= 0) {
            LooperHelper.getHandler4().removeCallbacks(RUNNABLE);
            MainService.instance.showApp.runC();
            shownDialogCount = 0;
        }
    }

    private static boolean isServiceStopped() {
        return MainService.instance == null;
    }

    /** Starts tracking a system-window dialog (window type >= 2000) and drops references to collected ones. */
    public static void handleClear(AlertDialog alertDialog) {
        if (alertDialog.getWindow().getAttributes().type < 2000) {
            return;
        }
        ArrayList<WeakReference> oldDialogs = trackedDialogs;
        ArrayList newDialogs = new ArrayList();
        for (WeakReference reference : oldDialogs) {
            AlertDialog trackedDialog = (AlertDialog) reference.get();
            if (trackedDialog != null && trackedDialog != alertDialog) {
                newDialogs.add(reference);
            }
        }
        newDialogs.add(new WeakReference(alertDialog));
        trackedDialogs = newDialogs;
        oldDialogs.clear();
        oldDialogs.trimToSize();
    }

    static void handleListView2(AlertDialog alertDialog, Inner4 state, Runnable onItemSelected) {
        ListView listView = alertDialog.getListView();
        if (listView == null) {
            return;
        }
        AdapterView.OnItemClickListener listener = listView.getOnItemClickListener();
        if (listener instanceof ItemClickItemClickListener) {
            return;
        }
        listView.setOnItemClickListener(new ItemClickItemClickListener(listener, state, onItemSelected, null));
    }

    /** Adds a dismiss listener; all listeners of one dialog are fanned out by a single composite listener. */
    public static void handleOnDismissListener(AlertDialog alertDialog, DialogInterface.OnDismissListener dismissListener) {
        List holders = DISMISS_LISTENER_HOLDERS;
        Inner2 holder = null;
        for (int index = 0; index < holders.size(); index++) {
            Inner2 candidate = (Inner2) holders.get(index);
            AlertDialog heldDialog = candidate == null ? null : (AlertDialog) candidate.weakReference2.get();
            if (heldDialog == null) {
                holders.remove(index);
                index--;
            } else if (heldDialog == alertDialog) {
                holder = candidate;
            }
        }
        if (holder == null) {
            ContainsDismissListener compositeListener = new ContainsDismissListener(null);
            alertDialog.setOnDismissListener(compositeListener);
            holder = new Inner2(alertDialog, compositeListener);
            holders.add(holder);
        }
        ((ContainsDismissListener) holder.weakReference3.get()).handleContains(dismissListener);
    }

    /** Adds a show listener; all listeners of one dialog are fanned out by a single composite listener. */
    public static void handleOnShowListener(AlertDialog alertDialog, DialogInterface.OnShowListener showListener) {
        List holders = SHOW_LISTENER_HOLDERS;
        Inner3 holder = null;
        for (int index = 0; index < holders.size(); index++) {
            Inner3 candidate = (Inner3) holders.get(index);
            AlertDialog heldDialog = candidate == null ? null : (AlertDialog) candidate.weakReference2.get();
            if (heldDialog == null) {
                holders.remove(index);
                index--;
            } else if (heldDialog == alertDialog) {
                holder = candidate;
            }
        }
        if (holder == null) {
            ToolsShowListener compositeListener = new ToolsShowListener(null);
            alertDialog.setOnShowListener(compositeListener);
            holder = new Inner3(alertDialog, compositeListener);
            holders.add(holder);
        }
        ((ToolsShowListener) holder.weakReference3.get()).handleContains(showListener);
    }

    public static AlertDialog getAlertDialog(AlertDialog alertDialog) {
        applyOnEditorAction(alertDialog, null);
        return alertDialog;
    }

    public static AlertDialog applyOnEditorAction(AlertDialog alertDialog, android.widget.EditText editText) {
        if (editText != null) {
            editText.setOnEditorActionListener(new EditorActionListener_2(alertDialog));
        }
        prepareWindow(alertDialog);
        LooperHelper.handleRunnable3(new Task2(alertDialog));
        return alertDialog;
    }

    public static void handleBuilder(AlertDialog.Builder builder) {
        handleBuilder3(builder, null);
    }

    public static void handleBuilder2(AlertDialog.Builder builder, Context context) {
        handleBuilder3(builder, null);
    }

    public static void handleBuilder3(AlertDialog.Builder builder, org.vekendian.nexus.ui.edit.EditText editText) {
        LooperHelper.handleRunnable3(new EditTextTask(builder, editText));
    }

    /** Shows the dialog and runs {@code fallback} after 3 s unless the dialog appears (optionally again 5 s after dismiss). */
    public static void handlePostDelayed(AlertDialog alertDialog, Runnable fallback, boolean repostOnDismiss) {
        handleOnShowListener(alertDialog, new RemoveCallbacksShowListener(fallback));
        if (repostOnDismiss) {
            handleOnDismissListener(alertDialog, new PostDelayedDismissListener(fallback));
        }
        LooperHelper.getHandler4().postDelayed(fallback, 3000L);
        WriteHelper.getD(fallback + ": 10_");
        getAlertDialog(alertDialog);
        WriteHelper.getD(fallback + ": 20_");
    }

    public static void handleBuilder4(AlertDialog.Builder builder) {
        ExitHelper.handleStart(new Task3(builder));
    }

    /** Shows the dialog and, while the service runs, configures it as an overlay window with the internal keyboard. */
    static void handleKeyboard(AlertDialog alertDialog) {
        nexusStyleDialog(alertDialog);
        handleOnShowListener(alertDialog, null);
        alertDialog.show();
        nexusRegisterDialog(alertDialog);
        nexusStylePrimary(alertDialog);
        try {
            org.vekendian.nexus.modules.NexusHost.clampDialogHeight(alertDialog);
        } catch (Throwable ignored) {
        }
        if (isServiceStopped()) {
            return;
        }
        wrapItemClickListener(alertDialog);
        Window window = alertDialog.getWindow();
        View decorView = window.getDecorView();
        InternalKeyboard internalKeyboard = (InternalKeyboard) decorView.findViewById(R.id.keyboard);
        if (internalKeyboard != null) {
            internalKeyboard.handleAddFlags(window);
        }
        boolean showSoftInput = Tools.isVisibility(decorView) && (internalKeyboard == null || (Config.intValue2 & 1) == 0);
        window.setSoftInputMode((showSoftInput ? WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE : WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN) | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        Tools.handleView3(decorView);
        ShowApp.handleClear(window);
        Handler handler = LooperHelper.getHandler4();
        handler.removeCallbacks(RUNNABLE);
        handler.postDelayed(RUNNABLE, 100L);
        if (shownDialogCount <= 0) {
            shownDialogCount = 1;
        } else {
            shownDialogCount++;
        }
        handleOnDismissListener(alertDialog, null);
        handleClear(alertDialog);
    }

    /** Shows a fail-closed dialog: {@code onNotShown} runs if it did not appear within 3 s, {@code onItemSelected} after the first item click. */
    public static void handlePostDelayed2(AlertDialog alertDialog, Runnable onItemSelected, Runnable onNotShown) {
        Inner4 state = new Inner4(null);
        Handler handler = LooperHelper.getHandler4();
        ShowingTask watchdog = new ShowingTask(alertDialog, state, onNotShown);
        handleOnShowListener(alertDialog, new RemoveCallbacksShowListener2(state, handler, watchdog, alertDialog, onItemSelected));
        handleOnDismissListener(alertDialog, new DismissListener(state));
        handler.postDelayed(watchdog, 3000L);
        getAlertDialog(alertDialog);
    }

    static void runV() {
        if (MainService.instance == null) {
            return;
        }
        MainService.instance.showApp.runP();
        if (MainService.instance.view10 == MainService.instance.view8) {
            return;
        }
        MainService.instance.showApp.runM();
    }

    public static void handleShow(AlertDialog alertDialog) {
        nexusStyleDialog(alertDialog);
        try {
            alertDialog.show();
            nexusStylePrimary(alertDialog);
            nexusRegisterDialog(alertDialog);
        } catch (WindowManager.BadTokenException unused) {
            getAlertDialog(alertDialog);
        }
        try {
            org.vekendian.nexus.modules.NexusHost.clampDialogHeight(alertDialog);
        } catch (Throwable ignored) {
        }
    }

    /** IME "done/search/send/go" action on an input confirms its dialog (clicks the visible positive button). */
    public static class EditorActionListener_2 implements TextView.OnEditorActionListener {

        private WeakReference dialogRef;

        public EditorActionListener_2(AlertDialog alertDialog) {
            dialogRef = new WeakReference(alertDialog);
        }

        @Override
        public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
            if (actionId != 6 && actionId != 3 && actionId != 4 && actionId != 2)
                return false;
            Object dialog = dialogRef.get();
            if (dialog instanceof AlertDialog) {
                Button positiveButton = ((AlertDialog) dialog).getButton(DialogInterface.BUTTON_POSITIVE);
                if (positiveButton != null && positiveButton.getVisibility() == View.VISIBLE) {
                    Tools.isCallOnClick(positiveButton);
                    return true;
                }
            }
            if (dialog instanceof DialogInterface.OnClickListener) {
                ((DialogInterface.OnClickListener) dialog).onClick(null, DialogInterface.BUTTON_POSITIVE);
                return true;
            }
            if (dialog instanceof View.OnClickListener) {
                ((View.OnClickListener) dialog).onClick(v);
                return true;
            }
            return false;
        }
    }

    static class Inner2 {

        public WeakReference weakReference2;

        public WeakReference weakReference3;

        public Inner2(AlertDialog dialog, ContainsDismissListener listener) {
            this.weakReference2 = new WeakReference(dialog);
            this.weakReference3 = new WeakReference(listener);
        }
    }

    static class Inner3 {

        public WeakReference weakReference2;

        public WeakReference weakReference3;

        public Inner3(AlertDialog dialog, ToolsShowListener listener) {
            this.weakReference2 = new WeakReference(dialog);
            this.weakReference3 = new WeakReference(listener);
        }
    }

    static class DismissListener implements DialogInterface.OnDismissListener {

        final Inner4 keyboardHelper4;

        DismissListener(Inner4 state) {
            this.keyboardHelper4 = state;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            this.keyboardHelper4.runA();
        }
    }

    static class EditTextTask implements Runnable {

        final AlertDialog.Builder alertDialog$Builder2;

        final org.vekendian.nexus.ui.edit.EditText editText2;

        EditTextTask(AlertDialog.Builder builder, org.vekendian.nexus.ui.edit.EditText editText) {
            this.alertDialog$Builder2 = builder;
            this.editText2 = editText;
        }

        @Override
        public void run() {
            KeyboardHelper.applyOnEditorAction(this.alertDialog$Builder2.create(), this.editText2);
        }
    }

    static class ItemClickItemClickListener implements AdapterView.OnItemClickListener {

        private final AdapterView.OnItemClickListener adapterView$OnItemClickListener2;

        private final Inner4 keyboardHelper4;

        private final Runnable runnable2;

        private ItemClickItemClickListener(AdapterView.OnItemClickListener listener, Inner4 state, Runnable onItemSelected) {
            this.adapterView$OnItemClickListener2 = listener;
            this.keyboardHelper4 = state;
            this.runnable2 = onItemSelected;
        }

        ItemClickItemClickListener(AdapterView.OnItemClickListener listener, Inner4 state, Runnable onItemSelected, Task unused) {
            this(listener, state, onItemSelected);
        }

        @Override
        public void onItemClick(AdapterView parent, View view, int position, long id) {
            boolean firstHandled = this.keyboardHelper4.isB();
            AdapterView.OnItemClickListener listener = this.adapterView$OnItemClickListener2;
            if (listener != null) {
                try {
                    listener.onItemClick(parent, view, position, id);
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            if (!firstHandled || this.runnable2 == null) {
                return;
            }
            LooperHelper.getHandler4().post(this.runnable2);
        }
    }

    static class PostDelayedDismissListener implements DialogInterface.OnDismissListener {

        final Runnable runnable2;

        PostDelayedDismissListener(Runnable fallback) {
            this.runnable2 = fallback;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            WriteHelper.getD(this.runnable2 + ": 40_");
            LooperHelper.getHandler4().postDelayed(this.runnable2, 5000L);
        }
    }

    static class RemoveCallbacksShowListener implements DialogInterface.OnShowListener {

        final Runnable runnable2;

        RemoveCallbacksShowListener(Runnable fallback) {
            this.runnable2 = fallback;
        }

        @Override
        public void onShow(DialogInterface dialog) {
            WriteHelper.getD(this.runnable2 + ": 30_");
            LooperHelper.getHandler4().removeCallbacks(this.runnable2);
        }
    }

    static class RemoveCallbacksShowListener2 implements DialogInterface.OnShowListener {

        final Inner4 keyboardHelper4;

        final Handler handler2;

        final Runnable runnable3;

        final AlertDialog alertDialog2;

        final Runnable runnable22;

        RemoveCallbacksShowListener2(Inner4 state, Handler handler, Runnable watchdog, AlertDialog alertDialog, Runnable onItemSelected) {
            this.keyboardHelper4 = state;
            this.handler2 = handler;
            this.runnable3 = watchdog;
            this.alertDialog2 = alertDialog;
            this.runnable22 = onItemSelected;
        }

        @Override
        public void onShow(DialogInterface dialog) {
            this.keyboardHelper4.flag = true;
            this.handler2.removeCallbacks(this.runnable3);
            KeyboardHelper.handleListView2(this.alertDialog2, this.keyboardHelper4, this.runnable22);
        }
    }

    static class ShowingTask implements Runnable {

        final AlertDialog alertDialog2;

        final Inner4 keyboardHelper4;

        final Runnable runnable2;

        ShowingTask(AlertDialog alertDialog, Inner4 state, Runnable onNotShown) {
            this.alertDialog2 = alertDialog;
            this.keyboardHelper4 = state;
            this.runnable2 = onNotShown;
        }

        @Override
        public void run() {
            if (this.alertDialog2.isShowing()) {
                this.keyboardHelper4.runA();
                return;
            }
            if (this.keyboardHelper4.isC()) {
                WriteHelper.getD("Fail-closed dialog was not shown");
                Runnable onNotShown = this.runnable2;
                if (onNotShown != null) {
                    onNotShown.run();
                }
            }
        }
    }

    static class Task2 implements Runnable {

        final AlertDialog alertDialog2;

        Task2(AlertDialog alertDialog) {
            this.alertDialog2 = alertDialog;
        }

        @Override
        public void run() {
            try {
                KeyboardHelper.handleKeyboard(this.alertDialog2);
            } catch (Throwable e) {
                WriteHelper.getL("Failed show dialog on service", e);
            }
        }
    }

    static class Task3 implements Runnable {

        final AlertDialog.Builder alertDialog$Builder2;

        Task3(AlertDialog.Builder builder) {
            this.alertDialog$Builder2 = builder;
        }

        @Override
        public void run() {
            KeyboardHelper.handleBuilder3(this.alertDialog$Builder2, null);
        }
    }

    static class ToolsItemClickListener implements AdapterView.OnItemClickListener {

        final AdapterView.OnItemClickListener adapterView$OnItemClickListener2;

        final AlertDialog alertDialog2;

        private ToolsItemClickListener(AlertDialog alertDialog, AdapterView.OnItemClickListener listener) {
            this.adapterView$OnItemClickListener2 = listener;
            this.alertDialog2 = alertDialog;
        }

        ToolsItemClickListener(AlertDialog alertDialog, AdapterView.OnItemClickListener listener, Task unused) {
            this(alertDialog, listener);
        }

        @Override
        public void onItemClick(AdapterView parent, View view, int position, long id) {
            try {
                this.adapterView$OnItemClickListener2.onItemClick(parent, view, position, id);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                Tools.handleClass(this.alertDialog2);
            }
        }
    }

    static class Inner4 {

        volatile boolean flag;

        private boolean flag2;

        private Inner4() {
            this.flag = false;
            this.flag2 = false;
        }

        Inner4(Task unused) {
            this();
        }

        synchronized void runA() {
            try {
                this.flag2 = true;
            } catch (Throwable e) {
                throw e;
            }
        }

        synchronized boolean isB() {
            try {
                if (this.flag2) {
                    return false;
                }
                this.flag2 = true;
                return true;
            } catch (Throwable e) {
                throw e;
            }
        }

        synchronized boolean isC() {
            try {
                if (!this.flag2 && !this.flag) {
                    this.flag2 = true;
                    return true;
                }
                return false;
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static class ContainsDismissListener implements DialogInterface.OnDismissListener {

        private final List list;

        private ContainsDismissListener() {
            this.list = new ArrayList();
        }

        ContainsDismissListener(Task unused) {
            this();
        }

        public void handleContains(DialogInterface.OnDismissListener listener) {
            if (listener == null || this.list.contains(listener)) {
                return;
            }
            this.list.add(listener);
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            KeyboardHelper.runRemoveCallbacks();
            for (DialogInterface.OnDismissListener listener : (Collection<DialogInterface.OnDismissListener>) this.list) {
                if (listener != null) {
                    listener.onDismiss(dialog);
                }
            }
        }
    }

    static class ToolsShowListener implements DialogInterface.OnShowListener {

        private final List list;

        private ToolsShowListener() {
            this.list = new ArrayList();
        }

        ToolsShowListener(Task unused) {
            this();
        }

        public void handleContains(DialogInterface.OnShowListener listener) {
            if (listener == null || this.list.contains(listener)) {
                return;
            }
            this.list.add(listener);
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.handleCancel((AlertDialog) dialog);
            for (DialogInterface.OnShowListener listener : (Collection<DialogInterface.OnShowListener>) this.list) {
                if (listener != null) {
                    listener.onShow(dialog);
                }
            }
        }
    }

    static class Task implements Runnable {
        Task() {
        }

        @Override
        public void run() {
            KeyboardHelper.runV();
        }
    }

}
