package com.yfanads.android.model;

import android.view.View;
import android.view.ViewGroup;
import com.yfanads.android.core.render.api.YFNativeAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface ExpView {
    int getAdSourceType();

    View getView();

    int getViewIndex();

    YFNativeAd getYFNativeAd();

    @Deprecated
    default void render(ViewGroup viewGroup) {
    }
}
