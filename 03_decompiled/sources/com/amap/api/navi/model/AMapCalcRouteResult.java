package com.amap.api.navi.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapCalcRouteResult {
    private int calcRouteType;
    private int errorCode;
    private String errorDescription;
    private String errorDetail;
    private int[] routeId;

    public AMapCalcRouteResult() {
        this.errorCode = 0;
        this.calcRouteType = 0;
        this.errorDetail = "";
    }

    public int getCalcRouteType() {
        return this.calcRouteType;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public String getErrorDetail() {
        return this.errorDetail;
    }

    public int[] getRouteid() {
        return this.routeId;
    }

    public void setCalcRouteType(int i) {
        this.calcRouteType = i;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    public void setErrorDetail(String str) {
        this.errorDetail = str;
    }

    public void setRouteid(int[] iArr) {
        this.routeId = iArr;
    }

    public AMapCalcRouteResult(int i) {
        this.calcRouteType = 0;
        this.errorDetail = "";
        this.errorCode = i;
    }
}
