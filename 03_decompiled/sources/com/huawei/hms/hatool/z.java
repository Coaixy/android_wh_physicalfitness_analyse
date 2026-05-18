package com.huawei.hms.hatool;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class z {
    public static String a(String str, String str2) {
        j0 c = c(str, str2);
        return c != null ? c.a() : "";
    }

    public static boolean b(String str, String str2) {
        j0 c = c(str, str2);
        return c != null && c.e();
    }

    private static j0 c(String str, String str2) {
        s0 a2;
        l1 a3 = s.c().a(str);
        if (a3 == null || (a2 = a3.a(str2)) == null) {
            return null;
        }
        return a2.j();
    }

    public static String d(String str, String str2) {
        j0 c = c(str, str2);
        return c != null ? c.b() : "";
    }

    public static boolean e(String str, String str2) {
        j0 c = c(str, str2);
        return c != null && c.f();
    }

    public static boolean f(String str, String str2) {
        s0 a2;
        l1 a3 = s.c().a(str);
        if (a3 == null || (a2 = a3.a(str2)) == null) {
            return false;
        }
        return a2.c();
    }

    public static String g(String str, String str2) {
        j0 c = c(str, str2);
        return c != null ? c.d() : "";
    }

    public static boolean h(String str, String str2) {
        j0 c = c(str, str2);
        return c != null && c.g();
    }

    public static boolean i(String str, String str2) {
        s0 a2;
        l1 a3 = s.c().a(str);
        if (a3 == null || (a2 = a3.a(str2)) == null) {
            return false;
        }
        return a2.e();
    }

    public static String j(String str, String str2) {
        j0 c = c(str, str2);
        return c != null ? c.c() : "";
    }

    public static boolean k(String str, String str2) {
        j0 c = c(str, str2);
        return c != null && c.h();
    }
}
