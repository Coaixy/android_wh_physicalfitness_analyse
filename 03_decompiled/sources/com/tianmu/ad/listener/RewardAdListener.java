package com.tianmu.ad.listener;

import com.tianmu.ad.bean.RewardAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RewardAdListener extends AdInfoListener<RewardAdInfo> {
    void onAdReward(RewardAdInfo rewardAdInfo);

    void onVideoCompleted(RewardAdInfo rewardAdInfo);

    void onVideoError(RewardAdInfo rewardAdInfo, String str);

    void onVideoSkip(RewardAdInfo rewardAdInfo);
}
