package com.yfanads.android.core.render;

import com.yfanads.android.callback.BaseAdapterEvent;
import com.yfanads.android.core.render.api.YFNativeAd;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFNativeSetting extends BaseAdapterEvent {
    int getAdsNumbers();

    void onAdSuccess(List<YFNativeAd> list);
}
