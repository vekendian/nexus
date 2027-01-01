package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.util.Base64;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestInputStream;
import java.security.DigestOutputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import android.content.DialogInterface;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import android.view.View;

import org.vekendian.nexus.data.ApkFileProvider;
import org.vekendian.nexus.io.AligningZipOutputStream;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper15;


public class ManualInstallHelper {
    static ManualInstallHelper manualInstallHelper;

    private final RandomAccessFile[] randomAccessFileArray;

    private final File file4;

    File file5;

    File file6;

    private String text;

    private final String text2;

    private final String text3;
    private final String text4;
    private final String text5;
    private final int intValue;
    private final Inner4[] manualInstallHelper4Array;
    private final MessageDigest messageDigest2;
    private final MessageDigest messageDigest3;
    private final MessageDigest messageDigest4;
    private Manifest manifest3;
    private Map map3;
    private Set set2;
    volatile AlertDialog alertDialog;
    private byte[] byteArray2;
    private static final String[] STRING_ARRAY = {"archive-parse", "package", "version", "application", "label", "signature", "signature-digest", "signature-official", "commit-hash", "binding-missing", "binding-mismatch", "component", "instrumentation", "provider"};
    private static final String[] STRING_ARRAY2 = {"repack-start", "verify-start", "verify-pass", "root-install-start", "root-install-return", "manual-install-start", "unknown-source-settings-start", "unknown-source-settings-failed", "package-installed", "old-uninstall-start", "preflight-start", "preflight-root-granted", "preflight-root-unavailable", "preflight-root-unanswered", "preflight-manual-start", "preflight-manual-granted", "preflight-manual-refused", "install-mode-unavailable", "installer-removed", "normal-service-ready"};
    private static final String[] STRING_ARRAY3 = {"installer-removed", "normal-service-ready"};
    private static final Pattern PATTERN = Pattern.compile("[0-9a-f]{32}\\.part\\.apk");
    private static final String[] STRING_ARRAY4 = {"classes.dex", "AndroidManifest.xml", "resources.arsc", "META-INF/MANIFEST.MF", "META-INF/CERT.SF", "META-INF/CERT.RSA"};
    static byte byteValue = 0;
    static byte[][] nestedArray = null;
    static final boolean[] BOOLEAN_ARRAY = {false, true, false, true, true, true};
    static volatile ManualInstallReadStringParcel manualInstallReadStringParcel = null;
    private static final Object OBJECT = new Object();
    public static volatile WeakReference weakReference = new WeakReference(null);
    private static final Runnable RUNNABLE = new ManualInstallPostDelayedTask_2();
    public static volatile WeakReference weakReference2 = new WeakReference(null);
    public static volatile WeakReference weakReference3 = new WeakReference(null);
    public static volatile WeakReference weakReference4 = new WeakReference(null);
    private static volatile int intValue2 = 0;
    private static volatile boolean flag = false;
    static volatile int intValue3 = 0;
    private static final byte[] BYTE_ARRAY = new byte[0];
    private static volatile WeakReference weakReference5 = new WeakReference(null);
    private static String text6 = null;
    private static final Object OBJECT2 = new Object();

