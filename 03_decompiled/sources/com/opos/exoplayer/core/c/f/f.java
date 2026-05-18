package com.opos.exoplayer.core.c.f;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f implements h {
    private final String b;
    private String c;
    private com.opos.exoplayer.core.c.n d;
    private int f;
    private int g;
    private long h;
    private Format i;
    private int j;
    private long k;

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.exoplayer.core.i.p f7669a = new com.opos.exoplayer.core.i.p(new byte[18]);
    private int e = 0;

    public f(String str) {
        this.b = str;
    }

    private void c() {
        byte[] bArr = this.f7669a.f7840a;
        if (this.i == null) {
            Format a2 = com.opos.exoplayer.core.a.h.a(bArr, this.c, this.b, null);
            this.i = a2;
            this.d.a(a2);
        }
        this.j = com.opos.exoplayer.core.a.h.b(bArr);
        this.h = (int) ((com.opos.exoplayer.core.a.h.a(bArr) * 1000000) / this.i.s);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    private boolean b(com.opos.exoplayer.core.i.p pVar) {
        while (pVar.b() > 0) {
            int i = this.g << 8;
            this.g = i;
            int g = i | pVar.g();
            this.g = g;
            if (com.opos.exoplayer.core.a.h.a(g)) {
                byte[] bArr = this.f7669a.f7840a;
                int i2 = this.g;
                bArr[0] = (byte) ((i2 >> 24) & 255);
                bArr[1] = (byte) ((i2 >> 16) & 255);
                bArr[2] = (byte) ((i2 >> 8) & 255);
                bArr[3] = (byte) (i2 & 255);
                this.f = 4;
                this.g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(long j, boolean z) {
        this.k = j;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        dVar.a();
        this.c = dVar.c();
        this.d = gVar.a(dVar.b(), 1);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.i.p pVar) {
        while (pVar.b() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(pVar.b(), this.j - this.f);
                        this.d.a(pVar, min);
                        int i2 = this.f + min;
                        this.f = i2;
                        int i3 = this.j;
                        if (i2 == i3) {
                            this.d.a(this.k, 1, i3, 0, null);
                            this.k += this.h;
                            this.e = 0;
                        }
                    }
                } else if (a(pVar, this.f7669a.f7840a, 18)) {
                    c();
                    this.f7669a.c(0);
                    this.d.a(this.f7669a, 18);
                    this.e = 2;
                }
            } else if (b(pVar)) {
                this.e = 1;
            }
        }
    }

    private boolean a(com.opos.exoplayer.core.i.p pVar, byte[] bArr, int i) {
        int min = Math.min(pVar.b(), i - this.f);
        pVar.a(bArr, this.f, min);
        int i2 = this.f + min;
        this.f = i2;
        return i2 == i;
    }
}
