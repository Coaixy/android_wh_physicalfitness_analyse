package com.opos.exoplayer.core.c.c;

import com.opos.exoplayer.core.c.c.a;
import com.opos.exoplayer.core.c.j;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.m;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class d implements a.b {

    /* renamed from: a, reason: collision with root package name */
    private final long f7625a;
    private final int b;
    private final long c;
    private final long d;
    private final long[] e;

    private d(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private long a(int i) {
        return (this.c * i) / 100;
    }

    @Override // com.opos.exoplayer.core.c.l
    public long b() {
        return this.c;
    }

    private d(long j, int i, long j2, long j3, long[] jArr) {
        this.f7625a = j;
        this.b = i;
        this.c = j2;
        this.d = j3;
        this.e = jArr;
    }

    @Override // com.opos.exoplayer.core.c.c.a.b
    public long a(long j) {
        long j2 = j - this.f7625a;
        if (!a() || j2 <= this.b) {
            return 0L;
        }
        double d = (j2 * 256.0d) / this.d;
        int a2 = y.a(this.e, (long) d, true, true);
        long a3 = a(a2);
        long j3 = this.e[a2];
        int i = a2 + 1;
        long a4 = a(i);
        return a3 + Math.round((j3 == (a2 == 99 ? 256L : this.e[i]) ? 0.0d : (d - j3) / (r8 - j3)) * (a4 - a3));
    }

    @Override // com.opos.exoplayer.core.c.l
    public l.a b(long j) {
        if (!a()) {
            return new l.a(new m(0L, this.f7625a + this.b));
        }
        long a2 = y.a(j, 0L, this.c);
        double d = (a2 * 100.0d) / this.c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = this.e[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : r3[i + 1]) - d3));
            }
        }
        return new l.a(new m(a2, this.f7625a + y.a(Math.round((d2 / 256.0d) * this.d), this.b, this.d - 1)));
    }

    public static d a(long j, long j2, j jVar, p pVar) {
        int u;
        int i = jVar.g;
        int i2 = jVar.d;
        int o = pVar.o();
        if ((o & 1) != 1 || (u = pVar.u()) == 0) {
            return null;
        }
        long d = y.d(u, i * 1000000, i2);
        if ((o & 6) != 6) {
            return new d(j2, jVar.c, d);
        }
        long u2 = pVar.u();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = pVar.g();
        }
        if (j != -1) {
            long j3 = j2 + u2;
            if (j != j3) {
                com.opos.cmn.an.f.a.c("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new d(j2, jVar.c, d, u2, jArr);
    }

    @Override // com.opos.exoplayer.core.c.l
    public boolean a() {
        return this.e != null;
    }
}
