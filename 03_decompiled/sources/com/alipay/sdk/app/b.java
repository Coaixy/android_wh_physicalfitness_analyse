package com.alipay.sdk.app;

import com.alipay.sdk.util.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2361a = false;
    private static String b;

    public static void a(String str) {
        b = str;
    }

    public static boolean b() {
        return f2361a;
    }

    public static String c() {
        c b2 = c.b(c.CANCELED.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String d() {
        c b2 = c.b(c.DOUBLE_REQUEST.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String e() {
        c b2 = c.b(c.PARAMS_ERROR.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String a() {
        return b;
    }

    public static void a(boolean z) {
        f2361a = z;
    }

    public static String a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + f.d;
    }
}
