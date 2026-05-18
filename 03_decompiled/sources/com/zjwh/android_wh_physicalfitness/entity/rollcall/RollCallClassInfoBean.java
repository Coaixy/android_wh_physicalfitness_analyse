package com.zjwh.android_wh_physicalfitness.entity.rollcall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RollCallClassInfoBean {
    private String className;
    private int crcid;
    private String device;
    private int rollCallStatus;
    private int signStatus;
    private int studentCount;
    private String teacherName;

    public String getClassName() {
        return this.className;
    }

    public int getCrcid() {
        return this.crcid;
    }

    public String getDevice() {
        return this.device;
    }

    public int getRollCallStatus() {
        return this.rollCallStatus;
    }

    public int getSignStatus() {
        return this.signStatus;
    }

    public int getStudentCount() {
        return this.studentCount;
    }

    public String getTeacherName() {
        return this.teacherName;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setCrcid(int crcid) {
        this.crcid = crcid;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setRollCallStatus(int rollCallStatus) {
        this.rollCallStatus = rollCallStatus;
    }

    public void setSignStatus(int signStatus) {
        this.signStatus = signStatus;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String toString() {
        return "RollCallClassInfoBean{className='" + this.className + "', teacherName='" + this.teacherName + "', studentCount=" + this.studentCount + ", rollCallStatus=" + this.rollCallStatus + ", signStatus=" + this.signStatus + ", device='" + this.device + "', crcid=" + this.crcid + '}';
    }
}
