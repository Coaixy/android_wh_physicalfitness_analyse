package com.zjwh.android_wh_physicalfitness.entity.homepage;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SemesterInfoModel {
    private int daysGoal;
    private double daysGoalStandardMeter;
    private long endDate;
    private int goalMethod;
    private int morningGoalMethod;
    private int morningSemesterGoal;
    private int morningSemesterGoalCount;
    private int semesterGoal;
    private int semesterGoalCount;
    private int sid;
    private String sname;
    private long startDate;

    public int getDaysGoal() {
        return this.daysGoal;
    }

    public double getDaysGoalStandardMeter() {
        return this.daysGoalStandardMeter;
    }

    public long getEndDate() {
        return this.endDate;
    }

    public int getGoalMethod() {
        return this.goalMethod;
    }

    public int getMorningGoalMethod() {
        return this.morningGoalMethod;
    }

    public int getMorningSemesterGoal() {
        return this.morningSemesterGoal;
    }

    public int getMorningSemesterGoalCount() {
        return this.morningSemesterGoalCount;
    }

    public int getSemesterGoal() {
        return this.semesterGoal;
    }

    public int getSemesterGoalCount() {
        return this.semesterGoalCount;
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

    public boolean isOpenMorningRun() {
        int i = this.morningGoalMethod;
        return i == 0 || i == 1;
    }

    public boolean isOpenRun() {
        int i = this.goalMethod;
        return i == 0 || i == 1;
    }

    public void setDaysGoal(int daysGoal) {
        this.daysGoal = daysGoal;
    }

    public void setDaysGoalStandardMeter(double daysGoalStandardMeter) {
        this.daysGoalStandardMeter = daysGoalStandardMeter;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public void setGoalMethod(int goalMethod) {
        this.goalMethod = goalMethod;
    }

    public void setMorningGoalMethod(int morningGoalMethod) {
        this.morningGoalMethod = morningGoalMethod;
    }

    public void setMorningSemesterGoal(int morningSemesterGoal) {
        this.morningSemesterGoal = morningSemesterGoal;
    }

    public void setMorningSemesterGoalCount(int morningSemesterGoalCount) {
        this.morningSemesterGoalCount = morningSemesterGoalCount;
    }

    public void setSemesterGoal(int semesterGoal) {
        this.semesterGoal = semesterGoal;
    }

    public void setSemesterGoalCount(int semesterGoalCount) {
        this.semesterGoalCount = semesterGoalCount;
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

    public String toString() {
        return "SemesterInfoModel{semesterGoal=" + this.semesterGoal + ", semesterGoalCount=" + this.semesterGoalCount + ", sid=" + this.sid + ", sname='" + this.sname + "', startDate=" + this.startDate + ", endDate=" + this.endDate + ", goalMethod=" + this.goalMethod + ", morningGoalMethod=" + this.morningGoalMethod + ", morningSemesterGoalCount=" + this.morningSemesterGoalCount + ", morningSemesterGoal=" + this.morningSemesterGoal + ", daysGoal=" + this.daysGoal + ", daysGoalStandardMeter=" + this.daysGoalStandardMeter + '}';
    }
}
