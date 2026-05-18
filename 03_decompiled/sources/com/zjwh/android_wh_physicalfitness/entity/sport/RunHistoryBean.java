package com.zjwh.android_wh_physicalfitness.entity.sport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunHistoryBean implements Serializable, Comparable<RunHistoryBean> {
    private int appealStatus;
    private boolean complete;
    private long flag;
    private boolean isUpload;

    @Nullable
    private Integer prize;
    private String prizeName;
    private int recordId;
    private String recordUrl;
    private int rrid;
    private double speed;
    private int sportType;
    private long startTime;
    private int status;
    private long stopTime;
    private String themeImg;
    private int totalDis;
    private long totalTime;
    private int type;
    private String uuid;
    private int validDis;
    private long validTime;

    public int getAppealStatus() {
        return this.appealStatus;
    }

    public boolean getComplete() {
        return this.complete;
    }

    public long getFlag() {
        return this.flag;
    }

    public boolean getIsUpload() {
        return this.isUpload;
    }

    @Nullable
    public Integer getPrize() {
        return this.prize;
    }

    public String getPrizeName() {
        return this.prizeName;
    }

    public int getRecordId() {
        return this.recordId;
    }

    public String getRecordUrl() {
        return this.recordUrl;
    }

    public int getRrid() {
        return this.rrid;
    }

    public double getSpeed() {
        return this.speed;
    }

    public int getSportType() {
        return this.sportType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getStatus() {
        return this.status;
    }

    public long getStopTime() {
        return this.stopTime;
    }

    public String getThemeImg() {
        return this.themeImg;
    }

    public int getTotalDis() {
        return this.totalDis;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public int getType() {
        return this.type;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int getValidDis() {
        return this.validDis;
    }

    public long getValidTime() {
        return this.validTime;
    }

    public void setAppealStatus(int appealStatus) {
        this.appealStatus = appealStatus;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public void setFlag(long flag) {
        this.flag = flag;
    }

    public void setIsUpload(boolean upload) {
        this.isUpload = upload;
    }

    public void setPrize(Integer prize) {
        this.prize = prize;
    }

    public void setPrizeName(String prizeName) {
        this.prizeName = prizeName;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public void setRecordUrl(String recordUrl) {
        this.recordUrl = recordUrl;
    }

    public void setRrid(int rrid) {
        this.rrid = rrid;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setSportType(int sportType) {
        this.sportType = sportType;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setStopTime(long stopTime) {
        this.stopTime = stopTime;
    }

    public void setThemeImg(String themeImg) {
        this.themeImg = themeImg;
    }

    public void setTotalDis(int totalDis) {
        this.totalDis = totalDis;
    }

    public void setTotalTime(long totalTime) {
        this.totalTime = totalTime;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setValidDis(int validDis) {
        this.validDis = validDis;
    }

    public void setValidTime(long validTime) {
        this.validTime = validTime;
    }

    public String toString() {
        return "RunHistoryBean{uuid='" + this.uuid + "', recordId=" + this.recordId + ", totalDis=" + this.totalDis + ", totalTime=" + this.totalTime + ", startTime=" + this.startTime + ", stopTime=" + this.stopTime + ", sportType=" + this.sportType + ", speed=" + this.speed + ", complete=" + this.complete + ", recordUrl='" + this.recordUrl + "', prizeName='" + this.prizeName + "', status=" + this.status + ", isUpload=" + this.isUpload + ", appealStatus=" + this.appealStatus + ", rrid=" + this.rrid + ", validDis=" + this.validDis + ", validTime=" + this.validTime + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull RunHistoryBean other) {
        if (getStartTime() > other.getStartTime()) {
            return -1;
        }
        return getStartTime() < other.getStartTime() ? 1 : 0;
    }
}
