package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a2 extends j {
    public a2(q qVar, n nVar, w wVar, int i, w wVar2) {
        super(qVar, nVar, wVar, i, wVar2);
    }

    @Override // com.geetest.gtc4.j, com.geetest.gtc4.w
    public final w g() {
        return this;
    }

    @Override // com.geetest.gtc4.w
    public final w h() {
        return this;
    }

    @Override // com.geetest.gtc4.j
    public final z i() {
        g gVar = new g(4);
        q qVar = this.f4472a;
        if (qVar != null) {
            gVar.a(qVar);
        }
        n nVar = this.b;
        if (nVar != null) {
            gVar.a(nVar);
        }
        w wVar = this.c;
        if (wVar != null) {
            gVar.a(wVar.g());
        }
        int i = this.d;
        gVar.a(new p2(i == 0, i, this.e));
        return new m2(gVar);
    }
}
