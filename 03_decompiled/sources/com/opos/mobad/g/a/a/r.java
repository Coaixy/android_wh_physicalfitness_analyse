package com.opos.mobad.g.a.a;

import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r<P> implements com.opos.mobad.ad.d.a<P> {

    /* renamed from: a, reason: collision with root package name */
    private final int f8271a;
    private final p b;

    public r(int i, p pVar) {
        this.f8271a = i;
        this.b = pVar;
    }

    @Override // com.opos.mobad.ad.d.a
    public void a(int i, String str) {
        com.opos.cmn.an.f.a.a("delegator", "delegator onAdFailed adChannel:" + this.f8271a + ", code:" + i + ", msg:" + str);
        p pVar = this.b;
        int i2 = this.f8271a;
        pVar.a(m.a(i2, i2, i, str));
    }

    @Override // com.opos.mobad.ad.d.a
    public void a(List<P> list) {
        HashMap hashMap;
        p pVar = this.b;
        if (pVar instanceof s) {
            hashMap = ((s) pVar).f8272a;
        } else {
            if (!(pVar instanceof t)) {
                com.opos.cmn.an.f.a.a("delegator", "delegator instance error");
                com.opos.cmn.an.f.a.a("delegator", "delegator onAdReady:" + this.f8271a);
                this.b.d(this.f8271a);
            }
            hashMap = ((t) pVar).f8273a;
        }
        hashMap.put(Integer.valueOf(this.f8271a), list);
        com.opos.cmn.an.f.a.a("delegator", "delegator onAdReady:" + this.f8271a);
        this.b.d(this.f8271a);
    }
}
