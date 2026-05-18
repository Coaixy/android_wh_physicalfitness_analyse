package com.opos.process.bridge;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface a extends IInterface {

    /* renamed from: com.opos.process.bridge.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC1016a extends Binder implements a {

        /* renamed from: com.opos.process.bridge.a$a$a, reason: collision with other inner class name */
        public static class C1017a implements a {

            /* renamed from: a, reason: collision with root package name */
            public static a f9745a;
            private IBinder b;

            public C1017a(IBinder iBinder) {
                this.b = iBinder;
            }

            @Override // com.opos.process.bridge.a
            public Bundle a(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.process.bridge.IBridgeInterface");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.b.transact(1, obtain, obtain2, 0) && AbstractBinderC1016a.a() != null) {
                        Bundle a2 = AbstractBinderC1016a.a().a(bundle);
                        obtain2.recycle();
                        obtain.recycle();
                        return a2;
                    }
                    obtain2.readException();
                    Bundle bundle2 = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle2;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.b;
            }
        }

        public AbstractBinderC1016a() {
            attachInterface(this, "com.opos.process.bridge.IBridgeInterface");
        }

        public static a a() {
            return C1017a.f9745a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.opos.process.bridge.IBridgeInterface");
                return true;
            }
            parcel.enforceInterface("com.opos.process.bridge.IBridgeInterface");
            Bundle a2 = a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            if (a2 != null) {
                parcel2.writeInt(1);
                a2.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.process.bridge.IBridgeInterface");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C1017a(iBinder) : (a) queryLocalInterface;
        }
    }

    Bundle a(Bundle bundle) throws RemoteException;
}
