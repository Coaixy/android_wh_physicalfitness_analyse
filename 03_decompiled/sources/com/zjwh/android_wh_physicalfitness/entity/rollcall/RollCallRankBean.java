package com.zjwh.android_wh_physicalfitness.entity.rollcall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RollCallRankBean {
    private String campusId;
    private String icon;
    private int order;
    private int sex;
    private long signTime;
    private String studentName;

    public String getCampusId() {
        return this.campusId;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getOrder() {
        return this.order;
    }

    public int getSex() {
        return this.sex;
    }

    public long getSignTime() {
        return this.signTime;
    }

    public String getStudentName() {
        return this.studentName;
    }

    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setSignTime(long signTime) {
        this.signTime = signTime;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String toString() {
        return "RollCallRankBean{order=" + this.order + ", studentName='" + this.studentName + "', campusId='" + this.campusId + "', signTime=" + this.signTime + ", icon='" + this.icon + "', sex=" + this.sex + '}';
    }
}
