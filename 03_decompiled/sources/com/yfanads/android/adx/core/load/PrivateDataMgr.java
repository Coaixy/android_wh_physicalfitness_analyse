package com.yfanads.android.adx.core.load;

import com.yfanads.android.adx.core.model.PrivateData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PrivateDataMgr {
    private static PrivateData mPrivateData;

    private PrivateDataMgr() {
    }

    public static PrivateData getPrivateData() {
        return mPrivateData;
    }

    public static void setPrivateData(PrivateData privateData) {
        mPrivateData = privateData;
    }
}
