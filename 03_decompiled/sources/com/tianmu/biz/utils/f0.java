package com.tianmu.biz.utils;

import android.util.Log;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f0 {
    public static void a(String str) {
        a("TianmuLog", str);
    }

    public static void b(String str) {
        b("TianmuLog", str);
    }

    public static void c(String str) {
        c("TianmuLog", str);
    }

    public static void d(String str) {
        if (a()) {
            a("TianmuLog", str);
        }
    }

    public static void e(String str) {
        c();
    }

    public static void a(String str, String str2) {
        b();
    }

    public static void b(String str, String str2) {
        if (b()) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2) {
        b();
    }

    public static void d(String str, String str2) {
        c();
    }

    public static boolean a() {
        if (com.tianmu.c.p.r.L().j() == null || com.tianmu.c.p.r.L().j().getLog() == null) {
            return false;
        }
        return com.tianmu.c.p.r.L().j().getLog().isShowImportantLog();
    }

    public static boolean b() {
        return com.tianmu.c.p.r.L().c() || TianmuSDK.getInstance().isDebug();
    }

    public static boolean c() {
        return com.tianmu.c.p.r.L().c();
    }
}
