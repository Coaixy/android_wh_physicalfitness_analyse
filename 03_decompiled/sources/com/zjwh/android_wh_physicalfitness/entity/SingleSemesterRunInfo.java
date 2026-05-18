package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SingleSemesterRunInfo {
    private int semesterCount;
    private int semesterDis;
    private int semesterValidCount;
    private int semesterValidDis;
    private String sname;

    public int getSemesterCount() {
        return this.semesterCount;
    }

    public int getSemesterDis() {
        return this.semesterDis;
    }

    public int getSemesterValidCount() {
        return this.semesterValidCount;
    }

    public int getSemesterValidDis() {
        return this.semesterValidDis;
    }

    public String getSname() {
        return this.sname;
    }

    public void setSemesterCount(int semesterCount) {
        this.semesterCount = semesterCount;
    }

    public void setSemesterDis(int semesterDis) {
        this.semesterDis = semesterDis;
    }

    public void setSemesterValidCount(int semesterValidCount) {
        this.semesterValidCount = semesterValidCount;
    }

    public void setSemesterValidDis(int semesterValidDis) {
        this.semesterValidDis = semesterValidDis;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String toString() {
        return "SingleSemesterRunInfo{semesterDis=" + this.semesterDis + ", semesterValidDis=" + this.semesterValidDis + ", semesterCount=" + this.semesterCount + ", semesterValidCount=" + this.semesterValidCount + ", sname='" + this.sname + "', semesterCount=" + this.semesterCount + ", semesterValidCount=" + this.semesterValidCount + '}';
    }
}
