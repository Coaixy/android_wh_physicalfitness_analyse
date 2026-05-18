package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class m5 implements h6 {
    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        t4 r4Var;
        int i = s4.f4512a;
        if (iBinder == null) {
            r4Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
            r4Var = (queryLocalInterface == null || !(queryLocalInterface instanceof t4)) ? new r4(iBinder) : (t4) queryLocalInterface;
        }
        if (r4Var == null) {
            throw new e6("IDeviceidInterface is null");
        }
        r4 r4Var2 = (r4) r4Var;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
            r4Var2.f4507a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            if (!(obtain2.readInt() != 0)) {
                throw new e6("IDeviceidInterface#isSupport return false");
            }
            obtain = Parcel.obtain();
            obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                r4Var2.f4507a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
            }
        } finally {
        }
    }
}
