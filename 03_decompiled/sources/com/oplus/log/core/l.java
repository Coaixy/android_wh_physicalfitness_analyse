package com.oplus.log.core;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static SimpleDateFormat f7144a = new SimpleDateFormat("yyyy-MM-dd");

    public static long a() {
        try {
            return f7144a.parse(f7144a.format(new Date(System.currentTimeMillis()))).getTime();
        } catch (Exception e) {
            if (com.oplus.log.b.c()) {
                e.printStackTrace();
            }
            return 0L;
        }
    }

    public static boolean a(String str, Class cls) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            Method declaredMethod = Runtime.getRuntime().getClass().getDeclaredMethod("loadLibrary0", ClassLoader.class, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(Runtime.getRuntime(), classLoader, str);
            return true;
        } catch (IllegalAccessException e) {
            e = e;
            if (!com.oplus.log.b.c()) {
                return false;
            }
            e.printStackTrace();
            return false;
        } catch (NoSuchMethodException e2) {
            e = e2;
            if (!com.oplus.log.b.c()) {
                return false;
            }
            e.printStackTrace();
            return false;
        } catch (InvocationTargetException e3) {
            e = e3;
            if (!com.oplus.log.b.c()) {
                return false;
            }
            e.printStackTrace();
            return false;
        } catch (Throwable th) {
            e = th;
            if (!com.oplus.log.b.c()) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }
}
