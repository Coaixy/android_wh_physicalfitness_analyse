package com.jd.ad.sdk.dl.event;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface JADVideoReporter {
    void reportVideoCompleted(float f);

    void reportVideoError(float f, int i, int i2);

    void reportVideoPause(float f);

    void reportVideoPreloadCompleted();

    void reportVideoResume(float f);

    void reportVideoStart(float f);

    void reportVideoWillStart();
}
