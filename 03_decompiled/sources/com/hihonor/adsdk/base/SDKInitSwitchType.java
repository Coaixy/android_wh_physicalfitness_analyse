package com.hihonor.adsdk.base;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Keep
@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public @interface SDKInitSwitchType {
    public static final int SWITCH_LIMIT = 1;
    public static final int SWITCH_PERMISSIONS_INSTALL_LIST = 2;
    public static final int SWITCH_PERMISSIONS_LOCATION = 0;
}
