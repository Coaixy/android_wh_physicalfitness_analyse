package com.amap.api.navi.model;

import com.amap.api.navi.enums.AMapDriveEventType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviDriveEvent {
    private long eventEndTime;
    private double eventLatitude;
    private double eventLevel;
    private double eventLongitude;
    private double eventMaxAcc;
    private double eventMaxSpeed;
    private long eventStartTime;
    private AMapDriveEventType eventType;

    public long getEventEndTime() {
        return this.eventEndTime;
    }

    public double getEventLatitude() {
        return this.eventLatitude;
    }

    public double getEventLevel() {
        return this.eventLevel;
    }

    public double getEventLongitude() {
        return this.eventLongitude;
    }

    public double getEventMaxAcc() {
        return this.eventMaxAcc;
    }

    public double getEventMaxSpeed() {
        return this.eventMaxSpeed;
    }

    public long getEventStartTime() {
        return this.eventStartTime;
    }

    public AMapDriveEventType getEventType() {
        return this.eventType;
    }

    public void setEventEndTime(long j) {
        this.eventEndTime = j;
    }

    public void setEventLatitude(double d) {
        this.eventLatitude = d;
    }

    public void setEventLevel(double d) {
        this.eventLevel = d;
    }

    public void setEventLongitude(double d) {
        this.eventLongitude = d;
    }

    public void setEventMaxAcc(double d) {
        this.eventMaxAcc = d;
    }

    public void setEventMaxSpeed(double d) {
        this.eventMaxSpeed = d;
    }

    public void setEventStartTime(long j) {
        this.eventStartTime = j;
    }

    public void setEventType(AMapDriveEventType aMapDriveEventType) {
        this.eventType = aMapDriveEventType;
    }
}
