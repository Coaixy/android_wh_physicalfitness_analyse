package com.yfanads.android.adx.core.model;

import androidx.annotation.Keep;
import com.yfanads.android.adx.core.annotate.AdSdkApi;

@AdSdkApi
@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface AdxImage {
    @AdSdkApi
    @Keep
    int getHeight();

    @AdSdkApi
    @Keep
    String getImageUrl();

    @AdSdkApi
    @Keep
    int getWidth();

    @AdSdkApi
    @Keep
    boolean isValid();
}
