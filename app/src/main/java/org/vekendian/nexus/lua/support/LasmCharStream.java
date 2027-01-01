package org.vekendian.nexus.lua.support;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;

public class LasmCharStream {

    int intValue;

    int intValue2;

    int intValue3;

    public int bufferPosition;

    protected int[] bufferLines;

    protected int[] bufferColumns;

    protected int column;
    protected int line;
    protected boolean prevCharIsCR;
    protected boolean prevCharIsLF;
    protected Reader reader2;
    protected char[] buffer;
    protected int intValue7;
    protected int backedUpCount;
    protected int intValue9;

    public LasmCharStream(InputStream inputStream, String charsetName, int startLine, int startColumn) throws UnsupportedEncodingException {
        this(inputStream, charsetName, startLine, startColumn, 4096);
    }

    public LasmCharStream(InputStream inputStream, String charsetName, int startLine, int startColumn, int bufferSize) throws UnsupportedEncodingException {
        this(charsetName == null ? new InputStreamReader(inputStream) : new InputStreamReader(inputStream, charsetName), startLine, startColumn, bufferSize);
    }

    public LasmCharStream(Reader reader, int startLine, int startColumn, int bufferSize) {
        this.bufferPosition = -1;
        this.prevCharIsCR = false;
        this.prevCharIsLF = false;
        this.intValue7 = 0;
        this.backedUpCount = 0;
        this.intValue9 = 8;
        this.reader2 = reader;
        this.line = startLine;
        this.column = startColumn - 1;
        this.intValue = bufferSize;
        this.intValue2 = bufferSize;
        this.buffer = new char[bufferSize];
        this.bufferLines = new int[bufferSize];
        this.bufferColumns = new int[bufferSize];
    }

    public char beginToken() throws IOException {
        this.intValue3 = -1;
        char firstChar = readChar();
        this.intValue3 = this.bufferPosition;
        return firstChar;
    }

    protected void expandBuffer(boolean wrapAround) {
        int newPosition;
        int oldSize = this.intValue;
        char[] newChars = new char[oldSize + 2048];
        int[] newLines = new int[oldSize + 2048];
        int[] newColumns = new int[oldSize + 2048];
        try {
            if (wrapAround) {
                char[] oldChars = this.buffer;
                int srcPos = this.intValue3;
                System.arraycopy(oldChars, srcPos, newChars, 0, oldSize - srcPos);
                System.arraycopy(this.buffer, 0, newChars, this.intValue - this.intValue3, this.bufferPosition);
                this.buffer = newChars;
                int[] oldLines = this.bufferLines;
                int srcPos2 = this.intValue3;
                System.arraycopy(oldLines, srcPos2, newLines, 0, this.intValue - srcPos2);
                System.arraycopy(this.bufferLines, 0, newLines, this.intValue - this.intValue3, this.bufferPosition);
                this.bufferLines = newLines;
                int[] oldColumns = this.bufferColumns;
                int srcPos3 = this.intValue3;
                System.arraycopy(oldColumns, srcPos3, newColumns, 0, this.intValue - srcPos3);
                System.arraycopy(this.bufferColumns, 0, newColumns, this.intValue - this.intValue3, this.bufferPosition);
                this.bufferColumns = newColumns;
                newPosition = this.bufferPosition + (this.intValue - this.intValue3);
                this.bufferPosition = newPosition;
            } else {
                char[] oldChars = this.buffer;
                int srcPos = this.intValue3;
                System.arraycopy(oldChars, srcPos, newChars, 0, oldSize - srcPos);
                this.buffer = newChars;
                int[] oldLines = this.bufferLines;
                int srcPos2 = this.intValue3;
                System.arraycopy(oldLines, srcPos2, newLines, 0, this.intValue - srcPos2);
                this.bufferLines = newLines;
                int[] oldColumns = this.bufferColumns;
                int srcPos3 = this.intValue3;
                System.arraycopy(oldColumns, srcPos3, newColumns, 0, this.intValue - srcPos3);
                this.bufferColumns = newColumns;
                newPosition = this.bufferPosition - this.intValue3;
                this.bufferPosition = newPosition;
            }
            this.intValue7 = newPosition;
            int newSize = this.intValue + 2048;
            this.intValue = newSize;
            this.intValue2 = newSize;
            this.intValue3 = 0;
        } catch (Throwable e) {
            throw new Error(e.getMessage());
        }
    }

