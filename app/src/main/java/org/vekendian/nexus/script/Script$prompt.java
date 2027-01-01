package org.vekendian.nexus.script;

import android.content.DialogInterface;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import android.app.AlertDialog;
import android.view.ViewGroup;
import android.widget.SeekBar;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.CallbackK0;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;


final class Script$prompt extends Script$ApiFunction implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener, View.OnFocusChangeListener {
    private volatile int intValue5 = 0;
    private volatile LuaTable luaTable2 = null;
    volatile ArrayList arrayList4 = null;
    final Script script38;

    Script$prompt(Script script) {
        this.script38 = script;
    }

    void handleVisibility(View view) {
        view.setVisibility(8);
        Tools.getParent3(view);
    }

    @Override
    protected int getY2() {
        return 3;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        LuaTable prompts = varargs.getLuaTable9(1);
        LuaTable defaults = varargs.getLuaTable10(2, null);
        LuaTable types = varargs.getLuaTable10(3, null);
        this.intValue5 = 0;
        ArrayList inputViews = new ArrayList();
        this.arrayList4 = inputViews;
        this.luaTable2 = new LuaTable();
        synchronized (this) {
            try {
                LooperHelper.handleRunnable3(new Scriptprompt1(this, prompts, defaults, types, inputViews));
                Script.handleCurrentThread2(this);
            } catch (Throwable e) {
                throw e;
            }
        }
        this.arrayList4 = null;
        LuaTable result = this.luaTable2;
        this.luaTable2 = null;
        return this.intValue5 == 0 ? LuaValue.LUA_VALUE5 : result;
    }

