package com.opos.mobad.t;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.opos.mobad.t.b;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface a extends IInterface {

    /* renamed from: com.opos.mobad.t.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0973a extends Binder implements a {

        /* renamed from: com.opos.mobad.t.a$a$a, reason: collision with other inner class name */
        public static class C0974a implements a {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f8725a;

            public C0974a(IBinder iBinder) {
                this.f8725a = iBinder;
            }

            @Override // com.opos.mobad.t.a
            public void a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebShowCallback");
                    this.f8725a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8725a;
            }

            @Override // com.opos.mobad.t.a
            public void a(b bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebShowCallback");
                    obtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    this.f8725a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.opos.mobad.t.a
            public void a(Map map) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.web.WebShowCallback");
                    obtain.writeMap(map);
                    this.f8725a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public AbstractBinderC0973a() {
            attachInterface(this, "com.opos.mobad.web.WebShowCallback");
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.mobad.web.WebShowCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0974a(iBinder) : (a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.opos.mobad.web.WebShowCallback");
                a(b.a.a(parcel.readStrongBinder()));
            } else if (i == 2) {
                parcel.enforceInterface("com.opos.mobad.web.WebShowCallback");
                a();
            } else {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.opos.mobad.web.WebShowCallback");
                    return true;
                }
                parcel.enforceInterface("com.opos.mobad.web.WebShowCallback");
                a(parcel.readHashMap(getClass().getClassLoader()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void a() throws RemoteException;

    void a(b bVar) throws RemoteException;

    void a(Map map) throws RemoteException;
}
