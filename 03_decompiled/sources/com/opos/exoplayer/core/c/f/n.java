package com.opos.exoplayer.core.c.f;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n implements h {

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.exoplayer.core.i.p f7680a;
    private final com.opos.exoplayer.core.c.j b;
    private final String c;
    private String d;
    private com.opos.exoplayer.core.c.n e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    public n() {
        this(null);
    }

    private void c(com.opos.exoplayer.core.i.p pVar) {
        int min = Math.min(pVar.b(), 4 - this.g);
        pVar.a(this.f7680a.f7840a, this.g, min);
        int i = this.g + min;
        this.g = i;
        if (i < 4) {
            return;
        }
        this.f7680a.c(0);
        if (!com.opos.exoplayer.core.c.j.a(this.f7680a.o(), this.b)) {
            this.g = 0;
            this.f = 1;
            return;
        }
        com.opos.exoplayer.core.c.j jVar = this.b;
        this.k = jVar.c;
        if (!this.h) {
            int i2 = jVar.d;
            this.j = (jVar.g * 1000000) / i2;
            this.e.a(Format.a(this.d, jVar.b, null, -1, 4096, jVar.e, i2, null, null, 0, this.c));
            this.h = true;
        }
        this.f7680a.c(0);
        this.e.a(this.f7680a, 4);
        this.f = 2;
    }

    private void d(com.opos.exoplayer.core.i.p pVar) {
        int min = Math.min(pVar.b(), this.k - this.g);
        this.e.a(pVar, min);
        int i = this.g + min;
        this.g = i;
        int i2 = this.k;
        if (i < i2) {
            return;
        }
        this.e.a(this.l, 1, i2, 0, null);
        this.l += this.j;
        this.g = 0;
        this.f = 0;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    public n(String str) {
        this.f = 0;
        com.opos.exoplayer.core.i.p pVar = new com.opos.exoplayer.core.i.p(4);
        this.f7680a = pVar;
        pVar.f7840a[0] = -1;
        this.b = new com.opos.exoplayer.core.c.j();
        this.c = str;
    }

    private void b(com.opos.exoplayer.core.i.p pVar) {
        byte[] bArr = pVar.f7840a;
        int c = pVar.c();
        for (int d = pVar.d(); d < c; d++) {
            byte b = bArr[d];
            boolean z = (b & 255) == 255;
            boolean z2 = this.i && (b & 224) == 224;
            this.i = z;
            if (z2) {
                pVar.c(d + 1);
                this.i = false;
                this.f7680a.f7840a[1] = bArr[d];
                this.g = 2;
                this.f = 1;
                return;
            }
        }
        pVar.c(c);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(long j, boolean z) {
        this.l = j;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        dVar.a();
        this.d = dVar.c();
        this.e = gVar.a(dVar.b(), 1);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.i.p pVar) {
        while (pVar.b() > 0) {
            int i = this.f;
            if (i == 0) {
                b(pVar);
            } else if (i == 1) {
                c(pVar);
            } else if (i == 2) {
                d(pVar);
            }
        }
    }
}
