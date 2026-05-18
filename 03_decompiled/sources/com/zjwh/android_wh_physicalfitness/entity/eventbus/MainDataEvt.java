package com.zjwh.android_wh_physicalfitness.entity.eventbus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MainDataEvt {
    private boolean isDataChange;
    private int selectedIndex;

    public MainDataEvt(boolean isDataChange) {
        this.isDataChange = isDataChange;
    }

    public int getSelectedModuleId() {
        return this.selectedIndex;
    }

    public boolean isDataChange() {
        return this.isDataChange;
    }

    public void setDataChange(boolean dataChange) {
        this.isDataChange = dataChange;
    }

    public void setSelectedIndex(int selectedIndex) {
        this.selectedIndex = selectedIndex;
    }

    public MainDataEvt(int selectedIndex) {
        this.selectedIndex = selectedIndex;
    }
}
