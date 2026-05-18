package com.igexin.push.g;

import android.content.Context;
import com.igexin.assist.control.stp.ManufacturePushManager;
import com.igexin.assist.sdk.AssistPushConsts;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6284a = "com.igexin.assist.control.stp.ManufacturePushManager";

    public static boolean a(Context context) {
        try {
            Method declaredMethod = Class.forName(f6284a).getDeclaredMethod("checkDevice", Context.class);
            declaredMethod.setAccessible(true);
            boolean booleanValue = ((Boolean) declaredMethod.invoke(null, context)).booleanValue();
            com.igexin.c.a.c.a.b(ManufacturePushManager.TAG, "isSupportStp: ".concat(String.valueOf(booleanValue)));
            return booleanValue;
        } catch (Exception e) {
            e.getMessage();
            try {
                Class<?> cls = Class.forName(f6284a);
                Object newInstance = cls.getConstructor(Context.class).newInstance(context);
                Method declaredMethod2 = cls.getDeclaredMethod("isSupport", null);
                declaredMethod2.setAccessible(true);
                com.igexin.c.a.c.a.b(ManufacturePushManager.TAG, "isSupportStp: ".concat(String.valueOf(((Boolean) declaredMethod2.invoke(newInstance, null)).booleanValue())));
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public static boolean a(Context context, String str) {
        String concat = AssistPushConsts.LOG_TAG.concat(String.valueOf(str));
        boolean z = false;
        try {
            Class<?> cls = Class.forName("com.igexin.assist.control." + str + ".ManufacturePushManager");
            Object newInstance = cls.getConstructor(Context.class).newInstance(context);
            Field declaredField = cls.getDeclaredField("context");
            boolean isAccessible = declaredField.isAccessible();
            declaredField.setAccessible(true);
            declaredField.set(newInstance, context);
            declaredField.setAccessible(isAccessible);
            z = ((Boolean) cls.getDeclaredMethod("isSupport", null).invoke(newInstance, null)).booleanValue();
            com.igexin.c.a.c.a.e.a(concat, "isSupport " + str + " = " + z);
            return z;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.e.a(concat, "class non-existent  " + th.getMessage());
            return z;
        }
    }
}
