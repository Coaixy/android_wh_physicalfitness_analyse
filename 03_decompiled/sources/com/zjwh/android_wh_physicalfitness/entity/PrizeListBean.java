package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PrizeListBean implements Parcelable {
    public static final Parcelable.Creator<PrizeListBean> CREATOR = new Parcelable.Creator<PrizeListBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.PrizeListBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrizeListBean createFromParcel(Parcel source) {
            return new PrizeListBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrizeListBean[] newArray(int size) {
            return new PrizeListBean[size];
        }
    };
    private String adExposingCodes;
    private String bgColor;
    private String defineText1;
    private String defineText2;
    private String definedUrl;
    private String imgUrl;
    private boolean isRedeem;
    private String logoUrl;
    private int prizeId;
    private String prizeName;
    private long prizeValidEndTime;
    private long prizeValidStartTime;
    private String redeemText;
    private int status;

    public PrizeListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdExposingCodes() {
        return this.adExposingCodes;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getDefineText1() {
        return this.defineText1;
    }

    public String getDefineText2() {
        return this.defineText2;
    }

    public String getDefinedUrl() {
        return this.definedUrl;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public int getPrizeId() {
        return this.prizeId;
    }

    public String getPrizeName() {
        return this.prizeName;
    }

    public long getPrizeValidEndTime() {
        return this.prizeValidEndTime;
    }

    public long getPrizeValidStartTime() {
        return this.prizeValidStartTime;
    }

    public String getRedeemText() {
        return this.redeemText;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isRedeem() {
        return this.isRedeem;
    }

    public void setAdExposingCodes(String adExposingCodes) {
        this.adExposingCodes = adExposingCodes;
    }

    public void setBgColor(String bgColor) {
        this.bgColor = bgColor;
    }

    public void setDefineText1(String defineText1) {
        this.defineText1 = defineText1;
    }

    public void setDefineText2(String defineText2) {
        this.defineText2 = defineText2;
    }

    public void setDefinedUrl(String definedUrl) {
        this.definedUrl = definedUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setPrizeId(int prizeId) {
        this.prizeId = prizeId;
    }

    public void setPrizeName(String prizeName) {
        this.prizeName = prizeName;
    }

    public void setPrizeValidEndTime(long prizeValidEndTime) {
        this.prizeValidEndTime = prizeValidEndTime;
    }

    public void setPrizeValidStartTime(long prizeValidStartTime) {
        this.prizeValidStartTime = prizeValidStartTime;
    }

    public void setRedeem(boolean redeem) {
        this.isRedeem = redeem;
    }

    public void setRedeemText(String redeemText) {
        this.redeemText = redeemText;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String toString() {
        return "PrizeListBean{prizeName='" + this.prizeName + "', prizeValidStartTime=" + this.prizeValidStartTime + ", prizeValidEndTime=" + this.prizeValidEndTime + ", logoUrl='" + this.logoUrl + "', bgColor='" + this.bgColor + "', isRedeem=" + this.isRedeem + ", definedUrl='" + this.definedUrl + "', defineText1='" + this.defineText1 + "', defineText2='" + this.defineText2 + "', redeemText='" + this.redeemText + "', adExposingCodes='" + this.adExposingCodes + "', status=" + this.status + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.prizeId);
        parcel.writeString(this.prizeName);
        parcel.writeLong(this.prizeValidStartTime);
        parcel.writeLong(this.prizeValidEndTime);
        parcel.writeString(this.logoUrl);
        parcel.writeString(this.bgColor);
        parcel.writeByte(this.isRedeem ? (byte) 1 : (byte) 0);
        parcel.writeString(this.definedUrl);
        parcel.writeString(this.defineText1);
        parcel.writeString(this.defineText2);
        parcel.writeString(this.redeemText);
        parcel.writeString(this.adExposingCodes);
        parcel.writeInt(this.status);
        parcel.writeString(this.imgUrl);
    }

    public PrizeListBean(Parcel in) {
        this.prizeId = in.readInt();
        this.prizeName = in.readString();
        this.prizeValidStartTime = in.readLong();
        this.prizeValidEndTime = in.readLong();
        this.logoUrl = in.readString();
        this.bgColor = in.readString();
        this.isRedeem = in.readByte() != 0;
        this.definedUrl = in.readString();
        this.defineText1 = in.readString();
        this.defineText2 = in.readString();
        this.redeemText = in.readString();
        this.adExposingCodes = in.readString();
        this.status = in.readInt();
        this.imgUrl = in.readString();
    }
}
