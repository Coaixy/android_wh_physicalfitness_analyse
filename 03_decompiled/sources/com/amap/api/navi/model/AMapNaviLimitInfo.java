package com.amap.api.navi.model;

import com.autonavi.ae.route.ForbiddenWideHighWeightInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviLimitInfo {
    public String currentRoadName;
    public double latitude;
    public double longitude;
    public long pathId;
    public byte type;

    public AMapNaviLimitInfo() {
    }

    public AMapNaviLimitInfo(ForbiddenWideHighWeightInfo forbiddenWideHighWeightInfo) {
        this.pathId = forbiddenWideHighWeightInfo.pathId;
        this.type = forbiddenWideHighWeightInfo.type;
        this.latitude = forbiddenWideHighWeightInfo.latitude;
        this.longitude = forbiddenWideHighWeightInfo.longitude;
        this.currentRoadName = forbiddenWideHighWeightInfo.currentRoadName;
    }
}
