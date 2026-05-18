package com.zjwh.android_wh_physicalfitness.entity;

import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PointJsonEntity {
    private String fivePointJson;
    private boolean freedomShowFence;

    @Nullable
    private String geoFencesJson;
    private Integer runAreaId;
    private boolean useZip;

    public PointJsonEntity() {
    }

    public String getFivePointJson() {
        return this.fivePointJson;
    }

    @Nullable
    public String getGeoFencesJson() {
        return this.geoFencesJson;
    }

    public Integer getRunAreaId() {
        return this.runAreaId;
    }

    public boolean getUseZip() {
        return this.useZip;
    }

    public boolean isFreedomShowFence() {
        return this.freedomShowFence;
    }

    public void setFivePointJson(String fivePointJson) {
        this.fivePointJson = fivePointJson;
    }

    public void setFreedomShowFence(boolean freedomShowFence) {
        this.freedomShowFence = freedomShowFence;
    }

    public void setGeoFencesJson(@Nullable String geoFencesJson) {
        this.geoFencesJson = geoFencesJson;
    }

    public void setRunAreaId(Integer runAreaId) {
        this.runAreaId = runAreaId;
    }

    public void setUseZip(boolean useZip) {
        this.useZip = useZip;
    }

    public PointJsonEntity(boolean useZip, String fivePointJson, Integer runAreaId, @Nullable String geoFencesJson) {
        this.useZip = useZip;
        this.fivePointJson = fivePointJson;
        this.runAreaId = runAreaId;
        this.geoFencesJson = geoFencesJson;
        this.freedomShowFence = false;
    }

    public PointJsonEntity(boolean useZip, String fivePointJson, Integer runAreaId, @Nullable String geoFencesJson, boolean freedomShowFence) {
        this.useZip = useZip;
        this.fivePointJson = fivePointJson;
        this.runAreaId = runAreaId;
        this.geoFencesJson = geoFencesJson;
        this.freedomShowFence = freedomShowFence;
    }
}
