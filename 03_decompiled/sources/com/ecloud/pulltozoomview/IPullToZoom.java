package com.ecloud.pulltozoomview;

import android.content.res.TypedArray;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IPullToZoom<T extends View> {
    View getHeaderView();

    T getPullRootView();

    View getZoomView();

    void handleStyledAttributes(TypedArray typedArray);

    boolean isHideHeader();

    boolean isParallax();

    boolean isPullToZoomEnabled();

    boolean isZooming();
}
