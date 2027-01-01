package org.vekendian.nexus.fleet;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;

import org.vekendian.nexus.link.LinkHost;
import org.vekendian.nexus.modules.WatchHost;

/**
 * Fleet discovery endpoint: sibling Nexus instances (same signing key)
 * ask who we are and how to reach our Nexus Link, so the primary's
 * parallel-search dialog and the MCP fleet registry can find every
 * worker without shared storage. Guarded by the signature-level
 * {@code org.vekendian.nexus.FLEET} permission declared in the
 * manifest — only apps signed with our key can call in.
 *
 * <p>{@code call("info")} returns a Bundle; {@code query()} returns the
 * same fields as one cursor row. Fields: {@code url} ("127.0.0.1:port"),
 * {@code token}, {@code target} (attached package or ""), {@code linkOn}
 * (1 when the listener is bound).
 */
public final class FleetProvider extends ContentProvider {

    private static final String[] COLUMNS = {"url", "token", "target", "linkOn"};

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        if (!"info".equals(method)) {
            return null;
        }
        Bundle out = new Bundle();
        Context context = getContext();
        boolean on = false;
        int port = 0;
        String token = "";
        if (context != null) {
            on = LinkHost.running();
            port = LinkHost.port();
            if (port == 0) {
                port = LinkHost.rememberedPort(context);
            }
            token = LinkHost.token(context);
        }
        out.putString("url", "127.0.0.1:" + port);
        out.putString("token", token);
        String target = "";
        try {
            String pkg = WatchHost.targetPackage();
            target = pkg == null ? "" : pkg;
        } catch (Throwable ignored) {
        }
        out.putString("target", target);
        out.putInt("linkOn", on ? 1 : 0);
        return out;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        Bundle info = call("info", null, null);
        MatrixCursor cursor = new MatrixCursor(COLUMNS);
        if (info != null) {
            cursor.addRow(new Object[] {
                    info.getString("url", ""),
                    info.getString("token", ""),
                    info.getString("target", ""),
                    info.getInt("linkOn", 0)});
        }
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        return "vnd.android.cursor.item/nexus-fleet";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection,
                      String[] selectionArgs) {
        return 0;
    }
}
