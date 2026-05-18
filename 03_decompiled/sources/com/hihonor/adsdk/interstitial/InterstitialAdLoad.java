package com.hihonor.adsdk.interstitial;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.interstitial.InterstitialAdLoadListener;
import com.hihonor.adsdk.base.mediation.core.imp.AdManager;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class InterstitialAdLoad {
    private final IAdLoad<InterstitialAdLoadListener> adLoad;

    @Keep
    public static class Builder {
        private final IAdLoad<InterstitialAdLoadListener> adLoad = new AdManager(new com.hihonor.adsdk.interstitial.f.a(), new com.hihonor.adsdk.interstitial.f.b());

        public InterstitialAdLoad build() {
            return new InterstitialAdLoad(this);
        }

        public Builder setAdSlot(AdSlot adSlot) {
            this.adLoad.setAdSlot(adSlot);
            return this;
        }

        public Builder setInterstitialAdLoadListener(InterstitialAdLoadListener interstitialAdLoadListener) {
            this.adLoad.setAdLoadListener(interstitialAdLoadListener);
            return this;
        }
    }

    public void loadAd() {
        this.adLoad.loadAd();
    }

    private InterstitialAdLoad(Builder builder) {
        this.adLoad = builder.adLoad;
    }
}
