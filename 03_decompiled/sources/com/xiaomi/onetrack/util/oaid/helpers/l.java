package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static final String f12019a = s.d(new byte[]{53, 11, 71, 89, 115, 83, Ascii.ETB, 12, 81, 85, 126, 34, 43, 7, 93, 70, 82, 68}, "cb1676");

    public String a(Context context) {
        String str;
        str = "";
        try {
            Cursor query = context.getContentResolver().query(Uri.parse(s.d(new byte[]{83, 11, 11, Ascii.SYN, 3, 95, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 9, 93, 74, 19, 11, 16, 94, 79, 19, 95, 67, Ascii.EM, 47, 84, 52, Ascii.ETB, 13, 16, 88, 5, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.US, 126, 2, 85, 10, 17, 11, 0, 88, 4, Ascii.ETB, 123, 84, Ascii.CAN, 41, 113, 45, 33}, "0debf1")), null, null, null, null);
            if (query != null) {
                str = query.moveToNext() ? query.getString(query.getColumnIndex(s.d(new byte[]{Ascii.NAK, 87, 9, 66, 6}, "c6e7c4"))) : "";
                query.close();
            }
        } catch (Exception e) {
            p.a(f12019a, e.getMessage());
        }
        return str;
    }
}
