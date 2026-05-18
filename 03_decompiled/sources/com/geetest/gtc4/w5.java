package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class w5 implements h6 {
    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        v5 t5Var;
        int i = u5.f4527a;
        if (iBinder == null) {
            t5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            t5Var = (queryLocalInterface == null || !(queryLocalInterface instanceof v5)) ? new t5(iBinder) : (v5) queryLocalInterface;
        }
        if (t5Var == null) {
            throw new e6("MsaIdInterface is null");
        }
        t5 t5Var2 = (t5) t5Var;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            t5Var2.f4522a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            if (!(obtain2.readInt() != 0)) {
                throw new e6("MsaIdInterface#isSupported return false");
            }
            obtain = Parcel.obtain();
            obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                t5Var2.f4522a.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
            }
        } finally {
        }
    }
}
