package com.opos.exoplayer.core.e;

import com.opos.exoplayer.core.z;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k extends z {
    private static final Object b = new Object();
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final boolean i;
    private final boolean j;

    public k(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2) {
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = j6;
        this.i = z;
        this.j = z2;
    }

    @Override // com.opos.exoplayer.core.z
    public int a(Object obj) {
        return b.equals(obj) ? 0 : -1;
    }

    @Override // com.opos.exoplayer.core.z
    public int b() {
        return 1;
    }

    @Override // com.opos.exoplayer.core.z
    public int c() {
        return 1;
    }

    public k(long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this(-9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2);
    }

    @Override // com.opos.exoplayer.core.z
    public z.a a(int i, z.a aVar, boolean z) {
        com.opos.exoplayer.core.i.a.a(i, 0, 1);
        Object obj = z ? b : null;
        return aVar.a(obj, obj, 0, this.e, -this.g);
    }

    public k(long j, boolean z, boolean z2) {
        this(j, j, 0L, 0L, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r1 > r4) goto L16;
     */
    @Override // com.opos.exoplayer.core.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.exoplayer.core.z.b a(int r20, com.opos.exoplayer.core.z.b r21, boolean r22, long r23) {
        /*
            r19 = this;
            r0 = r19
            r1 = 0
            r2 = 1
            r3 = r20
            com.opos.exoplayer.core.i.a.a(r3, r1, r2)
            if (r22 == 0) goto Lf
            java.lang.Object r1 = com.opos.exoplayer.core.e.k.b
        Ld:
            r3 = r1
            goto L11
        Lf:
            r1 = 0
            goto Ld
        L11:
            long r1 = r0.h
            boolean r9 = r0.j
            if (r9 == 0) goto L31
            r4 = 0
            int r4 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r4 == 0) goto L31
            long r4 = r0.f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L29
            goto L2f
        L29:
            long r1 = r1 + r23
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 <= 0) goto L31
        L2f:
            r10 = r6
            goto L32
        L31:
            r10 = r1
        L32:
            long r4 = r0.c
            long r6 = r0.d
            boolean r8 = r0.i
            long r12 = r0.f
            long r14 = r0.g
            r1 = 0
            r16 = 0
            r2 = r21
            r17 = r14
            r14 = r1
            r15 = r16
            r16 = r17
            com.opos.exoplayer.core.z$b r1 = r2.a(r3, r4, r6, r8, r9, r10, r12, r14, r15, r16)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.e.k.a(int, com.opos.exoplayer.core.z$b, boolean, long):com.opos.exoplayer.core.z$b");
    }
}
