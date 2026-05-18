package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cz {
    private static volatile cz b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6395a;

    private cz(Context context) {
        this.f6395a = context;
    }

    public static cz a(Context context) {
        if (b == null) {
            synchronized (cz.class) {
                try {
                    if (b == null) {
                        b = new cz(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i, final int i2) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cz.1
            @Override // java.lang.Runnable
            public void run() {
                long j;
                int i3;
                try {
                    h a2 = h.a(cz.this.f6395a, "re_po_rt");
                    if (a2.b(dd.P, 1) == 1) {
                        long a3 = dd.a(cz.this.f6395a).a(dd.bj);
                        long currentTimeMillis = System.currentTimeMillis();
                        long b2 = a2.b(dd.R, 1) * 3600000;
                        long b3 = a2.b(dd.S, 5) * 60000;
                        int b4 = a2.b(dd.T, 0);
                        if (a3 > 0) {
                            j = a3;
                            if (currentTimeMillis - a3 < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                                int hours = new Date(currentTimeMillis).getHours();
                                List<Integer> list = WeaponHI.isList;
                                StringBuilder sb = new StringBuilder();
                                sb.append(hours);
                                if (list.contains(sb.toString())) {
                                    return;
                                }
                            }
                        } else {
                            j = a3;
                        }
                        long j2 = currentTimeMillis - j;
                        if (j2 >= b2 || (((i3 = i) == 100 && b4 == 1) || i3 == 106 || (i3 != 100 && i3 > 0 && j2 >= b3))) {
                            cn.a(cz.this.f6395a, new cj(cz.this.f6395a, i, i2).a(ci.d), ci.d, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
