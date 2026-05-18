package com.amap.api.navi.model;

import com.autonavi.ae.guide.ToViaInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviToViaInfo {
    private int distance;
    private int time;
    private int trafficlightNum;
    private int viaIndex;

    public AMapNaviToViaInfo(int i, ToViaInfo toViaInfo) {
        this.trafficlightNum = 0;
        this.viaIndex = i;
        this.distance = toViaInfo.distance;
        this.time = toViaInfo.time;
        this.trafficlightNum = toViaInfo.trafficlightNum;
    }

    public int getDistance() {
        return this.distance;
    }

    public int getTime() {
        return this.time;
    }

    public int getTrafficlightNum() {
        return this.trafficlightNum;
    }

    public int getViaIndex() {
        return this.viaIndex;
    }

    public void setDistance(int i) {
        this.distance = i;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public void setViaIndex(int i) {
        this.viaIndex = i;
    }
}
