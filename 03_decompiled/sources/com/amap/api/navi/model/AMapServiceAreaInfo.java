package com.amap.api.navi.model;

import com.autonavi.ae.guide.NaviFacility;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapServiceAreaInfo {
    private NaviLatLng coordinate;
    private int detail;
    private String name;
    private int remainDist;
    private int type;

    public AMapServiceAreaInfo(NaviFacility naviFacility) {
        NaviLatLng naviLatLng = new NaviLatLng();
        this.coordinate = naviLatLng;
        try {
            this.remainDist = naviFacility.remainDist;
            this.type = naviFacility.type;
            this.name = naviFacility.name;
            naviLatLng.setLatitude(naviFacility.lat);
            this.coordinate.setLongitude(naviFacility.lon);
            this.detail = naviFacility.detail;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public NaviLatLng getCoordinate() {
        return this.coordinate;
    }

    public int getDetail() {
        return this.detail;
    }

    public String getName() {
        return this.name;
    }

    public int getRemainDist() {
        return this.remainDist;
    }

    public int getType() {
        return this.type;
    }
}
