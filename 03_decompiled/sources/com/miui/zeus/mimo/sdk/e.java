package com.miui.zeus.mimo.sdk;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.systemAdSolution.landingPageV2.listener.IH5Listener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e extends a<IH5Listener> {
    public String e;

    public e(Parcel parcel) {
        super(parcel);
        try {
            this.e = parcel.readString();
        } catch (Exception e) {
            Log.e(ijiami_1011.s.s.s.d(new byte[]{112, 7, 120, 1, 70, 91, 14, 11}, "829b22"), ijiami_1011.s.s.s.d(new byte[]{121, 84, 120, 7, 68, 12, 14, 11, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 86, Ascii.DC4, 66, 4, Ascii.EM, Ascii.DC4, 81, Ascii.ETB, 2, 0, 94, 16, 82, 70, 11, 65}, "1a9d0e"), e);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.a
    public int a() {
        return 2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.e);
    }

    @Override // com.miui.zeus.mimo.sdk.a
    public IH5Listener a(IBinder iBinder) {
        return IH5Listener.Stub.asInterface(iBinder);
    }
}
