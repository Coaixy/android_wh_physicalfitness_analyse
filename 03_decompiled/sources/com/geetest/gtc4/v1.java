package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class v1 implements h6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f4529a;

    public v1(w1 w1Var) {
        this.f4529a = w1Var;
    }

    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        n4 l4Var;
        int i = m4.f4485a;
        if (iBinder == null) {
            l4Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            l4Var = (queryLocalInterface == null || !(queryLocalInterface instanceof n4)) ? new l4(iBinder) : (n4) queryLocalInterface;
        }
        if (l4Var == null) {
            throw new e6("IDeviceIdManager is null");
        }
        String packageName = this.f4529a.f4535a.getPackageName();
        l4 l4Var2 = (l4) l4Var;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            obtain.writeString(packageName);
            l4Var2.f4482a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
