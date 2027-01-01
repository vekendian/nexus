package org.vekendian.nexus.core;

import android.os.Build;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.zip.CRC32;

/** Framed command channel to the native daemon: builds outgoing packets, queues them while disconnected, reads replies. */
/** Framed command channel to the native daemon: builds outgoing packets, queues them while disconnected, reads replies. */
public class InOut {
    /*
     * The daemon reads the 32 bit integers of the command stream without any
     * transformation: tools/mdis.py shows that the reader of the daemon
     * (lib5.so, function 0x1d66c) copies four bytes into the buffer and
     * returns them unchanged (0x1d798: ldr w0, [sp, #4]).  Every command of
     * the stream carries counts and flag bits in those integers, so the mask
     * must be 0 - with 15 every single one of them arrives at the daemon
     * corrupted:
     *
     *   opcode 35 (the speed hack) reads the flags of the speed table from
     *   bit 0 of the first integer and the layout of the configuration of the
     *   injected library from the same bit.  The value 16 that the app sends
     *   there becomes 31, bit 0 is set, so the daemon reads 76 instead of 176
     *   flags and writes the speed factor into the layout of the 32 bit
     *   library while lib6.so/lib9.so read the layout of the 64 bit one
     *   (lib6.so, 0x1b470: strb w9, [x8, #0xb8] and 0x1b47c: ldrb w8,
     *   [x21, x3, uxtw]).  The factor never reaches the hook, the speed hack
     *   has no effect and the leftover bytes desynchronise the command
     *   stream, which is what makes the target die after a while.
     *
     *   The search sends the number of values (opcode 33), the length of the
     *   search text (opcode 34) and the searched value itself.  A masked
     *   length makes the daemon read the wrong number of bytes, a masked
     *   value makes it search for a different number - the search finds
     *   nothing.
     */
    public static volatile int byteOrderMask = 0;
    public static volatile boolean flag;
    public static volatile int intValue;
    static boolean flag2;

    private byte[] lengthBytes;

    private ByteBuffer lengthBuffer;

    private byte[] scratch;

    private ByteBuffer scratchBuffer;

    private byte[] packet;
    private int packetLength;
    private boolean reallocatePacket;
    private final ArrayList queuedPackets;
    private volatile boolean connected;
    private CRC32 crc = null;

    private InputStream input = null;

    private OutputStream output = null;

    static {
        boolean is64Bit = false;
        try {
            String[] abis = Build.SUPPORTED_64_BIT_ABIS;
            is64Bit = abis != null && abis.length > 0;
        } catch (Throwable th) {
            WriteHelper.getThrowable(th);
        }
        handleP(is64Bit);
        flag2 = false;
    }

    public InOut() {
        this.lengthBytes = new byte[4];
        this.lengthBuffer = ByteBuffer.wrap(lengthBytes);
        this.lengthBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.scratch = new byte[8];
        this.scratchBuffer = ByteBuffer.wrap(scratch);
        this.scratchBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.packet = new byte[1024];
        this.queuedPackets = new ArrayList();
        this.connected = false;
    }

    public static String getB(byte[] data, int offset, int length) {
        if (data.length - 1 < offset) {
            WriteHelper.getP("bytesToHex failed: " + data.length + ' ' + offset + ' ' + length);
            return "";
        }
        if (data.length < offset + length) {
            WriteHelper.getP("bytesToHex fix len: " + data.length + ' ' + offset + ' ' + length);
            length = data.length - offset;
        }
        char[] chars = new char[length * 3];
        char[] hexDigits = LangCodeHelper.CHAR_ARRAY;
        for (int index = 0; index < length; index++) {
            byte octet = data[offset + index];
            int pos = index * 3;
            chars[pos] = hexDigits[(octet & 255) >>> 4];
            chars[pos + 1] = hexDigits[octet & 15];
            chars[pos + 2] = ' ';
        }
        return new String(chars);
    }

    private void ensureCapacity(int extra, boolean forceRealloc) {
        byte[] oldBuffer = this.packet;
        int used = this.packetLength;
        int required = extra + used;
        if (required > oldBuffer.length || forceRealloc) {
            byte[] newBuffer = new byte[required + 1024];
            if (used > 0) {
                System.arraycopy(oldBuffer, 0, newBuffer, 0, used);
            }
            this.packet = newBuffer;
        }
    }

    static EOFException getEOFException() {
        return new EOFException("daemon stream closed (EOF)");
    }

    public static String getG(byte[] bytes, int offset, int count) {
        if (bytes.length - 1 < offset) {
            WriteHelper.getP("dump failed: " + bytes.length + ' ' + offset + ' ' + count);
            return "";
        }
        if (bytes.length < offset + count) {
            WriteHelper.getP("dump fix len: " + bytes.length + ' ' + offset + ' ' + count);
            count = bytes.length - offset;
        }
        StringBuilder sb = new StringBuilder();
        int pos = offset;
        while (pos < count) {
            int lineLength = count - pos;
            if (lineLength > 32) {
                lineLength = 32;
            }
            int start = offset + pos;
            sb.append(getB(bytes, start, lineLength));
            sb.append('\'');
            sb.append(new String(bytes, start, lineLength));
            sb.append("'\n");
            pos += lineLength;
        }
        return sb.toString();
    }

    private byte readByte() throws IOException {
        int value = this.input.read();
        if (value != -1) {
            return (byte) value;
        }
        throw getEOFException();
    }

