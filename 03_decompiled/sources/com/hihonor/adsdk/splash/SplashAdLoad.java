package com.hihonor.adsdk.splash;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.splash.SplashAdLoadListener;
import com.hihonor.adsdk.base.mediation.core.imp.AdManager;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class SplashAdLoad {
    private IAdLoad<SplashAdLoadListener> mAdLoad;

    @Keep
    public static class Builder {
        private IAdLoad<SplashAdLoadListener> adLoad = new AdManager(new com.hihonor.adsdk.splash.c.b(), new com.hihonor.adsdk.splash.c.a());

        public SplashAdLoad build() {
            return new SplashAdLoad(this);
        }

        public Builder setAdSlot(AdSlot adSlot) {
            this.adLoad.setAdSlot(adSlot);
            return this;
        }

        public Builder setSplashAdLoadListener(SplashAdLoadListener splashAdLoadListener) {
            this.adLoad.setAdLoadListener(splashAdLoadListener);
            return this;
        }
    }

    public void loadAd() {
        this.mAdLoad.loadAd();
    }

    private SplashAdLoad(Builder builder) {
        this.mAdLoad = builder.adLoad;
    }
}
