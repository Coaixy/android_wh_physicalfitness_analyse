package com.zjwh.android_wh_physicalfitness.entity.rollcall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RollCallRecordBean {
    private long recordDate;
    private int status;

    public long getRecordDate() {
        return this.recordDate;
    }

    public int getStatus() {
        return this.status;
    }

    public void setRecordDate(long recordDate) {
        this.recordDate = recordDate;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String toString() {
        return "RollCallRecordBean{recordDate=" + this.recordDate + ", status=" + this.status + '}';
    }
}
