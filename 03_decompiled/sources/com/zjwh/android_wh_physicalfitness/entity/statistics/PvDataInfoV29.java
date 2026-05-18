package com.zjwh.android_wh_physicalfitness.entity.statistics;

import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PvDataInfoV29 extends PvDataInfo {
    private String androidId;
    private String androidMac;
    private String sn;

    public enum PvType {
        EXPOSURE,
        CLICK
    }

    public PvDataInfoV29(int module, String item_id) {
        super(module, item_id);
        this.sn = CacheDataUtils.getDeviceId();
    }

    public String getAndroidId() {
        return this.androidId;
    }

    public String getAndroidMac() {
        return this.androidMac;
    }

    public String getSn() {
        return this.sn;
    }

    public void setAndroidId(String androidId) {
        this.androidId = androidId;
    }

    public void setAndroidMac(String androidMac) {
        this.androidMac = androidMac;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.statistics.PvDataInfo
    public String toString() {
        return "PvDataInfoV29{sn='" + this.sn + "', androidId='" + this.androidId + "', androidMac='" + this.androidMac + "'}";
    }
}
