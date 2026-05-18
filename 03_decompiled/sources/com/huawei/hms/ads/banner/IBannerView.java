package com.huawei.hms.ads.banner;

import com.huawei.hms.ads.AdListener;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BannerAdSize;
import com.huawei.hms.ads.BiddingInfo;
import com.huawei.hms.ads.annotation.GlobalApi;
import com.huawei.hms.ads.reward.RewardVerifyConfig;

@GlobalApi
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface IBannerView {
    void destroy();

    String getAdId();

    AdListener getAdListener();

    BannerAdSize getBannerAdSize();

    BiddingInfo getBiddingInfo();

    boolean isLoading();

    void loadAd(AdParam adParam);

    void pause();

    void resume();

    void setAdId(String str);

    void setAdListener(AdListener adListener);

    void setBannerAdSize(BannerAdSize bannerAdSize);

    void setBannerRefresh(long j);

    void setContentBundle(String str);

    void setRewardVerifyConfig(RewardVerifyConfig rewardVerifyConfig);
}
