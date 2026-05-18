package com.jd.ad.sdk.bl.initsdk;

import androidx.annotation.Nullable;
import com.jd.ad.sdk.dl.baseinfo.JADLocation;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class JADPrivateController {
    public String getIP() {
        return "";
    }

    @Nullable
    public JADLocation getLocation() {
        return new JADLocation(-1.0d, -1.0d, -1.0d);
    }

    public abstract String getOaid();

    public boolean isCanUseIP() {
        return true;
    }

    public boolean isCanUseLocation() {
        return true;
    }
}
