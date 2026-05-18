package com.opos.exoplayer.core.c.f;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.a.a;
import com.opos.exoplayer.core.c.f.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements h {

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.exoplayer.core.i.o f7665a;
    private final com.opos.exoplayer.core.i.p b;
    private final String c;
    private String d;
    private com.opos.exoplayer.core.c.n e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private Format j;
    private int k;
    private long l;

    public b() {
        this(null);
    }

    private void c() {
        this.f7665a.a(0);
        a.C0874a a2 = com.opos.exoplayer.core.a.a.a(this.f7665a);
        Format format = this.j;
        if (format == null || a2.d != format.r || a2.c != format.s || a2.f7565a != format.f) {
            Format a3 = Format.a(this.d, a2.f7565a, null, -1, -1, a2.d, a2.c, null, null, 0, this.c);
            this.j = a3;
            this.e.a(a3);
        }
        this.k = a2.e;
        this.i = (a2.f * 1000000) / this.j.s;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    public b(String str) {
        com.opos.exoplayer.core.i.o oVar = new com.opos.exoplayer.core.i.o(new byte[128]);
        this.f7665a = oVar;
        this.b = new com.opos.exoplayer.core.i.p(oVar.f7839a);
        this.f = 0;
        this.c = str;
    }

    private boolean b(com.opos.exoplayer.core.i.p pVar) {
        while (true) {
            boolean z = false;
            if (pVar.b() <= 0) {
                return false;
            }
            if (this.h) {
                int g = pVar.g();
                if (g == 119) {
                    this.h = false;
                    return true;
                }
                if (g != 11) {
                    this.h = z;
                }
                z = true;
                this.h = z;
            } else {
                if (pVar.g() != 11) {
                    this.h = z;
                }
                z = true;
                this.h = z;
            }
        }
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
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(pVar.b(), this.k - this.g);
                        this.e.a(pVar, min);
                        int i2 = this.g + min;
                        this.g = i2;
                        int i3 = this.k;
                        if (i2 == i3) {
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.i;
                            this.f = 0;
                        }
                    }
                } else if (a(pVar, this.b.f7840a, 128)) {
                    c();
                    this.b.c(0);
                    this.e.a(this.b, 128);
                    this.f = 2;
                }
            } else if (b(pVar)) {
                this.f = 1;
                byte[] bArr = this.b.f7840a;
                bArr[0] = 11;
                bArr[1] = 119;
                this.g = 2;
            }
        }
    }

    private boolean a(com.opos.exoplayer.core.i.p pVar, byte[] bArr, int i) {
        int min = Math.min(pVar.b(), i - this.g);
        pVar.a(bArr, this.g, min);
        int i2 = this.g + min;
        this.g = i2;
        return i2 == i;
    }
}
