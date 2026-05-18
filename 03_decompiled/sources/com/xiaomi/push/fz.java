package com.xiaomi.push;

import com.xiaomi.push.ag;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fz {

    /* renamed from: a, reason: collision with root package name */
    private static ag f12222a = new ag(true, 20);

    public static void a(ag.b bVar) {
        f12222a.a(bVar);
    }

    public static void a(ag.b bVar, long j) {
        f12222a.a(bVar, j);
    }

    public static void a(final Runnable runnable) {
        f12222a.a(new ag.b() { // from class: com.xiaomi.push.fz.1
            @Override // com.xiaomi.push.ag.b
            public final void b() {
                runnable.run();
            }
        });
    }
}
