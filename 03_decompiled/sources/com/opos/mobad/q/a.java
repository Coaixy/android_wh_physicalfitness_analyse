package com.opos.mobad.q;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends j implements com.opos.mobad.ad.a.b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.ad.a.c f8612a;

    public a(com.opos.mobad.ad.a.c cVar) {
        super(cVar);
        this.f8612a = cVar;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        if (this.f8612a != null) {
            this.f8612a = null;
        }
        super.b();
    }

    public final void h() {
        com.opos.mobad.ad.a.c cVar;
        if (5 == c() || (cVar = this.f8612a) == null) {
            return;
        }
        cVar.a(0L);
    }

    public final void i() {
        com.opos.mobad.ad.a.c cVar;
        if (c() == 5 || (cVar = this.f8612a) == null) {
            return;
        }
        cVar.a("");
    }
}
