package com.amap.api.navi.model;

import com.autonavi.ae.guide.CruiseFacilityInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviTrafficFacilityInfo {
    public int distance;
    public double latitude;
    public int limitSpeed;
    public double longitude;
    public int type;

    public AMapNaviTrafficFacilityInfo(CruiseFacilityInfo cruiseFacilityInfo) {
        try {
            this.type = cruiseFacilityInfo.type;
            this.longitude = cruiseFacilityInfo.longitude;
            this.latitude = cruiseFacilityInfo.latitude;
            this.distance = cruiseFacilityInfo.distance;
            this.limitSpeed = cruiseFacilityInfo.limitSpeed;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getBroadcastType() {
        return this.type;
    }

    public double getCoorX() {
        return this.longitude;
    }

    public double getCoorY() {
        return this.latitude;
    }

    public int getDistance() {
        return this.distance;
    }

    public int getLimitSpeed() {
        return this.limitSpeed;
    }

    public void setBroadcastType(int i) {
        this.type = i;
    }

    public void setCoorX(double d) {
        this.longitude = d;
    }

    public void setCoorY(double d) {
        this.latitude = d;
    }

    public void setDistance(int i) {
        this.distance = i;
    }

    public void setLimitSpeed(int i) {
        this.limitSpeed = i;
    }
}
