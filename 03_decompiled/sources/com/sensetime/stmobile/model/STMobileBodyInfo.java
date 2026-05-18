package com.sensetime.stmobile.model;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STMobileBodyInfo {
    public String bodyAction;
    public float bodyActionScore;
    public STPoint[] contourPoints;
    public int contourPointsCount;
    public float[] contourPointsScore;
    public int id;
    public STPoint[] keyPoints;
    public int keyPointsCount;
    public float[] keyPointsScore;

    public STPoint[] getContourPoints() {
        return this.contourPoints;
    }

    public float[] getContourPointsScore() {
        return this.contourPointsScore;
    }

    public STPoint[] getKeyPoints() {
        return this.keyPoints;
    }

    public float[] getKeyPointsScore() {
        return this.keyPointsScore;
    }

    public String toString() {
        return "STMobileBodyInfo{id=" + this.id + ", keyPoints=" + Arrays.toString(this.keyPoints) + ", keyPointsScore=" + Arrays.toString(this.keyPointsScore) + ", keyPointsCount=" + this.keyPointsCount + ", contourPoints=" + Arrays.toString(this.contourPoints) + ", contourPointsScore=" + Arrays.toString(this.contourPointsScore) + ", contourPointsCount=" + this.contourPointsCount + ", bodyAction='" + this.bodyAction + "', bodyActionScore=" + this.bodyActionScore + '}';
    }
}
