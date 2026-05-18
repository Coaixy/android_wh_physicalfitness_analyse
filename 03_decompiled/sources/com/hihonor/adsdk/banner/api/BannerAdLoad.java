package com.hihonor.adsdk.banner.api;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.banner.BannerAdLoadListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class BannerAdLoad {
    private final IAdLoad<BannerAdLoadListener> mAdLoad;

    @Keep
    public static class Builder {
        private final IAdLoad<BannerAdLoadListener> adLoad = new com.hihonor.adsdk.banner.api.a();

        public BannerAdLoad build() {
            return new BannerAdLoad(this);
        }

        public Builder setAdSlot(AdSlot adSlot) {
            this.adLoad.setAdSlot(adSlot);
            return this;
        }

        public Builder setBannerAdLoadListener(BannerAdLoadListener bannerAdLoadListener) {
            this.adLoad.setAdLoadListener(bannerAdLoadListener);
            return this;
        }
    }

    public void loadAd() {
        this.mAdLoad.loadAd();
    }

    private BannerAdLoad(Builder builder) {
        this.mAdLoad = builder.adLoad;
    }
}
