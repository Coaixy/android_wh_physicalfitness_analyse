package com.opos.mobad.model.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.opos.mobad.b.a.ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdxAdExtInfoData implements Parcelable {
    public static final Parcelable.Creator<AdxAdExtInfoData> CREATOR = new Parcelable.Creator<AdxAdExtInfoData>() { // from class: com.opos.mobad.model.data.AdxAdExtInfoData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdxAdExtInfoData createFromParcel(Parcel parcel) {
            return new AdxAdExtInfoData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdxAdExtInfoData[] newArray(int i) {
            return new AdxAdExtInfoData[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public Integer f8516a;
    public List<String> b;

    public AdxAdExtInfoData() {
        this.f8516a = 0;
        this.b = new ArrayList();
    }

    public static List<AdxAdExtInfoData> a(List<ab.a> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<ab.a> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new AdxAdExtInfoData(it.next()));
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.f8516a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.f8516a.intValue());
        }
        parcel.writeStringList(this.b);
    }

    public AdxAdExtInfoData(Parcel parcel) {
        this.f8516a = parcel.readByte() == 0 ? null : Integer.valueOf(parcel.readInt());
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        this.b = createStringArrayList;
        if (createStringArrayList == null) {
            this.b = new ArrayList();
        }
    }

    public AdxAdExtInfoData(ab.a aVar) {
        this.f8516a = aVar.e;
        this.b = aVar.f;
    }
}
