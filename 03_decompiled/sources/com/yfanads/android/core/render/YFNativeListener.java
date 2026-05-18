package com.yfanads.android.core.render;

import com.yfanads.android.callback.BaseAdListener;
import com.yfanads.android.core.render.api.YFNativeAd;
import com.yfanads.android.model.YFAdError;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class YFNativeListener implements BaseAdListener {
    @Override // com.yfanads.android.callback.BaseAdListener
    public void onAdClicked() {
    }

    @Override // com.yfanads.android.callback.BaseAdListener
    public void onAdClosed() {
    }

    @Override // com.yfanads.android.callback.BaseAdListener
    public void onAdExposure() {
    }

    @Override // com.yfanads.android.callback.BaseAdListener
    public void onAdFailed(YFAdError yFAdError) {
    }

    @Override // com.yfanads.android.callback.BaseAdListener
    public void onAdSuccess() {
    }

    public abstract void onAdSuccess(List<YFNativeAd> list);
}
