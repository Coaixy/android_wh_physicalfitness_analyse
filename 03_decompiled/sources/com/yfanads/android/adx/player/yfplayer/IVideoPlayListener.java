package com.yfanads.android.adx.player.yfplayer;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IVideoPlayListener {
    void onAdClicked(View view);

    void onAdShow();

    void onVideoPlayComplete();

    void onVideoPlayError(int i, int i2);

    void onVideoPlayStart();

    void onVideoProgress(int i);
}
