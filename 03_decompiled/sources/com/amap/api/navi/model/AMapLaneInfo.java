package com.amap.api.navi.model;

import com.autonavi.ae.guide.LaneInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapLaneInfo {
    public int[] backgroundLane;
    public int[] frontLane;
    public int laneCount;
    private int laneTypeId = 0;

    public AMapLaneInfo() {
    }

    public char[] getLaneTypeIdArray() {
        try {
            return String.format("%1$02X", Integer.valueOf(this.laneTypeId)).toCharArray();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean isRecommended() {
        try {
            return !String.valueOf(getLaneTypeIdArray()).endsWith("F");
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void setLaneTypeId(int i) {
        this.laneTypeId = i;
    }

    public AMapLaneInfo(LaneInfo laneInfo) {
        this.backgroundLane = laneInfo.backLane;
        this.frontLane = laneInfo.frontLane;
        this.laneCount = laneInfo.laneCount;
    }
}
