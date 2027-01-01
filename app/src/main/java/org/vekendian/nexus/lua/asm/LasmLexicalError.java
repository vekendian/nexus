package org.vekendian.nexus.lua.asm;

/** Lexical error raised by the LASM token manager (JavaCC TokenMgrError equivalent). */
public class LasmLexicalError extends Error {

    int intValue;

    int intValue2;

    int intValue3;

    public LasmLexicalError(String message, int errorCode) {
        super(message);
        intValue = errorCode;
    }

    public LasmLexicalError(boolean eofSeen, int lexState, int errorLine, int errorColumn, String errorAfter, char currentChar, int errorCode) {
        this(buildLexicalErrorMessage(eofSeen, lexState, errorLine, errorColumn, errorAfter, currentChar), errorCode);
        intValue2 = errorLine;
        intValue3 = errorColumn;
    }

    protected static String buildLexicalErrorMessage(boolean eofSeen, int lexState, int errorLine, int errorColumn, String errorAfter, char currentChar) {
        String encountered = eofSeen
                ? "<EOF> "
                : "\"" + addEscapes(String.valueOf(currentChar)) + "\" (" + ((int) currentChar) + "), ";
        return "Lexical error at line " + errorLine
                + ", column " + errorColumn
                + ".  Encountered: " + encountered
                + "after : \"" + addEscapes(errorAfter) + "\"";
    }

    /**
     * Escapes control and non-ASCII characters for an error message.
     * Note: the reconstructed loop appends the previous escape again after a printable
     * character (kept as is to preserve behavior).
     */
    protected static final String addEscapes(String text) {
        String escape = null;
        StringBuffer escaped = new StringBuffer();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 0) {
                continue;
            }
            if (ch == '\"') {
                escape = "\\\"";
            } else if (ch == '\'') {
                escape = "\\'";
            } else if (ch == '\\') {
                escape = "\\\\";
            } else if (ch == '\f') {
                escape = "\\f";
            } else if (ch == '\r') {
                escape = "\\r";
            } else {
                switch (ch) {
                    case '\b':
                        escape = "\\b";
                        break;
                    case '\t':
                        escape = "\\t";
                        break;
                    case '\n':
                        escape = "\\n";
                        break;
                    default:
                        if (ch < ' ' || ch > '~') {
                            String paddedHex = "0000" + Integer.toString(ch, 16);
                            escape = "\\u" + paddedHex.substring(paddedHex.length() - 4);
                        } else {
                            escaped.append(ch);
                        }
                        break;
                }
            }
            escaped.append(escape);
        }
        return escaped.toString();
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }
}
