package com.hihonor.updater.installsdk.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.hihonor.updater.installsdk.a.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface a extends IInterface {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5225a = "com.hihonor.updater.iface.IControl";

    /* renamed from: com.hihonor.updater.installsdk.a.a$a, reason: collision with other inner class name */
    public static class C0502a implements a {
        @Override // com.hihonor.updater.installsdk.a.a
        public String a(String str, int i, String str2) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.hihonor.updater.installsdk.a.a
        public void a(String str, int i, String str2, com.hihonor.updater.installsdk.a.b bVar) throws RemoteException {
        }

        @Override // com.hihonor.updater.installsdk.a.a
        public void a(String str, a aVar) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements a {
        static final int c = 1;
        static final int d = 2;
        static final int e = 3;

        /* renamed from: com.hihonor.updater.installsdk.a.a$b$a, reason: collision with other inner class name */
        public static class C0503a implements a {
            public static a d;
            private IBinder c;

            public C0503a(IBinder iBinder) {
                this.c = iBinder;
            }

            public String a() {
                return a.f5225a;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.c;
            }

            @Override // com.hihonor.updater.installsdk.a.a
            public String a(String str, int i, String str2) throws RemoteException {
                String readString;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f5225a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    if (this.c.transact(2, obtain, obtain2, 0) || b.a() == null) {
                        obtain2.readException();
                        readString = obtain2.readString();
                    } else {
                        readString = b.a().a(str, i, str2);
                    }
                    return readString;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.hihonor.updater.installsdk.a.a
            public void a(String str, int i, String str2, com.hihonor.updater.installsdk.a.b bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f5225a);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (this.c.transact(3, obtain, obtain2, 0) || b.a() == null) {
                        obtain2.readException();
                    } else {
                        b.a().a(str, i, str2, bVar);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.hihonor.updater.installsdk.a.a
            public void a(String str, a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f5225a);
                    obtain.writeString(str);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (this.c.transact(1, obtain, obtain2, 0) || b.a() == null) {
                        obtain2.readException();
                    } else {
                        b.a().a(str, aVar);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public b() {
            attachInterface(this, a.f5225a);
        }

        public static a a() {
            return C0503a.d;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(a.f5225a);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(a.f5225a);
                a(parcel.readString(), a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(a.f5225a);
                String a2 = a(parcel.readString(), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(a2);
                return true;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(a.f5225a);
            a(parcel.readString(), parcel.readInt(), parcel.readString(), b.AbstractBinderC0504b.a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a.f5225a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0503a(iBinder) : (a) queryLocalInterface;
        }

        public static boolean a(a aVar) {
            if (C0503a.d != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (aVar == null) {
                return false;
            }
            C0503a.d = aVar;
            return true;
        }
    }

    String a(String str, int i, String str2) throws RemoteException;

    void a(String str, int i, String str2, com.hihonor.updater.installsdk.a.b bVar) throws RemoteException;

    void a(String str, a aVar) throws RemoteException;
}
