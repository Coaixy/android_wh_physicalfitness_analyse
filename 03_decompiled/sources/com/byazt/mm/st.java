package com.byazt.mm;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1770, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    private st() {
    }

    public static st st() {
        if (ix.st != null) {
            return ix.st;
        }
        synchronized (st.class) {
            try {
                if (ix.st != null) {
                    return ix.st;
                }
                st stVar = new st();
                ix.st = stVar;
                return stVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.byazt.bi.st st(com.byazt.bi.st stVar) {
        try {
            Class<?> cls = stVar.getClass();
            return (cls.isAnnotationPresent(com.byazt.bu.ix.class) && !"SINGLETON".equals(((com.byazt.bu.ix) cls.getAnnotation(com.byazt.bu.ix.class)).st())) ? (com.byazt.bi.st) cls.newInstance() : stVar;
        } catch (Throwable unused) {
            return stVar;
        }
    }

    public void st(Object obj, Map<String, Object> map) {
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls.isAnnotationPresent(com.byazt.bu.ix.class)) {
            st(obj, map, cls);
        }
    }

    private static void st(Object obj, Map<String, Object> map, Class<?> cls) {
        com.byazt.bu.st stVar;
        for (Field field : st(cls)) {
            if (field != null && field.isAnnotationPresent(com.byazt.bu.st.class) && (stVar = (com.byazt.bu.st) field.getAnnotation(com.byazt.bu.st.class)) != null) {
                field.setAccessible(true);
                String st = stVar.st();
                if (TextUtils.isEmpty(st)) {
                    st = com.byazt.hz.st.st(field.getName(), true);
                }
                if (!TextUtils.isEmpty(st)) {
                    com.byazt.iu.ix.st(obj, map, field, st);
                }
            }
        }
    }

    public static Field[] st(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            arrayList.addAll(new ArrayList(Arrays.asList(cls.getDeclaredFields())));
            cls = cls.getSuperclass();
        }
        return (Field[]) arrayList.toArray(new Field[arrayList.size()]);
    }
}
