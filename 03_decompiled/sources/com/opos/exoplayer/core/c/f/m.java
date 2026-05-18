package com.opos.exoplayer.core.c.f;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import java.util.Collections;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m implements h {

    /* renamed from: a, reason: collision with root package name */
    private final String f7679a;
    private final com.opos.exoplayer.core.i.p b;
    private final com.opos.exoplayer.core.i.o c;
    private com.opos.exoplayer.core.c.n d;
    private Format e;
    private String f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;

    public m(@Nullable String str) {
        this.f7679a = str;
        com.opos.exoplayer.core.i.p pVar = new com.opos.exoplayer.core.i.p(1024);
        this.b = pVar;
        this.c = new com.opos.exoplayer.core.i.o(pVar.f7840a);
    }

    private void c(com.opos.exoplayer.core.i.o oVar) {
        int i;
        int c = oVar.c(3);
        this.o = c;
        if (c == 0) {
            i = 8;
        } else {
            if (c != 1) {
                if (c == 3 || c == 4 || c == 5) {
                    oVar.b(6);
                    return;
                } else {
                    if (c == 6 || c == 7) {
                        oVar.b(1);
                        return;
                    }
                    return;
                }
            }
            i = 9;
        }
        oVar.b(i);
    }

    private int d(com.opos.exoplayer.core.i.o oVar) {
        int a2 = oVar.a();
        Pair<Integer, Integer> a3 = com.opos.exoplayer.core.i.f.a(oVar, true);
        this.r = ((Integer) a3.first).intValue();
        this.t = ((Integer) a3.second).intValue();
        return a2 - oVar.a();
    }

    private int e(com.opos.exoplayer.core.i.o oVar) {
        int c;
        if (this.o != 0) {
            throw new com.opos.exoplayer.core.o();
        }
        int i = 0;
        do {
            c = oVar.c(8);
            i += c;
        } while (c == 255);
        return i;
    }

    private static long f(com.opos.exoplayer.core.i.o oVar) {
        return oVar.c((oVar.c(2) + 1) * 8);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        this.g = 0;
        this.l = false;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    private void a(int i) {
        this.b.a(i);
        this.c.a(this.b.f7840a);
    }

    private void b(com.opos.exoplayer.core.i.o oVar) {
        boolean e;
        int c = oVar.c(1);
        int c2 = c == 1 ? oVar.c(1) : 0;
        this.m = c2;
        if (c2 != 0) {
            throw new com.opos.exoplayer.core.o();
        }
        if (c == 1) {
            f(oVar);
        }
        if (!oVar.e()) {
            throw new com.opos.exoplayer.core.o();
        }
        this.n = oVar.c(6);
        int c3 = oVar.c(4);
        int c4 = oVar.c(3);
        if (c3 != 0 || c4 != 0) {
            throw new com.opos.exoplayer.core.o();
        }
        if (c == 0) {
            int b = oVar.b();
            int d = d(oVar);
            oVar.a(b);
            byte[] bArr = new byte[(d + 7) / 8];
            oVar.a(bArr, 0, d);
            Format a2 = Format.a(this.f, MimeTypes.AUDIO_AAC, null, -1, -1, this.t, this.r, Collections.singletonList(bArr), null, 0, this.f7679a);
            if (!a2.equals(this.e)) {
                this.e = a2;
                this.s = 1024000000 / a2.s;
                this.d.a(a2);
            }
        } else {
            oVar.b(((int) f(oVar)) - d(oVar));
        }
        c(oVar);
        boolean e2 = oVar.e();
        this.p = e2;
        this.q = 0L;
        if (e2) {
            if (c == 1) {
                this.q = f(oVar);
            } else {
                do {
                    e = oVar.e();
                    this.q = (this.q << 8) + oVar.c(8);
                } while (e);
            }
        }
        if (oVar.e()) {
            oVar.b(8);
        }
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(long j, boolean z) {
        this.k = j;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        dVar.a();
        this.d = gVar.a(dVar.b(), 1);
        this.f = dVar.c();
    }

    private void a(com.opos.exoplayer.core.i.o oVar) {
        if (!oVar.e()) {
            this.l = true;
            b(oVar);
        } else if (!this.l) {
            return;
        }
        if (this.m != 0) {
            throw new com.opos.exoplayer.core.o();
        }
        if (this.n != 0) {
            throw new com.opos.exoplayer.core.o();
        }
        a(oVar, e(oVar));
        if (this.p) {
            oVar.b((int) this.q);
        }
    }

    private void a(com.opos.exoplayer.core.i.o oVar, int i) {
        int b = oVar.b();
        if ((b & 7) == 0) {
            this.b.c(b >> 3);
        } else {
            oVar.a(this.b.f7840a, 0, i * 8);
            this.b.c(0);
        }
        this.d.a(this.b, i);
        this.d.a(this.k, 1, i, 0, null);
        this.k += this.s;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.i.p pVar) {
        while (pVar.b() > 0) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    int g = pVar.g();
                    if ((g & 224) == 224) {
                        this.j = g;
                        this.g = 2;
                    } else if (g != 86) {
                        this.g = 0;
                    }
                } else if (i == 2) {
                    int g2 = ((this.j & (-225)) << 8) | pVar.g();
                    this.i = g2;
                    if (g2 > this.b.f7840a.length) {
                        a(g2);
                    }
                    this.h = 0;
                    this.g = 3;
                } else if (i == 3) {
                    int min = Math.min(pVar.b(), this.i - this.h);
                    pVar.a(this.c.f7839a, this.h, min);
                    int i2 = this.h + min;
                    this.h = i2;
                    if (i2 == this.i) {
                        this.c.a(0);
                        a(this.c);
                        this.g = 0;
                    }
                }
            } else if (pVar.g() == 86) {
                this.g = 1;
            }
        }
    }
}
