package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cx {
    private static volatile cx b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6389a;

    private cx(Context context) {
        this.f6389a = context;
    }

    public static cx a(Context context) {
        if (b == null) {
            synchronized (cx.class) {
                try {
                    if (b == null) {
                        b = new cx(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cx.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.a(cx.this.f6389a, "re_po_rt").b(dd.G, 1) == 1) {
                        long a2 = dd.a(cx.this.f6389a).a(dd.bm);
                        long currentTimeMillis = System.currentTimeMillis();
                        long b2 = r0.b(dd.I, 12) * 3600000;
                        if (a2 > 0 && currentTimeMillis - a2 < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                            int hours = new Date(currentTimeMillis).getHours();
                            List<Integer> list = WeaponHI.isList;
                            StringBuilder sb = new StringBuilder();
                            sb.append(hours);
                            if (list.contains(sb.toString())) {
                                return;
                            }
                        }
                        if (currentTimeMillis - a2 >= b2 || i == 106) {
                            cn.a(cx.this.f6389a, new ch(cx.this.f6389a).a(ci.h), ci.h, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
