package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cv {
    private static volatile cv b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6385a;

    private cv(Context context) {
        this.f6385a = context;
    }

    public static cv a(Context context) {
        if (b == null) {
            synchronized (cv.class) {
                try {
                    if (b == null) {
                        b = new cv(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cv.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                try {
                    h a2 = h.a(cv.this.f6385a, "re_po_rt");
                    if (a2.b(dd.y, 0) == 1) {
                        long a3 = dd.a(cv.this.f6385a).a(dd.bh);
                        long currentTimeMillis = System.currentTimeMillis();
                        long b2 = a2.b(dd.z, 8) * 3600000;
                        int b3 = a2.b(dd.q, 0);
                        if (a3 > 0 && currentTimeMillis - a3 < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                            int hours = new Date(currentTimeMillis).getHours();
                            List<Integer> list = WeaponHI.isList;
                            StringBuilder sb = new StringBuilder();
                            sb.append(hours);
                            if (list.contains(sb.toString())) {
                                return;
                            }
                        }
                        if (currentTimeMillis - a3 >= b2 || (i2 = i) == 106 || (i2 == 100 && b3 == 1)) {
                            cn.a(cv.this.f6385a, new cf(cv.this.f6385a, i).a(ci.f6370a), ci.f6370a, false, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
