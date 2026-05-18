package com.huawei.openalliance.ad.beans.inner;

import com.huawei.openalliance.ad.annotations.DataKeep;

@DataKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BaseAdReqParam {
    private long adLoadStartTime;
    private String cachedDslEngineVersion;
    private String cachedStylePkgVersion;

    public long Code() {
        return this.adLoadStartTime;
    }

    public String I() {
        return this.cachedDslEngineVersion;
    }

    public String V() {
        return this.cachedStylePkgVersion;
    }

    public void Code(long j) {
        this.adLoadStartTime = j;
    }

    public void V(String str) {
        this.cachedDslEngineVersion = str;
    }

    public void Code(String str) {
        this.cachedStylePkgVersion = str;
    }
}
