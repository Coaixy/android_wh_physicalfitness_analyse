package com.hihonor.secure.android.common.ssl.util;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g {
    private static final String TAG = "SecurityCompSSL10205311beta: ";

    public static void a(String str, String str2) {
        f(str);
    }

    public static void b(String str, String str2) {
    }

    public static void c(String str, String str2) {
        f(str);
    }

    public static void d(String str, String str2) {
        f(str);
    }

    public static void e(String str, String str2) {
        Log.e(f(str), str2);
    }

    private static String f(String str) {
        return TAG + str;
    }

    public static void a(String str, String str2, Throwable th) {
        Log.e(f(str), str2, th);
    }
}
