package com.opos.mobad.t;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* renamed from: com.opos.mobad.t.b$a$a, reason: collision with other inner class name */
        public static class C0975a implements b {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f8726a;

            public C0975a(IBinder iBinder) {
                this.f8726a = iBinder;
            }

            @Override // com.opos.mobad.t.b
            public void a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebShowController");
                    this.f8726a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8726a;
            }
        }

        public a() {
            attachInterface(this, "com.opos.mobad.web.WebShowController");
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.mobad.web.WebShowController");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C0975a(iBinder) : (b) queryLocalInterface;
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
                parcel2.writeString("com.opos.mobad.web.WebShowController");
                return true;
            }
            parcel.enforceInterface("com.opos.mobad.web.WebShowController");
            a();
            parcel2.writeNoException();
            return true;
        }
    }

    void a() throws RemoteException;
}
