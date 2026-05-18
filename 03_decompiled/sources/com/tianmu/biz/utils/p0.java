package com.tianmu.biz.utils;

import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p0 {
    public static String a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }
}
