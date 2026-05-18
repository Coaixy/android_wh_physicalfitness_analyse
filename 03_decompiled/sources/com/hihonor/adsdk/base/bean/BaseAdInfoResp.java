package com.hihonor.adsdk.base.bean;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BaseAdInfoResp {
    private String adUnitId;
    private boolean isCachedData;
    private List<BaseAdInfo> list;
    private String requestId;
    private long responseTimeMillis;

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public List<BaseAdInfo> getList() {
        return this.list;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public long getResponseTimeMillis() {
        return this.responseTimeMillis;
    }

    public boolean isCachedData() {
        return this.isCachedData;
    }

    public void setAdUnitId(String str) {
        this.adUnitId = str;
    }

    public void setCachedData(boolean z) {
        this.isCachedData = z;
    }

    public void setList(List<BaseAdInfo> list) {
        this.list = list;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setResponseTimeMillis(long j) {
        this.responseTimeMillis = j;
    }
}