    private ManualInstallHelper() {
        String label;
        String[] strArr = STRING_ARRAY4;
        this.randomAccessFileArray = new RandomAccessFile[strArr.length];
        this.manualInstallHelper4Array = new Inner4[strArr.length];
        this.alertDialog = null;try {

        this.messageDigest2 = MessageDigest.getInstance("SHA1");
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}try {

        this.messageDigest3 = MessageDigest.getInstance("SHA1");
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}try {

        this.messageDigest4 = MessageDigest.getInstance("SHA-256");
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        this.text2 = getD12();
        File workDir = getAbsolutePath2(true);
        workDir.mkdirs();
        this.file4 = workDir;
        WriteHelper.getD("Int dir: " + workDir.getAbsolutePath());
        runAbsolutePath();
        WriteHelper.getD("Apk: " + this.file5.getAbsolutePath());
        runParentFile();
        if (manualInstallReadStringParcel.text2 == null) {
            manualInstallReadStringParcel.text2 = getE0();
        }
        if (manualInstallReadStringParcel.text3 == null) {
            do {
                label = getNextInt2(1);
            } while (MainActivityHelper.TEXT2.equals(label));
            manualInstallReadStringParcel.text3 = label;
        }
        String packageName = manualInstallReadStringParcel.text2;
        this.text3 = packageName;
        this.text4 = manualInstallReadStringParcel.text3;
        String versionName = manualInstallReadStringParcel.text4 != null ? manualInstallReadStringParcel.text4 : getNextInt2(2);
        this.text5 = versionName;
        manualInstallReadStringParcel.text4 = versionName;
        int versionCode = manualInstallReadStringParcel.intValue2 != 0 ? manualInstallReadStringParcel.intValue2 : getNextInt();
        this.intValue = versionCode;
        manualInstallReadStringParcel.intValue2 = versionCode;
        WriteHelper.getD("package: " + MainActivityHelper.TEXT + " -> " + packageName);
    }

    private static int[] getShort(ByteBuffer byteBuffer, int mapOffset, int fileSize, int stringIdsSize, int stringIdsOffset, int minOffset) {
        if (mapOffset < minOffset || mapOffset > fileSize - 4) {
            throw new ManualInstallException("hashDex: map list out of bounds");
        }
        long itemCount = getInt(byteBuffer, mapOffset);
        long mapEnd = ((long) mapOffset) + 4 + (12 * itemCount);
        if (itemCount >= 1 && itemCount <= 2147483647L) {
            long limit = fileSize;
            if (mapEnd <= limit) {
                int count = (int) itemCount;
                int mapEndOffset = (int) mapEnd;
                int[] types = new int[count];
                int[] offsets = new int[count];
                long[] sizes = new long[count];
                int prevOffset = -1;
                for (int itemIndex = 0; itemIndex < count; itemIndex++) {
                    int entryOffset = mapOffset + 4 + (itemIndex * 12);
                    int type = byteBuffer.getShort(entryOffset) & 65535;
                    int unused = byteBuffer.getShort(entryOffset + 2) & 65535;
                    long size = getInt(byteBuffer, entryOffset + 4);
                    long offset = getInt(byteBuffer, entryOffset + 8);
                    if (unused != 0 || size < 1 || offset >= limit || (itemIndex > 0 && offset <= prevOffset)) {
                        throw new ManualInstallException("hashDex: invalid map item");
                    }
                    types[itemIndex] = type;
                    prevOffset = (int) offset;
                    offsets[itemIndex] = prevOffset;
                    sizes[itemIndex] = size;
                }
                int stringDataIndex = -1;
                int stringIdsIndex = -1;
                int mapListIndex = -1;
                for (int itemIndex = 0; itemIndex < count; itemIndex++) {
                    int itemType = types[itemIndex];
                    if (itemType == 1) {
                        if (stringIdsIndex >= 0) {
                            throw new ManualInstallException("hashDex: duplicate string_ids map item");
                        }
                        stringIdsIndex = itemIndex;
                    } else if (itemType == 4096) {
                        if (mapListIndex >= 0) {
                            throw new ManualInstallException("hashDex: duplicate map_list item");
                        }
                        mapListIndex = itemIndex;
                    } else if (itemType != 8194) {
                        continue;
                    } else {
                        if (stringDataIndex >= 0) {
                            throw new ManualInstallException("hashDex: duplicate string_data map item");
                        }
                        stringDataIndex = itemIndex;
                    }
                }
                if (stringIdsIndex >= 0) {
                    long stringCount = stringIdsSize;
                    if (sizes[stringIdsIndex] == stringCount && offsets[stringIdsIndex] == stringIdsOffset) {
                        if (mapListIndex < 0 || sizes[mapListIndex] != 1 || offsets[mapListIndex] != mapOffset) {
                            throw new ManualInstallException("hashDex: map_list entry mismatch");
                        }
                        int nextIndex = mapListIndex + 1;
                        if (mapEndOffset > (nextIndex < count ? offsets[nextIndex] : fileSize)) {
                            throw new ManualInstallException("hashDex: map list overlaps another section");
                        }
                        if (stringDataIndex < 0 || sizes[stringDataIndex] != stringCount) {
                            throw new ManualInstallException("hashDex: string_data map mismatch");
                        }
                        int dataStart = offsets[stringDataIndex];
                        int nextDataIndex = stringDataIndex + 1;
                        int dataEnd = nextDataIndex < count ? offsets[nextDataIndex] : fileSize;
                        if (dataStart < minOffset || dataStart >= dataEnd || dataEnd > fileSize) {
                            throw new ManualInstallException("hashDex: string data out of bounds");
                        }
                        return new int[]{dataStart, dataEnd};
                    }
                }
                throw new ManualInstallException("hashDex: string_ids map mismatch");
            }
        }
        throw new ManualInstallException("hashDex: map list out of bounds");
    }

    private static byte[] getCharAt(String value) {
        byte[] encoded = new byte[value.length() * 3];
        int newLength = 0;
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == 0) {
                int i3 = newLength + 1;
                encoded[newLength] = -64;
                newLength += 2;
                encoded[i3] = -128;
            } else if (ch < 128) {
                encoded[newLength] = (byte) ch;
                newLength++;
            } else if (ch < 2048) {
                int i4 = newLength + 1;
                encoded[newLength] = (byte) ((ch >> 6) | 192);
                newLength += 2;
                encoded[i4] = (byte) ((ch & '?') | 128);
            } else {
                encoded[newLength] = (byte) ((ch >> '\f') | 224);
                int i5 = newLength + 2;
                encoded[newLength + 1] = (byte) (((ch >> 6) & 63) | 128);
                newLength += 3;
                encoded[i5] = (byte) ((ch & '?') | 128);
            }
        }
        return Arrays.copyOf(encoded, newLength);
    }

    private void runParentFile() {
        handleDelete(this.file4);
        File parentFile = this.file5.getParentFile();
        if (parentFile == null || parentFile.equals(this.file4)) {
            return;
        }
        handleDelete(parentFile);
    }

    private static long getInt(ByteBuffer byteBuffer, int index) {
        return ((long) byteBuffer.getInt(index)) & 4294967295L;
    }

    private static final boolean REINSTALL_UNDER_RANDOM_NAME = false;

    /**
     * Whether the first-run "reinstall under a random package name" flow must run.
     * Disabled: GameGuardian stays a single app under its own package, no second APK is generated.
     */
    public static boolean isExists() {
        if (!REINSTALL_UNDER_RANDOM_NAME) {
            return false;
        }
        runDelete5();
        try {
            if (!new File(Tools.removeNewLinesChars("2gdwd2JJ1vnls1lqvwdoo")).exists()) {
                if (MainActivityHelper.TEXT.equals(Tools.getC0()) && !getMkdirs("installer.fail").exists()) {
                    return true;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        return false;
    }

    private void handleDelete(File dir) {
        String[] names;
        if (dir == null || (names = dir.list()) == null) {
            return;
        }
        for (String child : names) {
            if (isMatcher(child)) {
                File part = new File(dir, child);
                if (!part.equals(this.file6) && part.isFile() && !part.delete()) {
                    WriteHelper.getP("Failed sweep orphaned part: " + child);
                }
            }
        }
    }

    private static File getDirectory(String child) {
        File parent = Tools.getFile2();
        if (parent != null && !parent.isDirectory()) {
            parent.mkdirs();
        }
        return new File(parent, child);
    }

    private static String getRandomUUID() {
        return Tools.removeNewLinesChars("2gdwd2orfdo2wps21") + UUID.randomUUID();
    }

    private static byte[] getCopyOf(byte[] original) {
        byte[] corrupted = Arrays.copyOf(original, original.length);
        if (corrupted.length > 0) {
            int middle = corrupted.length / 2;
            corrupted[middle] = (byte) (corrupted[middle] ^ 1);
        }
        return corrupted;
    }

    private void handleDelete2(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (!this.file6.exists() || this.file6.delete()) {
            return;
        }
        WriteHelper.getP("Failed discard part: " + this.file6.getName());
    }

    private static String getNextBytes() {
        byte[] random = new byte[16];
        new SecureRandom().nextBytes(random);
        return GgNoopHelper4_2.getToCharArray(random) + ".apk";
    }

    private static int getD1(int value, byte[] buffer, int offset) {
        int count = 0;
        while (true) {
            int chunk = value & 127;
            value >>>= 7;
            if (value != 0) {
                chunk |= 128;
            }
            int next = count + 1;
            buffer[count + offset] = (byte) chunk;
            if (value == 0) {
                return next;
            }
            count = next;
        }
    }

    private static int getNextInt() {
        return Tools.RANDOM.nextInt(((int) (((1 * 16985.2f) - 830.2f) + 0.5f)) * 2) + 1;
    }

    private static int getE1(int value) {
        if (value < 128) {
            return 1;
        }
        if (value < 16384) {
            return 2;
        }
        return value < 2097152 ? 3 : 4;
    }

    private void runName() throws IOException {
        String logMessage = null;
        ZipInputStream zipInput = getRethrow3();
        while (true) {
            try {
                ZipEntry entry = zipInput.getNextEntry();
                if (entry == null) {
                    zipInput.close();
                    return;
                }
                int entryIndex = getName2(entry);
                if (entryIndex != -1) {
                    this.manualInstallHelper4Array[entryIndex] = new Inner4(new ZipEntry(entry), getDigest(entry, zipInput, entryIndex));
                    logMessage = "list: " + entryIndex;
                } else if (isCharAt2(entry.getName())) {
                    Map map = getMap();
                    this.map3 = map;
                    map.put(entry.getName(), getDigest4(entry, zipInput));
                    logMessage = "secondary dex: " + entry.getName();
                }
                WriteHelper.getD(logMessage);
            } catch (Throwable e) {
                zipInput.close();
                throw e;
            }
        }
    }

    public static void handleFailedInstall(int requestCode, int resultCode, Intent intent) {
        ManualInstallReadStringParcel state = manualInstallReadStringParcel;
        WriteHelper.getD("instance: " + manualInstallHelper + "; " + state);
        if (state == null) {
            return;
        }
        state.text5 += "\nget: " + resultCode + " for: " + requestCode + " with: " + intent;
        ManualInstallHelper installer = manualInstallHelper;
        if (installer == null) {
            return;
        }
        if (requestCode != 1) {
            if (requestCode != 2) {
                return;
            }
            handleT0(DHelper.getF(R.string.failed_uninstall), requestCode, resultCode, getFromParts(MainActivityHelper.TEXT));
        } else {
            if (Tools.isE1(installer.text3)) {
                state.intValue3 = (~requestCode) & state.intValue3;
                return;
            }
            handleT0(DHelper.getF(R.string.failed_install) + "\n\n" + Tools.getN1(R.string.manual_install) + ":\n" + manualInstallHelper.file5.getAbsolutePath(), requestCode, resultCode, manualInstallHelper.getArray2());
        }
    }

    private void runOk() {
        if (isQ0(manualInstallReadStringParcel.intValue4)) {
            try {
                GgNoopHelper.getN("exec pm uninstall " + MainActivityHelper.TEXT, 45);
            } catch (Throwable e) {
                WriteHelper.getL("run cmd fail", e);
            }
        }
        String oldPackage = MainActivityHelper.TEXT;
        if (!Tools.isE1(oldPackage)) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(DHelper.getF(R.string.install_finished)).setPositiveButton(DHelper.getF(R.string.ok), new ClickListenerP0(1600)));
            return;
        }
        if (manualInstallReadStringParcel.flag4) {
            for (Intent intent : getFromParts(oldPackage)) {
                try {
                    handleRemoveCallbacks2(intent, 2);
                    break;
                } catch (ActivityNotFoundException e) {
                    WriteHelper.getL("intent fail", e);
                }
            }
        } else {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(DHelper.getF(R.string.need_uninstall)).setPositiveButton(DHelper.getF(R.string.ok), new ManualInstallClickListener2_2(this)));
        }
        throw new RuntimeException("Failed uninstall self");
    }

    private String getDigest(ZipEntry zipEntry, ZipInputStream zipInputStream, int entryIndex) throws IOException {
        this.messageDigest2.reset();
        DigestOutputStream digestOutputStream = new DigestOutputStream(getOutputStream(entryIndex), this.messageDigest2);
        this.messageDigest3.reset();
        DigestInputStream digestInputStream = new DigestInputStream(zipInputStream, this.messageDigest3);
        try {
            byte[] buffer = getArray();
            while (true) {
                int len = digestInputStream.read(buffer);
                if (len == -1) {
                    digestOutputStream.flush();
                    digestOutputStream.close();
                    String extractedDigest = Base64.encodeToString(this.messageDigest2.digest(), 2);
                    String sourceDigest = Base64.encodeToString(this.messageDigest3.digest(), 2);
                    WriteHelper.getD("extract " + zipEntry.getName() + ": " + sourceDigest + " -> " + extractedDigest);
                    handleName(zipEntry, entryIndex, extractedDigest, sourceDigest);
                    return extractedDigest;
                }
                digestOutputStream.write(buffer, 0, len);
            }
        } catch (Throwable e) {
            digestOutputStream.close();
            String extractedDigest = Base64.encodeToString(this.messageDigest2.digest(), 2);
            WriteHelper.getD("extract " + zipEntry.getName() + ": " + Base64.encodeToString(this.messageDigest3.digest(), 2) + " -> " + extractedDigest);
            throw e;
        }
    }

    public static void runG0() {
        ManualInstallReadStringParcel state = manualInstallReadStringParcel;
        if (state != null && state.flag5 && ManualInstallReadStringParcel.flag) {
            ManualInstallReadStringParcel.flag2 = true;
            state.flag5 = false;
            state.intValue3 &= -5;
        }
    }

    private void handleMethod(ZipEntry zipEntry, int entryIndex) throws IOException {
        WriteHelper.getD("updateEntry f: " + AligningZipOutputStream.describeEntry(zipEntry));
        CRC32 crc32 = new CRC32();
        InputStream inputStream = getInputStream(entryIndex);
        try {
            byte[] buffer = getArray();
            long total = 0;
            while (true) {
                int len = inputStream.read(buffer);
                if (len == -1) {
                    break;
                } else if (len != 0) {
                    total += (long) len;
                    crc32.update(buffer, 0, len);
                }
            }
            inputStream.close();
            zipEntry.setCrc(crc32.getValue());
            long size = getRethrow2(entryIndex);
            zipEntry.setSize(size);
            zipEntry.setCompressedSize(zipEntry.getMethod() == 0 ? size : -1L);
            WriteHelper.getD("updateEntry t: " + AligningZipOutputStream.describeEntry(zipEntry) + ' ' + size + ' ' + total);
        } catch (Throwable e) {
            inputStream.close();
            throw e;
        }
    }

    private void handleManualInstallGg(ManualInstallGgNoop dexFile) {
        isInt(dexFile, true);
    }

    private static int getH0() {
        return (int) (((1 * 18038.1f) - 1883.1f) + 0.5f);
    }

    static void runManualInstall() {
        int progress = manualInstallReadStringParcel.intValue + intValue2;
        if (progress > 1000) {
            progress = 1000;
        }
        ProgressBar progressBar = (ProgressBar) weakReference2.get();
        if (progressBar != null) {
            progressBar.setMax(1000);
            progressBar.setProgress(progress);
        }
        TextView textView = (TextView) weakReference3.get();
        if (textView != null) {
            textView.setText(Tools.getConfigNumberLocale("%.1f %%", Double.valueOf((((double) progress) * 100.0d) / 1000.0d)));
        }
        if (intValue2 < 199) {
            intValue2++;
        }
        if (manualInstallReadStringParcel.intValue == 600) {
            if (intValue2 == 60) {
                TextView messageView = (TextView) weakReference4.get();
                String apkPath = manualInstallReadStringParcel.text;
                if (messageView != null && apkPath != null) {
                    messageView.setText(DHelper.getF(R.string.installing) + "\n\n" + Tools.getN1(R.string.manual_install) + ":\n" + apkPath);
                }
            }
            if (intValue2 == 198 && manualInstallHelper != null && manualInstallReadStringParcel.flag4) {
                handleT0(DHelper.getF(R.string.failed_install) + "\n\n" + Tools.getN1(R.string.manual_install) + ":\n" + manualInstallHelper.file5.getAbsolutePath(), 1, -123, manualInstallHelper.getArray2());
            }
        }
    }

    private boolean isInt(ManualInstallGgNoop dexFile, boolean mustRewrite) {
        byte[] header = new byte[8];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(header);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        ByteBuffer headerBuffer = byteBufferWrap.order(byteOrder);
        long dexSize = dexFile.getCapacity();
        if (dexSize < 64) {
            throw new ManualInstallException("fixDex: truncated classes.dex header");
        }
        dexFile.handlePosition(56L);
        if (dexFile.getRead(header, 0, 8) != 8) {
            throw new ManualInstallException("fixDex: truncated classes.dex header");
        }
        headerBuffer.position(0);
        int stringCount = headerBuffer.getInt();
        int stringIdsOffset = headerBuffer.getInt();
        if (stringCount >= 1) {
            int i3 = 64;
            if (stringIdsOffset >= 64) {
                long stringIdsPos = stringIdsOffset;
                if ((((long) stringCount) * 4) + stringIdsPos <= dexSize) {
                    int idsSize = stringCount * 4;
                    byte[] stringIds = new byte[idsSize];
                    dexFile.handlePosition(stringIdsPos);
                    if (dexFile.getArray(stringIds) != idsSize) {
                        throw new ManualInstallException("fixDex: truncated string_ids table");
                    }
                    ByteBuffer idsBuffer = ByteBuffer.wrap(stringIds).order(byteOrder);
                    int[] stringOffsets = new int[stringCount];
                    int index = 0;
                    while (index < stringCount) {
                        int stringOffset = idsBuffer.getInt();
                        stringOffsets[index] = stringOffset;
                        if (stringOffset >= i3) {
                            long j2 = stringIdsPos;
                            if (stringOffset < dexSize && (index <= 0 || stringOffset > stringOffsets[index - 1])) {
                                index++;
                                stringIdsPos = j2;
                                i3 = 64;
                                continue;
                            }
                        }
                        throw new ManualInstallException("fixDex: string_ids offsets are not strictly increasing");
                    }
                    long j3 = stringIdsPos;
                    int dataStart = stringOffsets[0];
                    long dataStartPos = dataStart;
                    long dataLength = dexSize - dataStartPos;
                    if (dataLength > 2147483647L) {
                        throw new ManualInstallException("fixDex: string_data tail is out of bounds");
                    }
                    int dataSize = (int) dataLength;
                    byte[] stringData = new byte[dataSize];
                    dexFile.handlePosition(dataStartPos);
                    if (dexFile.getArray(stringData) != dataSize) {
                        throw new ManualInstallException("fixDex: truncated string_data section");
                    }
                    String target = MainActivityHelper.APP_CLASS_PACKAGE.replace('.', '/');
                    String replacement = this.text3.replace('.', '/');
                    if (target.length() < replacement.length()) {
                        throw new ManualInstallException("fixDex: generated package is longer than the original");
                    }
                    String[] strings = new String[stringCount];
                    int[] stringSizes = new int[stringCount];
                    int stringIndex = 0;
                    while (true) {
                        String str = "fixDex: string ";
                        if (stringIndex < stringCount) {
                            long j6 = dataStartPos;
                            int start = stringOffsets[stringIndex] - dataStart;
                            int next = stringIndex + 1;
                            int end = next < stringCount ? stringOffsets[next] - dataStart : dataSize;
                            if (start >= end) {
                                throw new ManualInstallException("fixDex: string " + stringIndex + " has an empty slot");
                            }
                            Inner3 decoded = getManualInstallHelper(stringData, start, end, stringIndex);
                            strings[stringIndex] = decoded.text;
                            stringSizes[stringIndex] = decoded.intValue2;
                            stringIndex = next;
                            dataStartPos = j6;
                        } else {
                            long j7 = dataStartPos;
                            int lastIndex = stringCount - 1;
                            int dataEnd = (stringOffsets[lastIndex] - dataStart) + stringSizes[lastIndex];
                            if (dataEnd < 1 || dataEnd > dataSize) {
                                throw new ManualInstallException("fixDex: string_data section is out of bounds");
                            }
                            byte[][] encoded = new byte[stringCount][];
                            HashMap expectedCounts = new HashMap();
                            int packedSize = 0;
                            int i16 = 0;
                            int rewrittenCount = 0;
                            while (true) {
                                String str2 = str;
                                if (i16 < stringCount) {
                                    String original = strings[i16];
                                    String rewritten = original.replace(target, replacement);
                                    if (!original.equals(rewritten)) {
                                        rewrittenCount++;
                                    }
                                    strings[i16] = rewritten;
                                    byte[] mutf8 = getCharAt(rewritten);
                                    String str4 = replacement;
                                    String[] strArr2 = strings;
                                    int encodedSize = getE1(rewritten.length()) + mutf8.length + 1;
                                    byte[] dest = new byte[encodedSize];
                                    int i18 = rewrittenCount;
                                    String str5 = target;
                                    byte[] bArr6 = stringData;
                                    System.arraycopy(mutf8, 0, dest, getD1(rewritten.length(), dest, 0), mutf8.length);
                                    encoded[i16] = dest;
                                    if (packedSize > dataEnd - encodedSize) {
                                        throw new ManualInstallException("fixDex: repacked string_data section does not fit");
                                    }
                                    packedSize += encodedSize;
                                    Integer num = (Integer) expectedCounts.get(rewritten);
                                    expectedCounts.put(rewritten, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                                    i16++;
                                    str = str2;
                                    rewrittenCount = i18;
                                    replacement = str4;
                                    strings = strArr2;
                                    target = str5;
                                    stringData = bArr6;
                                } else {
                                    byte[] dest = stringData;
                                    String str6 = target;
                                    if (rewrittenCount == 0) {
                                        if (mustRewrite) {
                                            throw new ManualInstallException("fixDex: no string in classes.dex carried the original package");
                                        }
                                        return false;
                                    }
                                    ByteBuffer byteBufferOrder3 = ByteBuffer.wrap(stringIds).order(ByteOrder.LITTLE_ENDIAN);
                                    int length = 0;
                                    for (int i = 0; i < stringCount; i++) {
                                        int value = dataStart + length;
                                        stringOffsets[i] = value;
                                        byteBufferOrder3.putInt(i * 4, value);
                                        byte[] src = encoded[i];
                                        System.arraycopy(src, 0, dest, length, src.length);
                                        length += encoded[i].length;
                                    }
                                    Arrays.fill(dest, length, dataEnd, (byte) 0);
                                    dexFile.handlePosition(j3);
                                    dexFile.handleRethrow(stringIds);
                                    dexFile.handlePosition(j7);
                                    dexFile.handleRethrow2(dest, 0, dataEnd);
                                    byte[] reread = new byte[dataEnd];
                                    dexFile.handlePosition(j7);
                                    if (dexFile.getArray(reread) != dataEnd) {
                                        throw new ManualInstallException("fixDex: re-read of string_data section failed");
                                    }
                                    HashMap actualCounts = new HashMap();
                                    int checkIndex = 0;
                                    while (checkIndex < stringCount) {
                                        int start = stringOffsets[checkIndex] - dataStart;
                                        int next = checkIndex + 1;
                                        int end = next < stringCount ? stringOffsets[next] - dataStart : packedSize;
                                        if (start >= end) {
                                            throw new ManualInstallException(str2 + checkIndex + " has an empty slot");
                                        }
                                        Inner3 decoded = getManualInstallHelper(reread, start, end, checkIndex);
                                        if (decoded.intValue2 != end - start) {
                                            throw new ManualInstallException("fixDex: string_data items are not contiguous at " + checkIndex);
                                        }
                                        String key = decoded.text;
                                        String originalPackage = str6;
                                        if (key.indexOf(originalPackage) >= 0) {
                                            throw new ManualInstallException("fixDex: rewritten DEX still contains the original package");
                                        }
                                        Integer num2 = (Integer) actualCounts.get(key);
                                        actualCounts.put(key, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                                        str6 = originalPackage;
                                        checkIndex = next;
                                    }
                                    if (!expectedCounts.equals(actualCounts)) {
                                        throw new ManualInstallException("fixDex: on-disk string_data does not match the expected re-base");
                                    }
                                    byte[] buffer = getArray();
                                    dexFile.handlePosition(32L);
                                    this.messageDigest2.reset();
                                    while (true) {
                                        int read = dexFile.getArray(buffer);
                                        if (read == -1) {
                                            break;
                                        }
                                        this.messageDigest2.update(buffer, 0, read);
                                    }
                                    dexFile.handlePosition(12L);
                                    dexFile.handleRethrow(this.messageDigest2.digest());
                                    Adler32 adler32 = new Adler32();
                                    dexFile.handlePosition(12L);
                                    while (true) {
                                        int read = dexFile.getArray(buffer);
                                        if (read == -1) {
                                            dexFile.handlePosition(8L);
                                            idsBuffer.putInt(0, (int) adler32.getValue());
                                            dexFile.handleRethrow2(idsBuffer.array(), 0, 4);
                                            return true;
                                        }
                                        adler32.update(buffer, 0, read);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ManualInstallException("fixDex: string_ids table is out of bounds");
    }

    private static String getI0() {
        return "" + ((1 * 109.9f) - 8.5f);
    }

    private void runFile() throws IOException {
        if (!isCharAt(manualInstallReadStringParcel.text7) || !isCharAt(manualInstallReadStringParcel.text6)) {
            throw getManualInstallException("binding-missing");
        }
        runDelete3();
        if (!this.file5.isFile()) {
            throw getManualInstallException("binding-mismatch");
        }try {

        if (!manualInstallReadStringParcel.text6.equals(getDigest7(this.file5))) {
            throw getManualInstallException("commit-hash");
        };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        try {
            getAbsolutePath(this.file5, manualInstallReadStringParcel.text7);
            runFile2();
        } catch (ManualInstallException e) {
            throw getManualInstallException2("binding-mismatch", e);
        }
    }

    private void runJ() throws IOException {
        runKey();
        int i = 0;
        while (true) {
            Inner4[] manualInstallHelper4Array = this.manualInstallHelper4Array;
            if (i >= manualInstallHelper4Array.length) {
                return;
            }
            Inner4 entry = manualInstallHelper4Array[i];
            if (entry != null) {
                handleWrite(entry.zipEntry4, i);
            }
            i++;
        }
    }

    private static String getPackageInfo(String packageName) {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = Tools.getPackageManager2().getPackageInfo(packageName, 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length == 1) {
                return getDigest6(signatureArr[0]);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static ManualInstallException getManualInstallException(String reason) {
        return getManualInstallException2(reason, null);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0104 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #0 {all -> 0x002e, blocks: (B:14:0x0012, B:19:0x001c, B:21:0x001f, B:23:0x0029, B:26:0x0031, B:28:0x0041, B:29:0x0045, B:30:0x0052, B:31:0x0059, B:17:0x0018, B:32:0x005a, B:33:0x0070, B:34:0x0071, B:36:0x0075, B:37:0x007e, B:38:0x0089, B:40:0x008e, B:44:0x00a4, B:43:0x0099, B:45:0x00a7, B:46:0x00af, B:48:0x00b5, B:51:0x00c4, B:52:0x00cc, B:57:0x00d7, B:61:0x00eb, B:62:0x00f6, B:63:0x0100, B:64:0x0104, B:70:0x0114, B:74:0x011d, B:75:0x0120, B:66:0x010b, B:69:0x0111), top: B:79:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x010b A[Catch: all -> 0x010f, TRY_ENTER, TryCatch #1 {all -> 0x010f, blocks: (B:66:0x010b, B:69:0x0111), top: B:80:0x0109, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0111 A[Catch: all -> 0x010f, TRY_LEAVE, TryCatch #1 {all -> 0x010f, blocks: (B:66:0x010b, B:69:0x0111), top: B:80:0x0109, outer: #0 }] */
    private void handleWrite(ZipEntry zipEntry, int entryIndex) throws IOException {
        ManualInstallGgNoop dexFile;
        OutputStream out = null;
        try {
            if (entryIndex == 0) {
                dexFile = new ManualInstallGgNoop(this, entryIndex, (ManualInstallTask3) null);
                try {
                    if (entryIndex == 0) {
                        handleManualInstallGg(dexFile);
                    } else {
                        handleCopyOf(dexFile);
                    }
                    dexFile.runA();
                } catch (Throwable e) {
                    dexFile.runA();
                    throw e;
                }
            } else if (entryIndex == 1) {
                runIcGg48();
            } else if (entryIndex == 2) {
                dexFile = new ManualInstallGgNoop(this, entryIndex, (ManualInstallTask3) null);
                if (entryIndex == 0) {
                    handleManualInstallGg(dexFile);
                } else {
                    handleCopyOf(dexFile);
                }
                dexFile.runA();
            } else if (entryIndex == 3) {
                Manifest parsedManifest = getDigest5(zipEntry);
                this.manifest3 = parsedManifest;
                Map<String, Attributes> entries = parsedManifest.getEntries();
                int index = 0;
                while (true) {
                    String[] strArr = STRING_ARRAY4;
                    if (index >= strArr.length) {
                        break;
                    }
                    Attributes attributes = entries.get(strArr[index]);
                    if (attributes != null) {
                        handlePutValue(attributes, getDigest2(getInputStream(index)));
                    }
                    index++;
                }
                for (String key : (Collection<String>) getSet()) {
                    Attributes attributes2 = entries.get(key);
                    if (attributes2 != null) {
                        handlePutValue(attributes2, getDigest8(key));
                    }
                }
                byte abiKind = byteValue;
                if (abiKind != 0) {
                    entries.put(abiKind == 1 ? "lib/armeabi/libAndroid.so" : "lib/arm64-v8a/libAndroid.so", entries.remove("res/raw/ydw3a"));
                    entries.put(byteValue == 1 ? "lib/x86/libAndroid.so" : "lib/x86_64/libAndroid.so", entries.remove("res/raw/ydw3x"));
                }
                Manifest manifest = this.manifest3;
                out = getOutputStream(entryIndex);
                manifest.write(out);
            } else if (entryIndex == 4) {
                Manifest manifest2 = this.manifest3;
                if (manifest2 != null) {
                    out = getOutputStream(entryIndex);
                    handleWrite2(manifest2, out);
                }
            } else {
                if (entryIndex != 5) {
                    throw new IOException("unknown index: " + entryIndex);
                }
                byte[][] cache = nestedArray;
                byte[] certSf = cache == null ? null : cache[4];
                if (certSf == null || certSf.length == 0) {
                    throw new ManualInstallException("CERT.SF is not available for signing");
                }
                if ("tamper-cert-sf".equals(this.text2)) {
                    certSf = getCopyOf(certSf);
                }
                GgNoopHelper5_2 signature = GgNoopHelper4_2.getInstance(certSf);
                byte[] certRsa = signature.byteArray2;
                if ("tamper-cert-rsa".equals(this.text2)) {
                    certRsa = getCopyOf(certRsa);
                }
                this.text = signature.text;
                out = getOutputStream(entryIndex);
                out.write(certRsa);
            }
            if (out != null) {
                out.close();
            }
        } catch (Throwable e) {
            if (0 != 0) {
                out.close();
            }try {

            throw e;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
        }
    }

    private static File getEndsWith(File apkFile) {
        String name = apkFile.getName();
        if (!name.endsWith(".apk")) {
            throw new ManualInstallException("committed apk name is not owned: " + name);
        }
        return new File(apkFile.getParentFile(), name.substring(0, name.length() - 4) + ".part.apk");
    }

    private static ManualInstallException getManualInstallException2(String reason, Throwable cause) {
        String causeText;
        handleW1(reason);
        StringBuilder sb = new StringBuilder();
        sb.append("verify: generated APK identity check failed: ");
        sb.append(reason);
        if (cause != null) {
            causeText = " (" + cause + ")";
        } else {
            causeText = "";
        }
        sb.append(causeText);
        WriteHelper.getI(sb.toString());
        return new ManualInstallException("verify: generated APK identity check failed: " + reason, cause);
    }

    private void handleMethod2(ZipEntry zipEntry, InputStream inputStream, ZipOutputStream zipOutputStream) throws IOException {
        int entryIndex = getName2(zipEntry);
        ZipEntry copy = new ZipEntry(zipEntry);
        if (entryIndex == -1) {
            byte[] buf = (byte[]) getMap().get(copy.getName());
            if (buf != null) {
                CRC32 crc32 = new CRC32();
                crc32.update(buf);
                copy.setCrc(crc32.getValue());
                copy.setSize(buf.length);
                copy.setCompressedSize(copy.getMethod() == 0 ? buf.length : -1L);
                inputStream = new ByteArrayInputStream(buf);
            }
            handleMethod3(copy, inputStream, zipOutputStream);
            return;
        }
        handleMethod(copy, entryIndex);
        Inner4 entry = this.manualInstallHelper4Array[entryIndex];
        if (entry != null) {
            entry.text2 = getDigest3(copy, zipOutputStream, entryIndex);
            return;
        }
        WriteHelper.getP("List: " + entryIndex + " is null!");
    }

    static boolean isPreflightCheckingRoot() {
        ManualInstallType2 installType;
        String diag;
        synchronized (OBJECT) {
            try {
                ManualInstallReadStringParcel state = getManualInstallRead();
                if (state.flag6) {
                    if (isN0(state.intValue4)) {
                        return true;
                    }
                    handleDiag("preflight-manual-refused");
                    runS0();
                    return false;
                }
                handleDiag("preflight-start");
                handleR1(DHelper.getF(R.string.preflight_checking_root));
                int rootState = getO0();
                if (rootState == -1) {
                    handleDiag("preflight-root-unavailable");
                    handleR1(DHelper.getF(R.string.preflight_root_unavailable));
                    installType = getManualInstallType(rootState, Build.VERSION.SDK_INT < 26 || isCheckOpNo(), state.flag5);
                    state.flag5 = false;
                } else {
                    if (rootState == 1) {
                        handleR1(DHelper.getF(R.string.preflight_root_granted));
                    } else {
                        handleDiag("preflight-root-unanswered");
                    }
                    installType = getManualInstallType(rootState, false, false);
                }
                if (installType == ManualInstallType2.ROOT) {
                    if (rootState == 1) {
                        diag = "preflight-root-granted";
                        handleDiag(diag);
                    }
                } else if (installType == ManualInstallType2.MANUAL) {
                    handleDiag("preflight-manual-start");
                    diag = "preflight-manual-granted";
                    handleDiag(diag);
                } else if (installType == ManualInstallType2.OPEN_SETTINGS) {
                    installType = getPreflightAllowInstalls();
                }
                int installMode = getManualInstallType2(installType);
                state.intValue4 = installMode;
                state.flag6 = true;
                if (isN0(installMode)) {
                    return true;
                }
                handleDiag("preflight-manual-refused");
                runS0();
                return false;
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    private String getAbsolutePath(File apkFile, String expectedSignature) throws IOException {
        runDelete3();
        handleInstance(apkFile, expectedSignature);
        PackageManager pm = Tools.getPackageManager2();
        PackageInfo packageArchiveInfo = pm.getPackageArchiveInfo(apkFile.getAbsolutePath(), 95);
        if (packageArchiveInfo == null) {
            throw getManualInstallException("archive-parse");
        }
        if (!this.text3.equals(packageArchiveInfo.packageName)) {
            throw getManualInstallException("package");
        }
        if (packageArchiveInfo.versionCode != this.intValue || !this.text5.equals(packageArchiveInfo.versionName)) {
            throw getManualInstallException("version");
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        if (applicationInfo == null) {
            throw getManualInstallException("application");
        }
        applicationInfo.sourceDir = apkFile.getAbsolutePath();
        packageArchiveInfo.applicationInfo.publicSourceDir = apkFile.getAbsolutePath();
        try {
            if (!this.text4.contentEquals(packageArchiveInfo.applicationInfo.loadLabel(pm))) {
                throw getManualInstallException("label");
            }
            Signature[] signatureArr = packageArchiveInfo.signatures;
            if (signatureArr == null || signatureArr.length != 1) {
                throw getManualInstallException("signature");
            }
            String signatureDigest = getDigest6(signatureArr[0]);
            if (!expectedSignature.equals(signatureDigest)) {
                throw getManualInstallException("signature-digest");
            }
            if (signatureDigest.equals(getAbsolutePath3()) || signatureDigest.equals(getPackageInfo(Tools.getC0()))) {
                throw getManualInstallException("signature-official");
            }
            String originalPrefix = MainActivityHelper.APP_CLASS_PACKAGE + ".";
            if (!(this.text3 + ".Application").equals(packageArchiveInfo.applicationInfo.className)) {
                throw getManualInstallException("application");
            }
            int componentCount = getStartsWith(packageArchiveInfo.activities, this.text3, originalPrefix) + getStartsWith(packageArchiveInfo.receivers, this.text3, originalPrefix) + getStartsWith(packageArchiveInfo.services, this.text3, originalPrefix) + getStartsWith(packageArchiveInfo.providers, this.text3, originalPrefix);
            InstrumentationInfo[] instrumentationInfoArr = packageArchiveInfo.instrumentation;
            if (instrumentationInfoArr != null) {
                /* b1.smali: the "instrumentation" error is only raised on the
                 * failing branches (cond_0/cond_1/cond_2).  A matching
                 * <instrumentation> element continues with cond_3, so the
                 * throw has to stay inside the else branch - jadx moved it
                 * out of the if and made every manifest fail the check. */
                if (instrumentationInfoArr.length == 1 && this.text3.equals(instrumentationInfoArr[0].targetPackage) && this.text3.equals(packageArchiveInfo.instrumentation[0].packageName) && (this.text3 + ".Instrumentation").equals(packageArchiveInfo.instrumentation[0].name)) {
                    int i = 0;
                    while (i < instrumentationInfoArr.length) {
                        InstrumentationInfo instrumentationInfo = instrumentationInfoArr[i];
                        if (!this.text3.equals(instrumentationInfo.packageName)) {
                            throw getManualInstallException("instrumentation");
                        }
                        if (!this.text3.equals(instrumentationInfo.targetPackage)) {
                            throw getManualInstallException("instrumentation");
                        }
                        componentCount++;
                        i++;
                    }
                } else {
                    throw getManualInstallException("instrumentation");
                }
            }
            if (componentCount == 0) {
                throw getManualInstallException("component");
            }
            ProviderInfo[] providerInfoArr = packageArchiveInfo.providers;
            if (providerInfoArr == null || providerInfoArr.length != 1) {
                throw getManualInstallException("provider");
            }
            ProviderInfo providerInfo = providerInfoArr[0];
            if (!(this.text3 + ".FileProvider").equals(providerInfo.name)) {
                throw getManualInstallException("provider");
            }
            if (!this.text3.equals(providerInfo.authority)) {
                throw getManualInstallException("provider");
            }
            runDelete3();
            WriteHelper.getD("verify: generated APK identity ok");
            return getDigest7(apkFile);
        } catch (Throwable e) {
            throw getManualInstallException2("label", e);
        }
    }

    private void runIcGg48() {
        byte[] manifestXml = nestedArray[1];
        if (manifestXml == null) {
            throw new ManualInstallException("memCache is null 4: 1 " + BOOLEAN_ARRAY[1]);
        }
        try {
            byte[] manifest = IntHelper_2.getArraycopy2(IntHelper_2.getInt(IntHelper_2.getInt(IntHelper_2.getInt(manifestXml, MainActivityHelper.TEXT, this.text3, "package"), MainActivityHelper.TEXT2, this.text4, "label"), getI0(), this.text5, "versionName"), getArray4(getArray4(null, 4, getH0()), 0, 268435464), getArray4(getArray4(null, 4, this.intValue), 0, 268435464), "versionCode");
            if (byteValue != 0) {
                manifest = IntHelper_2.getArraycopy2(IntHelper_2.getArraycopy2(IntHelper_2.getArraycopy2(manifest, getArray4(null, 0, R.drawable.ic_gg_48dp), getArray4(null, 0, byteValue == 1 ? R.mipmap.ic_32_48dp : R.mipmap.ic_64_48dp), "icon_gg"), getArray4(null, 0, R.mipmap.ic_hw_48dp), getArray4(null, 0, byteValue == 1 ? R.mipmap.ic_h2_48dp : R.mipmap.ic_h4_48dp), "icon_hw"), getArray4(null, 0, R.mipmap.ic_sw_48dp), getArray4(null, 0, byteValue == 1 ? R.mipmap.ic_s2_48dp : R.mipmap.ic_s4_48dp), "icon_sw");
            }
            String[] componentNames = {"Application", "Receiver", "MainActivity", "ActivityMain", "FileProvider", "AnalyticsService"};
            for (int i = 0; i < 6; i++) {
                manifest = IntHelper_2.getInt(manifest, MainActivityHelper.APP_CLASS_PACKAGE + "." + componentNames[i], this.text3 + "." + componentNames[i], "component:" + componentNames[i]);
            }
            nestedArray[1] = IntHelper_2.getInt(manifest, MainActivityHelper.APP_CLASS_PACKAGE + ".Instrumentation", this.text3 + ".Instrumentation", "component:Instrumentation");
        } catch (IOException e) {
            throw new ManualInstallException("manifest rewrite failed: " + e.getMessage(), e);
        }
    }

    static ManualInstallType2 getManualInstallType(int rootState, boolean z2, boolean z3) {
        if (rootState != -1) {
            return ManualInstallType2.ROOT;
        }
        int choice = ManualInstallOrdinal.INT_ARRAY[getManualInstallType3(z3, z2).ordinal()];
        if (choice != 1) {
            return choice != 2 ? ManualInstallType2.REFUSED : ManualInstallType2.OPEN_SETTINGS;
        }
        return ManualInstallType2.MANUAL;
    }

    private static void handleInstance(File apkFile, String expectedCertDigest) throws IOException {
        ZipFile zipFile = new ZipFile(apkFile);
        try {
            byte[] certRsa = getEntry(zipFile, "META-INF/CERT.RSA");
            byte[] certSf = getEntry(zipFile, "META-INF/CERT.SF");
            byte[] manifestMf = getEntry(zipFile, "META-INF/MANIFEST.MF");
            zipFile.close();
            if (certRsa == null || certSf == null || manifestMf == null) {
                throw getManualInstallException("signature");
            }
            if (getArray5(certRsa) != certRsa.length) {
                throw getManualInstallException("signature");
            }
            try {
                Collection<? extends Certificate> certificates = CertificateFactory.getInstance("X.509").generateCertificates(new ByteArrayInputStream(certRsa));
                if (certificates.size() != 1) {
                    throw getManualInstallException("signature");
                }
                Certificate certificate = certificates.iterator().next();
                if (!expectedCertDigest.equals(GgNoopHelper4_2.getToCharArray(MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded())))) {
                    throw getManualInstallException("signature");
                }
                byte[] signatureBytes = getArray3(certRsa);
                if (signatureBytes == null) {
                    throw getManualInstallException("signature");
                }
                try {
                    java.security.Signature signature = java.security.Signature.getInstance("SHA256withRSA");
                    signature.initVerify(certificate.getPublicKey());
                    signature.update(certSf);
                    if (!signature.verify(signatureBytes)) {
                        throw getManualInstallException("signature");
                    }
                    String manifestDigest = getSubstring(certSf);
                    if (manifestDigest == null) {
                        throw getManualInstallException("signature");
                    }
                    if (!manifestDigest.equals(GgNoopHelper4_2.getH(MessageDigest.getInstance("SHA-256").digest(manifestMf)))) {
                        throw getManualInstallException("signature");
                    }
                } catch (GeneralSecurityException e) {
                    throw getManualInstallException2("signature", e);
                }
            } catch (CertificateException e) {
                throw getManualInstallException2("signature", e);
            }
        } catch (Throwable e) {
            zipFile.close();try {

            throw e;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
        }
    }

    private void handleCopyOf(ManualInstallGgNoop resourcesFile) {
        short headerSize = 8;
        byte[] header = new byte[8];
        ByteBuffer headerBuffer = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN);
        long fileSize = resourcesFile.getCapacity();
        resourcesFile.handlePosition(0L);
        int packageCount = 0;
        long packageChunkPos = -1;
        short packageHeaderSize = 0;
        while (resourcesFile.getFilePointer() < fileSize) {
            if (resourcesFile.getArray(header) != headerSize) {
                throw new ManualInstallException("fixResources: truncated resource-table chunk header at " + resourcesFile.getFilePointer());
            }
            ManualInstallShort chunk = new ManualInstallShort(headerBuffer);
            short chunkHeaderSize = chunk.shortValue2;
            if (chunkHeaderSize >= headerSize && chunk.intValue >= chunkHeaderSize) {
                long chunkDataPos = resourcesFile.getFilePointer();
                int chunkSize = chunk.intValue;
                byte[] savedHeader = header;
                ByteBuffer savedHeaderBuffer = headerBuffer;
                if (chunkDataPos + ((long) (chunkSize - 8)) <= fileSize) {
                    short chunkType = chunk.shortValue;
                    if (chunkType == 512) {
                        packageCount++;
                        if (packageCount > 1) {
                            throw new ManualInstallException("fixResources: expected exactly one RES_TABLE_PACKAGE_TYPE chunk, found " + packageCount);
                        }
                        long chunkStart = resourcesFile.getFilePointer() - 8;
                        short chunkHeaderSize2 = chunk.shortValue2;
                        resourcesFile.handlePosition2(chunk.intValue - 8);
                        packageChunkPos = chunkStart;
                        packageHeaderSize = chunkHeaderSize2;
                    } else {
                        resourcesFile.handlePosition2(chunkType == 2 ? chunk.shortValue2 - 8 : chunkSize - 8);
                    }
                    header = savedHeader;
                    headerBuffer = savedHeaderBuffer;
                    headerSize = 8;
                    /* the original dex continues with the next chunk here
                       (b1.smali: :goto_2) - the throw below is only the
                       error path of an invalid chunk */
                    continue;
                }
            }
            throw new ManualInstallException("fixResources: invalid resource-table chunk at " + (resourcesFile.getFilePointer() - 8));
        }
        if (packageCount != 1 || packageChunkPos < 0) {
            throw new ManualInstallException("fixResources: expected exactly one RES_TABLE_PACKAGE_TYPE chunk, found " + packageCount);
        }
        if (packageHeaderSize < 268) {
            throw new ManualInstallException("fixResources: package chunk header too small for the name field");
        }
        long namePos = packageChunkPos + 12;
        if (this.text3.length() >= 30) {
            throw new ManualInstallException("fixResources: generated package name does not fit the 30-unit field");
        }
        byte[] nameField = Arrays.copyOf(this.text3.getBytes(TextHelper.getCharset(true)), 60);
        resourcesFile.handlePosition(namePos);
        resourcesFile.handleRethrow(nameField);
        int nameLength = this.text3.length() * 2;
        byte[] readBack = new byte[nameLength];
        resourcesFile.handlePosition(namePos);
        if (resourcesFile.getArray(readBack) != nameLength || !this.text3.equals(new String(readBack, TextHelper.getCharset(true)))) {
            throw new ManualInstallException("fixResources: package name read-back mismatch");
        }
    }

    static boolean isN0(int installMode) {
        return installMode == 1 || installMode == 2;
    }

    private void runFile2() throws IOException {
        String expected = manualInstallReadStringParcel.text7 + ' ' + manualInstallReadStringParcel.text6;
        File bindingFile = getDirectory("repack-binding.txt");
        String stored = null;
        if (bindingFile.isFile() && bindingFile.length() > 0 && bindingFile.length() <= 256) {
            int fileLength = (int) bindingFile.length();
            byte[] bytes = new byte[fileLength];
            FileInputStream fileInputStream = new FileInputStream(bindingFile);
            int offset = 0;
            while (offset < fileLength) {
                try {
                    int read = fileInputStream.read(bytes, offset, fileLength - offset);
                    if (read < 0) {
                        break;
                    } else {
                        offset += read;
                    }
                } catch (Throwable e) {
                    fileInputStream.close();
                    throw e;
                }
            }
            stored = offset == fileLength ? new String(bytes, "US-ASCII").trim() : null;
            fileInputStream.close();
        }
        if (!expected.equals(stored)) {
            throw getManualInstallException("binding-mismatch");
        }
    }

    private void runKey() {
        Map secondaryDexes = this.map3;
        if (secondaryDexes == null || secondaryDexes.isEmpty()) {
            return;
        }
        for (Map.Entry dexEntry : (Collection<Map.Entry>) secondaryDexes.entrySet()) {
            ManualInstallGgNoop dexFile = new ManualInstallGgNoop(this, (byte[]) dexEntry.getValue(), (String) dexEntry.getKey(), null);
            try {
                if (isInt(dexFile, false)) {
                    getSet().add((String) dexEntry.getKey());
                }
                dexFile.runA();
                WriteHelper.getD("fixSecondaryDex: " + ((String) dexEntry.getKey()));
            } catch (Throwable e) {
                dexFile.runA();
                throw e;
            }
        }
    }

    private static int getO0() {
        return GgNoopHelper.getDiag(null);
    }

    private static void handleRemoveCallbacks(Intent intent) {
        ManualInstallReadStringParcel state = getManualInstallRead();
        state.intValue3 |= 4;
        Handler handler = LooperHelper.getHandler4();
        ManualInstallTask5_2 timeoutTask = new ManualInstallTask5_2();
        handler.postDelayed(timeoutTask, 300000L);
        try {
            try {
                MainActivity.instance.startActivityForResult(intent, 4);
                while ((state.intValue3 & 4) == 4) {
                    Thread.sleep(500L);
                }
            } catch (InterruptedException e) {
                WriteHelper.getL("Interrupted preflight wait", e);
            }
            handler.removeCallbacks(timeoutTask);
        } catch (Throwable e) {
            handler.removeCallbacks(timeoutTask);
            throw e;
        }
    }

    private Set getSet() {
        Set set = this.set2;
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.set2 = hashSet;
        return hashSet;
    }

    private static ManualInstallType2 getPreflightAllowInstalls() {
        ManualInstallReadStringParcel state = getManualInstallRead();
        handleDiag("preflight-manual-start");
        handleR1(DHelper.getF(R.string.preflight_allow_installs));
        state.flag5 = true;
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + Tools.getC0()));
        ManualInstallReadStringParcel.flag = true;
        ManualInstallReadStringParcel.flag2 = false;
        try {
            try {
                handleRemoveCallbacks(intent);
                boolean granted = ManualInstallReadStringParcel.flag2;
                state.flag5 = false;
                ManualInstallReadStringParcel.flag = false;
                ManualInstallReadStringParcel.flag2 = false;
                if (!granted || !isCheckOpNo()) {
                    return ManualInstallType2.REFUSED;
                }
                handleDiag("preflight-manual-granted");
                return ManualInstallType2.MANUAL;
            } catch (RuntimeException e) {
                handleQ1(4);
                state.flag5 = false;
                WriteHelper.getL("Fail preflight settings", e);
                ManualInstallType2 refused = ManualInstallType2.REFUSED;
                ManualInstallReadStringParcel.flag = false;
                ManualInstallReadStringParcel.flag2 = false;
                return refused;
            }
        } catch (Throwable e) {
            ManualInstallReadStringParcel.flag = false;
            ManualInstallReadStringParcel.flag2 = false;
            throw e;
        }
    }

    private void handleRemoveCallbacks2(Intent intent, int requestCode) {
        manualInstallReadStringParcel.intValue3 |= requestCode;
        Handler handler = LooperHelper.getHandler4();
        ManualInstallTask_2 timeoutTask = new ManualInstallTask_2(this, requestCode);
        handler.postDelayed(timeoutTask, 300000L);
        try {
            try {
                MainActivity.instance.startActivityForResult(intent, requestCode);
                while ((manualInstallReadStringParcel.intValue3 & requestCode) == requestCode) {
                    Thread.sleep(500L);
                    if (requestCode == 1 && Tools.isE1(this.text3)) {
                        manualInstallReadStringParcel.intValue3 &= ~requestCode;
                    }
                }
            } catch (InterruptedException e) {
                WriteHelper.getL("Interrupted wait", e);
            }
            handler.removeCallbacks(timeoutTask);
            LooperHelper.handleRunnable3(new ManualInstallTask2_2(this));
        } catch (Throwable e) {
            handler.removeCallbacks(timeoutTask);
            throw e;
        }
    }

    private static void handleUpdate(MessageDigest messageDigest, byte tag, byte[] data) {
        messageDigest.update(tag);
        int length = data.length;
        messageDigest.update((byte) (length >>> 24));
        messageDigest.update((byte) (length >>> 16));
        messageDigest.update((byte) (length >>> 8));
        messageDigest.update((byte) length);
        messageDigest.update(data, 0, length);
    }

    static boolean isQ0(int installMode) {
        return installMode == 1;
    }

    static void handleQ1(int requestCode) {
        ManualInstallReadStringParcel state = manualInstallReadStringParcel;
        if (state == null) {
            return;
        }
        state.intValue3 = (~requestCode) & state.intValue3;
    }

    private void handleWrite2(Manifest manifest, OutputStream outputStream) throws IOException {
        outputStream.write("Signature-Version: 1.0\r\n".getBytes());
        outputStream.write("Created-By: 1.0 (Android SignApk)\r\n".getBytes());
        this.messageDigest4.reset();
        PrintStream printStream = new PrintStream((OutputStream) new DigestOutputStream(new ManualInstallOutputStream(null), this.messageDigest4), true, "UTF-8");
        manifest.write(printStream);
        printStream.flush();
        outputStream.write(("SHA-256-Digest-Manifest: " + GgNoopHelper4_2.getH(this.messageDigest4.digest()) + "\r\n\r\n").getBytes());
        for (Map.Entry<String, Attributes> entry : manifest.getEntries().entrySet()) {
            String nameLine = "Name: " + entry.getKey() + "\r\n";
            printStream.print(nameLine);
            for (Map.Entry<Object, Object> attribute : entry.getValue().entrySet()) {
                printStream.print(attribute.getKey() + ": " + attribute.getValue() + "\r\n");
            }
            printStream.print("\r\n");
            printStream.flush();
            outputStream.write(nameLine.getBytes());
            outputStream.write(("SHA-256-Digest: " + GgNoopHelper4_2.getH(this.messageDigest4.digest()) + "\r\n\r\n").getBytes());
        }
        outputStream.flush();
    }

    static int getManualInstallType2(ManualInstallType2 installType) {
        int ordinal = ManualInstallOrdinal.INT_ARRAY2[installType.ordinal()];
        int mode = 1;
        if (ordinal != 1) {
            mode = 2;
            if (ordinal != 2) {
                mode = 3;
                if (ordinal != 3) {
                    return 0;
                }
            }
        }
        return mode;
    }

    static void handleDiag(String stage) {
        String error;
        if (stage != null) {
            int i = 0;
            while (true) {
                String[] strArr = STRING_ARRAY2;
                if (i >= strArr.length) {
                    error = "Failed write install stage: unknown code";
                    break;
                } else {
                    if (strArr[i].equals(stage)) {
                        try {
                            handleT1("self-install.stage", stage);
                            GgNoopHelper.diag("stage: " + stage);
                            return;
                        } catch (Throwable e) {
                            WriteHelper.getS("Failed write install stage", e);
                            return;
                        }
                    }
                    i++;
                }
            }
        } else {
            error = "Failed write install stage: null code";
        }
        WriteHelper.getP(error);
    }

    private byte[] getArray() {
        byte[] buffer = this.byteArray2;
        if (buffer != null) {
            return buffer;
        }
        byte[] newBuffer = new byte[65536];
        this.byteArray2 = newBuffer;
        return newBuffer;
    }

    private static void runS0() {
        LooperHelper.handleRunnable3(new ManualInstallFailedInstallTask_2());
    }

    static void runS1() {
        try {
            if (Tools.isE1(MainActivityHelper.TEXT)) {
                return;
            }
            handleDiag("installer-removed");
            handleF("installer-removed");
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private File getAbsolutePath2(boolean includeInternal) {
        ArrayList<File> candidates = new ArrayList();
        if (includeInternal) {
            candidates.add(Tools.getFile2());
            candidates.add(Tools.getFile());
        }
        try {
            candidates.add(MainActivity.themedContext.getExternalCacheDir());
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            for (File cacheDir : MainActivity.themedContext.getExternalCacheDirs()) {
                candidates.add(cacheDir);
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            candidates.add(MainActivity.themedContext.getExternalFilesDir(null));
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            for (File filesDir : MainActivity.themedContext.getExternalFilesDirs(null)) {
                candidates.add(filesDir);
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            candidates.add(Environment.getExternalStorageDirectory());
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            candidates.add(new File("/sdcard/Android/data/" + Tools.getC0() + "/files"));
            candidates.add(new File("/mnt/sdcard/Android/data/" + Tools.getC0() + "/files"));
            candidates.add(new File("/sdcard/Android/data/" + Tools.getC0() + "/cache"));
            candidates.add(new File("/mnt/sdcard/Android/data/" + Tools.getC0() + "/cache"));
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        candidates.add(new File("/sdcard"));
        candidates.add(new File("/mnt/sdcard"));
        candidates.add(new File("/data/local/tmp"));
        candidates.add(Tools.getFile());
        candidates.add(Tools.getFile2());
        StringBuilder sb = new StringBuilder();
        sb.append("Failed getDir: ");
        for (File candidate : candidates) {
            String failure = getDelete(candidate);
            if (failure == null) {
                return candidate;
            }
            if (candidate != null) {
                sb.append(candidate.getAbsolutePath());
                sb.append(": ");
                sb.append(failure);
                sb.append("; ");
            }
        }
        throw new RuntimeException(sb.toString());
    }

    private static void handleT0(String message, int requestCode, int resultCode, Intent[] intents) {
        LooperHelper.handleRunnable3(new ManualInstallNoTask_2(requestCode, intents, resultCode, message));
    }

    private static void handleT1(String fileName, String content) throws IOException {
        handleBytes(fileName, content, false);
    }

    private String getDigest2(InputStream inputStream) throws IOException {
        this.messageDigest4.reset();
        DigestInputStream digestInputStream = new DigestInputStream(inputStream, this.messageDigest4);
        try {
            do {
            } while (digestInputStream.read(getArray()) != -1);
            digestInputStream.close();
            return GgNoopHelper4_2.getH(this.messageDigest4.digest());
        } catch (Throwable e) {
            digestInputStream.close();
            throw e;
        }
    }

    private String getDigest3(ZipEntry zipEntry, ZipOutputStream zipOutputStream, int entryIndex) throws IOException {
        zipOutputStream.putNextEntry(zipEntry);
        this.messageDigest2.reset();
        DigestInputStream digestInputStream = new DigestInputStream(getInputStream(entryIndex), this.messageDigest2);
        long total = 0;
        try {
            byte[] buffer = getArray();
            while (true) {
                int len = digestInputStream.read(buffer);
                if (len == -1) {
                    digestInputStream.close();
                    String digest = Base64.encodeToString(this.messageDigest2.digest(), 2);
                    WriteHelper.getD("put " + zipEntry.getName() + ": " + digest + "; " + total);
                    zipOutputStream.flush();
                    zipOutputStream.closeEntry();
                    return digest;
                }
                if (len != 0) {
                    zipOutputStream.write(buffer, 0, len);
                    total += (long) len;
                }
            }
        } catch (Throwable e) {
            digestInputStream.close();
            WriteHelper.getD("put " + zipEntry.getName() + ": " + Base64.encodeToString(this.messageDigest2.digest(), 2) + "; " + total);
            throw e;
        }
    }

    private static void handleBytes(String fileName, String content, boolean append) throws IOException {
        File file = getDirectory(fileName);
        FileOutputStream fileOutputStream = new FileOutputStream(file, append);
        Tools.handleChmod(file, 384);
        try {
            fileOutputStream.write(content.getBytes("US-ASCII"));
            fileOutputStream.close();
        } catch (Throwable e) {
            fileOutputStream.close();
            throw e;
        }
    }

    private File getExists(int entryIndex) {
        File file = new File(this.file4, STRING_ARRAY4[entryIndex].replace('/', '@'));
        if (file.exists()) {
            Tools.handleChmod(file, 384);
        }
        return file;
    }

    private void handleMethod3(ZipEntry zipEntry, InputStream inputStream, ZipOutputStream zipOutputStream) throws IOException {
        String libName;
        if (zipEntry.getMethod() != 0) {
            zipEntry.setCompressedSize(-1L);
        }
        if (byteValue != 0) {
            String name = zipEntry.getName();
            if ("res/raw/ydw3a".equals(name)) {
                libName = byteValue == 1 ? "lib/armeabi/libAndroid.so" : "lib/arm64-v8a/libAndroid.so";
            } else {
                libName = null;
            }
            if ("res/raw/ydw3x".equals(name)) {
                libName = byteValue == 1 ? "lib/x86/libAndroid.so" : "lib/x86_64/libAndroid.so";
            }
            if (libName != null) {
                ZipEntry libEntry = new ZipEntry(libName);
                libEntry.setTime(zipEntry.getTime());
                libEntry.setMethod(zipEntry.getMethod());
                libEntry.setCrc(zipEntry.getCrc());
                libEntry.setSize(zipEntry.getSize());
                libEntry.setCompressedSize(zipEntry.getMethod() == 0 ? zipEntry.getSize() : -1L);
                libEntry.setExtra(zipEntry.getExtra());
                libEntry.setComment(zipEntry.getComment());
                libEntry.setMethod(0);
                zipEntry = libEntry;
            }
        }
        zipOutputStream.putNextEntry(zipEntry);
        byte[] buffer = getArray();
        while (true) {
            int len = inputStream.read(buffer);
            if (len == -1) {
                zipOutputStream.flush();
                zipOutputStream.closeEntry();
                return;
            }
            zipOutputStream.write(buffer, 0, len);
        }
    }

    private void runV1() throws IOException {
        handleT1("repack-binding.txt", manualInstallReadStringParcel.text7 + ' ' + manualInstallReadStringParcel.text6);
    }

    private static File getMkdirs(String name) {
        File parent = Tools.getMkdirs2();
        parent.mkdirs();
        return new File(parent, name.replace('/', '@'));
    }

    private static String getCharAt2(String value) {
        StringBuilder sb = new StringBuilder(value.length() + 2);
        sb.append('\'');
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '\'') {
                sb.append("'\\''");
            } else {
                sb.append(ch);
            }
        }
        sb.append('\'');
        return sb.toString();
    }

    private static void handleW1(String reason) {
        try {
            handleT1("verify-generated-apk.fail", reason);
        } catch (Throwable e) {
            WriteHelper.getS("Failed write verify marker", e);
        }
    }

    public static String getCurrentTimeMillis() {
        String hash;
        if (text6 == null) {
            synchronized (OBJECT2) {
                try {
                    if (text6 == null) {
                        long startTime = -System.currentTimeMillis();
                        StringBuilder sb = new StringBuilder();
                        try {
                            ZipFile zipFile = new ZipFile(getFile());
                            try {
                                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                long size = 0;
                                long crc = 0;
                                int fileCount = 0;
                                ZipEntry zipEntry = null;
                                ZipEntry zipEntry2 = null;
                                ZipEntry zipEntry3 = null;
                                while (enumerationEntries.hasMoreElements()) {
                                    ZipEntry nextEntry = enumerationEntries.nextElement();
                                    Enumeration<? extends ZipEntry> enumeration = enumerationEntries;
                                    boolean isMetaInf = nextEntry.getName().contains("META-INF");
                                    int entryIndex = getName2(nextEntry);
                                    handleSize(sb, zipEntry);
                                    if (zipEntry2 != null) {
                                        size += zipEntry2.getSize();
                                        fileCount++;
                                    }
                                    if (zipEntry3 != null) {
                                        crc += zipEntry3.getCrc();
                                    }
                                    if (entryIndex == 1 || entryIndex == 0 || entryIndex == 2) {
                                        sb.append(entryIndex);
                                        sb.append('-');
                                        MessageDigest messageDigest = MessageDigest.getInstance("S@H@A@-@3@8@4".replace("@", ""));
                                        long hashStart = -System.currentTimeMillis();
                                        InputStream inputStream = zipFile.getInputStream(nextEntry);
                                        if (entryIndex == 2) {
                                            hash = getUpdate(inputStream, messageDigest);
                                        } else {
                                            hash = entryIndex == 0 ? getInt2(inputStream, messageDigest, Tools.getC0(), (int) nextEntry.getSize()) : getIcGg48(inputStream, messageDigest);
                                        }
                                        WriteHelper.getD("HH: " + entryIndex + " = " + (hashStart + System.currentTimeMillis()));
                                        sb.append(nextEntry.getMethod());
                                        sb.append('-');
                                        sb.append(nextEntry.getTime());
                                        sb.append('-');
                                        sb.append(hash);
                                        zipEntry = nextEntry;
                                        zipEntry3 = null;
                                    } else {
                                        zipEntry3 = !isMetaInf ? nextEntry : null;
                                        crc = crc;
                                        zipEntry = null;
                                    }
                                    zipEntry2 = !isMetaInf ? nextEntry : null;
                                    enumerationEntries = enumeration;
                                    size = size;
                                    crc = crc;
                                }
                                handleSize(sb, zipEntry);
                                if (zipEntry2 != null) {
                                    size += zipEntry2.getSize();
                                    fileCount++;
                                }
                                if (zipEntry3 != null) {
                                    crc += zipEntry3.getCrc();
                                }
                                sb.append(size);
                                sb.append(' ');
                                sb.append(fileCount);
                                sb.append(' ');
                                sb.append(Long.toHexString(crc));
                                zipFile.close();
                            } catch (Throwable e) {
                                zipFile.close();
                                throw e;
                            }
                        } catch (Throwable e) {
                            WriteHelper.getL("Failed get hashes", e);
                            sb.append("e:");
                            sb.append(e);
                        }
                        text6 = sb.toString();
                        WriteHelper.getD("HH: " + (startTime + System.currentTimeMillis()));
                    }
                } catch (Throwable e) {
                    throw e;
                }
            }
        }
        return text6;
    }

    private static long getX0(int high, int low) {
        return (((long) low) & 4294967295L) | (((long) high) << 32);
    }

    private static int getName2(ZipEntry zipEntry) {
        String name = zipEntry.getName();
        int i = 0;
        while (true) {
            String[] strArr = STRING_ARRAY4;
            if (i >= strArr.length) {
                return -1;
            }
            if (strArr[i].equals(name)) {
                return i;
            }
            i++;
        }
    }

    private static int getRethrow(InputStream inputStream, byte[] buffer) {try {

        return getRead(inputStream, buffer, 0, buffer.length);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private InputStream getInputStream(int entryIndex) {
        if (!BOOLEAN_ARRAY[entryIndex]) {
            WriteHelper.getD("getInputStream: " + entryIndex);
            return new ManualInstallGgNoopInputStream(getRethrow4(entryIndex), null);
        }
        byte[][] cache = nestedArray;
        if (cache != null && cache[entryIndex] != null) {
            return new ByteArrayInputStream(nestedArray[entryIndex]);
        }
        throw new ManualInstallException("memCache is null 1: " + entryIndex + ' ' + nestedArray);
    }

    private static int getRead(InputStream inputStream, byte[] buffer, int offset, int length) throws IOException {
        int total = 0;
        while (total < length) {
            int read = inputStream.read(buffer, offset + total, length - total);
            if (read <= 0) {
                if (total == 0) {
                    return -1;
                }
                return total;
            }
            total += read;
        }
        return total;
    }

    private boolean isDiag() throws Throwable {
        GgNoopHelper.diag("b1.a(): start, progress=" + manualInstallReadStringParcel.intValue + " pkg=" + this.text3);
        runDelete();
        if (Tools.isE1(this.text3)) {
            handleT12(800);
        }
        if (manualInstallReadStringParcel.intValue < 600) {
            handleT12(0);
            handleDiag("repack-start");
            runName();
            handleT12(200);
            runJ();
            handleT12(400);
            runDelete4();
            String signatureDigest = this.text;
            if (signatureDigest == null) {
                throw getManualInstallException("signature-digest");
            }
            handleDiag("verify-start");
            handleAbsolutePath(getAbsolutePath(this.file6, signatureDigest), signatureDigest);
            handleDiag("verify-pass");
            handleT12(600);
            runG();
        }
        if (manualInstallReadStringParcel.intValue < 800) {
            handleT12(600);
            runDelete6();
            StringBuilder sb = new StringBuilder();
            ManualInstallReadStringParcel state = manualInstallReadStringParcel;
            sb.append(state.text5);
            sb.append(getMessage2());
            state.text5 = sb.toString();
            handleT12(800);
        }
        if (!Tools.isE1(this.text3)) {
            throw new ManualInstallException("package not installed: " + this.text3 + '\n' + manualInstallReadStringParcel.text5);
        }
        handleDiag("package-installed");
        if (manualInstallReadStringParcel.intValue < 1000) {
            handleT12(800);
            runInstallerPackageName();
            try {
                runPutExtra();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            handleT12(1000);
        }
        handleDiag("old-uninstall-start");
        try {
            runOk();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        runDelete();
        return true;
    }

    private Intent[] getArray2() {
        return getAddFlags(this.file5);
    }

    private static byte[] getRead2(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        while (true) {
            int len = inputStream.read(buffer);
            if (len == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(buffer, 0, len);
        }
    }

    public static Intent[] getAddFlags(File apkFile) {
        Intent[] intents = new Intent[4];
        boolean isNougat = Build.VERSION.SDK_INT >= 24;
        boolean repeated = flag;
        int pass = 0;
        int count = 0;
        while (pass < 2) {
            boolean useFileUri = (pass == 0) ^ isNougat;
            Uri apkUri = useFileUri ? Uri.fromFile(apkFile) : ApkFileProvider.getUriForFile(Tools.getContext2(), MainActivityHelper.TEXT3, apkFile);
            Intent intent = new Intent("android.intent.action.INSTALL_PACKAGE");
            intent.setDataAndType(apkUri, "application/vnd.android.package-archive");
            intent.addFlags(1);
            intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
            intent.putExtra("android.intent.extra.RETURN_RESULT", true);
            int i3 = count + 1;
            intents[count] = getData(intent, (repeated || useFileUri) ? false : true);
            Intent viewIntent = new Intent("android.intent.action.VIEW");
            viewIntent.setDataAndType(apkUri, "application/vnd.android.package-archive");
            viewIntent.addFlags(1);
            int i4 = i3 + 1;
            intents[i3] = getData(viewIntent, (repeated || useFileUri) ? false : true);
            pass++;
            count = i4;
        }
        flag = true;
        return intents;
    }

    private static byte[] getWrite(InputStream inputStream, int expectedSize) throws IOException {
        if (expectedSize <= 0) {
            return getRead2(inputStream);
        }
        byte[] buffer = new byte[expectedSize];
        int read = getRead(inputStream, buffer, 0, expectedSize);
        if (read == expectedSize) {
            return buffer;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(read < 0 ? 0 : read);
        if (read > 0) {
            byteArrayOutputStream.write(buffer, 0, read);
        }
        byte[] chunk = new byte[8192];
        while (true) {
            int len = inputStream.read(chunk);
            if (len == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(chunk, 0, len);
        }
    }

    private long getRethrow2(int entryIndex) {
        byte[] cached;
        if (!BOOLEAN_ARRAY[entryIndex]) {try {

            return getRethrow4(entryIndex).length();
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        }
        byte[][] cache = nestedArray;
        if (cache != null && (cached = cache[entryIndex]) != null) {
            return cached.length;
        }
        throw new ManualInstallException("memCache is null 2: " + entryIndex + ' ' + nestedArray);
    }

    private byte[] getDigest4(ZipEntry zipEntry, ZipInputStream zipInputStream) throws IOException {
        this.messageDigest2.reset();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DigestOutputStream digestOutputStream = new DigestOutputStream(byteArrayOutputStream, this.messageDigest2);
        this.messageDigest3.reset();
        DigestInputStream digestInputStream = new DigestInputStream(zipInputStream, this.messageDigest3);
        try {
            byte[] buffer = getArray();
            while (true) {
                int len = digestInputStream.read(buffer);
                if (len == -1) {
                    break;
                }
                digestOutputStream.write(buffer, 0, len);
            }
            digestOutputStream.flush();
            digestOutputStream.close();
            String extractedDigest = Base64.encodeToString(this.messageDigest2.digest(), 2);
            String sourceDigest = Base64.encodeToString(this.messageDigest3.digest(), 2);
            WriteHelper.getD("extract " + zipEntry.getName() + ": " + sourceDigest + " -> " + extractedDigest);
            if (extractedDigest.equals(sourceDigest)) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new ManualInstallException("check hash for " + zipEntry.getName() + ": " + sourceDigest + " -> " + extractedDigest);
        } catch (Throwable e) {
            digestOutputStream.close();
            throw e;
        }
    }

    private Manifest getDigest5(ZipEntry zipEntry) throws IOException {
        try {
            this.messageDigest2.reset();
            DigestInputStream digestInputStream = new DigestInputStream(getInputStream(3), this.messageDigest2);
            try {
                Manifest manifest = new Manifest(digestInputStream);
                digestInputStream.close();
                WriteHelper.getD("Manifest: " + Base64.encodeToString(this.messageDigest2.digest(), 2) + " -> " + this.manualInstallHelper4Array[3]);
                return manifest;
            } catch (Throwable e) {
                digestInputStream.close();
                throw e;
            }
        } catch (IOException e) {
            throw new IOException("Failed get manifest: " + Base64.encodeToString(this.messageDigest2.digest(), 2) + " -> " + this.manualInstallHelper4Array[3], e);
        }
    }

    private static String getD12() {
        return null;
    }

    private String getE0() {
        String packageName;
        do {
            packageName = getNextInt2(0);
        } while (Tools.isE1(packageName));
        return packageName;
    }

    private static byte[] getEntry(ZipFile zipFile, String name) throws IOException {
        ZipEntry entry = zipFile.getEntry(name);
        if (entry == null) {
            return null;
        }
        InputStream inputStream = zipFile.getInputStream(entry);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.max(0L, Math.min(entry.getSize(), 65536L)));
            byte[] buffer = new byte[65536];
            while (true) {
                int len = inputStream.read(buffer);
                if (len == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(buffer, 0, len);
            }
        } catch (Throwable e) {
            inputStream.close();
            throw e;
        }
    }

    static void handleF(String stage) {
        String error;
        if (stage != null) {
            int i = 0;
            while (true) {
                String[] strArr = STRING_ARRAY3;
                if (i >= strArr.length) {
                    error = "Failed append readiness trace: unknown code";
                    break;
                }
                if (strArr[i].equals(stage)) {
                    try {
                        handleBytes("self-install.readiness", stage + "\n", true);
                        return;
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed append readiness trace", e);
                        return;
                    }
                }
                i++;
            }
        } else {
            error = "Failed append readiness trace: null code";
        }
        WriteHelper.getP(error);
    }

    private static String getNextInt2(int kind) {
        char[] alphabet = kind == 2 ? new char[]{'.', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'} : new char[]{'.', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        StringBuilder sb = new StringBuilder();
        if (kind == 0) {
            sb.append("com.");
        }
        Random random = Tools.RANDOM;
        String versionTemplate = "" + ((1 * 116.6f) - 15.2f);
        int nameLength = (kind == 1 ? MainActivityHelper.TEXT2 : kind == 0 ? MainActivityHelper.APP_CLASS_PACKAGE : versionTemplate).length() - sb.length();
        if (kind != 2) {
            if (kind != 0) {
                nameLength++;
            }
            nameLength = random.nextInt(nameLength - 3) + 3;
        }
        boolean afterSeparator = true;
        for (int pos = 0; pos < nameLength; pos++) {
            if (kind == 2 && versionTemplate.charAt(pos) == '.') {
                sb.append('.');
            } else {
                int minIndex = (kind == 2 || afterSeparator) ? 1 : 0;
                int alphabetSize = alphabet.length;
                if (pos == 0 && kind != 1) {
                    minIndex = 2;
                }
                if (pos == nameLength - 1 && minIndex == 0) {
                    minIndex = 1;
                }
                // The generated package replaces the manifest-component package inside the sorted dex string pool.
                // Keep it before "org.vekendian.nexus" ('b'..'f') so the pool stays sorted.
                int charIndex = (kind == 0 && pos == 0) ? 2 + random.nextInt(5) : minIndex + random.nextInt(alphabetSize - minIndex);
                char ch = alphabet[charIndex];
                if (kind == 1) {
                    if (charIndex == 0) {
                        ch = ' ';
                    } else if (afterSeparator) {
                        ch = Character.toUpperCase(ch);
                    }
                }
                sb.append(ch);
                afterSeparator = charIndex == 0;
            }
        }
        return sb.toString();
    }

    private static void handlePutValue(Attributes attributes, String value) {
        handleKeySet(attributes);
        attributes.putValue("SHA-256-Digest", value);
    }

    private void runG() {
    }

    private OutputStream getOutputStream(int entryIndex) {
        int capacity;
        boolean inMemory = BOOLEAN_ARRAY[entryIndex];
        ManualInstallWriteOutputStream fileStream = null;
        if (!inMemory) {
            try {
                WriteHelper.getD("getOutputStream: " + entryIndex);
                fileStream = new ManualInstallWriteOutputStream(getRethrow4(entryIndex), null);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            if (fileStream == null) {
                WriteHelper.getD("Use mem cache for " + entryIndex);
                BOOLEAN_ARRAY[entryIndex] = true;
                inMemory = true;
            }
        }
        if (!inMemory) {
            return fileStream;
        }
        if (entryIndex == 1) {
            capacity = 9000;
        } else if (entryIndex == 3 || entryIndex == 4) {
            capacity = 75000;
        } else {
            capacity = entryIndex == 5 ? 2000 : 8192;
        }
        return new ManualInstallCloseOutputStream(this, capacity, entryIndex);
    }

    private static Runnable getRunnable(Runnable runnable) {
        return new ManualInstallTask3(runnable);
    }

    static ManualInstallType getManualInstallType3(boolean z2, boolean z3) {
        if (z2) {
            return z3 ? ManualInstallType.PROCEED : ManualInstallType.FAIL_PENDING;
        }
        return z3 ? ManualInstallType.PROCEED : ManualInstallType.OPEN_SETTINGS;
    }

    private static void handleKeySet(Attributes attributes) {
        String name;
        int length;
        Iterator<Object> it = attributes.keySet().iterator();
        while (it.hasNext()) {
            Object key = it.next();
            if ((key instanceof Attributes.Name) && (length = (name = ((Attributes.Name) key).toString()).length()) > 7 && name.regionMatches(true, length - 7, "-Digest", 0, 7)) {
                it.remove();
            }
        }
    }

    private void runAbsolutePath() {
        File apkFile;
        if (manualInstallReadStringParcel.intValue < 600 || manualInstallReadStringParcel.text == null) {
            File dir = getAbsolutePath2(false);
            dir.mkdirs();
            manualInstallReadStringParcel.text = new File(dir, getNextBytes()).getAbsolutePath();
            manualInstallReadStringParcel.text2 = null;
            manualInstallReadStringParcel.text3 = null;
            manualInstallReadStringParcel.text4 = null;
            manualInstallReadStringParcel.intValue2 = 0;
            manualInstallReadStringParcel.text6 = null;
            manualInstallReadStringParcel.text7 = null;
            apkFile = new File(manualInstallReadStringParcel.text);
        } else {
            apkFile = new File(manualInstallReadStringParcel.text);
        }
        this.file5 = apkFile;
        this.file6 = getEndsWith(apkFile);
    }

    private static File getFile() {
        File cached = (File) weakReference5.get();
        if (cached != null) {
            return cached;
        }
        File apk = new File(Tools.getSplit());
        weakReference5 = new WeakReference(apk);
        return apk;
    }

    public static void handleBooleanExtra(Runnable runnable) {
        Intent intent = MainActivity.instance.getIntent();
        boolean fromInstaller = false;
        if (intent != null) {
            if (intent.getBooleanExtra(MainActivityHelper.TEXT + ".fromInstaller", false)) {
                fromInstaller = true;
            }
        }
        WriteHelper.getD("removeInstaller: " + fromInstaller + " + " + MainActivity.removeInstaller);
        if (!MainActivity.removeInstaller && !fromInstaller) {
            getRunnable(runnable).run();
            return;
        }
        MainActivity.removeInstaller = true;
        WriteHelper.getD(runnable + ": 30");
        SkipHelper.handleNeedUninstall(MainActivityHelper.TEXT, getRunnable(runnable));
        WriteHelper.getD(runnable + ": 40");
    }

    private void handleRemoveNewLines(FileOutputStream fileOutputStream) throws IOException {
        int i;
        String[] skippedPrefixes = Tools.removeNewLinesChars("uhv2udz2Cdvvhwv2").split("@");
        String keptPrefix = Tools.removeNewLinesChars("uhv2udz2|gz");
        ZipFile zipFile = new ZipFile(getFile());
        try {
            AligningZipOutputStream zipOutput = new AligningZipOutputStream(fileOutputStream);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (true) {
                    i = 0;
                    if (!enumerationEntries.hasMoreElements()) {
                        break;
                    }
                    ZipEntry entry = enumerationEntries.nextElement();
                    String name = entry.getName();
                    int length = skippedPrefixes.length;
                    while (true) {
                        if (i >= length) {
                            InputStream inputStream = zipFile.getInputStream(entry);
                            try {
                                handleMethod2(entry, inputStream, zipOutput);
                                inputStream.close();
                                break;
                            } catch (Throwable e) {
                                inputStream.close();
                                throw e;
                            }
                        }
                        if (name.startsWith(skippedPrefixes[i]) && !name.startsWith(keptPrefix)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                zipOutput.close();
                zipFile.close();
                GgNoopHelper3.handleSeek(this.file6);
                GgNoopHelper3.handleSeek2(this.file6);
                while (i < this.manualInstallHelper4Array.length) {
                    WriteHelper.getD("copy " + i + ' ' + this.manualInstallHelper4Array[i]);
                    i++;
                }
            } catch (Throwable e) {
                zipOutput.close();
                throw e;
            }
        } catch (Throwable e) {
            zipFile.close();
            throw e;
        }
    }

    public static ManualInstallReadStringParcel getManualInstallRead() {
        if (manualInstallReadStringParcel == null) {
            ManualInstallReadStringParcel state = new ManualInstallReadStringParcel();
            state.flag3 = isExists();
            manualInstallReadStringParcel = state;
        }
        return manualInstallReadStringParcel;
    }

    private static boolean isEndsWith(String output) {
        return output != null && output.endsWith(Tools.removeNewLinesChars("h{lw#frgh=#3"));
    }

    static void handleCreateNewFile(boolean z2) {
        runDelete();
        try {
            getMkdirs("installer.fail").createNewFile();
        } catch (IOException e) {
            WriteHelper.getL("Failed set install flag", e);
        }
        if (z2) {
            LooperHelper.handleRunnable3(new ManualInstallTask7_2());
        }
    }

    public static Intent[] getFromParts(String packageName) {
        Intent intent = new Intent("android.intent.action.UNINSTALL_PACKAGE");
        intent.setData(Uri.fromParts("package", packageName, null));
        intent.putExtra("android.intent.extra.RETURN_RESULT", true);
        intent.putExtra("android.intent.extra.UNINSTALL_ALL_USERS", true);
        Intent deleteIntent = new Intent("android.intent.action.DELETE");
        deleteIntent.setData(Uri.fromParts("package", packageName, null));
        return new Intent[]{intent, deleteIntent};
    }

    private static String getRemoveNewLines(String apkPath) {
        return Tools.removeNewLinesChars("h{hf#sp#lqvwdoo#0i#") + apkPath;
    }

    private static String getDigest6(Signature signature) {try {

        return GgNoopHelper4_2.getToCharArray(MessageDigest.getInstance("SHA-256").digest(signature.toByteArray()));
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private static ZipInputStream getRethrow3() {try {

        return new ZipInputStream(new BufferedInputStream(new FileInputStream(getFile()), 65536));
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private static String getRemoveNewLines2(String apkPath, String stageDir) {
        String stagedApk = stageDir + Tools.removeNewLinesChars("2edvh1dsn");
        StringBuilder sb = new StringBuilder(256);
        sb.append(Tools.removeNewLinesChars("fs#"));
        sb.append(getCharAt2(apkPath));
        sb.append(Tools.removeNewLinesChars("#"));
        sb.append(getCharAt2(stagedApk));
        sb.append(Tools.removeNewLinesChars("#))#fkprg#3977#"));
        sb.append(getCharAt2(stagedApk));
        sb.append(Tools.removeNewLinesChars("#))#sp#lqvwdoo#0i#"));
        sb.append(getCharAt2(stagedApk));
        sb.append(Tools.removeNewLinesChars(">#uf@'B>#up#0i#"));
        sb.append(getCharAt2(stagedApk));
        sb.append(Tools.removeNewLinesChars(">#upglu#"));
        sb.append(getCharAt2(stageDir));
        sb.append(Tools.removeNewLinesChars(">#h{lw#'uf"));
        return sb.toString();
    }

    private static int getStartsWith(ComponentInfo[] components, String packageName, String forbiddenPrefix) {
        if (components == null) {
            return 0;
        }
        for (int i = 0; i < components.length; i++) {
            if (!packageName.equals(components[i].packageName)) {
                throw getManualInstallException("component");
            }
            String name = components[i].name;
            if (name != null && name.startsWith(packageName + ".") && !name.startsWith(forbiddenPrefix)) {
                continue;
            }
            throw getManualInstallException("component");
        }
        return components.length;
    }

    private static Intent getData(Intent intent, boolean grantUri) {
        if (grantUri) {
            Context context = Tools.getContext2();
            try {
                for (ResolveInfo resolveInfo : Tools.getPackageManager2().queryIntentActivities(intent, 65536)) {
                    try {
                        context.grantUriPermission(resolveInfo.activityInfo.packageName, intent.getData(), 1);
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed grant 0 " + intent + "; " + resolveInfo, e);
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getS("Failed grant 1 " + intent, e);
            }
            try {
                context.grantUriPermission("com.android.packageinstaller", intent.getData(), 1);
            } catch (Throwable e) {
                WriteHelper.getS("Failed grant 2 " + intent, e);
            }
        }
        return intent;
    }

    private static String getRemoveNewLines3(String stageDir) {
        return Tools.removeNewLinesChars("h{hf#up#0ui#") + getCharAt2(stageDir);
    }

    private void handleName(ZipEntry zipEntry, int entryIndex, String expectedDigest, String sourceDigest) throws IOException {
        this.messageDigest2.reset();
        DigestInputStream digestInputStream = new DigestInputStream(getInputStream(entryIndex), this.messageDigest2);
        try {
            do {
            } while (digestInputStream.read(getArray()) != -1);
            digestInputStream.close();
            String actualDigest = Base64.encodeToString(this.messageDigest2.digest(), 2);
            WriteHelper.getD("check hash for " + zipEntry.getName() + " [" + entryIndex + "]: " + actualDigest + " : " + sourceDigest + " -> " + expectedDigest);
            if (expectedDigest.equals(actualDigest)) {
                return;
            }
            throw new ManualInstallException("check hash for " + zipEntry.getName() + " [" + entryIndex + "]: " + actualDigest + " != " + sourceDigest + " -> " + expectedDigest);
        } catch (Throwable e) {
            digestInputStream.close();
            WriteHelper.getD("check hash for " + zipEntry.getName() + " [" + entryIndex + "]: " + Base64.encodeToString(this.messageDigest2.digest(), 2) + " : " + sourceDigest + " -> " + expectedDigest);
            throw e;
        }
    }

    private static int getRead3(InputStream inputStream, MessageDigest messageDigest, byte[] buffer, int count) throws IOException {
        int remaining = count;
        while (remaining > 0) {
            int len = inputStream.read(buffer, 0, remaining > buffer.length ? buffer.length : remaining);
            if (len <= 0) {
                break;
            }
            remaining -= len;
            messageDigest.update(buffer, 0, len);
        }
        return count;
    }

    private static String getRemoveNewLines4(String stageDir) {
        return Tools.removeNewLinesChars("xpdvn#3::>#h{hf#pnglu#") + getCharAt2(stageDir);
    }

    private static void runDelete() {
        try {
            getDirectory("self-install.stage").delete();
        } catch (Throwable e) {
            WriteHelper.getS("Failed clear install stage", e);
        }
        runDelete2();
    }

    public static final String getInt2(InputStream inputStream, MessageDigest messageDigest, String packageName, int size) {
        try {
            byte[] dex = getWrite(inputStream, size);
            if (dex.length < 112) {
                throw new ManualInstallException("hashDex: truncated DEX header");
            }
            if ((dex[0] & 255) == 100 && (dex[1] & 255) == 101 && (dex[2] & 255) == 120 && (dex[3] & 255) == 10) {
                byte b2 = dex[4];
                if ((b2 & 255) >= 48 && (b2 & 255) <= 57) {
                    byte b3 = dex[5];
                    if ((b3 & 255) >= 48 && (b3 & 255) <= 57) {
                        byte b4 = dex[6];
                        if ((b4 & 255) >= 48 && (b4 & 255) <= 57 && (dex[7] & 255) == 0) {
                            if (packageName == null || packageName.length() == 0) {
                                throw new ManualInstallException("hashDex: missing package identity");
                            }
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(dex).order(ByteOrder.LITTLE_ENDIAN);
                            if (byteBufferOrder.getInt(36) != 112) {
                                throw new ManualInstallException("hashDex: invalid DEX header size");
                            }
                            if (byteBufferOrder.getInt(40) != 305419896) {
                                throw new ManualInstallException("hashDex: invalid DEX endian tag");
                            }
                            if (getInt(byteBufferOrder, 32) != dex.length) {
                                throw new ManualInstallException("hashDex: file size out of bounds");
                            }
                            int dexLength = dex.length;
                            long dataSize = getInt(byteBufferOrder, 104);
                            long dataOffset = getInt(byteBufferOrder, 108);
                            if ((dataSize == 0 && dataOffset != 0) || (dataSize != 0 && (dataOffset < 112 || dataSize + dataOffset != dexLength))) {
                                throw new ManualInstallException("hashDex: data section out of bounds");
                            }
                            int dataStart = (int) dataOffset;
                            long stringIdsSize = getInt(byteBufferOrder, 56);
                            long stringIdsOffset = getInt(byteBufferOrder, 60);
                            if (stringIdsSize < 1 || stringIdsSize > 2147483647L || stringIdsOffset < 112 || (4 * stringIdsSize) + stringIdsOffset > dexLength) {
                                throw new ManualInstallException("hashDex: string table out of bounds");
                            }
                            int stringCount = (int) stringIdsSize;
                            int stringIdsStart = (int) stringIdsOffset;
                            long mapOffset = getInt(byteBufferOrder, 52);
                            if (mapOffset > 2147483647L) {
                                throw new ManualInstallException("hashDex: map list out of bounds");
                            }
                            int[] stringDataRange = getShort(byteBufferOrder, (int) mapOffset, dexLength, stringCount, stringIdsStart, dataStart);
                            int stringDataStart = stringDataRange[0];
                            int stringDataEnd = stringDataRange[1];
                            int[] stringOffsets = new int[stringCount];
                            int index = 0;
                            while (index < stringCount) {
                                long stringOffset = getInt(byteBufferOrder, (index * 4) + stringIdsStart);
                                ByteBuffer byteBuffer = byteBufferOrder;
                                if (stringOffset < stringDataStart || stringOffset >= stringDataEnd) {
                                    throw new ManualInstallException("hashDex: string data out of bounds");
                                }
                                int i8 = (int) stringOffset;
                                stringOffsets[index] = i8;
                                getArray6(dex, i8, stringDataEnd);
                                index++;
                                byteBufferOrder = byteBuffer;
                            }
                            int[] sortedOffsets = (int[]) stringOffsets.clone();
                            Arrays.sort(sortedOffsets);
                            if (sortedOffsets[0] != stringDataStart) {
                                throw new ManualInstallException("hashDex: string data section has a gap");
                            }
                            int sortedIndex = 0;
                            while (sortedIndex < sortedOffsets.length) {
                                int itemEnd = getArray6(dex, sortedOffsets[sortedIndex], stringDataEnd);
                                sortedIndex++;
                                if (sortedIndex < sortedOffsets.length && itemEnd != sortedOffsets[sortedIndex]) {
                                    throw new ManualInstallException("hashDex: string data items are not contiguous");
                                }
                                if (sortedIndex == sortedOffsets.length) {
                                    while (itemEnd < stringDataEnd) {
                                        if (dex[itemEnd] != 0) {
                                            throw new ManualInstallException("hashDex: non-zero string data padding");
                                        }
                                        itemEnd++;
                                    }
                                }
                            }
                            long[] skippedRanges = {getX0(8, 32), getX0(stringIdsStart, (stringCount * 4) + stringIdsStart), getX0(stringDataStart, stringDataEnd)};
                            Arrays.sort(skippedRanges);
                            int rangeIndex = 0;
                            int offset = 0;
                            while (rangeIndex < 3) {
                                long range = skippedRanges[rangeIndex];
                                long[] jArr2 = skippedRanges;
                                int rangeStart = (int) (range >> 32);
                                int rangeEnd = (int) range;
                                if (rangeStart > offset) {
                                    messageDigest.update(dex, offset, rangeStart - offset);
                                }
                                if (rangeEnd > offset) {
                                    offset = rangeEnd;
                                }
                                rangeIndex++;
                                skippedRanges = jArr2;
                            }
                            if (offset < dexLength) {
                                messageDigest.update(dex, offset, dexLength - offset);
                            }
                            String packagePath = packageName.replace('.', '/');
                            for (int i8 = 0; i8 < stringCount; i8++) {
                                String decodedString = getY2(dex, stringOffsets[i8], stringDataEnd);
                                int fromIndex = 0;
                                while (true) {
                                    int matchIndex = decodedString.indexOf(packagePath, fromIndex);
                                    handleUpdate(messageDigest, (byte) 0, decodedString.substring(fromIndex, matchIndex < 0 ? decodedString.length() : matchIndex).getBytes(TextHelper.getCharset(false)));
                                    if (matchIndex < 0) {
                                        break;
                                    }
                                    handleUpdate(messageDigest, (byte) 1, BYTE_ARRAY);
                                    fromIndex = packagePath.length() + matchIndex;
                                }
                            }
                            return ToolsHelper15.getArraycopy(messageDigest);
                        }
                    }
                }
            }
            throw new ManualInstallException("hashDex: invalid DEX magic");
        } catch (Throwable e) {
            WriteHelper.getL("hash fail", e);
            return e.toString();
        }
    }

    private void runPutExtra() {
        Intent launchIntentFor = Tools.getLaunchIntentFor(MainActivity.themedContext, this.text3, MainActivity.getLaunchActivityClassName().replace(MainActivityHelper.APP_CLASS_PACKAGE, this.text3));
        if (!SkipHelper.isBoolean()) {
            WriteHelper.getD("removeInstaller: just installer");
            launchIntentFor.putExtra(MainActivityHelper.TEXT + ".fromInstaller", true);
        }
        MainActivity.themedContext.startActivity(launchIntentFor);
    }

    private static void runDelete2() {
        try {
            getDirectory("self-install.readiness").delete();
        } catch (Throwable e) {
            WriteHelper.getS("Failed clear readiness trace", e);
        }
    }

    public static final String getIcGg48(InputStream inputStream, MessageDigest messageDigest) {
        int versionCode;
        String versionName;
        int length = 0;
        String replacedText = null;
        try {
            byte[] header = new byte[16384];
            int readCount = getRethrow(inputStream, header);
            try {
                PackageInfo packageInfo = Tools.getRethrow2(Tools.getC0());
                versionCode = packageInfo.versionCode;
                versionName = packageInfo.versionName;
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                float f2 = 1;
                versionCode = (int) (((18113.3f * f2) - 1958.3f) + 0.5f);
                versionName = "" + ((f2 * 102.5f) - 1.1f);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("\u0000");
            String str3 = MainActivityHelper.TEXT3;
            sb.append((char) str3.length());
            sb.append(str3);
            sb.append((char) 0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\u0000");
            String str4 = MainActivityHelper.TEXT4;
            sb2.append((char) str4.length());
            sb2.append(str4);
            sb2.append((char) 0);
            byte[][] patterns = {sb.toString().getBytes(TextHelper.getCharset(true)), sb2.toString().getBytes(TextHelper.getCharset(true)), ("\u0000" + ((char) versionName.length()) + versionName + (char) 0).getBytes(TextHelper.getCharset(true)), getArray4(null, 0, R.drawable.ic_gg_48dp), getArray4(null, 0, R.mipmap.ic_32_48dp), getArray4(null, 0, R.mipmap.ic_64_48dp), getArray4(null, 0, R.mipmap.ic_hw_48dp), getArray4(null, 0, R.mipmap.ic_h2_48dp), getArray4(null, 0, R.mipmap.ic_h4_48dp), getArray4(null, 0, R.mipmap.ic_sw_48dp), getArray4(null, 0, R.mipmap.ic_s2_48dp), getArray4(null, 0, R.mipmap.ic_s4_48dp), getArray4(getArray4(null, 4, versionCode), 0, 268435464)};
            for (int i2 = 0; i2 < 13; i2++) {
                byte[] pattern = patterns[i2];
                int matchIndex = Tools.getArray(header, pattern);
                if (matchIndex >= 0) {
                    if (i2 == 0) {
                        replacedText = MainActivityHelper.TEXT;
                    } else {
                        if (i2 == 1) {
                            replacedText = MainActivityHelper.TEXT2;
                        } else {
                            length = pattern.length;
                        }
                        System.arraycopy(new byte[length], 0, header, matchIndex, length);
                    }
                    length = (replacedText.length() + 4) * 2;
                    System.arraycopy(new byte[length], 0, header, matchIndex, length);
                }
            }
            int zeroLength = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN).getInt(16) * 4;
            System.arraycopy(new byte[zeroLength], 0, header, 36, zeroLength);
            messageDigest.update(header, 0, readCount);
            return ToolsHelper15.getArraycopy(messageDigest);
        } catch (Throwable e) {
            WriteHelper.getL("hash fail", e);
            return e.toString();
        }
    }

    private Map getMap() {
        Map map = this.map3;
        if (map != null) {
            return map;
        }
        HashMap created = new HashMap();
        this.map3 = created;
        return created;
    }

    private static void runDelete3() {
        try {
            getDirectory("verify-generated-apk.fail").delete();
        } catch (Throwable e) {
            WriteHelper.getS("Failed clear verify marker", e);
        }
    }

    public static final String getUpdate(InputStream inputStream, MessageDigest messageDigest) {
        int remaining;
        try {
            byte[] buffer = new byte[8192];
            ByteBuffer headerBuffer = ByteBuffer.wrap(buffer).order(ByteOrder.LITTLE_ENDIAN);
            while (getRead(inputStream, buffer, 0, 8) != -1) {
                messageDigest.update(buffer, 0, 8);
                ManualInstallShort chunk = new ManualInstallShort(headerBuffer);
                short chunkType = chunk.shortValue;
                if (chunkType == 512) {
                    byte[] packageHeader = new byte[260];
                    getRead(inputStream, packageHeader, 0, 4);
                    messageDigest.update(packageHeader);
                    getRead(inputStream, packageHeader, 4, 256);
                    remaining = chunk.intValue - 268;
                } else {
                    remaining = (chunkType == 2 ? chunk.shortValue2 : chunk.intValue) - 8;
                }
                getRead3(inputStream, messageDigest, buffer, remaining);
            }
            return ToolsHelper15.getArraycopy(messageDigest);
        } catch (Throwable e) {
            WriteHelper.getL("hash fail", e);
            return e.toString();
        }
    }

    private void runInstallerPackageName() {
        try {
            Tools.getPackageManager2().setInstallerPackageName(this.text3, null);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private static void handleSize(StringBuilder sb, ZipEntry zipEntry) {
        if (zipEntry == null) {
            return;
        }
        sb.append('-');
        sb.append(zipEntry.getSize());
        sb.append(' ');
    }

    private static void runIndeterminate() {
        Button button = (Button) weakReference.get();
        if (button != null) {
            button.setOnClickListener(new ManualInstallInstallCancelClickListener_2());
        }
        ProgressBar progressBar = (ProgressBar) weakReference2.get();
        if (progressBar != null) {
            progressBar.setIndeterminate(false);
        }
        RUNNABLE.run();
    }

    private static void handleR1(String message) {
        LooperHelper.handleRunnable3(new ManualInstallTextTask_2(message));
    }

    private static byte[] getArray3(byte[] pkcs7) {
        ManualInstallArraycopy b1_t;
        int[] iArrC;
        int[] iArrC2;
        ManualInstallArraycopy b1_tB;
        int[] iArrC3;
        int[] iArrC4;
        ManualInstallArraycopy b1_tB2;
        int[] iArrC5;
        int[] iArrC6;
        if (pkcs7 != null && (iArrC = (b1_t = new ManualInstallArraycopy(pkcs7)).getArray(48)) != null && b1_t.isA()) {
            ManualInstallArraycopy manualInstallArraycopy = b1_t.getManualInstallArraycopy(iArrC);
            if (manualInstallArraycopy.getArray(6) != null && (iArrC2 = manualInstallArraycopy.getArray(160)) != null && manualInstallArraycopy.isA() && (iArrC3 = (b1_tB = manualInstallArraycopy.getManualInstallArraycopy(iArrC2)).getArray(48)) != null && b1_tB.isA()) {
                ManualInstallArraycopy manualInstallArraycopy2 = b1_tB.getManualInstallArraycopy(iArrC3);
                if (manualInstallArraycopy2.getArray(2) != null && manualInstallArraycopy2.getArray(49) != null && manualInstallArraycopy2.getArray(48) != null && manualInstallArraycopy2.getArray(160) != null && (iArrC4 = manualInstallArraycopy2.getArray(49)) != null && manualInstallArraycopy2.isA() && (iArrC5 = (b1_tB2 = manualInstallArraycopy2.getManualInstallArraycopy(iArrC4)).getArray(48)) != null && b1_tB2.isA()) {
                    ManualInstallArraycopy manualInstallArraycopy3 = b1_tB2.getManualInstallArraycopy(iArrC5);
                    if (manualInstallArraycopy3.getArray(2) != null && manualInstallArraycopy3.getArray(48) != null && manualInstallArraycopy3.getArray(48) != null && manualInstallArraycopy3.getArray(48) != null && (iArrC6 = manualInstallArraycopy3.getArray(4)) != null && manualInstallArraycopy3.isA()) {
                        return manualInstallArraycopy3.getArraycopy(iArrC6);
                    }
                }
            }
        }
        return null;
    }

    private String getMessage2() throws IOException {
/* gg-shared-throwable */ Throwable th = null;
        boolean nextIsFirst;
        String result = null;
        boolean staged;
        runFile();
        String apkPath = this.file5.getAbsolutePath();
        String[] apkPaths = apkPath.contains("/emulated/0") ? new String[]{apkPath.replace("/emulated/0", "/emulated/legacy"), apkPath} : new String[]{apkPath};
        for (String pathname : apkPaths) {
            try {
                Tools.handleChmod(new File(pathname), 493);
            } catch (Throwable e) {
                WriteHelper.getS("Failed allow execute 1: " + pathname, e);
            }
            try {
                Tools.handleChmod2(pathname, "0755");
            } catch (Throwable e) {
                WriteHelper.getS("Failed allow execute 2: " + pathname, e);
            }
        }
        boolean rootInstall = isQ0(manualInstallReadStringParcel.intValue4);
        int length = apkPaths.length;
        String log = "Install:";
        boolean isFirst = true;
        int i = 0;
        while (i < length) {
            String path = apkPaths[i];
            if (!rootInstall) {
                break;
            }
            if (isFirst) {
                handleDiag("root-install-start");
                nextIsFirst = false;
            } else {
                nextIsFirst = isFirst;
            }
            try {
                if (Build.VERSION.SDK_INT < 24) {
                    runFile();
                    result = log + '\n' + GgNoopHelper.getN(getRemoveNewLines(path), 45);
                } else {
                    String stageDir = getRandomUUID();
                    try {
                        String mkdirOutput = GgNoopHelper.getN(getRemoveNewLines4(stageDir), 45);
                        log = log + '\n' + mkdirOutput;
                        staged = isEndsWith(mkdirOutput);
                        if (staged) {
                            try {
                                runFile();
                                log = log + '\n' + GgNoopHelper.getN(getRemoveNewLines2(path, stageDir), 45);
                            } catch (Throwable e) {
                                th = e;
                                if (staged) {
                                    String cleanupOutput = GgNoopHelper.getN(getRemoveNewLines3(stageDir), 45);
                                    if (!isEndsWith(cleanupOutput)) {
                                        WriteHelper.getP("root stage cleanup: " + cleanupOutput);
                                    }
                                }
                                throw th;
                            }
                        }
                        if (staged) {
                            String cleanupOutput = GgNoopHelper.getN(getRemoveNewLines3(stageDir), 45);
                            if (!isEndsWith(cleanupOutput)) {
                                WriteHelper.getP("root stage cleanup: " + cleanupOutput);
                            }
                        }
                        result = log;
                    } catch (Throwable e) {
                        th = e;
                        staged = false;
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getL("run cmd fail", e);
                result = log + '\n' + e.getMessage();
            }
            log = result;
            handleDiag("root-install-return");
            if (Tools.isE1(this.text3)) {
                handleDiag("package-installed");
                break;
            }
            i++;
            isFirst = nextIsFirst;
        }
        if (!Tools.isE1(this.text3)) {
            if (Build.VERSION.SDK_INT >= 26) {
                manualInstallReadStringParcel.flag4 = false;
                handleQ1(4);
                ManualInstallType installType = getManualInstallType3(manualInstallReadStringParcel.flag5 || manualInstallReadStringParcel.intValue4 == 2, isCheckOpNo());
                manualInstallReadStringParcel.flag5 = false;
                if (installType == ManualInstallType.OPEN_SETTINGS) {
                    handleDiag("unknown-source-settings-start");
                    manualInstallReadStringParcel.flag5 = true;
                    Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + Tools.getC0()));
                    ManualInstallReadStringParcel.flag = true;
                    ManualInstallReadStringParcel.flag2 = false;
                    try {
                        try {
                            handleRemoveCallbacks2(intent, 4);
                            boolean granted = ManualInstallReadStringParcel.flag2;
                            manualInstallReadStringParcel.flag5 = false;
                            ManualInstallReadStringParcel.flag = false;
                            ManualInstallReadStringParcel.flag2 = false;
                            if (!granted || !isCheckOpNo()) {
                                handleDiag("unknown-source-settings-failed");
                                throw new ManualInstallException("unknown-source install permission was not granted");
                            }
                        } catch (Throwable e) {
                            ManualInstallReadStringParcel.flag = false;
                            ManualInstallReadStringParcel.flag2 = false;
                            throw e;
                        }
                    } catch (ActivityNotFoundException e) {
                        handleQ1(4);
                        manualInstallReadStringParcel.flag5 = false;
                        handleDiag("unknown-source-settings-failed");
                        throw new ManualInstallException("unknown-source settings are unavailable", e);
                    } catch (RuntimeException e) {
                        handleQ1(4);
                        manualInstallReadStringParcel.flag5 = false;
                        handleDiag("unknown-source-settings-failed");
                        throw e;
                    }
                } else if (installType == ManualInstallType.FAIL_PENDING) {
                    handleDiag("unknown-source-settings-failed");
                    throw new ManualInstallException("unknown-source install permission was not granted");
                }
            }
            handleDiag("manual-install-start");
            int i2 = 1;
            manualInstallReadStringParcel.flag4 = true;
            Intent[] intents = getArray2();
            intValue3 = 0;
            for (Intent installIntent : intents) {
                intValue3 += i2;
                log = log + "\nManual: " + installIntent;
                try {
                    runFile();
                    i2 = 1;
                    try {
                        handleRemoveCallbacks2(installIntent, 1);
                        break;
                    } catch (Throwable e) {
                        th = e;
                        log = log + '\n' + th.getMessage();
                    }
                } catch (Throwable e) {
                    th = e;
                    i2 = 1;
                }
            }
        }
        if (Tools.isE1(this.text3)) {
            handleDiag("package-installed");
            manualInstallReadStringParcel.flag5 = false;
        }
        return log;
    }

    public static void setManualInstallReadStringParcel(ManualInstallReadStringParcel state) {
        manualInstallReadStringParcel = state;
    }

    private void handleAbsolutePath(String apkDigest, String signatureDigest) throws IOException {
        try {
            Os.rename(this.file6.getAbsolutePath(), this.file5.getAbsolutePath());
            if (this.file6.exists() || !this.file5.isFile()) {
                throw new ManualInstallException("commit rename incomplete");
            }
            manualInstallReadStringParcel.text6 = apkDigest;
            manualInstallReadStringParcel.text7 = signatureDigest;
            runV1();
        } catch (ErrnoException e) {
            throw new IOException("commit rename failed: " + e.getMessage(), e);
        }
    }

    static void runContains() {
        GgNoopHelper.diag("t0: install start, progress=" + manualInstallReadStringParcel.intValue);
        nestedArray = new byte[STRING_ARRAY4.length][];
        try {
            ManualInstallHelper installer = new ManualInstallHelper();
            manualInstallHelper = installer;
            installer.isDiag();
            LooperHelper.handleRunnable3(new ManualInstallFinishTask_2());
        } catch (Throwable e) {
            GgNoopHelper.diag("t0: install failed: " + e);
            WriteHelper.getL("Failed install", e);
            String message = e.getMessage();
            if (message != null && (message.contains("ENOSPC") || message.contains("o space left"))) {
                LooperHelper.handleRunnable3(new ManualInstallNoSpaceTask_2(message));
                return;
            }
            if (!(e instanceof ManualInstallException)) {
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
            }
            handleCreateNewFile(false);
            LooperHelper.handleRunnable3(new ManualInstallMoreTask_2(e));
        }
    }

    private static void handleT12(int progress) {
        if (manualInstallReadStringParcel.intValue != progress) {
            intValue2 = 0;
        }
        manualInstallReadStringParcel.intValue = progress;
    }

    private void runDelete4() throws Throwable {
/* gg-shared-throwable */ Throwable th = null;
        FileOutputStream fileOutputStream = null;
        for (int attempt = 0; attempt < 2; attempt++) {
            try {
                if (this.file6.exists()) {
                    this.file6.delete();
                }
                FileOutputStream partStream = new FileOutputStream(this.file6);
                try {
                    Tools.handleChmod(this.file6, 384);
                    fileOutputStream = partStream;
                    break;
                } catch (Throwable e) {
                    th = e;
                    fileOutputStream = partStream;
                    if (attempt == 1) {
                        throw e;
                    }
                    WriteHelper.getThrowable(e);
                    File fallbackApk = new File(this.file4, this.file5.getName());
                    manualInstallReadStringParcel.text = fallbackApk.getAbsolutePath();
                    this.file5 = fallbackApk;
                    this.file6 = getEndsWith(fallbackApk);
                }
            } catch (Throwable e) {
                th = e;
            }
        }
        try {
            handleRemoveNewLines(fileOutputStream);
        } catch (IOException e) {
            handleDelete2(fileOutputStream);
            throw e;
        } catch (Error e) {
            handleDelete2(fileOutputStream);
            throw e;
        } catch (RuntimeException e) {
            handleDelete2(fileOutputStream);
            throw e;
        }
    }

    static boolean isCheckOpNo() {
        try {
            String op = AppOpsManager.permissionToOp("android.permission.REQUEST_INSTALL_PACKAGES");
            return op != null && ((AppOpsManager) Tools.getContext2().getSystemService("appops")).checkOpNoThrow(op, Process.myUid(), Tools.getC0()) == 0;
        } catch (Throwable e) {
            WriteHelper.getG("installPermissionGranted failed", e);
            return false;
        }
    }

    private static void runDelete5() {
        try {
            File versionFile = getMkdirs(Tools.removeNewLinesChars("yhuvlrq1jj"));
            StringBuilder sb = new StringBuilder();
            float f2 = 1;
            sb.append(Integer.toString((int) (((16452.9f * f2) - 297.9f) + 0.5f)));
            sb.append(':');
            sb.append((f2 * 107.3f) - 5.9f);
            byte[] currentVersion = sb.toString().getBytes();
            if (versionFile.exists()) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(versionFile);
                    try {
                        int length = currentVersion.length;
                        byte[] storedVersion = new byte[length];
                        if (fileInputStream.read(storedVersion) != length || !Arrays.equals(storedVersion, currentVersion)) {
                            getMkdirs("installer.fail").delete();
                            File parent = Tools.getMkdirs2();
                            String[] names = parent.list();
                            if (names != null) {
                                for (String name : names) {
                                    if ((name.startsWith("lib") && name.endsWith(".so")) || "gr".equals(name)) {
                                        new File(parent, name).delete();
                                    }
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable e) {
                        fileInputStream.close();
                        throw e;
                    }
                } catch (Throwable e) {
                    WriteHelper.getL("Fail get version", e);
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(versionFile);
            Tools.handleChmod(versionFile, 384);
            try {
                fileOutputStream.write(currentVersion);
                fileOutputStream.close();
            } catch (Throwable e) {
                fileOutputStream.close();
                throw e;
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail set version", e);
        }
    }

    private void runDelete6() {
        for (int entryIndex = 0; entryIndex < this.manualInstallHelper4Array.length; entryIndex++) {
            getExists(entryIndex).delete();
            RandomAccessFile randomAccessFile = this.randomAccessFileArray[entryIndex];
            if (randomAccessFile != null) {
                try {
                    WriteHelper.getD("Close: " + entryIndex);
                    randomAccessFile.close();
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
        }
        this.map3 = null;
        this.set2 = null;
    }

    private static byte[] getArray4(byte[] buffer, int offset, int value) {
        if (buffer == null) {
            buffer = new byte[offset + 4];
        }
        for (int byteIndex = 0; byteIndex < 4; byteIndex++) {
            buffer[offset + byteIndex] = (byte) ((value >> (byteIndex * 8)) & 255);
        }
        return buffer;
    }

    private static String getDigest7(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] buffer = new byte[65536];
            while (true) {
                int len = fileInputStream.read(buffer);
                if (len == -1) {
                    fileInputStream.close();
                    return GgNoopHelper4_2.getToCharArray(messageDigest.digest());
                }
                messageDigest.update(buffer, 0, len);
            }
        } catch (Throwable e) {
            fileInputStream.close();
            throw e;
        }
    }

    private static int getArray5(byte[] der) {
        if (der != null) {
            int headerLength = 2;
            if (der.length >= 2) {
                int lengthByteIndex = 0;
                if (der[0] != 48) {
                    return -1;
                }
                byte lengthByte = der[1];
                int contentLength = lengthByte & 255;
                if ((lengthByte & 128) != 0) {
                    int lengthBytes = lengthByte & 127;
                    if (lengthBytes == 0 || lengthBytes > 4 || 2 + lengthBytes > der.length) {
                        return -1;
                    }
                    int longLength = 0;
                    while (lengthByteIndex < lengthBytes) {
                        longLength = (longLength << 8) | (der[headerLength] & 255);
                        lengthByteIndex++;
                        headerLength++;
                    }
                    contentLength = longLength;
                }
                return headerLength + contentLength;
            }
        }
        return -1;
    }

    private String getDelete(File dir) {
        if (dir == null) {
            WriteHelper.getD("path: " + dir + " - null");
            return "is null";
        }
        dir.mkdirs();
        File probe = new File(dir, "installer.dir.probe");
        try {
            try {
                probe.delete();
                byte[] expected = "We need test read/write to this file".getBytes();
                byte[] actual = new byte[expected.length];
                FileOutputStream fileOutputStream = new FileOutputStream(probe);
                Tools.handleChmod(probe, 384);
                fileOutputStream.write(expected);
                fileOutputStream.close();
                FileInputStream fileInputStream = new FileInputStream(probe);
                int readCount = fileInputStream.read(actual);
                fileInputStream.close();
                if (readCount != expected.length) {
                    String lengthError = "Length mismatch: " + readCount + " != " + expected.length;
                    probe.delete();
                    return lengthError;
                }
                if (Arrays.equals(actual, expected)) {
                    WriteHelper.getD("path: " + dir + " - success");
                    probe.delete();
                    return null;
                }
                String dataError = "Data mismatch: '" + new String(actual) + "' != '" + new String(expected) + '\'';
                probe.delete();
                return dataError;
            } catch (IOException e) {
                WriteHelper.getD("path: " + dir + " - fail: " + e.getMessage());
                String message = e.getMessage();
                probe.delete();
                return message;
            }
        } catch (Throwable e) {
            probe.delete();
            throw e;
        }
    }

    private String getDigest8(String key) {
        byte[] dexBytes = (byte[]) getMap().get(key);
        if (dexBytes != null) {
            this.messageDigest4.reset();
            this.messageDigest4.update(dexBytes);
            return GgNoopHelper4_2.getH(this.messageDigest4.digest());
        }
        throw new ManualInstallException("missing secondary dex bytes: " + key);
    }

    private static Inner3 getManualInstallHelper(byte[] data, int start, int end, int stringIndex) {
        String errorPrefix = "fixDex: string " + stringIndex + " is malformed";
        int lengthBytes = 0;
        int charCount = 0;
        do {
            int available = end - start;
            if (lengthBytes >= available) {
                throw new ManualInstallException(errorPrefix + ": truncated ULEB128 length");
            }
            int lengthByte = data[start + lengthBytes];
            charCount |= (lengthByte & 127) << (lengthBytes * 7);
            lengthBytes++;
            if ((lengthByte & 128) == 0) {
                if (charCount < 0 || charCount + 1 > available - lengthBytes) {
                    throw new ManualInstallException(errorPrefix + ": payload overruns its bound");
                }
                int pos = start + lengthBytes;
                char[] chars = new char[charCount];
                for (int charIndex = 0; charIndex < charCount; charIndex++) {
                    if (pos >= end) {
                        throw new ManualInstallException(errorPrefix + ": truncated MUTF-8 payload");
                    }
                    byte first = data[pos];
                    int firstUnsigned = first & 255;
                    if (firstUnsigned == 0) {
                        throw new ManualInstallException(errorPrefix + ": string shorter than indicated size " + charCount);
                    }
                    if (firstUnsigned < 128) {
                        chars[charIndex] = (char) firstUnsigned;
                        pos++;
                        continue;
                    }
                    if ((first & 224) == 192) {
                        int twoByteEnd = pos + 2;
                        if (twoByteEnd <= end) {
                            byte second = data[pos + 1];
                            if ((second & 192) == 128) {
                                int twoByteChar = (second & 63) | ((first & 31) << 6);
                                if (twoByteChar != 0 && twoByteChar < 128) {
                                    throw new ManualInstallException(errorPrefix + ": overlong MUTF-8");
                                }
                                chars[charIndex] = (char) twoByteChar;
                                pos = twoByteEnd;
                                continue;
                            }
                        }
                        throw new ManualInstallException(errorPrefix + ": bad MUTF-8");
                    }
                    if ((first & 240) != 224) {
                        throw new ManualInstallException(errorPrefix + ": invalid MUTF-8");
                    }
                    int threeByteEnd = pos + 3;
                    if (threeByteEnd <= end) {
                        byte second3 = data[pos + 1];
                        if ((second3 & 192) == 128) {
                            byte third = data[pos + 2];
                            if ((third & 192) == 128) {
                                int threeByteChar = (third & 63) | ((first & 15) << 12) | ((second3 & 63) << 6);
                                if (threeByteChar < 2048) {
                                    throw new ManualInstallException(errorPrefix + ": overlong MUTF-8");
                                }
                                chars[charIndex] = (char) threeByteChar;
                                pos = threeByteEnd;
                                continue;
                            }
                        }
                    }
                    throw new ManualInstallException(errorPrefix + ": bad MUTF-8");
                }
                if (pos < end && data[pos] == 0) {
                    return new Inner3(new String(chars), charCount, (pos - start) + 1);
                }
                throw new ManualInstallException(errorPrefix + ": missing NUL terminator");
            }
        } while (lengthBytes <= 4);
        throw new ManualInstallException(errorPrefix + ": invalid ULEB128 length");
    }

    private static boolean isCharAt(String value) {
        if (value == null || value.length() != 64) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if ((ch < '0' || ch > '9') && (ch < 'a' || ch > 'f')) {
                return false;
            }
        }
        return true;
    }

    private static String getSubstring(byte[] certSf) {try {

        for (String line : new String(certSf, "UTF-8").split("\r\n|\n", -1)) {
            if (line.isEmpty()) {
                return null;
            }
            int colonIndex = line.indexOf(58);
            if (colonIndex > 0 && "SHA-256-Digest-Manifest".equalsIgnoreCase(line.substring(0, colonIndex).trim())) {
                String digest = line.substring(colonIndex + 1).trim();
                if (digest.isEmpty()) {
                    return null;
                }
                return digest;
            }
        };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        return null;
    }

    private static String getY2(byte[] data, int offset, int end) {
        int pos;
        getArray6(data, offset, end);
        int charCount = 0;
        int shift = 0;
        while (true) {
            pos = offset + 1;
            int i6 = data[offset];
            charCount |= (i6 & 127) << (shift * 7);
            if ((i6 & 128) == 0) {
                break;
            }
            shift++;
            offset = pos;
        }
        char[] chars = new char[charCount];
        for (int i6 = 0; i6 < charCount; i6++) {
            byte first = data[pos];
            int firstUnsigned = first & 255;
            if (firstUnsigned < 128) {
                chars[i6] = (char) firstUnsigned;
                pos++;
            } else if ((first & 224) == 192) {
                int twoByteChar = ((first & 31) << 6) | (data[pos + 1] & 63);
                if (twoByteChar != 0 && twoByteChar < 128) {
                    throw new ManualInstallException("hashDex: overlong MUTF-8");
                }
                chars[i6] = (char) twoByteChar;
                pos += 2;
            } else {
                int threeByteChar = ((first & 15) << 12) | ((data[pos + 1] & 63) << 6) | (data[pos + 2] & 63);
                if (threeByteChar < 2048) {
                    throw new ManualInstallException("hashDex: overlong MUTF-8");
                }
                chars[i6] = (char) threeByteChar;
                pos += 3;
            }
        }
        return new String(chars);
    }

    private static boolean isMatcher(String input) {
        return PATTERN.matcher(input).matches();
    }

    private static String getAbsolutePath3() {
        Signature[] signatureArr;
        try {
            PackageInfo packageArchiveInfo = Tools.getPackageManager2().getPackageArchiveInfo(getFile().getAbsolutePath(), 64);
            if (packageArchiveInfo != null && (signatureArr = packageArchiveInfo.signatures) != null && signatureArr.length == 1) {
                return getDigest6(signatureArr[0]);
            }
            return null;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    private static int getArray6(byte[] data, int offset, int end) {
        boolean terminated;
        long charCount = 0;
        int decodedChars = 0;
        int lengthByteIndex = 0;
        while (true) {
            if (lengthByteIndex >= 5) {
                terminated = false;
                break;
            }
            if (offset >= end) {
                throw new ManualInstallException("hashDex: truncated ULEB128 length");
            }
            int next = offset + 1;
            byte lengthByte = data[offset];
            if (lengthByteIndex == 4 && (lengthByte & 240) != 0) {
                throw new ManualInstallException("hashDex: invalid ULEB128 length");
            }
            charCount |= ((long) (lengthByte & 127)) << (lengthByteIndex * 7);
            if ((lengthByte & 128) == 0) {
                offset = next;
                terminated = true;
                break;
            }
            lengthByteIndex++;
            offset = next;
        }
        if (!terminated) {
            throw new ManualInstallException("hashDex: invalid ULEB128 length");
        }
        if (charCount > 2147483647L || 1 + charCount > end - offset) {
            throw new ManualInstallException("hashDex: string length out of range");
        }
        while (decodedChars < ((int) charCount)) {
            if (offset >= end) {
                throw new ManualInstallException("hashDex: truncated MUTF-8 payload");
            }
            int afterFirst = offset + 1;
            byte first = data[offset];
            int firstUnsigned = first & 255;
            if (firstUnsigned == 0) {
                throw new ManualInstallException("hashDex: string shorter than indicated size");
            }
            if (firstUnsigned < 128) {
                decodedChars++;
                offset = afterFirst;
            } else if ((first & 224) == 192) {
                if (afterFirst >= end || (data[afterFirst] & 192) != 128) {
                    throw new ManualInstallException("hashDex: bad MUTF-8");
                }
                decodedChars++;
                offset += 2;
            } else {
                if ((first & 240) != 224) {
                    throw new ManualInstallException("hashDex: invalid MUTF-8");
                }
                int thirdPos = offset + 2;
                if (thirdPos >= end || (data[afterFirst] & 192) != 128 || (data[thirdPos] & 192) != 128) {
                    throw new ManualInstallException("hashDex: bad MUTF-8");
                }
                decodedChars++;
                offset += 3;
            }
        }
        if (offset >= end || data[offset] != 0) {
            throw new ManualInstallException("hashDex: missing NUL terminator");
        }
        return offset + 1;
    }

    private static boolean isCharAt2(String name) {
        int digitsEnd;
        if (name == null || !name.endsWith(".dex")) {
            return false;
        }
        if (!name.regionMatches(0, "classes", 0, 7) || (digitsEnd = name.length() - 4) <= 7) {
            return false;
        }
        long number = 0;
        for (int i = 7; i < digitsEnd; i++) {
            char ch = name.charAt(i);
            if (ch < '0' || ch > '9') {
                return false;
            }
            number = (number * 10) + ((long) (ch - '0'));
            if (number > 2147483647L) {
                break;
            }
        }
        return number >= 2;
    }

    public static void runStart() {
        runIndeterminate();
        new LastRunThread(new ManualInstallTask4_2(), "Installer").start();
    }

    void runE() {
        if (this.alertDialog != null) {
            try {
                Tools.handleClass(this.alertDialog);
                this.alertDialog = null;
            } catch (Throwable e) {
                WriteHelper.getS("Exception on dismiss", e);
            }
        }
    }

    RandomAccessFile getRethrow4(int entryIndex) {
        RandomAccessFile randomAccessFile = this.randomAccessFileArray[entryIndex];
        if (randomAccessFile == null) {try {

            randomAccessFile = new RandomAccessFile(getExists(entryIndex), "rw");
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}try {

            WriteHelper.getD("RAF new: " + entryIndex + ' ' + randomAccessFile.getFD());
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
            this.randomAccessFileArray[entryIndex] = randomAccessFile;
        }try {

        WriteHelper.getD("RAF get: " + entryIndex + ' ' + randomAccessFile.getFD());
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        return randomAccessFile;
    }

    static abstract class GgNoopHelper4_2 {

        private static final long LONG_VALUE = getClear(2000, 0, 1, 0, 0, 0);

        private static final long LONG_VALUE2 = getClear(2099, 11, 31, 23, 59, 59);

        private static final char[] CHAR_ARRAY = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

        private static void handleSigAlgName(X509Certificate certificate) throws GeneralSecurityException {
            String sigAlgOID = certificate.getSigAlgOID();
            String sigAlgName = certificate.getSigAlgName();
            if ("1.2.840.113549.1.1.11".equals(sigAlgOID) || "SHA256WITHRSA".equals(getCharAt(sigAlgName))) {
                return;
            }
            throw new GeneralSecurityException("unexpected signature algorithm: " + sigAlgOID + " / " + sigAlgName);
        }

        private static byte[] getArraycopy(byte[]... parts) {
            int totalLength = 0;
            for (byte[] part : parts) {
                totalLength += part.length;
            }
            byte[] joined = new byte[totalLength];
            int offset = 0;
            for (byte[] part : parts) {
                System.arraycopy(part, 0, joined, offset, part.length);
                offset += part.length;
            }
            return joined;
        }

        private static boolean isArray(byte[] data) {
            for (byte octet : data) {
                if (octet != 0) {
                    return false;
                }
            }
            return true;
        }

        static String getCharAt(String algorithmName) {
            if (algorithmName == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder(algorithmName.length());
            for (int i = 0; i < algorithmName.length(); i++) {
                char ch = algorithmName.charAt(i);
                if (Character.isLetterOrDigit(ch)) {
                    sb.append(Character.toUpperCase(ch));
                }
            }
            return sb.toString();
        }

        private static void handleEncoded(byte[] encodedCertificate, RSAPublicKey publicKey, byte[] serial, String expectedDigest) throws GeneralSecurityException {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ByteArrayInputStream input = new ByteArrayInputStream(encodedCertificate);
            try {
                X509Certificate certificate = (X509Certificate) certificateFactory.generateCertificate(input);
                if (input.available() != 0) {
                    throw new GeneralSecurityException("certificate has trailing bytes: " + input.available());
                }
                if (certificate.getVersion() != 3) {
                    throw new GeneralSecurityException("certificate is not v3: " + certificate.getVersion());
                }
                if (!certificate.getIssuerX500Principal().equals(certificate.getSubjectX500Principal()) || !Arrays.equals(certificate.getIssuerX500Principal().getEncoded(), certificate.getSubjectX500Principal().getEncoded())) {
                    throw new GeneralSecurityException("issuer and subject differ");
                }
                if (!certificate.getSerialNumber().equals(new BigInteger(1, serial))) {
                    throw new GeneralSecurityException("serial mismatch");
                }
                if (!Arrays.equals(certificate.getPublicKey().getEncoded(), publicKey.getEncoded())) {
                    throw new GeneralSecurityException("public key mismatch");
                }
                handleSigAlgName(certificate);
                if (certificate.getNotBefore().getTime() == LONG_VALUE && certificate.getNotAfter().getTime() == LONG_VALUE2) {
                    if (!expectedDigest.equals(getDigest(encodedCertificate))) {
                        throw new GeneralSecurityException("certificate digest mismatch");
                    }
                    certificate.verify(publicKey);
                } else {
                    throw new GeneralSecurityException("validity mismatch: " + certificate.getNotBefore().getTime() + " / " + certificate.getNotAfter().getTime());
                }
            } catch (ClassCastException e) {
                throw new GeneralSecurityException("generated certificate is not X.509", e);
            }
        }

        private static String getDigest(byte[] input) {try {

            return getToCharArray(MessageDigest.getInstance("SHA-256").digest(input));
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static GgNoopHelper5_2 getInstance(byte[] signatureFile) throws GeneralSecurityException, IOException {
            if (signatureFile == null) {
                throw new GeneralSecurityException("missing CERT.SF bytes");
            }
            SecureRandom secureRandom = new SecureRandom();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4), secureRandom);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            if (!(keyPair.getPublic() instanceof RSAPublicKey)) {
                throw new GeneralSecurityException("RSA key generator returned a non-RSA public key");
            }
            RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
            if (publicKey.getModulus().bitLength() != 2048 || publicKey.getPublicExponent().intValue() != 65537) {
                throw new GeneralSecurityException("unexpected RSA profile: " + publicKey.getModulus().bitLength() + " bits, exponent " + publicKey.getPublicExponent());
            }
            byte[] serial = new byte[16];
            do {
                secureRandom.nextBytes(serial);
            } while (isArray(serial));
            byte[] commonNameBytes = new byte[16];
            secureRandom.nextBytes(commonNameBytes);
            String commonName = getToCharArray(commonNameBytes);
            byte[] sha256WithRsaAlgorithm = GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getParseLong("1.2.840.113549.1.1.11"), GgNoop2_2.getRethrow3()));
            byte[] sha256Algorithm = GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getParseLong("2.16.840.1.101.3.4.2.1"), GgNoop2_2.getRethrow3()));
            byte[] rsaEncryptionAlgorithm = GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getParseLong("1.2.840.113549.1.1.1"), GgNoop2_2.getRethrow3()));
            byte[] serialNumber = GgNoop2_2.getArraycopy2(serial);
            byte[] distinguishedName = GgNoop2_2.getRethrow5(GgNoop2_2.getRethrow6(GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getParseLong("2.5.4.3"), GgNoop2_2.getBytes3(commonName)))));
            byte[] tbsCertificate = GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getRethrow(0, GgNoop2_2.getArraycopy2(new byte[]{2})), serialNumber, sha256WithRsaAlgorithm, distinguishedName, GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getBytes2("000101000000Z"), GgNoop2_2.getBytes("20991231235959Z"))), distinguishedName, publicKey.getEncoded()));
            java.security.Signature certificateSigner = java.security.Signature.getInstance("SHA256withRSA");
            certificateSigner.initSign(keyPair.getPrivate());
            certificateSigner.update(tbsCertificate);
            byte[] certificate = GgNoop2_2.getRethrow5(getArraycopy(tbsCertificate, sha256WithRsaAlgorithm, GgNoop2_2.getArraycopy(certificateSigner.sign(), 0)));
            java.security.Signature signatureFileSigner = java.security.Signature.getInstance("SHA256withRSA");
            signatureFileSigner.initSign(keyPair.getPrivate());
            signatureFileSigner.update(signatureFile);
            byte[] signatureFileSignature = signatureFileSigner.sign();
            long certificateLength = certificate.length;
            if (certificateLength >= 65536) {
                throw new IOException("certificate too large: " + certificateLength);
            }
            byte[] pkcs7 = GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getParseLong("1.2.840.113549.1.7.2"), GgNoop2_2.getRethrow(0, GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getArraycopy2(new byte[]{1}), GgNoop2_2.getRethrow6(sha256Algorithm), GgNoop2_2.getRethrow5(GgNoop2_2.getParseLong("1.2.840.113549.1.7.1")), GgNoop2_2.getRethrow2(0, certificate), GgNoop2_2.getRethrow6(GgNoop2_2.getRethrow5(getArraycopy(GgNoop2_2.getArraycopy2(new byte[]{1}), GgNoop2_2.getRethrow5(getArraycopy(distinguishedName, serialNumber)), sha256Algorithm, rsaEncryptionAlgorithm, GgNoop2_2.getRethrow4(signatureFileSignature)))))))));
            if (pkcs7.length < 65536) {
                String certificateDigest = getDigest(certificate);
                handleEncoded(certificate, publicKey, serial, certificateDigest);
                return new GgNoopHelper5_2(pkcs7, certificateDigest);
            }
            throw new IOException("CERT.RSA too large: " + pkcs7.length);
        }

        static String getH(byte[] data) {
            StringBuilder sb = new StringBuilder(((data.length + 2) / 3) * 4);
            int offset = 0;
            while (true) {
                int lastOffset = offset + 2;
                if (lastOffset >= data.length) {
                    break;
                }
                int triple = (data[lastOffset] & 255) | ((data[offset] & 255) << 16) | ((data[offset + 1] & 255) << 8);
                char[] alphabet = CHAR_ARRAY;
                sb.append(alphabet[(triple >>> 18) & 63]);
                sb.append(alphabet[(triple >>> 12) & 63]);
                sb.append(alphabet[(triple >>> 6) & 63]);
                sb.append(alphabet[triple & 63]);
                offset += 3;
            }
            int remaining = data.length - offset;
            if (remaining == 1) {
                int single = (data[offset] & 255) << 16;
                char[] alphabet2 = CHAR_ARRAY;
                sb.append(alphabet2[(single >>> 18) & 63]);
                sb.append(alphabet2[(single >>> 12) & 63]);
                sb.append("==");
            } else if (remaining == 2) {
                int pair = ((data[offset + 1] & 255) << 8) | ((data[offset] & 255) << 16);
                char[] alphabet3 = CHAR_ARRAY;
                sb.append(alphabet3[(pair >>> 18) & 63]);
                sb.append(alphabet3[(pair >>> 12) & 63]);
                sb.append(alphabet3[(pair >>> 6) & 63]);
                sb.append('=');
            }
            return sb.toString();
        }

        static String getToCharArray(byte[] data) {
            char[] hexDigits = "0123456789abcdef".toCharArray();
            char[] chars = new char[data.length * 2];
            for (int index = 0; index < data.length; index++) {
                byte octet = data[index];
                int pos = index * 2;
                chars[pos] = hexDigits[(octet & 255) >>> 4];
                chars[pos + 1] = hexDigits[octet & 15];
            }
            return new String(chars);
        }

        private static long getClear(int year, int month, int date, int hourOfDay, int minute, int second) {
            GregorianCalendar calendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
            calendar.clear();
            calendar.set(year, month, date, hourOfDay, minute, second);
            return calendar.getTimeInMillis();
        }
    }

    /** Patches the reinstalled APK's binary AndroidManifest.xml: replaces one string of the string pool or one unique byte pattern. */
    static abstract class IntHelper_2 {

        private static final Charset UTF_16LE = Charset.forName("UTF-16LE");

        private static final Charset UTF_8 = Charset.forName("UTF-8");

        /** Decodes the string pool entry at {@code offset}. */
        private static String decodePoolString(byte[] bytes, int offset, int entrySize, boolean utf8) {
            if (!utf8) {
                int charCount = (bytes[offset] & 255) | ((bytes[offset + 1] & 255) << 8);
                int headerSize;
                if ((32768 & charCount) != 0) {
                    charCount = ((charCount & 32767) << 16) | (bytes[offset + 2] & 255) | ((bytes[offset + 3] & 255) << 8);
                    headerSize = 4;
                } else {
                    headerSize = 2;
                }
                return new String(bytes, offset + headerSize, charCount * 2, getUtf16());
            }
            // UTF-8 entry: UTF-16 length (1 or 2 bytes, skipped), then the UTF-8 byte length (1 or 2 bytes).
            int pos = offset + 1;
            if ((bytes[offset] & 128) != 0) {
                byte secondLengthByte = bytes[pos];
                pos = offset + 2;
            }
            int dataStart = pos + 1;
            byte lengthByte = bytes[pos];
            int length = lengthByte & 255;
            if ((lengthByte & 128) != 0) {
                length = ((lengthByte & 127) << 8) | (bytes[dataStart] & 255);
                dataStart = pos + 2;
            }
            return new String(bytes, dataStart, length, getUtf8());
        }

        /** Encodes {@code value} as a string pool entry (length header + data + terminator). */
        private static byte[] encodePoolString(String value, boolean utf8) throws IOException {
            if (!utf8) {
                if (value.length() > 32767) {
                    throw new IOException("replacement string too long");
                }
                byte[] bytes = value.getBytes(getUtf16());
                int length = value.length();
                byte[] entry = new byte[bytes.length + 4];
                entry[0] = (byte) length;
                entry[1] = (byte) (length >> 8);
                System.arraycopy(bytes, 0, entry, 2, bytes.length);
                return entry;
            }
            byte[] bytes = value.getBytes(getUtf8());
            int length = value.length();
            if (length >= 128 || bytes.length >= 128) {
                throw new IOException("replacement string too long");
            }
            int byteCount = bytes.length;
            byte[] entry = new byte[byteCount + 3];
            entry[0] = (byte) length;
            entry[1] = (byte) bytes.length;
            System.arraycopy(bytes, 0, entry, 2, bytes.length);
            entry[byteCount + 2] = 0;
            return entry;
        }

        private static int indexOf(byte[] data, byte[] pattern, int fromIndex) {
            for (int start = Math.max(0, fromIndex); start <= data.length - pattern.length; start++) {
                boolean match = true;
                for (int j = 0; j < pattern.length; j++) {
                    if (data[start + j] != pattern[j]) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    return start;
                }
            }
            return -1;
        }

        /** Returns a copy of {@code data} with the single occurrence of {@code pattern} replaced by the equally long {@code replacement}. */
        static byte[] getArraycopy2(byte[] data, byte[] pattern, byte[] replacement, String what) throws IOException {
            if (data == null || pattern == null || replacement == null) {
                throw new IOException(what + ": null input");
            }
            if (pattern.length == 0 || pattern.length != replacement.length) {
                throw new IOException(what + ": replacement length must equal the pattern length");
            }
            int position = indexOf(data, pattern, 0);
            if (position < 0) {
                throw new IOException(what + ": expected byte pattern not found");
            }
            if (indexOf(data, pattern, position + 1) >= 0) {
                throw new IOException(what + ": expected byte pattern appears more than once");
            }
            byte[] patched = (byte[]) data.clone();
            System.arraycopy(replacement, 0, patched, position, replacement.length);
            return patched;
        }

        /**
         * Returns a copy of the binary XML document {@code xml} whose string pool has the single entry equal to
         * {@code expected} replaced by {@code replacement}; offsets, sizes and padding are rewritten accordingly.
         */
        static byte[] getInt(byte[] xml, String expected, String replacement, String what) throws IOException {
            if (xml == null) {
                throw new IOException(what + ": binary XML is null");
            }
            if (expected == null || replacement == null) {
                throw new IOException(what + ": expected/replacement strings are null");
            }
            if (expected.isEmpty()) {
                throw new IOException(what + ": expected string is empty");
            }
            if (xml.length < 36) {
                throw new IOException(what + ": binary XML too small for a root + string pool header");
            }
            if (xml.length > 1048576) {
                throw new IOException(what + ": binary XML unreasonably large");
            }
            ByteBuffer in = ByteBuffer.wrap(xml).order(ByteOrder.LITTLE_ENDIAN);
            int rootType = in.getShort(0) & 65535;
            int rootHeaderSize = in.getShort(2) & 65535;
            int rootSize = in.getInt(4);
            if (rootType != 3) {
                throw new IOException(what + ": root chunk type is not RES_XML_TYPE");
            }
            if (rootHeaderSize != 8) {
                throw new IOException(what + ": root chunk header size is not 8");
            }
            if (rootSize < 8 || rootSize != xml.length || rootSize % 4 != 0) {
                throw new IOException(what + ": root chunk size does not match the document");
            }
            // The string pool chunk directly follows the 8 byte root header.
            int poolType = in.getShort(8) & 65535;
            int poolHeaderSize = in.getShort(10) & 65535;
            int poolSize = in.getInt(12);
            if (poolType != 1) {
                throw new IOException(what + ": chunk after the root header is not a string pool");
            }
            if (poolHeaderSize < 28) {
                throw new IOException(what + ": string pool header size is too small");
            }
            long poolSizeLong = poolSize;
            long poolEndLong = poolSizeLong + 8;
            if (poolSize < poolHeaderSize || poolSize % 4 != 0 || poolEndLong > xml.length) {
                throw new IOException(what + ": string pool size is not a valid chunk");
            }
            int stringCount = in.getInt(16);
            int styleCount = in.getInt(20);
            int poolFlags = in.getInt(24);
            int stringsStart = in.getInt(28);
            int stylesStart = in.getInt(32);
            boolean utf8 = (poolFlags & 256) != 0;
            if (stringCount < 1 || stringCount > 65536) {
                throw new IOException(what + ": string count is out of bounds");
            }
            if (styleCount < 0 || styleCount > 4096) {
                throw new IOException(what + ": style count is out of bounds");
            }
            long stringsStartLong = stringsStart;
            if (stringsStart % 4 != 0 || stringsStart < poolHeaderSize || stringsStartLong + 8 > poolEndLong) {
                throw new IOException(what + ": stringsStart is not a 4-aligned offset inside the pool");
            }
            if (styleCount > 0 && (stylesStart % 4 != 0 || stylesStart <= stringsStart || ((long) stylesStart) + 8 > poolEndLong)) {
                throw new IOException(what + ": stylesStart is not a 4-aligned offset after the strings");
            }
            if (((long) poolHeaderSize) + (((long) (stringCount + styleCount)) * 4) > stringsStartLong) {
                throw new IOException(what + ": string offsets overlap the string data");
            }
            // Absolute position of the string offset table (pool chunk starts at 8).
            int offsetTable = poolHeaderSize + 8;
            int[] stringOffsets = new int[stringCount];
            for (int index = 0; index < stringCount; index++) {
                int offset = in.getInt(offsetTable + (index * 4));
                stringOffsets[index] = offset;
                /* the original dex leaves the loop here (s.smali:
                   :cond_5) - only an offset that is negative or
                   points behind the string data is an error */
                if (offset < 0 || ((long) offset) + stringsStartLong >= poolSizeLong) {
                    throw new IOException(what + ": string offset " + index + " is outside the string data");
                }
                if (index > 0 && offset < stringOffsets[index - 1]) {
                    throw new IOException(what + ": string offsets are not non-decreasing");
                }
            }
            if (stringOffsets[0] != 0) {
                throw new IOException(what + ": first string offset is not zero");
            }
            if (styleCount > 0) {
                int styleDataSize = poolSize - stylesStart;
                int styleIndex = 0;
                // NOTE: kept as translated - the loop body always ends with the throw, so any style table is rejected.
                while (styleIndex < styleCount) {
                    int tableIndex = stringCount + styleIndex;
                    int styleOffset = in.getInt((tableIndex * 4) + offsetTable);
                    if (styleOffset >= 0 && ((long) styleOffset) + 8 <= styleDataSize) {
                        if (styleIndex > 0 && styleOffset < in.getInt(offsetTable + ((tableIndex - 1) * 4))) {
                            throw new IOException(what + ": style offsets are not non-decreasing");
                        }
                        styleIndex++;
                    }
                    throw new IOException(what + ": style offset " + styleIndex + " is outside the style data");
                }
            }
            int poolEnd = poolSize + 8;
            for (int chunkPos = poolEnd; chunkPos < xml.length; ) {
                if (chunkPos + 8 > xml.length) {
                    throw new IOException(what + ": trailing chunk header truncated at " + chunkPos);
                }
                int chunkHeaderSize = in.getShort(chunkPos + 2) & 65535;
                int chunkSize = in.getInt(chunkPos + 4);
                if (chunkHeaderSize < 8 || chunkSize < chunkHeaderSize || ((long) chunkPos) + ((long) chunkSize) > xml.length) {
                    throw new IOException(what + ": trailing chunk at " + chunkPos + " is invalid");
                }
                chunkPos += chunkSize;
            }
            int stringDataStart = stringsStart + 8;
            int stringDataLength = (styleCount > 0 ? stylesStart + 8 : poolEnd) - stringDataStart;
            int[] entrySizes = new int[stringCount];
            for (int index = 0; index < stringCount; index++) {
                int start = stringOffsets[index];
                int next = index + 1;
                int end = next < stringCount ? stringOffsets[next] : stringDataLength;
                if (end <= start) {
                    throw new IOException(what + ": string " + index + " has an empty region");
                }
                int entrySize = utf8 ? utf8EntrySize(xml, stringDataStart + start, end - start) : utf16EntrySize(xml, stringDataStart + start, end - start);
                entrySizes[index] = entrySize;
                if (entrySize <= 0) {
                    throw new IOException(what + ": string " + index + " is malformed or truncated");
                }
                int regionSize = end - start;
                if (next < stringCount) {
                    if (entrySize != regionSize) {
                        throw new IOException(what + ": string " + index + " does not tile up to the next offset");
                    }
                } else if (entrySize > regionSize || regionSize - entrySize >= 4) {
                    throw new IOException(what + ": trailing padding after the last string is invalid");
                }
            }
            int matchCount = 0;
            for (int index = 0; index < stringCount; index++) {
                if (expected.equals(decodePoolString(xml, stringOffsets[index] + stringDataStart, entrySizes[index], utf8))) {
                    matchCount++;
                }
            }
            if (matchCount == 0) {
                throw new IOException(what + ": expected string not found in the string pool");
            }
            if (matchCount > 1) {
                throw new IOException(what + ": expected string appears more than once in the string pool");
            }
            byte[] encoded = encodePoolString(replacement, utf8);
            int matchIndex = -1;
            for (int index = 0; index < stringCount; index++) {
                if (expected.equals(decodePoolString(xml, stringOffsets[index] + stringDataStart, entrySizes[index], utf8))) {
                    matchIndex = index;
                    break;
                }
            }
            int sizeDelta = encoded.length - entrySizes[matchIndex];
            int lastIndex = stringCount - 1;
            int newStringsEnd = stringsStart + stringOffsets[lastIndex] + entrySizes[lastIndex] + sizeDelta;
            int padding = (4 - (newStringsEnd % 4)) % 4;
            int newPoolSize;
            int newStylesStart;
            if (styleCount > 0) {
                newStylesStart = newStringsEnd + padding;
                newPoolSize = (poolSize - stylesStart) + newStylesStart;
            } else {
                newPoolSize = newStringsEnd + padding;
                newStylesStart = 0;
            }
            int growth = newPoolSize - poolSize;
            byte[] patched = new byte[xml.length + growth];
            System.arraycopy(xml, 0, patched, 0, stringDataStart);
            ByteBuffer out = ByteBuffer.wrap(patched).order(ByteOrder.LITTLE_ENDIAN);
            int writeOffset = 0;
            for (int index = 0; index < stringCount; index++) {
                byte[] entry;
                if (index == matchIndex) {
                    entry = encoded;
                } else {
                    int start = stringOffsets[index];
                    entry = Arrays.copyOfRange(xml, stringDataStart + start, stringDataStart + start + entrySizes[index]);
                }
                if (index > matchIndex) {
                    stringOffsets[index] = stringOffsets[index] + sizeDelta;
                }
                out.putInt(offsetTable + (index * 4), writeOffset);
                System.arraycopy(entry, 0, patched, stringDataStart + writeOffset, entry.length);
                writeOffset += entry.length;
            }
            for (int i = 0; i < padding; i++) {
                patched[stringDataStart + writeOffset + i] = 0;
            }
            int paddedStringsLength = writeOffset + padding;
            if (styleCount > 0) {
                System.arraycopy(xml, stylesStart + 8, patched, stringDataStart + paddedStringsLength, poolSize - stylesStart);
                out.putInt(32, newStylesStart);
            }
            out.putInt(12, newPoolSize);
            out.putInt(24, poolFlags & (-2));
            out.putInt(4, rootSize + growth);
            System.arraycopy(xml, poolEnd, patched, newPoolSize + 8, xml.length - poolEnd);
            return patched;
        }

        /** Size of a well-formed UTF-16 pool entry at {@code index} fitting in {@code regionLength} bytes, or 0. */
        private static int utf16EntrySize(byte[] data, int index, int regionLength) {
            int headerSize = 4;
            if (regionLength < 4) {
                return 0;
            }
            ByteBuffer buffer = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
            int charCount = buffer.getChar(index);
            if ((32768 & charCount) == 0) {
                headerSize = 2;
            } else {
                if (regionLength < 6) {
                    return 0;
                }
                charCount = ((charCount & 32767) << 16) | buffer.getChar(index + 2);
            }
            int size;
            if (charCount <= 32767 && (size = headerSize + (charCount * 2) + 2) <= regionLength) {
                int end = index + size;
                if (data[end - 2] == 0 && data[end - 1] == 0) {
                    return size;
                }
            }
            return 0;
        }

        /** Size of a well-formed UTF-8 pool entry at {@code start} fitting in {@code regionLength} bytes, or 0. */
        private static int utf8EntrySize(byte[] data, int start, int regionLength) {
            int end = start + regionLength;
            if (end - start < 3) {
                return 0;
            }
            int pos = start + 1;
            byte first = data[start];
            int charCount = first & 255;
            if ((first & 128) != 0) {
                if (pos >= end) {
                    return 0;
                }
                charCount = (data[pos] & 255) | ((first & 127) << 8);
                pos = start + 2;
            }
            if (charCount > 32767) {
                return 0;
            }
            int dataStart = pos + 1;
            int lengthByte = data[pos];
            int byteCount = lengthByte & 255;
            if ((lengthByte & 128) != 0) {
                if (dataStart >= end) {
                    return 0;
                }
                byteCount = ((lengthByte & 127) << 8) | (data[dataStart] & 255);
                dataStart = pos + 2;
            }
            int size = (dataStart - start) + byteCount + 1;
            if (size <= regionLength && data[(start + size) - 1] == 0) {
                return size;
            }
            return 0;
        }

        private static Charset getUtf16() {
            return UTF_16LE;
        }

        private static Charset getUtf8() {
            return UTF_8;
        }
    }

    static class ManualInstallClickListener2_2 implements DialogInterface.OnClickListener {

        final ManualInstallHelper b1Var2;

        ManualInstallClickListener2_2(ManualInstallHelper installer) {
            this.b1Var2 = installer;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SkipHelper.isStartActivity(MainActivityHelper.TEXT);
        }
    }

    static class ManualInstallFinishTask_2 implements Runnable {
        ManualInstallFinishTask_2() {
        }

        @Override
        public void run() {
            MainActivity.instance.finish();
        }
    }

    static final class Inner3 {

        final String text;

        final int intValue;

        final int intValue2;

        Inner3(String value, int utf16Length, int encodedSize) {
            this.text = value;
            this.intValue = utf16Length;
            this.intValue2 = encodedSize;
        }
    }

    public static class Inner4 {

        public ZipEntry zipEntry4;

        public String text;

        public String text2;

        public Inner4(ZipEntry entry, String extractHash) {
            this.zipEntry4 = entry;
            this.text = extractHash;
        }

        public String toString() {
            return "Item [entry=" + this.zipEntry4 + ", extractHash=" + this.text + ", putHash=" + this.text2 + ']';
        }
    }

    static class ManualInstallPostDelayedTask_2 implements Runnable {
        ManualInstallPostDelayedTask_2() {
        }

        @Override
        public void run() {
            ManualInstallHelper.runManualInstall();
            Handler handlerD = LooperHelper.getHandler4();
            handlerD.removeCallbacks(this);
            handlerD.postDelayed(this, 500L);
        }
    }

    static class ManualInstallTask_2 implements Runnable {

        final int intValue;

        final ManualInstallHelper b1Var2;

        ManualInstallTask_2(ManualInstallHelper installer, int requestCode) {
            this.b1Var2 = installer;
            this.intValue = requestCode;
        }

        @Override
        public void run() {
            ManualInstallHelper.manualInstallReadStringParcel.intValue3 &= ~this.intValue;
        }
    }

    static class ManualInstallTask2_2 implements Runnable {

        final ManualInstallHelper b1Var2;

        ManualInstallTask2_2(ManualInstallHelper installer) {
            this.b1Var2 = installer;
        }

        @Override
        public void run() {
            this.b1Var2.runE();
        }
    }

    static class ManualInstallTask4_2 implements Runnable {
        ManualInstallTask4_2() {
        }

        @Override
        public void run() {
            if (ManualInstallHelper.isPreflightCheckingRoot()) {
                ManualInstallHelper.runContains();
            }
        }
    }

    static class ManualInstallTask5_2 implements Runnable {
        ManualInstallTask5_2() {
        }

        @Override
        public void run() {
            ManualInstallHelper.handleQ1(4);
        }
    }

    static class ManualInstallTask7_2 implements Runnable {
        ManualInstallTask7_2() {
        }

        @Override
        public void run() {
            MainActivity.restartApp();
        }
    }

    static class ManualInstallTextTask_2 implements Runnable {

        final String text;

        ManualInstallTextTask_2(String message) {
            this.text = message;
        }

        @Override
        public void run() {
            TextView textView = (TextView) ManualInstallHelper.weakReference4.get();
            if (textView != null) {
                textView.setText(this.text);
            }
        }
    }

    static final class GgNoop2_2 {
        static byte[] getArraycopy(byte[] content, int unusedBits) throws IOException {
            if (unusedBits < 0 || unusedBits > 7) {
                throw new IOException("bad unused bit count: " + unusedBits);
            }
            byte[] encoded = new byte[content.length + 1];
            encoded[0] = (byte) unusedBits;
            System.arraycopy(content, 0, encoded, 1, content.length);
            return getWrite(3, encoded);
        }

        static byte[] getRethrow(int tag, byte[] content) {try {

            return getWrite(tag | 160, content);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getRethrow2(int tag, byte[] content) {try {

            return getWrite(tag | 160, content);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getBytes(String time) {try {

            return getWrite(24, time.getBytes("US-ASCII"));
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getArraycopy2(byte[] magnitude) throws IOException {
            if (magnitude.length == 0) {
                throw new IOException("empty INTEGER");
            }
            int signPadding = (magnitude[0] & 128) != 0 ? 1 : 0;
            byte[] encoded = new byte[magnitude.length + signPadding];
            System.arraycopy(magnitude, 0, encoded, signPadding, magnitude.length);
            return getWrite(2, encoded);
        }

        static byte[] getRethrow3() {try {

            return getWrite(5, new byte[0]);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getRethrow4(byte[] content) {try {

            return getWrite(4, content);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getParseLong(String oid) throws IOException {
            String[] arcs = oid.split("\\.");
            if (arcs.length < 2) {
                throw new IOException("malformed OID: " + oid);
            }
            long firstArc = Long.parseLong(arcs[0]);
            long secondArc = Long.parseLong(arcs[1]);
            if (firstArc < 0 || firstArc > 2 || secondArc < 0 || secondArc > 39) {
                throw new IOException("malformed OID arc: " + oid);
            }
            ByteArrayOutputStream encoded = new ByteArrayOutputStream();
            handleWrite(encoded, (firstArc * 40) + secondArc);
            for (int index = 2; index < arcs.length; index++) {
                handleWrite(encoded, Long.parseLong(arcs[index]));
            }
            return getWrite(6, encoded.toByteArray());
        }

        static byte[] getRethrow5(byte[] content) {try {

            return getWrite(48, content);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getRethrow6(byte[] content) {try {

            return getWrite(49, content);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        private static byte[] getWrite(int tag, byte[] content) throws IOException {
            if (content.length >= 65536) {
                throw new IOException("DER value too large: " + content.length);
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream(content.length + 6);
            out.write(tag);
            int length = content.length;
            if (length < 128) {
                out.write(length);
            } else {
                int lengthBytes = 1;
                while ((length >>> (lengthBytes * 8)) != 0) {
                    lengthBytes++;
                }
                out.write(lengthBytes | 128);
                for (int byteIndex = lengthBytes - 1; byteIndex >= 0; byteIndex--) {
                    out.write((length >>> (byteIndex * 8)) & 255);
                }
            }
            out.write(content, 0, content.length);
            return out.toByteArray();
        }

        static byte[] getBytes2(String text) {try {

            return getWrite(23, text.getBytes("US-ASCII"));
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        static byte[] getBytes3(String text) {try {

            return getWrite(12, text.getBytes("UTF-8"));
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        private static void handleWrite(ByteArrayOutputStream out, long arc) throws IOException {
            if (arc < 0) {
                throw new IOException("negative OID arc");
            }
            int groups = 1;
            while ((arc >>> (groups * 7)) != 0) {
                groups++;
            }
            for (int group = groups - 1; group >= 0; group--) {
                int septet = (int) ((arc >>> (group * 7)) & 127);
                if (group != 0) {
                    septet |= 128;
                }
                out.write(septet);
            }
        }
    }

    static final class GgNoopHelper5_2 {

        final byte[] byteArray2;

        final String text;

        GgNoopHelper5_2(byte[] certRsa, String certificateDigest) {
            this.byteArray2 = certRsa;
            this.text = certificateDigest;
        }
    }

    static class ManualInstallFailedInstallTask_2 implements Runnable {
        ManualInstallFailedInstallTask_2() {
        }

        @Override
        public void run() {
            ManualInstallClickListener3_2 listener = new ManualInstallClickListener3_2(this);
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(DHelper.getF(R.string.failed_install)).setPositiveButton(R.string.yes, listener).setNegativeButton(R.string.no, listener).setCancelable(false));
        }

        static class ManualInstallClickListener3_2 implements DialogInterface.OnClickListener {

            final ManualInstallFailedInstallTask_2 b1_m2;

            ManualInstallClickListener3_2(ManualInstallFailedInstallTask_2 failTask) {
                this.b1_m2 = failTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which != -1) {
                    ManualInstallHelper.handleCreateNewFile(false);
                    return;
                }
                ManualInstallReadStringParcel installState = ManualInstallHelper.getManualInstallRead();
                installState.intValue4 = 0;
                installState.flag6 = false;
                ManualInstallHelper.runStart();
            }
        }

    }

    static class ManualInstallInstallCancelClickListener_2 implements View.OnClickListener {
        ManualInstallInstallCancelClickListener_2() {
        }

        @Override
        public void onClick(View v) {
            KeyboardHelper.handleBuilder2(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(DHelper.getF(R.string.install_cancel_prompt)).setPositiveButton(R.string.yes, new ManualInstallClickListener_2(this)).setNegativeButton(R.string.no, (DialogInterface.OnClickListener) null).setCancelable(false), MainActivity.instance);
        }

        static class ManualInstallClickListener_2 implements DialogInterface.OnClickListener {

            final ManualInstallInstallCancelClickListener_2 b1_c2;

            ManualInstallClickListener_2(ManualInstallInstallCancelClickListener_2 cancelListener) {
                this.b1_c2 = cancelListener;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                ManualInstallHelper.handleCreateNewFile(true);
            }
        }

    }

    static class ManualInstallNoSpaceTask_2 implements Runnable {

        final String text;

        ManualInstallNoSpaceTask_2(String message) {
            this.text = message;
        }

        @Override
        public void run() {
            File file;
            ManualInstallHelper installer = ManualInstallHelper.manualInstallHelper;
            String absolutePath = (installer == null || (file = installer.file5) == null) ? null : file.getAbsolutePath();
            KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(DHelper.getF(R.string.no_space) + '\n' + this.text + '\n' + absolutePath).setPositiveButton(R.string.ok, new ManualInstallClickListener4_2(this)).setCancelable(false).create());
        }

        static class ManualInstallClickListener4_2 implements DialogInterface.OnClickListener {

            final ManualInstallNoSpaceTask_2 b1_o2;

            ManualInstallClickListener4_2(ManualInstallNoSpaceTask_2 noSpaceTask) {
                this.b1_o2 = noSpaceTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                MainActivity.restartApp();
            }
        }

    }

    static class ManualInstallNoTask_2 implements Runnable {

        final int intValue;

        final Intent[] intentArr2;

        final int intValue2;

        final String text;

        ManualInstallNoTask_2(int requestCode, Intent[] intents, int resultCode, String message) {
            this.intValue = requestCode;
            this.intentArr2 = intents;
            this.intValue2 = resultCode;
            this.text = message;
        }

        @Override
        public void run() {
            ManualInstallStartActivityClickListener_2 listener = new ManualInstallStartActivityClickListener_2(this);
            ManualInstallHelper.manualInstallHelper.runE();
            AlertDialog alertDialogCreate = KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(ManualInstallHelper.intValue3 + ": [" + this.intValue2 + "] " + this.text).setPositiveButton(R.string.yes, listener).setNegativeButton(R.string.no, listener).setCancelable(false).create();
            KeyboardHelper.getAlertDialog(alertDialogCreate);
            ManualInstallHelper.manualInstallHelper.alertDialog = alertDialogCreate;
        }

        static class ManualInstallStartActivityClickListener_2 implements DialogInterface.OnClickListener {

            final ManualInstallNoTask_2 b1_a2;

            ManualInstallStartActivityClickListener_2(ManualInstallNoTask_2 promptTask) {
                this.b1_a2 = promptTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which != -2) {
                    int intentIndex = -1;
                    if (which == -1) {
                        int startIndex = this.b1_a2.intValue == 1 ? ManualInstallHelper.intValue3 % this.b1_a2.intentArr2.length : 0;
                        for (Intent intent : this.b1_a2.intentArr2) {
                            intentIndex++;
                            if (intentIndex >= startIndex) {
                                try {
                                    if (this.b1_a2.intValue == 1) {
                                        ManualInstallHelper.intValue3++;
                                    }
                                    MainActivity.instance.startActivityForResult(intent, this.b1_a2.intValue);
                                    break;
                                } catch (Throwable e) {
                                    WriteHelper.getL("intent fail", e);
                                }
                            }
                        }
                    }
                } else {
                    ManualInstallHelper.manualInstallReadStringParcel.intValue3 &= ~this.b1_a2.intValue;
                }
                ManualInstallHelper.manualInstallHelper.alertDialog = null;
            }
        }

    }

    static class ManualInstallMoreTask_2 implements Runnable {

        final Throwable throwable;

        ManualInstallMoreTask_2(Throwable throwable) {
            this.throwable = throwable;
        }

        @Override
        public void run() {
            ManualInstallClickClickListener_2 listener = new ManualInstallClickClickListener_2(this);
            KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(Tools.getN1(R.string.reinstall_fail) + ":\n\n" + WriteHelper.getWrite(this.throwable)).setPositiveButton(R.string.more, listener).setNegativeButton(R.string.ok, listener).setCancelable(false).create());
        }

        static class ManualInstallClickClickListener_2 implements DialogInterface.OnClickListener {

            final ManualInstallMoreTask_2 b1_p2;

            ManualInstallClickClickListener_2(ManualInstallMoreTask_2 failTask) {
                this.b1_p2 = failTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which != -1) {
                    ManualInstallHelper.handleCreateNewFile(true);
                } else {
                    new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf2:6<;0jdwkhulqj0lqirupdwlrq0derxw0jj0huuruv2").onClick(dialog, which);
                    LooperHelper.getHandler4().postDelayed(new ManualInstallTask6_2(this), 5000L);
                }
            }

            static class ManualInstallTask6_2 implements Runnable {

                final ManualInstallClickClickListener_2 b1_p_a2;

                ManualInstallTask6_2(ManualInstallClickClickListener_2 failDialogListener) {
                    this.b1_p_a2 = failDialogListener;
                }

                @Override
                public void run() {
                    WriteHelper.getD("Kill by Installer");
                    ServiceDialogHelper.runMyPid();
                }
            }

        }

    }

}
