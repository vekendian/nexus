package org.vekendian.nexus.core;

import java.io.FileInputStream;
import java.io.IOException;

public class Cat {
    public static void main(String[] args) throws IOException {
        byte[] buf = new byte[8192];
        FileInputStream fileInputStream = new FileInputStream(args[0]);
        while (true) {
            int len = fileInputStream.read(buf);
            if (len < 0) {
                fileInputStream.close();
                return;
            }
            System.out.write(buf, 0, len);
        }
    }
}
