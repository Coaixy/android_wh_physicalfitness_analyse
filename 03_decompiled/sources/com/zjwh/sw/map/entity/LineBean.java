package com.zjwh.sw.map.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class LineBean {
    private float bdD;
    private boolean isCheckInterval;
    private SWLatLng latLng;
    private double speed;
    private int type;

    public LineBean(SWLatLng sWLatLng, int i, double d, float f) {
        this.latLng = sWLatLng;
        this.type = i;
        this.speed = d;
        this.bdD = f;
    }

    public float getBdD() {
        return this.bdD;
    }

    public SWLatLng getLatLng() {
        return this.latLng;
    }

    public double getSpeed() {
        return this.speed;
    }

    public int getType() {
        return this.type;
    }

    public boolean isCheckInterval() {
        return this.isCheckInterval;
    }

    public void setBdD(float f) {
        this.bdD = f;
    }

    public void setCheckInterval(boolean z) {
        this.isCheckInterval = z;
    }

    public void setLatLng(SWLatLng sWLatLng) {
        this.latLng = sWLatLng;
    }

    public void setSpeed(double d) {
        this.speed = d;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "LineBean{latLng=" + this.latLng + ", type=" + this.type + ", speed=" + this.speed + ", bdD=" + this.bdD + '}';
    }

    public LineBean(SWLatLng sWLatLng, int i, double d, float f, boolean z) {
        this.latLng = sWLatLng;
        this.type = i;
        this.speed = d;
        this.bdD = f;
        this.isCheckInterval = z;
    }
}
