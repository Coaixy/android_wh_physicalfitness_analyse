package com.opos.mobad.o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.opos.mobad.o.b;
import com.opos.mobad.o.c;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface a extends IInterface {

    /* renamed from: com.opos.mobad.o.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0951a extends Binder implements a {

        /* renamed from: com.opos.mobad.o.a$a$a, reason: collision with other inner class name */
        public static class C0952a implements a {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f8564a;

            public C0952a(IBinder iBinder) {
                this.f8564a = iBinder;
            }

            @Override // com.opos.mobad.o.a
            public void a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    this.f8564a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8564a;
            }

            @Override // com.opos.mobad.o.a
            public void b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    this.f8564a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void c() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    this.f8564a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void d() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    this.f8564a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void e() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    this.f8564a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void f() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    this.f8564a.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.f8564a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeLong(j);
                    this.f8564a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(long j, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeLong(j);
                    obtain.writeInt(z ? 1 : 0);
                    this.f8564a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(c cVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeStrongBinder(cVar != null ? cVar.asBinder() : null);
                    this.f8564a.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeString(str);
                    this.f8564a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(String str, b bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    this.f8564a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.opos.mobad.o.a
            public void a(Map map) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.AdShowCallback");
                    obtain.writeMap(map);
                    this.f8564a.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC0951a() {
            attachInterface(this, "com.opos.mobad.show.AdShowCallback");
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.mobad.show.AdShowCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0952a(iBinder) : (a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.opos.mobad.show.AdShowCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a();
                    break;
                case 2:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    b();
                    break;
                case 3:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(parcel.readString(), b.a.a(parcel.readStrongBinder()));
                    break;
                case 4:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(parcel.readLong());
                    break;
                case 5:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    c();
                    break;
                case 6:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(parcel.readInt(), parcel.readString());
                    break;
                case 7:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    d();
                    break;
                case 8:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    e();
                    break;
                case 9:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(parcel.readString());
                    break;
                case 10:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(parcel.readLong(), parcel.readInt() != 0);
                    break;
                case 11:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(parcel.readHashMap(getClass().getClassLoader()));
                    break;
                case 12:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    a(c.a.a(parcel.readStrongBinder()));
                    break;
                case 13:
                    parcel.enforceInterface("com.opos.mobad.show.AdShowCallback");
                    f();
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void a() throws RemoteException;

    void a(int i, String str) throws RemoteException;

    void a(long j) throws RemoteException;

    void a(long j, boolean z) throws RemoteException;

    void a(c cVar) throws RemoteException;

    void a(String str) throws RemoteException;

    void a(String str, b bVar) throws RemoteException;

    void a(Map map) throws RemoteException;

    void b() throws RemoteException;

    void c() throws RemoteException;

    void d() throws RemoteException;

    void e() throws RemoteException;

    void f() throws RemoteException;
}
