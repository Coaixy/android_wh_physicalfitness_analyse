package com.tianmu.biz.utils.k1;

import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: com.tianmu.biz.utils.k1.b$b, reason: collision with other inner class name */
    public static class C1046b {

        /* renamed from: a, reason: collision with root package name */
        private static final b f10389a = new b();
    }

    private b() {
    }

    public static final b a() {
        return C1046b.f10389a;
    }

    public String a(String str) {
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod(p3.f, String.class).invoke(null, str);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
