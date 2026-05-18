package com.opos.mobad.q;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class i extends j implements com.opos.mobad.ad.f.b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.ad.f.c f8622a;

    public i(com.opos.mobad.ad.f.c cVar) {
        super(cVar);
        this.f8622a = cVar;
    }

    public void e(String str) {
        com.opos.mobad.ad.f.c cVar;
        if (5 == c() || (cVar = this.f8622a) == null) {
            return;
        }
        cVar.a(str);
    }

    public void h() {
    }

    public void i() {
    }

    public View j() {
        return null;
    }

    public boolean k() {
        return false;
    }

    public final void l() {
        com.opos.mobad.ad.f.c cVar;
        if (5 == c() || (cVar = this.f8622a) == null) {
            return;
        }
        cVar.a(0L);
    }

    @Override // com.opos.mobad.q.j
    public void m() {
        com.opos.mobad.ad.f.c cVar;
        if (5 == c() || (cVar = this.f8622a) == null) {
            return;
        }
        cVar.b();
    }
}
