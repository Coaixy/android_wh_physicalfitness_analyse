package com.yfanads.android.adx.api;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.yfanads.android.adx.AdxSdkConfig;
import com.yfanads.android.adx.core.annotate.AdSdkDynamicApi;

@AdSdkDynamicApi("com.yfanads.android.adx.core.impl.AdxSDKImpl")
@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IAdxSDK {
    @NonNull
    @AdSdkDynamicApi
    @Keep
    LoadManager getAdManager();

    @AdSdkDynamicApi
    @Keep
    void init(Context context, AdxSdkConfig adxSdkConfig);

    @AdSdkDynamicApi
    @Keep
    <T> T newInstance(Class<T> cls);
}
