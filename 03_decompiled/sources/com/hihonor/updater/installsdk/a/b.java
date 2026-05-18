package com.hihonor.updater.installsdk.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface b extends IInterface {
    public static final String b = "com.hihonor.updater.iface.IResponse";

    public static class a implements b {
        @Override // com.hihonor.updater.installsdk.a.b
        public void a(int i, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* renamed from: com.hihonor.updater.installsdk.a.b$b, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0504b extends Binder implements b {
        static final int c = 1;

        /* renamed from: com.hihonor.updater.installsdk.a.b$b$a */
        public static class a implements b {
            public static b d;
            private IBinder c;

            public a(IBinder iBinder) {
                this.c = iBinder;
            }

            public String a() {
                return b.b;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.c;
            }

            @Override // com.hihonor.updater.installsdk.a.b
            public void a(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.b);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (this.c.transact(1, obtain, obtain2, 0) || AbstractBinderC0504b.a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC0504b.a().a(i, str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC0504b() {
            attachInterface(this, b.b);
        }

        public static b a() {
            return a.d;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(b.b);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(b.b);
            a(parcel.readInt(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.b);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new a(iBinder) : (b) queryLocalInterface;
        }

        public static boolean a(b bVar) {
            if (a.d != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (bVar == null) {
                return false;
            }
            a.d = bVar;
            return true;
        }
    }

    void a(int i, String str) throws RemoteException;
}
