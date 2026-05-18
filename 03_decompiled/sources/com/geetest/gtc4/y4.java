package com.geetest.gtc4;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class y4 implements z4 {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f4547a;

    public y4(IBinder iBinder) {
        this.f4547a = iBinder;
    }

    @Override // com.geetest.gtc4.z4
    public final String a(String str, String str2) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
            obtain.writeString(str);
            obtain.writeString(str2);
            obtain.writeString("OUID");
            if (!this.f4547a.transact(1, obtain, obtain2, 0)) {
                int i = e5.f4449a;
            }
            obtain2.readException();
            String readString = obtain2.readString();
            obtain2.recycle();
            obtain.recycle();
            return readString;
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4547a;
    }
}
