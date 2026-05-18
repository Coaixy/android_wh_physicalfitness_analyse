package com.zjwh.android_wh_physicalfitness.entity.statistics;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PvDataInfo {
    public String itemId;
    public int module;
    public int stayTime;

    public PvDataInfo(int module, String item_id) {
        this.module = module;
        this.itemId = item_id;
    }

    public String toString() {
        return "PvDataInfo{module=" + this.module + ", item_id='" + this.itemId + "',stay_time=" + this.stayTime + '}';
    }

    public PvDataInfo(int module, String item_id, int stay_time) {
        this.module = module;
        this.itemId = item_id;
        this.stayTime = stay_time;
    }

    public PvDataInfo() {
        this.itemId = "";
    }
}
