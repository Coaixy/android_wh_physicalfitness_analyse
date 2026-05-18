package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AllSemesterRunInfo {
    private int totalCount;
    private int totalDays;
    private int totalDis;

    public int getTotalCount() {
        return this.totalCount;
    }

    public int getTotalDays() {
        return this.totalDays;
    }

    public int getTotalDis() {
        return this.totalDis;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public void setTotalDays(int totalDays) {
        this.totalDays = totalDays;
    }

    public void setTotalDis(int totalDis) {
        this.totalDis = totalDis;
    }

    public String toString() {
        return "AllSemesterRunInfo{totalDays=" + this.totalDays + ", totalDis=" + this.totalDis + ", totalCount=" + this.totalCount + '}';
    }
}
