package com.tianmu.ad.listener;

import com.tianmu.ad.bean.InterstitialAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface InterstitialAdListener extends AdInfoListener<InterstitialAdInfo> {
    void onVideoError(InterstitialAdInfo interstitialAdInfo);

    void onVideoFinish(InterstitialAdInfo interstitialAdInfo);

    void onVideoPause(InterstitialAdInfo interstitialAdInfo);

    void onVideoStart(InterstitialAdInfo interstitialAdInfo);
}
