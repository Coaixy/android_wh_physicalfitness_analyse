package com.oplus.instant.router.g;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f7108a = false;

    public static void a() {
        f7108a = true;
    }

    public static void b(String str, String str2) {
    }

    public static void c(String str, String str2) {
        Log.e(str, str2);
    }

    public static void a(String str, String str2) {
    }

    public static void a(String str, String str2, Throwable th) {
        String str3;
        StringBuilder sb;
        String message;
        if (th != null) {
            if (f7108a) {
                sb = new StringBuilder();
                sb.append(str2);
                sb.append("##Throwable##");
                message = Log.getStackTraceString(th);
            } else {
                sb = new StringBuilder();
                sb.append(str2);
                message = th.getMessage();
            }
            sb.append(message);
            str3 = null;
        } else {
            str3 = "throwable is null";
        }
        c(str, str2 + str3);
    }

    public static void a(String str, Throwable th) {
        a(str, "", th);
    }
}
