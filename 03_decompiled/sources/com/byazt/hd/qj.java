package com.byazt.hd;

import android.text.TextUtils;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 874, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class qj {
    public static Method st(String str, String str2, Class<?>... clsArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Class<?> st = st(str);
            if (st != null) {
                return st.getMethod(str2, clsArr);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> st(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, st());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, qj.class.getClassLoader());
        }
    }

    private static ClassLoader st() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? qj.class.getClassLoader() : contextClassLoader;
    }
}
