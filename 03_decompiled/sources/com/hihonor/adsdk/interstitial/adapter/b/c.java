package com.hihonor.adsdk.interstitial.adapter.b;

import android.app.Activity;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.j.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c extends a {
    private static final String j = "InterstitialImageTemplateOneAdapter";

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a, com.hihonor.adsdk.interstitial.adapter.a
    public void a(BaseAd baseAd, Activity activity) {
        super.a(baseAd, activity);
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a
    public Boolean[] j() {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        return new Boolean[]{bool, bool, bool2, bool2};
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a
    public void m() {
        super.m();
        k();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.b.a
    public void n() {
        int i;
        int i2;
        int a2;
        int a3;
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
            a2 = (com.hihonor.adsdk.interstitial.e.a() * 80) / 100;
            a3 = a();
        } else {
            if (!j.hnadsf(HnAds.get().getContext())) {
                com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage device is phone", new Object[0]);
                int b = (com.hihonor.adsdk.interstitial.e.b() * 80) / 100;
                i = (int) (b / c);
                i2 = b;
                a(this.d, i2, i);
                a(this.h, i2, i);
                a(this.b, this.f4967a.getImages(), 0, this.h, this.f4967a.getTrackUrl());
            }
            com.hihonor.adsdk.common.b.b.hnadsc(j, "setViewLoadImage device is pad", new Object[0]);
            a2 = (com.hihonor.adsdk.interstitial.e.a() * 80) / 100;
            a3 = a();
        }
        i = a2 - a3;
        i2 = (int) (i * c);
        a(this.d, i2, i);
        a(this.h, i2, i);
        a(this.b, this.f4967a.getImages(), 0, this.h, this.f4967a.getTrackUrl());
    }
}
