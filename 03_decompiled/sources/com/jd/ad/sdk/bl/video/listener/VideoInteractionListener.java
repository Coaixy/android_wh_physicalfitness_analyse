package com.jd.ad.sdk.bl.video.listener;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface VideoInteractionListener {
    void onAdClicked(int i, int i2);

    void onAdCountdown(int i);

    void onAdSkip(View view);

    void onAdTimeOver();

    void onVideoAnimationEnd();
}
