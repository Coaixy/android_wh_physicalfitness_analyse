package com.opos.exoplayer.core.e;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.e.d;
import com.opos.exoplayer.core.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements d, d.a {

    /* renamed from: a, reason: collision with root package name */
    public final d f7715a;
    long b;
    long c;
    private d.a d;
    private C0891a[] e = new C0891a[0];
    private long f;

    /* renamed from: com.opos.exoplayer.core.e.a$a, reason: collision with other inner class name */
    public final class C0891a implements i {

        /* renamed from: a, reason: collision with root package name */
        public final i f7717a;
        private boolean c;

        public C0891a(i iVar) {
            this.f7717a = iVar;
        }

        @Override // com.opos.exoplayer.core.e.i
        public int a(long j) {
            if (a.this.f()) {
                return -3;
            }
            return this.f7717a.a(a.this.b + j);
        }

        @Override // com.opos.exoplayer.core.e.i
        public boolean b() {
            return !a.this.f() && this.f7717a.b();
        }

        @Override // com.opos.exoplayer.core.e.i
        public void c() {
            this.f7717a.c();
        }

        @Override // com.opos.exoplayer.core.e.i
        public int a(com.opos.exoplayer.core.l lVar, com.opos.exoplayer.core.b.e eVar, boolean z) {
            if (a.this.f()) {
                return -3;
            }
            if (this.c) {
                eVar.a_(4);
                return -4;
            }
            int a2 = this.f7717a.a(lVar, eVar, z);
            if (a2 == -5) {
                Format format = lVar.f7850a;
                int i = format.u;
                if (i != -1 || format.v != -1) {
                    a aVar = a.this;
                    if (aVar.b != 0) {
                        i = 0;
                    }
                    lVar.f7850a = format.a(i, aVar.c == Long.MIN_VALUE ? format.v : 0);
                }
                return -5;
            }
            a aVar2 = a.this;
            long j = aVar2.c;
            if (j == Long.MIN_VALUE || ((a2 != -4 || eVar.c < j) && !(a2 == -3 && aVar2.d() == Long.MIN_VALUE))) {
                if (a2 == -4 && !eVar.c()) {
                    eVar.c -= a.this.b;
                }
                return a2;
            }
            eVar.a();
            eVar.a_(4);
            this.c = true;
            return -4;
        }

        public void a() {
            this.c = false;
        }
    }

    public a(d dVar, boolean z) {
        this.f7715a = dVar;
        this.f = z ? 0L : -9223372036854775807L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
    }

    @Override // com.opos.exoplayer.core.e.d
    public long a(long j, x xVar) {
        long j2 = this.b;
        if (j == j2) {
            return 0L;
        }
        long j3 = j + j2;
        return this.f7715a.a(j3, b(j3, xVar)) - this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // com.opos.exoplayer.core.e.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long b(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f = r0
            com.opos.exoplayer.core.e.a$a[] r0 = r5.e
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.a()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            long r0 = r5.b
            long r6 = r6 + r0
            com.opos.exoplayer.core.e.d r0 = r5.f7715a
            long r0 = r0.b(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L37
            long r6 = r5.b
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L38
            long r6 = r5.c
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L37
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L38
        L37:
            r2 = 1
        L38:
            com.opos.exoplayer.core.i.a.b(r2)
            long r6 = r5.b
            long r0 = r0 - r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.e.a.b(long):long");
    }

    @Override // com.opos.exoplayer.core.e.d
    public long c() {
        if (f()) {
            long j = this.f;
            this.f = -9223372036854775807L;
            long c = c();
            return c != -9223372036854775807L ? c : j;
        }
        long c2 = this.f7715a.c();
        if (c2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        com.opos.exoplayer.core.i.a.b(c2 >= this.b);
        long j2 = this.c;
        com.opos.exoplayer.core.i.a.b(j2 == Long.MIN_VALUE || c2 <= j2);
        return c2 - this.b;
    }

    @Override // com.opos.exoplayer.core.e.d
    public void c_() {
        this.f7715a.c_();
    }

    @Override // com.opos.exoplayer.core.e.d
    public long d() {
        long d = this.f7715a.d();
        if (d != Long.MIN_VALUE) {
            long j = this.c;
            if (j == Long.MIN_VALUE || d < j) {
                return Math.max(0L, d - this.b);
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.opos.exoplayer.core.e.d
    public long e() {
        long e = this.f7715a.e();
        if (e != Long.MIN_VALUE) {
            long j = this.c;
            if (j == Long.MIN_VALUE || e < j) {
                return e - this.b;
            }
        }
        return Long.MIN_VALUE;
    }

    public boolean f() {
        return this.f != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if ((r12.b + r3) > r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    @Override // com.opos.exoplayer.core.e.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long a(com.opos.exoplayer.core.g.f[] r13, boolean[] r14, com.opos.exoplayer.core.e.i[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.opos.exoplayer.core.e.a$a[] r2 = new com.opos.exoplayer.core.e.a.C0891a[r2]
            r0.e = r2
            int r2 = r1.length
            com.opos.exoplayer.core.e.i[] r2 = new com.opos.exoplayer.core.e.i[r2]
            r10 = 0
            r3 = r10
        Lc:
            int r4 = r1.length
            r11 = 0
            if (r3 >= r4) goto L21
            com.opos.exoplayer.core.e.a$a[] r4 = r0.e
            r5 = r1[r3]
            com.opos.exoplayer.core.e.a$a r5 = (com.opos.exoplayer.core.e.a.C0891a) r5
            r4[r3] = r5
            if (r5 == 0) goto L1c
            com.opos.exoplayer.core.e.i r11 = r5.f7717a
        L1c:
            r2[r3] = r11
            int r3 = r3 + 1
            goto Lc
        L21:
            com.opos.exoplayer.core.e.d r3 = r0.f7715a
            long r4 = r0.b
            long r8 = r17 + r4
            r4 = r13
            r5 = r14
            r6 = r2
            r7 = r16
            long r3 = r3.a(r4, r5, r6, r7, r8)
            long r5 = r0.b
            long r3 = r3 - r5
            boolean r5 = r12.f()
            r6 = 0
            if (r5 == 0) goto L4a
            int r5 = (r17 > r6 ? 1 : (r17 == r6 ? 0 : -1))
            if (r5 != 0) goto L4a
            long r8 = r0.b
            r5 = r13
            boolean r5 = a(r8, r13)
            if (r5 == 0) goto L4a
            r8 = r3
            goto L4f
        L4a:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4f:
            r0.f = r8
            int r5 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r5 == 0) goto L6b
            int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r5 < 0) goto L69
            long r5 = r0.c
            r7 = -9223372036854775808
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L6b
            long r7 = r0.b
            long r7 = r7 + r3
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 > 0) goto L69
            goto L6b
        L69:
            r5 = r10
            goto L6c
        L6b:
            r5 = 1
        L6c:
            com.opos.exoplayer.core.i.a.b(r5)
        L6f:
            int r5 = r1.length
            if (r10 >= r5) goto L99
            r5 = r2[r10]
            if (r5 != 0) goto L7b
            com.opos.exoplayer.core.e.a$a[] r5 = r0.e
            r5[r10] = r11
            goto L90
        L7b:
            r6 = r1[r10]
            if (r6 == 0) goto L87
            com.opos.exoplayer.core.e.a$a[] r6 = r0.e
            r6 = r6[r10]
            com.opos.exoplayer.core.e.i r6 = r6.f7717a
            if (r6 == r5) goto L90
        L87:
            com.opos.exoplayer.core.e.a$a[] r6 = r0.e
            com.opos.exoplayer.core.e.a$a r7 = new com.opos.exoplayer.core.e.a$a
            r7.<init>(r5)
            r6[r10] = r7
        L90:
            com.opos.exoplayer.core.e.a$a[] r5 = r0.e
            r5 = r5[r10]
            r1[r10] = r5
            int r10 = r10 + 1
            goto L6f
        L99:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.e.a.a(com.opos.exoplayer.core.g.f[], boolean[], com.opos.exoplayer.core.e.i[], boolean[], long):long");
    }

    @Override // com.opos.exoplayer.core.e.d
    public m b() {
        return this.f7715a.b();
    }

    @Override // com.opos.exoplayer.core.e.d
    public boolean c(long j) {
        return this.f7715a.c(j + this.b);
    }

    private x b(long j, x xVar) {
        long min = Math.min(j - this.b, xVar.f);
        long j2 = this.c;
        long min2 = j2 == Long.MIN_VALUE ? xVar.g : Math.min(j2 - j, xVar.g);
        return (min == xVar.f && min2 == xVar.g) ? xVar : new x(min, min2);
    }

    @Override // com.opos.exoplayer.core.e.d
    public void a(long j) {
        this.f7715a.a(j + this.b);
    }

    public void a(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    @Override // com.opos.exoplayer.core.e.j.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(d dVar) {
        this.d.a((d.a) this);
    }

    @Override // com.opos.exoplayer.core.e.d
    public void a(long j, boolean z) {
        this.f7715a.a(j + this.b, z);
    }

    @Override // com.opos.exoplayer.core.e.d
    public void a(d.a aVar, long j) {
        this.d = aVar;
        this.f7715a.a(this, this.b + j);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.opos.exoplayer.core.e.d.a
    public void a(d dVar) {
        com.opos.exoplayer.core.i.a.b((this.b == -9223372036854775807L || this.c == -9223372036854775807L) ? false : true);
        this.d.a((d) this);
    }

    private static boolean a(long j, com.opos.exoplayer.core.g.f[] fVarArr) {
        if (j != 0) {
            for (com.opos.exoplayer.core.g.f fVar : fVarArr) {
                if (fVar != null && !com.opos.exoplayer.core.i.m.a(fVar.f().f)) {
                    return true;
                }
            }
        }
        return false;
    }
}
