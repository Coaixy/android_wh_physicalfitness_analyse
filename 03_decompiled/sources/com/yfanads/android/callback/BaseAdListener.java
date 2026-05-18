package com.yfanads.android.callback;

import com.yfanads.android.model.YFAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface BaseAdListener {
    void onAdClicked();

    void onAdClosed();

    void onAdExposure();

    void onAdFailed(YFAdError yFAdError);

    void onAdRenderFailed();

    void onAdSuccess();
}
