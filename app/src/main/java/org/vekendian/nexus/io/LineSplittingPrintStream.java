package org.vekendian.nexus.io;

import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Formatter;
import java.util.Locale;

/**
 * PrintStream that buffers text and hands it to {@link #handleB(String)} line by line
 * (like Android's LoggingPrintStream). Raw bytes are decoded with the default charset.
 */
public abstract class LineSplittingPrintStream extends PrintStream {

    private final StringBuilder pending;

    private ByteBuffer decodeInput;

    private CharBuffer decodeOutput;

    private CharsetDecoder decoder;

    private final Formatter formatter;

    protected LineSplittingPrintStream() {
        super(new UnusedSinkOutputStream());
        StringBuilder buffer = new StringBuilder();
        pending = buffer;
        formatter = new Formatter(buffer, (Locale) null);
    }

    /**
     * Emits every complete line of {@link #pending}. With {@code flushPartialLine} the remaining tail
     * (or an empty line when nothing is buffered) is emitted too and the buffer is cleared.
     */
    private void emitLines(boolean flushPartialLine) {
        int length = pending.length();
        int lineStart = 0;
        while (lineStart < length) {
            int lineEnd = pending.indexOf("\n", lineStart);
            if (lineEnd == -1)
                break;
            onLine(pending.substring(lineStart, lineEnd));
            lineStart = lineEnd + 1;
        }
        if (!flushPartialLine) {
            pending.delete(0, lineStart);
            return;
        }
        if (lineStart < length || length == 0)
            onLine(pending.substring(lineStart));
        pending.setLength(0);
    }

    @Override
    public synchronized PrintStream append(char c) {
        print(c);
        return this;
    }

    @Override
    public synchronized PrintStream append(CharSequence csq) {
        pending.append(csq);
        emitLines(false);
        return this;
    }

    @Override
    public synchronized PrintStream append(CharSequence csq, int start, int end) {
        pending.append(csq, start, end);
        emitLines(false);
        return this;
    }

    /** Receives one output line, without the trailing newline. */
    protected abstract void onLine(String str);

    @Override
    public boolean checkError() {
        return false;
    }

    @Override
    public void close() {
    }

    @Override
    public synchronized void flush() {
        emitLines(true);
    }

    @Override
    public PrintStream format(String format, Object... args) {
        return format(Locale.getDefault(), format, args);
    }

    @Override
    public synchronized PrintStream format(Locale l, String format, Object... args) {
        if (format == null)
            throw new NullPointerException("format");
        formatter.format(l, format, args);
        emitLines(false);
        return this;
    }

    @Override
    public synchronized void print(char c) {
        pending.append(c);
        if (c == '\n')
            emitLines(false);
    }

    @Override
    public synchronized void print(double d) {
        pending.append(d);
    }

    @Override
    public synchronized void print(float f) {
        pending.append(f);
    }

    @Override
    public synchronized void print(int i) {
        pending.append(i);
    }

    @Override
    public synchronized void print(long l) {
        pending.append(l);
    }

    @Override
    public synchronized void print(Object obj) {
        pending.append(obj);
        emitLines(false);
    }

    @Override
    public synchronized void print(String s) {
        pending.append(s);
        emitLines(false);
    }

    @Override
    public synchronized void print(boolean b) {
        pending.append(b);
    }

    @Override
    public synchronized void print(char[] s) {
        pending.append(s);
        emitLines(false);
    }

    @Override
    public PrintStream printf(String format, Object... args) {
        return format(format, args);
    }

    @Override
    public PrintStream printf(Locale l, String format, Object... args) {
        return format(l, format, args);
    }

    @Override
    public synchronized void println() {
        emitLines(true);
    }

    @Override
    public synchronized void println(char x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(double x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(float x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(int x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(long x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(Object x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(String x) {
        if (pending.length() != 0 || x == null) {
            pending.append(x);
            emitLines(true);
            return;
        }
        // Fast path: nothing buffered, split the string directly.
        int length = x.length();
        int lineStart = 0;
        while (lineStart < length) {
            int lineEnd = x.indexOf('\n', lineStart);
            if (lineEnd == -1)
                break;
            onLine(x.substring(lineStart, lineEnd));
            lineStart = lineEnd + 1;
        }
        if (lineStart < length)
            onLine(x.substring(lineStart));
    }

    @Override
    public synchronized void println(boolean x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    public synchronized void println(char[] x) {
        pending.append(x);
        emitLines(true);
    }

    @Override
    protected void setError() {
    }

    @Override
    public void write(int b) {
        write(new byte[]{(byte) b}, 0, 1);
    }

    @Override
    public void write(byte[] buf) {
        write(buf, 0, buf.length);
    }

    @Override
    public synchronized void write(byte[] buf, int off, int len) {
        if (decoder == null) {
            decodeInput = ByteBuffer.allocate(80);
            decodeOutput = CharBuffer.allocate(80);
            CodingErrorAction replace = CodingErrorAction.REPLACE;
            decoder = Charset.defaultCharset().newDecoder().onMalformedInput(replace).onUnmappableCharacter(replace);
        }
        int end = len + off;
        while (off < end) {
            int chunk = Math.min(decodeInput.remaining(), end - off);
            decodeInput.put(buf, off, chunk);
            off += chunk;
            decodeInput.flip();
            CoderResult result;
            do {
                result = decoder.decode(decodeInput, decodeOutput, false);
                decodeOutput.flip();
                pending.append(decodeOutput);
                decodeOutput.clear();
            } while (result.isOverflow());
            decodeInput.compact();
        }
        emitLines(false);
    }
}
