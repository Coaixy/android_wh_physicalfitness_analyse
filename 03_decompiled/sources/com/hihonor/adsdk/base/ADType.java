package com.hihonor.adsdk.base;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Keep
@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public @interface ADType {
    public static final int BANNER_TYPE = 1;
    public static final int BRAND_AD = 7;
    public static final int INTERSTITIAL = 5;
    public static final int NATIVE_TYPE = 0;
    public static final int PIC_TEXT = 2;
    public static final int REWARD_VIDEO = 4;
    public static final int SPLASH = 3;
    public static final int SUPER_TEXT = 6;
}
