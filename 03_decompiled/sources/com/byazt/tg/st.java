package com.byazt.tg;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 149, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Map<String, Field> st = new HashMap();

    private static String ix(Class<?> cls, String str) {
        return cls.toString() + "#" + str;
    }

    public static Field st(Class<?> cls, String str) {
        Field field;
        String ix = ix(cls, str);
        synchronized (st) {
            field = st.get(ix);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                synchronized (st) {
                    continue;
                    st.put(ix, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Object st(Field field, Object obj) throws IllegalAccessException {
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        return field.get(obj);
    }

    public static Object st(Object obj, String str) throws IllegalAccessException {
        Field st2 = st(obj.getClass(), str);
        if (st2 != null) {
            return st(st2, obj);
        }
        return null;
    }
}
