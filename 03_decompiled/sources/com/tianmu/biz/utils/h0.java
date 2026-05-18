package com.tianmu.biz.utils;

import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.byazt.pw.BaseConstants;
import com.igexin.assist.control.xiaomi.XmSystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class h0 {
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r1) {
        /*
            boolean r1 = e()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto La
            java.lang.String r1 = "com.hihonor.appmarket"
            goto L82
        La:
            boolean r1 = f()     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto L7e
            boolean r1 = b()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L18
            goto L7e
        L18:
            boolean r1 = m()     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto L72
            boolean r1 = l()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L25
            goto L72
        L25:
            boolean r1 = o()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L2e
            java.lang.String r1 = "com.bbk.appstore"
            goto L82
        L2e:
            boolean r1 = p()     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto L6f
            boolean r1 = i()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L3b
            goto L6f
        L3b:
            boolean r1 = c()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L44
            java.lang.String r1 = "cn.hisense.hiphone.appstore"
            goto L82
        L44:
            boolean r1 = k()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L4d
            java.lang.String r1 = "cn.nubia.neostore"
            goto L82
        L4d:
            boolean r1 = g()     // Catch: java.lang.Throwable -> L81
            if (r1 != 0) goto L6c
            boolean r1 = j()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L5a
            goto L6c
        L5a:
            boolean r1 = h()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L63
            java.lang.String r1 = "com.meizu.mstore"
            goto L82
        L63:
            boolean r1 = a()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L81
            java.lang.String r1 = "com.blackshark.market"
            goto L82
        L6c:
            java.lang.String r1 = "com.lenovo.leos.appstore"
            goto L82
        L6f:
            java.lang.String r1 = "com.xiaomi.market"
            goto L82
        L72:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L81
            r0 = 29
            if (r1 >= r0) goto L7b
            java.lang.String r1 = "com.oppo.market"
            goto L82
        L7b:
            java.lang.String r1 = "com.heytap.market"
            goto L82
        L7e:
            java.lang.String r1 = "com.huawei.appmarket"
            goto L82
        L81:
            r1 = 0
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.biz.utils.h0.a(android.content.Context):java.lang.String");
    }

    public static boolean b() {
        return !TextUtils.isEmpty(a("ro.build.version.emui", ""));
    }

    public static boolean c() {
        return Build.MANUFACTURER.equalsIgnoreCase("HISENSE") || Build.BRAND.equalsIgnoreCase("HISENSE");
    }

    public static boolean d() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "Harmony".equalsIgnoreCase(cls.getMethod("getOsBrand", null).invoke(cls, null).toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean e() {
        return Build.MANUFACTURER.equalsIgnoreCase("HONOR") && !d();
    }

    public static boolean f() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase("HONOR") && !str.equalsIgnoreCase("HINOVA") && !str.equalsIgnoreCase("NZONE")) {
                return false;
            }
        }
        return true;
    }

    public static boolean g() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("LENOVO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("LENOVO") && !str.equalsIgnoreCase("ZUK")) {
                return false;
            }
        }
        return true;
    }

    public static boolean h() {
        return Build.MANUFACTURER.equalsIgnoreCase("MEIZU") || Build.BRAND.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME");
    }

    public static boolean i() {
        return !TextUtils.isEmpty(a(XmSystemUtils.KEY_VERSION_MIUI, ""));
    }

    public static boolean j() {
        return Build.MANUFACTURER.equalsIgnoreCase("MOTOLORA") || Build.BRAND.equalsIgnoreCase("MOTOLORA");
    }

    public static boolean k() {
        return Build.MANUFACTURER.equalsIgnoreCase("NUBIA") || Build.BRAND.equalsIgnoreCase("NUBIA");
    }

    public static boolean l() {
        return Build.MANUFACTURER.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS");
    }

    public static boolean m() {
        if (!Build.MANUFACTURER.equalsIgnoreCase(BaseConstants.ROM_OPPO_UPPER_CONSTANT)) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase(BaseConstants.ROM_OPPO_UPPER_CONSTANT) && !str.equalsIgnoreCase("REALME") && TextUtils.isEmpty(a("ro.build.version.opporom", ""))) {
                return false;
            }
        }
        return true;
    }

    public static boolean n() {
        return Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }

    public static boolean o() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(a("ro.vivo.os.version", ""));
    }

    public static boolean p() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
        }
        return true;
    }

    public static String a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    public static boolean a() {
        return Build.MANUFACTURER.equalsIgnoreCase("BLACKSHARK") || Build.BRAND.equalsIgnoreCase("BLACKSHARK");
    }
}
