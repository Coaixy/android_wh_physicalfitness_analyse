package com.hihonor.adsdk.interstitial;

import com.hihonor.adsdk.base.api.interstitial.InterstitialExpressAd;
import com.hihonor.adsdk.base.mediation.adn.AdnAdapter;
import com.hihonor.adsdk.base.mediation.interfaces.BaseAdapter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c extends com.hihonor.adsdk.base.mediation.core.imp.b<InterstitialExpressAd> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4971a = "InterstitialInstance";

    public c(com.hihonor.adsdk.base.mediation.core.imp.a aVar) {
        super(aVar);
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.b
    public BaseAdapter<InterstitialExpressAd> hnadsa() {
        BaseAdapter<InterstitialExpressAd> interstitialAd = AdnAdapter.getInterstitialAd(hnadsn(), this.hnadsf);
        if (interstitialAd != null) {
            com.hihonor.adsdk.common.b.b.hnadsa(f4971a, (Object) "createAdapter success");
            interstitialAd.setAdEventListener(this);
        }
        return interstitialAd;
    }
}
