package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class s6 implements h6 {
    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        q4 o4Var;
        int i = p4.f4500a;
        if (iBinder == null) {
            o4Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            o4Var = (queryLocalInterface == null || !(queryLocalInterface instanceof q4)) ? new o4(iBinder) : (q4) queryLocalInterface;
        }
        if (o4Var == null) {
            throw new e6("IDeviceIdService is null");
        }
        o4 o4Var2 = (o4) o4Var;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
            o4Var2.f4495a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
