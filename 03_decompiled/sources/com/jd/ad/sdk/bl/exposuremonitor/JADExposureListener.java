package com.jd.ad.sdk.bl.exposuremonitor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface JADExposureListener {
    void onDelayExposure(long j, String str, int i);

    void onExposure(String str);

    void onFinishExposure();

    void onPreExposure(String str);
}
