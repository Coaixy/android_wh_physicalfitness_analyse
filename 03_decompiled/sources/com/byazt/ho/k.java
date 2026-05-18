package com.byazt.ho;

import android.content.Context;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 296, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static Boolean eb;
    public static String ix;
    public static String k;
    public static String l;
    public static String st;

    public static boolean eb() {
        if (eb == null) {
            eb = Boolean.FALSE;
            try {
                eb = Boolean.valueOf("156".equals(st("ro.config.hw_optb", "0")) && "true".equals(st("hw_mc.pure_mode.enable", "false")));
            } catch (Exception unused) {
            }
        }
        return eb.booleanValue();
    }

    public static boolean ix(Context context) {
        return context != null && k(context) == 0 && re();
    }

    public static String k() {
        if (k == null) {
            k = st("getBuildVersion");
        }
        return k;
    }

    public static String l() {
        if (l == null) {
            l = st("getReleaseType");
        }
        return l;
    }

    public static String mi() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return (String) cls.getMethod("getOsBrand", null).invoke(cls, null);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean re() {
        return eb() && ix(ix(), st()) && st(Process.myUid()) == 0;
    }

    public static boolean st(Context context) {
        return context != null && l(context) == 0 && eb();
    }

    public static String ix() {
        if (ix == null) {
            ix = st("getVersion");
        }
        return ix;
    }

    public static String st() {
        if (st == null) {
            st = st("getApiVersion");
        }
        return st;
    }

    public static int k(Context context) {
        return (context == null || Settings.Secure.getInt(context.getContentResolver(), "pure_enhanced_mode_state", 1) != 0) ? 1 : 0;
    }

    public static int l(Context context) {
        if (context == null) {
            return 1;
        }
        if (ix(ix(), st())) {
            return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 1) == 0 ? 0 : 1;
        }
        return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
    }

    private static boolean ix(String str, String str2) {
        return !TextUtils.isEmpty(str2) && str.startsWith("3");
    }

    private static String st(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, "unknown");
        } catch (Throwable unused) {
            return str2;
        }
    }

    private static int st(int i) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.UserHandleEx");
            return ((Integer) cls.getMethod("getUserId", Integer.TYPE).invoke(cls, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            ax.st(th);
            return 1;
        }
    }

    private static String st(String str) {
        try {
            Class<?> cls = Class.forName("ohos.system.version.SystemVersion");
            return cls.getMethod(str, null).invoke(cls, null).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