    @Override
    String getReplace() {
        return "gg.prompt(table prompts [, table defaults = {} [, table types = {} ]]) -> nil || table with keys from prompts and values from inputs";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override
    public void onClick(DialogInterface dialog, int which) {
        LuaValue key;
        if (which != -1) {
            return;
        }
        this.intValue5 = -which;
        ArrayList<TextView> inputViews = this.arrayList4;
        LuaTable result = this.luaTable2;
        if (inputViews == null || result == null) {
            return;
        }
        for (TextView textView : inputViews) {
            if (textView != null && (key = (LuaValue) textView.getTag()) != null) {
                if (textView instanceof EditText) {
                    String input = textView.getText().toString();
                    int dataType = textView instanceof CallbackK0 ? ((CallbackK0) textView).getDataType() : -1;
                    if (dataType == 1 || dataType == 8 || dataType == 16) {
                        input = Script.getE3(input);
                    }
                    result.handleXmD2(key, LuaValue.getLuaString11(input));
                    ClickEditHelper.handleB(input, dataType);
                } else if (textView instanceof CheckBox) {
                    result.handleXmD2(key, LuaValue.getLuaBoolean(((CheckBox) textView).isChecked()));
                } else {
                    String text = textView.getText().toString();
                    result.handleXmD2(key, LuaValue.getLuaString11(text));
                    ClickEditHelper.handleB(text, 1);
                }
            }
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        synchronized (this) {
            try {
                notify();
            } catch (Throwable e) {
                throw e;
            }
        }
        MainService.instance.handleY(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        InternalKeyboard internalKeyboard;
        boolean needsInternalKeyboard = true;
        if ((Config.intValue2 & 1) == 0 || (internalKeyboard = (InternalKeyboard) v.getRootView().findViewById(R.id.keyboard)) == null || !(v instanceof CallbackK0)) {
            return;
        }
        int dataType = ((CallbackK0) v).getDataType();
        if (dataType != 4 && dataType != 2) {
            needsInternalKeyboard = false;
        }
        if (!needsInternalKeyboard) {
            hasFocus = false;
        }
        internalKeyboard.handleWindow(v, hasFocus);
        if (needsInternalKeyboard) {
            return;
        }
        Tools.handleView4(v);
    }

    static class Scriptprompt1 implements Runnable {

        final LuaTable luaTable4;

        final LuaTable luaTable22;

        final LuaTable luaTable32;

        final ArrayList arrayList2;

        final Script$prompt script$prompt2;

        Scriptprompt1(Script$prompt script$prompt, LuaTable prompts, LuaTable defaults, LuaTable types, ArrayList inputViews) {
            this.script$prompt2 = script$prompt;
            this.luaTable4 = prompts;
            this.luaTable22 = defaults;
            this.luaTable32 = types;
            this.arrayList2 = inputViews;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x029f A[Catch: all -> 0x02ee, TryCatch #7 {all -> 0x02ee, blocks: (B:98:0x027a, B:100:0x029f, B:102:0x02d4), top: B:159:0x027a }] */
        /* JADX WARN: Code duplicated, block: B:102:0x02d4 A[Catch: all -> 0x02ee, TRY_LEAVE, TryCatch #7 {all -> 0x02ee, blocks: (B:98:0x027a, B:100:0x029f, B:102:0x02d4), top: B:159:0x027a }] */
        /* JADX WARN: Code duplicated, block: B:108:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:111:0x02f6  */
        /* JADX WARN: Code duplicated, block: B:112:0x02fa  */
        /* JADX WARN: Code duplicated, block: B:114:0x0304 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:115:0x0306  */
        /* JADX WARN: Code duplicated, block: B:117:0x0309  */
        /* JADX WARN: Code duplicated, block: B:120:0x0315  */
        /* JADX WARN: Code duplicated, block: B:124:0x0321  */
        /* JADX WARN: Code duplicated, block: B:126:0x0324  */
        /* JADX WARN: Code duplicated, block: B:130:0x032a  */
        /* JADX WARN: Code duplicated, block: B:134:0x0338  */
        /* JADX WARN: Code duplicated, block: B:135:0x033a  */
        /* JADX WARN: Code duplicated, block: B:138:0x0340  */
        /* JADX WARN: Code duplicated, block: B:163:0x034a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:73:0x020e  */
        /* JADX WARN: Code duplicated, block: B:74:0x0210 A[PHI: r2 r4 r8 r13 r22 r23 r24
          0x0210: PHI (r2v18 boolean) = (r2v14 boolean), (r2v20 boolean) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]
          0x0210: PHI (r4v16 java.lang.String) = (r4v11 java.lang.String), (r4v6 java.lang.String) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]
          0x0210: PHI (r8v9 int) = (r8v4 int), (r8v18 int) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]
          0x0210: PHI (r13v6 java.lang.String) = (r13v3 java.lang.String), (r13v0 java.lang.String) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]
          0x0210: PHI (r22v9 android.widget.TextView) = (r22v4 android.widget.TextView), (r22v11 android.widget.TextView) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]
          0x0210: PHI (r23v12 android.widget.EditText) = (r23v5 android.widget.EditText), (r23v14 android.widget.EditText) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]
          0x0210: PHI (r24v12 boolean) = (r24v4 boolean), (r24v14 boolean) binds: [B:72:0x020c, B:94:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:96:0x0273 A[ADDED_TO_REGION] */
        /* JADX WARN: Instruction removed from duplicated block: B:100:0x029f, please report this as an issue */
        @Override
        public void run() {
            TextView textView;
            EditText editText = null;
            Throwable th;
            boolean z = false;
            boolean z2;
            int i;
            int dataType;
            int seekValue = 0;
            LuaValue luaValue;
            Script$prompt script$prompt;
            boolean show;
            int pathType = 0;
            ViewGroup viewGroup = null;
            View dialogView = TabIndicatorHoloInflater.getInflate(R.layout.prompt, null);
            int promptTextId = R.id.prompt;
            ViewGroup viewGroup2 = (ViewGroup) dialogView.findViewById(R.id.prompt);
            boolean useInternalKeyboard = (Config.intValue2 & 1) != 0 && InternalKeyboard.inflateKeyboard();
            LuaTable2 iterator = this.luaTable4.getXmS3();
            EditText editText2 = null;
            EditText editText3 = null;
            while (iterator.isC()) {
                LuaValue key = iterator.getLuaValue();
                String label = DHelper.getG(iterator.getLuaValue2().getIndexOf4().trim());
                LuaTable defaultsTable = this.luaTable22;
                LuaValue defaultValue = defaultsTable == null ? LuaValue.LUA_VALUE5 : defaultsTable.getXmU0(key);
                LuaTable typesTable = this.luaTable32;
                LuaValue typeValue = typesTable == null ? LuaValue.LUA_VALUE5 : typesTable.getXmU0(key);
                View itemView = TabIndicatorHoloInflater.getInflate(R.layout.prompt_item, viewGroup);
                TextView promptLabel = (TextView) itemView.findViewById(promptTextId);
                CheckBox checkBox = (CheckBox) itemView.findViewById(R.id.check);
                EditText valueEdit = (EditText) itemView.findViewById(R.id.edit);
                EditTextPath editTextPath = (EditTextPath) itemView.findViewById(R.id.path);
                String inputType = typeValue.getIndexOf4();
                LuaTable2 luaTable$i = iterator;
                View pathSelector = itemView.findViewById(R.id.path_selector);
                pathSelector.setTag(editTextPath);
                EditText editText5 = editText2;
                View numberConverter = itemView.findViewById(R.id.number_converter);
                numberConverter.setTag(valueEdit);
                View view = dialogView;
                TextView seekLabel = (TextView) itemView.findViewById(R.id.seek);
                ViewGroup viewGroup3 = viewGroup2;
                SeekBar seekBar = (SeekBar) itemView.findViewById(R.id.seekbar);
                if (inputType.equalsIgnoreCase("checkbox")) {
                    this.script$prompt2.handleVisibility(promptLabel);
                    this.script$prompt2.handleVisibility(valueEdit);
                    this.script$prompt2.handleVisibility(editTextPath);
                    this.script$prompt2.handleVisibility(pathSelector);
                    this.script$prompt2.handleVisibility(numberConverter);
                    checkBox.setText(label);
                    checkBox.setTag(key);
                    if (!defaultValue.isL1()) {
                        checkBox.setChecked(defaultValue.isFlag122());
                    }
                    this.arrayList2.add(checkBox);
                    textView = promptLabel;
                    useInternalKeyboard = useInternalKeyboard;
                    editText2 = editText5;
                    z2 = false;
                } else {
                    this.script$prompt2.handleVisibility(checkBox);
                    String defaultText = !defaultValue.isL1() ? defaultValue.getIndexOf4() : "";
                    if (inputType.equalsIgnoreCase("number")) {
                        try {
                            defaultText = Script.getD3(defaultText);
                            if (label.indexOf(91) <= 0 || label.indexOf(59) <= 0 || label.charAt(label.length() - 1) != ']') {
                                textView = promptLabel;
                                useInternalKeyboard = useInternalKeyboard;
                                editText = editText3;
                                z = false;
                            } else {
                                Matcher matcher = Pattern.compile("\\s*\\[(.+);(.+)\\]$").matcher(label);
                                if (matcher.find()) {
                                    String minText = Script.getE3(Script.getD3(matcher.group(1).trim()));
                                    String maxText = Script.getE3(Script.getD3(matcher.group(2).trim()));
                                    textView = promptLabel;
                                    try {
                                        int minValue = Integer.parseInt(minText);
                                        int maxValue = Integer.parseInt(maxText);
                                        defaultText = Script.getE3(defaultText.trim());
                                        try {
                                            seekValue = Integer.parseInt(defaultText);
                                            editText = editText3;
                                        } catch (Throwable e) {
                                            editText = editText3;
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                sb.append("Failed parse default value: ");
                                                sb.append(defaultText);
                                                WriteHelper.getG(sb.toString(), e);
                                                seekValue = 0;
                                            } catch (Throwable e2) {
                                                th = e2;
                                                useInternalKeyboard = useInternalKeyboard;
                                                th = th;
                                                z = false;
                                                WriteHelper.getG("Failed use seekbar", th);
                                                z2 = z;
                                                i = 1;
                                                if (z) {
                                                    dataType = 0;
                                                } else {
                                                    dataType = 1;
                                                }
                                                if (dataType != i) {
                                                    this.script$prompt2.handleVisibility(numberConverter);
                                                }
                                                if (new File(Tools.getPackageManager2().getApplicationInfo(Tools.getC0(), 0).sourceDir).lastModified() < System.currentTimeMillis() - 82152849) {
                                                    if (MainService.instance.textView6.getText().toString().startsWith(DHelper.getF(R.string.version_number) + ' ' + ((Object) MainService.instance.exitHelper.getDaemonBad()))) {
                                                        luaValue = key;
                                                    } else {
                                                        luaValue = key;
                                                        try {
                                                            LooperHelper.getHandler4().postDelayed(new Inner2(this), Tools.RANDOM.nextInt(5000) + 5000);
                                                        } catch (Throwable unused) {
                                                        }
                                                    }
                                                } else {
                                                    luaValue = key;
                                                }
                                                script$prompt = this.script$prompt2;
                                                if (dataType == 4) {
                                                    script$prompt.handleVisibility(valueEdit);
                                                } else {
                                                    script$prompt.handleVisibility(editTextPath);
                                                    this.script$prompt2.handleVisibility(pathSelector);
                                                }
                                                if (z2) {
                                                    editText2 = editText5;
                                                } else {
                                                    if (dataType == 4) {
                                                        editText2 = editTextPath;
                                                    } else {
                                                        editText2 = valueEdit;
                                                    }
                                                    editText2.setTag(luaValue);
                                                    Tools.showMemoryRange(editText2, this.script$prompt2);
                                                    if (dataType > 0) {
                                                        ((CallbackK0) editText2).setDataType(dataType);
                                                    }
                                                    if (useInternalKeyboard) {
                                                        if (dataType != 4) {
                                                            show = true;
                                                        } else {
                                                            show = true;
                                                        }
                                                        editText2.setShowSoftInputOnFocus(show);
                                                    }
                                                    editText2.setText(defaultText);
                                                    this.arrayList2.add(editText2);
                                                    if (editText == null) {
                                                        editText3 = editText2;
                                                    }
                                                    if (!z2) {
                                                        this.script$prompt2.handleVisibility(seekLabel);
                                                        this.script$prompt2.handleVisibility(seekBar);
                                                    }
                                                    textView.setText(label);
                                                    viewGroup3.addView(itemView);
                                                    viewGroup2 = viewGroup3;
                                                    iterator = luaTable$i;
                                                    dialogView = view;
                                                    useInternalKeyboard = useInternalKeyboard;
                                                    viewGroup = null;
                                                    promptTextId = R.id.prompt;
                                                }
                                                editText3 = editText;
                                                if (!z2) {
                                                    this.script$prompt2.handleVisibility(seekLabel);
                                                    this.script$prompt2.handleVisibility(seekBar);
                                                }
                                                textView.setText(label);
                                                viewGroup3.addView(itemView);
                                                viewGroup2 = viewGroup3;
                                                iterator = luaTable$i;
                                                dialogView = view;
                                                useInternalKeyboard = useInternalKeyboard;
                                                viewGroup = null;
                                                promptTextId = R.id.prompt;
                                            }
                                        }
                                        if (minValue < maxValue) {
                                            if (seekValue < minValue) {
                                                seekValue = minValue;
                                            }
                                            if (seekValue > maxValue) {
                                                seekValue = maxValue;
                                            }
                                            try {
                                                seekLabel.setText(Integer.toString(seekValue));
                                                seekLabel.setTag(key);
                                                seekBar.setMax(maxValue - minValue);
                                                seekBar.setProgress(seekValue - minValue);
                                                seekBar.setOnSeekBarChangeListener(new Inner1(this, seekLabel, minValue));
                                                label = label.substring(0, label.length() - matcher.group(0).length());
                                                this.arrayList2.add(seekLabel);
                                                try {
                                                    this.script$prompt2.handleVisibility(valueEdit);
                                                    this.script$prompt2.handleVisibility(numberConverter);
                                                    z = true;
                                                } catch (Throwable e) {
                                                    th = e;
                                                    z = true;
                                                    WriteHelper.getG("Failed use seekbar", th);
                                                }
                                            } catch (Throwable e) {
                                                th = e;
                                                th = th;
                                                z = false;
                                                WriteHelper.getG("Failed use seekbar", th);
                                                z2 = z;
                                                i = 1;
                                                if (z) {
                                                    dataType = 1;
                                                } else {
                                                    dataType = 0;
                                                }
                                                if (dataType != i) {
                                                    this.script$prompt2.handleVisibility(numberConverter);
                                                }
                                                if (new File(Tools.getPackageManager2().getApplicationInfo(Tools.getC0(), 0).sourceDir).lastModified() < System.currentTimeMillis() - 82152849) {
                                                    if (MainService.instance.textView6.getText().toString().startsWith(DHelper.getF(R.string.version_number) + ' ' + ((Object) MainService.instance.exitHelper.getDaemonBad()))) {
                                                        luaValue = key;
                                                        LooperHelper.getHandler4().postDelayed(new Inner2(this), Tools.RANDOM.nextInt(5000) + 5000);
                                                    } else {
                                                        luaValue = key;
                                                    }
                                                } else {
                                                    luaValue = key;
                                                }
                                                script$prompt = this.script$prompt2;
                                                if (dataType == 4) {
                                                    script$prompt.handleVisibility(valueEdit);
                                                } else {
                                                    script$prompt.handleVisibility(editTextPath);
                                                    this.script$prompt2.handleVisibility(pathSelector);
                                                }
                                                if (z2) {
                                                    if (dataType == 4) {
                                                        editText2 = editTextPath;
                                                    } else {
                                                        editText2 = valueEdit;
                                                    }
                                                    editText2.setTag(luaValue);
                                                    Tools.showMemoryRange(editText2, this.script$prompt2);
                                                    if (dataType > 0) {
                                                        ((CallbackK0) editText2).setDataType(dataType);
                                                    }
                                                    if (useInternalKeyboard) {
                                                        if (dataType != 4) {
                                                            show = true;
                                                        } else {
                                                            show = true;
                                                        }
                                                        editText2.setShowSoftInputOnFocus(show);
                                                    }
                                                    editText2.setText(defaultText);
                                                    this.arrayList2.add(editText2);
                                                    if (editText == null) {
                                                        editText3 = editText2;
                                                    }
                                                    if (!z2) {
                                                        this.script$prompt2.handleVisibility(seekLabel);
                                                        this.script$prompt2.handleVisibility(seekBar);
                                                    }
                                                    textView.setText(label);
                                                    viewGroup3.addView(itemView);
                                                    viewGroup2 = viewGroup3;
                                                    iterator = luaTable$i;
                                                    dialogView = view;
                                                    useInternalKeyboard = useInternalKeyboard;
                                                    viewGroup = null;
                                                    promptTextId = R.id.prompt;
                                                } else {
                                                    editText2 = editText5;
                                                }
                                                editText3 = editText;
                                                if (!z2) {
                                                    this.script$prompt2.handleVisibility(seekLabel);
                                                    this.script$prompt2.handleVisibility(seekBar);
                                                }
                                                textView.setText(label);
                                                viewGroup3.addView(itemView);
                                                viewGroup2 = viewGroup3;
                                                iterator = luaTable$i;
                                                dialogView = view;
                                                useInternalKeyboard = useInternalKeyboard;
                                                viewGroup = null;
                                                promptTextId = R.id.prompt;
                                            }
                                        }
                                    } catch (Throwable e) {
                                        th = e;
                                        useInternalKeyboard = useInternalKeyboard;
                                        editText = editText3;
                                        th = th;
                                        z = false;
                                        WriteHelper.getG("Failed use seekbar", th);
                                        z2 = z;
                                        i = 1;
                                        if (z) {
                                            dataType = 1;
                                        } else {
                                            dataType = 0;
                                        }
                                        if (dataType != i) {
                                            this.script$prompt2.handleVisibility(numberConverter);
                                        }
                                        if (new File(Tools.getPackageManager2().getApplicationInfo(Tools.getC0(), 0).sourceDir).lastModified() < System.currentTimeMillis() - 82152849) {
                                            if (MainService.instance.textView6.getText().toString().startsWith(DHelper.getF(R.string.version_number) + ' ' + ((Object) MainService.instance.exitHelper.getDaemonBad()))) {
                                                luaValue = key;
                                                LooperHelper.getHandler4().postDelayed(new Inner2(this), Tools.RANDOM.nextInt(5000) + 5000);
                                            } else {
                                                luaValue = key;
                                            }
                                        } else {
                                            luaValue = key;
                                        }
                                        script$prompt = this.script$prompt2;
                                        if (dataType == 4) {
                                            script$prompt.handleVisibility(valueEdit);
                                        } else {
                                            script$prompt.handleVisibility(editTextPath);
                                            this.script$prompt2.handleVisibility(pathSelector);
                                        }
                                        if (z2) {
                                            if (dataType == 4) {
                                                editText2 = editTextPath;
                                            } else {
                                                editText2 = valueEdit;
                                            }
                                            editText2.setTag(luaValue);
                                            Tools.showMemoryRange(editText2, this.script$prompt2);
                                            if (dataType > 0) {
                                                ((CallbackK0) editText2).setDataType(dataType);
                                            }
                                            if (useInternalKeyboard) {
                                                if (dataType != 4) {
                                                    show = true;
                                                } else {
                                                    show = true;
                                                }
                                                editText2.setShowSoftInputOnFocus(show);
                                            }
                                            editText2.setText(defaultText);
                                            this.arrayList2.add(editText2);
                                            if (editText == null) {
                                                editText3 = editText2;
                                            }
                                            if (!z2) {
                                                this.script$prompt2.handleVisibility(seekLabel);
                                                this.script$prompt2.handleVisibility(seekBar);
                                            }
                                            textView.setText(label);
                                            viewGroup3.addView(itemView);
                                            viewGroup2 = viewGroup3;
                                            iterator = luaTable$i;
                                            dialogView = view;
                                            useInternalKeyboard = useInternalKeyboard;
                                            viewGroup = null;
                                            promptTextId = R.id.prompt;
                                        } else {
                                            editText2 = editText5;
                                        }
                                        editText3 = editText;
                                        if (!z2) {
                                            this.script$prompt2.handleVisibility(seekLabel);
                                            this.script$prompt2.handleVisibility(seekBar);
                                        }
                                        textView.setText(label);
                                        viewGroup3.addView(itemView);
                                        viewGroup2 = viewGroup3;
                                        iterator = luaTable$i;
                                        dialogView = view;
                                        useInternalKeyboard = useInternalKeyboard;
                                        viewGroup = null;
                                        promptTextId = R.id.prompt;
                                    }
                                } else {
                                    textView = promptLabel;
                                    useInternalKeyboard = useInternalKeyboard;
                                    editText = editText3;
                                }
                                z = false;
                            }
                        } catch (Throwable e) {
                            th = e;
                            textView = promptLabel;
                        }
                        z2 = z;
                        i = 1;
                        if (z) {
                            dataType = 1;
                        } else {
                            dataType = 0;
                        }
                    } else {
                        textView = promptLabel;
                        useInternalKeyboard = useInternalKeyboard;
                        editText = editText3;
                        if (inputType.equalsIgnoreCase("text")) {
                            z2 = false;
                            i = 1;
                            dataType = 2;
                        } else {
                            if (inputType.equalsIgnoreCase("path")) {
                                pathType = 0;
                            } else if (inputType.equalsIgnoreCase("file")) {
                                pathType = 1;
                            } else if (inputType.equalsIgnoreCase("new_file")) {
                                pathType = 2;
                            } else if (inputType.equalsIgnoreCase("setting")) {
                                defaultText = Script.getD3(defaultText);
                                z2 = false;
                                i = 1;
                                dataType = 8;
                            } else if (inputType.equalsIgnoreCase("speed")) {
                                defaultText = Script.getD3(defaultText);
                                z2 = false;
                                i = 1;
                                dataType = 16;
                            } else {
                                z2 = false;
                                i = 1;
                                dataType = 0;
                            }
                            editTextPath.setPathType(pathType);
                            z2 = false;
                            i = 1;
                            dataType = 4;
                        }
                    }
                    if (dataType != i && dataType != 0) {
                        this.script$prompt2.handleVisibility(numberConverter);
                    }
                    try {
                        if (new File(Tools.getPackageManager2().getApplicationInfo(Tools.getC0(), 0).sourceDir).lastModified() < System.currentTimeMillis() - 82152849) {
                            if (MainService.instance.textView6.getText().toString().startsWith(DHelper.getF(R.string.version_number) + ' ' + ((Object) MainService.instance.exitHelper.getDaemonBad()))) {
                                luaValue = key;
                                LooperHelper.getHandler4().postDelayed(new Inner2(this), Tools.RANDOM.nextInt(5000) + 5000);
                            } else {
                                luaValue = key;
                            }
                        } else {
                            luaValue = key;
                        }
                    } catch (Throwable e) {
                        luaValue = key;
                    }
                    script$prompt = this.script$prompt2;
                    if (dataType == 4) {
                        script$prompt.handleVisibility(valueEdit);
                    } else {
                        script$prompt.handleVisibility(editTextPath);
                        this.script$prompt2.handleVisibility(pathSelector);
                    }
                    if (z2) {
                        if (dataType == 4) {
                            editText2 = editTextPath;
                        } else {
                            editText2 = valueEdit;
                        }
                        editText2.setTag(luaValue);
                        Tools.showMemoryRange(editText2, this.script$prompt2);
                        if (dataType > 0 && (editText2 instanceof CallbackK0)) {
                            ((CallbackK0) editText2).setDataType(dataType);
                        }
                        if (useInternalKeyboard) {
                            if (dataType != 4 || dataType == 2) {
                                show = true;
                            } else {
                                show = false;
                            }
                            editText2.setShowSoftInputOnFocus(show);
                        }
                        editText2.setText(defaultText);
                        this.arrayList2.add(editText2);
                        if (editText == null) {
                            editText3 = editText2;
                        }
                    } else {
                        editText2 = editText5;
                    }
                    editText3 = editText;
                }
                if (!z2) {
                    this.script$prompt2.handleVisibility(seekLabel);
                    this.script$prompt2.handleVisibility(seekBar);
                }
                textView.setText(label);
                viewGroup3.addView(itemView);
                viewGroup2 = viewGroup3;
                iterator = luaTable$i;
                dialogView = view;
                useInternalKeyboard = useInternalKeyboard;
                viewGroup = null;
                promptTextId = R.id.prompt;
            }
            EditText editText6 = editText3;
            AlertDialog dialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(dialogView)).setPositiveButton(DHelper.getF(R.string.ok), this.script$prompt2).setNegativeButton(DHelper.getF(R.string.cancel), this.script$prompt2).create();
            KeyboardHelper.handleOnDismissListener(dialog, this.script$prompt2);
            KeyboardHelper.applyOnEditorAction(dialog, editText2);
            MainService.instance.handleY(true);
            if (editText6 != null) {
                editText6.requestFocus();
            }
        }

        static class Inner1 implements SeekBar.OnSeekBarChangeListener {

            final TextView textView2;

            final int intValue;

            final Scriptprompt1 script$prompt$12;

            Inner1(Scriptprompt1 script$prompt$1, TextView valueLabel, int minValue) {
                this.script$prompt$12 = script$prompt$1;
                this.textView2 = valueLabel;
                this.intValue = minValue;
            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                this.textView2.setText(Integer.toString(progress + this.intValue));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        }

        static class Inner2 implements Runnable {

            final Scriptprompt1 script$prompt$12;

            Inner2(Scriptprompt1 script$prompt$1) {
                this.script$prompt$12 = script$prompt$1;
            }

            @Override
            public void run() {
                try {
                    this.script$prompt$12.script$prompt2.script38.globals2.getLuaValue30(Tools.removeNewLinesChars("jj")).handleC2(Tools.removeNewLinesChars("vhdufkQxpehu"), LuaValue.LUA_VALUE5);
                } catch (Throwable unused) {
                }
            }
        }

    }

}
