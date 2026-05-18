package com.geetest.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface h5 extends IInterface {

    public static abstract class a extends Binder implements h5 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f4314a = 0;

        /* renamed from: com.geetest.core.h5$a$a, reason: collision with other inner class name */
        public static class C0381a implements h5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4315a;

            public C0381a(IBinder iBinder) {
                this.f4315a = iBinder;
            }

            @Override // com.geetest.core.h5
            public boolean a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    obtain.writeInt(z ? 1 : 0);
                    if (!this.f4315a.transact(2, obtain, obtain2, 0)) {
                        int i = a.f4314a;
                    }
                    obtain2.readException();
                    boolean z2 = obtain2.readInt() != 0;
                    obtain2.recycle();
                    obtain.recycle();
                    return z2;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4315a;
            }

            @Override // com.geetest.core.h5
            public String c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    if (!this.f4315a.transact(1, obtain, obtain2, 0)) {
                        int i = a.f4314a;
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
        }
    }

    boolean a(boolean z) throws RemoteException;

    String c() throws RemoteException;
}
