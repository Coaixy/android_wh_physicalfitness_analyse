package com.geetest.gtc4;

import android.os.IBinder;
import android.os.Parcel;
import com.geetest.gtc4.soter.com.tencent.soter.soterserver.SoterDeviceResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a5 implements c5 {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f4428a;

    public a5(IBinder iBinder) {
        this.f4428a = iBinder;
    }

    public final SoterDeviceResult a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
            this.f4428a.transact(11, obtain, obtain2, 0);
            obtain2.readException();
            SoterDeviceResult createFromParcel = obtain2.readInt() != 0 ? SoterDeviceResult.CREATOR.createFromParcel(obtain2) : null;
            obtain2.recycle();
            obtain.recycle();
            return createFromParcel;
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4428a;
    }
}
