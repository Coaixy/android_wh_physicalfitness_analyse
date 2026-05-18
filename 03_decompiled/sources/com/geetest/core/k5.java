package com.geetest.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface k5 extends IInterface {

    public static abstract class a extends Binder implements k5 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f4333a = 0;

        /* renamed from: com.geetest.core.k5$a$a, reason: collision with other inner class name */
        public static class C0384a implements k5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4334a;

            public C0384a(IBinder iBinder) {
                this.f4334a = iBinder;
            }

            @Override // com.geetest.core.k5
            public String a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    if (!this.f4334a.transact(1, obtain, obtain2, 0)) {
                        int i = a.f4333a;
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
            public IBinder asBinder() {
                return this.f4334a;
            }
        }
    }

    String a() throws RemoteException;
}
