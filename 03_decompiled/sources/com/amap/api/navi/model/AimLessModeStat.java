package com.amap.api.navi.model;

import com.autonavi.ae.guide.CruiseTimeAndDistInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AimLessModeStat {
    private int aimlessModeDistance;
    private int aimlessModeTime;

    public AimLessModeStat(CruiseTimeAndDistInfo cruiseTimeAndDistInfo) {
        this.aimlessModeDistance = cruiseTimeAndDistInfo.driveDist;
        this.aimlessModeTime = cruiseTimeAndDistInfo.driveTime;
    }

    public int getAimlessModeDistance() {
        return this.aimlessModeDistance;
    }

    public int getAimlessModeTime() {
        return this.aimlessModeTime;
    }

    public void setAimlessModeDistance(int i) {
        this.aimlessModeDistance = i;
    }

    public void setAimlessModeTime(int i) {
        this.aimlessModeTime = i;
    }
}
