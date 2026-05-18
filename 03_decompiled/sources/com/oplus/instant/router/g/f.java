package com.oplus.instant.router.g;

import android.database.Cursor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {
    public static Map<String, Object> a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        try {
            return b(cursor);
        } catch (Throwable th) {
            try {
                d.a("ResponseUtil", th);
                try {
                    cursor.close();
                    return null;
                } catch (Throwable th2) {
                    d.a("ResponseUtil", th2);
                    return null;
                }
            } finally {
                try {
                    cursor.close();
                } catch (Throwable th3) {
                    d.a("ResponseUtil", th3);
                }
            }
        }
    }

    private static Map<String, Object> b(Cursor cursor) throws Throwable {
        HashMap hashMap = new HashMap();
        if (cursor != null && cursor.getCount() > 0 && cursor.moveToFirst()) {
            do {
                hashMap.putAll(c(cursor));
            } while (cursor.moveToNext());
        }
        return hashMap;
    }

    private static Map<String, Object> c(Cursor cursor) {
        HashMap hashMap = new HashMap();
        for (String str : cursor.getColumnNames()) {
            int columnIndex = cursor.getColumnIndex(str);
            int type = cursor.getType(columnIndex);
            if (type == 1) {
                hashMap.put(str, Long.valueOf(cursor.getLong(columnIndex)));
            } else if (type == 2) {
                hashMap.put(str, Double.valueOf(cursor.getDouble(columnIndex)));
            } else if (type == 3) {
                hashMap.put(str, cursor.getString(columnIndex));
            } else if (type == 4) {
                hashMap.put(str, cursor.getBlob(columnIndex));
            }
        }
        return hashMap;
    }
}
