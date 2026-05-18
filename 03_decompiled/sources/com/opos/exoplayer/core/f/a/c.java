package com.opos.exoplayer.core.f.a;

import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static final int f7749a = y.f("GA94");
    private static final int b = y.f("DTG1");

    private static int a(p pVar) {
        int i = 0;
        while (pVar.b() != 0) {
            int g = pVar.g();
            i += g;
            if (g != 255) {
                return i;
            }
        }
        return -1;
    }

    public static void a(long j, p pVar, n[] nVarArr) {
        while (pVar.b() > 1) {
            int a2 = a(pVar);
            int a3 = a(pVar);
            int d = pVar.d() + a3;
            if (a3 == -1 || a3 > pVar.b()) {
                com.opos.cmn.an.f.a.c("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                d = pVar.c();
            } else if (a2 == 4 && a3 >= 8) {
                int g = pVar.g();
                int h = pVar.h();
                int o = h == 49 ? pVar.o() : 0;
                int g2 = pVar.g();
                if (h == 47) {
                    pVar.d(1);
                }
                boolean z = g == 181 && (h == 49 || h == 47) && g2 == 3;
                if (h == 49) {
                    z &= o == f7749a || o == b;
                }
                if (z) {
                    int g3 = pVar.g() & 31;
                    pVar.d(1);
                    int i = g3 * 3;
                    int d2 = pVar.d();
                    for (n nVar : nVarArr) {
                        pVar.c(d2);
                        nVar.a(pVar, i);
                        nVar.a(j, 1, i, 0, null);
                    }
                }
            }
            pVar.c(d);
        }
    }
}
