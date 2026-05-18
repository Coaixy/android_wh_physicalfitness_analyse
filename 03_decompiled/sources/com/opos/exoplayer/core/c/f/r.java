package com.opos.exoplayer.core.c.f;

import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class r implements u {

    /* renamed from: a, reason: collision with root package name */
    private final q f7684a;
    private final com.opos.exoplayer.core.i.p b = new com.opos.exoplayer.core.i.p(32);
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public r(q qVar) {
        this.f7684a = qVar;
    }

    @Override // com.opos.exoplayer.core.c.f.u
    public void a() {
        this.f = true;
    }

    @Override // com.opos.exoplayer.core.c.f.u
    public void a(com.opos.exoplayer.core.i.p pVar, boolean z) {
        int d = z ? pVar.d() + pVar.g() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            pVar.c(d);
            this.d = 0;
        }
        while (pVar.b() > 0) {
            int i = this.d;
            if (i < 3) {
                if (i == 0) {
                    int g = pVar.g();
                    pVar.c(pVar.d() - 1);
                    if (g == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(pVar.b(), 3 - this.d);
                pVar.a(this.b.f7840a, this.d, min);
                int i2 = this.d + min;
                this.d = i2;
                if (i2 == 3) {
                    this.b.a(3);
                    this.b.d(1);
                    int g2 = this.b.g();
                    int g3 = this.b.g();
                    this.e = (g2 & 128) != 0;
                    this.c = (((g2 & 15) << 8) | g3) + 3;
                    int e = this.b.e();
                    int i3 = this.c;
                    if (e < i3) {
                        com.opos.exoplayer.core.i.p pVar2 = this.b;
                        byte[] bArr = pVar2.f7840a;
                        pVar2.a(Math.min(4098, Math.max(i3, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.b.f7840a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(pVar.b(), this.c - this.d);
                pVar.a(this.b.f7840a, this.d, min2);
                int i4 = this.d + min2;
                this.d = i4;
                int i5 = this.c;
                if (i4 != i5) {
                    continue;
                } else {
                    if (!this.e) {
                        this.b.a(i5);
                    } else {
                        if (y.a(this.b.f7840a, 0, i5, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.a(this.c - 4);
                    }
                    this.f7684a.a(this.b);
                    this.d = 0;
                }
            }
        }
    }

    @Override // com.opos.exoplayer.core.c.f.u
    public void a(com.opos.exoplayer.core.i.w wVar, com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        this.f7684a.a(wVar, gVar, dVar);
        this.f = true;
    }
}
