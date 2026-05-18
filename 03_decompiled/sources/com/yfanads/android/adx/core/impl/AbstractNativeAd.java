package com.yfanads.android.adx.core.impl;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.yfanads.android.adx.api.AdVideoPlayConfig;
import com.yfanads.android.adx.core.annotate.AdSdkDynamicApi;
import com.yfanads.android.adx.core.model.AdxNativeAd;
import com.yfanads.android.adx.player.yfplayer.IPlayVideo;

@AdSdkDynamicApi
@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class AbstractNativeAd implements AdxNativeAd {
    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    @Nullable
    @AdSdkDynamicApi
    @Keep
    public abstract View getVideoView(Context context, @Nullable AdVideoPlayConfig adVideoPlayConfig);

    @AdSdkDynamicApi
    @Keep
    public abstract IPlayVideo getVideoView2(Context context, @Nullable AdVideoPlayConfig adVideoPlayConfig);
}
