package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class co {

    /* renamed from: a, reason: collision with root package name */
    private static int f12111a = -1;

    /* renamed from: a, reason: collision with other field name */
    private static cs f242a;

    /* renamed from: a, reason: collision with other field name */
    private static String f243a;

    private static int a(Context context) {
        try {
            aw m227a = av.m227a();
            if (m227a == null) {
                b(null);
                return -1;
            }
            if (m227a.a() == 0) {
                String m239b = m227a.m239b();
                b((TextUtils.isEmpty(m239b) || "UNKNOWN".equalsIgnoreCase(m239b)) ? null : "M-".concat(String.valueOf(m239b)));
                return 0;
            }
            if (m227a.a() != 1 && m227a.a() != 6) {
                b(null);
                return -1;
            }
            b("WIFI-ID-UNKNOWN");
            return 1;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("DisconnectStatsHelper getNetType occurred error: " + e.getMessage());
            b(null);
            return -1;
        }
    }

    public static void b(Context context, fb fbVar) {
        cs csVar = f242a;
        if (csVar != null) {
            fbVar.b(csVar);
            f242a = null;
            a("stopStats");
        }
    }

    private static synchronized String a() {
        String str;
        synchronized (co.class) {
            str = f243a;
        }
        return str;
    }

    private static synchronized void b(String str) {
        synchronized (co.class) {
            try {
                if ("WIFI-ID-UNKNOWN".equals(str)) {
                    String str2 = f243a;
                    if (str2 != null) {
                        if (!str2.startsWith("W-")) {
                        }
                    }
                    f243a = null;
                } else {
                    f243a = str;
                }
                a("updateNetId new networkId = " + str + ", finally netId = " + f243a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m324a(Context context) {
        String str;
        if (m325a(context)) {
            long currentTimeMillis = System.currentTimeMillis();
            f12111a = a(context);
            cr.a(context, currentTimeMillis);
            str = "onReconnection connectedNetworkType = " + f12111a;
        } else {
            str = "onReconnection shouldSampling = false";
        }
        a(str);
    }

    public static void a(Context context, fb fbVar) {
        if (m325a(context)) {
            if (f242a == null) {
                f242a = new cs(context);
            }
            fbVar.a(f242a);
            a("startStats");
        }
    }

    public static void a(Context context, String str) {
        if (!m325a(context)) {
            a("onWifiChanged shouldSampling = false");
            return;
        }
        a("onWifiChanged wifiDigest = ".concat(String.valueOf(str)));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b("W-".concat(String.valueOf(str)));
    }

    public static void a(Context context, String str, int i) {
        String str2;
        if (m325a(context)) {
            cr.a(context, str, av.b(context), System.currentTimeMillis(), i, com.xiaomi.push.service.m.a(context).m810b(), a(context), a(), f12111a);
            str2 = "onDisconnection";
        } else {
            str2 = "onDisconnection shouldSampling = false";
        }
        a(str2);
    }

    public static void a(String str) {
        cl.a("Push-DiscntStats", str);
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m325a(Context context) {
        return cl.a(context);
    }
}
