package org.vekendian.nexus.lua.support;

public class LasmParseException extends RuntimeException {

    public LasmToken fVar3;

    public int[][] nestedArray;

    public String[] strArr2;

    protected String text;

    public LasmParseException() {
        this.text = System.getProperty("line.separator", "\n");
    }

    public LasmParseException(LasmToken currentToken, int[][] expectedTokenSequences, String[] tokenImages) {
        super(getProperty(currentToken, expectedTokenSequences, tokenImages));
        this.text = System.getProperty("line.separator", "\n");
        this.fVar3 = currentToken;
        this.nestedArray = expectedTokenSequences;
        this.strArr2 = tokenImages;
    }

    public LasmParseException(String message) {
        super(message);
        this.text = System.getProperty("line.separator", "\n");
    }

    public LasmParseException(String message, Throwable cause) {
        super(message, cause);
        this.text = System.getProperty("line.separator", "\n");
    }

    static String addEscapes(String text) {
        String escape = null;
        StringBuffer escaped = new StringBuffer();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != 0) {
                if (ch == '\"') {
                    escape = "\\\"";
                } else if (ch == '\'') {
                    escape = "\\'";
                } else if (ch == '\\') {
                    escape = "\\\\";
                } else if (ch == '\f') {
                    escape = "\\f";
                } else if (ch != '\r') {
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
                            char cCharAt2 = text.charAt(i);
                            if (cCharAt2 < ' ' || cCharAt2 > '~') {
                                String paddedHex = "0000" + Integer.toString(cCharAt2, 16);
                                escape = "\\u" + paddedHex.substring(paddedHex.length() - 4, paddedHex.length());
                            } else {
                                escaped.append(cCharAt2);
                            }
                            break;
                    }
                } else {
                    escape = "\\r";
                }
                escaped.append(escape);
            }
        }
        return escaped.toString();
    }

    private static String getProperty(LasmToken currentToken, int[][] expectedTokenSequences, String[] tokenImages) {
        StringBuilder sb;
        String expectingHeader;
        int[] sequence;
        String eol = System.getProperty("line.separator", "\n");
        StringBuffer expected = new StringBuffer();
        int maxSize = 0;
        for (int i = 0; i < expectedTokenSequences.length; i++) {
            int[] currentSequence = expectedTokenSequences[i];
            if (maxSize < currentSequence.length) {
                maxSize = currentSequence.length;
            }
            int j = 0;
            while (true) {
                sequence = expectedTokenSequences[i];
                if (j >= sequence.length) {
                    break;
                }
                expected.append(tokenImages[sequence[j]]);
                expected.append(' ');
                j++;
            }
            if (sequence[sequence.length - 1] != 0) {
                expected.append("...");
            }
            expected.append(eol);
            expected.append("    ");
        }
        LasmToken token = currentToken.dataF;
        String message = "Encountered \"";
        for (int i = 0; i < maxSize; i++) {
            if (i != 0) {
                message = message + " ";
            }
            if (token.intValue == 0) {
                message = message + tokenImages[0];
                break;
            }
            message = (((message + " " + tokenImages[token.intValue]) + " \"") + addEscapes(token.text)) + " \"";
            token = token.dataF;
        }
        String messageWithPosition = (message + "\" at line " + currentToken.dataF.intValue2 + ", column " + currentToken.dataF.intValue3) + "." + eol;
        if (expectedTokenSequences.length == 1) {
            sb = new StringBuilder();
            sb.append(messageWithPosition);
            expectingHeader = "Was expecting:";
        } else {
            sb = new StringBuilder();
            sb.append(messageWithPosition);
            expectingHeader = "Was expecting one of:";
        }
        sb.append(expectingHeader);
        sb.append(eol);
        sb.append("    ");
        return sb.toString() + expected.toString();
    }
}
