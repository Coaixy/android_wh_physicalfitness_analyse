package com.opos.exoplayer.core.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class u implements l {

    /* renamed from: a, reason: collision with root package name */
    private final e f7845a;
    private boolean b;
    private long c;
    private long d;
    private com.opos.exoplayer.core.p e = com.opos.exoplayer.core.p.f7875a;

    public u(e eVar) {
        this.f7845a = eVar;
    }

    @Override // com.opos.exoplayer.core.i.l
    public com.opos.exoplayer.core.p a(com.opos.exoplayer.core.p pVar) {
        if (this.b) {
            a(d());
        }
        this.e = pVar;
        return pVar;
    }

    public void b() {
        if (this.b) {
            a(d());
            this.b = false;
        }
    }

    @Override // com.opos.exoplayer.core.i.l
    public long d() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long a2 = this.f7845a.a() - this.d;
        com.opos.exoplayer.core.p pVar = this.e;
        return j + (pVar.b == 1.0f ? com.opos.exoplayer.core.b.b(a2) : pVar.a(a2));
    }

    @Override // com.opos.exoplayer.core.i.l
    public com.opos.exoplayer.core.p e() {
        return this.e;
    }

    public void a() {
        if (this.b) {
            return;
        }
        this.d = this.f7845a.a();
        this.b = true;
    }

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.f7845a.a();
        }
    }
}
