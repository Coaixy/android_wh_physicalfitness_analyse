package com.opos.exoplayer.core.c.d;

import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f7644a = {y.f("isom"), y.f("iso2"), y.f("iso3"), y.f("iso4"), y.f("iso5"), y.f("iso6"), y.f("avc1"), y.f("hvc1"), y.f("hev1"), y.f("mp41"), y.f("mp42"), y.f("3g2a"), y.f("3g2b"), y.f("3gr6"), y.f("3gs6"), y.f("3ge6"), y.f("3gg6"), y.f("M4V "), y.f("M4A "), y.f("f4v "), y.f("kddi"), y.f("M4VP"), y.f("qt  "), y.f("MSNV")};

    private static boolean a(int i) {
        if ((i >>> 8) == y.f("3gp")) {
            return true;
        }
        for (int i2 : f7644a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(com.opos.exoplayer.core.c.f fVar) {
        return a(fVar, false);
    }

    public static boolean a(com.opos.exoplayer.core.c.f fVar) {
        return a(fVar, true);
    }

    private static boolean a(com.opos.exoplayer.core.c.f fVar, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        long d = fVar.d();
        long j = -1;
        if (d == -1 || d > 4096) {
            d = 4096;
        }
        int i2 = (int) d;
        p pVar = new p(64);
        int i3 = 0;
        boolean z4 = false;
        while (i3 < i2) {
            pVar.a(8);
            fVar.c(pVar.f7840a, 0, 8);
            long m = pVar.m();
            int o = pVar.o();
            if (m == 1) {
                fVar.c(pVar.f7840a, 8, 8);
                pVar.b(16);
                i = 16;
                m = pVar.w();
            } else {
                if (m == 0) {
                    long d2 = fVar.d();
                    if (d2 != j) {
                        m = 8 + (d2 - fVar.c());
                    }
                }
                i = 8;
            }
            long j2 = i;
            if (m < j2) {
                return false;
            }
            i3 += i;
            if (o != g.B) {
                if (o == g.K || o == g.M) {
                    z2 = true;
                    z3 = true;
                    break;
                }
                if ((i3 + m) - j2 >= i2) {
                    break;
                }
                int i4 = (int) (m - j2);
                i3 += i4;
                if (o == g.f7635a) {
                    if (i4 < 8) {
                        return false;
                    }
                    pVar.a(i4);
                    fVar.c(pVar.f7840a, 0, i4);
                    int i5 = i4 / 4;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            break;
                        }
                        if (i6 == 1) {
                            pVar.d(4);
                        } else if (a(pVar.o())) {
                            z4 = true;
                            break;
                        }
                        i6++;
                    }
                    if (!z4) {
                        return false;
                    }
                } else if (i4 != 0) {
                    fVar.c(i4);
                }
                j = -1;
            }
        }
        z2 = true;
        z3 = false;
        if (z4 && z == z3) {
            return z2;
        }
        return false;
    }
}
