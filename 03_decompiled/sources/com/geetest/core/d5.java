package com.geetest.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface d5 extends IInterface {

    public static abstract class a extends Binder implements d5 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f4287a = 0;

        /* renamed from: com.geetest.core.d5$a$a, reason: collision with other inner class name */
        public static class C0377a implements d5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4288a;

            public C0377a(IBinder iBinder) {
                this.f4288a = iBinder;
            }

            @Override // com.geetest.core.d5
            public String a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f4288a.transact(3, obtain, obtain2, 0)) {
                        int i = a.f4287a;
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
                return this.f4288a;
            }
        }
    }

    String a() throws RemoteException;
}
