package com.hihonor.adsdk.interstitial;

import com.hihonor.adsdk.base.api.interstitial.InterstitialAdLoadListener;
import com.hihonor.adsdk.base.api.interstitial.InterstitialExpressAd;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d extends com.hihonor.adsdk.base.mediation.core.imp.c<InterstitialExpressAd, c> {
    private static final String b = "InterstitialManager";

    /* renamed from: a, reason: collision with root package name */
    private InterstitialAdLoadListener f4972a;

    public d(InterstitialAdLoadListener interstitialAdLoadListener) {
        this.f4972a = interstitialAdLoadListener;
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.c
    public void hnadsa(List<InterstitialExpressAd> list) {
        com.hihonor.adsdk.common.b.b.hnadsc(b, "callBackSuccess", new Object[0]);
        if (this.f4972a != null) {
            hnadsa((List) list, true);
            this.f4972a.onAdLoaded(list.get(0));
        }
        a.a().a(this.hnadsa.getSlotId());
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.c
    public int hnadsd() {
        return 5;
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.c
    public void hnadsa(String str, String str2) {
        com.hihonor.adsdk.common.b.b.hnadsc(b, "callBackFail errorCode:" + str + "; errorMsg:" + str2, new Object[0]);
        if (this.f4972a != null) {
            hnadsb(str, str2);
            this.f4972a.onFailed(str, str2);
        }
        a.a().a(this.hnadsa.getSlotId());
    }
}
