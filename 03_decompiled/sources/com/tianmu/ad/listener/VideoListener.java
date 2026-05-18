package com.tianmu.ad.listener;

import com.tianmu.ad.model.INativeAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface VideoListener {
    void onVideoError(INativeAd iNativeAd);

    void onVideoFinish(INativeAd iNativeAd);

    void onVideoPause(INativeAd iNativeAd);

    void onVideoStart(INativeAd iNativeAd);
}
