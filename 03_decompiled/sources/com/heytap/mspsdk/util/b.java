package com.heytap.mspsdk.util;

import android.os.Build;
import com.heytap.mspsdk.log.MspLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f4914a = -1;

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean b() {
        return c() >= 34;
    }

    public static int c() {
        int i;
        if (f4914a != -1) {
            return f4914a;
        }
        try {
            Class<?> cls = Class.forName(d());
            i = ((Integer) cls.getDeclaredMethod(e(), null).invoke(cls, null)).intValue();
        } catch (Exception e) {
            MspLog.e("ColorOSVersionUtils", e);
            i = 0;
        }
        MspLog.e("ColorOSVersionUtils", d() + "#" + e() + ":" + i);
        f4914a = i;
        return i;
    }

    private static String d() {
        return a() ? "com.oplus.os.OplusBuild" : "com.color.os.ColorBuild";
    }

    private static String e() {
        return a() ? "getOplusOSVERSION" : "getColorOSVERSION";
    }
}
