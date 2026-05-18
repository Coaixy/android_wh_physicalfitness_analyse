package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SemesterTipBean implements Parcelable {
    public static final Parcelable.Creator<SemesterTipBean> CREATOR = new Parcelable.Creator<SemesterTipBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.SemesterTipBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SemesterTipBean createFromParcel(Parcel source) {
            return new SemesterTipBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SemesterTipBean[] newArray(int size) {
            return new SemesterTipBean[size];
        }
    };
    private String countLimit;
    private String distanceLimit;
    private String gradeLimit;
    private boolean hasSemester;
    private List<String> runValidTime;
    private String semesterCountGoal;
    private String semesterGoal;
    private String speedLimit;
    private String stepLimit;
    private String time;

    public SemesterTipBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCountLimit() {
        return this.countLimit;
    }

    public String getDistanceLimit() {
        return this.distanceLimit;
    }

    public String getGradeLimit() {
        return this.gradeLimit;
    }

    public List<String> getRunValidTime() {
        return this.runValidTime;
    }

    public String getSemesterCountGoal() {
        return this.semesterCountGoal;
    }

    public String getSemesterGoal() {
        return this.semesterGoal;
    }

    public String getSpeedLimit() {
        return this.speedLimit;
    }

    public String getStepLimit() {
        return this.stepLimit;
    }

    public String getTime() {
        return this.time;
    }

    public boolean isHasSemester() {
        return this.hasSemester;
    }

    public void setCountLimit(String countLimit) {
        this.countLimit = countLimit;
    }

    public void setDistanceLimit(String distanceLimit) {
        this.distanceLimit = distanceLimit;
    }

    public void setGradeLimit(String gradeLimit) {
        this.gradeLimit = gradeLimit;
    }

    public void setHasSemester(boolean hasSemester) {
        this.hasSemester = hasSemester;
    }

    public void setRunValidTime(List<String> runValidTime) {
        this.runValidTime = runValidTime;
    }

    public void setSemesterCountGoal(String semesterCountGoal) {
        this.semesterCountGoal = semesterCountGoal;
    }

    public void setSemesterGoal(String semesterGoal) {
        this.semesterGoal = semesterGoal;
    }

    public void setSpeedLimit(String speedLimit) {
        this.speedLimit = speedLimit;
    }

    public void setStepLimit(String stepLimit) {
        this.stepLimit = stepLimit;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String toString() {
        return "SemesterTipBean{hasSemester=" + this.hasSemester + ", semesterGoal='" + this.semesterGoal + "', time='" + this.time + "', gradeLimit='" + this.gradeLimit + "', distanceLimit='" + this.distanceLimit + "', speedLimit='" + this.speedLimit + "', runValidTime=" + this.runValidTime + ", stepLimit='" + this.stepLimit + "', semesterCountGoal='" + this.semesterCountGoal + "', countLimit='" + this.countLimit + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hasSemester ? (byte) 1 : (byte) 0);
        parcel.writeString(this.semesterGoal);
        parcel.writeString(this.time);
        parcel.writeString(this.gradeLimit);
        parcel.writeString(this.distanceLimit);
        parcel.writeString(this.speedLimit);
        parcel.writeStringList(this.runValidTime);
        parcel.writeString(this.stepLimit);
        parcel.writeString(this.semesterCountGoal);
        parcel.writeString(this.countLimit);
    }

    public SemesterTipBean(Parcel in) {
        this.hasSemester = in.readByte() != 0;
        this.semesterGoal = in.readString();
        this.time = in.readString();
        this.gradeLimit = in.readString();
        this.distanceLimit = in.readString();
        this.speedLimit = in.readString();
        this.runValidTime = in.createStringArrayList();
        this.stepLimit = in.readString();
        this.semesterCountGoal = in.readString();
        this.countLimit = in.readString();
    }
}
