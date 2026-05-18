package com.opos.exoplayer.core.c.f;

import com.opos.exoplayer.core.c.f.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o implements u {

    /* renamed from: a, reason: collision with root package name */
    private final h f7681a;
    private final com.opos.exoplayer.core.i.o b = new com.opos.exoplayer.core.i.o(new byte[10]);
    private int c = 0;
    private int d;
    private com.opos.exoplayer.core.i.w e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public o(h hVar) {
        this.f7681a = hVar;
    }

    private boolean b() {
        this.b.a(0);
        int c = this.b.c(24);
        if (c != 1) {
            com.opos.cmn.an.f.a.c("PesReader", "Unexpected start code prefix: " + c);
            this.j = -1;
            return false;
        }
        this.b.b(8);
        int c2 = this.b.c(16);
        this.b.b(5);
        this.k = this.b.e();
        this.b.b(2);
        this.f = this.b.e();
        this.g = this.b.e();
        this.b.b(6);
        int c3 = this.b.c(8);
        this.i = c3;
        if (c2 == 0) {
            this.j = -1;
        } else {
            this.j = (c2 - 3) - c3;
        }
        return true;
    }

    private void c() {
        this.b.a(0);
        this.l = -9223372036854775807L;
        if (this.f) {
            this.b.b(4);
            this.b.b(1);
            this.b.b(1);
            long c = (this.b.c(3) << 30) | (this.b.c(15) << 15) | this.b.c(15);
            this.b.b(1);
            if (!this.h && this.g) {
                this.b.b(4);
                this.b.b(1);
                this.b.b(1);
                this.b.b(1);
                this.e.d((this.b.c(3) << 30) | (this.b.c(15) << 15) | this.b.c(15));
                this.h = true;
            }
            this.l = this.e.d(c);
        }
    }

    @Override // com.opos.exoplayer.core.c.f.u
    public final void a() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.f7681a.a();
    }

    private void a(int i) {
        this.c = i;
        this.d = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x006b -> B:9:0x006d). Please report as a decompilation issue!!! */
    @Override // com.opos.exoplayer.core.c.f.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.opos.exoplayer.core.i.p r8, boolean r9) {
        /*
            r7 = this;
            r0 = 1
            r1 = -1
            r2 = 3
            r3 = 2
            if (r9 == 0) goto L37
            int r9 = r7.c
            java.lang.String r4 = "PesReader"
            if (r9 == r3) goto L2f
            if (r9 == r2) goto Lf
            goto L34
        Lf:
            int r9 = r7.j
            if (r9 == r1) goto L6d
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r5 = "Unexpected start indicator: expected "
            r9.append(r5)
            int r5 = r7.j
            r9.append(r5)
            java.lang.String r5 = " more bytes"
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            com.opos.cmn.an.f.a.c(r4, r9)
            goto L6d
        L2f:
            java.lang.String r9 = "Unexpected start indicator reading extended header"
            com.opos.cmn.an.f.a.c(r4, r9)
        L34:
            r7.a(r0)
        L37:
            int r9 = r8.b()
            if (r9 <= 0) goto Lbe
            int r9 = r7.c
            if (r9 == 0) goto Lb5
            r4 = 0
            if (r9 == r0) goto L9e
            if (r9 == r3) goto L73
            if (r9 == r2) goto L49
            goto L37
        L49:
            int r9 = r8.b()
            int r5 = r7.j
            if (r5 != r1) goto L52
            goto L54
        L52:
            int r4 = r9 - r5
        L54:
            if (r4 <= 0) goto L5f
            int r9 = r9 - r4
            int r4 = r8.d()
            int r4 = r4 + r9
            r8.b(r4)
        L5f:
            com.opos.exoplayer.core.c.f.h r4 = r7.f7681a
            r4.a(r8)
            int r4 = r7.j
            if (r4 == r1) goto L37
            int r4 = r4 - r9
            r7.j = r4
            if (r4 != 0) goto L37
        L6d:
            com.opos.exoplayer.core.c.f.h r9 = r7.f7681a
            r9.b()
            goto L34
        L73:
            int r9 = r7.i
            r4 = 10
            int r9 = java.lang.Math.min(r4, r9)
            com.opos.exoplayer.core.i.o r4 = r7.b
            byte[] r4 = r4.f7839a
            boolean r9 = r7.a(r8, r4, r9)
            if (r9 == 0) goto L37
            int r9 = r7.i
            r4 = 0
            boolean r9 = r7.a(r8, r4, r9)
            if (r9 == 0) goto L37
            r7.c()
            com.opos.exoplayer.core.c.f.h r9 = r7.f7681a
            long r4 = r7.l
            boolean r6 = r7.k
            r9.a(r4, r6)
            r7.a(r2)
            goto L37
        L9e:
            com.opos.exoplayer.core.i.o r9 = r7.b
            byte[] r9 = r9.f7839a
            r5 = 9
            boolean r9 = r7.a(r8, r9, r5)
            if (r9 == 0) goto L37
            boolean r9 = r7.b()
            if (r9 == 0) goto Lb1
            r4 = r3
        Lb1:
            r7.a(r4)
            goto L37
        Lb5:
            int r9 = r8.b()
            r8.d(r9)
            goto L37
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.f.o.a(com.opos.exoplayer.core.i.p, boolean):void");
    }

    @Override // com.opos.exoplayer.core.c.f.u
    public void a(com.opos.exoplayer.core.i.w wVar, com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        this.e = wVar;
        this.f7681a.a(gVar, dVar);
    }

    private boolean a(com.opos.exoplayer.core.i.p pVar, byte[] bArr, int i) {
        int min = Math.min(pVar.b(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            pVar.d(min);
        } else {
            pVar.a(bArr, this.d, min);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }
}
