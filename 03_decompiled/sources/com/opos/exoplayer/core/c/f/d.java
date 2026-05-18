package com.opos.exoplayer.core.c.f;

import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.drm.DrmInitData;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7667a = {73, 68, 51};
    private final boolean b;
    private final com.opos.exoplayer.core.i.o c;
    private final com.opos.exoplayer.core.i.p d;
    private final String e;
    private String f;
    private com.opos.exoplayer.core.c.n g;
    private com.opos.exoplayer.core.c.n h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private long n;
    private int o;
    private long p;
    private com.opos.exoplayer.core.c.n q;
    private long r;

    public d(boolean z) {
        this(z, null);
    }

    private void c() {
        this.i = 0;
        this.j = 0;
        this.k = 256;
    }

    private void d() {
        this.i = 1;
        this.j = f7667a.length;
        this.o = 0;
        this.d.c(0);
    }

    private void e() {
        this.i = 2;
        this.j = 0;
    }

    private void f() {
        this.h.a(this.d, 10);
        this.d.c(6);
        a(this.h, 0L, 10, this.d.t() + 10);
    }

    private void g() {
        this.c.a(0);
        if (this.m) {
            this.c.b(10);
        } else {
            int i = 2;
            int c = this.c.c(2) + 1;
            if (c != 2) {
                com.opos.cmn.an.f.a.c("AdtsReader", "Detected audio object type: " + c + ", but assuming AAC LC.");
            } else {
                i = c;
            }
            int c2 = this.c.c(4);
            this.c.b(1);
            byte[] a2 = com.opos.exoplayer.core.i.f.a(i, c2, this.c.c(3));
            Pair<Integer, Integer> a3 = com.opos.exoplayer.core.i.f.a(a2);
            Format a4 = Format.a(this.f, MimeTypes.AUDIO_AAC, null, -1, -1, ((Integer) a3.second).intValue(), ((Integer) a3.first).intValue(), Collections.singletonList(a2), null, 0, this.e);
            this.n = 1024000000 / a4.s;
            this.g.a(a4);
            this.m = true;
        }
        this.c.b(4);
        int c3 = this.c.c(13);
        int i2 = c3 - 7;
        if (this.l) {
            i2 = c3 - 9;
        }
        a(this.g, this.n, 0, i2);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        c();
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    public d(boolean z, String str) {
        this.c = new com.opos.exoplayer.core.i.o(new byte[7]);
        this.d = new com.opos.exoplayer.core.i.p(Arrays.copyOf(f7667a, 10));
        c();
        this.b = z;
        this.e = str;
    }

    private void b(com.opos.exoplayer.core.i.p pVar) {
        int i;
        byte[] bArr = pVar.f7840a;
        int d = pVar.d();
        int c = pVar.c();
        while (d < c) {
            int i2 = d + 1;
            byte b = bArr[d];
            int i3 = b & 255;
            int i4 = this.k;
            if (i4 != 512 || i3 < 240 || i3 == 255) {
                int i5 = i4 | i3;
                if (i5 != 329) {
                    if (i5 == 511) {
                        this.k = 512;
                    } else if (i5 == 836) {
                        i = 1024;
                    } else if (i5 == 1075) {
                        d();
                    } else if (i4 != 256) {
                        this.k = 256;
                    }
                    d = i2;
                } else {
                    i = 768;
                }
                this.k = i;
                d = i2;
            } else {
                this.l = (b & 1) == 0;
                e();
            }
            pVar.c(i2);
            return;
        }
        pVar.c(d);
    }

    private void c(com.opos.exoplayer.core.i.p pVar) {
        int min = Math.min(pVar.b(), this.o - this.j);
        this.q.a(pVar, min);
        int i = this.j + min;
        this.j = i;
        int i2 = this.o;
        if (i == i2) {
            this.q.a(this.p, 1, i2, 0, null);
            this.p += this.r;
            c();
        }
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(long j, boolean z) {
        this.p = j;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        dVar.a();
        this.f = dVar.c();
        this.g = gVar.a(dVar.b(), 1);
        if (!this.b) {
            this.h = new com.opos.exoplayer.core.c.d();
            return;
        }
        dVar.a();
        com.opos.exoplayer.core.c.n a2 = gVar.a(dVar.b(), 4);
        this.h = a2;
        a2.a(Format.a(dVar.c(), MimeTypes.APPLICATION_ID3, (String) null, -1, (DrmInitData) null));
    }

    private void a(com.opos.exoplayer.core.c.n nVar, long j, int i, int i2) {
        this.i = 3;
        this.j = i;
        this.q = nVar;
        this.r = j;
        this.o = i2;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.i.p pVar) {
        while (pVar.b() > 0) {
            int i = this.i;
            if (i == 0) {
                b(pVar);
            } else if (i != 1) {
                if (i == 2) {
                    if (a(pVar, this.c.f7839a, this.l ? 7 : 5)) {
                        g();
                    }
                } else if (i == 3) {
                    c(pVar);
                }
            } else if (a(pVar, this.d.f7840a, 10)) {
                f();
            }
        }
    }

    private boolean a(com.opos.exoplayer.core.i.p pVar, byte[] bArr, int i) {
        int min = Math.min(pVar.b(), i - this.j);
        pVar.a(bArr, this.j, min);
        int i2 = this.j + min;
        this.j = i2;
        return i2 == i;
    }
}
