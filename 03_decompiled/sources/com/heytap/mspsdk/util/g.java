package com.heytap.mspsdk.util;

import android.annotation.SuppressLint;
import com.acse.ottn.p3;
import com.heytap.mspsdk.log.MspLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static Class<?> f4916a;

    @SuppressLint({"PrivateApi"})
    private static Class<?> a() {
        try {
            return Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException e) {
            MspLog.w("SystemPropertyReflect", e.getMessage());
            return null;
        }
    }

    private static boolean b() {
        if (f4916a != null) {
            return true;
        }
        Class<?> a2 = a();
        f4916a = a2;
        return a2 != null;
    }

    public static String a(String str, String str2) {
        if (!b()) {
            return str2;
        }
        try {
            return (String) f4916a.getMethod(p3.f, String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            MspLog.w("SystemPropertyReflect", th.getMessage());
            return str2;
        }
    }
}
