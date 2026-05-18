package com.opos.exoplayer.core.c.d;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.d.g;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.w;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.o;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.opos.exoplayer.core.c.e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.opos.exoplayer.core.c.h f7627a = new a();
    private static final int b = y.f("seig");
    private static final byte[] c = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final Format d = Format.a((String) null, MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE);
    private int A;
    private long B;
    private long C;
    private c D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private com.opos.exoplayer.core.c.g I;
    private n[] J;
    private n[] K;
    private boolean L;
    private final int e;
    private final e f;
    private final List<Format> g;
    private final DrmInitData h;
    private final SparseArray<c> i;
    private final p j;
    private final p k;
    private final p l;
    private final p m;
    private final p n;
    private final w o;
    private final p p;
    private final byte[] q;
    private final Stack<g.a> r;
    private final ArrayDeque<C0884b> s;

    @Nullable
    private final n t;
    private int u;
    private int v;
    private long w;
    private int x;
    private p y;
    private long z;

    public static class a implements com.opos.exoplayer.core.c.h {
        @Override // com.opos.exoplayer.core.c.h
        public com.opos.exoplayer.core.c.e[] a() {
            return new com.opos.exoplayer.core.c.e[]{new b()};
        }
    }

    /* renamed from: com.opos.exoplayer.core.c.d.b$b, reason: collision with other inner class name */
    public static final class C0884b {

        /* renamed from: a, reason: collision with root package name */
        public final long f7628a;
        public final int b;

        public C0884b(long j, int i) {
            this.f7628a = j;
            this.b = i;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final l f7629a = new l();
        public final n b;
        public e c;
        public i d;
        public int e;
        public int f;
        public int g;

        public c(n nVar) {
            this.b = nVar;
        }

        public void a() {
            this.f7629a.a();
            this.e = 0;
            this.g = 0;
            this.f = 0;
        }

        public void a(e eVar, i iVar) {
            this.c = (e) com.opos.exoplayer.core.i.a.a(eVar);
            this.d = (i) com.opos.exoplayer.core.i.a.a(iVar);
            this.b.a(eVar.f);
            a();
        }

        public void a(DrmInitData drmInitData) {
            f a2 = this.c.a(this.f7629a.f7645a.f7642a);
            this.b.a(this.c.f.a(drmInitData.a(a2 != null ? a2.b : null)));
        }
    }

    public b() {
        this(0);
    }

    private int a(c cVar) {
        p pVar;
        l lVar = cVar.f7629a;
        int i = lVar.f7645a.f7642a;
        f fVar = lVar.o;
        if (fVar == null) {
            fVar = cVar.c.a(i);
        }
        int i2 = fVar.d;
        if (i2 != 0) {
            pVar = lVar.q;
        } else {
            byte[] bArr = fVar.e;
            this.n.a(bArr, bArr.length);
            pVar = this.n;
            i2 = bArr.length;
        }
        boolean z = lVar.n[cVar.e];
        p pVar2 = this.m;
        pVar2.f7840a[0] = (byte) ((z ? 128 : 0) | i2);
        pVar2.c(0);
        n nVar = cVar.b;
        nVar.a(this.m, 1);
        nVar.a(pVar, i2);
        if (!z) {
            return i2 + 1;
        }
        p pVar3 = lVar.q;
        int h = pVar3.h();
        pVar3.d(-2);
        int i3 = (h * 6) + 2;
        nVar.a(pVar3, i3);
        return i2 + 1 + i3;
    }

    private static Pair<Integer, i> b(p pVar) {
        pVar.c(12);
        return Pair.create(Integer.valueOf(pVar.o()), new i(pVar.u() - 1, pVar.u(), pVar.u(), pVar.o()));
    }

    private static long c(p pVar) {
        pVar.c(8);
        return g.a(pVar.o()) == 0 ? pVar.m() : pVar.w();
    }

    private static long d(p pVar) {
        pVar.c(8);
        return g.a(pVar.o()) == 1 ? pVar.w() : pVar.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean e(com.opos.exoplayer.core.c.f fVar) {
        int i;
        n.a aVar;
        int a2;
        int i2 = 4;
        int i3 = 1;
        int i4 = 0;
        if (this.u == 3) {
            if (this.D == null) {
                c a3 = a(this.i);
                if (a3 == null) {
                    int c2 = (int) (this.z - fVar.c());
                    if (c2 < 0) {
                        throw new o("Offset to end of mdat was negative.");
                    }
                    fVar.b(c2);
                    a();
                    return false;
                }
                int c3 = (int) (a3.f7629a.g[a3.g] - fVar.c());
                if (c3 < 0) {
                    com.opos.cmn.an.f.a.c("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                    c3 = 0;
                }
                fVar.b(c3);
                this.D = a3;
            }
            c cVar = this.D;
            l lVar = cVar.f7629a;
            this.E = lVar.i[cVar.e];
            if (lVar.m) {
                int a4 = a(cVar);
                this.F = a4;
                this.E += a4;
            } else {
                this.F = 0;
            }
            if (this.D.c.g == 1) {
                this.E -= 8;
                fVar.b(8);
            }
            this.u = 4;
            this.G = 0;
        }
        c cVar2 = this.D;
        l lVar2 = cVar2.f7629a;
        e eVar = cVar2.c;
        n nVar = cVar2.b;
        int i5 = cVar2.e;
        int i6 = eVar.j;
        if (i6 == 0) {
            while (true) {
                int i7 = this.F;
                int i8 = this.E;
                if (i7 >= i8) {
                    break;
                }
                this.F += nVar.a(fVar, i8 - i7, false);
            }
        } else {
            byte[] bArr = this.k.f7840a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i9 = i6 + 1;
            int i10 = 4 - i6;
            while (this.F < this.E) {
                int i11 = this.G;
                if (i11 == 0) {
                    fVar.b(bArr, i10, i9);
                    this.k.c(i4);
                    this.G = this.k.u() - i3;
                    this.j.c(i4);
                    nVar.a(this.j, i2);
                    nVar.a(this.k, i3);
                    this.H = (this.K.length <= 0 || !com.opos.exoplayer.core.i.n.a(eVar.f.f, bArr[i2])) ? i4 : i3;
                    this.F += 5;
                    this.E += i10;
                } else {
                    if (this.H) {
                        this.l.a(i11);
                        fVar.b(this.l.f7840a, i4, this.G);
                        nVar.a(this.l, this.G);
                        a2 = this.G;
                        p pVar = this.l;
                        int a5 = com.opos.exoplayer.core.i.n.a(pVar.f7840a, pVar.c());
                        this.l.c(MimeTypes.VIDEO_H265.equals(eVar.f.f) ? 1 : 0);
                        this.l.b(a5);
                        com.opos.exoplayer.core.f.a.c.a(lVar2.b(i5) * 1000, this.l, this.K);
                    } else {
                        a2 = nVar.a(fVar, i11, i4);
                    }
                    this.F += a2;
                    this.G -= a2;
                    i2 = 4;
                    i3 = 1;
                    i4 = 0;
                }
            }
        }
        long b2 = lVar2.b(i5) * 1000;
        w wVar = this.o;
        if (wVar != null) {
            b2 = wVar.e(b2);
        }
        boolean z = lVar2.l[i5];
        if (lVar2.m) {
            int i12 = (z ? 1 : 0) | 1073741824;
            f fVar2 = lVar2.o;
            if (fVar2 == null) {
                fVar2 = eVar.a(lVar2.f7645a.f7642a);
            }
            i = i12;
            aVar = fVar2.c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        nVar.a(b2, i, this.E, 0, aVar);
        b(b2);
        c cVar3 = this.D;
        cVar3.e++;
        int i13 = cVar3.f + 1;
        cVar3.f = i13;
        int[] iArr = lVar2.h;
        int i14 = cVar3.g;
        if (i13 == iArr[i14]) {
            cVar3.g = i14 + 1;
            cVar3.f = 0;
            this.D = null;
        }
        this.u = 3;
        return true;
    }

    public b(int i) {
        this(i, null);
    }

    private static int a(c cVar, int i, long j, int i2, p pVar, int i3) {
        boolean z;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        boolean z4;
        pVar.c(8);
        int b2 = g.b(pVar.o());
        e eVar = cVar.c;
        l lVar = cVar.f7629a;
        i iVar = lVar.f7645a;
        lVar.h[i] = pVar.u();
        long[] jArr = lVar.g;
        long j2 = lVar.c;
        jArr[i] = j2;
        if ((b2 & 1) != 0) {
            jArr[i] = j2 + pVar.o();
        }
        boolean z5 = (b2 & 4) != 0;
        int i9 = iVar.d;
        if (z5) {
            i9 = pVar.u();
        }
        boolean z6 = (b2 & 256) != 0;
        boolean z7 = (b2 & 512) != 0;
        boolean z8 = (b2 & 1024) != 0;
        boolean z9 = (b2 & 2048) != 0;
        long[] jArr2 = eVar.h;
        long j3 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j3 = y.d(eVar.i[0], 1000L, eVar.c);
        }
        int[] iArr = lVar.i;
        int[] iArr2 = lVar.j;
        long[] jArr3 = lVar.k;
        boolean[] zArr = lVar.l;
        int i10 = i9;
        boolean z10 = eVar.b == 2 && (i2 & 1) != 0;
        int i11 = i3 + lVar.h[i];
        long j4 = eVar.c;
        long j5 = j3;
        long j6 = i > 0 ? lVar.s : j;
        int i12 = i3;
        while (i12 < i11) {
            if (z6) {
                z = z6;
                i4 = pVar.u();
            } else {
                z = z6;
                i4 = iVar.b;
            }
            if (z7) {
                z2 = z7;
                i5 = pVar.u();
            } else {
                z2 = z7;
                i5 = iVar.c;
            }
            if (i12 == 0 && z5) {
                z3 = z5;
                i6 = i10;
            } else if (z8) {
                z3 = z5;
                i6 = pVar.o();
            } else {
                z3 = z5;
                i6 = iVar.d;
            }
            boolean z11 = z9;
            if (z9) {
                i7 = i11;
                i8 = i4;
                iArr2[i12] = (int) ((pVar.o() * 1000) / j4);
                z4 = false;
            } else {
                i7 = i11;
                i8 = i4;
                z4 = false;
                iArr2[i12] = 0;
            }
            jArr3[i12] = y.d(j6, 1000L, j4) - j5;
            iArr[i12] = i5;
            zArr[i12] = (((i6 >> 16) & 1) != 0 || (z10 && i12 != 0)) ? z4 : true;
            j6 += i8;
            i12++;
            z6 = z;
            z7 = z2;
            z5 = z3;
            z9 = z11;
            i11 = i7;
        }
        int i13 = i11;
        lVar.s = j6;
        return i13;
    }

    private void b() {
        int i;
        if (this.J == null) {
            n[] nVarArr = new n[2];
            this.J = nVarArr;
            n nVar = this.t;
            if (nVar != null) {
                nVarArr[0] = nVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.e & 4) != 0) {
                nVarArr[i] = this.I.a(this.i.size(), 4);
                i++;
            }
            n[] nVarArr2 = (n[]) Arrays.copyOf(this.J, i);
            this.J = nVarArr2;
            for (n nVar2 : nVarArr2) {
                nVar2.a(d);
            }
        }
        if (this.K == null) {
            this.K = new n[this.g.size()];
            for (int i2 = 0; i2 < this.K.length; i2++) {
                n a2 = this.I.a(this.i.size() + 1 + i2, 3);
                a2.a(this.g.get(i2));
                this.K[i2] = a2;
            }
        }
    }

    private void d(com.opos.exoplayer.core.c.f fVar) {
        int size = this.i.size();
        c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            l lVar = this.i.valueAt(i).f7629a;
            if (lVar.r) {
                long j2 = lVar.d;
                if (j2 < j) {
                    cVar = this.i.valueAt(i);
                    j = j2;
                }
            }
        }
        if (cVar == null) {
            this.u = 3;
            return;
        }
        int c2 = (int) (j - fVar.c());
        if (c2 < 0) {
            throw new o("Offset to encryption data was negative.");
        }
        fVar.b(c2);
        cVar.f7629a.a(fVar);
    }

    @Override // com.opos.exoplayer.core.c.e
    public void c() {
    }

    public b(int i, w wVar) {
        this(i, wVar, null, null);
    }

    private void b(long j) {
        while (!this.s.isEmpty()) {
            C0884b removeFirst = this.s.removeFirst();
            this.A -= removeFirst.b;
            for (n nVar : this.J) {
                nVar.a(removeFirst.f7628a + j, 1, removeFirst.b, this.A, null);
            }
        }
    }

    private void c(g.a aVar) {
        a(aVar, this.i, this.e, this.q);
        DrmInitData a2 = this.h != null ? null : a(aVar.aQ);
        if (a2 != null) {
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                this.i.valueAt(i).a(a2);
            }
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public int a(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        while (true) {
            int i = this.u;
            if (i != 0) {
                if (i == 1) {
                    c(fVar);
                } else if (i == 2) {
                    d(fVar);
                } else if (e(fVar)) {
                    return 0;
                }
            } else if (!b(fVar)) {
                return -1;
            }
        }
    }

    public b(int i, w wVar, e eVar, DrmInitData drmInitData) {
        this(i, wVar, eVar, drmInitData, Collections.emptyList());
    }

    private static Pair<Long, com.opos.exoplayer.core.c.a> a(p pVar, long j) {
        long w;
        long w2;
        pVar.c(8);
        int a2 = g.a(pVar.o());
        pVar.d(4);
        long m = pVar.m();
        if (a2 == 0) {
            w = pVar.m();
            w2 = pVar.m();
        } else {
            w = pVar.w();
            w2 = pVar.w();
        }
        long j2 = w;
        long j3 = j + w2;
        long d2 = y.d(j2, 1000000L, m);
        pVar.d(2);
        int h = pVar.h();
        int[] iArr = new int[h];
        long[] jArr = new long[h];
        long[] jArr2 = new long[h];
        long[] jArr3 = new long[h];
        long j4 = d2;
        int i = 0;
        long j5 = j2;
        while (i < h) {
            int o = pVar.o();
            if ((o & Integer.MIN_VALUE) != 0) {
                throw new o("Unhandled indirect reference");
            }
            long m2 = pVar.m();
            iArr[i] = o & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            long j6 = j5 + m2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i2 = h;
            long d3 = y.d(j6, 1000000L, m);
            jArr4[i] = d3 - jArr5[i];
            pVar.d(4);
            j3 += r1[i];
            i++;
            iArr = iArr;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            h = i2;
            j5 = j6;
            j4 = d3;
        }
        return Pair.create(Long.valueOf(d2), new com.opos.exoplayer.core.c.a(iArr, jArr, jArr2, jArr3));
    }

    private void b(g.a aVar) {
        int i;
        int i2;
        int i3 = 0;
        com.opos.exoplayer.core.i.a.b(this.f == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.h;
        if (drmInitData == null) {
            drmInitData = a(aVar.aQ);
        }
        g.a e = aVar.e(g.M);
        SparseArray sparseArray = new SparseArray();
        int size = e.aQ.size();
        long j = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            g.b bVar = e.aQ.get(i4);
            int i5 = bVar.aO;
            if (i5 == g.y) {
                Pair<Integer, i> b2 = b(bVar.aP);
                sparseArray.put(((Integer) b2.first).intValue(), b2.second);
            } else if (i5 == g.N) {
                j = c(bVar.aP);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.aR.size();
        int i6 = 0;
        while (i6 < size2) {
            g.a aVar2 = aVar.aR.get(i6);
            if (aVar2.aO == g.D) {
                i = i6;
                i2 = size2;
                e a2 = h.a(aVar2, aVar.d(g.C), j, drmInitData, (this.e & 16) != 0, false);
                if (a2 != null) {
                    sparseArray2.put(a2.f7633a, a2);
                }
            } else {
                i = i6;
                i2 = size2;
            }
            i6 = i + 1;
            size2 = i2;
        }
        int size3 = sparseArray2.size();
        if (this.i.size() == 0) {
            while (i3 < size3) {
                e eVar = (e) sparseArray2.valueAt(i3);
                c cVar = new c(this.I.a(i3, eVar.b));
                cVar.a(eVar, (i) sparseArray.get(eVar.f7633a));
                this.i.put(eVar.f7633a, cVar);
                this.B = Math.max(this.B, eVar.e);
                i3++;
            }
            b();
            this.I.a();
            return;
        }
        com.opos.exoplayer.core.i.a.b(this.i.size() == size3);
        while (i3 < size3) {
            e eVar2 = (e) sparseArray2.valueAt(i3);
            this.i.get(eVar2.f7633a).a(eVar2, (i) sparseArray.get(eVar2.f7633a));
            i3++;
        }
    }

    private void c(com.opos.exoplayer.core.c.f fVar) {
        int i = ((int) this.w) - this.x;
        p pVar = this.y;
        if (pVar != null) {
            fVar.b(pVar.f7840a, 8, i);
            a(new g.b(this.v, this.y), fVar.c());
        } else {
            fVar.b(i);
        }
        a(fVar.c());
    }

    public b(int i, w wVar, e eVar, DrmInitData drmInitData, List<Format> list) {
        this(i, wVar, eVar, drmInitData, list, null);
    }

    private static c a(SparseArray<c> sparseArray) {
        int size = sparseArray.size();
        c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            c valueAt = sparseArray.valueAt(i);
            int i2 = valueAt.g;
            l lVar = valueAt.f7629a;
            if (i2 != lVar.e) {
                long j2 = lVar.g[i2];
                if (j2 < j) {
                    cVar = valueAt;
                    j = j2;
                }
            }
        }
        return cVar;
    }

    private static void b(g.a aVar, SparseArray<c> sparseArray, int i, byte[] bArr) {
        c a2 = a(aVar.d(g.x).aP, sparseArray, i);
        if (a2 == null) {
            return;
        }
        l lVar = a2.f7629a;
        long j = lVar.s;
        a2.a();
        int i2 = g.w;
        if (aVar.d(i2) != null && (i & 2) == 0) {
            j = d(aVar.d(i2).aP);
        }
        a(aVar, a2, j, i);
        f a3 = a2.c.a(lVar.f7645a.f7642a);
        g.b d2 = aVar.d(g.ac);
        if (d2 != null) {
            a(a3, d2.aP, lVar);
        }
        g.b d3 = aVar.d(g.ad);
        if (d3 != null) {
            a(d3.aP, lVar);
        }
        g.b d4 = aVar.d(g.ah);
        if (d4 != null) {
            b(d4.aP, lVar);
        }
        g.b d5 = aVar.d(g.ae);
        g.b d6 = aVar.d(g.af);
        if (d5 != null && d6 != null) {
            a(d5.aP, d6.aP, a3 != null ? a3.b : null, lVar);
        }
        int size = aVar.aQ.size();
        for (int i3 = 0; i3 < size; i3++) {
            g.b bVar = aVar.aQ.get(i3);
            if (bVar.aO == g.ag) {
                a(bVar.aP, lVar, bArr);
            }
        }
    }

    public b(int i, w wVar, e eVar, DrmInitData drmInitData, List<Format> list, @Nullable n nVar) {
        this.e = i | (eVar != null ? 8 : 0);
        this.o = wVar;
        this.f = eVar;
        this.h = drmInitData;
        this.g = Collections.unmodifiableList(list);
        this.t = nVar;
        this.p = new p(16);
        this.j = new p(com.opos.exoplayer.core.i.n.f7836a);
        this.k = new p(5);
        this.l = new p();
        this.m = new p(1);
        this.n = new p();
        this.q = new byte[16];
        this.r = new Stack<>();
        this.s = new ArrayDeque<>();
        this.i = new SparseArray<>();
        this.B = -9223372036854775807L;
        this.C = -9223372036854775807L;
        a();
    }

    private static c a(p pVar, SparseArray<c> sparseArray, int i) {
        pVar.c(8);
        int b2 = g.b(pVar.o());
        int o = pVar.o();
        if ((i & 8) != 0) {
            o = 0;
        }
        c cVar = sparseArray.get(o);
        if (cVar == null) {
            return null;
        }
        if ((b2 & 1) != 0) {
            long w = pVar.w();
            l lVar = cVar.f7629a;
            lVar.c = w;
            lVar.d = w;
        }
        i iVar = cVar.d;
        cVar.f7629a.f7645a = new i((b2 & 2) != 0 ? pVar.u() - 1 : iVar.f7642a, (b2 & 8) != 0 ? pVar.u() : iVar.b, (b2 & 16) != 0 ? pVar.u() : iVar.c, (b2 & 32) != 0 ? pVar.u() : iVar.d);
        return cVar;
    }

    private static void b(p pVar, l lVar) {
        a(pVar, 0, lVar);
    }

    private static DrmInitData a(List<g.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            g.b bVar = list.get(i);
            if (bVar.aO == g.U) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.aP.f7840a;
                UUID a2 = d.a(bArr);
                if (a2 == null) {
                    com.opos.cmn.an.f.a.c("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(a2, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private static boolean b(int i) {
        return i == g.B || i == g.D || i == g.E || i == g.F || i == g.G || i == g.K || i == g.L || i == g.M || i == g.P;
    }

    private void a() {
        this.u = 0;
        this.x = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(com.opos.exoplayer.core.c.f r9) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.d.b.b(com.opos.exoplayer.core.c.f):boolean");
    }

    private void a(long j) {
        while (!this.r.isEmpty() && this.r.peek().aP == j) {
            a(this.r.pop());
        }
        a();
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(long j, long j2) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            this.i.valueAt(i).a();
        }
        this.s.clear();
        this.A = 0;
        this.r.clear();
        a();
    }

    private static void a(f fVar, p pVar, l lVar) {
        int i;
        int i2 = fVar.d;
        pVar.c(8);
        if ((g.b(pVar.o()) & 1) == 1) {
            pVar.d(8);
        }
        int g = pVar.g();
        int u = pVar.u();
        if (u != lVar.f) {
            throw new o("Length mismatch: " + u + ", " + lVar.f);
        }
        if (g == 0) {
            boolean[] zArr = lVar.n;
            i = 0;
            for (int i3 = 0; i3 < u; i3++) {
                int g2 = pVar.g();
                i += g2;
                zArr[i3] = g2 > i2;
            }
        } else {
            i = g * u;
            Arrays.fill(lVar.n, 0, u, g > i2);
        }
        lVar.a(i);
    }

    private void a(g.a aVar) {
        int i = aVar.aO;
        if (i == g.B) {
            b(aVar);
        } else if (i == g.K) {
            c(aVar);
        } else {
            if (this.r.isEmpty()) {
                return;
            }
            this.r.peek().a(aVar);
        }
    }

    private static void a(g.a aVar, SparseArray<c> sparseArray, int i, byte[] bArr) {
        int size = aVar.aR.size();
        for (int i2 = 0; i2 < size; i2++) {
            g.a aVar2 = aVar.aR.get(i2);
            if (aVar2.aO == g.L) {
                b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    private static void a(g.a aVar, c cVar, long j, int i) {
        List<g.b> list = aVar.aQ;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            g.b bVar = list.get(i4);
            if (bVar.aO == g.z) {
                p pVar = bVar.aP;
                pVar.c(12);
                int u = pVar.u();
                if (u > 0) {
                    i3 += u;
                    i2++;
                }
            }
        }
        cVar.g = 0;
        cVar.f = 0;
        cVar.e = 0;
        cVar.f7629a.a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            g.b bVar2 = list.get(i7);
            if (bVar2.aO == g.z) {
                i6 = a(cVar, i5, j, i, bVar2.aP, i6);
                i5++;
            }
        }
    }

    private void a(g.b bVar, long j) {
        if (!this.r.isEmpty()) {
            this.r.peek().a(bVar);
            return;
        }
        int i = bVar.aO;
        if (i != g.A) {
            if (i == g.aF) {
                a(bVar.aP);
            }
        } else {
            Pair<Long, com.opos.exoplayer.core.c.a> a2 = a(bVar.aP, j);
            this.C = ((Long) a2.first).longValue();
            this.I.a((com.opos.exoplayer.core.c.l) a2.second);
            this.L = true;
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(com.opos.exoplayer.core.c.g gVar) {
        this.I = gVar;
        e eVar = this.f;
        if (eVar != null) {
            c cVar = new c(gVar.a(0, eVar.b));
            cVar.a(this.f, new i(0, 0, 0, 0));
            this.i.put(0, cVar);
            b();
            this.I.a();
        }
    }

    private void a(p pVar) {
        n[] nVarArr = this.J;
        if (nVarArr == null || nVarArr.length == 0) {
            return;
        }
        pVar.c(12);
        int b2 = pVar.b();
        pVar.y();
        pVar.y();
        long d2 = y.d(pVar.m(), 1000000L, pVar.m());
        for (n nVar : this.J) {
            pVar.c(12);
            nVar.a(pVar, b2);
        }
        if (this.C == -9223372036854775807L) {
            this.s.addLast(new C0884b(d2, b2));
            this.A += b2;
            return;
        }
        for (n nVar2 : this.J) {
            nVar2.a(this.C + d2, 1, b2, 0, null);
        }
    }

    private static void a(p pVar, int i, l lVar) {
        pVar.c(i + 8);
        int b2 = g.b(pVar.o());
        if ((b2 & 1) != 0) {
            throw new o("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (b2 & 2) != 0;
        int u = pVar.u();
        if (u == lVar.f) {
            Arrays.fill(lVar.n, 0, u, z);
            lVar.a(pVar.b());
            lVar.a(pVar);
        } else {
            throw new o("Length mismatch: " + u + ", " + lVar.f);
        }
    }

    private static void a(p pVar, l lVar) {
        pVar.c(8);
        int o = pVar.o();
        if ((g.b(o) & 1) == 1) {
            pVar.d(8);
        }
        int u = pVar.u();
        if (u == 1) {
            lVar.d += g.a(o) == 0 ? pVar.m() : pVar.w();
        } else {
            throw new o("Unexpected saio entry count: " + u);
        }
    }

    private static void a(p pVar, l lVar, byte[] bArr) {
        pVar.c(8);
        pVar.a(bArr, 0, 16);
        if (Arrays.equals(bArr, c)) {
            a(pVar, 16, lVar);
        }
    }

    private static void a(p pVar, p pVar2, String str, l lVar) {
        byte[] bArr;
        pVar.c(8);
        int o = pVar.o();
        int o2 = pVar.o();
        int i = b;
        if (o2 != i) {
            return;
        }
        if (g.a(o) == 1) {
            pVar.d(4);
        }
        if (pVar.o() != 1) {
            throw new o("Entry count in sbgp != 1 (unsupported).");
        }
        pVar2.c(8);
        int o3 = pVar2.o();
        if (pVar2.o() != i) {
            return;
        }
        int a2 = g.a(o3);
        if (a2 == 1) {
            if (pVar2.m() == 0) {
                throw new o("Variable length description in sgpd found (unsupported)");
            }
        } else if (a2 >= 2) {
            pVar2.d(4);
        }
        if (pVar2.m() != 1) {
            throw new o("Entry count in sgpd != 1 (unsupported).");
        }
        pVar2.d(1);
        int g = pVar2.g();
        int i2 = (g & 240) >> 4;
        int i3 = g & 15;
        boolean z = pVar2.g() == 1;
        if (z) {
            int g2 = pVar2.g();
            byte[] bArr2 = new byte[16];
            pVar2.a(bArr2, 0, 16);
            if (z && g2 == 0) {
                int g3 = pVar2.g();
                byte[] bArr3 = new byte[g3];
                pVar2.a(bArr3, 0, g3);
                bArr = bArr3;
            } else {
                bArr = null;
            }
            lVar.m = true;
            lVar.o = new f(z, str, g2, bArr2, i2, i3, bArr);
        }
    }

    private static boolean a(int i) {
        return i == g.S || i == g.R || i == g.C || i == g.A || i == g.T || i == g.w || i == g.x || i == g.O || i == g.y || i == g.z || i == g.U || i == g.ac || i == g.ad || i == g.ah || i == g.ag || i == g.ae || i == g.af || i == g.Q || i == g.N || i == g.aF;
    }

    @Override // com.opos.exoplayer.core.c.e
    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        return k.a(fVar);
    }
}
