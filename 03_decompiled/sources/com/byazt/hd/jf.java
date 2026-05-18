package com.byazt.hd;

import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 874, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class jf {
    public static Method ix;
    public static Object st;

    static {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
            Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
            ix = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
            st = method.invoke(null, null);
        } catch (Throwable th) {
            ax.ix("Reflection", "reflect bootstrap failed:", th);
        }
    }

    public static boolean st(String... strArr) {
        Method method;
        Object obj = st;
        if (obj != null && (method = ix) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean st() {
        return st("L");
    }
}
