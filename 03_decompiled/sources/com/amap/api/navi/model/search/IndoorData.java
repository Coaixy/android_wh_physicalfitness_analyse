package com.amap.api.navi.model.search;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class IndoorData implements Parcelable {
    public static final Parcelable.Creator<IndoorData> CREATOR = new Parcelable.Creator<IndoorData>() { // from class: com.amap.api.navi.model.search.IndoorData.1
        private static IndoorData a(Parcel parcel) {
            return new IndoorData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorData createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorData[] newArray(int i) {
            return a(i);
        }

        private static IndoorData[] a(int i) {
            return new IndoorData[i];
        }
    };
    private int mFloor;
    private String mFloorname;
    private String mPoiId;

    public IndoorData(String str, int i, String str2) {
        this.mPoiId = str;
        this.mFloor = i;
        this.mFloorname = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFloor() {
        return this.mFloor;
    }

    public String getFloorName() {
        return this.mFloorname;
    }

    public String getPoiId() {
        return this.mPoiId;
    }

    public void setFloor(int i) {
        this.mFloor = i;
    }

    public void setFloorName(String str) {
        this.mFloorname = str;
    }

    public void setPoiId(String str) {
        this.mPoiId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mPoiId);
        parcel.writeInt(this.mFloor);
        parcel.writeString(this.mFloorname);
    }

    public IndoorData(Parcel parcel) {
        this.mPoiId = parcel.readString();
        this.mFloor = parcel.readInt();
        this.mFloorname = parcel.readString();
    }
}
