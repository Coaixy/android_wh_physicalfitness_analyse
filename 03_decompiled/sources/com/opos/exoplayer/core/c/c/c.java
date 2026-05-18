package com.opos.exoplayer.core.c.c;

import com.opos.exoplayer.core.c.c.a;
import com.opos.exoplayer.core.c.j;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.m;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c implements a.b {

    /* renamed from: a, reason: collision with root package name */
    private final long[] f7624a;
    private final long[] b;
    private final long c;

    private c(long[] jArr, long[] jArr2, long j) {
        this.f7624a = jArr;
        this.b = jArr2;
        this.c = j;
    }

    @Override // com.opos.exoplayer.core.c.c.a.b
    public long a(long j) {
        return this.f7624a[y.a(this.b, j, true, true)];
    }

    @Override // com.opos.exoplayer.core.c.l
    public long b() {
        return this.c;
    }

    public static c a(long j, long j2, j jVar, p pVar) {
        int g;
        pVar.d(10);
        int o = pVar.o();
        if (o <= 0) {
            return null;
        }
        int i = jVar.d;
        long d = y.d(o, (i >= 32000 ? 1152 : 576) * 1000000, i);
        int h = pVar.h();
        int h2 = pVar.h();
        int h3 = pVar.h();
        pVar.d(2);
        long j3 = j2 + jVar.c;
        long[] jArr = new long[h];
        long[] jArr2 = new long[h];
        int i2 = 0;
        long j4 = j2;
        while (i2 < h) {
            long j5 = j3;
            long j6 = d;
            jArr[i2] = (i2 * d) / h;
            jArr2[i2] = Math.max(j4, j5);
            if (h3 == 1) {
                g = pVar.g();
            } else if (h3 == 2) {
                g = pVar.h();
            } else if (h3 == 3) {
                g = pVar.k();
            } else {
                if (h3 != 4) {
                    return null;
                }
                g = pVar.u();
            }
            j4 += g * h2;
            i2++;
            j3 = j5;
            d = j6;
        }
        long j7 = d;
        if (j != -1 && j != j4) {
            com.opos.cmn.an.f.a.c("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new c(jArr, jArr2, j7);
    }

    @Override // com.opos.exoplayer.core.c.l
    public l.a b(long j) {
        int a2 = y.a(this.f7624a, j, true, true);
        m mVar = new m(this.f7624a[a2], this.b[a2]);
        if (mVar.b < j) {
            long[] jArr = this.f7624a;
            if (a2 != jArr.length - 1) {
                int i = a2 + 1;
                return new l.a(mVar, new m(jArr[i], this.b[i]));
            }
        }
        return new l.a(mVar);
    }

    @Override // com.opos.exoplayer.core.c.l
    public boolean a() {
        return true;
    }
}
