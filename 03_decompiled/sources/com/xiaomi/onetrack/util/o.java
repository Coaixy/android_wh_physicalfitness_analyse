package com.xiaomi.onetrack.util;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11990a = ijiami_1011.s.s.s.d(new byte[]{9}, "f10fe8");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{5, 14, 11, 77, 80, 15, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 9, 11, 79, 8, 80, SignedBytes.MAX_POWER_OF_TWO, 8, 79, 4, 92, 81, 91, Ascii.US, Ascii.DC2, 8, 6, 74, Ascii.ESC, 46, 15, 0, 102, 66, 86, 5, 13, 49, Ascii.ETB, 86, 67, 8, 5, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.US, 94, 8, Ascii.NAK, 40, 1}, "fae95a");
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{90, 11, 68, 121, 87}, "3e703a");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{19, 90, 81}, "c1646e");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 13, 84, 87}, "fd39eb");
    private static volatile o f;
    private static String g;
    private static String j;
    private boolean k = false;
    private final Context h = com.xiaomi.onetrack.f.a.a();
    private final Context i = com.xiaomi.onetrack.f.a.b();

    private o() {
        j = com.xiaomi.onetrack.f.a.e();
    }

    public static o a() {
        if (f == null) {
            synchronized (o.class) {
                try {
                    if (f == null) {
                        f = new o();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    private String c() {
        String str = null;
        try {
            Uri.Builder buildUpon = Uri.parse(b).buildUpon();
            buildUpon.appendQueryParameter(d, j);
            buildUpon.appendQueryParameter(e, com.xiaomi.onetrack.d.a.a(c + j));
            Cursor query = this.i.getContentResolver().query(buildUpon.build(), null, null, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    str = query.getString(0);
                }
                query.close();
            }
        } catch (Exception e2) {
            p.a(f11990a, ijiami_1011.s.s.s.d(new byte[]{4, 92, Ascii.ETB, 96, 3, 94, 14, 17, 87, 115, 86, 5, 11, 92, 42, 92, Ascii.NAK, 71, 0, 11, 81, 85, 126, 2, 67, 92}, "c9c2f3"), e2);
        }
        return str;
    }

    private String d() {
        String a2 = aa.a(this.h);
        if (TextUtils.isEmpty(a2)) {
            return aa.m();
        }
        aa.e(a2);
        return a2;
    }

    public String b() {
        String d2;
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        if (this.k) {
            d2 = c();
            String d3 = d();
            if (TextUtils.isEmpty(d2) && !TextUtils.isEmpty(d3)) {
                b(d3);
                d2 = d3;
            } else if (!TextUtils.isEmpty(d2) && TextUtils.isEmpty(d3)) {
                aa.e(d2);
            }
        } else {
            d2 = d();
        }
        if (TextUtils.isEmpty(d2)) {
            String uuid = UUID.randomUUID().toString();
            g = uuid;
            if (this.k) {
                b(uuid);
            }
            aa.e(g);
        } else {
            g = d2;
        }
        return g;
    }

    private void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Uri parse = Uri.parse(b);
            ContentValues contentValues = new ContentValues();
            contentValues.put(j, str);
            this.i.getContentResolver().insert(parse, contentValues);
        } catch (Exception e2) {
            aa.e(str);
            p.a(f11990a, ijiami_1011.s.s.s.d(new byte[]{70, 81, Ascii.DC2, 96, 93, 91, 14, 17, 87, 115, 86, 5, 93, 81, 47, 92, 75, 66, 0, 11, 81, 85, 126, 2, Ascii.NAK, 81}, "54f286"), e2);
        }
    }

    public void a(Boolean bool) {
        this.k = bool.booleanValue();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g = str;
        if (this.k) {
            b(str);
        }
        aa.e(g);
    }
}
