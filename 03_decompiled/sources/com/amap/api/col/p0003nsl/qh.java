package com.amap.api.col.p0003nsl;

import android.os.SystemClock;
import com.amap.api.col.p0003nsl.qk;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qh extends qg {
    public qh() {
        super(2048);
    }

    private static void b(List<rr> list) {
        for (rr rrVar : list) {
            rrVar.g = rg.b(rrVar.f3129a);
        }
    }

    public final byte[] a(rq rqVar, qk.a aVar, long j, List<rr> list) {
        List<rk> list2;
        super.a();
        try {
            int a2 = a(rqVar);
            int i = -1;
            int a3 = (aVar == null || (list2 = aVar.f) == null || list2.size() <= 0) ? -1 : a(aVar);
            if (list != null && list.size() > 0) {
                i = a(j, list);
            }
            qp.a(this.f3112a);
            qp.a(this.f3112a, a2);
            if (a3 > 0) {
                qp.c(this.f3112a, a3);
            }
            if (i > 0) {
                qp.b(this.f3112a, i);
            }
            this.f3112a.c(qp.b(this.f3112a));
            return this.f3112a.c();
        } catch (Throwable th) {
            ru.a(th);
            return null;
        }
    }

    private int a(rq rqVar) {
        return qw.a(this.f3112a, rqVar.c, rqVar.k, (int) (rqVar.e * 1000000.0d), (int) (rqVar.d * 1000000.0d), (int) rqVar.f, (int) rqVar.i, (int) rqVar.g, (short) rqVar.h, rqVar.l);
    }

    private int a(qk.a aVar) {
        int i;
        int i2;
        int i3;
        byte b;
        int i4;
        int a2;
        byte b2;
        int a3;
        int a4;
        a(aVar.f);
        int size = aVar.f.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            rk rkVar = aVar.f.get(i5);
            if (rkVar instanceof rm) {
                rm rmVar = (rm) rkVar;
                if (!rmVar.i) {
                    a4 = qx.a(this.f3112a, rmVar.j, rmVar.k, rmVar.c, rmVar.l);
                } else {
                    a4 = qx.a(this.f3112a, rmVar.b(), rmVar.c(), rmVar.j, rmVar.k, rmVar.c, rmVar.m, rmVar.n, rmVar.d, rmVar.l);
                }
                i4 = a4;
                i3 = -1;
                b = 1;
            } else {
                if (rkVar instanceof rn) {
                    rn rnVar = (rn) rkVar;
                    a2 = qy.a(this.f3112a, rnVar.b(), rnVar.c(), rnVar.j, rnVar.k, rnVar.l, rnVar.c, rnVar.m, rnVar.d);
                    b2 = 3;
                } else if (rkVar instanceof rl) {
                    rl rlVar = (rl) rkVar;
                    if (!rlVar.i) {
                        a3 = qr.a(this.f3112a, rlVar.j, rlVar.k, rlVar.l, rlVar.m, rlVar.n, rlVar.c);
                    } else {
                        a3 = qr.a(this.f3112a, rlVar.j, rlVar.k, rlVar.l, rlVar.m, rlVar.n, rlVar.c, rlVar.d);
                    }
                    i4 = a3;
                    b = 2;
                    i3 = -1;
                } else if (rkVar instanceof ro) {
                    ro roVar = (ro) rkVar;
                    a2 = rb.a(this.f3112a, roVar.b(), roVar.c(), roVar.j, roVar.k, roVar.l, roVar.c, roVar.m, roVar.d);
                    b2 = 4;
                } else {
                    i3 = -1;
                    b = 0;
                    i4 = -1;
                }
                b = b2;
                i4 = a2;
                i3 = -1;
            }
            if (i4 == i3) {
                return i3;
            }
            iArr[i5] = qu.a(this.f3112a, rkVar.h ? (byte) 1 : (byte) 0, rkVar.i ? (byte) 1 : (byte) 0, (short) rkVar.g, b, i4);
        }
        int a5 = this.f3112a.a(aVar.b);
        int a6 = qs.a(this.f3112a, iArr);
        int size2 = aVar.g.size();
        int[] iArr2 = new int[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            rk rkVar2 = aVar.g.get(i6);
            long elapsedRealtime = (SystemClock.elapsedRealtime() - rkVar2.e) / 1000;
            if (elapsedRealtime > 32767 || elapsedRealtime < 0) {
                elapsedRealtime = 32767;
            }
            if (rkVar2 instanceof rm) {
                rm rmVar2 = (rm) rkVar2;
                i = ra.a(this.f3112a, rmVar2.j, rmVar2.k, (short) elapsedRealtime);
            } else if (rkVar2 instanceof rn) {
                rn rnVar2 = (rn) rkVar2;
                i = ra.a(this.f3112a, rnVar2.j, rnVar2.k, (short) elapsedRealtime);
            } else {
                if (rkVar2 instanceof rl) {
                    rl rlVar2 = (rl) rkVar2;
                    i = qz.a(this.f3112a, rlVar2.j, rlVar2.k, rlVar2.l, (short) elapsedRealtime);
                    i2 = 2;
                } else if (rkVar2 instanceof ro) {
                    ro roVar2 = (ro) rkVar2;
                    i = ra.a(this.f3112a, roVar2.j, roVar2.k, (short) elapsedRealtime);
                } else {
                    i = 0;
                    i2 = 0;
                }
                iArr2[i6] = qt.a(this.f3112a, (byte) i2, i);
            }
            i2 = 1;
            iArr2[i6] = qt.a(this.f3112a, (byte) i2, i);
        }
        return qs.a(this.f3112a, a5, aVar.f3114a, a6, qs.b(this.f3112a, iArr2));
    }

    private int a(long j, List<rr> list) {
        b(list);
        int size = list.size();
        if (size <= 0) {
            return -1;
        }
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            rr rrVar = list.get(i);
            int a2 = this.f3112a.a(rrVar.b);
            long j2 = rrVar.f3129a;
            iArr[i] = rd.a(this.f3112a, j2 == j && j2 != -1, j2, (short) rrVar.c, a2, rrVar.g, (short) rrVar.d);
        }
        return rc.a(this.f3112a, rc.a(this.f3112a, iArr));
    }

    private static void a(List<rk> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (rk rkVar : list) {
            if (rkVar instanceof rm) {
                rm rmVar = (rm) rkVar;
                rkVar.g = rg.a(rg.a(rmVar.j, rmVar.k));
            } else if (rkVar instanceof rn) {
                rn rnVar = (rn) rkVar;
                rkVar.g = rg.a(rg.a(rnVar.j, rnVar.k));
            } else if (rkVar instanceof ro) {
                ro roVar = (ro) rkVar;
                rkVar.g = rg.a(rg.a(roVar.j, roVar.k));
            } else if (rkVar instanceof rl) {
                rl rlVar = (rl) rkVar;
                rkVar.g = rg.a(rg.a(rlVar.k, rlVar.l));
            }
        }
    }
}