    protected void fillBuffer() throws IOException {
        int maxNextCharIndex = this.intValue7;
        int available = this.intValue2;
        if (maxNextCharIndex == available) {
            int i3 = this.intValue;
            if (available == i3) {
                i3 = this.intValue3;
                if (i3 > 2048) {
                    this.intValue7 = 0;
                    this.bufferPosition = 0;
                    this.intValue2 = i3;
                } else if (i3 < 0) {
                    this.intValue7 = 0;
                    this.bufferPosition = 0;
                } else {
                    expandBuffer(false);
                }
            } else {
                int tokenBegin = this.intValue3;
                if (available > tokenBegin) {
                    this.intValue2 = i3;
                } else if (tokenBegin - available < 2048) {
                    expandBuffer(true);
                } else {
                    this.intValue2 = tokenBegin;
                }
            }
        }
        try {
            Reader reader = this.reader2;
            char[] chars = this.buffer;
            int off = this.intValue7;
            int charsRead = reader.read(chars, off, this.intValue2 - off);
            if (charsRead != -1) {
                this.intValue7 += charsRead;
            } else {
                this.reader2.close();
                throw new IOException();
            }
        } catch (IOException e) {
            this.bufferPosition--;
            backup(0);
            if (this.intValue3 == -1) {
                this.intValue3 = this.bufferPosition;
            }
            throw e;
        }
    }

    public String getImage() {
        int position = this.bufferPosition;
        int offset = this.intValue3;
        if (position >= offset) {
            return new String(this.buffer, offset, (position - offset) + 1);
        }
        StringBuilder sb = new StringBuilder();
        char[] chars = this.buffer;
        int offset2 = this.intValue3;
        sb.append(new String(chars, offset2, this.intValue - offset2));
        sb.append(new String(this.buffer, 0, this.bufferPosition + 1));
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    protected void updateLineColumn(char ch) {
        this.column++;
        if (!this.prevCharIsLF) {
            if (this.prevCharIsCR) {
                this.prevCharIsCR = false;
                if (ch == '\n') {
                    this.prevCharIsLF = true;
                }
            }
            if (ch != '\t') {
                int zeroBasedColumn = this.column - 1;
                this.column = zeroBasedColumn;
                int tabSize = this.intValue9;
                this.column = zeroBasedColumn + (tabSize - (zeroBasedColumn % tabSize));
            } else if (ch != '\n') {
                this.prevCharIsLF = true;
            } else if (ch == '\r') {
                this.prevCharIsCR = true;
            }
            int[] lines = this.bufferLines;
            int position = this.bufferPosition;
            lines[position] = this.line;
            this.bufferColumns[position] = this.column;
        }
        this.prevCharIsLF = false;
        int previousLine = this.line;
        this.column = 1;
        this.line = previousLine + 1;
        if (ch != '\t') {
            int zeroBasedColumn = this.column - 1;
            this.column = zeroBasedColumn;
            int tabSize = this.intValue9;
            this.column = zeroBasedColumn + (tabSize - (zeroBasedColumn % tabSize));
        } else if (ch != '\n') {
            this.prevCharIsLF = true;
        } else if (ch == '\r') {
            this.prevCharIsCR = true;
        }
        int[] lines = this.bufferLines;
        int position = this.bufferPosition;
        lines[position] = this.line;
        this.bufferColumns[position] = this.column;
    }

    public void backup(int amount) {
        this.backedUpCount += amount;
        int newPosition = this.bufferPosition - amount;
        this.bufferPosition = newPosition;
        if (newPosition < 0) {
            this.bufferPosition = newPosition + this.intValue;
        }
    }

    public int getBeginColumn() {
        return this.bufferColumns[this.intValue3];
    }

    public int getBeginLine() {
        return this.bufferLines[this.intValue3];
    }

    public int getEndColumn() {
        return this.bufferColumns[this.bufferPosition];
    }

    public int getEndLine() {
        return this.bufferLines[this.bufferPosition];
    }

    public char readChar() throws IOException {
        int backedUp = this.backedUpCount;
        if (backedUp > 0) {
            this.backedUpCount = backedUp - 1;
            int nextPosition = this.bufferPosition + 1;
            this.bufferPosition = nextPosition;
            if (nextPosition == this.intValue) {
                this.bufferPosition = 0;
            }
            return this.buffer[this.bufferPosition];
        }
        int nextPosition = this.bufferPosition + 1;
        this.bufferPosition = nextPosition;
        if (nextPosition >= this.intValue7) {
            fillBuffer();
        }
        char ch = this.buffer[this.bufferPosition];
        updateLineColumn(ch);
        return ch;
    }
}
