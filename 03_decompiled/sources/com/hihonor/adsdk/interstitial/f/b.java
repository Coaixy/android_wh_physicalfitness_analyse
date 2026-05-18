package com.hihonor.adsdk.interstitial.f;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.interstitial.InterstitialAdLoadListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b implements IAdLoad<InterstitialAdLoadListener> {
    private static final String c = "InterstitialMediationLoader";

    /* renamed from: a, reason: collision with root package name */
    protected AdSlot f4975a;
    protected InterstitialAdLoadListener b;

    @Override // com.hihonor.adsdk.base.api.IAdLoad
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void setAdLoadListener(InterstitialAdLoadListener interstitialAdLoadListener) {
        this.b = interstitialAdLoadListener;
    }

    @Override // com.hihonor.adsdk.base.api.IAdLoad
    public void loadAd() {
        com.hihonor.adsdk.interstitial.a.a().a(this.f4975a, this.b);
    }

    @Override // com.hihonor.adsdk.base.api.IAdLoad
    public void setAdSlot(AdSlot adSlot) {
        this.f4975a = adSlot;
    }
}
