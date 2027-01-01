package org.vekendian.nexus.io;


import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipOutputStream;

import org.vekendian.nexus.core.GgNoopHelper3;
import org.vekendian.nexus.core.WriteHelper;


/**
 * ZipOutputStream for rebuilding APKs: pads STORED entries zipalign-style (4096 bytes for native
 * libraries, 4 otherwise), strips comments and fixes CRC/size of STORED entries from the written data.
 */
public class AligningZipOutputStream extends ZipOutputStream {

    /** Size of the fixed part of a local file header. */
    private static final int LOCAL_HEADER_SIZE = 30;

    private boolean entryOpen;

    private CountingOutputStream countingStream;

    private ZipEntry currentEntry;

    private final CRC32 crc;

    private int entrySize;

    private byte[] singleByte;

    public AligningZipOutputStream(OutputStream outputStream) {
        super(new CountingOutputStream(new BufferedOutputStream(outputStream, 65536)));
        entryOpen = false;
        currentEntry = null;
        crc = new CRC32();
        entrySize = 0;
        singleByte = null;
        // the counting stream cannot be captured before super(), so it publishes itself in a static
        countingStream = CountingOutputStream.lastInstance;
        setComment("");
    }

    public static String describeEntry(ZipEntry zipEntry) {
        if (zipEntry == null)
            return "null";
        return zipEntry.getName() + ", method: " + zipEntry.getMethod() + ", crc: 0x" + Long.toHexString(zipEntry.getCrc()) + ", size: " + zipEntry.getSize() + ", compressed size: " + zipEntry.getCompressedSize();
    }

    @Override
    public void closeEntry() throws IOException {
        try {
            ZipEntry entry = currentEntry;
            if (entry != null && entry.getMethod() == ZipEntry.STORED) {
                if (currentEntry.getCrc() != crc.getValue()) {
                    WriteHelper.getP("CRC mismatch: " + describeEntry(currentEntry) + " != " + crc.getValue());
                    currentEntry.setCrc(crc.getValue());
                }
                if (currentEntry.getSize() != entrySize) {
                    WriteHelper.getP("Size mismatch: " + describeEntry(currentEntry) + " != " + entrySize);
                    currentEntry.setSize(entrySize);
                }
                if (currentEntry.getCompressedSize() != currentEntry.getSize()) {
                    WriteHelper.getP("CompressedSize mismatch: " + describeEntry(currentEntry) + " != " + currentEntry.getSize());
                    ZipEntry mismatched = currentEntry;
                    mismatched.setCompressedSize(mismatched.getSize());
                }
            }
            super.closeEntry();
            entryOpen = false;
            currentEntry = null;
            crc.reset();
            entrySize = 0;
        } catch (ZipException e) {
            throw new RuntimeException("Failed close entry: " + describeEntry(currentEntry), e);
        }
    }

    @Override
    public void putNextEntry(ZipEntry e) throws IOException {
        e.setComment("");
        currentEntry = e;
        if (entryOpen)
            closeEntry();
        if (e.getMethod() == ZipEntry.STORED) {
            flush();
            int dataOffset = countingStream.bytesWritten + LOCAL_HEADER_SIZE + e.getName().getBytes("UTF-8").length;
            int alignment = GgNoopHelper3.isEndsWith(e.getName()) ? 4096 : 4;
            e.setExtra(new byte[(alignment - (dataOffset % alignment)) % alignment]);
            e.setCompressedSize(e.getSize());
        }
        super.putNextEntry(e);
        entryOpen = true;
        crc.reset();
        entrySize = 0;
    }

    @Override
    public void setComment(String comment) {
        super.setComment("");
    }

    @Override
    public void write(int b) throws IOException {
        byte[] buffer = singleByte;
        if (buffer == null) {
            buffer = new byte[1];
            singleByte = buffer;
        }
        buffer[0] = (byte) (b & 255);
        write(buffer, 0, 1);
    }

    @Override
    public void write(byte[] b) throws IOException {
        write(b, 0, b.length);
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        super.write(b, off, len);
        crc.update(b, off, len);
        entrySize += len;
    }
}
