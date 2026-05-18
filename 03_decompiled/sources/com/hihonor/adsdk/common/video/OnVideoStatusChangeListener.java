package com.hihonor.adsdk.common.video;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface OnVideoStatusChangeListener {
    void onProgressUpdate(long j, long j2, long j3);

    void onVideoBuffering(boolean z);

    void onVideoEnd();

    void onVideoError(int i, String str, int i2);

    void onVideoMute(boolean z);

    void onVideoPause();

    void onVideoPrepare();

    void onVideoPrepared(long j, long j2);

    void onVideoResume();

    void onVideoSizeChange(AdVideoSize adVideoSize);

    void onVideoStart();
}
