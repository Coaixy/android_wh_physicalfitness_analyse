package com.cmic.tyrz_android_common.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RzLogUtils {
    private static IRzLogger loggerImpl;

    public static void d(String str, String str2) {
        IRzLogger iRzLogger = loggerImpl;
        if (iRzLogger != null) {
            iRzLogger.d("CMCC-SDK:" + str, str2);
        }
    }

    public static void e(String str, String str2) {
        IRzLogger iRzLogger = loggerImpl;
        if (iRzLogger != null) {
            iRzLogger.e("CMCC-SDK:" + str, str2);
        }
    }

    public static void setDebugImp(IRzLogger iRzLogger) {
        loggerImpl = iRzLogger;
    }

    public static void e(String str, Throwable th) {
        IRzLogger iRzLogger = loggerImpl;
        if (iRzLogger != null) {
            iRzLogger.e("CMCC-SDK:" + str, th);
        }
    }
}
