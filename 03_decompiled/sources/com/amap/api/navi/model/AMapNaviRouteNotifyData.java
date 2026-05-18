package com.amap.api.navi.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviRouteNotifyData {
    private int distance;
    private double latitude;
    private double longitude;
    private int notifyType;
    private String reason;
    private String roadName;
    private String subTitle;
    private boolean success;

    public int getDistance() {
        return this.distance;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int getNotifyType() {
        return this.notifyType;
    }

    public String getReason() {
        return this.reason;
    }

    public String getRoadName() {
        return this.roadName;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setDistance(int i) {
        this.distance = i;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public void setNotifyType(int i) {
        this.notifyType = i;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setRoadName(String str) {
        this.roadName = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }
}
