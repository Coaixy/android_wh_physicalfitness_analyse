package com.opos.exoplayer.core.c.f;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.i.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class t implements com.opos.exoplayer.core.c.e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.opos.exoplayer.core.c.h f7686a = new a();
    private static final long b = y.f("AC-3");
    private static final long c = y.f("EAC3");
    private static final long d = y.f("HEVC");
    private final int e;
    private final List<com.opos.exoplayer.core.i.w> f;
    private final com.opos.exoplayer.core.i.p g;
    private final SparseIntArray h;
    private final u.c i;
    private final SparseArray<u> j;
    private final SparseBooleanArray k;
    private com.opos.exoplayer.core.c.g l;
    private int m;
    private boolean n;
    private u o;
    private int p;

    public static class a implements com.opos.exoplayer.core.c.h {
        @Override // com.opos.exoplayer.core.c.h
        public com.opos.exoplayer.core.c.e[] a() {
            return new com.opos.exoplayer.core.c.e[]{new t()};
        }
    }

    public class b implements q {
        private final com.opos.exoplayer.core.i.o b = new com.opos.exoplayer.core.i.o(new byte[4]);

        public b() {
        }

        @Override // com.opos.exoplayer.core.c.f.q
        public void a(com.opos.exoplayer.core.i.p pVar) {
            if (pVar.g() != 0) {
                return;
            }
            pVar.d(7);
            int b = pVar.b() / 4;
            for (int i = 0; i < b; i++) {
                pVar.a(this.b, 4);
                int c = this.b.c(16);
                this.b.b(3);
                if (c == 0) {
                    this.b.b(13);
                } else {
                    int c2 = this.b.c(13);
                    t.this.j.put(c2, new r(t.this.new c(c2)));
                    t.b(t.this);
                }
            }
            if (t.this.e != 2) {
                t.this.j.remove(0);
            }
        }

        @Override // com.opos.exoplayer.core.c.f.q
        public void a(com.opos.exoplayer.core.i.w wVar, com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        }
    }

    public class c implements q {
        private final com.opos.exoplayer.core.i.o b = new com.opos.exoplayer.core.i.o(new byte[5]);
        private final SparseArray<u> c = new SparseArray<>();
        private final SparseIntArray d = new SparseIntArray();
        private final int e;

        public c(int i) {
            this.e = i;
        }

        private u.b a(com.opos.exoplayer.core.i.p pVar, int i) {
            int d = pVar.d();
            int i2 = i + d;
            int i3 = -1;
            String str = null;
            ArrayList arrayList = null;
            while (pVar.d() < i2) {
                int g = pVar.g();
                int d2 = pVar.d() + pVar.g();
                if (g == 5) {
                    long m = pVar.m();
                    if (m != t.b) {
                        if (m != t.c) {
                            if (m == t.d) {
                                i3 = 36;
                            }
                        }
                        i3 = 135;
                    }
                    i3 = 129;
                } else {
                    if (g != 106) {
                        if (g != 122) {
                            if (g == 123) {
                                i3 = 138;
                            } else if (g == 10) {
                                str = pVar.e(3).trim();
                            } else if (g == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (pVar.d() < d2) {
                                    String trim = pVar.e(3).trim();
                                    int g2 = pVar.g();
                                    byte[] bArr = new byte[4];
                                    pVar.a(bArr, 0, 4);
                                    arrayList2.add(new u.a(trim, g2, bArr));
                                }
                                arrayList = arrayList2;
                                i3 = 89;
                            }
                        }
                        i3 = 135;
                    }
                    i3 = 129;
                }
                pVar.d(d2 - pVar.d());
            }
            pVar.c(i2);
            return new u.b(i3, str, arrayList, Arrays.copyOfRange(pVar.f7840a, d, i2));
        }

        @Override // com.opos.exoplayer.core.c.f.q
        public void a(com.opos.exoplayer.core.i.p pVar) {
            com.opos.exoplayer.core.i.w wVar;
            if (pVar.g() != 2) {
                return;
            }
            if (t.this.e == 1 || t.this.e == 2 || t.this.m == 1) {
                wVar = (com.opos.exoplayer.core.i.w) t.this.f.get(0);
            } else {
                wVar = new com.opos.exoplayer.core.i.w(((com.opos.exoplayer.core.i.w) t.this.f.get(0)).a());
                t.this.f.add(wVar);
            }
            pVar.d(2);
            int h = pVar.h();
            int i = 5;
            pVar.d(5);
            pVar.a(this.b, 2);
            int i2 = 4;
            this.b.b(4);
            pVar.d(this.b.c(12));
            if (t.this.e == 2 && t.this.o == null) {
                u.b bVar = new u.b(21, null, null, new byte[0]);
                t tVar = t.this;
                tVar.o = tVar.i.a(21, bVar);
                t.this.o.a(wVar, t.this.l, new u.d(h, 21, 8192));
            }
            this.c.clear();
            this.d.clear();
            int b = pVar.b();
            while (b > 0) {
                pVar.a(this.b, i);
                int c = this.b.c(8);
                this.b.b(3);
                int c2 = this.b.c(13);
                this.b.b(i2);
                int c3 = this.b.c(12);
                u.b a2 = a(pVar, c3);
                if (c == 6) {
                    c = a2.f7690a;
                }
                b -= c3 + 5;
                int i3 = t.this.e == 2 ? c : c2;
                if (!t.this.k.get(i3)) {
                    u a3 = (t.this.e == 2 && c == 21) ? t.this.o : t.this.i.a(c, a2);
                    if (t.this.e != 2 || c2 < this.d.get(i3, 8192)) {
                        this.d.put(i3, c2);
                        this.c.put(i3, a3);
                    }
                }
                i = 5;
                i2 = 4;
            }
            int size = this.d.size();
            for (int i4 = 0; i4 < size; i4++) {
                int keyAt = this.d.keyAt(i4);
                t.this.k.put(keyAt, true);
                u valueAt = this.c.valueAt(i4);
                if (valueAt != null) {
                    if (valueAt != t.this.o) {
                        valueAt.a(wVar, t.this.l, new u.d(h, keyAt, 8192));
                    }
                    t.this.j.put(this.d.valueAt(i4), valueAt);
                }
            }
            if (t.this.e != 2) {
                t.this.j.remove(this.e);
                t tVar2 = t.this;
                tVar2.m = tVar2.e != 1 ? t.this.m - 1 : 0;
                if (t.this.m != 0) {
                    return;
                } else {
                    t.this.l.a();
                }
            } else {
                if (t.this.n) {
                    return;
                }
                t.this.l.a();
                t.this.m = 0;
            }
            t.this.n = true;
        }

        @Override // com.opos.exoplayer.core.c.f.q
        public void a(com.opos.exoplayer.core.i.w wVar, com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        }
    }

    public t() {
        this(0);
    }

    public static /* synthetic */ int b(t tVar) {
        int i = tVar.m;
        tVar.m = i + 1;
        return i;
    }

    public t(int i) {
        this(1, i);
    }

    private void e() {
        this.k.clear();
        this.j.clear();
        SparseArray<u> a2 = this.i.a();
        int size = a2.size();
        for (int i = 0; i < size; i++) {
            this.j.put(a2.keyAt(i), a2.valueAt(i));
        }
        this.j.put(0, new r(new b()));
        this.o = null;
    }

    @Override // com.opos.exoplayer.core.c.e
    public int a(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        com.opos.exoplayer.core.i.p pVar = this.g;
        byte[] bArr = pVar.f7840a;
        if (9400 - pVar.d() < 188) {
            int b2 = this.g.b();
            if (b2 > 0) {
                System.arraycopy(bArr, this.g.d(), bArr, 0, b2);
            }
            this.g.a(bArr, b2);
        }
        while (this.g.b() < 188) {
            int c2 = this.g.c();
            int a2 = fVar.a(bArr, c2, 9400 - c2);
            if (a2 == -1) {
                return -1;
            }
            this.g.b(c2 + a2);
        }
        int c3 = this.g.c();
        int d2 = this.g.d();
        int i = d2;
        while (i < c3 && bArr[i] != 71) {
            i++;
        }
        this.g.c(i);
        int i2 = i + 188;
        if (i2 > c3) {
            int i3 = this.p + (i - d2);
            this.p = i3;
            if (this.e != 2 || i3 <= 376) {
                return 0;
            }
            throw new com.opos.exoplayer.core.o("Cannot find sync byte. Most likely not a Transport Stream.");
        }
        this.p = 0;
        int o = this.g.o();
        if ((8388608 & o) == 0) {
            boolean z = (4194304 & o) != 0;
            int i4 = (2096896 & o) >> 8;
            boolean z2 = (o & 32) != 0;
            u uVar = (o & 16) != 0 ? this.j.get(i4) : null;
            if (uVar != null) {
                if (this.e != 2) {
                    int i5 = o & 15;
                    int i6 = this.h.get(i4, i5 - 1);
                    this.h.put(i4, i5);
                    if (i6 != i5) {
                        if (i5 != ((i6 + 1) & 15)) {
                            uVar.a();
                        }
                    }
                }
                if (z2) {
                    this.g.d(this.g.g());
                }
                this.g.b(i2);
                uVar.a(this.g, z);
                this.g.b(c3);
            }
        }
        this.g.c(i2);
        return 0;
    }

    @Override // com.opos.exoplayer.core.c.e
    public void c() {
    }

    public t(int i, int i2) {
        this(i, new com.opos.exoplayer.core.i.w(0L), new e(i2));
    }

    public t(int i, com.opos.exoplayer.core.i.w wVar, u.c cVar) {
        this.i = (u.c) com.opos.exoplayer.core.i.a.a(cVar);
        this.e = i;
        if (i == 1 || i == 2) {
            this.f = Collections.singletonList(wVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add(wVar);
        }
        this.g = new com.opos.exoplayer.core.i.p(new byte[AVMDLDataLoader.KeyIsIgnorePlayInfo], 0);
        this.k = new SparseBooleanArray();
        this.j = new SparseArray<>();
        this.h = new SparseIntArray();
        e();
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(long j, long j2) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.get(i).d();
        }
        this.g.a();
        this.h.clear();
        e();
        this.p = 0;
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(com.opos.exoplayer.core.c.g gVar) {
        this.l = gVar;
        gVar.a(new l.b(-9223372036854775807L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r1 = r1 + 1;
     */
    @Override // com.opos.exoplayer.core.c.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(com.opos.exoplayer.core.c.f r7) {
        /*
            r6 = this;
            com.opos.exoplayer.core.i.p r0 = r6.g
            byte[] r0 = r0.f7840a
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.c(r0, r2, r1)
            r1 = r2
        Lb:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L27
            r3 = r2
        L10:
            r4 = 5
            if (r3 != r4) goto L18
            r7.b(r1)
            r7 = 1
            return r7
        L18:
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L24
            int r1 = r1 + 1
            goto Lb
        L24:
            int r3 = r3 + 1
            goto L10
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.f.t.a(com.opos.exoplayer.core.c.f):boolean");
    }
}
