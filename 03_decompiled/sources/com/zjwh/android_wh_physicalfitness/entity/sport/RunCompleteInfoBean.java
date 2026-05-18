package com.zjwh.android_wh_physicalfitness.entity.sport;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunCompleteInfoBean implements Parcelable {
    public static final Parcelable.Creator<RunCompleteInfoBean> CREATOR = new Parcelable.Creator<RunCompleteInfoBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.sport.RunCompleteInfoBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RunCompleteInfoBean createFromParcel(Parcel in) {
            return new RunCompleteInfoBean(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RunCompleteInfoBean[] newArray(int size) {
            return new RunCompleteInfoBean[size];
        }
    };
    private double completedProportion;
    private int curValidDis;
    private double defeatProportion;
    private int goalMethod;
    private int requiredDays;
    private int semesterGoal;
    private int semesterGoalCount;
    private int semesterValidCount;
    private int semesterValidDis;

    public RunCompleteInfoBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getCompletedProportion() {
        return this.completedProportion;
    }

    public int getCurValidDis() {
        return this.curValidDis;
    }

    public double getDefeatProportion() {
        return this.defeatProportion;
    }

    public int getGoalMethod() {
        return this.goalMethod;
    }

    public int getRequiredDays() {
        return this.requiredDays;
    }

    public int getSemesterGoal() {
        return this.semesterGoal;
    }

    public int getSemesterGoalCount() {
        return this.semesterGoalCount;
    }

    public int getSemesterValidCount() {
        return this.semesterValidCount;
    }

    public int getSemesterValidDis() {
        return this.semesterValidDis;
    }

    public void setCompletedProportion(double completedProportion) {
        this.completedProportion = completedProportion;
    }

    public void setCurValidDis(int curValidDis) {
        this.curValidDis = curValidDis;
    }

    public void setDefeatProportion(double defeatProportion) {
        this.defeatProportion = defeatProportion;
    }

    public void setGoalMethod(int goalMethod) {
        this.goalMethod = goalMethod;
    }

    public void setRequiredDays(int requiredDays) {
        this.requiredDays = requiredDays;
    }

    public void setSemesterGoal(int semesterGoal) {
        this.semesterGoal = semesterGoal;
    }

    public void setSemesterGoalCount(int semesterGoalCount) {
        this.semesterGoalCount = semesterGoalCount;
    }

    public void setSemesterValidCount(int semesterValidCount) {
        this.semesterValidCount = semesterValidCount;
    }

    public void setSemesterValidDis(int semesterValidDis) {
        this.semesterValidDis = semesterValidDis;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeDouble(this.completedProportion);
        dest.writeDouble(this.defeatProportion);
        dest.writeInt(this.semesterGoal);
        dest.writeInt(this.semesterGoalCount);
        dest.writeInt(this.semesterValidDis);
        dest.writeInt(this.semesterValidCount);
        dest.writeInt(this.goalMethod);
        dest.writeInt(this.curValidDis);
        dest.writeInt(this.requiredDays);
    }

    public RunCompleteInfoBean(Parcel in) {
        this.completedProportion = in.readDouble();
        this.defeatProportion = in.readDouble();
        this.semesterGoal = in.readInt();
        this.semesterGoalCount = in.readInt();
        this.semesterValidDis = in.readInt();
        this.semesterValidCount = in.readInt();
        this.goalMethod = in.readInt();
        this.curValidDis = in.readInt();
        this.requiredDays = in.readInt();
    }
}
