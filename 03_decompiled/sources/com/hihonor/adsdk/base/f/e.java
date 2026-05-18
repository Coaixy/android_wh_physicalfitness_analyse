package com.hihonor.adsdk.base.f;

import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.f.a;
import com.hihonor.adsdk.common.f.b0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e extends a {
    public e(BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.base.f.f
    public String hnadsa() {
        return "DefaultHandler";
    }

    @Override // com.hihonor.adsdk.base.f.a
    public int hnadsb() {
        return -1;
    }

    @Override // com.hihonor.adsdk.base.f.a
    public boolean hnadsd() {
        return false;
    }

    @Override // com.hihonor.adsdk.base.f.a
    public void hnadsa(a.b bVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "call startInternal", new Object[0]);
        b0.hnadsc(R.string.ads_page_unsupport);
        hnadsa(true, 0, 0, "Success", bVar);
    }
}
