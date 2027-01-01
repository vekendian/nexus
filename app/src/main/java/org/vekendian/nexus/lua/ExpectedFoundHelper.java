package org.vekendian.nexus.lua;

import org.vekendian.nexus.R;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;
import org.vekendian.nexus.util.Tools;


public class ExpectedFoundHelper {
    public static final GlobalsCallback2 GLOBALS_CALLBACK2 = new ExpectedFoundGgNoop(null);
    public static String text = null;
    public static final byte[] BYTE_ARRAY = {27, 76, 117, 97};
    public static final byte[] BYTE_ARRAY2 = {25, -109, 13, 10, 26, 10};
    private static final LuaValue[] LUA_VALUE_ARRAY = new LuaValue[0];
    private static final LuaStringHelper4[] LUA_STRING_HELPER4_ARRAY = new LuaStringHelper4[0];
    private static final LocalVariableInfo[] LUA_STRING_HELPER_ARRAY = new LocalVariableInfo[0];
    private static final UpvalueDescriptor[] LUA_STRING_HELPER2_ARRAY = new UpvalueDescriptor[0];
    private static final int[] INT_ARRAY = new int[0];
    public static volatile boolean flag = false;

    private int intValue;

    private int intValue2;

    private boolean flag2;

    private int intValue3;

    private int intValue4;

    private int intValue5;

    private int intValue6;
    private int intValue7;
    public final DataInputStream dataInputStream;
    String text2;
    private byte[] byteArray = new byte[512];

    private ExpectedFoundHelper(InputStream stream, String chunkName) {
        this.text2 = chunkName;
        this.dataInputStream = new DataInputStream(stream);
    }

    private static LuaStringHelper4 getLuaStringHelper(LuaStringHelper4 prototype, LuaString source) {
        if (prototype.luaString2 == null) {
            prototype.luaString2 = source;
        }
        int index = 0;
        while (true) {
            LuaStringHelper4[] children = prototype.luaStringHelper4Array;
            if (index >= children.length) {
                return prototype;
            }
            getLuaStringHelper(children[index], prototype.luaString2);
            index++;
        }
    }

    public static String getStartsWith(String chunkName) {
        if (chunkName.startsWith("@") || chunkName.startsWith("=")) {
            return chunkName.substring(1);
        }
        return chunkName.startsWith("\u001b") ? "=?" : chunkName;
    }

    public static void handleGlobals(Globals globals) {
        globals.globalsCallback2 = GLOBALS_CALLBACK2;
    }

    public static LuaValue getLongBitsTo(long bits) {
        if ((Long.MAX_VALUE & bits) == 0) {
            return LuaValue.LUA_NUMBER;
        }
        int exponent = ((int) ((bits >> 52) & 2047)) - 1023;
        if (exponent >= 0 && exponent < 31) {
            long mantissa = 4503599627370495L & bits;
            int fractionBits = 52 - exponent;
            if ((mantissa & ((1L << fractionBits) - 1)) == 0) {
                int intValue = ((int) (mantissa >> fractionBits)) | (1 << exponent);
                return LuaLong.getXmI2((bits >> 63) != 0 ? -intValue : intValue);
            }
        }
        return LuaValue.getLuaNumber2(Double.longBitsToDouble(bits));
    }

    public static LuaStringHelper4 getLuaStringHelper2(InputStream stream, String chunkName) throws IOException {
        String shortName = chunkName == null ? null : getStartsWith(chunkName);
        ExpectedFoundHelper loader = new ExpectedFoundHelper(stream, shortName);
        loader.runExpectedFound();
        if (chunkName == null) {
            return null;
        }
        int numberSize = loader.intValue7;
        if (numberSize == 0 || numberSize == 1 || numberSize == 4) {
            return getLuaStringHelper(loader.getReadUnsignedByte(), LuaString.getBytes(shortName));
        }
        throw new LuaValueException("unsupported int size: " + loader.intValue7);
    }

    void handleReadByte(LuaStringHelper4 prototype) throws IOException {
        int constantCount = getReadFully();
        LuaValue[] constants = constantCount > 0 ? new LuaValue[constantCount] : LUA_VALUE_ARRAY;
        for (int i = 0; i < constantCount; i++) {
            byte constantType = this.dataInputStream.readByte();
            if (constantType == -2) {
                constants[i] = LuaLong.getXmI2(getReadFully());
            } else if (constantType == 0) {
                constants[i] = LuaValue.LUA_VALUE5;
            } else if (constantType == 1) {
                constants[i] = this.dataInputStream.readUnsignedByte() != 0 ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2;
            } else if (constantType == 3) {
                constants[i] = getRethrow();
            } else {
                if (constantType != 4) {
                    throw new IllegalStateException("bad constant");
                }
                constants[i] = getReadFully3();
            }
        }
        prototype.luaValueArray = constants;
        int protoCount = getReadFully();
        LuaStringHelper4[] children = protoCount > 0 ? new LuaStringHelper4[protoCount] : LUA_STRING_HELPER4_ARRAY;
        for (int i = 0; i < protoCount; i++) {
            children[i] = getReadUnsignedByte();
        }
        prototype.luaStringHelper4Array = children;
    }

