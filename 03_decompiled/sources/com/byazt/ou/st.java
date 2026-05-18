package com.byazt.ou;

import androidx.collection.SimpleArrayMap;
import androidx.fragment.app.Fragment;
import com.byazt.ip.re;
import java.lang.reflect.Field;

@com.byazt.od.st(st = {0, 1, 836, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static void st(Class cls) {
        try {
            if (Fragment.class.getName().contains("support")) {
                ((SimpleArrayMap) st(Fragment.class, "sClassMap").get(null)).put(cls.getName(), cls);
                return;
            }
            Field st = st(Fragment.class, "sClassMap");
            if (st != null) {
                ((SimpleArrayMap) st.get(null)).put(cls.getName(), cls);
                return;
            }
            Class st2 = st("androidx.fragment.app.FragmentFactory");
            if (st2 == null) {
                return;
            }
            Field st3 = st(st2, "sClassMap");
            if (st3 != null) {
                ((SimpleArrayMap) st3.get(null)).put(cls.getName(), cls);
                return;
            }
            Field st4 = st(st2, "sClassCacheMap");
            if (st4 != null) {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) st4.get(null);
                SimpleArrayMap simpleArrayMap2 = new SimpleArrayMap();
                simpleArrayMap2.put(cls.getName(), cls);
                simpleArrayMap.put(cls.getClassLoader(), simpleArrayMap2);
            }
        } catch (Exception e) {
            re.st(e);
        }
    }

    private static Field st(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    private static Class st(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
