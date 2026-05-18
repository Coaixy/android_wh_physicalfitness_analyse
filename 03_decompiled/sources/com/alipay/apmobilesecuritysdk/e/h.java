package com.alipay.apmobilesecuritysdk.e;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static String f2335a = "";

    public static long a(Context context) {
        String a2 = com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "update_time_interval");
        if (!com.alipay.security.mobile.module.a.a.b(a2)) {
            return 86400000L;
        }
        try {
            return Long.parseLong(a2);
        } catch (Exception unused) {
            return 86400000L;
        }
    }

    public static String b(Context context) {
        return com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "last_apdid_env");
    }

    public static void c(Context context, String str) {
        a(context, "last_apdid_env", str);
    }

    public static String d(Context context) {
        return com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "dynamic_key");
    }

    public static String e(Context context) {
        return com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "apse_degrade");
    }

    public static String f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (h.class) {
            try {
                if (com.alipay.security.mobile.module.a.a.a(f2335a)) {
                    String a2 = com.alipay.security.mobile.module.c.e.a(context, "alipay_vkey_random", "random", "");
                    f2335a = a2;
                    if (com.alipay.security.mobile.module.a.a.a(a2)) {
                        String a3 = com.alipay.security.mobile.module.a.a.b.a(UUID.randomUUID().toString());
                        f2335a = a3;
                        if (a3 != null && (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) != null) {
                            edit.putString("random", a3);
                            edit.commit();
                        }
                    }
                }
                str = f2335a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static void g(Context context, String str) {
        a(context, "apse_degrade", str);
    }

    public static long h(Context context, String str) {
        try {
            String a2 = com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "vkey_valid" + str);
            if (com.alipay.security.mobile.module.a.a.a(a2)) {
                return 0L;
            }
            return Long.parseLong(a2);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static void a(Context context, String str) {
        a(context, "update_time_interval", str);
    }

    public static void b(Context context, String str) {
        a(context, "last_machine_boot_time", str);
    }

    public static boolean c(Context context) {
        String a2 = com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "log_switch");
        return a2 != null && "1".equals(a2);
    }

    public static void d(Context context, String str) {
        a(context, "agent_switch", str);
    }

    public static void e(Context context, String str) {
        a(context, "dynamic_key", str);
    }

    public static void f(Context context, String str) {
        a(context, "webrtc_url", str);
    }

    public static void a(Context context, String str, long j) {
        com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    private static void a(Context context, String str, String str2) {
        com.alipay.security.mobile.module.c.a.a(context, "vkeyid_settings", str, str2);
    }

    public static void a(Context context, boolean z) {
        a(context, "log_switch", z ? "1" : "0");
    }
}
