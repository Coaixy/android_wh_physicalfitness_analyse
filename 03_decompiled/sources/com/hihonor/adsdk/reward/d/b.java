package com.hihonor.adsdk.reward.d;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.reward.RewardAdLoadListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b implements IAdLoad<RewardAdLoadListener> {
    private static final String c = "RewardMediationLoader";

    /* renamed from: a, reason: collision with root package name */
    protected AdSlot f5003a;
    protected RewardAdLoadListener b;

    @Override // com.hihonor.adsdk.base.api.IAdLoad
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void setAdLoadListener(RewardAdLoadListener rewardAdLoadListener) {
        this.b = rewardAdLoadListener;
    }

    @Override // com.hihonor.adsdk.base.api.IAdLoad
    public void loadAd() {
        com.hihonor.adsdk.base.mediation.core.imp.f.a.hnadsa().hnadsa(this.f5003a, this.b);
    }

    @Override // com.hihonor.adsdk.base.api.IAdLoad
    public void setAdSlot(AdSlot adSlot) {
        this.f5003a = adSlot;
    }
}
