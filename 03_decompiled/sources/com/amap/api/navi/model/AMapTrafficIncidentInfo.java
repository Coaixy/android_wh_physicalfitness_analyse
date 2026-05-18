package com.amap.api.navi.model;

import com.autonavi.ae.route.RouteIncident;
import com.autonavi.ae.route.TravelRouteIncident;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapTrafficIncidentInfo {
    private float latitude;
    private float longitude;
    private String title;
    private int type;

    public AMapTrafficIncidentInfo(RouteIncident routeIncident) {
        try {
            this.longitude = routeIncident.longitude;
            this.latitude = routeIncident.latitude;
            this.title = routeIncident.title;
            this.type = routeIncident.tipsType;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getLatitude() {
        return this.latitude;
    }

    public float getLongitude() {
        return this.longitude;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setLatitude(float f) {
        this.latitude = f;
    }

    public void setLongitude(float f) {
        this.longitude = f;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public AMapTrafficIncidentInfo(TravelRouteIncident travelRouteIncident) {
        try {
            this.longitude = (float) travelRouteIncident.longitude;
            this.latitude = (float) travelRouteIncident.latitude;
            this.title = travelRouteIncident.title;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
