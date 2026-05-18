package com.qq.e.comm.managers.plugin;

import com.tencent.bugly.crashreport.CrashReport;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static Method f9827a = null;
    private static boolean b = false;

    private static void a(Throwable th) throws Throwable {
        if (b) {
            return;
        }
        if (f9827a == null) {
            Method declaredMethod = CrashReport.class.getDeclaredMethod("postCatchedException", Throwable.class);
            f9827a = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        f9827a.invoke(null, th);
    }

    public static void a(Throwable th, String str) {
        try {
            a(new Exception("插件错误：" + str, th));
        } catch (Throwable unused) {
            b = true;
        }
    }
}
