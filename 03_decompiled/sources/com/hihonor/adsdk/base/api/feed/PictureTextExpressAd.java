package com.hihonor.adsdk.base.api.feed;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.api.AdVideo;
import com.hihonor.adsdk.base.api.BaseExpressAd;
import com.hihonor.adsdk.base.api.CustomVideo;
import com.hihonor.adsdk.base.download.OnDownloadStatusChangedListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface PictureTextExpressAd extends BaseExpressAd {
    AdDislike getAdDislike();

    AdVideo getAdVideo();

    String getCoverUrl();

    CustomVideo getCustomVideo();

    long getVideoDuration();

    int getVideoHeight();

    int getVideoWidth();

    boolean hasVideo();

    void setDownloadStatusChange(OnDownloadStatusChangedListener onDownloadStatusChangedListener);
}
