package com.amap.api.navi.model;

import com.autonavi.ae.route.RouteGuideGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviGuide {
    private NaviLatLng coord;
    private int mIcon;
    private int mLength;
    private String mName;
    private int mUseTime;
    private int segCount;
    private int startSegId;
    private int toll;

    public AMapNaviGuide() {
    }

    public NaviLatLng getCoord() {
        return this.coord;
    }

    public int getIconType() {
        return this.mIcon;
    }

    public int getLength() {
        return this.mLength;
    }

    public String getName() {
        return this.mName;
    }

    public int getSegCount() {
        return this.segCount;
    }

    public int getStartSegId() {
        return this.startSegId;
    }

    public int getTime() {
        return this.mUseTime;
    }

    public int getToll() {
        return this.toll;
    }

    public void setCoord(NaviLatLng naviLatLng) {
        this.coord = naviLatLng;
    }

    public void setIconType(int i) {
        this.mIcon = i;
    }

    public void setLength(int i) {
        this.mLength = i;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setSegCount(int i) {
        this.segCount = i;
    }

    public void setStartSegId(int i) {
        this.startSegId = i;
    }

    public void setTime(int i) {
        this.mUseTime = i;
    }

    public void setToll(int i) {
        this.toll = i;
    }

    public AMapNaviGuide(RouteGuideGroup routeGuideGroup) {
        try {
            this.mLength = routeGuideGroup.distance;
            this.mIcon = routeGuideGroup.iconType;
            this.mName = routeGuideGroup.groupName;
            this.mUseTime = routeGuideGroup.useTime;
            this.toll = routeGuideGroup.toll;
            this.startSegId = routeGuideGroup.realSegID;
            this.segCount = routeGuideGroup.segCount;
            this.coord = new NaviLatLng(routeGuideGroup.latitude, routeGuideGroup.longitude);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
