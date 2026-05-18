package com.tianmu.biz.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.acse.ottn.n4;
import com.acse.ottn.p3;
import com.igexin.assist.control.xiaomi.XmSystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
    
        r0 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a() {
        /*
            boolean r0 = com.tianmu.biz.utils.a1.a()     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto Lb
            java.lang.String r0 = b()     // Catch: java.lang.Exception -> L16
            goto L18
        Lb:
            boolean r0 = com.tianmu.biz.utils.a1.d()     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto L16
            java.lang.String r0 = d()     // Catch: java.lang.Exception -> L16
            goto L18
        L16:
            java.lang.String r0 = ""
        L18:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.biz.utils.f.a():java.lang.String");
    }

    public static String b() {
        if (!a1.a()) {
            return "";
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, "ro.build.version.emui");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String c() {
        return !e() ? "" : a("hw_sc.build.platform.version", "");
    }

    public static String d() {
        if (!a1.d()) {
            return "";
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, XmSystemUtils.KEY_VERSION_MIUI);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String e(Context context) {
        if (a1.c()) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.bbk.appstore", 16384);
                if (packageInfo != null) {
                    return String.valueOf(packageInfo.versionCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static String a(Context context) {
        return a1.a() ? c(context) : a1.b() ? d(context) : a1.c() ? e(context) : "";
    }

    public static String b(Context context) {
        if (a1.a()) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 16384);
                if (packageInfo != null) {
                    return String.valueOf(packageInfo.versionCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static String c(Context context) {
        if (a1.a()) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(com.huawei.openalliance.ad.constant.x.af, 16384);
                if (packageInfo != null) {
                    return String.valueOf(packageInfo.versionCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static String d(Context context) {
        if (a1.b()) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.oppo.market", 16384);
                if (packageInfo != null) {
                    return String.valueOf(packageInfo.versionCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static boolean e() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return n4.f2076a.equalsIgnoreCase(cls.getMethod("getOsBrand", null).invoke(cls, null).toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str3 = (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, str);
            return TextUtils.isEmpty(str3) ? str2 : str3;
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }
}
