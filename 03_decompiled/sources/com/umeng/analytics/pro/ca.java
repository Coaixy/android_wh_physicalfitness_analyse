package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ca {
    public static bz a(Class<? extends bz> cls, int i) {
        try {
            return (bz) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
