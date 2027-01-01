package org.vekendian.nexus.lua.lib;


import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.io.RandomAccessFile;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaFunctionException;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;


public abstract class IoLib extends TwoArgFunction {
    private static final LuaValue STDOUT_KEY = LuaValue.getLuaString11("stdout");
    private static final LuaValue STDERR_KEY = LuaValue.getLuaString11("stderr");
    private static final LuaValue FILE_TYPE_NAME = LuaValue.getLuaString11("file");
    private static final LuaValue CLOSED_FILE_TYPE_NAME = LuaValue.getLuaString11("closed file");
    public static final String[] STRING_ARRAY2 = {"close", "flush", "input", "lines", "open", "output", "popen", "read", "tmpfile", "type", "write"};
    public static final String[] STRING_ARRAY3 = {"close", "flush", "lines", "read", "seek", "setvbuf", "write"};
    private boolean openingTempFile = false;
    private IoLib$File inputFile = null;
    private IoLib$File outputFile = null;
    private IoLib$File errorFile = null;
    LuaTable luaTable3;
    public Globals globals6;

    /**
     * Reads to end of file, or one line when {@code lineMode} (dropping '\r' and the '\n' unless
     * {@code keepNewline}). Returns nil when nothing could be read before end of file.
     */
    public static LuaValue getRethrow2(IoLib$File file, boolean lineMode, boolean keepNewline) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            int ch;
            if (!lineMode) {
                while ((ch = file.getRead()) >= 0) {
                    out.write(ch);
                }
            } else {
                while ((ch = file.getRead()) >= 0) {
                    if (ch == 10) {
                        if (keepNewline) {
                            out.write(ch);
                        }
                        break;
                    }
                    if (ch != 13 || keepNewline) {
                        out.write(ch);
                    }
                }
            }
            if (ch < 0 && out.size() == 0) {
                return LuaValue.LUA_VALUE5;
            }
        } catch (EOFException ignored) {
            // Treated as end of data: return what was read so far.
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        return LuaString.getLuaString5(out.toByteArray());
    }

    private IoLib$File checkedInput(boolean checkOpen) {
        IoLib$File file = this.inputFile;
        if (file == null) {
            LuaValue.getLuaValue19("stdin not supported");
        }
        if (checkOpen && file.isFlag8()) {
            LuaValue.getLuaValue19("standard input file is closed");
        }
        return file;
    }

    private static Varargs closeFile(IoLib$File file) {
        if (file.isW2()) {
            return errorResult("cannot close standard file", 1000);
        }
        try {
            file.runS2();
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        return successResult();
    }

    private IoLib$File openOrRaise(int kind, String fileName, String mode) {
        try {
            return openFile(kind, fileName, mode);
        } catch (Exception e) {
            LuaValue.getLuaValue20("io error: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Shared implementation of read/lines formats. NOTE: as compiled, a string format ("l", "L", "a", "n")
     * performs its read and then still raises "invalid format"; only numeric byte counts return values.
     */
    /**
     * Shared implementation of read/lines formats. NOTE: as compiled, a string format ("l", "L", "a", "n")
     * performs its read and then still raises "invalid format"; only numeric byte counts return values.
     */
    private Varargs readFormatted(IoLib$File file, Varargs formats) {
        LuaValue result;
        LuaString format;
        int formatLength;
        int count = formats.getU();
        if (count == 0) {
            return getLuaValue11(file, false);
        }
        LuaValue[] results = new LuaValue[count];
        int index = 0;
        while (index < count) {
            int argIndex = index + 1;
            LuaValue formatArg = formats.getLuaValue37(argIndex);
            int typeCode = formatArg.getIntValue13();
            if (typeCode != 3) {
                if (typeCode == 4 && (formatLength = (format = formatArg.getThis6()).intValue26) >= 1) {
                    byte[] bytes = format.byteArray3;
                    int offset = format.intValue25;
                    byte formatChar = bytes[offset];
                    if (formatChar == 42 && formatLength >= 2) {
                        formatChar = bytes[offset + 1];
                    }
                    if (formatChar == 76) {
                        result = getLuaValue11(file, true);
                    } else if (formatChar == 97) {
                        result = getRethrow5(file);
                    } else if (formatChar == 108) {
                        result = getLuaValue11(file, false);
                    } else if (formatChar == 110) {
                        result = getLuaValue12(file);
                    }
                }
                return LuaValue.getLuaValue22(argIndex, "read", "invalid format: '" + formatArg + "'");
            }
            result = getRethrow6(file, formatArg.getXmY22());
            results[index] = result;
            if (result.isL1()) {
                index = argIndex;
                break;
            }
            index = argIndex;
        }
        return index == 0 ? LuaValue.LUA_VALUE5 : LuaValue.getVarargs25(results, 0, index);
    }

    private static Varargs writeAll(IoLib$File file, Varargs values) {
        int count = values.getU();
        for (int index = 1; index <= count; index++) {
            try {
                file.handleWrite5(values.getLuaString13(index));
            } catch (IOException e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
        return file;
    }

    private Varargs createLinesIterator(IoLib$File file, boolean closeAtEof, Varargs formats) {
        int count = formats.getU();
        if (count > 250) {
            if (closeAtEof) {
                try {
                    file.runS2();
                } catch (IOException ignored) {
                }
            }
            LuaValue.getLuaValue19("too many arguments: " + count + " max = 250");
        }
        try {
            return new IoLibV(file, "lnext", 18, this, closeAtEof, formats);
        } catch (Exception e) {
            return LuaValue.getLuaValue20("lines: " + e, e);
        }
    }

    private static IoLib$File asFile(LuaValue value) {
        if (value instanceof IoLib$File) {
            return (IoLib$File) value;
        }
        return null;
    }

    private IoLib$File checkedOutput(boolean checkOpen) {
        IoLib$File file = this.outputFile;
        if (file == null) {
            file = openOrRaise(1, "-", "w");
            this.outputFile = file;
        }
        if (checkOpen && file.isFlag8()) {
            LuaValue.getLuaValue19("standard output file is closed");
        }
        return file;
    }

    private IoLib$File openFile(int kind, String fileName, String mode) {
        int modeLength = mode.length();
        for (int index = 0; index < modeLength; index++) {
            char modeChar = mode.charAt(index);
            if ((index != 0 || "rwa".indexOf(modeChar) < 0) && ((index != 1 || modeChar != '+') && (index < 1 || modeChar != 'b'))) {
                modeLength = -1;
            }
        }
        if (modeLength <= 0) {
            LuaValue.getLuaValue22(2, "io.open", "invalid mode: '" + mode + "'");
        }
        if (kind == 1) {
            return openStdout();
        }
        if (kind != 2) {
            try {
                return getRethrow8(fileName, (char) (mode.charAt(0) + (mode.indexOf(43) > 0 ? '+' : (char) 0)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return openStderr();
    }

    private void bindFunctionsToThis(LuaTable functions) {
        for (LuaValue key : functions.getXmT3()) {
            ((IoLibV) functions.getXmU0(key)).ioLib4 = this;
        }
    }

    private static Varargs successResult() {
        return LuaValue.LUA_BOOLEAN;
    }

    private IoLib$File createTempFile() throws IOException {
        File tempFile = File.createTempFile(".gg.", ".tmp");
        this.openingTempFile = true;
        try {
            FileImpl file = new FileImpl(this, tempFile, (char) 162, null);
            this.openingTempFile = false;
            tempFile.delete();
            return file;
        } catch (Throwable e) {
            this.openingTempFile = false;
            throw e;
        }
    }

    private IoLib$File openStderr() {
        return new StdoutFile(this, 2, null);
    }

    private IoLib$File openStdout() {
        return new StdoutFile(this, 1, null);
    }

    private static IoLib$File checkFileArg(String functionName, LuaValue value) {
        IoLib$File file = asFile(value);
        if (file == null) {
            LuaValue.getLuaValue22(1, functionName, "FILE* expected, got " + value.getE2());
        }
        checkNotClosed(file);
        return file;
    }

    private static IoLib$File checkNotClosed(IoLib$File file) {
        if (file.isFlag8()) {
            LuaValue.getLuaValue19("attempt to use a closed file");
        }
        return file;
    }

    static Varargs getMessage5(IOException error, int errorCode) {
        String message = error.getMessage();
        StringBuilder builder = new StringBuilder();
        builder.append("io error: ");
        if (message == null) {
            message = error.toString();
        }
        builder.append(message);
        return errorResult(builder.toString(), errorCode);
    }

    private static Varargs errorResult(String message, int errorCode) {
        return LuaValue.getVarargs22(LuaValue.LUA_VALUE5, LuaValue.getLuaString11(message), LuaValue.getLuaLong(errorCode));
    }

    private IoLib$File errorOutput() {
        IoLib$File file = this.errorFile;
        if (file != null) {
            return file;
        }
        IoLib$File opened = openOrRaise(2, "-", "w");
        this.errorFile = opened;
        return opened;
    }

    public static LuaValue getRethrow5(IoLib$File file) {
        int remaining;
        try {
            remaining = file.getFilePointer2();
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        if (remaining >= 0) {
            return remaining == 0 ? LuaValue.LUA_STRING59 : getRethrow6(file, remaining);
        }
        return getRethrow2(file, false, false);
    }

    public static LuaValue getRethrow6(IoLib$File file, int count) {
        if (count == 0) {
            return file.isRethrow2() ? LuaValue.LUA_VALUE5 : LuaValue.LUA_STRING59;
        }
        byte[] bytes = new byte[count];int readCount;
        try {
        readCount = file.getRead2(bytes, 0, count);;
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        return readCount < 0 ? LuaValue.LUA_VALUE5 : LuaString.getLuaString6(bytes, 0, readCount);
    }

    private static int scanChars(IoLib$File file, String charset, ByteArrayOutputStream out, int maxCount) {
        int count = 0;
        while (true) {int ch;
            try {
            ch = file.getFilePointer();;
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
            if (charset.indexOf(ch) < 0) {
                return count;
            }try {

            file.getRead();
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
            count++;
            if (out != null) {
                if (out.size() >= 200) {
                    out.reset();
                    return 0;
                }
                out.write(ch);
            }
            if (maxCount > 0 && count >= maxCount) {
                return count;
            }
        }
    }

    public static LuaValue getLuaValue11(IoLib$File file, boolean keepNewline) {
        return getRethrow2(file, true, keepNewline);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    public static LuaValue getLuaValue12(IoLib$File file) {
        int digitCount;
        boolean isHex = false;
        String digits;
        int totalDigits;
        String exponentMarkers;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        scanChars(file, " \t\r\n", null, 0);
        scanChars(file, "-+", out, 1);
        if (scanChars(file, "0", out, 1) > 0) {
            if (scanChars(file, "xX", out, 1) > 0) {
                digitCount = 0;
                isHex = true;
            } else {
                digitCount = 1;
            }
            if (isHex) {
                digits = "0123456789abcdefABCDEF";
            } else {
                digits = "0123456789";
            }
            totalDigits = digitCount + scanChars(file, digits, out, 0);
            if (scanChars(file, ".", out, 1) > 0) {
                totalDigits += scanChars(file, isHex ? "0123456789abcdefABCDEF" : "0123456789", out, 0);
            }
            if (totalDigits > 0) {
                if (isHex) {
                    exponentMarkers = "pP";
                } else {
                    exponentMarkers = "eE";
                }
                if (scanChars(file, exponentMarkers, out, 1) > 0) {
                    scanChars(file, "-+", out, 1);
                    scanChars(file, "0123456789", out, 0);
                }
            }
            String numberText = out.toString();
            return numberText.length() > 0 ? LuaValue.getLuaValue18(numberText, LuaValue.LUA_VALUE5) : LuaValue.LUA_VALUE5;
        }
        digitCount = 0;
        isHex = false;
        if (isHex) {
            digits = "0123456789abcdefABCDEF";
        } else {
            digits = "0123456789";
        }
        totalDigits = digitCount + scanChars(file, digits, out, 0);
        if (scanChars(file, ".", out, 1) > 0) {
            totalDigits += scanChars(file, isHex ? "0123456789abcdefABCDEF" : "0123456789", out, 0);
        }
        if (totalDigits > 0) {
            if (isHex) {
                exponentMarkers = "pP";
            } else {
                exponentMarkers = "eE";
            }
            if (scanChars(file, exponentMarkers, out, 1) > 0) {
                scanChars(file, "-+", out, 1);
                scanChars(file, "0123456789", out, 0);
            }
        }
        String numberText2 = out.toString();
        return numberText2.length() > 0 ? LuaValue.getLuaValue18(numberText2, LuaValue.LUA_VALUE5) : LuaValue.LUA_VALUE5;
    }

    protected IoLib$File getRethrow8(String fileName, char mode) throws IOException {
        return new FileImpl(this, this.globals6.getCharAt2(fileName), mode, null);
    }

    protected boolean isFile(File file, FileDescriptor fileDescriptor, boolean forReading) {
        if (this.openingTempFile) {
            return true;
        }
        return GgNoopHelper.isFileDescriptor(fileDescriptor, this.globals6.callbackE, forReading);
    }

    public Varargs getVarargs10(LuaValue fileArg) {
        return closeFile(checkFileArg("file:close", fileArg));
    }

    public Varargs getRethrow9(LuaValue luaValue) {try {

        checkFileArg("file:flush", luaValue).runFlush();
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        return LuaValue.LUA_BOOLEAN;
    }

    public Varargs getVarargs11(Varargs args) {
        return createLinesIterator(checkFileArg("file:lines", args.getThis14()), false, args.getVarargs29(2));
    }

    public Varargs getVarargs2(LuaValue fileArg, Varargs formats) {
        return readFormatted(checkFileArg("file:read", fileArg), formats);
    }

    public Varargs getRethrow10(LuaValue fileArg, String whence, int offset) {
        if (!"set".equals(whence) && !"end".equals(whence) && !"cur".equals(whence)) {
            LuaValue.getLuaValue22(1, "file:seek", "invalid value: '" + whence + "'; must be one of 'set', 'cur' or 'end'");
        }
        try {
            return LuaValue.getLuaLong(checkFileArg("file:seek", fileArg).getFilePointer3(whence, offset));
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public Varargs getRethrow11(LuaValue fileArg, String mode, int size) {
        if ("no".equals(mode)) {
            size = 1;
        } else if (!"full".equals(mode) && !"line".equals(mode)) {
            LuaValue.getLuaValue22(1, "file:setvbuf", "invalid value: '" + mode + "'; must be one of 'no', 'full' or 'line'");
        }
        if (size <= 0) {
            LuaValue.getLuaValue22(2, "file:setvbuf", "invalid value '" + size + "'; must be positive");
        }
        try {
            checkFileArg("file:setvbuf", fileArg).handleC3(mode, size);
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        return LuaValue.LUA_BOOLEAN;
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        this.globals6 = env.getThis12();
        LuaTable ioTable = new LuaTable();
        handleLuaValue(ioTable, new Inner2(this), STRING_ARRAY2);
        LuaTable fileMethods = new LuaTable();
        this.luaTable3 = fileMethods;
        handleLuaValue2(fileMethods, new Inner3(this), STRING_ARRAY3, 11);
        bindFunctionsToThis(ioTable);
        bindFunctionsToThis(this.luaTable3);
        fileMethods.handleH2("__name", "FILE*");
        fileMethods.handleI2("__index", fileMethods);
        ioTable.handleXmJ2(STDOUT_KEY, checkedOutput(false));
        ioTable.handleXmJ2(STDERR_KEY, errorOutput());
        env.handleI2("io", ioTable);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("io", ioTable);
        }
        return ioTable;
    }

    public Varargs getVarargs5(LuaValue fileArg, Varargs values) {
        return writeAll(checkFileArg("file:write", fileArg), values);
    }

    public Varargs getVarargs12(LuaValue fileArg) {
        IoLib$File file = fileArg.isL1() ? checkedOutput(false) : checkFileArg("io.close", fileArg);
        checkNotClosed(file);
        return closeFile(file);
    }

    public Varargs getRethrow12() {
        checkedOutput(true);
        try {
            this.outputFile.runFlush();
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        return LuaValue.LUA_BOOLEAN;
    }

    public Varargs getVarargs13(LuaValue fileArg) {
        IoLib$File file;
        if (fileArg.isL1()) {
            file = checkedInput(false);
        } else {
            file = fileArg.isN1() ? openOrRaise(3, fileArg.getXmB0(), "r") : checkFileArg("io.input", fileArg);
        }
        this.inputFile = file;
        return file;
    }

    public Varargs getVarargs14(Varargs args) {
        String fileName = args.getZ3(1, null);
        IoLib$File file = fileName == null ? checkedInput(false) : openOrRaise(3, fileName, "r");
        checkNotClosed(file);
        return createLinesIterator(file, fileName != null, args.getVarargs29(2));
    }

    public Varargs getVarargs15(String fileName, String mode) {
        return openFile(3, fileName, mode);
    }

    public Varargs getVarargs16(LuaValue fileArg) {
        IoLib$File file;
        if (fileArg.isL1()) {
            file = checkedOutput(false);
        } else {
            file = fileArg.isN1() ? openOrRaise(3, fileArg.getXmB0(), "w") : checkFileArg("io.output", fileArg);
        }
        this.outputFile = file;
        return file;
    }

    public Varargs getVarargs17(String command, String mode) {
        throw new LuaValueException("Failed io.popen('" + command + "', '" + mode + "'): disabled by security reason");
    }

    public Varargs getVarargs18(Varargs formats) {
        checkedInput(true);
        return readFormatted(this.inputFile, formats);
    }

    public Varargs getRethrow13() {
        try {
            return createTempFile();
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public Varargs getVarargs19(LuaValue value) {
        IoLib$File file = asFile(value);
        if (file == null) {
            return LuaValue.LUA_VALUE5;
        }
        return file.isFlag8() ? CLOSED_FILE_TYPE_NAME : FILE_TYPE_NAME;
    }

    public Varargs getVarargs20(Varargs values) {
        checkedOutput(true);
        return writeAll(this.outputFile, values);
    }

    public Varargs getRethrow14(LuaValue fileArg, boolean closeAtEof, Varargs formats) {
        IoLib$File file = asFile(fileArg);
        if (file == null) {
            LuaValue.getLuaValue22(1, "lines", "not a file: " + fileArg);
        }
        if (file.isFlag8()) {
            LuaValue.getLuaValue19("file is already closed");
        }
        Varargs result = readFormatted(file, formats);
        if (closeAtEof && result.isQ(1) && file.isRethrow2()) {
            try {
                file.runS2();
            } catch (IOException e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
        return result;
    }

    static final class FileImpl extends IoLib$File {
        private RandomAccessFile randomAccessFile4;
        private char charValue;
        private boolean flag8;
        private byte[] byteArray2;
        private int intValue16;
        private boolean flag9;
        final IoLib ioLib3;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private FileImpl(IoLib library, File file, char mode) throws IOException {
            super(library);
            this.ioLib3 = library;
            this.flag8 = false;
            this.byteArray2 = null;
            RandomAccessFile raf = getFD2(file, mode);
            try {
                library.globals6.handleL3(file.getAbsolutePath());
                try {
                    if (mode != 'a' && mode != 140) {
                        if (mode == 'w' || mode == 162) {
                            raf.setLength(0L);
                        }
                        this.randomAccessFile4 = raf;
                        this.charValue = mode;
                    }
                    raf.seek(raf.length());
                    this.randomAccessFile4 = raf;
                    this.charValue = mode;
                } catch (IOException e) {
                    try {
                        raf.close();
                    } catch (IOException unused) {
                    }
                    library.globals6.runS3();
                    throw e;
                }
            } catch (RuntimeException e) {
                try {
                    raf.close();
                } catch (IOException e2) {
                }
                throw e;
            }
        }

        FileImpl(IoLib library, File file, char mode, Inner2 unused) throws IOException {
            this(library, file, mode);
        }

        private void runE3() throws IOException {
            if (this.byteArray2 == null) {
                return;
            }
            runFlush();
            this.byteArray2 = null;
        }

        private void handleF3(boolean isWrite) throws IOException {
            char mode = this.charValue;
            if (mode != 'a') {
                if (mode == 'r') {
                    if (isWrite) {
                        throw new IOException("invalid mode for write data: '" + this.charValue + "'");
                    }
                    return;
                }
                if (mode != 'w') {
                    return;
                }
            }
            if (isWrite) {
                return;
            }
            throw new IOException("invalid mode for read data: '" + this.charValue + "'");
        }

        private void handleRandomAccessFile(RandomAccessFile raf) {
            try {
                raf.close();
            } catch (IOException unused) {
            }
        }

        private RandomAccessFile getFD2(File file, char mode) throws IOException {
            if (mode == 'r') {
                RandomAccessFile readFile = new RandomAccessFile(file, "r");
                if (this.ioLib3.isFile(file, readFile.getFD(), true)) {
                    return readFile;
                }
                handleRandomAccessFile(readFile);
                throw new IoLibException("open denied: " + file);
            }
            if (file.exists()) {
                try {
                    RandomAccessFile probeFile = new RandomAccessFile(file, "r");try {

                    if (!this.ioLib3.isFile(file, probeFile.getFD(), false)) {
                        handleRandomAccessFile(probeFile);
                        throw new IoLibException("open denied: " + file);
                    };
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
                    handleRandomAccessFile(probeFile);
                } catch (FileNotFoundException unused) {
                }
            }RandomAccessFile writeFile;
            try {
            writeFile = new RandomAccessFile(file, "rw");;
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }try {

            if (this.ioLib3.isFile(file, writeFile.getFD(), false)) {
                return writeFile;
            };
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
            handleRandomAccessFile(writeFile);
            throw new IoLibException("open denied: " + file);
        }

        private void handleSeek(byte[] bytes, int off, int len) throws IOException {
            RandomAccessFile raf = this.randomAccessFile4;
            if (this.charValue != 140) {
                raf.write(bytes, off, len);
                return;
            }
            long savedPosition = raf.getFilePointer();
            raf.seek(raf.length());
            raf.write(bytes, off, len);
            raf.seek(savedPosition);
        }

        private void handleArraycopy(byte[] src, int srcPos, int remaining) throws IOException {
            byte[] buffer = this.byteArray2;
            if (buffer == null) {
                handleSeek(src, srcPos, remaining);
                return;
            }
            if (remaining == 0) {
                return;
            }
            int bufferSize = buffer.length;
            int bufferPos = this.intValue16;
            int newBufferPos = 0;
            if (this.flag9) {
                for (int index = (srcPos + remaining) - 1; index >= srcPos; index--) {
                    if (src[index] == 10) {
                        if (bufferPos > 0) {
                            handleSeek(buffer, 0, bufferPos);
                            this.intValue16 = 0;
                            bufferPos = 0;
                        }
                        int lineChunk = (index - srcPos) + 1;
                        handleSeek(src, srcPos, lineChunk);
                        srcPos += lineChunk;
                        remaining -= lineChunk;
                        break;
                    }
                }
            } else if (bufferPos > 0 || remaining <= bufferSize) {
                int chunk = bufferSize - bufferPos;
                if (chunk > remaining) {
                    chunk = remaining;
                }
                System.arraycopy(src, srcPos, buffer, bufferPos, chunk);
                srcPos += chunk;
                remaining -= chunk;
                bufferPos += chunk;
                if (bufferPos == bufferSize) {
                    handleSeek(buffer, 0, bufferPos);
                    bufferPos = 0;
                }
                this.intValue16 = bufferPos;
                if (remaining == 0) {
                    return;
                }
            }
            int total = bufferPos + remaining;
            if (total >= bufferSize) {
                int directBytes = (total / bufferSize) * bufferSize;
                if (bufferPos > 0) {
                    handleSeek(buffer, 0, bufferPos);
                    directBytes -= bufferPos;
                    this.intValue16 = 0;
                } else {
                    newBufferPos = bufferPos;
                }
                handleSeek(src, srcPos, directBytes);
                srcPos += directBytes;
                remaining -= directBytes;
                bufferPos = newBufferPos;
            }
            if (remaining > 0) {
                System.arraycopy(src, srcPos, buffer, bufferPos, remaining);
                this.intValue16 = bufferPos + remaining;
            }
        }

        @Override
        public void runS2() throws IOException {
            runFlush();
            if (!this.flag8) {
                this.flag8 = true;
                this.ioLib3.globals6.runS3();
            }
            this.randomAccessFile4.close();
        }

        @Override
        public void runFlush() throws IOException {
            byte[] buffer = this.byteArray2;
            int bufferPos = this.intValue16;
            if (buffer == null || bufferPos <= 0) {
                return;
            }
            handleSeek(buffer, 0, bufferPos);
            this.intValue16 = 0;
        }

        @Override
        public boolean isFlag8() {
            return this.flag8;
        }

        @Override
        public boolean isW2() {
            return false;
        }

        @Override
        public int getFilePointer() throws IOException {
            handleF3(false);
            RandomAccessFile raf = this.randomAccessFile4;
            long savedPosition = raf.getFilePointer();
            int nextByte = raf.read();
            raf.seek(savedPosition);
            return nextByte;
        }

        @Override
        public int getRead() throws IOException {
            handleF3(false);
            return this.randomAccessFile4.read();
        }

        @Override
        public int getRead2(byte[] bytes, int off, int len) throws IOException {
            handleF3(false);
            return this.randomAccessFile4.read(bytes, off, len);
        }

        @Override
        public int getFilePointer2() throws IOException {
            handleF3(false);
            return (int) (this.randomAccessFile4.length() - this.randomAccessFile4.getFilePointer());
        }

        @Override
        public int getFilePointer3(String whence, int offset) throws IOException {
            RandomAccessFile raf = this.randomAccessFile4;
            if ("set".equals(whence)) {
                raf.seek(offset);
            } else {
                raf.seek(("end".equals(whence) ? raf.length() : raf.getFilePointer()) + ((long) offset));
            }
            return (int) raf.getFilePointer();
        }

        @Override
        public void handleC3(String mode, int size) throws IOException {
            if ("no".equals(mode)) {
                runE3();
                return;
            }
            boolean lineBuffered = "line".equals(mode);
            byte[] buffer = this.byteArray2;
            if (buffer == null || buffer.length != size) {
                try {
                    runE3();
                    this.byteArray2 = new byte[size];
                    this.intValue16 = 0;
                } catch (OutOfMemoryError e) {
                    throw new IOException("Out of memory for create buffer " + size + " bytes", e);
                }
            } else if (this.flag9 != lineBuffered) {
                runFlush();
            }
            this.flag9 = lineBuffered;
        }

        @Override
        public void handleWrite5(LuaString data) throws IOException {
            handleF3(true);
            this.ioLib3.globals6.handleM3(data.intValue26);
            handleArraycopy(data.byteArray3, data.intValue25, data.intValue26);
        }

        @Override
        public String getIndexOf4() {
            StringBuilder builder = new StringBuilder();
            builder.append("file (");
            builder.append(this.flag8 ? "closed" : Integer.valueOf(hashCode()));
            builder.append(')');
            return builder.toString();
        }
    }

    static final class StdoutFile extends IoLib$File {
        /** 1 = standard output, 2 = standard error. */
        private final int streamId;
        final IoLib ioLib5;

        private StdoutFile(IoLib library, int streamId) {
            super(library);
            this.ioLib5 = library;
            this.streamId = streamId;
        }

        StdoutFile(IoLib library, int streamId, Inner2 unused) {
            this(library, streamId);
        }

        private PrintStream getPrintStream() {
            return this.streamId == 2 ? this.ioLib5.globals6.printStream4 : this.ioLib5.globals6.printStream3;
        }

        @Override
        public void runS2() {
        }

        @Override
        public void runFlush() {
            getPrintStream().flush();
        }

        @Override
        public boolean isFlag8() {
            return false;
        }

        @Override
        public boolean isW2() {
            return true;
        }

        @Override
        public int getFilePointer() {
            return 0;
        }

        @Override
        public int getRead() {
            return 0;
        }

        @Override
        public int getRead2(byte[] bytes, int offset, int length) {
            return 0;
        }

        @Override
        public int getFilePointer2() {
            return 0;
        }

        @Override
        public int getFilePointer3(String whence, int offset) {
            return 0;
        }

        @Override
        public void handleC3(String mode, int size) {
        }

        @Override
        public void handleWrite5(LuaString data) {
            getPrintStream().write(data.byteArray3, data.intValue25, data.intValue26);
        }

        @Override
        public String getIndexOf4() {
            return "file (" + hashCode() + ')';
        }
    }

    static class Inner3 implements LibFunctionCallback {

        final IoLib ioLib3;

        Inner3(IoLib library) {
            this.ioLib3 = library;
        }

        @Override
        public LibFunction getLibFunction() {
            return new IoLibV();
        }
    }

    static class Inner2 implements LibFunctionCallback {

        final IoLib ioLib2;

        Inner2(IoLib library) {
            this.ioLib2 = library;
        }

        @Override
        public LibFunction getLibFunction() {
            return new IoLibV();
        }
    }

    static final class IoLibV extends VarArgFunction {
        /** Iterated file of an {@code io.lines}/{@code file:lines} iterator (opcode 18). */
        private IoLib$File linesFile;
        public IoLib ioLib4;
        private boolean closeAtEof;
        private Varargs readFormats;

        public IoLibV() {
        }

        public IoLibV(IoLib$File file, String name, int opcode, IoLib library) {
            this.linesFile = file;
            this.text11 = name;
            this.intValue18 = opcode;
            this.ioLib4 = library;
        }

        public IoLibV(IoLib$File file, String name, int opcode, IoLib library, boolean closeAtEof, Varargs formats) {
            this(file, name, opcode, library);
            this.closeAtEof = closeAtEof;
            this.readFormats = formats.getVarargs28();
        }

        @Override
        public Varargs invoke(Varargs args) {
            try {
                switch (this.intValue18) {
                    case 0:
                        return this.ioLib4.getVarargs12(args.getThis14());
                    case 1:
                        return this.ioLib4.getRethrow12();
                    case 2:
                        return this.ioLib4.getVarargs13(args.getThis14());
                    case 3:
                        return this.ioLib4.getVarargs14(args);
                    case 4:
                        return this.ioLib4.getVarargs15(args.getE(1), args.getZ3(2, "r"));
                    case 5:
                        return this.ioLib4.getVarargs16(args.getThis14());
                    case 6:
                        return this.ioLib4.getVarargs17(args.getE(1), args.getZ3(2, "r"));
                    case 7:
                        return this.ioLib4.getVarargs18(args);
                    case 8:
                        return this.ioLib4.getRethrow13();
                    case 9:
                        return this.ioLib4.getVarargs19(args.getThis14());
                    case 10:
                        return this.ioLib4.getVarargs20(args);
                    case 11:
                        return this.ioLib4.getVarargs10(args.getThis14());
                    case 12:
                        return this.ioLib4.getRethrow9(args.getThis14());
                    case 13:
                        return this.ioLib4.getVarargs11(args);
                    case 14:
                        return this.ioLib4.getVarargs2(args.getThis14(), args.getVarargs29(2));
                    case 15:
                        return this.ioLib4.getRethrow10(args.getThis14(), args.getZ3(2, "cur"), args.getY3(3, 0));
                    case 16:
                        return this.ioLib4.getRethrow11(args.getThis14(), args.getE(2), args.getY3(3, 8192));
                    case 17:
                        return this.ioLib4.getVarargs5(args.getThis14(), args.getVarargs29(2));
                    case 18:
                        return this.ioLib4.getRethrow14(this.linesFile, this.closeAtEof, this.readFormats);
                    default:
                        return LuaValue.LUA_VALUE6;
                }
            } catch (LuaFunctionException e) {
                // Re-raise the argument error with the Lua-visible function name.
                int opcode = this.intValue18;
                String[] ioNames = IoLib.STRING_ARRAY2;
                String functionName;
                if (opcode < ioNames.length) {
                    functionName = "io." + ioNames[opcode];
                } else if (opcode < ioNames.length + IoLib.STRING_ARRAY3.length) {
                    // file:* methods: the compiled code never assigns a name here, so it stays null.
                    functionName = null;
                } else {
                    functionName = opcode == 18 ? "(io.lines iterator)" : e.text2;
                }
                LuaFunctionException renamed = new LuaFunctionException(e.intValue2, functionName, e.text);
                renamed.initCause(e);
                throw renamed;
            }
        }
    }

}
