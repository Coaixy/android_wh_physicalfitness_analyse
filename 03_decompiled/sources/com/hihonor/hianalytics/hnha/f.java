package com.hihonor.hianalytics.hnha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class f {
    public static String a(String str, String str2) {
        y0 c = c(str, str2);
        return c != null ? c.a() : "";
    }

    public static boolean b(String str, String str2) {
        y0 c = c(str, str2);
        return c != null && c.g();
    }

    private static y0 c(String str, String str2) {
        z0 a2;
        c1 a3 = x0.c().a(str);
        if (a3 == null || (a2 = a3.a(str2)) == null) {
            return null;
        }
        return a2.e();
    }

    public static String d(String str, String str2) {
        y0 c = c(str, str2);
        return c != null ? c.c() : "";
    }

    public static boolean e(String str, String str2) {
        y0 c = c(str, str2);
        return c != null && c.h();
    }

    public static boolean f(String str, String str2) {
        z0 a2;
        c1 a3 = x0.c().a(str);
        if (a3 == null || (a2 = a3.a(str2)) == null) {
            return false;
        }
        return a2.q();
    }

    public static String g(String str, String str2) {
        y0 c = c(str, str2);
        return c != null ? c.e() : "";
    }

    public static boolean h(String str, String str2) {
        y0 c = c(str, str2);
        return c != null && c.i();
    }

    public static boolean i(String str, String str2) {
        z0 a2;
        c1 a3 = x0.c().a(str);
        if (a3 == null || (a2 = a3.a(str2)) == null) {
            return false;
        }
        return a2.r();
    }

    public static String j(String str, String str2) {
        y0 c = c(str, str2);
        return c != null ? c.d() : "";
    }

    public static boolean k(String str, String str2) {
        y0 c = c(str, str2);
        return c != null && c.j();
    }
}
