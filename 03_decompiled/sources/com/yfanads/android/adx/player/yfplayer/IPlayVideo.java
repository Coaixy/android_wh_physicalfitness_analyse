package com.yfanads.android.adx.player.yfplayer;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IPlayVideo {
    int getCurrentTime();

    View getView();

    void pause();

    void reStart();

    void release();

    void setVolume(boolean z);

    void start();

    void stop();
}
