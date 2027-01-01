package org.vekendian.nexus.core;

/** Encodes and checks the force-close marker file content: "versionCode\nlastUpdateTime". */
abstract class SubstringHelper {
    static int getIndexOf(String record) {
        if (record != null && record.length() <= 40) {
            int newlineIndex = record.indexOf('\n');
            if (newlineIndex >= 0) {
                record = record.substring(0, newlineIndex);
            }
            try {
                return Integer.parseInt(stripTrailingCr(record));
            } catch (NumberFormatException ignored) {
                // not a number: treated as no record
            }
        }
        return 0;
    }

    static String getB(int versionCode, long updateTime) {
        return versionCode + "\n" + updateTime;
    }

    static boolean isC(int recordVersionCode, long recordUpdateTime, int versionCode, long updateTime) {
        if (recordVersionCode != versionCode) {
            return false;
        }
        return recordUpdateTime <= 0 || updateTime <= recordUpdateTime;
    }

    private static String stripTrailingCr(String line) {
        return line.endsWith("\r") ? line.substring(0, line.length() - 1) : line;
    }

    static long getIndexOf2(String record) {
        if (record == null || record.length() > 40) {
            return -1L;
        }
        int newlineIndex = record.indexOf('\n');
        if (newlineIndex < 0) {
            return -1L;
        }
        try {
            return Long.parseLong(stripTrailingCr(record.substring(newlineIndex + 1)));
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }
}
