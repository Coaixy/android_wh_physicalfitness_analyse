package com.yfanads.android.core.mixbanner;

import android.content.Context;
import com.yfanads.android.core.nat.YFAdNativeExpressAds;
import com.yfanads.android.core.nat.YFNativeExpressListener;
import com.yfanads.android.model.YFAdType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YFAdMixBannerAd extends YFAdNativeExpressAds {
    public YFAdMixBannerAd(Context context, YFNativeExpressListener yFNativeExpressListener) {
        super(context, yFNativeExpressListener);
        setAdType(YFAdType.MIXBANNER);
    }

    @Override // com.yfanads.android.core.nat.YFAdNativeExpressAds, com.yfanads.android.core.i
    public int getAType() {
        return 9;
    }
}
