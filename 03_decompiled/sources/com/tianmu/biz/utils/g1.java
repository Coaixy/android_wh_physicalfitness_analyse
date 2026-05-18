package com.tianmu.biz.utils;

import android.os.Build;
import android.text.TextUtils;
import com.igexin.assist.control.xiaomi.XmSystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g1 {

    /* renamed from: a, reason: collision with root package name */
    private static String f10384a;
    private static String b;

    public static String a() {
        if (b == null) {
            a("");
        }
        return b;
    }

    private static String b(String str) {
        return p0.a(str, null);
    }

    private static boolean a(String str) {
        String str2;
        String str3 = "unknown";
        try {
            str2 = f10384a;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str2 != null) {
            return str2.equals(str);
        }
        String b2 = b(XmSystemUtils.KEY_VERSION_MIUI);
        b = b2;
        if (TextUtils.isEmpty(b2)) {
            String b3 = b("ro.build.version.emui");
            b = b3;
            if (TextUtils.isEmpty(b3)) {
                String b4 = b("ro.build.version.opporom");
                b = b4;
                if (TextUtils.isEmpty(b4)) {
                    String b5 = b("ro.vivo.os.version");
                    b = b5;
                    if (TextUtils.isEmpty(b5)) {
                        String str4 = Build.DISPLAY;
                        b = str4;
                        if (str4 != null && str4.toUpperCase().contains("FLYME")) {
                            f10384a = "FLYME";
                            String str5 = f10384a;
                            return str5 == null && str5.equals(str);
                        }
                        b = "unknown";
                    } else {
                        str3 = "FUNTOUCH";
                    }
                } else {
                    str3 = "COLOROS";
                }
            } else {
                str3 = "EMUI";
            }
        } else {
            str3 = "MIUI";
        }
        f10384a = str3;
        String str52 = f10384a;
        if (str52 == null) {
        }
    }
}
