package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class n3 implements h6 {
    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        h5 f5Var;
        int i = g5.f4461a;
        if (iBinder == null) {
            f5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            f5Var = (queryLocalInterface == null || !(queryLocalInterface instanceof h5)) ? new f5(iBinder) : (h5) queryLocalInterface;
        }
        if (f5Var == null) {
            throw new e6("IdsSupplier is null");
        }
        f5 f5Var2 = (f5) f5Var;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.android.creator.IdsSupplier");
            f5Var2.f4456a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
