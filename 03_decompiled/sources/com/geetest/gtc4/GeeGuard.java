package com.geetest.gtc4;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class GeeGuard {

    public interface CallbackHandler {
        void onCompletion(Integer num, GeeGuardReceipt geeGuardReceipt);
    }

    public static GeeGuardReceipt fetchReceipt(Context context, String str) {
        return v3.f4531a.a(context, str);
    }

    @Deprecated
    public static String getData(Context context, GeeGuardConfiguration geeGuardConfiguration) {
        return Core.getData(context.getApplicationContext(), geeGuardConfiguration);
    }

    public static boolean getLogEnabled() {
        return p3.f4499a;
    }

    public static String getVersion() {
        return "2.7.1.1";
    }

    public static void register(Context context, String str) {
        v3.f4531a.a(context, str, (String) null, (CallbackHandler) null);
    }

    public static void setLogEnabled(boolean z) {
        p3.f4499a = z;
    }

    public static void submitReceipt(Context context, String str, int i, CallbackHandler callbackHandler) {
        v3.f4531a.b(context, str, i, callbackHandler);
    }

    @Deprecated
    public static GeeGuardReceipt fetchReceipt(Context context, String str, String str2) {
        return r3.a(context, str, str2);
    }

    public static void register(Context context, String str, CallbackHandler callbackHandler) {
        v3.f4531a.a(context, str, (String) null, callbackHandler);
    }

    public static void submitReceipt(Context context, String str, CallbackHandler callbackHandler) {
        v3.f4531a.b(context, str, 5000, callbackHandler);
    }

    public static void register(Context context, String str, String str2) {
        v3.f4531a.a(context, str, str2, (CallbackHandler) null);
    }

    @Deprecated
    public static void submitReceipt(Context context, String str, String str2, int i, CallbackHandler callbackHandler) {
        r3.a(context, str, str2, i, "https://riskct.geetest.com/g2/api/v1/client_report", callbackHandler);
    }

    @Deprecated
    public static void submitReceipt(Context context, String str, String str2, CallbackHandler callbackHandler) {
        r3.a(context, str, str2, 5000, "https://riskct.geetest.com/g2/api/v1/client_report", callbackHandler);
    }
}
