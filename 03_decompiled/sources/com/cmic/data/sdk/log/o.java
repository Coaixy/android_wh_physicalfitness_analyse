package com.cmic.data.sdk.log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static IRzLogger f3996a;

    public static void a(IRzLogger iRzLogger) {
        f3996a = iRzLogger;
    }

    public static void b(String str, String str2) {
        IRzLogger iRzLogger = f3996a;
        if (iRzLogger != null) {
            iRzLogger.e("CMCC-SDK:" + str, str2);
        }
    }

    public static void a(String str, Throwable th) {
        IRzLogger iRzLogger = f3996a;
        if (iRzLogger != null) {
            iRzLogger.e("CMCC-SDK:" + str, th);
        }
    }

    public static void a(String str, String str2) {
        IRzLogger iRzLogger = f3996a;
        if (iRzLogger != null) {
            iRzLogger.d("CMCC-SDK:" + str, str2);
        }
    }
}
