package com.yfanads.android.core.reward;

import com.yfanads.android.callback.BaseAdListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFRewardVideoListener extends BaseAdListener {
    void onRewardServerInf(YFRewardServerCallBackInf yFRewardServerCallBackInf);

    void onVideoCacheFailed();

    void onVideoCached();

    void onVideoComplete();

    void onVideoSkip();
}
