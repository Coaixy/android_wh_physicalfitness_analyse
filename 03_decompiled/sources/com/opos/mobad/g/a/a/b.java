package com.opos.mobad.g.a.a;

import com.opos.mobad.ad.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements b.a, o {

    /* renamed from: a, reason: collision with root package name */
    private p f8249a;
    private int b;

    public b(int i, p pVar) {
        this.b = i;
        this.f8249a = pVar;
    }

    @Override // com.opos.mobad.ad.b.a
    public void a() {
        this.f8249a.d(this.b);
    }

    @Override // com.opos.mobad.ad.b.a
    public void b() {
        this.f8249a.e(this.b);
    }

    @Override // com.opos.mobad.g.a.a.o
    public void a(int i, int i2, String str) {
        com.opos.cmn.an.f.a.b("AdDelegateListener", "onChannelFailed =" + this.b + "," + i + ",code=" + i2 + ",msg=" + str);
        this.f8249a.a(m.a(this.b, i, i2, str));
    }

    @Override // com.opos.mobad.ad.b.a
    public void a(int i, String str) {
        a(this.b, i, str);
    }
}
