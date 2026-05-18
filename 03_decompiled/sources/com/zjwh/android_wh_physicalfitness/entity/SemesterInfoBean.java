package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SemesterInfoBean {
    private boolean isSelected;
    private String name;
    private int sid;

    public String getName() {
        return this.name;
    }

    public int getSid() {
        return this.sid;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String toString() {
        return "SemesterInfoBean{name='" + this.name + "', sid=" + this.sid + '}';
    }
}
