package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class IndoorData implements Parcelable {
    public static final Parcelable.Creator<IndoorData> CREATOR = new Parcelable.Creator<IndoorData>() { // from class: com.amap.api.services.poisearch.IndoorData.1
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

    /* renamed from: a, reason: collision with root package name */
    private String f3331a;
    private int b;
    private String c;

    public IndoorData(String str, int i, String str2) {
        this.f3331a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFloor() {
        return this.b;
    }

    public String getFloorName() {
        return this.c;
    }

    public String getPoiId() {
        return this.f3331a;
    }

    public void setFloor(int i) {
        this.b = i;
    }

    public void setFloorName(String str) {
        this.c = str;
    }

    public void setPoiId(String str) {
        this.f3331a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3331a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
    }

    public IndoorData(Parcel parcel) {
        this.f3331a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readString();
    }
}
