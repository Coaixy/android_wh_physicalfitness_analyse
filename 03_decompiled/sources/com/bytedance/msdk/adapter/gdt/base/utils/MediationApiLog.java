package com.bytedance.msdk.adapter.gdt.base.utils;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationApiLog {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f3939a = false;
    private static String b = "MEDIATION_LOG";

    public static void e(String str) {
        if (f3939a) {
            Log.e(b, str);
        }
    }

    public static void i(String str) {
    }

    public static void setDebug(Boolean bool) {
        f3939a = bool.booleanValue();
    }

    public static void e(String str, String str2) {
        if (f3939a) {
            Log.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
    }
}
