package org.vekendian.nexus.core;

final class ManualInstallArraycopy {

    private final byte[] byteArray;

    private final int intValue;

    private int intValue2;

    ManualInstallArraycopy(byte[] der) {
        this(der, 0, der.length);
    }

    ManualInstallArraycopy(byte[] byteArray, int offset, int length) {
        this.byteArray = byteArray;
        this.intValue2 = offset;
        this.intValue = offset + length;
    }

    boolean isA() {
        return this.intValue2 == this.intValue;
    }

    ManualInstallArraycopy getManualInstallArraycopy(int[] span) {
        return new ManualInstallArraycopy(this.byteArray, span[0], span[1]);
    }

    int[] getArray(int expectedTag) {
        int end;
        int pos = this.intValue2;
        int headerEnd = pos + 2;
        int limit = this.intValue;
        if (headerEnd <= limit) {
            byte[] byteArray = this.byteArray;
            if ((byteArray[pos] & 255) == expectedTag) {
                int lengthPos = pos + 1;
                int contentPos = pos + 2;
                int lengthByte = byteArray[lengthPos];
                int contentLength = lengthByte & 255;
                if ((lengthByte & 128) != 0) {
                    int lengthByteCount = lengthByte & 127;
                    if (lengthByteCount == 0 || lengthByteCount > 4 || contentPos + lengthByteCount > limit) {
                        return null;
                    }
                    int k = 0;
                    int longLength = 0;
                    while (k < lengthByteCount) {
                        longLength = (longLength << 8) | (this.byteArray[contentPos] & 255);
                        k++;
                        contentPos++;
                    }
                    contentLength = longLength;
                }
                if (contentLength >= 0 && (end = contentPos + contentLength) <= this.intValue) {
                    this.intValue2 = end;
                    return new int[]{contentPos, contentLength};
                }
            }
        }
        return null;
    }

    byte[] getArraycopy(int[] span) {
        int length = span[1];
        byte[] dest = new byte[length];
        System.arraycopy(this.byteArray, span[0], dest, 0, length);
        return dest;
    }
}
