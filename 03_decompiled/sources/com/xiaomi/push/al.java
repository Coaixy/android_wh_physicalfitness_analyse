package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class al {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f12047a = false;

    private static void a(Class<?> cls, Context context) {
        if (f12047a) {
            return;
        }
        try {
            f12047a = true;
            cls.getDeclaredMethod("InitEntry", Context.class).invoke(cls, context);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m131a("mdid:load lib error ".concat(String.valueOf(th)));
        }
    }

    public static boolean a(Context context) {
        try {
            Class<?> a2 = s.a(context, "com.bun.miitmdid.core.JLibrary");
            if (a2 == null) {
                return false;
            }
            a(a2, context);
            return true;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m131a("mdid:check error ".concat(String.valueOf(th)));
            return false;
        }
    }
}
