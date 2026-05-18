package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2401a = "pref_trade_token";
    public static final String b = ";";
    public static final String c = "result={";
    public static final String d = "}";
    public static final String e = "trade_token=\"";
    public static final String f = "\"";
    public static final String g = "trade_token=";

    public static void a(com.alipay.sdk.sys.a aVar, Context context, String str) {
        try {
            String a2 = a(str);
            c.a(com.alipay.sdk.cons.a.x, "trade token: " + a2);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            g.a(aVar, context, f2401a, a2);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.C, th);
            c.a(th);
        }
    }

    public static String a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(";");
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(c) && split[i].endsWith(d)) {
                String[] split2 = split[i].substring(8, r3.length() - 1).split("&");
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    }
                    if (split2[i2].startsWith(e) && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, r1.length() - 1);
                        break;
                    }
                    if (split2[i2].startsWith(g)) {
                        str2 = split2[i2].substring(12);
                        break;
                    }
                    i2++;
                }
            }
        }
        return str2;
    }

    public static String a(com.alipay.sdk.sys.a aVar, Context context) {
        String b2 = g.b(aVar, context, f2401a, "");
        c.a(com.alipay.sdk.cons.a.x, "get trade token: " + b2);
        return b2;
    }
}
