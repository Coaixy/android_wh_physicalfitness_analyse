package com.byazt.yon;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.bgw.ab;
import com.byazt.bgw.c;
import com.byazt.bgw.dm;
import com.byazt.bgw.e;
import com.byazt.bgw.eb;
import com.byazt.bgw.jf;
import com.byazt.bgw.lg;
import com.byazt.bgw.m;
import com.byazt.bgw.mi;
import com.byazt.bgw.re;
import com.byazt.bgw.sl;
import com.byazt.bgw.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface st extends IInterface {
    y dm() throws RemoteException;

    dm eb() throws RemoteException;

    com.byazt.bgw.eb ix() throws RemoteException;

    lg ix(int i) throws RemoteException;

    ab k() throws RemoteException;

    c l() throws RemoteException;

    sl l(int i) throws RemoteException;

    e lg() throws RemoteException;

    m m() throws RemoteException;

    jf mi() throws RemoteException;

    re re() throws RemoteException;

    int sl() throws RemoteException;

    int st(int i) throws RemoteException;

    lg st(int i, int i2) throws RemoteException;

    DownloadInfo st() throws RemoteException;

    mi v() throws RemoteException;

    @com.byazt.od.st(st = {0, 1, 144, 230})
    /* renamed from: com.byazt.yon.st$st, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0320st extends Binder implements st {
        public AbstractBinderC0320st() {
            attachInterface(this, "com.ss.android.socialbase.downloader.model.DownloadAidlTask");
        }

        public static st st(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof st)) ? new C0321st(iBinder) : (st) queryLocalInterface;
        }

        public static st t() {
            return C0321st.st;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    DownloadInfo st = st();
                    parcel2.writeNoException();
                    if (st != null) {
                        parcel2.writeInt(1);
                        st.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    com.byazt.bgw.eb ix = ix();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(ix != null ? ix.asBinder() : null);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int st2 = st(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(st2);
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    lg st3 = st(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(st3 != null ? st3.asBinder() : null);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    lg ix2 = ix(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(ix2 != null ? ix2.asBinder() : null);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    c l = l();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(l != null ? l.asBinder() : null);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    ab k = k();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(k != null ? k.asBinder() : null);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    dm eb = eb();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(eb != null ? eb.asBinder() : null);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    re re = re();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(re != null ? re.asBinder() : null);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    jf mi = mi();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(mi != null ? mi.asBinder() : null);
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    y dm = dm();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(dm != null ? dm.asBinder() : null);
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    e lg = lg();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(lg != null ? lg.asBinder() : null);
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    m m = m();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(m != null ? m.asBinder() : null);
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    mi v = v();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(v != null ? v.asBinder() : null);
                    return true;
                case 15:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int sl = sl();
                    parcel2.writeNoException();
                    parcel2.writeInt(sl);
                    return true;
                case 16:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    sl l2 = l(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(l2 != null ? l2.asBinder() : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @com.byazt.od.st(st = {0, 1, 144, 1270})
        /* renamed from: com.byazt.yon.st$st$st, reason: collision with other inner class name */
        public static class C0321st implements st {
            public static st st;
            public IBinder ix;

            public C0321st(IBinder iBinder) {
                this.ix = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.ix;
            }

            @Override // com.byazt.yon.st
            public y dm() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(11, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().dm();
                    }
                    obtain2.readException();
                    return y.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public dm eb() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(8, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().eb();
                    }
                    obtain2.readException();
                    return dm.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.eb ix() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(2, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().ix();
                    }
                    obtain2.readException();
                    return eb.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public ab k() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(7, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().k();
                    }
                    obtain2.readException();
                    return ab.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public c l() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(6, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().l();
                    }
                    obtain2.readException();
                    return c.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public e lg() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(12, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().lg();
                    }
                    obtain2.readException();
                    return e.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public m m() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(13, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().m();
                    }
                    obtain2.readException();
                    return m.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public jf mi() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(10, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().mi();
                    }
                    obtain2.readException();
                    return jf.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public re re() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(9, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().re();
                    }
                    obtain2.readException();
                    return re.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public int sl() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(15, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().sl();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public DownloadInfo st() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(1, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().st();
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public mi v() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.ix.transact(14, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().v();
                    }
                    obtain2.readException();
                    return mi.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public lg ix(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    obtain.writeInt(i);
                    if (!this.ix.transact(5, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().ix(i);
                    }
                    obtain2.readException();
                    return lg.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public sl l(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    obtain.writeInt(i);
                    if (!this.ix.transact(16, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().l(i);
                    }
                    obtain2.readException();
                    return sl.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public int st(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    obtain.writeInt(i);
                    if (!this.ix.transact(3, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().st(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.byazt.yon.st
            public lg st(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.ix.transact(4, obtain, obtain2, 0) && AbstractBinderC0320st.t() != null) {
                        return AbstractBinderC0320st.t().st(i, i2);
                    }
                    obtain2.readException();
                    return lg.st.st(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
