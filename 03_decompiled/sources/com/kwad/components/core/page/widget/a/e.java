package com.kwad.components.core.page.widget.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.kwad.components.core.page.widget.a.e.1
        private static e b(Parcel parcel) {
            return new e(parcel);
        }

        private static e[] bA(int i) {
            return new e[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ e createFromParcel(Parcel parcel) {
            return b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ e[] newArray(int i) {
            return bA(i);
        }
    };
    public boolean agS;
    public float agT;
    public float agU;
    public float agV;
    public int agW;
    public boolean agX;
    public boolean agY;
    public boolean agZ;
    public int aha;
    public boolean ahb = true;
    public c ahc;
    public Map<String, String> ahd;

    public e() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float vm() {
        float f = this.agU;
        if (f > 0.0f) {
            return f;
        }
        return -1.0f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.agS ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.agT);
        parcel.writeFloat(this.agU);
        parcel.writeFloat(this.agV);
        parcel.writeInt(this.agW);
        parcel.writeByte(this.agX ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.agY ? (byte) 1 : (byte) 0);
    }

    public e(Parcel parcel) {
        this.agS = parcel.readByte() != 0;
        this.agT = parcel.readFloat();
        this.agU = parcel.readFloat();
        this.agV = parcel.readFloat();
        this.agW = parcel.readInt();
        this.agX = parcel.readByte() != 0;
        this.agY = parcel.readByte() != 0;
    }
}
