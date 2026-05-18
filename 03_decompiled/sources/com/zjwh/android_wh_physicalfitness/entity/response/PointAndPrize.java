package com.zjwh.android_wh_physicalfitness.entity.response;

import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PointAndPrize {
    private List<FivePoint> pointsResModels;
    private long sportStartTime;

    public List<FivePoint> getPointsResModels() {
        return this.pointsResModels;
    }

    public long getSportStartTime() {
        return this.sportStartTime;
    }

    public void setPointsResModels(List<FivePoint> pointsResModels) {
        this.pointsResModels = pointsResModels;
    }

    public void setSportStartTime(long sportStartTime) {
        this.sportStartTime = sportStartTime;
    }

    public String toString() {
        return "PointAndPrize{pointsResModels=" + this.pointsResModels + ", sportStartTime=" + this.sportStartTime + '}';
    }
}
