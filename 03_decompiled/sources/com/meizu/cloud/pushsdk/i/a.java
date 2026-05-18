package com.meizu.cloud.pushsdk.i;

import com.acse.ottn.p3;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {
    public static String a(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(p3.f, String.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, str);
            if (invoke != null) {
                return invoke.toString();
            }
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("PropertiesUtils", "getSystemProperties error, " + e.getMessage());
        }
        return null;
    }
}
