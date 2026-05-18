package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static String f2402a;

    public static synchronized boolean a(Context context, String str) {
        boolean z;
        synchronized (g.class) {
            try {
                z = PreferenceManager.getDefaultSharedPreferences(context).contains(str);
            } catch (Throwable th) {
                c.a(th);
                z = false;
            }
        }
        return z;
    }

    public static synchronized void b(Context context, String str) {
        synchronized (g.class) {
            try {
                PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }

    public static synchronized void a(com.alipay.sdk.sys.a aVar, Context context, String str, String str2) {
        synchronized (g.class) {
            try {
                String a2 = com.alipay.sdk.encrypt.e.a(a(context), str2, str);
                if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a2)) {
                    com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.c, com.alipay.sdk.app.statistic.b.A, String.format("%s,%s", str, str2));
                }
                PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a2).apply();
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }

    public static synchronized String b(com.alipay.sdk.sys.a aVar, Context context, String str, String str2) {
        String str3;
        synchronized (g.class) {
            try {
                try {
                    String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                    str3 = TextUtils.isEmpty(string) ? null : com.alipay.sdk.encrypt.e.b(a(context), string, str);
                    if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.c, com.alipay.sdk.app.statistic.b.z, String.format("%s,%s", str, string));
                    }
                } catch (Exception e) {
                    c.a(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str3;
    }

    private static String a(Context context) {
        String str;
        if (TextUtils.isEmpty(f2402a)) {
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                c.a(th);
                str = "";
            }
            f2402a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f2402a;
    }
}
