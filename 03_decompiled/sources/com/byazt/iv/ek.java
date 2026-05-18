package com.byazt.iv;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.acse.ottn.n4;
import com.acse.ottn.p3;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public static int dm = 1;
    public static String eb = null;
    public static String ix = null;
    public static String k = null;
    public static Boolean l = null;
    public static int mi = 1;
    public static Boolean re;
    public static String st;

    public static String dm() {
        return k;
    }

    public static String eb() {
        return st;
    }

    public static boolean ix() {
        Boolean bool = l;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean k() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toUpperCase().startsWith("HONOR")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toUpperCase().startsWith("HONOR");
    }

    public static boolean l() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toUpperCase().startsWith("HUAWEI")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toUpperCase().startsWith("HUAWEI");
    }

    public static boolean lg() {
        return v() == 0 && m();
    }

    public static boolean m() {
        return sl() && st(re(), eb()) && t() == 0;
    }

    public static String mi() {
        return eb;
    }

    public static String re() {
        return ix;
    }

    public static boolean sl() {
        Boolean bool = re;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void st() {
        if (l == null) {
            if (!k() && !l()) {
                l = Boolean.FALSE;
                return;
            }
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                l = Boolean.valueOf(n4.f2076a.equals(cls.getMethod("getOsBrand", null).invoke(cls, null)));
            } catch (Throwable unused) {
                l = Boolean.FALSE;
            }
            if (st == null) {
                st = st("getApiVersion");
            }
            if (ix == null) {
                ix = st("getVersion");
            }
            if (eb == null) {
                eb = st("getReleaseType");
            }
            if (k == null) {
                k = st("getBuildVersion");
            }
            if (re == null) {
                re = Boolean.FALSE;
                try {
                    re = Boolean.valueOf("156".equals(ix("ro.config.hw_optb", "0")) && "true".equals(ix("hw_mc.pure_mode.enable", "false")));
                } catch (Exception unused2) {
                }
            }
            try {
                mi = Settings.Secure.getInt(com.byazt.hv.jf.getContext().getContentResolver(), "pure_enhanced_mode_state", 1);
            } catch (Throwable unused3) {
            }
            try {
                Class<?> cls2 = Class.forName("com.huawei.android.os.UserHandleEx");
                dm = ((Integer) cls2.getMethod("getUserId", Integer.TYPE).invoke(cls2, Integer.valueOf(Process.myUid()))).intValue();
            } catch (Throwable unused4) {
            }
        }
    }

    private static int t() {
        return dm;
    }

    public static int v() {
        return mi;
    }

    private static int ix(Context context) {
        if (context != null) {
            return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
        }
        return 1;
    }

    private static String ix(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return str2;
        } catch (Throwable unused) {
            return str2;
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

    public static boolean st(Context context) {
        return context != null && ix(context) == 0 && sl();
    }

    public static void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("pure_enhanced_mode", lg() ? 1 : 2);
            jSONObject.put("pure_enhanced_mode_enable", m() ? 1 : 2);
        } catch (Throwable unused) {
        }
    }

    private static boolean st(String str, String str2) {
        return (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !str.startsWith("3")) ? false : true;
    }
}
