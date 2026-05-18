package com.xiaomi.onetrack.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aa {
    private static SharedPreferences c;
    private static SharedPreferences.Editor d;

    /* renamed from: a, reason: collision with root package name */
    private static final String f11976a = ijiami_1011.s.s.s.d(new byte[]{95, 95, 6, 76, 74, 81, 2, 14}, "01c880");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{90, 12, 0, 108, 77, 68, 0, 6, 89, 111, 71, Ascii.DC4, 80, 4}, "5be396");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{9, 3, 65, 66, 106, 66, 17, 9, 93, 81, 83, 57, 4, 1, 70, 95, 67, 82, 62, 17, 91, 93, 82}, "eb2657");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{94, 86, Ascii.NAK, Ascii.NAK, 109, Ascii.ETB, 17, 9, 93, 81, 83, 57, 71, 68, 7, 6, 87, Base64.padSymbol, Ascii.NAK, 12, 95, 85}, "27fa2b");
    private static final String g = ijiami_1011.s.s.s.d(new byte[]{92, 3, Ascii.NAK, 76, 105, 1, 14, 9, 94, 85, 84, Ascii.DC2, 111, 1, Ascii.DC4, 89, 69, 10, 62, 17, 91, 93, 82}, "0bf86b");
    private static final String h = ijiami_1011.s.s.s.d(new byte[]{71, 80, 66, 89, SignedBytes.MAX_POWER_OF_TWO, 77, 62, 6, SignedBytes.MAX_POWER_OF_TWO, 81, 68, 14, 106, 65, 91, 85, 89, 92, Ascii.NAK}, "552629");
    private static final String i = ijiami_1011.s.s.s.d(new byte[]{85, 2, Ascii.ETB, 16, 109, 75, 4, 6, SignedBytes.MAX_POWER_OF_TWO, 85, 67, 57, 82, 6, Ascii.GS, 59, 70, 81, 12, 0}, "9cdd28");
    private static final String j = ijiami_1011.s.s.s.d(new byte[]{15, 88, 17, 71, 59, 82, 14, 8, 95, 95, 89, 57, 0, 85, 13, 70, 0, 110, Ascii.NAK, 12, 95, 85}, "c9b3d1");
    private static final String k = ijiami_1011.s.s.s.d(new byte[]{93, 0, Ascii.FS, 16, 108, 77, 17, 1, 83, 68, 82, 57, 80, 10, 9, 9, 92, 86, 62, 6, 93, 94, 81, 57, 71, 12, 9, 1}, "3edd38");
    private static final String l = ijiami_1011.s.s.s.d(new byte[]{7, 87, 12, 8, 87, 94, 62, 6, 94, 95, 66, 2, 59, 92, 0, 17, 89}, "d8ae80");
    private static final String m = ijiami_1011.s.s.s.d(new byte[]{5, 95, 94, 84, 91, 93, 62, 6, 93, 94, 81, 15, 1, 111, 91, 88, 71, 91}, "f03943");
    private static final String n = ijiami_1011.s.s.s.d(new byte[]{67, 109, SignedBytes.MAX_POWER_OF_TWO}, "02453f");
    private static final String o = ijiami_1011.s.s.s.d(new byte[]{89, 60, 67}, "5c7bac");
    private static final String p = ijiami_1011.s.s.s.d(new byte[]{6, 107, Ascii.SYN}, "c4b6f3");
    private static final String q = ijiami_1011.s.s.s.d(new byte[]{16, 0, 7, 67, 93, 70, 62, 14, 87, 73, 104, 2, 2, 17, 5}, "ced182");
    private static final String r = ijiami_1011.s.s.s.d(new byte[]{75, 92, 94, 91, 12, 13, 62, Ascii.ETB, 71, 92}, "9992cc");
    private static final String s = ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 69, 7, 86, 106, 91, 15, Ascii.SYN, 70, 81, 89, 5, 3, 104, 11, 84}, "f7b052");
    private static final String t = ijiami_1011.s.s.s.d(new byte[]{65, Ascii.SYN, 84, 95, 57, 91, 15, Ascii.SYN, 70, 81, 89, 5, 84, 59, 88, 93, 57, 94, 0, Ascii.SYN, 70, 111, 66, Ascii.NAK, 84, 59, 69, 80, 11, 87}, "1d19f2");
    private static final String u = ijiami_1011.s.s.s.d(new byte[]{93, 0, 71, 16, 60, 68, Ascii.DC2, 4, 85, 85, 104, Ascii.DC4, 84, Ascii.DC2, 65, 9, 6, 110, 2, 10, 95, SignedBytes.MAX_POWER_OF_TWO, 88, 8, 84, 15, SignedBytes.MAX_POWER_OF_TWO}, "1a4dc1");
    private static final String v = ijiami_1011.s.s.s.d(new byte[]{84, 7, 69, 69, 107, 65, Ascii.DC2, 4, 85, 85, 104, Ascii.DC4, 93, Ascii.NAK, 67, 92, 81, 107, Ascii.NAK, 12, 95, 85}, "8f6144");
    private static final String w = ijiami_1011.s.s.s.d(new byte[]{92, 86, 68, 78, 9, Ascii.ETB, 10, 58, 83, 83, 84, 3, 65, SignedBytes.MAX_POWER_OF_TWO, 111, 92, 8, 4, 3, 9, 87, 84}, "2309fe");
    private static final String x = ijiami_1011.s.s.s.d(new byte[]{2, 11, 87, 92, 76, 91, 14, 16, 65, 111, 82, 8, 2, 7, 84, 87, 81}, "ce8256");
    private static final String y = ijiami_1011.s.s.s.d(new byte[]{88, 92, 6, 67, SignedBytes.MAX_POWER_OF_TWO, 2, 2, 14, 109, 86, 94, Ascii.DC4, 68, 70, 60, 88, 66, 6, 15}, "72c72c");
    private static final String z = ijiami_1011.s.s.s.d(new byte[]{82, 2, Ascii.DC4, 108, 15, 3, Ascii.DC2, 17, 109, 68, 94, 11, 83}, "6ca3cb");
    private static final String A = ijiami_1011.s.s.s.d(new byte[]{12, 8, 84, Ascii.DC2, Ascii.SYN, 80, 2, 14, 109, 69, 68, 3, 17, 57, 88, 2}, "cf1fd1");
    private static final String B = ijiami_1011.s.s.s.d(new byte[]{90, 86, 84, 67, 74, 87, 2, 14, 109, 69, 68, 3, 71, 103, 69, 78, 72, 83}, "581786");
    private static final String C = ijiami_1011.s.s.s.d(new byte[]{1, 67, 71, 16, 94, 9, 62, 12, 86}, "b64d1d");
    private static final String D = ijiami_1011.s.s.s.d(new byte[]{70, 81, 3, 85, 107, 85, 15, 1}, "60d040");
    private static final String E = ijiami_1011.s.s.s.d(new byte[]{94, 5, 67, SignedBytes.MAX_POWER_OF_TWO, 59, 3, 17, Ascii.NAK, 109, 70, 82, Ascii.DC4, 65, 13, 95, 90}, "2d04db");
    private static final String F = ijiami_1011.s.s.s.d(new byte[]{5, 88, Ascii.SYN, Ascii.ETB, Ascii.NAK, 59, 13, 4, 71, 94, 84, 14, 60, 69, 13, 9, 4}, "c1ddad");
    private static final String G = ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, Ascii.SYN, 7, 85, 108, 83, Ascii.DC4, Ascii.SYN, 70, 95, 90, 57, Ascii.SYN, Ascii.SYN, 11, 69, 82, 83, Ascii.CAN, 58, 66, 95, 91, 15, 5, Ascii.GS, Base64.padSymbol}, "fdb330");
    private static final String H = ijiami_1011.s.s.s.d(new byte[]{84, Ascii.DC4, 72, 62, 86, 87, 15, 3, 91, 87, 104, Ascii.DC4, 80, 3, 81, 14, 91}, "5d8a58");

    public static String A() {
        return a(E, "");
    }

    public static long B() {
        return a(F, 0L);
    }

    public static String C() {
        return a(H, "");
    }

    private static void D() {
        if (d != null) {
            return;
        }
        synchronized (aa.class) {
            try {
                if (d == null) {
                    SharedPreferences sharedPreferences = com.xiaomi.onetrack.f.a.a().getSharedPreferences(b, 0);
                    c = sharedPreferences;
                    d = sharedPreferences.edit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long a() {
        return a(e, 0L);
    }

    private static float b(String str, float f2) {
        D();
        return c.getFloat(str, f2);
    }

    public static long c() {
        return a(h, 0L);
    }

    public static long d() {
        return a(n, 0L);
    }

    public static long e() {
        return a(o, 0L);
    }

    public static long f() {
        return a(p, 0L);
    }

    public static String g() {
        return a(q, "");
    }

    public static String h() {
        return a(r, "");
    }

    public static long i() {
        return a(i, 0L);
    }

    public static long j() {
        return a(k, 0L);
    }

    public static String k() {
        return a(m, "");
    }

    public static String l() {
        return a(l, "");
    }

    public static String m() {
        return a(s, "");
    }

    public static long n() {
        return a(t, 0L);
    }

    public static String o() {
        return a(u, "");
    }

    public static long p() {
        return a(v, 0L);
    }

    public static boolean q() {
        return b(w, true);
    }

    public static boolean r() {
        return b(x, false);
    }

    public static boolean s() {
        return b(y, true);
    }

    public static long t() {
        return a(z, 0L);
    }

    public static String u() {
        return a(A, "");
    }

    public static void v() {
        m(A);
    }

    public static String w() {
        return a(B, "");
    }

    public static void x() {
        m(B);
    }

    public static long y() {
        return a(w, 0L);
    }

    public static String z() {
        return a(D, "");
    }

    private static long a(String str, long j2) {
        D();
        return c.getLong(str, j2);
    }

    public static long b() {
        return a(g, 0L);
    }

    public static void c(long j2) {
        b(g, j2);
    }

    public static void d(long j2) {
        b(h, j2);
    }

    public static void e(long j2) {
        b(f, j2);
    }

    public static void f(long j2) {
        b(n, j2);
    }

    public static void g(long j2) {
        b(o, j2);
    }

    public static void h(long j2) {
        b(p, j2);
    }

    public static void i(long j2) {
        b(i, j2);
    }

    public static void j(long j2) {
        b(k, j2);
    }

    public static void k(long j2) {
        b(t, j2);
    }

    public static void l(long j2) {
        b(v, j2);
    }

    public static void m(long j2) {
        b(z, j2);
    }

    public static void n(long j2) {
        b(F, j2);
    }

    public static String a(Context context) {
        return a(C, "");
    }

    public static long b(long j2) {
        return a(f, j2);
    }

    public static void c(String str) {
        b(m, str);
    }

    public static void d(String str) {
        b(l, str);
    }

    public static void e(String str) {
        b(s, str);
        k(ac.a());
    }

    public static void f(String str) {
        b(u, str);
    }

    public static void g(String str) {
        b(A, str);
    }

    public static void h(String str) {
        b(B, str);
    }

    public static void i(String str) {
        b(D, str);
    }

    public static void j(String str) {
        b(E, str);
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return b(G + str, true);
    }

    public static void l(String str) {
        b(H, str);
    }

    private static void m(String str) {
        D();
        d.remove(str).apply();
    }

    private static String a(String str, String str2) {
        D();
        return c.getString(str, str2);
    }

    public static void b(String str) {
        b(r, str);
    }

    private static void c(String str, boolean z2) {
        D();
        d.putBoolean(str, z2).apply();
    }

    public static void a(long j2) {
        b(e, j2);
    }

    private static void b(String str, long j2) {
        D();
        d.putLong(str, j2).apply();
    }

    public static void c(boolean z2) {
        c(y, z2);
    }

    public static void a(Context context, String str) {
        b(C, str);
    }

    private static void b(String str, String str2) {
        D();
        d.putString(str, str2).apply();
    }

    public static void a(String str) {
        b(q, str);
    }

    public static void b(boolean z2) {
        c(x, z2);
    }

    private static void a(String str, float f2) {
        D();
        d.putFloat(str, f2).apply();
    }

    private static boolean b(String str, boolean z2) {
        D();
        return c.getBoolean(str, z2);
    }

    public static void a(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(G + str, z2);
    }

    public static void a(boolean z2) {
        c(w, z2);
    }
}
