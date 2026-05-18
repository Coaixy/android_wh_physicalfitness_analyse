package com.opos.mobad.q;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class d extends k implements com.opos.mobad.ad.c.c {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.ad.c.d f8613a;

    public d(com.opos.mobad.ad.c.d dVar) {
        super(dVar);
        this.f8613a = dVar;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        this.f8613a = null;
        super.b();
    }

    public final void g() {
        com.opos.mobad.ad.c.d dVar;
        if (c() == 5 || (dVar = this.f8613a) == null) {
            return;
        }
        dVar.c();
    }
}
