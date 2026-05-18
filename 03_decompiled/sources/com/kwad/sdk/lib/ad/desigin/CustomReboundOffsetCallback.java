package com.kwad.sdk.lib.ad.desigin;

import androidx.annotation.FloatRange;
import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface CustomReboundOffsetCallback {
    public static final int REBOUND_TYPE_FLING = 2;
    public static final int REBOUND_TYPE_TOUCH = 1;

    void rebound(int i, @FloatRange(from = 0.0d, to = 1.0d) float f, int i2);
}
