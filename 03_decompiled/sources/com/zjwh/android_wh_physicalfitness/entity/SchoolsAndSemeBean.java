package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SchoolsAndSemeBean {
    private boolean isSelected = false;
    private String name;
    private int rootUnid;
    private List<SemesterInfoBean> semesters;

    public String getName() {
        return this.name;
    }

    public int getRootUnid() {
        return this.rootUnid;
    }

    public List<SemesterInfoBean> getSemesters() {
        return this.semesters;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRootUnid(int rootUnid) {
        this.rootUnid = rootUnid;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setSemesters(List<SemesterInfoBean> semesters) {
        this.semesters = semesters;
    }

    public String toString() {
        return "SchoolsAndSemeBean{name='" + this.name + "', rootUnid=" + this.rootUnid + ", semesters=" + this.semesters + '}';
    }
}
