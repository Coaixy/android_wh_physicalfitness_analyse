package com.hihonor.adsdk.base.api.feed;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.callback.BaseListener;
import java.util.List;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface PictureTextAdLoadListener extends BaseListener {
    void onAdLoaded(List<PictureTextExpressAd> list);
}
