package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12021a = false;
    public static boolean b = false;
    public static boolean c = false;
    private static final int d = 3000;
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{123, 94, 93, 50, 66, 88, 2, 14, Ascii.US, 113, 71, 15, Ascii.EM}, "408f09");
    private static final int f = 0;
    private static final int g = 1;
    private static final int h = 2;
    private static final int i = 3;
    private static final int j = 4;
    private static boolean k = false;
    private static boolean l = false;
    private static boolean m = false;
    private static boolean n = false;

    public static String a(String str) {
        return e + str;
    }

    private static void b() {
        boolean z = true;
        if (!k && !l) {
            z = false;
        }
        f12021a = z;
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 68, 84, 0, 76, 86, 37, 0, 80, 69, 80, 53, Ascii.DC4, 93, 68, 2, 80, 19, Ascii.DC2, 32, 92, 81, 85, 10, 6, 14, 16}, "c40a83"));
        sb.append(f12021a);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 65, 116, 86, 86, 66, 6, 40, 93, 84, 82, -119, -124, -88}, "820347"));
        sb.append(k);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{17, Ascii.DC2, 116, 92, 83, SignedBytes.MAX_POWER_OF_TWO, 6, 53, SignedBytes.MAX_POWER_OF_TWO, 95, 71, 3, 67, Ascii.NAK, 73, -42, -115, -81}, "1a0915"));
        sb.append(l);
        ijiami_1011.s.s.s.d(new byte[]{125, 91, 1, 50, 65, 2, 2, 14, 97, 84, 92}, "25df3c");
    }

    private static void c() {
        c = m || n;
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, Ascii.DC4, 5, 4, 66, 86, 53, 0, 65, 68, 100, 17, 11, 16, 2, 13, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 53, 0, 65, 68, 114, 8, 3, 6, 13, 0, 12, 19}, "bdae63"));
        sb.append(c);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, Ascii.ETB, 48, 85, Ascii.SYN, Ascii.NAK, 44, 10, 86, 85, -40, -38, -84}, "6dd0ea"));
        sb.append(m);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{19, Ascii.SYN, 102, 92, 71, 65, 49, Ascii.ETB, 93, SignedBytes.MAX_POWER_OF_TWO, 82, Ascii.DC4, 71, Ascii.FS, -35, -123, -82}, "3e2945"));
        sb.append(n);
        ijiami_1011.s.s.s.d(new byte[]{122, 13, 80, 48, 16, 85, 2, 14, 97, 84, 92}, "5c5db4");
    }

    public static void d(String str, String str2) {
        if (f12021a) {
            a(a(str), str2, 2);
        }
    }

    public static void a() {
        boolean z = false;
        try {
            String e2 = com.xiaomi.onetrack.f.a.e();
            String a2 = ab.a(ijiami_1011.s.s.s.d(new byte[]{0, 83, 1, Ascii.DC4, 83, 72, 14, 11, 87, 68, 69, 7, 7, 93, 77, 13, 91, 1}, "d6ca4f"));
            l = (TextUtils.isEmpty(a2) || TextUtils.isEmpty(e2) || !TextUtils.equals(e2, a2)) ? false : true;
            String a3 = ab.a(ijiami_1011.s.s.s.d(new byte[]{85, 80, 85, 69, 81, Ascii.SYN, 14, 11, 87, 68, 69, 7, 82, 94, Ascii.EM, 69, 70, 84, 14, 4, 86}, "157068"));
            b = (TextUtils.isEmpty(a3) || TextUtils.isEmpty(e2) || !TextUtils.equals(e2, a3)) ? false : true;
            String a4 = ab.a(ijiami_1011.s.s.s.d(new byte[]{2, 85, 6, 68, 5, 26, 14, 11, 87, 68, 69, 7, 5, 91, 74, 69, 7, 71, Ascii.NAK}, "f0d1b4"));
            if (!TextUtils.isEmpty(a4) && !TextUtils.isEmpty(e2) && TextUtils.equals(e2, a4)) {
                z = true;
            }
            n = z;
            b();
            c();
        } catch (Exception e3) {
            Log.e(ijiami_1011.s.s.s.d(new byte[]{126, 92, 81, 48, 69, 2, 2, 14, 97, 84, 92}, "124d7c"), ijiami_1011.s.s.s.d(new byte[]{125, 87, 86, 101, Ascii.DC2, 88, 13, 69, 65, 68, 86, Ascii.DC2, 88, 91, 17, 89, 8, 88, Ascii.NAK, 12, 83, 92, 94, Ascii.FS, 84, 74, 11, 16}, "1810f1") + e3.toString());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{15, 13, 4, 70, 92, 93, 91, 69}, "cbcf33"));
        sb.append(l);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{72, Ascii.NAK, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 94, 80, 10, 69, 71, SignedBytes.MAX_POWER_OF_TWO, 91, 9, 5, 81, 68, 90, 89, 9, 65}, "d5d573"));
        sb.append(b);
        ijiami_1011.s.s.s.d(new byte[]{43, 86, 0, 101, 69, 81, 2, 14, 97, 84, 92}, "d8e170");
    }

    public static void b(String str, String str2) {
        if (f12021a) {
            a(a(str), str2, 0);
        }
    }

    public static void c(String str, String str2) {
        if (f12021a) {
            a(a(str), str2, 1);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (f12021a) {
            a(str);
        }
    }

    public static void a(String str, String str2) {
        if (f12021a) {
            a(a(str), str2, 3);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f12021a) {
            Log.e(a(str), str2, th);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f12021a) {
            a(str);
        }
    }

    private static void a(String str, String str2, int i2) {
        if (str2 == null) {
            return;
        }
        int i3 = 0;
        while (i3 <= str2.length() / 3000) {
            int i4 = i3 * 3000;
            i3++;
            int min = Math.min(str2.length(), i3 * 3000);
            if (i4 < min) {
                String substring = str2.substring(i4, min);
                if (i2 == 0) {
                    Log.e(str, substring);
                }
            }
        }
    }

    public static void b(boolean z) {
        m = z;
        c();
    }

    public static void a(String str, String str2, Throwable th) {
        if (f12021a) {
            a(str);
        }
    }

    public static void a(boolean z) {
        k = z;
        b();
    }
}
