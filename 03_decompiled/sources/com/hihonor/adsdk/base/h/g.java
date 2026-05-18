package com.hihonor.adsdk.base.h;

import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.net.m;
import okhttp3.RequestBody;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g extends b {
    public g(int i) {
        super(i);
    }

    @Override // com.hihonor.adsdk.base.h.b
    public String hnadsa() {
        return c.h2.hnadsc;
    }

    @Override // com.hihonor.adsdk.base.h.b
    public boolean hnadsb() {
        return true;
    }

    @Override // com.hihonor.adsdk.base.h.b
    public void hnadsa(com.hihonor.adsdk.base.net.e eVar, RequestBody requestBody, com.hihonor.adsdk.base.net.f<BaseAdInfoResp> fVar) {
        m.hnadsb().hnadsc().hnadsc(eVar.hnadsb(), requestBody).hnadsa(fVar);
    }
}
