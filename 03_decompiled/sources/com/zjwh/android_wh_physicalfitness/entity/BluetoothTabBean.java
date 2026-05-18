package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BluetoothTabBean {
    private String finishedTab;
    private int invalidTab;
    private int totalTab;

    public String getFinishedTab() {
        return this.finishedTab;
    }

    public int getInvalidTab() {
        return this.invalidTab;
    }

    public int getTotalTab() {
        return this.totalTab;
    }

    public void setFinishedTab(String finishedTab) {
        this.finishedTab = finishedTab;
    }

    public void setInvalidTab(int invalidTab) {
        this.invalidTab = invalidTab;
    }

    public void setTotalTab(int totalTab) {
        this.totalTab = totalTab;
    }

    public String toString() {
        return "BluetoothTabBean{invalidTab=" + this.invalidTab + ", totalTab=" + this.totalTab + ", finishedTab='" + this.finishedTab + "'}";
    }
}
