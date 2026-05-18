package com.byazt.cjq;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface dm extends IInterface {
    int st() throws RemoteException;

    void st(ComponentName componentName, IBinder iBinder) throws RemoteException;

    @com.byazt.od.st(st = {0, 1, 694, 109})
    public static abstract class st extends Binder implements dm {
        public st() {
            attachInterface(this, "com.bytedance.pangle.ServiceConnection");
        }

        public static dm ix() {
            return C0137st.st;
        }

        public static dm st(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bytedance.pangle.ServiceConnection");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof dm)) ? new C0137st(iBinder) : (dm) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.pangle.ServiceConnection");
                st(parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null, parcel.readStrongBinder());
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.bytedance.pangle.ServiceConnection");
                return true;
            }
            parcel.enforceInterface("com.bytedance.pangle.ServiceConnection");
            int st = st();
            parcel2.writeNoException();
            parcel2.writeInt(st);
            return true;
        }

        @com.byazt.od.st(st = {0, 1, 694, 1254})
        /* renamed from: com.byazt.cjq.dm$st$st, reason: collision with other inner class name */
        public static class C0137st implements dm {
            public static dm st;
            public IBinder ix;

            public C0137st(IBinder iBinder) {
                this.ix = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.ix;
            }

            @Override // com.byazt.cjq.dm
            public void st(ComponentName componentName, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.ServiceConnection");
                    if (componentName != null) {
                        obtain.writeInt(1);
                        componentName.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.ix.transact(1, obtain, obtain2, 0) || st.ix() == null) {
                        obtain2.readException();
                    } else {
                        st.ix().st(componentName, iBinder);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.cjq.dm
            public int st() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.ServiceConnection");
                    if (!this.ix.transact(2, obtain, obtain2, 0) && st.ix() != null) {
                        return st.ix().st();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
