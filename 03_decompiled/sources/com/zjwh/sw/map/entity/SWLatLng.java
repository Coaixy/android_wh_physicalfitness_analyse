package com.zjwh.sw.map.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SWLatLng {
    private double bLat;
    private double bLon;
    private double gLat;
    private double gLon;

    public SWLatLng(double d, double d2, double d3, double d4) {
        this.gLat = d;
        this.gLon = d2;
        this.bLat = d3;
        this.bLon = d4;
    }

    public double getBLat() {
        return this.bLat;
    }

    public double getBLon() {
        return this.bLon;
    }

    public double getGLat() {
        return this.gLat;
    }

    public double getGLon() {
        return this.gLon;
    }

    public void setBLat(double d) {
        this.bLat = d;
    }

    public void setBLon(double d) {
        this.bLon = d;
    }

    public void setGLat(double d) {
        this.gLat = d;
    }

    public void setGLon(double d) {
        this.gLon = d;
    }

    public String toString() {
        return "SWLatLng{gLat=" + this.gLat + ", gLon=" + this.gLon + "bLat=" + this.bLat + ", bLon=" + this.bLon + '}';
    }
}
