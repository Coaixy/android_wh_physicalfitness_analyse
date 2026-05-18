package com.yfanads.android.callback;

import com.yfanads.android.model.YFAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface BaseExpAdListener<T> extends BaseAdListener {
    @Override // com.yfanads.android.callback.BaseAdListener
    default void onAdClicked() {
    }

    void onAdClicked(T t);

    @Override // com.yfanads.android.callback.BaseAdListener
    default void onAdClosed() {
    }

    void onAdClosed(T t);

    @Override // com.yfanads.android.callback.BaseAdListener
    default void onAdExposure() {
    }

    void onAdExposure(T t);

    @Override // com.yfanads.android.callback.BaseAdListener
    void onAdFailed(YFAdError yFAdError);

    void onAdRenderFailed(T t);

    @Override // com.yfanads.android.callback.BaseAdListener
    void onAdSuccess();
}
