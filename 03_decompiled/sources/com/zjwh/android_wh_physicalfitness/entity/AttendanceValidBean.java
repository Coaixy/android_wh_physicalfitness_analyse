package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AttendanceValidBean {
    private long endTime;
    private long startTime;

    public long getEndTime() {
        return this.endTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public String toString() {
        return "AttendanceValidBean{startTime=" + this.startTime + ", endTime=" + this.endTime + '}';
    }
}
