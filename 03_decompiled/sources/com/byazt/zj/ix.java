package com.byazt.zj;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.zj.st;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ix extends IInterface {
    void ix(com.byazt.zj.st stVar) throws RemoteException;

    void st(int i, long j, boolean z, float f, double d, String str) throws RemoteException;

    void st(com.byazt.zj.st stVar) throws RemoteException;

    @com.byazt.od.st(st = {0, 1, 1621, 29})
    public static abstract class st extends Binder implements ix {
        public static ix st(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.hihonor.cloudservice.oaid.IOAIDService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ix)) ? new C0331st(iBinder) : (ix) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                st(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                st(st.AbstractBinderC0332st.st(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.hihonor.cloudservice.oaid.IOAIDService");
                return true;
            }
            parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDService");
            ix(st.AbstractBinderC0332st.st(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        public static ix st() {
            return C0331st.st;
        }

        @com.byazt.od.st(st = {0, 1, 1621, 1622})
        /* renamed from: com.byazt.zj.ix$st$st, reason: collision with other inner class name */
        public static class C0331st implements ix {
            public static ix st;
            public IBinder ix;

            public C0331st(IBinder iBinder) {
                this.ix = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.ix;
            }

            @Override // com.byazt.zj.ix
            public void ix(com.byazt.zj.st stVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    obtain.writeStrongBinder(stVar != null ? stVar.asBinder() : null);
                    if (this.ix.transact(3, obtain, obtain2, 0) || st.st() == null) {
                        obtain2.readException();
                    } else {
                        st.st().ix(stVar);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.zj.ix
            public void st(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeFloat(f);
                    obtain.writeDouble(d);
                    obtain.writeString(str);
                    try {
                        if (this.ix.transact(1, obtain, obtain2, 0) || st.st() == null) {
                            obtain2.readException();
                        } else {
                            st.st().st(i, j, z, f, d, str);
                        }
                        obtain2.recycle();
                        obtain.recycle();
                    } catch (Throwable th) {
                        th = th;
                        obtain2.recycle();
                        obtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.byazt.zj.ix
            public void st(com.byazt.zj.st stVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    obtain.writeStrongBinder(stVar != null ? stVar.asBinder() : null);
                    if (!this.ix.transact(2, obtain, obtain2, 0) && st.st() != null) {
                        st.st().st(stVar);
                    } else {
                        obtain2.readException();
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
    }
}
