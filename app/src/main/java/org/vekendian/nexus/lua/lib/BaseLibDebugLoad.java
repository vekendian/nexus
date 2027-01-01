package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.R;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Arrays;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


class BaseLibDebugLoad {

    File file;

    OutputStream outputStream;

    File file2;

    DataOutputStream dataOutputStream;

    final BaseLib baseLib2;

    BaseLibDebugLoad(BaseLib owner, String scriptPath) {
        this.baseLib2 = owner;
        this.file = new File(scriptPath + ".load");try {

        this.outputStream = new BufferedOutputStream(new FileOutputStream(this.file));
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        this.file2 = new File(scriptPath + ".load.tmp");try {

        this.dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(this.file2)));
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    void runDebugLoad() {
        try {
            this.outputStream.close();
            this.dataOutputStream.close();
            int chunkCount = ((int) this.file2.length()) / 4;
            if (chunkCount > 0) {
                Tools.handleJ1(DHelper.getF(R.string.debug_load) + ": " + chunkCount);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.file));
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(this.file2)));
                BaseLib owner = this.baseLib2;
                byte[] buffer = owner.byteArray;
                if (buffer == null) {
                    buffer = new byte[8192];
                    owner.byteArray = buffer;
                }
                byte[] tarHeader = new byte[512];
                handleCharAt(tarHeader, 0, "load_0000000.lua");
                handleCharAt(tarHeader, 100, "0000666\u00000000000\u00000002004\u000000000000000\u000000000000000\u0000000000\u0000 0");
                handleCharAt(tarHeader, 257, "ustar00\u0000root");
                handleCharAt(tarHeader, 297, "sdcard_r");
                int headerChecksum = -64;
                for (int index = 0; index < 512; index++) {
                    byte headerByte = tarHeader[index];
                    if (headerByte != 0) {
                        headerChecksum += headerByte & 255;
                    }
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.file.getAbsolutePath() + ".tar"));
                for (int index = 0; index < chunkCount; index++) {
                    int chunkSize = dataInputStream.readInt();
                    String indexText = Integer.toString(index);
                    int indexLength = indexText.length();
                    int nameOffset = 12 - indexLength;
                    int checksum = headerChecksum;
                    for (int digitIndex = 0; digitIndex < indexLength; digitIndex++) {
                        char digit = indexText.charAt(digitIndex);
                        checksum += (digit & 255) - 48;
                        tarHeader[nameOffset + digitIndex] = (byte) digit;
                    }
                    handleCharAt(tarHeader, 124, "00000000000\u000000000000000\u0000000000\u0000");
                    getCharAt(tarHeader, 154, checksum + getCharAt(tarHeader, 135, chunkSize));
                    bufferedOutputStream.write(tarHeader, 0, 512);
                    int remaining = chunkSize;
                    while (remaining > 0) {
                        int readCount = bufferedInputStream.read(buffer, 0, remaining > buffer.length ? buffer.length : remaining);
                        if (readCount > 0) {
                            bufferedOutputStream.write(buffer, 0, readCount);
                            remaining -= readCount;
                        }
                    }
                    int tail = chunkSize % 512;
                    if (tail > 0) {
                        int padding = 512 - tail;
                        Arrays.fill(buffer, 0, padding, (byte) 0);
                        bufferedOutputStream.write(buffer, 0, padding);
                    }
                }
                bufferedOutputStream.write(new byte[1024], 0, 1024);
                bufferedOutputStream.close();
                bufferedInputStream.close();
                dataInputStream.close();
            }
            this.file.delete();
            this.file2.delete();
        } catch (Throwable e) {
            WriteHelper.getG("Failed end log load for " + this.file, e);
        }
    }

    void handleCharAt(byte[] header, int offset, String ascii) {
        int length = ascii.length();
        for (int index = 0; index < length; index++) {
            header[offset + index] = (byte) ascii.charAt(index);
        }
    }

    int getCharAt(byte[] header, int endOffset, int number) {
        String octal = Integer.toOctalString(number);
        int digitCount = octal.length();
        int start = endOffset - digitCount;
        int digitSum = 0;
        for (int index = 0; index < digitCount; index++) {
            char digit = octal.charAt(index);
            digitSum += (digit & 255) - 48;
            header[start + index] = (byte) digit;
        }
        return digitSum;
    }
}
