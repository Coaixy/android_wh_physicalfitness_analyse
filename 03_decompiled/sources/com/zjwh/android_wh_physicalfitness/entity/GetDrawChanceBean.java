package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GetDrawChanceBean implements Parcelable {
    public static final Parcelable.Creator<GetDrawChanceBean> CREATOR = new Parcelable.Creator<GetDrawChanceBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetDrawChanceBean createFromParcel(Parcel source) {
            return new GetDrawChanceBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetDrawChanceBean[] newArray(int size) {
            return new GetDrawChanceBean[size];
        }
    };
    private boolean completed;
    private int luckyDrawCondition;
    private List<PrizeListBean> prizeList;
    private int rrid;
    private String uuid;

    public GetDrawChanceBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLuckyDrawCondition() {
        return this.luckyDrawCondition;
    }

    public List<PrizeListBean> getPrizeList() {
        return this.prizeList;
    }

    public int getRrid() {
        return this.rrid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setLuckyDrawCondition(int luckyDrawCondition) {
        this.luckyDrawCondition = luckyDrawCondition;
    }

    public void setPrizeList(List<PrizeListBean> prizeList) {
        this.prizeList = prizeList;
    }

    public void setRrid(int rrid) {
        this.rrid = rrid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String toString() {
        return "GetDrawChanceBean{uuid='" + this.uuid + "', rrid=" + this.rrid + ", luckyDrawCondition=" + this.luckyDrawCondition + ", completed=" + this.completed + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uuid);
        parcel.writeInt(this.rrid);
        parcel.writeInt(this.luckyDrawCondition);
        parcel.writeTypedList(this.prizeList);
        parcel.writeByte(this.completed ? (byte) 1 : (byte) 0);
    }

    public GetDrawChanceBean(Parcel in) {
        this.uuid = in.readString();
        this.rrid = in.readInt();
        this.luckyDrawCondition = in.readInt();
        this.prizeList = in.createTypedArrayList(PrizeListBean.CREATOR);
        this.completed = in.readByte() != 0;
    }
}
