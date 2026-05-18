package com.hihonor.adsdk.base.f.l;

import android.text.TextUtils;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends e {
    private static final String hnadsf = "BaiduMiniAppHandler";

    public b(BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.base.f.f
    public String hnadsa() {
        return hnadsf;
    }

    @Override // com.hihonor.adsdk.base.f.l.c
    public String hnadsf() {
        return HnAds.get().getContext().getString(R.string.ads_app_name_bai_du);
    }

    @Override // com.hihonor.adsdk.base.f.l.c
    public String hnadsg() {
        return (hnadsc() && !TextUtils.isEmpty(this.hnadsa.getAppPackage())) ? this.hnadsa.getAppPackage() : c.q.hnadsa;
    }

    @Override // com.hihonor.adsdk.base.f.l.c
    public int hnadsh() {
        return 108;
    }
}
