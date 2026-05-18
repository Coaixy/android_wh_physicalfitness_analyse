package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.asus.msa.SupplementaryDID.IDidAidlInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class r0 implements h6 {
    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        w4 u4Var;
        int i = v4.f4532a;
        if (iBinder == null) {
            u4Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IDidAidlInterface.Stub.DESCRIPTOR);
            u4Var = (queryLocalInterface == null || !(queryLocalInterface instanceof w4)) ? new u4(iBinder) : (w4) queryLocalInterface;
        }
        if (u4Var == null) {
            throw new e6("IDidAidlInterface is null");
        }
        u4 u4Var2 = (u4) u4Var;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(IDidAidlInterface.Stub.DESCRIPTOR);
            u4Var2.f4526a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            if (!(obtain2.readInt() != 0)) {
                throw new e6("IDidAidlInterface#isSupport return false");
            }
            obtain = Parcel.obtain();
            obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(IDidAidlInterface.Stub.DESCRIPTOR);
                u4Var2.f4526a.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
            }
        } finally {
        }
    }
}
