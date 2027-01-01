package org.vekendian.nexus.core;

import android.util.Log;

/** Logcat backend of {@link WriteHelper}: truncates the tag and writes long messages in 1023-char chunks. */
public class LogcatChunkWriter {

    private static final int MAX_TAG_LENGTH = 23;

    private static final int MAX_CHUNK_LENGTH = 1023;

    public static int logDebug(String tag, String message) {
        return logChunked(2, tag, message, null);
    }

    public static int logDebug(String tag, String message, Throwable tr) {
        return logChunked(3, tag, message, tr);
    }

    public static int logError(String tag, String message) {
        return logChunked(9, tag, message, null);
    }

    public static int logError(String tag, String message, Throwable tr) {
        return logChunked(10, tag, message, tr);
    }

    public static int logWarn(String tag, String message) {
        return logChunked(6, tag, message, null);
    }

    public static int logWarn(String tag, String message, Throwable tr) {
        return logChunked(7, tag, message, tr);
    }

    private static String truncateTag(String tag) {
        if (tag == null)
            return "null";
        return tag.length() > MAX_TAG_LENGTH ? tag.substring(0, MAX_TAG_LENGTH) : tag;
    }

    /**
     * Everything goes to {@code Log.e}; the priority only decides whether the throwable is attached
     * (to the last chunk) and how OutOfMemoryError is handled. Unknown priorities log nothing.
     */
    private static int logChunked(int priority, String tag, String message, Throwable tr) {
        String shortTag = truncateTag(tag);
        if (message == null)
            message = "null";
        int length = message.length();
        int beginIndex = 0;
        while (true) {
            int endIndex = beginIndex + Math.min(length - beginIndex, MAX_CHUNK_LENGTH);
            String chunk = message.substring(beginIndex, endIndex);
            boolean lastChunk = endIndex == length;
            switch (priority) {
                case 2:
                    try {
                        Log.e(shortTag, chunk);
                    } catch (OutOfMemoryError ignored) {
                        Log.e(shortTag, "OOM for Log 1");
                    }
                    break;
                case 3:
                case 7:
                    if (lastChunk)
                        Log.e(shortTag, chunk, tr);
                    else
                        Log.e(shortTag, chunk);
                    break;
                case 6:
                case 9:
                    Log.e(shortTag, chunk);
                    break;
                case 10:
                    if (!lastChunk) {
                        Log.e(shortTag, chunk);
                        break;
                    }
                    try {
                        Log.e(shortTag, chunk, tr);
                    } catch (OutOfMemoryError ignored) {
                        Log.e(shortTag, chunk);
                    }
                    break;
                default:
                    break;
            }
            if (endIndex >= length)
                return 0;
            beginIndex = endIndex;
        }
    }
}
