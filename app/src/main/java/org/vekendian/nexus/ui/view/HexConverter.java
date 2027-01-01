package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.Locale;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.AsmFailedHelper;
import org.vekendian.nexus.core.AsmFailedHelper3;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.adapter.SearchResultsAdapter;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.widget.ImageButtonView;


public class HexConverter extends ImageButtonView implements View.OnClickListener {

    private boolean flag;

    public HexConverter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flag = true;
        runIcArrowDown();
    }

    private void runIcArrowDown() {
        setOnClickListener(this);
        if (isInEditMode()) {
            return;
        }
        setImageResource(R.drawable.ic_arrow_down_drop_circle_white_24dp);
        Config.fitIcon(this);
    }

    private String getCharAt(String text, char padChar, boolean fromStart) {
        int length = text.length();
        int index = 0;
        if (fromStart) {
            int evenIndex = 0;
            while (index < length - 2 && text.charAt(index) == padChar) {
                index++;
                evenIndex = index & (-2);
            }
            index = evenIndex;
        } else {
            for (int i = length - 1; i >= 2 && text.charAt(i) == padChar; i--) {
                length = (i + 1) & (-2);
            }
        }
        return text.substring(index, length);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0314  */
    /* JADX WARN: Code duplicated, block: B:104:0x0318  */
    /* JADX WARN: Code duplicated, block: B:119:0x0335 A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x033e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0345 A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x034c A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0363  */
    /* JADX WARN: Code duplicated, block: B:129:0x0369  */
    /* JADX WARN: Code duplicated, block: B:130:0x036c A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0379 A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0383  */
    /* JADX WARN: Code duplicated, block: B:136:0x038a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x038c A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a5 A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03bb A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:157:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7 A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:44:0x00cc, B:46:0x00d7, B:48:0x00df, B:49:0x0102, B:55:0x010f, B:57:0x0117, B:58:0x013b, B:61:0x0165), top: B:157:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00df A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:44:0x00cc, B:46:0x00d7, B:48:0x00df, B:49:0x0102, B:55:0x010f, B:57:0x0117, B:58:0x013b, B:61:0x0165), top: B:157:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:44:0x00cc, B:46:0x00d7, B:48:0x00df, B:49:0x0102, B:55:0x010f, B:57:0x0117, B:58:0x013b, B:61:0x0165), top: B:157:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0117 A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:44:0x00cc, B:46:0x00d7, B:48:0x00df, B:49:0x0102, B:55:0x010f, B:57:0x0117, B:58:0x013b, B:61:0x0165), top: B:157:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013b A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:44:0x00cc, B:46:0x00d7, B:48:0x00df, B:49:0x0102, B:55:0x010f, B:57:0x0117, B:58:0x013b, B:61:0x0165), top: B:157:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0165 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #3 {all -> 0x0108, blocks: (B:44:0x00cc, B:46:0x00d7, B:48:0x00df, B:49:0x0102, B:55:0x010f, B:57:0x0117, B:58:0x013b, B:61:0x0165), top: B:157:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0196 A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x021d A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:92:0x02fe A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0301  */
    /* JADX WARN: Code duplicated, block: B:95:0x0304 A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x030b  */
    /* JADX WARN: Code duplicated, block: B:98:0x030e A[Catch: all -> 0x019c, TryCatch #4 {all -> 0x019c, blocks: (B:64:0x018e, B:66:0x0196, B:69:0x01a0, B:70:0x01a6, B:72:0x01ae, B:74:0x021d, B:77:0x0259, B:89:0x02e3, B:82:0x0297, B:90:0x02f5, B:92:0x02fe, B:105:0x031a, B:146:0x03ed, B:110:0x0326, B:115:0x032e, B:119:0x0335, B:123:0x0345, B:126:0x034c, B:130:0x036c, B:132:0x0379, B:134:0x0384, B:137:0x038c, B:140:0x03a5, B:143:0x03bb, B:144:0x03ce, B:147:0x03f1, B:95:0x0304, B:98:0x030e, B:86:0x02af, B:79:0x0263), top: B:159:0x018e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0311  */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x038c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x03a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x03bb, please report this as an issue */
    @Override
    public void onClick(View v) {
/* gg-shared-throwable */ Throwable th = null;
        EditText editText;
        int selected = 0;
        int valueType;
        Editable text;
        int selectionStart;
        int selectionEnd;
        boolean noSelection;
        int end;
        int start;
        String input;
        boolean stripSuffixes;
        int replaceStart;
        String number;
        int replaceEnd;
        long value;
        ArrayList labels;
        ArrayList values;
        int currentTab;
        int disasmFlags;
        int mode = 0;
        AsmFailedHelper3 nVar;
        long j2;
        String disasm;
        String asm;
        int commentIndex;
        int i6;
        String archName;
        byte[] bytes = null;
        int lastByteIndex = 0;
        int suffixCount = 0;
        char[] suffixChars;
        int suffixIndex;
        int endIndex;
        char asmPrefix;
        StringBuilder sb = null;
        Object tag = getTag();
        if (tag instanceof EditText) {
            editText = (EditText) tag;
        } else {
            if (tag instanceof Object[]) {
                Object[] tagArray = (Object[]) tag;
                if (tagArray.length == 2) {
                    Object obj = tagArray[0];
                    if (obj instanceof EditText) {
                        EditText editText2 = (EditText) obj;
                        Object obj2 = tagArray[1];
                        if (obj2 instanceof Integer) {
                            selected = ((Integer) obj2).intValue();
                        } else if (obj2 instanceof SystemSpinnerType) {
                            selected = ((SystemSpinnerType) obj2).getSelected();
                        } else {
                            editText = editText2;
                        }
                        editText = editText2;
                    } else {
                        editText = null;
                    }
                } else {
                    editText = null;
                }
            } else {
                editText = null;
            }
            if (selected == 0) {
                valueType = 32;
            } else {
                valueType = selected;
            }
            if (editText == null) {
                return;
            }
            editText.requestFocus();
            text = editText.getText();
            selectionStart = editText.getSelectionStart();
            selectionEnd = editText.getSelectionEnd();
            if (selectionStart >= 0 || selectionEnd < 0 || selectionStart == selectionEnd) {
                noSelection = true;
            } else {
                noSelection = false;
            }
            if (noSelection) {
                end = text.length();
                start = 0;
            } else {
                end = selectionEnd;
                start = selectionStart;
            }
            try {
                int i10 = start;
                input = text.subSequence(start, end).toString().trim();
                stripSuffixes = noSelection;
                replaceStart = i10;
            } catch (StringIndexOutOfBoundsException e) {
                WriteHelper.getS("subSequence fail for " + start + ", " + end + "; " + text.length(), e);
                end = text.length();
                input = text.toString();
                stripSuffixes = true;
                replaceStart = 0;
            }
            if (input.length() == 0) {
                Tools.handleJ1(DHelper.getF(R.string.empty_field));
                return;
            }
            try {
                EditText editText2 = editText;
                if (TextHelper.getCharAt2(input) != 0) {
                    asmPrefix = input.charAt(1);
                    if (asmPrefix == 'T') {
                        String asmSource = input.substring(2).trim();
                        sb = new StringBuilder();
                        sb.append(Integer.toHexString(AsmFailedHelper3.getAsmFailed2(null, 0L, asmSource)).toUpperCase(Locale.US));
                        sb.append('h');
                    } else {
                        if (asmPrefix == 'A') {
                            if (input.charAt(2) == '8') {
                                String asmSource = input.substring(3).trim();
                                sb = new StringBuilder();
                                sb.append(Integer.toHexString(AsmFailedHelper.getAsmFailed(null, null, 0L, asmSource)).toUpperCase(Locale.US));
                                sb.append('h');
                            } else {
                                String asmSource = input.substring(2).trim();
                                sb = new StringBuilder();
                                sb.append(Integer.toHexString(AsmFailedHelper3.getAsmFailed(null, 0L, asmSource)).toUpperCase(Locale.US));
                                sb.append('h');
                            }
                        }
                        stripSuffixes = false;
                    }
                    input = sb.toString();
                    stripSuffixes = false;
                }
                if (stripSuffixes) {
                    suffixChars = new char[]{TextHelper.charValue, ':', ';', '~', 'X', 'W', 'Q'};
                    number = input;
                    suffixIndex = 0;
                    for (suffixCount = 7; suffixIndex < suffixCount; suffixCount = 7) {
                        try {
                            endIndex = number.indexOf(suffixChars[suffixIndex]);
                            if (endIndex > 0) {
                                number = number.substring(0, endIndex);
                            }
                            suffixIndex++;
                        } catch (Throwable e) {
                            th = e;
                            input = number;
                            Tools.handleJ1(DHelper.getF(R.string.need_integer) + "\n\n" + e.getMessage());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("HexConverter: ");
                            sb2.append(input);
                            WriteHelper.getG(sb2.toString(), e);
                            return;
                        }
                    }
                    replaceEnd = number.length();
                } else {
                    number = input;
                    replaceEnd = end;
                }
                value = TextHelper.getTextHelperTo4(number).longValue;
                labels = new ArrayList();
                values = new ArrayList();
                String decimalText = Tools.getConfigNumberLocale("%,d", Long.valueOf(value));
                labels.add(decimalText);
                values.add(decimalText);
                String hexText = getCharAt(NumberNameHelper.getM(0L, value, valueType), '0', true) + 'h';
                labels.add(hexText);
                values.add(hexText);
                String reversedHexText = getCharAt(NumberNameHelper.getP(0L, value, valueType), '0', false) + 'r';
                labels.add(reversedHexText);
                values.add(reversedHexText);
                if (this.flag) {
                    String xorText = Tools.getConfigNumberLocale("%,d", Long.valueOf(Config.xorKey ^ value));
                    labels.add(Tools.getConfigNumberLocale("XOR %,d = %s", Long.valueOf(Config.xorKey), xorText));
                    values.add(xorText);
                    labels.add("XOR ... = ???");
                    values.add(null);
                }
                if (value != 0 && (lastByteIndex = (bytes = TextHelper.getArray(value))[8]) != -1) {
                    try {
                        String utf8Text = ':' + new String(bytes, 0, lastByteIndex + 1, "UTF-8");
                        labels.add("UTF-8: " + utf8Text);
                        values.add(utf8Text);
                    } catch (Throwable e) {
                        WriteHelper.getG("HexConverter: " + number, e);
                    }
                    if ((lastByteIndex & 1) == 0) {
                        lastByteIndex++;
                    }
                    try {
                        String utf16Text = ';' + new String(bytes, 0, lastByteIndex + 1, "UTF-16LE");
                        labels.add("UTF-16LE: " + utf16Text);
                        values.add(utf16Text);
                    } catch (Throwable e) {
                        WriteHelper.getG("HexConverter: " + number, e);
                    }
                }
                currentTab = MainService.instance.getCurrentTab2();
                if (currentTab == 2) {
                    disasmFlags = SearchResultsAdapter.resultsFormat;
                } else if (currentTab == 4) {
                    disasmFlags = MainService.instance.serviceMemoryItemAdapter.valueFormat;
                } else if (currentTab == 3) {
                    disasmFlags = SavedListAdapter.savedListFormat;
                } else {
                    disasmFlags = 0;
                }
                if (disasmFlags != 0) {
                    for (mode = 0; mode < 3; mode++) {
                        if ((mode == 0 || (disasmFlags & 16) != 0) && ((mode != 1 || (disasmFlags & 32) != 0) && (mode != 2 || (disasmFlags & 64) != 0))) {
                            if (mode == 0) {
                                nVar = null;
                                j2 = 0;
                                disasm = AsmFailedHelper3.getReplace(null, 0L, value);
                            } else {
                                nVar = null;
                                j2 = 0;
                                disasm = null;
                            }
                            if (mode == 1) {
                                disasm = AsmFailedHelper3.getReplace2(nVar, j2, value);
                            }
                            if (mode == 2) {
                                disasm = AsmFailedHelper.getGgPart1(AsmFailedHelper.getArray(), 0L, (int) value, new StringBuilder()).toString();
                            }
                            if (disasm == null) {
                                labels = labels;
                            } else {
                                asm = disasm.trim();
                                commentIndex = asm.indexOf(59);
                                if (commentIndex != -1) {
                                    asm = asm.substring(0, commentIndex).trim();
                                }
                                if (asm.length() > 0) {
                                    if (mode == 0) {
                                        archName = "ARM (x32)";
                                        asm = "~A " + asm;
                                        i6 = 1;
                                    } else {
                                        i6 = 1;
                                        archName = null;
                                    }
                                    if (mode == i6) {
                                        archName = "Thumb";
                                        asm = "~T " + asm;
                                    }
                                    if (mode == 2) {
                                        archName = "ARM (x64)";
                                        asm = "~A8 " + asm;
                                    }
                                    labels = labels;
                                    labels.add(archName + ": " + asm);
                                    values.add(asm);
                                } else {
                                    labels = labels;
                                }
                            }
                        }
                    }
                }
                ArrayList labelList = labels;
                HexConverterConfigXorClickListener listener = new HexConverterConfigXorClickListener(this, values, value, editText2, replaceStart, replaceEnd, text);
                KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(number + " →")).setItems((CharSequence[]) labelList.toArray(new String[labelList.size()]), listener).setNegativeButton(DHelper.getF(R.string.cancel), listener).create());
            } catch (Throwable e) {
                th = e;
            }
        }
        selected = 0;
        if (selected == 0) {
            valueType = 32;
        } else {
            valueType = selected;
        }
        if (editText == null) {
            return;
        }
        editText.requestFocus();
        text = editText.getText();
        selectionStart = editText.getSelectionStart();
        selectionEnd = editText.getSelectionEnd();
        if (selectionStart >= 0) {
            noSelection = true;
        } else {
            noSelection = true;
        }
        if (noSelection) {
            end = text.length();
            start = 0;
        } else {
            end = selectionEnd;
            start = selectionStart;
        }
        int i11 = start;
        input = text.subSequence(start, end).toString().trim();
        stripSuffixes = noSelection;
        replaceStart = i11;
        if (input.length() == 0) {
            Tools.handleJ1(DHelper.getF(R.string.empty_field));
            return;
        }
        EditText editText2 = editText;
        if (TextHelper.getCharAt2(input) != 0) {
            asmPrefix = input.charAt(1);
            if (asmPrefix == 'T') {
                String asmSource = input.substring(2).trim();
                sb = new StringBuilder();
                sb.append(Integer.toHexString(AsmFailedHelper3.getAsmFailed2(null, 0L, asmSource)).toUpperCase(Locale.US));
                sb.append('h');
            } else {
                if (asmPrefix == 'A') {
                    if (input.charAt(2) == '8') {
                        String asmSource = input.substring(3).trim();
                        sb = new StringBuilder();
                        sb.append(Integer.toHexString(AsmFailedHelper.getAsmFailed(null, null, 0L, asmSource)).toUpperCase(Locale.US));
                        sb.append('h');
                    } else {
                        String asmSource = input.substring(2).trim();
                        sb = new StringBuilder();
                        sb.append(Integer.toHexString(AsmFailedHelper3.getAsmFailed(null, 0L, asmSource)).toUpperCase(Locale.US));
                        sb.append('h');
                    }
                }
                stripSuffixes = false;
            }
            input = sb.toString();
            stripSuffixes = false;
        }
        if (stripSuffixes) {
            suffixChars = new char[]{TextHelper.charValue, ':', ';', '~', 'X', 'W', 'Q'};
            number = input;
            suffixIndex = 0;
            while (suffixIndex < suffixCount) {
                endIndex = number.indexOf(suffixChars[suffixIndex]);
                if (endIndex > 0) {
                    number = number.substring(0, endIndex);
                }
                suffixIndex++;
            }
            replaceEnd = number.length();
        } else {
            number = input;
            replaceEnd = end;
        }
        value = TextHelper.getTextHelperTo4(number).longValue;
        labels = new ArrayList();
        values = new ArrayList();
        String decimalText = Tools.getConfigNumberLocale("%,d", Long.valueOf(value));
        labels.add(decimalText);
        values.add(decimalText);
        String hexText = getCharAt(NumberNameHelper.getM(0L, value, valueType), '0', true) + 'h';
        labels.add(hexText);
        values.add(hexText);
        String reversedHexText = getCharAt(NumberNameHelper.getP(0L, value, valueType), '0', false) + 'r';
        labels.add(reversedHexText);
        values.add(reversedHexText);
        if (this.flag) {
            String xorText = Tools.getConfigNumberLocale("%,d", Long.valueOf(Config.xorKey ^ value));
            labels.add(Tools.getConfigNumberLocale("XOR %,d = %s", Long.valueOf(Config.xorKey), xorText));
            values.add(xorText);
            labels.add("XOR ... = ???");
            values.add(null);
        }
        if (value != 0) {
            String utf8Text;
            try {
                utf8Text = ':' + new String(bytes, 0, lastByteIndex + 1, "UTF-8");
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
            labels.add("UTF-8: " + utf8Text);
            values.add(utf8Text);
            if ((lastByteIndex & 1) == 0) {
                lastByteIndex++;
            }String utf16Text;
            try {
            utf16Text = ';' + new String(bytes, 0, lastByteIndex + 1, "UTF-16LE");;
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
            labels.add("UTF-16LE: " + utf16Text);
            values.add(utf16Text);
        }
        currentTab = MainService.instance.getCurrentTab2();
        if (currentTab == 2) {
            disasmFlags = SearchResultsAdapter.resultsFormat;
        } else if (currentTab == 4) {
            disasmFlags = MainService.instance.serviceMemoryItemAdapter.valueFormat;
        } else if (currentTab == 3) {
            disasmFlags = SavedListAdapter.savedListFormat;
        } else {
            disasmFlags = 0;
        }
        if (disasmFlags != 0) {
            while (mode < 3) {
                if (mode == 0) {
                    if (mode == 0) {
                        nVar = null;
                        j2 = 0;
                        disasm = AsmFailedHelper3.getReplace(null, 0L, value);
                    } else {
                        nVar = null;
                        j2 = 0;
                        disasm = null;
                    }
                    if (mode == 1) {
                        disasm = AsmFailedHelper3.getReplace2(nVar, j2, value);
                    }
                    if (mode == 2) {
                        disasm = AsmFailedHelper.getGgPart1(AsmFailedHelper.getArray(), 0L, (int) value, new StringBuilder()).toString();
                    }
                    if (disasm == null) {
                        labels = labels;
                    } else {
                        asm = disasm.trim();
                        commentIndex = asm.indexOf(59);
                        if (commentIndex != -1) {
                            asm = asm.substring(0, commentIndex).trim();
                        }
                        if (asm.length() > 0) {
                            if (mode == 0) {
                                archName = "ARM (x32)";
                                asm = "~A " + asm;
                                i6 = 1;
                            } else {
                                i6 = 1;
                                archName = null;
                            }
                            if (mode == i6) {
                                archName = "Thumb";
                                asm = "~T " + asm;
                            }
                            if (mode == 2) {
                                archName = "ARM (x64)";
                                asm = "~A8 " + asm;
                            }
                            labels = labels;
                            labels.add(archName + ": " + asm);
                            values.add(asm);
                        } else {
                            labels = labels;
                        }
                    }
                } else {
                    if (mode == 0) {
                        nVar = null;
                        j2 = 0;
                        disasm = AsmFailedHelper3.getReplace(null, 0L, value);
                    } else {
                        nVar = null;
                        j2 = 0;
                        disasm = null;
                    }
                    if (mode == 1) {
                        disasm = AsmFailedHelper3.getReplace2(nVar, j2, value);
                    }
                    if (mode == 2) {
                        disasm = AsmFailedHelper.getGgPart1(AsmFailedHelper.getArray(), 0L, (int) value, new StringBuilder()).toString();
                    }
                    if (disasm == null) {
                        labels = labels;
                    } else {
                        asm = disasm.trim();
                        commentIndex = asm.indexOf(59);
                        if (commentIndex != -1) {
                            asm = asm.substring(0, commentIndex).trim();
                        }
                        if (asm.length() > 0) {
                            if (mode == 0) {
                                archName = "ARM (x32)";
                                asm = "~A " + asm;
                                i6 = 1;
                            } else {
                                i6 = 1;
                                archName = null;
                            }
                            if (mode == i6) {
                                archName = "Thumb";
                                asm = "~T " + asm;
                            }
                            if (mode == 2) {
                                archName = "ARM (x64)";
                                asm = "~A8 " + asm;
                            }
                            labels = labels;
                            labels.add(archName + ": " + asm);
                            values.add(asm);
                        } else {
                            labels = labels;
                        }
                    }
                }
            }
        }
        ArrayList labelList = labels;
        HexConverterConfigXorClickListener listener = new HexConverterConfigXorClickListener(this, values, value, editText2, replaceStart, replaceEnd, text);
        KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(number + " →")).setItems((CharSequence[]) labelList.toArray(new String[labelList.size()]), listener).setNegativeButton(DHelper.getF(R.string.cancel), listener).create());
    }

    public void setUseXor(boolean useXor) {
        this.flag = useXor;
    }
}
