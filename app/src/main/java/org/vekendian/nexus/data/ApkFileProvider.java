package org.vekendian.nexus.data;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;


import java.io.File;

import org.vekendian.nexus.core.GgNoop;


/** Minimal read-only FileProvider that serves .apk files (by absolute path) to the package installer. */
public abstract class ApkFileProvider extends ContentProvider {

    private static final String[] DEFAULT_COLUMNS = {"_display_name", "_size"};

    private static Object[] copyOf(Object[] values, int length) {
        Object[] copy = new Object[length];
        System.arraycopy(values, 0, copy, 0, length);
        return copy;
    }

    private static String[] copyOf(String[] values, int length) {
        String[] copy = new String[length];
        System.arraycopy(values, 0, copy, 0, length);
        return copy;
    }

    /** Maps the uri path to a file; anything that is not an .apk is redirected to a non-existent location. */
    private static File fileForUri(Uri uri) {
        String path = uri.getPath();
        if (path == null || !path.endsWith(".apk"))
            return new File("/wrong_path/" + path);
        if (!path.startsWith("/"))
            path = "/" + path;
        return new File(path);
    }

    public static Uri getUriForFile(Context context, String authority, File file) {
        return new Uri.Builder().scheme("content").authority(authority).encodedPath(file.getAbsolutePath()).build();
    }

    @Override
    public void attachInfo(Context context, ProviderInfo info) {
        super.attachInfo(context, info);
        if (info.exported)
            throw new SecurityException("Provider must not be exported");
        if (!info.grantUriPermissions)
            throw new SecurityException("Provider must grant uri permissions");
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public String getType(Uri uri) {
        return "application/vnd.android.package-archive";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public ParcelFileDescriptor openFile(Uri uri, String mode) {
        try {
            return ParcelFileDescriptor.open(fileForUri(uri), ParcelFileDescriptor.MODE_READ_ONLY);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        File apkFile = fileForUri(uri);
        if (projection == null)
            projection = DEFAULT_COLUMNS;
        String[] columns = new String[projection.length];
        Object[] values = new Object[projection.length];
        int columnCount = 0;
        for (String column : projection) {
            if ("_display_name".equals(column)) {
                columns[columnCount] = "_display_name";
                values[columnCount++] = apkFile.getName();
            } else if ("_size".equals(column)) {
                columns[columnCount] = "_size";
                values[columnCount++] = Long.valueOf(apkFile.length());
            }
        }
        MatrixCursor cursor = new MatrixCursor(copyOf(columns, columnCount), 1);
        cursor.addRow(copyOf(values, columnCount));
        return cursor;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException("No external updates");
    }
}
