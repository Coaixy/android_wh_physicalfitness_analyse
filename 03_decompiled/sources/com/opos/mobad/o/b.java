package com.opos.mobad.o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* renamed from: com.opos.mobad.o.b$a$a, reason: collision with other inner class name */
        public static class C0953a implements b {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f8565a;

            public C0953a(IBinder iBinder) {
                this.f8565a = iBinder;
            }

            @Override // com.opos.mobad.o.b
            public void a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowHandler");
                    this.f8565a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8565a;
            }
        }

        public a() {
            attachInterface(this, "com.opos.mobad.show.AdShowHandler");
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.mobad.show.AdShowHandler");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C0953a(iBinder) : (b) queryLocalInterface;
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
                parcel2.writeString("com.opos.mobad.show.AdShowHandler");
                return true;
            }
            parcel.enforceInterface("com.opos.mobad.show.AdShowHandler");
            a();
            parcel2.writeNoException();
            return true;
        }
    }

    void a() throws RemoteException;
}
