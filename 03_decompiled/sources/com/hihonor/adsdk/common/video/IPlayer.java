package com.hihonor.adsdk.common.video;

import android.view.View;
import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface IPlayer {
    void addOnAdVideoListener(String str, OnVideoStatusChangeListener onVideoStatusChangeListener);

    int getBufferedPercentage();

    long getBufferedPosition();

    long getCurrentPosition();

    long getDuration();

    View getPlayerView();

    int getState();

    boolean isMuted();

    boolean isPlaying();

    void notifyVisibilityChange(boolean z);

    void pause();

    void release();

    void removeAdVideoListener(String str);

    void removeAllAdVideoListener();

    void replay();

    void resume();

    void seekTo(long j);

    void setCacheEnable(boolean z);

    void setMuted(boolean z);

    void setVideoViewSize(AdVideoSize adVideoSize, int i, int i2);

    void startUri(String str);
}
