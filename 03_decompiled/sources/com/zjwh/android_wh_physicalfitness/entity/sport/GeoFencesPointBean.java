package com.zjwh.android_wh_physicalfitness.entity.sport;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GeoFencesPointBean {
    private double glat = -1.0d;
    private double glng = -1.0d;
    private double lat;
    private double lng;

    public double getGlat() {
        return this.glat;
    }

    public double getGlon() {
        return this.glng;
    }

    public double getLat() {
        return this.lat;
    }

    public double getLng() {
        return this.lng;
    }

    public void setGlat(double glat) {
        this.glat = glat;
    }

    public void setGlon(double glon) {
        this.glng = glon;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public String toString() {
        return "GeoFencesPointBean{lat=" + this.lat + ", lng=" + this.lng + "gLat=" + this.glat + ", gLng=" + this.glng + '}';
    }
}
