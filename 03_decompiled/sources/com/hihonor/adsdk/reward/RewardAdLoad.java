package com.hihonor.adsdk.reward;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.reward.RewardAdLoadListener;
import com.hihonor.adsdk.base.mediation.core.imp.AdManager;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class RewardAdLoad {
    private final IAdLoad<RewardAdLoadListener> adLoad;

    @Keep
    public static class Builder {
        private final IAdLoad<RewardAdLoadListener> adLoad = new AdManager(new com.hihonor.adsdk.reward.d.a(), new com.hihonor.adsdk.reward.d.b());

        public RewardAdLoad build() {
            return new RewardAdLoad(this);
        }

        public Builder setAdSlot(AdSlot adSlot) {
            this.adLoad.setAdSlot(adSlot);
            return this;
        }

        public Builder setRewardAdLoadListener(RewardAdLoadListener rewardAdLoadListener) {
            this.adLoad.setAdLoadListener(rewardAdLoadListener);
            return this;
        }
    }

    public void loadAd() {
        this.adLoad.loadAd();
    }

    private RewardAdLoad(Builder builder) {
        this.adLoad = builder.adLoad;
    }
}