    private int readInt() throws IOException {
        int offset = 0;
        while (offset < 4) {
            int read = this.input.read(this.lengthBytes, offset, 4 - offset);
            if (read < 0) {
                throw getEOFException();
            }
            if (read == 0) {
                break;
            }
            offset += read;
        }
        return this.lengthBuffer.getInt(0);
    }

    public static void handleP(boolean enabled) {
        flag = enabled;
        intValue = enabled ? 8 : 4;
    }

    public void runD() {
        this.packetLength = 0;
    }

    public long getValue() {
        if (this.packetLength < 2) {
            return 0L;
        }
        CRC32 crc32 = this.crc;
        if (crc32 == null) {
            crc32 = new CRC32();
            this.crc = crc32;
        } else {
            crc32.reset();
        }
        crc32.update(this.packet, 2, this.packetLength);
        return crc32.getValue();
    }

    public boolean isFlag4() {
        return this.connected;
    }

    public byte[] getRead2() throws IOException {
        String error;
        byte[] garbage = null;
        int garbageLength = 0;
        while (true) {
            byte marker = readByte();
            if (marker == 2) {
                break;
            }
            if (garbage != null || (marker != 10 && marker != 59)) {
                if (garbage == null) {
                    garbage = new byte[4096];
                }
                if (garbageLength < garbage.length) {
                    garbage[garbageLength] = marker;
                }
                garbageLength++;
                if (garbageLength >= garbage.length || garbageLength % 10 == 0) {
                    WriteHelper.getD("Bad input from daemon: " + ((int) marker) + '\n' + getG(garbage, 0, garbageLength));
                }
            }
        }
        if (garbage != null) {
            WriteHelper.getD("Bad input from daemon 2: " + garbageLength + '\n' + getG(garbage, 0, garbageLength));
        }
        int messageLength = readInt();
        if (messageLength > 10485760 || messageLength < 2) {
            error = "Bad len from daemon: " + messageLength + ' ' + getG(this.lengthBytes, 0, 4);
        } else {
            byte[] message = new byte[messageLength];
            int offset = 0;
            while (offset < messageLength) {
                int read = this.input.read(message, offset, messageLength - offset);
                if (read < 0) {
                    throw getEOFException();
                }
                if (read == 0) {
                    if (offset != 0) {
                        break;
                    }
                    offset = -1;
                    break;
                }
                offset += read;
            }
            int lastIndex = messageLength - 1;
            if (message[lastIndex] == 3) {
                return message;
            }
            error = "Bad end from daemon: " + ((int) message[lastIndex]) + "; " + ((int) message[0]) + "; " + lastIndex + "; " + offset;
        }
        WriteHelper.getD(error);
        return null;
    }

    /** Sends the current packet, or queues it (at most 40 kept) while the daemon is not connected. */
    public synchronized void runCopyOf() {
        try {
            if (connected) {
                runClear();
                output.write(packet, 0, packetLength);
                output.flush();
            } else if (packetLength > 0) {
                synchronized (queuedPackets) {
                    queuedPackets.add(Arrays.copyOf(packet, packetLength));
                    if (queuedPackets.size() > 40) {
                        queuedPackets.remove(0);
                    }
                }
            }
            packetLength = 0;
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    /** Flushes the packets queued while disconnected. */
    public void runClear() {
        ArrayList queue = queuedPackets;
        synchronized (queue) {
            try {
                if (queue.size() > 0) {
                    OutputStream stream = output;
                    for (Object queuedPacket : queue) {
                        stream.write((byte[]) queuedPacket);
                        stream.flush();
                    }
                    queue.clear();
                    queue.trimToSize();
                }
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
    }

    public void setFlag4(boolean connected) {
        this.connected = connected;
    }

    /** Attaches the daemon streams, wrapping them in the hex framing unless raw mode is enabled. */
    public void handleInputStream(InputStream inputStream, OutputStream outputStream) {
        InputStream stream = new BufferedInputStream(inputStream, 65536);
        if (!flag2) {
            stream = new InOutInputStream(stream);
            outputStream = new InOutWriteOutputStream(outputStream);
        }
        this.input = stream;
        this.output = outputStream;
    }

    public void handleQ(byte seq, byte opcode, int payloadSize) {
        ensureCapacity(payloadSize + 2, this.reallocatePacket);
        this.reallocatePacket = false;
        byte[] buffer = this.packet;
        buffer[0] = opcode;
        buffer[1] = seq;
        this.packetLength = 2;
    }

    public void runR() {
        if (this.packet.length > 65536) {
            this.reallocatePacket = true;
        }
    }

    public void handleS(byte value) {
        ensureCapacity(1, false);
        byte[] buffer = this.packet;
        int pos = this.packetLength;
        this.packetLength = pos + 1;
        buffer[pos] = value;
    }

    public void handleArraycopy2(byte[] src, int length) {
        ensureCapacity(length, false);
        System.arraycopy(src, 0, this.packet, this.packetLength, length);
        this.packetLength += length;
    }

    public void handlePutInt(int value) {
        this.scratchBuffer.putInt(0, value ^ byteOrderMask);
        handleArraycopy2(this.scratch, 4);
    }

    public void handlePutLong(long value) {
        if (!flag) {
            handlePutInt((int) value);
        } else {
            this.scratchBuffer.putLong(0, value);
            handleArraycopy2(this.scratch, 8);
        }
    }

    public void handlePutLong2(long value) {
        this.scratchBuffer.putLong(0, value);
        handleArraycopy2(this.scratch, 8);
    }
}
