package com.getui.gtc.b;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {
    public static String a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            AccessibleObject.setAccessible(declaredConstructors, true);
            Constructor<?> constructor = declaredConstructors[0];
            Method declaredMethod = cls.getDeclaredMethod("getSdkVersion", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(constructor.newInstance(null), null);
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.d(" getSdkVersion error : " + th.toString());
            return null;
        }
    }

    public static int b(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            AccessibleObject.setAccessible(declaredConstructors, true);
            Constructor<?> constructor = declaredConstructors[0];
            Method declaredMethod = cls.getDeclaredMethod("getSdkId", null);
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(constructor.newInstance(null), null)).intValue();
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.d(" getSDKId error : " + th.toString());
            return 0;
        }
    }

    public static String c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            AccessibleObject.setAccessible(declaredConstructors, true);
            Constructor<?> constructor = declaredConstructors[0];
            Method declaredMethod = cls.getDeclaredMethod("getSdkAppId", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(constructor.newInstance(null), null);
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.d(" getAppId error : " + th.toString());
            return null;
        }
    }
}