    void handleLuaStringHelper(LuaStringHelper4 prototype) throws IOException {
        LuaString source = getReadFully3();
        if (source != null) {
            prototype.luaString2 = source;
        }
        prototype.intArray2 = getReadFully2();
        int localCount = getReadFully();
        prototype.luaStringHelperArray = localCount > 0 ? new LocalVariableInfo[localCount] : LUA_STRING_HELPER_ARRAY;
        for (int i = 0; i < localCount; i++) {
            prototype.luaStringHelperArray[i] = new LocalVariableInfo(getReadFully3(), getReadFully(), getReadFully());
        }
        int upvalueNameCount = getReadFully();
        for (int i = 0; i < upvalueNameCount; i++) {
            prototype.luaStringHelper2Array[i].luaString2 = getReadFully3();
        }
    }

    public LuaStringHelper4 getReadUnsignedByte() throws IOException {
        LuaStringHelper4 prototype = new LuaStringHelper4();
        prototype.intValue10 = getReadFully();
        prototype.intValue11 = getReadFully();
        prototype.intValue12 = this.dataInputStream.readUnsignedByte();
        prototype.intValue13 = this.dataInputStream.readUnsignedByte();
        int maxStackSize = this.dataInputStream.readUnsignedByte();
        prototype.intValue14 = maxStackSize;
        if (maxStackSize >= prototype.intValue12) {
            prototype.intArray = getReadFully2();
            handleReadByte(prototype);
            handleReadByte2(prototype);
            handleLuaStringHelper(prototype);
            return prototype;
        }
        throw new LuaValueException("Damaged script 2: .maxstacksize (" + prototype.intValue14 + ") < .numparams (" + prototype.intValue12 + ")");
    }

