package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class LocJsonEntity {
    private String allLocJson;
    private boolean useZip;

    public LocJsonEntity() {
    }

    public String getAllLocJson() {
        return this.allLocJson;
    }

    public boolean getUseZip() {
        return this.useZip;
    }

    public void setAllLocJson(String allLocJson) {
        this.allLocJson = allLocJson;
    }

    public void setUseZip(boolean useZip) {
        this.useZip = useZip;
    }

    public LocJsonEntity(boolean useZip, String allLocJson) {
        this.useZip = useZip;
        this.allLocJson = allLocJson;
    }
}
