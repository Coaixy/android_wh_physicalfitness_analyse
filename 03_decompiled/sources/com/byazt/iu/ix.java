package com.byazt.iu;

import com.byazt.jn.dm;
import com.byazt.jn.eb;
import com.byazt.jn.k;
import com.byazt.jn.l;
import com.byazt.jn.mi;
import com.byazt.jn.re;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2288, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final Map<Class, st> st;

    static {
        HashMap hashMap = new HashMap();
        st = hashMap;
        re reVar = new re();
        dm dmVar = new dm();
        mi miVar = new mi();
        com.byazt.jn.ix ixVar = new com.byazt.jn.ix();
        k kVar = new k();
        eb ebVar = new eb();
        com.byazt.jn.st stVar = new com.byazt.jn.st();
        l lVar = new l();
        hashMap.put(Integer.class, reVar);
        hashMap.put(Integer.TYPE, reVar);
        hashMap.put(Short.class, dmVar);
        hashMap.put(Short.TYPE, dmVar);
        hashMap.put(Long.class, miVar);
        hashMap.put(Long.TYPE, miVar);
        hashMap.put(Byte.class, ixVar);
        hashMap.put(Byte.TYPE, ixVar);
        hashMap.put(Double.class, kVar);
        hashMap.put(Double.TYPE, kVar);
        hashMap.put(Float.class, ebVar);
        hashMap.put(Float.TYPE, ebVar);
        hashMap.put(Boolean.class, stVar);
        hashMap.put(Boolean.TYPE, stVar);
        hashMap.put(Character.class, lVar);
        hashMap.put(Character.TYPE, lVar);
    }

    public static void st(Object obj, Field field, Object obj2) {
        Object st2;
        if (field == null || obj2 == null) {
            return;
        }
        Class<?> type = field.getType();
        try {
            st2 = type.getConstructor(null).newInstance(obj2);
        } catch (Throwable unused) {
            st2 = st(type, obj2);
        }
        try {
            field.setAccessible(true);
            field.set(obj, st2);
        } catch (Throwable unused2) {
        }
    }

    public static void st(Object obj, Map<String, Object> map, Field field, String str) {
        Object obj2;
        if (field == null || (obj2 = map.get(str)) == null) {
            return;
        }
        field.setAccessible(true);
        try {
            field.set(obj, obj2);
        } catch (Throwable unused) {
            st(obj, field, obj2);
        }
    }

    public static Object st(Class cls, Object obj) {
        String valueOf = String.valueOf(obj);
        if (String.class.equals(cls)) {
            return valueOf;
        }
        st stVar = st.get(cls);
        return stVar == null ? obj : stVar.st(cls, valueOf);
    }
}
