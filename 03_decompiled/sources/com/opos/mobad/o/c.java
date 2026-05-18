package com.opos.mobad.o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.opos.mobad.model.utils.AdHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {

        /* renamed from: com.opos.mobad.o.c$a$a, reason: collision with other inner class name */
        public static class C0954a implements c {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f8566a;

            public C0954a(IBinder iBinder) {
                this.f8566a = iBinder;
            }

            @Override // com.opos.mobad.o.c
            public void a(AdHelper.AdHelperData adHelperData) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.opos.mobad.show.OnFallbackChangeListener");
                    if (adHelperData != null) {
                        obtain.writeInt(1);
                        adHelperData.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f8566a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8566a;
            }
        }

        public static c a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.opos.mobad.show.OnFallbackChangeListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new C0954a(iBinder) : (c) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.opos.mobad.show.OnFallbackChangeListener");
                return true;
            }
            parcel.enforceInterface("com.opos.mobad.show.OnFallbackChangeListener");
            a(parcel.readInt() != 0 ? AdHelper.AdHelperData.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    void a(AdHelper.AdHelperData adHelperData) throws RemoteException;
}
