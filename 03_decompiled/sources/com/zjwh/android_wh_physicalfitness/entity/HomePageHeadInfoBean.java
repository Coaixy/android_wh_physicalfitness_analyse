package com.zjwh.android_wh_physicalfitness.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class HomePageHeadInfoBean {

    @SerializedName(alternate = {"bicon"}, value = "bIcon")
    private String bIcon;
    private String campusName;
    private String departmentName;
    private int enrollmentYear;
    private int fansNum;
    private int gender;
    private String headPendantUrl;
    private String icon;
    private int interestNum;
    private int interestStatus;
    private String invitationCopy;
    private String invitationLink;
    private int inviteId;
    private int inviteStatus;
    private String logo;
    private String name;
    private String perSign;
    private int praiseNum;
    private boolean talent;

    public String getCampusName() {
        return this.campusName;
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public int getEnrollmentYear() {
        return this.enrollmentYear;
    }

    public int getFansNum() {
        return this.fansNum;
    }

    public int getGender() {
        return this.gender;
    }

    public String getHeadPendantUrl() {
        return this.headPendantUrl;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getInterestNum() {
        return this.interestNum;
    }

    public int getInterestStatus() {
        return this.interestStatus;
    }

    public String getInviteCopy() {
        return this.invitationCopy;
    }

    public int getInviteId() {
        return this.inviteId;
    }

    public String getInviteLink() {
        return this.invitationLink;
    }

    public int getInviteStatus() {
        return this.inviteStatus;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getPerSign() {
        return this.perSign;
    }

    public int getPraiseNum() {
        return this.praiseNum;
    }

    public String getbIcon() {
        return this.bIcon;
    }

    public boolean isTalent() {
        return this.talent;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    public void setFansNum(int fansNum) {
        this.fansNum = fansNum;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setHeadPendantUrl(String headPendantUrl) {
        this.headPendantUrl = headPendantUrl;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setInterestNum(int interestNum) {
        this.interestNum = interestNum;
    }

    public void setInterestStatus(int interestStatus) {
        this.interestStatus = interestStatus;
    }

    public void setInviteCopy(String inviteCopy) {
        this.invitationCopy = inviteCopy;
    }

    public void setInviteId(int inviteId) {
        this.inviteId = inviteId;
    }

    public void setInviteLink(String inviteLink) {
        this.invitationLink = inviteLink;
    }

    public void setInviteStatus(int inviteStatus) {
        this.inviteStatus = inviteStatus;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPerSign(String perSign) {
        this.perSign = perSign;
    }

    public void setPraiseNum(int praiseNum) {
        this.praiseNum = praiseNum;
    }

    @Deprecated
    public void setTalent(boolean talent) {
        this.talent = talent;
    }

    public void setbIcon(String bIcon) {
        this.bIcon = bIcon;
    }

    public String toString() {
        return "HomePageHeadInfoBean{gender=" + this.gender + ", name='" + this.name + "', perSign='" + this.perSign + "', campusName='" + this.campusName + "', departmentName='" + this.departmentName + "', enrollmentYear=" + this.enrollmentYear + ", icon='" + this.icon + "', bIcon='" + this.bIcon + "', fansNum=" + this.fansNum + ", interestNum=" + this.interestNum + ", praiseNum=" + this.praiseNum + ", interestStatus=" + this.interestStatus + ", talent=" + this.talent + ", logo='" + this.logo + "', inviteCopy='" + this.invitationCopy + "', inviteLink='" + this.invitationLink + "'}";
    }
}
