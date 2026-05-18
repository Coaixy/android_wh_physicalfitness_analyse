package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class StuClassResModel extends MyStudentBean {
    public int cid;
    public String className;
    public int studentNum;

    public StuClassResModel(int cid, String className, int studentNum) {
        this.cid = cid;
        this.className = className;
        this.studentNum = studentNum;
    }

    public int getCid() {
        return this.cid;
    }

    public String getClassName() {
        return this.className;
    }

    public int getStudentNum() {
        return this.studentNum;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setStudentNum(int studentNum) {
        this.studentNum = studentNum;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.MyStudentBean
    public String toString() {
        return "StuClassResModel{cid=" + this.cid + ", className='" + this.className + "', studentNum=" + this.studentNum + '}';
    }

    public StuClassResModel() {
        setViewType(1);
    }
}
