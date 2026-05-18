package com.huawei.secure.android.common.ssl.util;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5890a = "SecurityComp10201304: ";

    public static void a(String str, String str2) {
    }

    public static void b(String str, String str2) {
        Log.e(a(str), str2);
    }

    public static void c(String str, String str2) {
        a(str);
    }

    public static void d(String str, String str2) {
        a(str);
    }

    public static void e(String str, String str2) {
        a(str);
    }

    public static void a(String str, String str2, Throwable th) {
        Log.e(a(str), str2, th);
    }

    private static String a(String str) {
        return f5890a + str;
    }
}
