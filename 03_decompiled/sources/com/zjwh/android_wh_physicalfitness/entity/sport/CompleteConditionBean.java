package com.zjwh.android_wh_physicalfitness.entity.sport;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class CompleteConditionBean {
    private boolean complete;
    private int completeStatus;
    private String iconUrl;
    private String reason;
    private int type;

    public CompleteConditionBean() {
    }

    public int getCompleteStatus() {
        return this.completeStatus;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getReason() {
        return this.reason;
    }

    public int getType() {
        return this.type;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public void setCompleteStatus(int completeStatus) {
        this.completeStatus = completeStatus;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setType(int type) {
        this.type = type;
    }

    public CompleteConditionBean(String reason, boolean complete) {
        this.reason = reason;
        this.complete = complete;
    }
}
