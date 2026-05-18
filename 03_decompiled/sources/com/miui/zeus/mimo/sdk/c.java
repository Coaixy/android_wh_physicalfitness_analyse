package com.miui.zeus.mimo.sdk;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.systemAdSolution.landingPageV2.listener.IDeeplinkListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends a<IDeeplinkListener> {
    public String e;
    public String f;

    public c(Parcel parcel) {
        super(parcel);
        try {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            this.e = readString;
            this.f = readString2;
        } catch (Exception e) {
            Log.e(ijiami_1011.s.s.s.d(new byte[]{119, 81, 3, Ascii.DC2, 95, 8, 15, 14, 115, 83, 67, 15, 92, 90}, "34fb3a"), ijiami_1011.s.s.s.d(new byte[]{117, 86, 92, SignedBytes.MAX_POWER_OF_TWO, 10, 93, 15, 14, 115, 83, 67, 15, 94, 93, Ascii.EM, SignedBytes.MAX_POWER_OF_TWO, 7, 70, Ascii.DC2, 0, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 86, Ascii.DC4, 82, 86, 85, 16, 3, Ascii.DC4, 91, 69}, "1390f4"), e);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.a
    public int a() {
        return 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    @Override // com.miui.zeus.mimo.sdk.a
    public IDeeplinkListener a(IBinder iBinder) {
        return IDeeplinkListener.Stub.asInterface(iBinder);
    }
}
