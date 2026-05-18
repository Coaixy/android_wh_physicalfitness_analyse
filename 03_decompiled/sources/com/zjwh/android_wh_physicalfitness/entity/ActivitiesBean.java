package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ActivitiesBean {
    private int activityId;
    private int activityStatus;
    private String activityUrl;
    private String bigImageUrl;
    private long endTime;
    private String name;
    private boolean newAdd;
    private long startTime;

    public int getActivityId() {
        return this.activityId;
    }

    public int getActivityStatus() {
        return this.activityStatus;
    }

    public String getActivityUrl() {
        return this.activityUrl;
    }

    public String getBigImageUrl() {
        return this.bigImageUrl;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getName() {
        return this.name;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public boolean isNewAdd() {
        return this.newAdd;
    }

    public void setActivityId(int activityId) {
        this.activityId = activityId;
    }

    public void setActivityStatus(int activityStatus) {
        this.activityStatus = activityStatus;
    }

    public void setActivityUrl(String activityUrl) {
        this.activityUrl = activityUrl;
    }

    public void setBigImageUrl(String bigImageUrl) {
        this.bigImageUrl = bigImageUrl;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNewAdd(boolean newAdd) {
        this.newAdd = newAdd;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }
}
