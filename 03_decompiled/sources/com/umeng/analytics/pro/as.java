package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.byazt.pw.BaseConstants;
import com.huawei.openalliance.ad.views.PPSLabelView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class as {

    /* renamed from: a, reason: collision with root package name */
    private static String f11206a = "";
    private static String b = "";
    private static final String c = "hw_sc.build.platform.version";
    private static final String d = "ro.build.version.emui";
    private static final String e = "ro.build.version.magic";
    private static final String f = "ro.miui.ui.version.name";
    private static final String g = "ro.build.version.opporom";
    private static final String h = "ro.vivo.os.name";
    private static final String i = "ro.vivo.os.version";
    private static final String j = "ro.build.version.oplusrom";
    private static final String k = "ro.rom.version";

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(f11206a)) {
            e(str);
        }
        return b;
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(PPSLabelView.Code, "").toUpperCase();
    }

    private static String d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void e(String str) {
        char c2;
        try {
            String c3 = c(str);
            switch (c3.hashCode()) {
                case -1881642058:
                    if (c3.equals("REALME")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1706170181:
                    if (c3.equals("XIAOMI")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -602397472:
                    if (c3.equals("ONEPLUS")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2432928:
                    if (c3.equals(BaseConstants.ROM_OPPO_UPPER_CONSTANT)) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2634924:
                    if (c3.equals("VIVO")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 68924490:
                    if (c3.equals("HONOR")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 77852109:
                    if (c3.equals("REDMI")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2141820391:
                    if (c3.equals("HUAWEI")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    if (!a()) {
                        f11206a = "EMUI";
                        b = d(d);
                        break;
                    } else {
                        b = d(c);
                        f11206a = "HarmonyOS";
                        break;
                    }
                case 1:
                    if (!TextUtils.isEmpty(d(e))) {
                        f11206a = "MagicUI";
                        b = d(e);
                        break;
                    } else {
                        f11206a = "EMUI";
                        b = d(d);
                        break;
                    }
                case 2:
                case 3:
                    f11206a = "MIUI";
                    b = d("ro.miui.ui.version.name");
                    break;
                case 4:
                case 5:
                    f11206a = "ColorOS";
                    b = d(g);
                    break;
                case 6:
                    f11206a = "Funtouch";
                    b = d(i);
                    break;
                case 7:
                    f11206a = "HydrogenOS";
                    String d2 = d(k);
                    if (TextUtils.isEmpty(d2)) {
                        f11206a = "ColorOS";
                        d2 = d(j);
                    }
                    b = d2;
                    break;
                default:
                    f11206a = "Android";
                    b = Build.VERSION.RELEASE;
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(f11206a)) {
            e(str);
        }
        return f11206a;
    }
}
