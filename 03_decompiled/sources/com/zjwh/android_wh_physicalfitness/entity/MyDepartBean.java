package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MyDepartBean {
    private String department;
    private int id;
    private int rootUnid;
    private boolean showClassEnum;

    public String getDepartment() {
        return this.department;
    }

    public int getId() {
        return this.id;
    }

    public int getRootUnid() {
        return this.rootUnid;
    }

    public boolean isShowClassEnum() {
        return this.showClassEnum;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRootUnid(int rootUnid) {
        this.rootUnid = rootUnid;
    }

    public void setShowClassEnum(boolean showClassEnum) {
        this.showClassEnum = showClassEnum;
    }

    public String toString() {
        return "MyDepartBean{id=" + this.id + ", rootUnid=" + this.rootUnid + ", department='" + this.department + "', showClassEnum=" + this.showClassEnum + '}';
    }
}
