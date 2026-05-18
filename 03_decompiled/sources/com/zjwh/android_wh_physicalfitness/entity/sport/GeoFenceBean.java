package com.zjwh.android_wh_physicalfitness.entity.sport;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GeoFenceBean {
    public static final String SP_GEO_FENCE = "sp_geo_fence";
    private List<GeoFencesBean> geoFences;
    private long updateTime;

    public List<GeoFencesBean> getGeoFences() {
        return this.geoFences;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setGeoFences(List<GeoFencesBean> geoFences) {
        this.geoFences = geoFences;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public String toString() {
        return "GeoFenceBean{updateTime=" + this.updateTime + ", geoFences=" + this.geoFences + '}';
    }
}
