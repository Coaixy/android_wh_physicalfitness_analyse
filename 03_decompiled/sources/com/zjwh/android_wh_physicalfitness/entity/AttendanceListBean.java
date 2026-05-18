package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AttendanceListBean {
    private List<AttendanceValidBean> fragments;
    private long signinTime;
    private int status;
    private int validTime;

    public List<AttendanceValidBean> getFragments() {
        return this.fragments;
    }

    public long getSigninTime() {
        return this.signinTime;
    }

    public int getStatus() {
        return this.status;
    }

    public int getValidTime() {
        return this.validTime;
    }

    public void setFragments(List<AttendanceValidBean> fragments) {
        this.fragments = fragments;
    }

    public void setSigninTime(long signinTime) {
        this.signinTime = signinTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setValidTime(int validTime) {
        this.validTime = validTime;
    }

    public String toString() {
        return "AttendanceListBean{status=" + this.status + ", signinTime=" + this.signinTime + ", fragments=" + this.fragments + ", validTime=" + this.validTime + '}';
    }
}
