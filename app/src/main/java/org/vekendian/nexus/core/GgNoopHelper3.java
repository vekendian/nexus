package org.vekendian.nexus.core;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public abstract class GgNoopHelper3 {
    /* JADX WARN: Code duplicated, block: B:14:0x002c A[Catch: all -> 0x001a, IOException -> 0x001f, TRY_LEAVE, TryCatch #20 {IOException -> 0x001f, blocks: (B:7:0x0015, B:14:0x002c, B:30:0x0088, B:72:0x015c, B:74:0x0162, B:77:0x0195, B:79:0x01ba, B:75:0x018d, B:82:0x01e0, B:90:0x021b, B:99:0x025f, B:101:0x0299, B:109:0x02c3, B:115:0x02e7, B:117:0x02f2, B:123:0x031a, B:138:0x0365, B:144:0x0387), top: B:203:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x03ca A[Catch: all -> 0x03cb, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x03cb, blocks: (B:152:0x03b7, B:160:0x03ca), top: B:181:0x03b7 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x03d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:? A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x002c, please report this as an issue */
    public static void handleSeek(File file) {
Throwable e = null;
Throwable th = null;
Throwable th2 = null;
        RandomAccessFile randomAccessFile = null;
        boolean z = false;
        short sE;
        int iD;
        long lng;
        long newLength;
        String str = "ZipAlign close fail";
        try {            GgNoop.keep();

            try { if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
                if (GgNoop.never) {
                        throw new IOException();
                    }

                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {                    if (GgNoop.never) {
                        throw new IOException();
                    }

                    try {
                        long length = randomAccessFile2.length();
                        if (length != 0) {
                            if (length < 22) {
                                WriteHelper.getP("ZipAlign small size: " + length + ' ' + file.getAbsolutePath());
                                randomAccessFile2.close();
                                return;
                            }
                            long j2 = length - 22;
                            randomAccessFile2.seek(length - 12);
                            sE = getRead2(randomAccessFile2);
                            iD = getRead(randomAccessFile2);
                            lng = getRead(randomAccessFile2);
                            String str2 = ", ";
                            if (sE > 0) {
                            }
                            WriteHelper.getP("bad values in EOCD: " + ((int) sE) + ", " + iD + ", " + lng);
                            randomAccessFile2.close();
                            return;
                        }
                        try {
                            length = file.length();
                            if (length < 22) {
                                WriteHelper.getP("ZipAlign small size: " + length + ' ' + file.getAbsolutePath());
                                try {
                                    randomAccessFile2.close();
                                    return;
                                } catch (Throwable e9) {
                                    WriteHelper.getL("ZipAlign close fail", e9);
                                    return;
                                }
                            }
                            long j3 = length - 22;
                            randomAccessFile2.seek(length - 12);
                            sE = getRead2(randomAccessFile2);
                            iD = getRead(randomAccessFile2);
                            lng = getRead(randomAccessFile2);
                            String str3 = ", ";
                            if (sE > 0 || iD <= 0 || lng <= 0) {
                                WriteHelper.getP("bad values in EOCD: " + ((int) sE) + ", " + iD + ", " + lng);
                                try {
                                    randomAccessFile2.close();
                                    return;
                                } catch (Throwable e9) {
                                    WriteHelper.getL("ZipAlign close fail", e9);
                                    return;
                                }
                            }
                            long lng2 = ((long) iD) + lng;
                            String str2 = " + ";
                            String str4 = " = ";
                            if (j3 != lng2) {
                                WriteHelper.getP("Bad EOCD offset: " + j3 + " != " + lng2 + " = " + lng + " + " + iD);
                                try {
                                    randomAccessFile2.close();
                                    return;
                                } catch (Throwable e9) {
                                    WriteHelper.getL("ZipAlign close fail", e9);
                                    return;
                                }
                            }
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iD + 22);
                                long j5 = length;
                                long lng3 = lng;
                                long j7 = lng3;
                                int i = 0;
                                while (i < sE) {
                                    String str6 = str3;
                                    if (lng3 >= lng2) {
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            try {                                                if (GgNoop.never) {
                        throw new IOException();
                    }

                                                sb.append("Out from CD: ");
                                                sb.append(i);
                                                sb.append(" from ");
                                                sb.append((int) sE);
                                                sb.append("; ");
                                                sb.append(lng3);
                                                sb.append(" > ");
                                                sb.append(lng2);
                                                sb.append(str4);
                                                sb.append(lng);
                                                sb.append(str2);
                                                sb.append(iD);
                                                WriteHelper.getP(sb.toString());
                                                try {
                                                    randomAccessFile2.close();
                                                    return;
                                                } catch (Throwable e9) {
                                                    WriteHelper.getL("ZipAlign close fail", e9);
                                                    return;
                                                }
                                            } catch (IOException e2) { if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
 if (GgNoop.never) {
                        throw new IOException();
                    }
                                                if (GgNoop.never) {
                        throw new IOException();
                    }

                                                e = e2;
                                                str = "ZipAlign close fail";
                                            } catch (Throwable e2) {
                                                th2 = e2;
                                                str = "ZipAlign close fail";
                                                randomAccessFile = randomAccessFile2;
                                                th = th2;
                                                if (randomAccessFile == null) {
                                                    throw th;
                                                }
                                                try {
                                                    randomAccessFile.close();
                                                    throw th;
                                                } catch (Throwable e9) {
                                                    WriteHelper.getL(str, e9);
                                                    throw th;
                                                }
                                            }
                                        } catch (IOException e2) {
                                            e = e2;
                                        } catch (Throwable e2) {
                                            th2 = e2;
                                        }
                                    } else {
                                        int i2 = iD;
                                        long j8 = lng;
                                        randomAccessFile2.seek(lng3 + 28);
                                        short sE2 = getRead2(randomAccessFile2);
                                        short sE3 = getRead2(randomAccessFile2);
                                        if (sE2 < 0 || sE3 < 0) {
                                            WriteHelper.getP("bad len for " + i + ": " + ((int) sE2) + str6 + ((int) sE3));
                                            try {
                                                randomAccessFile2.close();
                                                return;
                                            } catch (Throwable e2) {
                                                WriteHelper.getL("ZipAlign close fail", e2);
                                                return;
                                            }
                                        }
                                        int i3 = sE2 + 46;
                                        byte[] bArr = new byte[i3];
                                        randomAccessFile2.seek(lng3);
                                        String str7 = str2;
                                        short s = sE;
                                        int off = 0;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= 10 || off >= i3) {
                                                break;
                                            }
                                            int i6 = randomAccessFile2.read(bArr, off, i3 - off);
                                            if (i6 < 0) {
                                                WriteHelper.getP("Failed read buf 1: " + i + "; " + i6 + ' ' + off + ' ' + i3);
                                                break;
                                            }
                                            off += i6;
                                            i5++;
                                        }
                                        if (off < i3) {
                                            WriteHelper.getP("Failed read buf 2: " + i + "; " + off + ' ' + i3);
                                        }
                                        bArr[30] = 0;
                                        bArr[31] = 0;
                                        byteArrayOutputStream.write(bArr);
                                        lng3 += (long) (sE3 + i3);
                                        j7 += (long) i3;
                                        i++;
                                        str3 = str6;
                                        sE = s;
                                        str2 = str7;
                                        iD = i2;
                                        lng = j8;
                                        str4 = str4;
                                    }
                                }
                                String str8 = str4;
                                String str9 = str2;
                                int i7 = iD;
                                long pos = lng;
                                if (lng3 != lng2) {
                                    WriteHelper.getP("Not all CD reads: " + lng3 + " != " + lng2 + str8 + pos + str9 + i7);
                                    try {
                                        randomAccessFile2.close();
                                        return;
                                    } catch (Throwable e2) {
                                        WriteHelper.getL("ZipAlign close fail", e2);
                                        return;
                                    }
                                }
                                if (lng3 != j7) {
                                    byte[] bArr2 = new byte[22];
                                    randomAccessFile2.seek(lng3);
                                    randomAccessFile2.read(bArr2);
                                    int i8 = (int) (j7 - pos);
                                    bArr2[12] = (byte) (i8 & 255);
                                    bArr2[13] = (byte) ((i8 >>> 8) & 255);
                                    bArr2[14] = (byte) ((i8 >>> 16) & 255);
                                    bArr2[15] = (byte) ((i8 >>> 24) & 255);
                                    byteArrayOutputStream.write(bArr2);
                                    long j10 = 22;
                                    lng3 += j10;
                                    newLength = j7 + j10;
                                    if (lng3 != j5) {
                                        WriteHelper.getP("Fail check end: " + lng3 + " != " + j5);
                                        try {
                                            randomAccessFile2.close();
                                            return;
                                        } catch (Throwable e2) {
                                            WriteHelper.getL("ZipAlign close fail", e2);
                                            return;
                                        }
                                    }
                                    if (newLength > lng3) {
                                        WriteHelper.getP("Fail check new length: " + newLength + " > " + lng3);
                                        try {
                                            randomAccessFile2.close();
                                            return;
                                        } catch (Throwable e2) {
                                            WriteHelper.getL("ZipAlign close fail", e2);
                                            return;
                                        }
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    if (newLength != ((long) byteArray.length) + pos) {
                                        WriteHelper.getP("Fail check buffer length: " + newLength + " != " + pos + byteArray.length);
                                        try {
                                            randomAccessFile2.close();
                                            return;
                                        } catch (Throwable e2) {
                                            WriteHelper.getL("ZipAlign close fail", e2);
                                            return;
                                        }
                                    }
                                    randomAccessFile2.seek(pos);
                                    z = true;
                                    try {
                                        randomAccessFile2.write(byteArray);
                                        randomAccessFile2.setLength(newLength);
                                    } catch (IOException e2) {
                                        e = e2;
                                        randomAccessFile = randomAccessFile2;
                                    }
                                } else {
                                    newLength = j7;
                                    z = false;
                                }
                                randomAccessFile2.close();
                                try {                                    if (GgNoop.never) {
                        throw new IOException();
                    }

                                    WriteHelper.getD("ZipAlign fix: " + lng3 + " => " + newLength + " (" + (lng3 - newLength) + ')');
                                    return;
                                } catch (IOException e2) {
                                    e = e2;
                                    randomAccessFile = null;
                                    WriteHelper.getL("ZipAlign fail", e);
                                    if (z) {
                                        throw e;
                                    }
                                    if (randomAccessFile != null) {
                                        try {
                                            randomAccessFile.close();
                                            return;
                                        } catch (Throwable e3) {
                                            WriteHelper.getL(str, e3);
                                            return;
                                        }
                                    }
                                    return;
                                }
                            } catch (Throwable e2) {
                                WriteHelper.getS("ZipAlign failed alloc: " + (iD + 22), e2);
                                try {
                                    randomAccessFile2.close();
                                    return;
                                } catch (Throwable e3) {
                                    WriteHelper.getL("ZipAlign close fail", e3);
                                    return;
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                        }
                        randomAccessFile = randomAccessFile2;
                        z = false;
                        try {
                            WriteHelper.getL("ZipAlign fail", e);
                            if (z) {
                                throw e;
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                                return;
                            }
                            return;
                        } catch (Throwable e2) {
                            th2 = e2;
                            th = th2;
                            if (randomAccessFile == null) {
                                throw th;
                            }
                            randomAccessFile.close();
                            throw th;
                        }
                    } catch (Throwable e2) {
                        th = e2;
                        randomAccessFile = randomAccessFile2;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (IOException e2) {
                e = e2;
                z = false;
            }
        } catch (Throwable e2) {
            th = e2;
            randomAccessFile = null;
        }
        if (randomAccessFile == null) {try {

            throw th;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
        }try {

        randomAccessFile.close();
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}try {

        throw th;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
    }

    public static boolean isEndsWith(String str) {
        return str != null && str.startsWith("lib/") && str.endsWith(".so") && str.lastIndexOf(47) > 4;
    }

    private static boolean isC(long j) {
        return (j & 4095) == 0;
    }

    public static int getRead(RandomAccessFile randomAccessFile) throws IOException {
        int i = randomAccessFile.read();
        int i2 = randomAccessFile.read();
        int i3 = randomAccessFile.read();
        int i4 = randomAccessFile.read();
        if ((i | i2 | i3 | i4) >= 0) {
            return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
        }
        throw new EOFException();
    }

    private static short getRead2(RandomAccessFile randomAccessFile) throws IOException {
        int i = randomAccessFile.read();
        int i2 = randomAccessFile.read();
        if ((i | i2) >= 0) {
            return (short) ((i2 << 8) + i);
        }
        throw new EOFException();
    }

    public static void handleSeek2(File file) {
Throwable th = null;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile2.length();
                if (length < 22) {
                    throw new IOException("ZipAlign native-lib check: too small for a zip: " + length);
                }
                randomAccessFile2.seek(length - 12);
                short s = (short) 65535;
                int iE = getRead2(randomAccessFile2) & 65535;
                int read = getRead(randomAccessFile2);
                long read2 = getRead(randomAccessFile2);
                if (iE <= 0 || read <= 0 || read2 <= 0) {
                    throw new IOException("ZipAlign native-lib check: unreadable central directory");
                }
                randomAccessFile2.seek(read2);
                int i = 0;
                int i2 = 0;
                while (i < iE) {
                    if (getRead(randomAccessFile2) != 33639248) {
                        throw new IOException("ZipAlign native-lib check: bad central-directory signature");
                    }
                    randomAccessFile2.skipBytes(6);
                    short sE = getRead2(randomAccessFile2);
                    randomAccessFile2.skipBytes(16);
                    int iE2 = getRead2(randomAccessFile2) & s;
                    int iE3 = getRead2(randomAccessFile2) & s;
                    int iE4 = getRead2(randomAccessFile2) & s;
                    randomAccessFile2.skipBytes(8);
                    long jD2 = ((long) getRead(randomAccessFile2)) & 4294967295L;
                    byte[] bytes = new byte[iE2];
                    randomAccessFile2.readFully(bytes);
                    String str = new String(bytes, "UTF-8");
                    long filePointer = ((long) iE4) + randomAccessFile2.getFilePointer() + ((long) iE3);
                    if (isEndsWith(str)) {
                        randomAccessFile2.seek(jD2 + 26);
                        int i3 = i2;
                        long jE = jD2 + 30 + ((long) (getRead2(randomAccessFile2) & 65535)) + ((long) (getRead2(randomAccessFile2) & 65535));
                        if (sE != 0) {
                            WriteHelper.getI("ZipAlign native-lib check: " + str + " is compressed (method " + ((int) sE) + ")");
                            throw new IOException("ZipAlign native-lib check failed: " + str + " is compressed");
                        }
                        if (!isC(jE)) {
                            WriteHelper.getI("ZipAlign native-lib check: " + str + " data offset " + jE + " is not page-aligned");
                            throw new IOException("ZipAlign native-lib check failed: " + str + " is not page-aligned");
                        }
                        i2 = i3 + 1;
                    }
                    randomAccessFile2.seek(filePointer);
                    i++;
                    s = (short) 65535;
                }
                WriteHelper.getD("ZipAlign native-lib check: " + i2 + " lib entries ok");
                try {
                    randomAccessFile2.close();
                } catch (Throwable e) {
                    WriteHelper.getL("ZipAlign close fail", e);
                }
            } catch (Throwable e) {
                th = e;
                randomAccessFile = randomAccessFile2;
                Throwable th3 = th;
                if (randomAccessFile == null) {
                    throw th3;
                }
                try {
                    randomAccessFile.close();
                    throw th3;
                } catch (Throwable e2) {
                    WriteHelper.getL("ZipAlign close fail", e2);
                    throw th3;
                }
            }
        } catch (Throwable e) {
            th = e;
        }
    }
}
