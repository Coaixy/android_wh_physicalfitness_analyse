package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class db {
    private static volatile db b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6400a;

    private db(Context context) {
        this.f6400a = context;
    }

    public static db a(Context context) {
        if (b == null) {
            synchronized (db.class) {
                try {
                    if (b == null) {
                        b = new db(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.db.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.a(db.this.f6400a, "re_po_rt").b(dd.aC, 1) == 1) {
                        long a2 = dd.a(db.this.f6400a).a();
                        long currentTimeMillis = System.currentTimeMillis();
                        long b2 = r0.b(dd.aE, 8) * 3600000;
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
                            cn.a(db.this.f6400a, new cl(db.this.f6400a, i).a(ci.c), ci.c, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
