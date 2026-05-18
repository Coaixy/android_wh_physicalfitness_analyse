package com.zjwh.android_wh_physicalfitness.entity.homepage;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SemesterInfo {
    private long endDate;
    private int sid;
    private String sname;
    private long startDate;
    private int viewType = 2;

    public long getEndDate() {
        return this.endDate;
    }

    public int getSid() {
        return this.sid;
    }

    public String getSname() {
        return this.sname;
    }

    public long getStartDate() {
        return this.startDate;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    public String toString() {
        return "SemesterInfo{sid=" + this.sid + ", sname='" + this.sname + "', startDate=" + this.startDate + ", endDate=" + this.endDate + ", viewType=" + this.viewType + '}';
    }
}
