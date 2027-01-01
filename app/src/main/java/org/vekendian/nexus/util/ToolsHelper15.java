package org.vekendian.nexus.util;


import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

import org.vekendian.nexus.core.WriteHelper;


/** Short hash helper: digest of a file or string, shortened to its first and last 4 bytes in hex. */
public abstract class ToolsHelper15 {
    public static final String getUpdate(Object source, String algorithm) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
            if (source instanceof File) {
                FileInputStream fileInputStream = new FileInputStream((File) source);
                byte[] buffer = new byte[1024];
                while (true) {
                    int len = fileInputStream.read(buffer);
                    if (len == -1) {
                        break;
                    }
                    messageDigest.update(buffer, 0, len);
                }
                fileInputStream.close();
            } else {
                messageDigest.update(source.toString().getBytes());
            }
            return getArraycopy(messageDigest);
        } catch (Throwable e) {
            WriteHelper.getL("hash fail", e);
            return e.toString();
        }
    }

    public static final String getArraycopy(MessageDigest messageDigest) {
        byte[] digest = messageDigest.digest();
        byte[] shortDigest = new byte[8];
        System.arraycopy(digest, 0, shortDigest, 0, 4);
        System.arraycopy(digest, digest.length - 4, shortDigest, 4, 4);
        return Tools.getToHexString(shortDigest);
    }
}
