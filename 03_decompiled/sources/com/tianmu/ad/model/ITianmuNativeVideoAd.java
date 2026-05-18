package com.tianmu.ad.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tianmu.c.r.a.e.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface ITianmuNativeVideoAd extends INativeAd {
    void checkPlayVideo(boolean z);

    View getAdView(Context context, a aVar, int i);

    View getAdView(Context context, a aVar, int i, int i2);

    View getAdView(Context context, a aVar, int i, ViewGroup.LayoutParams layoutParams, int i2);

    String getVideoCacheUrl();

    String getVideoUrl();

    void registerVideoListener(com.tianmu.c.b.c.a aVar);
}
