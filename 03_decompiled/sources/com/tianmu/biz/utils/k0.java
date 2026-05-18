package com.tianmu.biz.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import com.hihonor.adsdk.base.c;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    private static String f10387a = null;
    private static String b = null;
    private static long c = 600000;
    private static long d;
    private static String[] e = {"com.taobao.taobao", "com.xunmeng.pinduoduo", "com.jingdong.app.mall", "com.tmall.wireless", "com.sankuai.meituan", "com.sankuai.meituan.takeoutnew", "com.taobao.idlefish", "com.smile.gifmaker", "com.taobao.live", "com.ss.android.ugc.aweme", "com.taobao.litetao", c.q.hnadsb, "me.ele", "com.achievo.vipshop", "com.autonavi.minimap"};
    private static volatile JSONArray f;

    public static JSONArray a(Context context) {
        JSONArray jSONArray;
        if (!com.tianmu.c.p.r.L().A()) {
            if (f == null) {
                jSONArray = new JSONArray();
                f = jSONArray;
            }
            return f;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - d > b()) {
            d = currentTimeMillis;
            f = new JSONArray();
            List<String> c2 = c();
            if (!c2.isEmpty()) {
                try {
                    for (String str : c2) {
                        if (a(context, str)) {
                            f.put(str);
                        }
                    }
                } catch (Exception unused) {
                }
                f();
            }
        } else if (f == null) {
            jSONArray = new JSONArray();
            f = jSONArray;
        }
        return f;
        a();
        return f;
    }

    private static long b() {
        long e2 = com.tianmu.c.p.r.L().e();
        if (e2 >= c) {
            c = e2;
        }
        return c;
    }

    public static String c(Context context) {
        if (f10387a == null && context != null) {
            f10387a = context.getPackageName();
        }
        return f10387a;
    }

    private static List<String> d() {
        return Arrays.asList(e);
    }

    public static boolean e() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void f() {
        if (f == null || f.length() <= 0) {
            a();
        } else {
            s0.a().d("KEY_INSTALL_APPS", f.toString());
            s0.a().a("KEY_INSTALL_APPS_SAVE_TIME_MILLIS", System.currentTimeMillis());
        }
    }

    public static void a() {
        s0.a().d("KEY_INSTALL_APPS", "");
    }

    public static String b(Context context) {
        if (b == null && context != null) {
            try {
                b = context.getPackageManager().getPackageInfo(c(context), 0).versionName;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return b;
    }

    private static List<String> c() {
        List<String> f2 = com.tianmu.c.p.r.L().f();
        return (f2 == null || f2.isEmpty()) ? d() : f2;
    }

    private static boolean a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }
}
