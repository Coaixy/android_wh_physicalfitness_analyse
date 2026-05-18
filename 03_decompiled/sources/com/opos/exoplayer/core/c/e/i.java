package com.opos.exoplayer.core.c.e;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.i.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private final e f7659a = new e();
    private n b;
    private com.opos.exoplayer.core.c.g c;
    private g d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private b j;
    private long k;
    private boolean l;
    private boolean m;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        Format f7660a;
        g b;
    }

    public static final class c implements g {
        private c() {
        }

        @Override // com.opos.exoplayer.core.c.e.g
        public long a(long j) {
            return 0L;
        }

        @Override // com.opos.exoplayer.core.c.e.g
        public l c() {
            return new l.b(-9223372036854775807L);
        }

        @Override // com.opos.exoplayer.core.c.e.g
        public long a(com.opos.exoplayer.core.c.f fVar) {
            return -1L;
        }
    }

    private int a(com.opos.exoplayer.core.c.f fVar) {
        boolean z = true;
        while (z) {
            if (!this.f7659a.a(fVar)) {
                this.h = 3;
                return -1;
            }
            this.k = fVar.c() - this.f;
            z = a(this.f7659a.c(), this.f, this.j);
            if (z) {
                this.f = fVar.c();
            }
        }
        Format format = this.j.f7660a;
        this.i = format.s;
        if (!this.m) {
            this.b.a(format);
            this.m = true;
        }
        g gVar = this.j.b;
        if (gVar != null) {
            this.d = gVar;
        } else if (fVar.d() == -1) {
            this.d = new c();
        } else {
            f b2 = this.f7659a.b();
            this.d = new com.opos.exoplayer.core.c.e.c(this.f, fVar.d(), this, b2.e + b2.f, b2.c);
        }
        this.j = null;
        this.h = 2;
        this.f7659a.d();
        return 0;
    }

    private int b(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        long a2 = this.d.a(fVar);
        if (a2 >= 0) {
            kVar.f7699a = a2;
            return 1;
        }
        if (a2 < -1) {
            c(-(a2 + 2));
        }
        if (!this.l) {
            this.c.a(this.d.c());
            this.l = true;
        }
        if (this.k <= 0 && !this.f7659a.a(fVar)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        p c2 = this.f7659a.c();
        long b2 = b(c2);
        if (b2 >= 0) {
            long j = this.g;
            if (j + b2 >= this.e) {
                long a3 = a(j);
                this.b.a(c2, c2.c());
                this.b.a(a3, 1, c2.c(), 0, null);
                this.e = -1L;
            }
        }
        this.g += b2;
        return 0;
    }

    public abstract boolean a(p pVar, long j, b bVar);

    public abstract long b(p pVar);

    public void c(long j) {
        this.g = j;
    }

    public final int a(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        int i = this.h;
        if (i == 0) {
            return a(fVar);
        }
        if (i != 1) {
            if (i == 2) {
                return b(fVar, kVar);
            }
            throw new IllegalStateException();
        }
        fVar.b((int) this.f);
        this.h = 2;
        return 0;
    }

    public long b(long j) {
        return (this.i * j) / 1000000;
    }

    public long a(long j) {
        return (j * 1000000) / this.i;
    }

    public final void a(long j, long j2) {
        this.f7659a.a();
        if (j == 0) {
            a(!this.l);
        } else if (this.h != 0) {
            this.e = this.d.a(j2);
            this.h = 2;
        }
    }

    public void a(com.opos.exoplayer.core.c.g gVar, n nVar) {
        this.c = gVar;
        this.b = nVar;
        a(true);
    }

    public void a(boolean z) {
        int i;
        if (z) {
            this.j = new b();
            this.f = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.h = i;
        this.e = -1L;
        this.g = 0L;
    }
}
