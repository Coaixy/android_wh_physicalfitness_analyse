package com.opos.exoplayer.core.c.d;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.d.g;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.metadata.Metadata;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements com.opos.exoplayer.core.c.e, com.opos.exoplayer.core.c.l {

    /* renamed from: a, reason: collision with root package name */
    public static final com.opos.exoplayer.core.c.h f7630a = new a();
    private static final int b = y.f("qt  ");
    private final int c;
    private final p d;
    private final p e;
    private final p f;
    private final Stack<g.a> g;
    private int h;
    private int i;
    private long j;
    private int k;
    private p l;
    private int m;
    private int n;
    private int o;
    private com.opos.exoplayer.core.c.g p;
    private b[] q;
    private long[][] r;
    private int s;
    private long t;
    private boolean u;

    public static class a implements com.opos.exoplayer.core.c.h {
        @Override // com.opos.exoplayer.core.c.h
        public com.opos.exoplayer.core.c.e[] a() {
            return new com.opos.exoplayer.core.c.e[]{new c()};
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final e f7631a;
        public final m b;
        public final n c;
        public int d;

        public b(e eVar, m mVar, n nVar) {
            this.f7631a = eVar;
            this.b = mVar;
            this.c = nVar;
        }
    }

    public c() {
        this(0);
    }

    private static int a(m mVar, long j) {
        int a2 = mVar.a(j);
        return a2 == -1 ? mVar.b(j) : a2;
    }

    private int c(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            b[] bVarArr = this.q;
            if (i3 >= bVarArr.length) {
                break;
            }
            b bVar = bVarArr[i3];
            int i4 = bVar.d;
            m mVar = bVar.b;
            if (i4 != mVar.f7646a) {
                long j5 = mVar.b[i4];
                long j6 = this.r[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j4 = j7;
                    i = i3;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i2 = i3;
                    j2 = j6;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i : i2;
    }

    private void d() {
        this.h = 0;
        this.k = 0;
    }

    @Override // com.opos.exoplayer.core.c.l
    public long b() {
        return this.t;
    }

    public c(int i) {
        this.c = i;
        this.f = new p(16);
        this.g = new Stack<>();
        this.d = new p(com.opos.exoplayer.core.i.n.f7836a);
        this.e = new p(4);
        this.m = -1;
    }

    private int c(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        long c = fVar.c();
        if (this.m == -1) {
            int c2 = c(c);
            this.m = c2;
            if (c2 == -1) {
                return -1;
            }
        }
        b bVar = this.q[this.m];
        n nVar = bVar.c;
        int i = bVar.d;
        m mVar = bVar.b;
        long j = mVar.b[i];
        int i2 = mVar.c[i];
        long j2 = (j - c) + this.n;
        if (j2 < 0 || j2 >= 262144) {
            kVar.f7699a = j;
            return 1;
        }
        if (bVar.f7631a.g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        fVar.b((int) j2);
        int i3 = bVar.f7631a.j;
        if (i3 == 0) {
            while (true) {
                int i4 = this.n;
                if (i4 >= i2) {
                    break;
                }
                int a2 = nVar.a(fVar, i2 - i4, false);
                this.n += a2;
                this.o -= a2;
            }
        } else {
            byte[] bArr = this.e.f7840a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i5 = 4 - i3;
            while (this.n < i2) {
                int i6 = this.o;
                if (i6 == 0) {
                    fVar.b(this.e.f7840a, i5, i3);
                    this.e.c(0);
                    this.o = this.e.u();
                    this.d.c(0);
                    nVar.a(this.d, 4);
                    this.n += 4;
                    i2 += i5;
                } else {
                    int a3 = nVar.a(fVar, i6, false);
                    this.n += a3;
                    this.o -= a3;
                }
            }
        }
        int i7 = i2;
        m mVar2 = bVar.b;
        nVar.a(mVar2.e[i], mVar2.f[i], i7, 0, null);
        bVar.d++;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        return 0;
    }

    private void d(long j) {
        for (b bVar : this.q) {
            m mVar = bVar.b;
            int a2 = mVar.a(j);
            if (a2 == -1) {
                a2 = mVar.b(j);
            }
            bVar.d = a2;
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public int a(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        while (true) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return c(fVar, kVar);
                    }
                    throw new IllegalStateException();
                }
                if (b(fVar, kVar)) {
                    return 1;
                }
            } else if (!b(fVar)) {
                return -1;
            }
        }
    }

    @Override // com.opos.exoplayer.core.c.l
    public l.a b(long j) {
        long j2;
        long j3;
        int b2;
        b[] bVarArr = this.q;
        if (bVarArr.length == 0) {
            return new l.a(com.opos.exoplayer.core.c.m.f7702a);
        }
        int i = this.s;
        long j4 = -1;
        if (i != -1) {
            m mVar = bVarArr[i].b;
            int a2 = a(mVar, j);
            if (a2 == -1) {
                return new l.a(com.opos.exoplayer.core.c.m.f7702a);
            }
            long j5 = mVar.e[a2];
            j2 = mVar.b[a2];
            if (j5 >= j || a2 >= mVar.f7646a - 1 || (b2 = mVar.b(j)) == -1 || b2 == a2) {
                j3 = -9223372036854775807L;
            } else {
                j3 = mVar.e[b2];
                j4 = mVar.b[b2];
            }
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            b[] bVarArr2 = this.q;
            if (i2 >= bVarArr2.length) {
                break;
            }
            if (i2 != this.s) {
                m mVar2 = bVarArr2[i2].b;
                long a3 = a(mVar2, j, j2);
                if (j3 != -9223372036854775807L) {
                    j4 = a(mVar2, j3, j4);
                }
                j2 = a3;
            }
            i2++;
        }
        com.opos.exoplayer.core.c.m mVar3 = new com.opos.exoplayer.core.c.m(j, j2);
        return j3 == -9223372036854775807L ? new l.a(mVar3) : new l.a(mVar3, new com.opos.exoplayer.core.c.m(j3, j4));
    }

    private static long a(m mVar, long j, long j2) {
        int a2 = a(mVar, j);
        return a2 == -1 ? j2 : Math.min(mVar.b[a2], j2);
    }

    private static boolean b(int i) {
        return i == g.B || i == g.D || i == g.E || i == g.F || i == g.G || i == g.P;
    }

    @Override // com.opos.exoplayer.core.c.e
    public void c() {
    }

    private void a(long j) {
        while (!this.g.isEmpty() && this.g.peek().aP == j) {
            g.a pop = this.g.pop();
            if (pop.aO == g.B) {
                a(pop);
                this.g.clear();
                this.h = 2;
            } else if (!this.g.isEmpty()) {
                this.g.peek().a(pop);
            }
        }
        if (this.h != 2) {
            d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(com.opos.exoplayer.core.c.f r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.d.c.b(com.opos.exoplayer.core.c.f):boolean");
    }

    private boolean b(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        boolean z;
        long j = this.j - this.k;
        long c = fVar.c() + j;
        p pVar = this.l;
        if (pVar != null) {
            fVar.b(pVar.f7840a, this.k, (int) j);
            if (this.i == g.f7635a) {
                this.u = a(this.l);
            } else if (!this.g.isEmpty()) {
                this.g.peek().a(new g.b(this.i, this.l));
            }
        } else {
            if (j >= 262144) {
                kVar.f7699a = fVar.c() + j;
                z = true;
                a(c);
                return (z || this.h == 2) ? false : true;
            }
            fVar.b((int) j);
        }
        z = false;
        a(c);
        if (z) {
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(long j, long j2) {
        this.g.clear();
        this.k = 0;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        if (j == 0) {
            d();
        } else if (this.q != null) {
            d(j2);
        }
    }

    private void a(g.a aVar) {
        Metadata metadata;
        ArrayList arrayList = new ArrayList();
        com.opos.exoplayer.core.c.i iVar = new com.opos.exoplayer.core.c.i();
        g.b d = aVar.d(g.az);
        if (d != null) {
            metadata = h.a(d, this.u);
            if (metadata != null) {
                iVar.a(metadata);
            }
        } else {
            metadata = null;
        }
        long j = -9223372036854775807L;
        int i = -1;
        for (int i2 = 0; i2 < aVar.aR.size(); i2++) {
            g.a aVar2 = aVar.aR.get(i2);
            if (aVar2.aO == g.D) {
                e a2 = h.a(aVar2, aVar.d(g.C), -9223372036854775807L, (DrmInitData) null, (this.c & 1) != 0, this.u);
                if (a2 != null) {
                    m a3 = h.a(a2, aVar2.e(g.E).e(g.F).e(g.G), iVar);
                    if (a3.f7646a != 0) {
                        b bVar = new b(a2, a3, this.p.a(i2, a2.b));
                        Format a4 = a2.f.a(a3.d + 30);
                        if (a2.b == 1) {
                            if (iVar.a()) {
                                a4 = a4.a(iVar.b, iVar.c);
                            }
                            if (metadata != null) {
                                a4 = a4.a(metadata);
                            }
                        }
                        bVar.c.a(a4);
                        long j2 = a2.e;
                        if (j2 == -9223372036854775807L) {
                            j2 = a3.g;
                        }
                        j = Math.max(j, j2);
                        if (a2.b == 2 && i == -1) {
                            i = arrayList.size();
                        }
                        arrayList.add(bVar);
                    }
                }
            }
        }
        this.s = i;
        this.t = j;
        b[] bVarArr = (b[]) arrayList.toArray(new b[arrayList.size()]);
        this.q = bVarArr;
        this.r = a(bVarArr);
        this.p.a();
        this.p.a(this);
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(com.opos.exoplayer.core.c.g gVar) {
        this.p = gVar;
    }

    @Override // com.opos.exoplayer.core.c.l
    public boolean a() {
        return true;
    }

    private static boolean a(int i) {
        return i == g.R || i == g.C || i == g.S || i == g.T || i == g.al || i == g.am || i == g.an || i == g.Q || i == g.ao || i == g.ap || i == g.aq || i == g.ar || i == g.as || i == g.O || i == g.f7635a || i == g.az;
    }

    @Override // com.opos.exoplayer.core.c.e
    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        return k.b(fVar);
    }

    private static boolean a(p pVar) {
        pVar.c(8);
        if (pVar.o() == b) {
            return true;
        }
        pVar.d(4);
        while (pVar.b() > 0) {
            if (pVar.o() == b) {
                return true;
            }
        }
        return false;
    }

    private static long[][] a(b[] bVarArr) {
        long[][] jArr = new long[bVarArr.length][];
        int[] iArr = new int[bVarArr.length];
        long[] jArr2 = new long[bVarArr.length];
        boolean[] zArr = new boolean[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            jArr[i] = new long[bVarArr[i].b.f7646a];
            jArr2[i] = bVarArr[i].b.e[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < bVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < bVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            m mVar = bVarArr[i3].b;
            j += mVar.c[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = mVar.e[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }
}
