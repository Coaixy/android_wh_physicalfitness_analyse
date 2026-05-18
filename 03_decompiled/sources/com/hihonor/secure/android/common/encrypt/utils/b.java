package com.hihonor.secure.android.common.encrypt.utils;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static final String TAG = "SecurityComp10105302: ";

    public static void a(String str, String str2, Throwable th) {
        Log.e(i(str), str2, th);
    }

    public static void b(String str, String str2) {
        i(str);
    }

    public static void c(String str, String str2) {
    }

    public static void d(String str, String str2) {
        i(str);
    }

    public static void e(String str, String str2) {
        i(str);
    }

    public static void f(String str, String str2) {
        Log.e(i(str), str2);
    }

    private static String i(String str) {
        return TAG + str;
    }
}
