package com.xiaomi.push;

import android.os.Build;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static long f12289a;

    /* renamed from: a, reason: collision with other field name */
    private static String f880a;

    public static synchronized String a() {
        synchronized (k.class) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                if (Math.abs(currentTimeMillis - f12289a) > 86400000) {
                    f12289a = currentTimeMillis;
                    f880a = Build.MODEL;
                }
                String str = f880a;
                return str == null ? "" : str;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
