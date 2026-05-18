package com.hihonor.adsdk.base;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Keep
@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public @interface SDKType {
    public static final int TYPE_AD_SDK = 0;
    public static final int TYPE_CSJ = 3;
    public static final int TYPE_DOWN_LOAD_INSTALL_CLIENT = 2;
    public static final int TYPE_GRS = 1;
}
