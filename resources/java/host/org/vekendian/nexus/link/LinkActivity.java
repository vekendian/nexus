package org.vekendian.nexus.link;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The agent activity log: one entry per {@code /v1/run} attempt.
 *
 * <p>Kept in memory only, newest first, capped so a chatty agent cannot grow
 * it without bound. Each entry carries what the Activity dialog shows: when
 * the run started, how it ended, how long it took, the exact chunk that was
 * sent and what came back (the result, or the error). Sizes are the full
 * UTF-8 byte counts even when the stored text itself was truncated, so a
 * truncated entry still reports honest sizes.
 *
 * <p>Recording happens in {@link LinkLua}: executed runs record themselves
 * when their worker finishes, and refused runs (a user script in the way, a
 * stuck predecessor) record at the throw site. Nothing here touches the
 * wire, so a full log changes nothing about a run.
 */
final class LinkActivity {

    static final String OK = "ok";
    static final String ERROR = "error";
    static final String INTERRUPTED = "interrupted";
    static final String BUSY = "busy";
    static final String STUCK = "stuck";

    private static final int MAX_ENTRIES = 100;
    private static final int MAX_TEXT = 32768;

    private static final ArrayDeque<Entry> ENTRIES = new ArrayDeque<Entry>();

    private LinkActivity() {
    }

    /** One run attempt. Text fields may be truncated; sizes never are. */
    static final class Entry {
        final long time;
        final String status;
        final String kind;
        final String requestId;
        final String input;
        final String output;
        final String error;
        final long ms;
        final int inputBytes;
        final int outputBytes;

        Entry(long time, String status, String input, String output,
              String error, long ms) {
            this(time, status, "run", "", input, output, error, ms);
        }

        Entry(long time, String status, String kind, String requestId,
              String input, String output, String error, long ms) {
            this.time = time;
            this.status = status;
            this.kind = kind == null ? "run" : kind;
            this.requestId = requestId == null ? "" : requestId;
            this.input = truncate(input);
            this.output = truncate(output);
            this.error = truncate(error);
            this.ms = ms;
            this.inputBytes = utf8Bytes(input);
            // The size the user cares about is the size of the answer, error
            // text included; either field may hold it, never both.
            this.outputBytes = utf8Bytes(output) + utf8Bytes(error);
        }
    }

    static void record(long time, String status, String input, String output,
                       String error, long ms) {
        record(time, status, "run", "", input, output, error, ms);
    }

    static void record(long time, String status, String kind, String requestId,
                       String input, String output, String error, long ms) {
        Entry entry = new Entry(time, status, kind, requestId,
                input, output, error, ms);
        synchronized (ENTRIES) {
            ENTRIES.addLast(entry);
            while (ENTRIES.size() > MAX_ENTRIES) {
                ENTRIES.removeFirst();
            }
        }
    }

    /** A copy, newest first: the dialog reads it without holding the lock. */
    static List<Entry> snapshot() {
        synchronized (ENTRIES) {
            ArrayList<Entry> copy = new ArrayList<Entry>(ENTRIES);
            Collections.reverse(copy);
            return copy;
        }
    }

    static void clear() {
        synchronized (ENTRIES) {
            ENTRIES.clear();
        }
    }

    private static String truncate(String text) {
        if (text == null) {
            return "";
        }
        if (text.length() <= MAX_TEXT) {
            return text;
        }
        return text.substring(0, MAX_TEXT) + "\n\u2026 (truncated)";
    }

    private static int utf8Bytes(String text) {
        if (text == null || text.length() == 0) {
            return 0;
        }
        try {
            return text.getBytes("UTF-8").length;
        } catch (Throwable t) {
            return text.length();
        }
    }
}