    public void runExpectedFound() throws IOException {
        this.intValue = this.dataInputStream.readByte() & 255;
        this.intValue2 = this.dataInputStream.readByte() & 255;
        byte endianness = this.dataInputStream.readByte();
        int tailIndex = 0;
        this.flag2 = endianness != 0;
        this.intValue3 = this.dataInputStream.readByte() & 255;
        this.intValue4 = this.dataInputStream.readByte() & 255;
        this.intValue5 = this.dataInputStream.readByte() & 255;
        this.intValue6 = this.dataInputStream.readByte() & 255;
        this.intValue7 = this.dataInputStream.readByte() & 255;
        String errors = "";
        if (this.intValue != 82) {
            StringBuilder versionError = new StringBuilder();
            versionError.append("");
            versionError.append(DHelper.getF(R.string.unknown_version));
            versionError.append(" ");
            versionError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'" + Integer.toHexString(82) + "'", "'" + Integer.toHexString(this.intValue) + "'"));
            versionError.append("\n");
            errors = versionError.toString();
        }
        if (this.intValue2 != 0) {
            StringBuilder formatError = new StringBuilder();
            formatError.append(errors);
            formatError.append(DHelper.getF(R.string.unknown_format));
            formatError.append(" ");
            formatError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'0'", "'" + this.intValue2 + "'"));
            formatError.append("\n");
            errors = formatError.toString();
        }
        if (endianness != 0 && endianness != 1) {
            StringBuilder endiannessError = new StringBuilder();
            endiannessError.append(errors);
            endiannessError.append(DHelper.getF(R.string.unknown_endianness));
            endiannessError.append(" ");
            endiannessError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'0' " + DHelper.getF(R.string.or) + " '1'", "'" + (endianness & 255) + "'"));
            endiannessError.append("\n");
            errors = endiannessError.toString();
        }
        if (this.intValue3 != 4) {
            StringBuilder intSizeError = new StringBuilder();
            intSizeError.append(errors);
            intSizeError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.unknown_size_s), "int"));
            intSizeError.append(" ");
            intSizeError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'4'", "'" + this.intValue3 + "'"));
            intSizeError.append("\n");
            errors = intSizeError.toString();
        }
        if (this.intValue4 != 4) {
            StringBuilder sizeTSizeError = new StringBuilder();
            sizeTSizeError.append(errors);
            sizeTSizeError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.unknown_size_s), "size_t"));
            sizeTSizeError.append(" ");
            sizeTSizeError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'4'", "'" + this.intValue4 + "'"));
            sizeTSizeError.append("\n");
            errors = sizeTSizeError.toString();
        }
        if (this.intValue5 != 4) {
            StringBuilder instructionSizeError = new StringBuilder();
            instructionSizeError.append(errors);
            instructionSizeError.append(DHelper.getF(R.string.unknown_size_instr));
            instructionSizeError.append(" ");
            instructionSizeError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'4'", "'" + this.intValue5 + "'"));
            instructionSizeError.append("\n");
            errors = instructionSizeError.toString();
        }
        int numberSize = this.intValue6;
        if (numberSize != 4 && numberSize != 8) {
            StringBuilder numberSizeError = new StringBuilder();
            numberSizeError.append(errors);
            numberSizeError.append(DHelper.getF(R.string.unknown_size_num));
            numberSizeError.append(" ");
            numberSizeError.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.expected_found), "'4' " + DHelper.getF(R.string.or) + " '8'", "'" + this.intValue6 + "'"));
            numberSizeError.append("\n");
            errors = numberSizeError.toString();
        }
        if (errors.length() > 0) {
            if (flag || LooperHelper.isMainLooper()) {
                String report = "-------------------\n" + DHelper.getF(R.string.invalid_header_1).trim() + "\n\n" + errors + "\n" + DHelper.getF(R.string.invalid_header_3).trim() + "\n-------------------\n";
                Tools.handleK1(report.trim(), 1);
                LuaStringHelper2.printStream3.println(report);
            } else {
                flag = true;
                ExpectedFoundHelper2 dialogState = new ExpectedFoundHelper2();
                dialogState.text = errors.trim();
                synchronized (dialogState) {
                    try {
                        LooperHelper.handleRunnable3(new ExpectedFoundNoTask(this, dialogState));
                        try {
                            dialogState.wait();
                            if (dialogState.text != null) {
                                throw new LuaValueException(DHelper.getF(R.string.invalid_header_1).trim() + "\n\n" + errors + "\n" + DHelper.getF(R.string.invalid_header_3).trim());
                            }
                        } catch (InterruptedException e) {
                            WriteHelper.getS("Interrupted wait", e);
                            Thread.currentThread().interrupt();
                            throw new LuaValueException(e);
                        }
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
        }
        while (true) {
            byte[] tail = BYTE_ARRAY2;
            if (tailIndex >= tail.length) {
                return;
            }
            byte tailByte = this.dataInputStream.readByte();
            if (tailByte != tail[tailIndex]) {
                throw new LuaValueException("Unexpected byte in luac tail of header, index = " + tailIndex + " (" + (tailByte & 255) + ", not " + (tail[tailIndex] & 255) + ")");
            }
            tailIndex++;
        }
    }

    int getReadFully() throws IOException {
        int highBytes;
        byte lowByte;
        this.dataInputStream.readFully(this.byteArray, 0, 4);
        if (this.flag2) {
            byte[] byteArray = this.byteArray;
            highBytes = ((byteArray[1] & 255) << 8) | ((byteArray[2] & 255) << 16) | (byteArray[3] << 24);
            lowByte = byteArray[0];
        } else {
            byte[] byteArray = this.byteArray;
            highBytes = ((byteArray[1] & 255) << 16) | (byteArray[0] << 24) | ((byteArray[2] & 255) << 8);
            lowByte = byteArray[3];
        }
        return (lowByte & 255) | highBytes;
    }

    long getI() throws IOException {
        int high;
        int low;
        if (this.flag2) {
            low = getReadFully();
            high = getReadFully();
        } else {
            high = getReadFully();
            low = getReadFully();
        }
        return (((long) high) << 32) | (((long) low) & 4294967295L);
    }

    int[] getReadFully2() throws IOException {
        int highBytes;
        byte lowByte;
        int count = getReadFully();
        if (count == 0) {
            return INT_ARRAY;
        }
        int byteCount = count << 2;
        if (this.byteArray.length < byteCount) {
            this.byteArray = new byte[byteCount];
        }
        int index = 0;
        this.dataInputStream.readFully(this.byteArray, 0, byteCount);
        int[] values = new int[count];
        int byteOffset = 0;
        while (index < count) {
            if (this.flag2) {
                byte[] byteArray = this.byteArray;
                highBytes = (byteArray[byteOffset + 3] << 24) | ((byteArray[byteOffset + 2] & 255) << 16) | ((byteArray[byteOffset + 1] & 255) << 8);
                lowByte = byteArray[byteOffset];
            } else {
                byte[] byteArray = this.byteArray;
                highBytes = (byteArray[byteOffset] << 24) | ((byteArray[byteOffset + 1] & 255) << 16) | ((byteArray[byteOffset + 2] & 255) << 8);
                lowByte = byteArray[byteOffset + 3];
            }
            values[index] = (lowByte & 255) | highBytes;
            index++;
            byteOffset += 4;
        }
        return values;
    }

    LuaValue getRethrow() {try {

        return this.intValue7 == 1 ? LuaLong.getXmI2(getReadFully()) : getLongBitsTo(getI());
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    LuaString getReadFully3() throws IOException {
        int size = this.intValue4 == 8 ? (int) getI() : getReadFully();
        if (size == 0) {
            return null;
        }
        byte[] bytes = new byte[size];
        this.dataInputStream.readFully(bytes, 0, size);
        return LuaString.getLuaString6(bytes, 0, size - 1);
    }

    void handleReadByte2(LuaStringHelper4 prototype) throws IOException {
        int upvalueCount = getReadFully();
        prototype.luaStringHelper2Array = upvalueCount > 0 ? new UpvalueDescriptor[upvalueCount] : LUA_STRING_HELPER2_ARRAY;
        for (int i = 0; i < upvalueCount; i++) {
            prototype.luaStringHelper2Array[i] = new UpvalueDescriptor(null, this.dataInputStream.readByte() != 0, this.dataInputStream.readByte() & 255);
        }
    }
}
