package com.tianmu.biz.utils;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n0 {
    public static String a() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_ANDROID_ID");
        return !TextUtils.isEmpty(c) ? com.tianmu.c.e.a.a(c, "0127fe163klj41b9") : "";
    }

    public static String b() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_IMEI");
        return !TextUtils.isEmpty(c) ? com.tianmu.c.e.a.a(c, "0127fe163klj41b9") : "";
    }

    public static String c() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_IMSI");
        return !TextUtils.isEmpty(c) ? com.tianmu.c.e.a.a(c, "0127fe163klj41b9") : "";
    }

    public static String d() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_IPV6");
        return !TextUtils.isEmpty(c) ? com.tianmu.c.e.a.a(c, "0127fe163klj41b9") : "";
    }

    public static String e() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_LAT");
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static String f() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_LNG");
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static String g() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_MAC");
        return !TextUtils.isEmpty(c) ? com.tianmu.c.e.a.a(c, "0127fe163klj41b9") : "";
    }

    public static String h() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_OS_UPDATE_MARK");
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static String i() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_WIFI_MAC");
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static String j() {
        String c = s0.a().c("TIANMU_pis_sp", "TIANMU_WIFI_NAME");
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String b = com.tianmu.c.e.a.b(str, "0127fe163klj41b9");
        if (TextUtils.isEmpty(b)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_ANDROID_ID", b);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String b = com.tianmu.c.e.a.b(str, "0127fe163klj41b9");
        if (TextUtils.isEmpty(b)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_IMEI", b);
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String b = com.tianmu.c.e.a.b(str, "0127fe163klj41b9");
        if (TextUtils.isEmpty(b)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_IMSI", b);
    }

    public static void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String b = com.tianmu.c.e.a.b(str, "0127fe163klj41b9");
        if (TextUtils.isEmpty(b)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_IPV6", b);
    }

    public static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_LAT", str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_LNG", str);
    }

    public static void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String b = com.tianmu.c.e.a.b(str, "0127fe163klj41b9");
        if (TextUtils.isEmpty(b)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_MAC", b);
    }

    public static void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_OS_UPDATE_MARK", str);
    }

    public static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_WIFI_MAC", str);
    }

    public static void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s0.a().a("TIANMU_pis_sp", "TIANMU_WIFI_NAME", str);
    }
}
