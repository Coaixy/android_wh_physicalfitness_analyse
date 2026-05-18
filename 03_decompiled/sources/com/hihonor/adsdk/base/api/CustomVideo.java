package com.hihonor.adsdk.base.api;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface CustomVideo {
    String getVideoUrl();

    void reportVideoEnd();

    void reportVideoError(int i, String str);

    void reportVideoPause();

    void reportVideoResume();

    void reportVideoStart();
}
