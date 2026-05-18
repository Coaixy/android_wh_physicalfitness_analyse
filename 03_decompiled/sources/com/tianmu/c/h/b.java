package com.tianmu.c.h;

import com.tianmu.biz.utils.f0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f10639a;

    public static void a() {
        synchronized (b.class) {
            try {
                f10639a++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(com.tianmu.c.h.c.a aVar) {
        synchronized (b.class) {
            try {
                f10639a--;
                if (f10639a <= 0) {
                    if (aVar != null) {
                        f0.d(String.format("zero instances, closing helper %s", aVar));
                        aVar.close();
                    }
                    if (f10639a < 0) {
                        f0.d(String.format("too many calls to release helper, instance count = %s", Integer.valueOf(f10639a)));
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
