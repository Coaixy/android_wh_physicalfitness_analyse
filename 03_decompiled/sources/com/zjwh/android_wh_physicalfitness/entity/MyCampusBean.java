package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MyCampusBean {
    private boolean allowChange;
    private boolean isSelected;
    private String name;
    private int unid;

    public String getName() {
        return this.name;
    }

    public int getUnid() {
        return this.unid;
    }

    public boolean isAllowChange() {
        return this.allowChange;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setAllowChange(boolean allowChange) {
        this.allowChange = allowChange;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public String toString() {
        return "MyCampusBean{name='" + this.name + "', unid=" + this.unid + '}';
    }
}
