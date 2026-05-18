package com.hihonor.adsdk.base.f;

import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.f.a;
import com.hihonor.adsdk.base.f.d;
import com.hihonor.adsdk.base.i.i.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class d extends a {
    public d(BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.base.f.a
    public void hnadsa(final a.b bVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "start base dp internal.", new Object[0]);
        if (hnadsc()) {
            com.hihonor.adsdk.base.i.e.hnadsa(this.hnadsa).hnadsa(hnadsf()).hnadsb().hnadsa(new com.hihonor.adsdk.base.i.c() { // from class: fk1
                @Override // com.hihonor.adsdk.base.i.c
                public final void hnadsa(b bVar2) {
                    d.this.hnadsa(bVar, bVar2);
                }
            }).start();
        } else {
            hnadsa(false, 1008, com.hihonor.adsdk.base.init.i.hnadsa(), "BaseDpHandler baseAd is null", bVar);
        }
    }

    @Override // com.hihonor.adsdk.base.f.a
    public boolean hnadsd() {
        return true;
    }

    public abstract boolean hnadsf();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(a.b bVar, com.hihonor.adsdk.base.i.i.b bVar2) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "start base dp internal remoteResult code=" + bVar2.hnadsa() + ", msg= " + bVar2.hnadsc(), new Object[0]);
        hnadsa(bVar2.hnadsa() == 0, bVar2.hnadsa(), bVar2.hnadsd(), bVar2.hnadsc(), bVar);
    }
}
