package com.tianmu.ad.model;

import android.view.View;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface INativeAd {
    void destroy();

    String getAppIconUrl();

    String getAppName();

    String getDeepLinkUrl();

    String getDesc();

    int getHeight();

    String getImageUrl();

    List<String> getImageUrlList();

    String getLandingPageUrl();

    String getTitle();

    int getWidth();

    boolean isVideo();

    String onlyGetAppIconUrl();

    void readyTouch(View view);
}
