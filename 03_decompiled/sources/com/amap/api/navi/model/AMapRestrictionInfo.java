package com.amap.api.navi.model;

import com.autonavi.ae.route.RestrictionInfo;
import com.autonavi.ae.route.RestrictionInfoDetail;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapRestrictionInfo {
    private int cityCode;
    private int descLen;
    public RestrictionInfoDetail[] infoDetailList;
    private String restrictionDesc;
    private String restrictionTitle;
    private String tips;
    private int titleLen;
    private int titleType;

    public AMapRestrictionInfo(RestrictionInfo restrictionInfo) {
        if (restrictionInfo == null) {
            return;
        }
        try {
            this.restrictionTitle = restrictionInfo.title;
            this.titleType = restrictionInfo.titleType;
            this.tips = restrictionInfo.tips;
            this.cityCode = restrictionInfo.cityCode;
            this.infoDetailList = restrictionInfo.infoList;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getCityCode() {
        return this.cityCode;
    }

    public int getDescLen() {
        return this.descLen;
    }

    public String getRestrictionDesc() {
        return this.restrictionDesc;
    }

    public String getRestrictionTitle() {
        return this.restrictionTitle;
    }

    public String getTips() {
        return this.tips;
    }

    public int getTitleLen() {
        return this.titleLen;
    }

    public int getTitleType() {
        return this.titleType;
    }
}
