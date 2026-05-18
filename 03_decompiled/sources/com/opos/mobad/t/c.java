package com.opos.mobad.t;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {

        /* renamed from: com.opos.mobad.t.c$a$a, reason: collision with other inner class name */
        public static class C0976a implements c {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f8727a;

            public C0976a(IBinder iBinder) {
                this.f8727a = iBinder;
            }

            @Override // com.opos.mobad.t.c
            public void a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    this.f8727a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8727a;
            }

            @Override // com.opos.mobad.t.c
            public void b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    this.f8727a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.t.c
            public void c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    this.f8727a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.t.c
            public void a(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    obtain.writeLong(j);
                    this.f8727a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.t.c
            public void b(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    obtain.writeLong(j);
                    this.f8727a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.t.c
            public void c(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    obtain.writeLong(j);
                    this.f8727a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.t.c
            public void a(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebVideoShowCallback");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f8727a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public a() {
            attachInterface(this, "com.opos.mobad.web.WebVideoShowCallback");
        }

        public static c a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.mobad.web.WebVideoShowCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new C0976a(iBinder) : (c) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.opos.mobad.web.WebVideoShowCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    a();
                    break;
                case 2:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    b();
                    break;
                case 3:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    a(parcel.readLong());
                    break;
                case 4:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    b(parcel.readLong());
                    break;
                case 5:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    c();
                    break;
                case 6:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 7:
                    parcel.enforceInterface("com.opos.mobad.web.WebVideoShowCallback");
                    c(parcel.readLong());
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void a() throws RemoteException;

    void a(long j) throws RemoteException;

    void a(Bundle bundle) throws RemoteException;

    void b() throws RemoteException;

    void b(long j) throws RemoteException;

    void c() throws RemoteException;

    void c(long j) throws RemoteException;
}
