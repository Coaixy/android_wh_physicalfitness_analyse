package com.acse.ottn;

import com.acse.ottn.util.HelpShopAppUtil;
import com.kwad.sdk.liteapi.encrypt.LiteEncryptUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l0 {
    public static p0 c;
    public static String w;
    public static String x;
    public static String y;

    /* renamed from: a, reason: collision with root package name */
    public static String f2043a = o1.c().b();
    public static String b = a("");
    public static boolean d = false;
    public static boolean e = true;
    public static boolean f = true;
    public static boolean g = false;
    public static boolean h = false;
    public static String i = "1";
    public static String j = "0";
    public static String k = "18";
    public static String l = "1";
    public static int m = 13;
    public static int n = 16;
    public static String o = "com.acse.oozk";
    public static String p = "0";
    public static String q = "1";
    public static String r = "com.zjwh.android_wh_physicalfitness";
    public static String s = "com.huachenjie.shandong_school";
    public static String t = "com.huachenjie.shandong_school_pro";
    public static String u = "com.bxkj.student";
    public static String v = "com.lptiyu.tanke";

    static {
        w = HelpShopAppUtil.getContext() != null ? HelpShopAppUtil.getContext().getPackageName() : "";
        x = n4.r();
        y = n4.q();
    }

    public static String a(String str) {
        return "程序";
    }

    public static void b(boolean z) {
        if (n3.a() != null) {
            q2.b().a("battery_permission");
            n3.a().a("open_battery_white", Boolean.valueOf(z));
        }
    }

    public static void c(boolean z) {
        h2.a("MyService", "setServiceHightButteryState come on");
        if (n3.a() != null) {
            n3.a().a("background_battery_hignt", Boolean.valueOf(z));
        }
        q2.b().a("vivo_battery_permission");
    }

    public static String a(boolean z) {
        return z ? "QVbZFjAoPF6LCCQm6RgDs1g13mnJ8nA0" : n3.a().e(LiteEncryptUtils.KEY_AES);
    }

    public static void a(p0 p0Var) {
        c = p0Var;
    }

    public static p0 a() {
        return c;
    }
}
