package com.yfanads.android.adx.core.impl;

import com.yfanads.android.adx.api.AdxScene;
import com.yfanads.android.adx.api.LoadManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class d implements LoadManager {
    @Override // com.yfanads.android.adx.api.LoadManager
    public final void loadNativeAd(AdxScene adxScene, LoadManager.NativeAdListener nativeAdListener) {
        nativeAdListener.onError(0, "SDK not init success");
    }

    @Override // com.yfanads.android.adx.api.LoadManager
    public final void reportAdInfo(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
    }
}
