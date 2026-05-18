package com.hihonor.adsdk.base.api;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import com.hihonor.adsdk.common.video.AdVideoSize;
import com.hihonor.adsdk.common.video.OnVideoPlayListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface AdVideo {
    int getAutoPlay();

    int getPlayerState();

    View getPureVideoView();

    View getPureVideoView(AdVideoSize adVideoSize);

    View getVideoView();

    View getVideoView(AdVideoSize adVideoSize);

    boolean isMuted();

    void pause();

    void releasePlayer();

    void replay();

    void resume();

    void setMuted(boolean z);

    void setVideoCoverScaleType(ImageView.ScaleType scaleType);

    void setVideoListener(OnVideoPlayListener onVideoPlayListener);

    void start();

    void start(boolean z);
}
