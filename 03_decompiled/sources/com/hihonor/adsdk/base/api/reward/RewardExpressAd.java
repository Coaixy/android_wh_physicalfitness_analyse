package com.hihonor.adsdk.base.api.reward;

import android.app.Activity;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.api.BaseExpressAd;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface RewardExpressAd extends BaseExpressAd {

    @Keep
    public interface RewardAdStatusListener {
        @Deprecated
        void onRewardAdClosed();

        void onRewardAdOpened();

        void onRewarded(RewardItem rewardItem);

        void onVideoError(int i);
    }

    void show(Activity activity);

    void show(Activity activity, RewardAdStatusListener rewardAdStatusListener);
}
