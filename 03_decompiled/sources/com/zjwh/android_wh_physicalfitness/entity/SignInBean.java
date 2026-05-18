package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SignInBean {
    private String device;
    private long endTime;
    private int fitAll;
    private int minDuration;
    private String name;
    private long recordId;
    private int signStatus;
    private long signinTime;
    private long signoutTime;
    private long startTime;
    private long targetId;
    private long validTime;

    public String getDevice() {
        return this.device;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getFitAll() {
        return this.fitAll;
    }

    public int getMinDuration() {
        return this.minDuration;
    }

    public String getName() {
        return this.name;
    }

    public long getRecordId() {
        return this.recordId;
    }

    public int getSignStatus() {
        return this.signStatus;
    }

    public long getSigninTime() {
        return this.signinTime;
    }

    public long getSignoutTime() {
        return this.signoutTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getTargetId() {
        return this.targetId;
    }

    public long getValidTime() {
        return this.validTime;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setFitAll(int fitAll) {
        this.fitAll = fitAll;
    }

    public void setMinDuration(int minDuration) {
        this.minDuration = minDuration;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRecordId(long recordId) {
        this.recordId = recordId;
    }

    public void setSignStatus(int signStatus) {
        this.signStatus = signStatus;
    }

    public void setSigninTime(long signinTime) {
        this.signinTime = signinTime;
    }

    public void setSignoutTime(long signoutTime) {
        this.signoutTime = signoutTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setTargetId(long targetId) {
        this.targetId = targetId;
    }

    public void setValidTime(long validTime) {
        this.validTime = validTime;
    }

    public String toString() {
        return "SignInBean{recordId=" + this.recordId + ", targetId=" + this.targetId + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", signStatus=" + this.signStatus + ", signoutTime=" + this.signoutTime + ", signinTime=" + this.signinTime + ", device='" + this.device + "', validTime=" + this.validTime + ", minDuration=" + this.minDuration + ", fitAll=" + this.fitAll + ", name='" + this.name + "'}";
    }
}
