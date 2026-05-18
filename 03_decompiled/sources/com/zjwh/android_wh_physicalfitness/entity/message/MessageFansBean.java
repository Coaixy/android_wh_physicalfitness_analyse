package com.zjwh.android_wh_physicalfitness.entity.message;

import com.zjwh.android_wh_physicalfitness.entity.umengpush.MultiAdapterBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageFansBean extends MultiAdapterBean {
    private String avatarUrl;
    private int gender;
    private int interestStatus;
    private long interestTime;
    private boolean isServiceDoing;
    private String name;
    private String personalSign;
    private boolean talent;
    private int uid;
    private String university;

    public MessageFansBean() {
        setViewType(3);
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public int getGender() {
        return this.gender;
    }

    public int getInterestStatus() {
        return this.interestStatus;
    }

    public long getInterestTime() {
        return this.interestTime;
    }

    public String getName() {
        return this.name;
    }

    public String getPersonalSign() {
        return this.personalSign;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUniversity() {
        return this.university;
    }

    public boolean isServiceDoing() {
        return this.isServiceDoing;
    }

    public boolean isTalent() {
        return this.talent;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setInterestStatus(int interestStatus) {
        this.interestStatus = interestStatus;
    }

    public void setInterestTime(long interestTime) {
        this.interestTime = interestTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPersonalSign(String personalSign) {
        this.personalSign = personalSign;
    }

    public void setServiceDoing(boolean serviceDoing) {
        this.isServiceDoing = serviceDoing;
    }

    public void setTalent(boolean talent) {
        this.talent = talent;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String toString() {
        return "MessageFansBean{uid=" + this.uid + ", name='" + this.name + "', gender=" + this.gender + ", personalSign='" + this.personalSign + "', avatarUrl='" + this.avatarUrl + "', interestStatus=" + this.interestStatus + ", interestTime=" + this.interestTime + ", university='" + this.university + "', isServiceDoing=" + this.isServiceDoing + '}';
    }
}
