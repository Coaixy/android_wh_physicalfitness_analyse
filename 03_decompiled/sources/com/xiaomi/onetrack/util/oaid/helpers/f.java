package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {
    public String a(Context context) {
        Uri parse = Uri.parse(s.d(new byte[]{0, 9, 87, 69, 3, 93, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 9, 14, 72, 84, 84, 15, 73, Ascii.DC4, 75, 84, 92, 78, 11, 6, 72, 86, 65, 3, 93, 8, 1, 65, 84, 92, 73}, "cf91f3"));
        String str = "";
        try {
            Cursor query = context.getContentResolver().query(parse, null, null, new String[]{s.d(new byte[]{90, 0, 94, 0}, "5a7d3b")}, null);
            str = a(query);
            query.close();
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    private String a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex(s.d(new byte[]{16, 81, 15, 67, 83}, "f0c666"));
        String string = columnIndex > 0 ? cursor.getString(columnIndex) : null;
        int columnIndex2 = cursor.getColumnIndex(s.d(new byte[]{5, 95, 2, 1}, "f0fd62"));
        if (columnIndex2 > 0) {
            cursor.getInt(columnIndex2);
        }
        int columnIndex3 = cursor.getColumnIndex(s.d(new byte[]{83, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, 11, Ascii.ETB, 1, 5}, "68dbed"));
        if (columnIndex3 > 0) {
            cursor.getLong(columnIndex3);
        }
        return string;
    }
}
