package org.vekendian.nexus.core;

import java.util.Locale;

/** Upper-cased assembler source line with a read cursor; tokenizer used by the ARM/Thumb assemblers. */
class AsmFailedCharAt {

    final String text;

    final int intValue;

    int intValue2;

    int intValue3 = -1;

    int intValue4 = -1;

    AsmFailedCharAt(String source) {
        String upperCase = source.toUpperCase(Locale.US);
        this.text = upperCase;
        this.intValue = upperCase.length();
        runK();
    }

    /** Consumes {@code expected} if it is the next (whitespace-collapsed) character. */
    boolean isA(char expected) {
        if (getC() != expected) {
            return false;
        }
        this.intValue2++;
        return true;
    }

    /** Consumes {@code literal} if the text continues with it at the cursor. */
    boolean isCharAt(String literal) {
        int position = this.intValue2;
        int remaining = this.intValue - position;
        if (remaining < 0) {
            return false;
        }
        int literalLength = literal.length();
        if (literalLength == 0) {
            return true;
        }
        if (literalLength > remaining || !matchesAt(position, literal, literalLength)) {
            return false;
        }
        this.intValue2 = position + literalLength;
        return true;
    }

    private boolean matchesAt(int position, String token, int tokenLength) {
        String text = this.text;
        for (int index = 0; index < tokenLength; index++) {
            if (text.charAt(position + index) != token.charAt(index)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Peeks the character at the cursor; a run of whitespace is reported as a single ' ' and the cursor is moved
     * to its last character.
     */
    char getC() {
        String text = this.text;
        int position = this.intValue2;
        int length = this.intValue;
        char c = AsmFailedHelper3.getCharAt(text, length, position);
        if (c == 0) {
            c = ' ';
        }
        if (position >= length || c > ' ') {
            return c;
        }
        while (position < length) {
            int next = position + 1;
            if (AsmFailedHelper3.getCharAt(text, length, next) > ' ') {
                break;
            }
            position = next;
        }
        this.intValue2 = position;
        return ' ';
    }

    /** Returns the peeked character and advances past it. */
    char getD() {
        char c = getC();
        this.intValue2++;
        return c;
    }

    /** Parses a float up to the next ';' (or end) and moves the cursor to the end of the text. */
    float getIndexOf() {
        String text = this.text;
        int start = this.intValue2;
        int length = text.length();
        if (start >= length) {
            throw AsmFailedHelper3.ASM_FAILED_EXCEPTION2;
        }
        int end = text.indexOf(';', start);
        if (end == -1) {
            end = length;
        }
        try {
            float value = Float.parseFloat(text.substring(start, end));
            this.intValue2 = length;
            return value;
        } catch (NumberFormatException unused) {
            throw AsmFailedHelper3.ASM_FAILED_EXCEPTION2;
        }
    }

    /** Parses upper-case hex digits (at least one). */
    long getF() {
        char c = getD();
        if (!isHexDigit(c)) {
            throw AsmFailedHelper3.ASM_FAILED_EXCEPTION2;
        }
        long value = 0;
        do {
            value = (value << 4) + ((long) ((c < '0' || c > '9') ? c - '7' : c - '0'));
            c = getD();
        } while (isHexDigit(c));
        this.intValue2--;
        return value;
    }

    private static boolean isHexDigit(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'F');
    }

    /** Parses an optionally negative decimal or {@code 0X}-prefixed hex number. */
    long getG() {
        return (isA('-') ? -1L : 1L) * (isCharAt("0X") ? getF() : getH());
    }

    /** Parses an optionally negative decimal int (at least one digit). */
    int getH() {
        boolean negative;
        char c = getD();
        int value = 0;
        if (c == '-') {
            c = getD();
            negative = true;
        } else {
            negative = false;
        }
        if (c < '0' || c > '9') {
            throw AsmFailedHelper3.ASM_FAILED_EXCEPTION2;
        }
        do {
            value = (value * 10) + (c - '0');
            c = getD();
        } while (c >= '0' && c <= '9');
        this.intValue2--;
        return negative ? -value : value;
    }

    /**
     * Matches the longest of the '\0'-separated {@code alternatives} at the cursor (empty alternatives are skipped),
     * consumes it and returns its index, or -1.
     */
    int getCharAt(String alternatives) {
        int bestLength;
        int bestIndex;
        int position = this.intValue2;
        int remaining = this.intValue - position;
        if (remaining >= 0) {
            int alternativesLength = alternatives.length();
            int from = 0;
            bestIndex = -1;
            bestLength = -1;
            int tokenIndex = 0;
            while (from <= alternativesLength) {
                int end = alternatives.indexOf(0, from);
                if (end == -1) {
                    end = alternativesLength;
                }
                if (from != end) {
                    /* The original dex leaves the comparison loop on the first mismatch;
                       jadx had dropped that exit, which turned it into an endless loop. */
                    String token = alternatives.substring(from, end);
                    int tokenLength = token.length();
                    if (tokenLength <= remaining && matchesAt(position, token, tokenLength) && bestLength < tokenLength) {
                        bestIndex = tokenIndex;
                        bestLength = tokenLength;
                    }
                    from = end;
                }
                from++;
                tokenIndex++;
            }
        } else {
            bestLength = -1;
            bestIndex = -1;
        }
        if (bestLength > 0) {
            this.intValue2 = position + bestLength;
        }
        return bestIndex;
    }

    /**
     * Matches {@code candidates} from the last to the first, consumes the first one that matches and returns its
     * index; if none matches, returns the lowest index of an empty candidate, or -1.
     */
    int getCharAt2(String[] candidates) {
        int position = this.intValue2;
        int remaining = this.intValue - position;
        int emptyIndex = -1;
        if (remaining < 0) {
            return emptyIndex;
        }
        for (int index = candidates.length - 1; index >= 0; index--) {
            String candidate = candidates[index];
            int candidateLength = candidate.length();
            if (candidateLength == 0) {
                emptyIndex = index;
            } else if (candidateLength <= remaining && matchesAt(position, candidate, candidateLength)) {
                this.intValue2 = position + candidateLength;
                return index;
            }
        }
        return emptyIndex;
    }

    /** Moves the cursor past leading whitespace. */
    void runK() {
        String text = this.text;
        int length = this.intValue;
        int position = 0;
        while (position < length && AsmFailedHelper3.getCharAt(text, length, position) <= ' ') {
            position++;
        }
        this.intValue2 = position;
    }
}
