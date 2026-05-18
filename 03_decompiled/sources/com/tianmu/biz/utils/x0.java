package com.tianmu.biz.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Debug;
import android.provider.Settings;
import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.config.TianmuInitConfig;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    private static long f10401a;
    private static boolean b;
    private static long c;
    private static boolean d;
    private static long e;
    private static boolean f;
    private static long g;
    private static boolean h;

    private static boolean a() {
        return (TianmuSDK.getInstance().getContext().getApplicationInfo().flags & 2) != 0;
    }

    private static boolean b() {
        return Debug.isDebuggerConnected();
    }

    private static boolean c() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - c <= 600000) {
            return d;
        }
        boolean a2 = com.tianmu.biz.utils.k1.c.h().a(TianmuSDK.getInstance().getContext());
        d = a2;
        c = currentTimeMillis;
        return a2;
    }

    private static boolean d() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - g <= 600000) {
            return h;
        }
        boolean z = j1.b() || j1.a();
        g = currentTimeMillis;
        h = z;
        return z;
    }

    public static boolean e() {
        return com.tianmu.c.p.r.L().c() || !(h() || j() || g() || l() || c() || i() || d());
    }

    private static int f() {
        String a2 = com.tianmu.biz.utils.k1.b.a().a("ro.secure");
        return (a2 != null && "0".equals(a2)) ? 0 : 1;
    }

    private static boolean g() {
        Context context = TianmuSDK.getInstance().getContext();
        return context == null || Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
    }

    private static boolean h() {
        if (!a()) {
            if (!b()) {
                return false;
            }
        }
        return true;
    }

    private static boolean i() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - e <= 600000) {
            return f;
        }
        boolean k = f() == 0 ? true : k();
        f = k;
        e = currentTimeMillis;
        return k;
    }

    private static boolean j() {
        String property;
        String property2;
        try {
            property = System.getProperty("http.proxyHost");
            property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = "-1";
            }
        } catch (Exception unused) {
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    private static boolean k() {
        try {
            String[] strArr = new String[10];
            strArr[0] = "/sbin/su";
            strArr[1] = "/system/bin/su";
            strArr[2] = "/system/xbin/su";
            strArr[3] = "/data/local/xbin/su";
            strArr[4] = "/data/local/bin/su";
            strArr[5] = "/system/sd/xbin/su";
            strArr[6] = "/system/bin/failsafe/su";
            strArr[7] = "/data/local/su";
            strArr[8] = "/system/sbin/su";
            strArr[9] = "/vendor/bin/su";
            for (int i = 0; i < 10; i++) {
                if (new File(strArr[i]).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean l() {
        boolean z = false;
        try {
            TianmuInitConfig config = TianmuSDK.getInstance().getConfig();
            if (config == null || config.isCanUseWifiState()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - f10401a <= 300000) {
                    z = b;
                } else {
                    Context context = TianmuSDK.getInstance().getContext();
                    if (context.getPackageManager().checkPermission(com.kuaishou.weapon.p0.g.b, context.getPackageName()) == 0) {
                        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                        boolean hasTransport = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasTransport(4);
                        f10401a = currentTimeMillis;
                        b = hasTransport;
                        z = hasTransport;
                    } else {
                        b = false;
                    }
                }
            }
        } catch (Exception unused) {
            b = z;
        }
        return z;
    }

    public static boolean a(String str) {
        return "11.11".equals(str) || !(h() || j() || g() || l() || c() || i() || d());
    }
}
