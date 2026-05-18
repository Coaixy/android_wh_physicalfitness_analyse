package com.hihonor.adsdk.interstitial.adapter.b;

import android.app.Activity;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.j.j;
import com.hihonor.adsdk.common.f.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d extends a {
    private static final String j = "InterstitialImageTemplateThreeAdapter";

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a, com.hihonor.adsdk.interstitial.adapter.a
    public void a(BaseAd baseAd, Activity activity) {
        super.a(baseAd, activity);
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a
    public Boolean[] j() {
        if (u.hnadsk()) {
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            return new Boolean[]{bool, bool2, bool2, bool};
        }
        Boolean bool3 = Boolean.TRUE;
        Boolean bool4 = Boolean.FALSE;
        return new Boolean[]{bool3, bool4, bool4, bool3};
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a
    public void m() {
        super.m();
        k();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a
    public void n() {
        int b;
        int i;
        if (this.b == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage mContext is null", new Object[0]);
            return;
        }
        BaseAd baseAd = this.f4967a;
        if (baseAd == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage mBaseAd is null", new Object[0]);
            return;
        }
        float c = com.hihonor.adsdk.interstitial.e.c(baseAd);
        if (j.hnadsl() && !j.hnadsj()) {
            com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage device is foldingScreenFull", new Object[0]);
            b = (((com.hihonor.adsdk.interstitial.e.b() * 70) / 100) * 50) / 100;
        } else if (j.hnadsf(HnAds.get().getContext())) {
            com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage device is pad", new Object[0]);
            b = (((com.hihonor.adsdk.interstitial.e.b() * 60) / 100) * 50) / 100;
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage device is phone", new Object[0]);
            if (com.hihonor.adsdk.interstitial.e.h(this.f4967a)) {
                int a2 = (com.hihonor.adsdk.interstitial.e.a() * 80) / 100;
                b = (int) (a2 * c);
                i = a2;
                a(this.d, b, i);
                a(this.h, b, i);
                a(this.b, this.f4967a.getImages(), 0, this.h, this.f4967a.getTrackUrl());
                c();
            }
            b = (((com.hihonor.adsdk.interstitial.e.b() * 90) / 100) * 50) / 100;
        }
        i = (int) (b / c);
        a(this.d, b, i);
        a(this.h, b, i);
        a(this.b, this.f4967a.getImages(), 0, this.h, this.f4967a.getTrackUrl());
        c();
    }
}
