package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.framework.common.BundleUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static Context f12297a;

    /* renamed from: a, reason: collision with other field name */
    private static String f892a;

    public static int a() {
        try {
            Class<?> a2 = a(null, "miui.os.Build");
            if (a2.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return a2.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    private static String b() {
        String a2 = q.a("ro.build.version.emui", "");
        f892a = a2;
        return a2;
    }

    private static String c() {
        String a2 = q.a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(a2) && !a2.startsWith("ColorOS_")) {
            f892a = "ColorOS_".concat(a2);
        }
        return f892a;
    }

    private static String d() {
        String a2 = q.a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(a2) && !a2.startsWith("FuntouchOS_")) {
            f892a = "FuntouchOS_".concat(a2);
        }
        return f892a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Context m720a() {
        return f12297a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m724b() {
        try {
            return a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(Boolean.FALSE);
        } catch (ClassNotFoundException unused) {
            com.xiaomi.channel.commonutils.logger.b.d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    public static Class<?> a(Context context, String str) {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (Throwable unused) {
            }
        }
        try {
            return Class.forName(str);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m131a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), th.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", th);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized String m721a() {
        synchronized (s.class) {
            try {
                String str = f892a;
                if (str != null) {
                    return str;
                }
                String e = j.e();
                if (a() <= 0) {
                    String b = b();
                    if (TextUtils.isEmpty(b)) {
                        b = c();
                        if (TextUtils.isEmpty(b)) {
                            b = d();
                            if (TextUtils.isEmpty(b)) {
                                e = String.valueOf(q.a(SystemUtils.PRODUCT_BRAND, "Android") + BundleUtil.UNDERLINE_TAG + e);
                            }
                        }
                    }
                    e = b;
                }
                f892a = e;
                return e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context) {
        f12297a = context.getApplicationContext();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m722a() {
        return TextUtils.equals((String) ax.a("android.os.SystemProperties", p3.f, "sys.boot_completed"), "1");
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m723a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }
}
