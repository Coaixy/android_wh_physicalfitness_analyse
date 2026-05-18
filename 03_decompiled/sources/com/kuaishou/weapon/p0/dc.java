package com.kuaishou.weapon.p0;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dc {
    private static volatile dc b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6402a;

    private dc(Context context) {
        this.f6402a = context;
    }

    public static dc a(Context context) {
        if (b == null) {
            synchronized (dc.class) {
                try {
                    if (b == null) {
                        b = new dc(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.dc.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.a(dc.this.f6402a, "re_po_rt").b(dd.B, 0) == 1) {
                        long a2 = dd.a(dc.this.f6402a).a(dd.bn);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - a2 >= r1.b(dd.E, 2) * 3600000 || i == 106) {
                            try {
                                String a3 = new cm(dc.this.f6402a).a(ci.i);
                                int intValue = Integer.valueOf(ci.i).intValue();
                                if (a3 != null && a3.length() > 10) {
                                    new ba(dc.this.f6402a, a3, intValue).a("1000");
                                }
                            } catch (Throwable unused) {
                            }
                            dd.a(dc.this.f6402a).a(dd.bn, currentTimeMillis);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }
}
