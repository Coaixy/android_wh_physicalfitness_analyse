package com.geetest.core;

import android.content.Context;
import com.geetest.core.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class GeeGuard {

    public interface CallbackHandler {
        void onCompletion(Integer num, GeeGuardReceipt geeGuardReceipt);
    }

    public static GeeGuardReceipt fetchReceipt(Context context, String str) {
        e eVar = e.a.f4290a;
        String str2 = eVar.f4289a;
        if (str2 == null || str2.isEmpty()) {
            return null;
        }
        return c.a(context, eVar.f4289a, str);
    }

    @Deprecated
    public static String getData(Context context, GeeGuardConfiguration geeGuardConfiguration) {
        return Core.getData(context.getApplicationContext(), geeGuardConfiguration);
    }

    public static boolean getLogEnabled() {
        return a.f4269a;
    }

    public static String getVersion() {
        return "2.6.1";
    }

    public static void register(Context context, String str) {
        e.a.f4290a.a(context, str, (String) null, (CallbackHandler) null);
    }

    public static void setLogEnabled(boolean z) {
        a.f4269a = z;
    }

    public static void submitReceipt(Context context, String str, int i, CallbackHandler callbackHandler) {
        e.a.f4290a.b(context, str, i, callbackHandler);
    }

    public static void register(Context context, String str, CallbackHandler callbackHandler) {
        e.a.f4290a.a(context, str, (String) null, callbackHandler);
    }

    public static void submitReceipt(Context context, String str, CallbackHandler callbackHandler) {
        e.a.f4290a.b(context, str, 5000, callbackHandler);
    }

    public static void register(Context context, String str, String str2) {
        e.a.f4290a.a(context, str, str2, (CallbackHandler) null);
    }

    @Deprecated
    public static void submitReceipt(Context context, String str, String str2, int i, CallbackHandler callbackHandler) {
        c.a(context, str, str2, i, "https://riskct.geetest.com/g2/api/v1/client_report", callbackHandler);
    }

    @Deprecated
    public static GeeGuardReceipt fetchReceipt(Context context, String str, String str2) {
        return c.a(context, str, str2);
    }

    @Deprecated
    public static void submitReceipt(Context context, String str, String str2, CallbackHandler callbackHandler) {
        c.a(context, str, str2, 5000, "https://riskct.geetest.com/g2/api/v1/client_report", callbackHandler);
    }
}
