package com.byazt.cjq;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.cjq.k;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface l extends IInterface {
    int ix(String str) throws RemoteException;

    void st(int i) throws RemoteException;

    void st(int i, k kVar) throws RemoteException;

    boolean st(String str) throws RemoteException;

    boolean st(String str, String str2) throws RemoteException;

    @com.byazt.od.st(st = {0, 1, 694, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static abstract class st extends Binder implements l {
        public st() {
            attachInterface(this, "com.bytedance.pangle.IPackageManager");
        }

        public static l st(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bytedance.pangle.IPackageManager");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof l)) ? new C0140st(iBinder) : (l) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                boolean st = st(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(st ? 1 : 0);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                int ix = ix(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(ix);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                boolean st2 = st(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(st2 ? 1 : 0);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
                st(parcel.readInt(), k.st.st(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 5) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.bytedance.pangle.IPackageManager");
                return true;
            }
            parcel.enforceInterface("com.bytedance.pangle.IPackageManager");
            st(parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        public static l st() {
            return C0140st.st;
        }

        @com.byazt.od.st(st = {0, 1, 694, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE})
        /* renamed from: com.byazt.cjq.l$st$st, reason: collision with other inner class name */
        public static class C0140st implements l {
            public static l st;
            public IBinder ix;

            public C0140st(IBinder iBinder) {
                this.ix = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.ix;
            }

            @Override // com.byazt.cjq.l
            public int ix(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    obtain.writeString(str);
                    if (!this.ix.transact(2, obtain, obtain2, 0) && st.st() != null) {
                        return st.st().ix(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.cjq.l
            public boolean st(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    obtain.writeString(str);
                    if (!this.ix.transact(1, obtain, obtain2, 0) && st.st() != null) {
                        return st.st().st(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.cjq.l
            public boolean st(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.ix.transact(3, obtain, obtain2, 0) && st.st() != null) {
                        return st.st().st(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.cjq.l
            public void st(int i, k kVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(kVar != null ? kVar.asBinder() : null);
                    if (!this.ix.transact(4, obtain, obtain2, 0) && st.st() != null) {
                        st.st().st(i, kVar);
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

            @Override // com.byazt.cjq.l
            public void st(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.pangle.IPackageManager");
                    obtain.writeInt(i);
                    if (!this.ix.transact(5, obtain, obtain2, 0) && st.st() != null) {
                        st.st().st(i);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
