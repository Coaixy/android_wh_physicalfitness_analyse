package com.opos.mobad.provider.openId;

import android.os.Parcel;
import android.os.Parcelable;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class IdModelIdentify implements IBridgeTargetIdentify {
    public static final Parcelable.Creator<IdModelIdentify> CREATOR = new Parcelable.Creator<IdModelIdentify>() { // from class: com.opos.mobad.provider.openId.IdModelIdentify.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IdModelIdentify createFromParcel(Parcel parcel) {
            return new IdModelIdentify(parcel.readInt() == 1, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IdModelIdentify[] newArray(int i) {
            return new IdModelIdentify[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8596a;
    public final String b;

    public IdModelIdentify(boolean z, String str) {
        this.f8596a = z;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f8596a ? 1 : 0);
        parcel.writeString(this.b);
    }
}
