package com.yfanads.android.callback;

import com.yfanads.android.model.SdkSupplier;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface BaseAdapterEvent {
    void adapterDidClicked(SdkSupplier sdkSupplier, boolean z);

    void adapterDidClosed(SdkSupplier sdkSupplier);

    void adapterDidExposure(SdkSupplier sdkSupplier);

    void adapterRenderFailed(SdkSupplier sdkSupplier);
}
