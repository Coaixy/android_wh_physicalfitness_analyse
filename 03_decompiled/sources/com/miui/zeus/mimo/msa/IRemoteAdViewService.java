package com.miui.zeus.mimo.msa;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.msa.IBinderViewCallBack;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IRemoteAdViewService extends IInterface {

    public static class Default implements IRemoteAdViewService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.zeus.mimo.msa.IRemoteAdViewService
        public void showAdView(IBinderViewCallBack iBinderViewCallBack) {
        }
    }

    public static abstract class Stub extends Binder implements IRemoteAdViewService {
        private static final String DESCRIPTOR = s.d(new byte[]{87, 89, 94, Ascii.US, 8, 90, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 71, Ascii.CAN, 94, 88, 8, 92, 79, 8, 65, 81, Ascii.EM, 47, 102, 83, 94, 94, 17, 86, 32, 1, 100, 89, 82, 17, 103, 83, 65, 71, 12, 80, 4}, "4631e3");
        public static final int TRANSACTION_showAdView = 1;

        public static class Proxy implements IRemoteAdViewService {
            public static IRemoteAdViewService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{91, 9, 8, 76, 85, 80, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 75, 72, 8, 11, 85, 86, 79, 8, 65, 81, Ascii.EM, 47, 106, 3, 8, 13, 76, 92, 32, 1, 100, 89, 82, 17, 107, 3, Ascii.ETB, Ascii.DC4, 81, 90, 4}, "8feb89");
            }

            @Override // com.miui.zeus.mimo.msa.IRemoteAdViewService
            public void showAdView(IBinderViewCallBack iBinderViewCallBack) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{91, 89, 15, 79, 11, 80, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 75, Ascii.CAN, 15, 8, 11, 86, 79, 8, 65, 81, Ascii.EM, 47, 106, 83, 15, 14, Ascii.DC2, 92, 32, 1, 100, 89, 82, 17, 107, 83, 16, Ascii.ETB, 15, 90, 4}, "86baf9"));
                    obtain.writeStrongBinder(iBinderViewCallBack != null ? iBinderViewCallBack.asBinder() : null);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().showAdView(iBinderViewCallBack);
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

        public Stub() {
            attachInterface(this, s.d(new byte[]{81, 91, 90, Ascii.ETB, 84, 81, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 65, 26, 90, 80, 84, 87, 79, 8, 65, 81, Ascii.EM, 47, 96, 81, 90, 86, 77, 93, 32, 1, 100, 89, 82, 17, 97, 81, 69, 79, 80, 91, 4}, "247998"));
        }

        public static IRemoteAdViewService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IRemoteAdViewService)) ? new Proxy(iBinder) : (IRemoteAdViewService) queryLocalInterface;
        }

        public static IRemoteAdViewService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IRemoteAdViewService iRemoteAdViewService) {
            if (Proxy.sDefaultImpl != null || iRemoteAdViewService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iRemoteAdViewService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(str);
                return true;
            }
            parcel.enforceInterface(str);
            showAdView(IBinderViewCallBack.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void showAdView(IBinderViewCallBack iBinderViewCallBack);
}
