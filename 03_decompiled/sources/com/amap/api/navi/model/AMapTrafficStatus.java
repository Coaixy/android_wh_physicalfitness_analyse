package com.amap.api.navi.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapTrafficStatus {
    private int linkIndex;
    private int mFineStatus;
    private int mLength;
    private int mStatus;

    public int getLength() {
        return this.mLength;
    }

    public int getLinkIndex() {
        return this.linkIndex;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public int getTrafficFineStatus() {
        return this.mFineStatus;
    }

    public void setLength(int i) {
        this.mLength = i;
    }

    public void setLinkIndex(int i) {
        this.linkIndex = i;
    }

    public void setStatus(int i) {
        this.mStatus = i;
    }

    public void setTrafficFineStatus(int i) {
        this.mFineStatus = i;
    }
}
