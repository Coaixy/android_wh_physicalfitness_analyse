package com.opos.mobad.model.data;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class InstantData extends a implements Parcelable {
    public static final Parcelable.Creator<InstantData> CREATOR = new Parcelable.Creator<InstantData>() { // from class: com.opos.mobad.model.data.InstantData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InstantData createFromParcel(Parcel parcel) {
            if (parcel != null) {
                return new InstantData(parcel.readString(), parcel.readString());
            }
            return null;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InstantData[] newArray(int i) {
            return new InstantData[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public String f8523a;
    public String b;

    public InstantData(String str, String str2) {
        this.f8523a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f8523a);
        parcel.writeString(this.b);
    }
}
