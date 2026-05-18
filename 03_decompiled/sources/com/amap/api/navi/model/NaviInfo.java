package com.amap.api.navi.model;

import android.graphics.Bitmap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NaviInfo {
    protected int currentSpeed;
    private Bitmap iconBitmap;
    protected int mCurLinkIndex;
    protected int mCurPointIndex;
    protected String mCurRoadName;
    protected int mCurSegIndex;
    protected AMapExitDirectionInfo mExitDirectionInfo;
    protected int mIcon;
    protected String mNextRoadName;
    protected int mRouteRemainDis;
    protected int mRouteRemainTime;
    protected int mSegRemainDis;
    protected int mSegRemainTime;
    protected int mType;
    protected AMapNotAvoidInfo notAvoidInfo;
    protected long pathID;
    protected int routeRemainLightCount;
    private AMapNaviToViaInfo[] toViaInfos;

    public int getCurLink() {
        return this.mCurLinkIndex;
    }

    public int getCurPoint() {
        return this.mCurPointIndex;
    }

    public int getCurStep() {
        return this.mCurSegIndex;
    }

    public int getCurStepRetainDistance() {
        return this.mSegRemainDis;
    }

    public int getCurStepRetainTime() {
        return this.mSegRemainTime;
    }

    public String getCurrentRoadName() {
        return this.mCurRoadName;
    }

    public int getCurrentSpeed() {
        return this.currentSpeed;
    }

    public AMapExitDirectionInfo getExitDirectionInfo() {
        return this.mExitDirectionInfo;
    }

    public Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public int getIconType() {
        return this.mIcon;
    }

    public int getNaviType() {
        return this.mType;
    }

    public String getNextRoadName() {
        return this.mNextRoadName;
    }

    public AMapNotAvoidInfo getNotAvoidInfo() {
        return this.notAvoidInfo;
    }

    public long getPathId() {
        return this.pathID;
    }

    public int getPathRetainDistance() {
        return this.mRouteRemainDis;
    }

    public int getPathRetainTime() {
        return this.mRouteRemainTime;
    }

    public int getRouteRemainLightCount() {
        return this.routeRemainLightCount;
    }

    public AMapNaviToViaInfo[] getToViaInfo() {
        return this.toViaInfos;
    }

    public void setCurLink(int i) {
        this.mCurLinkIndex = i;
    }

    public void setCurPoint(int i) {
        this.mCurPointIndex = i;
    }

    public void setCurStep(int i) {
        this.mCurSegIndex = i;
    }

    public void setCurStepRetainDistance(int i) {
        this.mSegRemainDis = i;
    }

    public void setCurStepRetainTime(int i) {
        this.mSegRemainTime = i;
    }

    public void setCurrentRoadName(String str) {
        this.mCurRoadName = str;
    }

    public void setCurrentSpeed(int i) {
        this.currentSpeed = i;
    }

    public void setExitDirectionInfo(AMapExitDirectionInfo aMapExitDirectionInfo) {
        this.mExitDirectionInfo = aMapExitDirectionInfo;
    }

    public void setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
    }

    public void setIconType(int i) {
        this.mIcon = i;
    }

    public void setNaviType(int i) {
        this.mType = i;
    }

    public void setNextRoadName(String str) {
        this.mNextRoadName = str;
    }

    public void setNotAvoidInfo(AMapNotAvoidInfo aMapNotAvoidInfo) {
        this.notAvoidInfo = aMapNotAvoidInfo;
    }

    public void setPathId(long j) {
        this.pathID = j;
    }

    public void setPathRetainDistance(int i) {
        this.mRouteRemainDis = i;
    }

    public void setPathRetainTime(int i) {
        this.mRouteRemainTime = i;
    }

    public void setRouteRemainLightCount(int i) {
        this.routeRemainLightCount = i;
    }

    public void setToViaInfo(AMapNaviToViaInfo[] aMapNaviToViaInfoArr) {
        this.toViaInfos = aMapNaviToViaInfoArr;
    }
}
