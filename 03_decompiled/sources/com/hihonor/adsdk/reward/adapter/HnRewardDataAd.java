package com.hihonor.adsdk.reward.adapter;

import android.app.Activity;
import com.hihonor.adsdk.base.api.HnMediationExpressDataAd;
import com.hihonor.adsdk.base.api.reward.RewardExpressAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class HnRewardDataAd extends HnMediationExpressDataAd<RewardExpressAd> implements RewardExpressAd {
    public HnRewardDataAd(RewardExpressAd rewardExpressAd) {
        super(rewardExpressAd);
    }

    @Override // com.hihonor.adsdk.base.api.reward.RewardExpressAd
    public void show(Activity activity) {
        if (hnadsc()) {
            ((RewardExpressAd) this.hnadsd).show(activity);
        }
    }

    @Override // com.hihonor.adsdk.base.api.reward.RewardExpressAd
    public void show(Activity activity, RewardExpressAd.RewardAdStatusListener rewardAdStatusListener) {
        if (hnadsc()) {
            ((RewardExpressAd) this.hnadsd).show(activity, rewardAdStatusListener);
        }
    }
}
