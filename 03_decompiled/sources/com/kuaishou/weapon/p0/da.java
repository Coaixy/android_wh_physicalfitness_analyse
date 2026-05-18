package com.kuaishou.weapon.p0;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class da {
    private static volatile da b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6398a;

    private da(Context context) {
        this.f6398a = context;
    }

    public static da a(Context context) {
        if (b == null) {
            synchronized (da.class) {
                try {
                    if (b == null) {
                        b = new da(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.da.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h a2 = h.a(da.this.f6398a, "re_po_rt");
                    if (a2.b(dd.ap, 1) == 1) {
                        long a3 = dd.a(da.this.f6398a).a(dd.bl);
                        long currentTimeMillis = System.currentTimeMillis();
                        int b2 = a2.b(dd.as, 0);
                        long j = currentTimeMillis - a3;
                        if (j >= a2.b(dd.ar, 6) * 3600000 || (i == 100 && b2 == 1 && j >= 14400000)) {
                            ce.a(da.this.f6398a, new bu(da.this.f6398a, i, false).a(ci.f), ci.f, true);
                            dd.a(da.this.f6398a).a(dd.bl, currentTimeMillis);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
