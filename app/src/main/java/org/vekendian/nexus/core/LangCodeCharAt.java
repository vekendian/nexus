package org.vekendian.nexus.core;

import android.text.Editable;

class LangCodeCharAt {

    Editable editable2;

    int intValue = 1;

    public LangCodeCharAt(Editable editable) {
        this.editable2 = editable;
        while (this.intValue < editable.length()) {
            char ch = editable.charAt(this.intValue);
            if (ch != ' ' && ch != '\t') {
                return;
            } else {
                this.intValue++;
            }
        }
    }

    void handleInsert(String text) {
        if (this.intValue <= this.editable2.length()) {
            this.editable2.insert(this.intValue, text);
        }
        this.intValue += text.length();
    }

    void handleReplace(int byteCount, String text) {
        int start = this.intValue;
        handleCharAt(byteCount);
        if (this.intValue <= this.editable2.length()) {
            this.editable2.replace(start, this.intValue, text);
        }
        this.intValue += text.length() - (this.intValue - start);
    }

    void handleCharAt(int byteCount) {
        char ch;
        int digitCount = byteCount * 2;
        for (int digit = 0; digit < digitCount; digit++) {
            int pos = this.intValue;
            while (true) {
                this.intValue = pos + 1;
                if (this.intValue >= this.editable2.length() || !((ch = this.editable2.charAt(this.intValue)) == ' ' || ch == '\t')) {
                    break;
                } else {
                    pos = this.intValue;
                }
            }
        }
    }
}
