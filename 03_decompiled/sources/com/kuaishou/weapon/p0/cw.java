package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cw {
    private static volatile cw b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6387a;

    private cw(Context context) {
        this.f6387a = context;
    }

    public static cw a(Context context) {
        if (b == null) {
            synchronized (cw.class) {
                try {
                    if (b == null) {
                        b = new cw(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(final int i) {
        try {
            h a2 = h.a(this.f6387a, "re_po_rt");
            final boolean e = a2.e("a1_p_s_p_s");
            final boolean e2 = a2.e("a1_p_s_p_s_c_b");
            if ((e || e2) && WeaponHI.as) {
                n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i2;
                        try {
                            h a3 = h.a(cw.this.f6387a, "re_po_rt");
                            if (a3.b(dd.o, 0) == 1) {
                                if (e || e2) {
                                    long a4 = dd.a(cw.this.f6387a).a(dd.bi);
                                    long currentTimeMillis = System.currentTimeMillis();
                                    long b2 = a3.b(dd.p, 8) * 3600000;
                                    int b3 = a3.b(dd.q, 0);
                                    if (a4 > 0 && currentTimeMillis - a4 < WeaponHI.ii * 3600000 && WeaponHI.isList != null) {
                                        int hours = new Date(currentTimeMillis).getHours();
                                        List<Integer> list = WeaponHI.isList;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(hours);
                                        if (list.contains(sb.toString())) {
                                            return;
                                        }
                                    }
                                    if (currentTimeMillis - a4 >= b2 || (((i2 = i) == 100 && b3 == 1) || i2 == 106)) {
                                        cn.a(cw.this.f6387a, new cg(cw.this.f6387a, i).a(ci.e), ci.e, true, true);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }
}
