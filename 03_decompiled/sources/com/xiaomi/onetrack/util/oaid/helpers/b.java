package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.n;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static String f12007a = s.d(new byte[]{80}, "261d34");

    public enum a {
        f12008a(s.d(new byte[]{119, 99, 98, 50}, "607a6a")),
        b(s.d(new byte[]{113, 49, 120, 97, 39, 122}, "9d96b3")),
        c(s.d(new byte[]{120, 116, 121, 46, 51, 126}, "417ae1")),
        d(s.d(new byte[]{124, 44, 100, 45, 117, 41, 51, 36}, "1c0b9f")),
        e(s.d(new byte[]{125, 124, Byte.MAX_VALUE, 107, 101}, "096109")),
        f(s.d(new byte[]{121, 50, 101, 119}, "6b5824")),
        g(s.d(new byte[]{53, 36, 117, 96, 99, 122, 38}, "fe8364")),
        h(s.d(new byte[]{42, 99, 114, 113, 36}, "d608e5")),
        i(s.d(new byte[]{100, Byte.MAX_VALUE, 98, 125}, "2642b3")),
        j(s.d(new byte[]{108, 113, 112, 126, 117, Byte.MAX_VALUE}, "481186")),
        k(s.d(new byte[]{52, 39, 37, 47, 40}, "fbaba3")),
        l(s.d(new byte[]{33, 46, 121, 32, Byte.MAX_VALUE, 96, 41, 36, 96, 123}, "cb8c43")),
        m(s.d(new byte[]{41, 122, 116, 102, 117, 108, 50}, "f41699")),
        n(s.d(new byte[]{Utf8.REPLACEMENT_BYTE, 101, 117}, "e102b3")),
        o(s.d(new byte[]{119, 125, 55, 97, 43, 119, 46, 54}, "18e3f2")),
        p(s.d(new byte[]{99, 102, 54, 112}, "05c95e"));

        public final String q;

        a(String str) {
            this.q = str;
        }

        public static a b(String str) {
            for (a aVar : values()) {
                if (aVar.q.equals(str)) {
                    return aVar;
                }
            }
            return null;
        }
    }

    private static String c() {
        return Build.MANUFACTURER.toUpperCase();
    }

    public String a(Context context) {
        try {
            return a(context, c());
        } catch (Exception e) {
            p.a(f12007a, e.getMessage());
            return "";
        }
    }

    public boolean b() {
        String a2 = ab.a(s.d(new byte[]{Ascii.DC4, 86, Ascii.RS, 74, 70, 16, 8, 75, 66, 66, 88, 2, 19, 90, 68}, "f9095e"));
        return (TextUtils.isEmpty(a2) || a2.equalsIgnoreCase(s.d(new byte[]{Ascii.SYN, 93, 88, 95, 95, Ascii.NAK, 15}, "c3310b"))) ? false : true;
    }

    public String a(Context context, String str) {
        a b = a.b(str);
        if (a()) {
            b = a.o;
        }
        if (b()) {
            b = a.p;
        }
        if (b == null) {
            throw new Exception(String.format(s.d(new byte[]{17, 90, 84, 86, 82, 88, 15, 0, 86, 16, 88, 7, 13, 80, 16, 94, 81, 69, 9, 10, 86, 16, 88, 0, 68, 89, 81, 93, 65, 87, 0, 6, 70, 69, 69, 3, Ascii.SYN, Ascii.DC4, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO}, "d40341"), str));
        }
        switch (c.f12009a[b.ordinal()]) {
            case 1:
                return new com.xiaomi.onetrack.util.oaid.helpers.a().a(context);
            case 2:
                return new d().a(context);
            case 3:
            case 4:
                return new e().a(context);
            case 5:
                return new f().a(context);
            case 6:
                return new j().a(context);
            case 7:
                return new k().a(context);
            case 8:
                return new h().a(context);
            case 9:
                return new l().a(context);
            case 10:
            case 11:
            case 12:
                return n.b(context);
            case 13:
                return new i().a(context);
            case 14:
            case 15:
            case 16:
                return new m().a(context);
            default:
                return "";
        }
    }

    public boolean a() {
        String a2 = ab.a(s.d(new byte[]{Ascii.SYN, 12, 74, 7, 68, 89, 13, 1, Ascii.FS, 86, 69, 3, 1, 14, 1, 75, 93, 81, 3, 0, 94}, "dcde10"));
        return !TextUtils.isEmpty(a2) && a2.equalsIgnoreCase(s.d(new byte[]{36, 97, 113, 125, 46, 32, 46, 54}, "b348ce"));
    }
}
