package com.miui.systemAdSolution.landingPageV2.listener;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IActionTaskResultListener extends IInterface {

    public static class Default implements IActionTaskResultListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener
        public void onActionTaskCreate(String str) {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener
        public void onResultFail() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener
        public void onResultSuccess() {
        }
    }

    public static abstract class Stub extends Binder implements IActionTaskResultListener {
        private static final String DESCRIPTOR = s.d(new byte[]{81, 9, 94, Ascii.GS, 89, 95, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 70, 3, 94, 114, 80, 101, 14, 9, 71, 68, 94, 9, 92, 72, 95, 82, 90, 82, 8, 11, 85, 96, 86, 1, 87, 48, 1, Ascii.GS, 88, 95, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.FS, 47, 114, 80, SignedBytes.MAX_POWER_OF_TWO, 95, 14, 11, 102, 81, 68, 13, 96, 3, SignedBytes.MAX_POWER_OF_TWO, 70, 88, 66, 45, 12, 65, 68, 82, 8, 87, Ascii.DC4}, "2f3346");
        public static final int TRANSACTION_onActionTaskCreate = 1;
        public static final int TRANSACTION_onResultFail = 3;
        public static final int TRANSACTION_onResultSuccess = 2;

        public static class Proxy implements IActionTaskResultListener {
            public static IActionTaskResultListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{84, 12, 14, Ascii.FS, 89, 11, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 67, 6, 14, 115, 80, 49, 14, 9, 71, 68, 94, 9, 89, 77, 15, 83, 90, 6, 8, 11, 85, 96, 86, 1, 82, 53, 81, Ascii.FS, 88, 11, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.EM, 42, 34, 81, SignedBytes.MAX_POWER_OF_TWO, 11, 14, 11, 102, 81, 68, 13, 101, 6, 16, 71, 88, Ascii.SYN, 45, 12, 65, 68, 82, 8, 82, 17}, "7cc24b");
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener
            public void onActionTaskCreate(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{84, 14, 14, Ascii.US, 95, 92, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 67, 4, 14, 112, 86, 102, 14, 9, 71, 68, 94, 9, 89, 79, 15, 80, 92, 81, 8, 11, 85, 96, 86, 1, 82, 55, 81, Ascii.US, 94, 92, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.EM, 40, 34, 82, 70, 92, 14, 11, 102, 81, 68, 13, 101, 4, 16, 68, 94, 65, 45, 12, 65, 68, 82, 8, 82, 19}, "7ac125"));
                    obtain.writeString(str);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onActionTaskCreate(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener
            public void onResultFail() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{2, 10, 12, Ascii.FS, 8, 15, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.NAK, 0, 12, 115, 1, 53, 14, 9, 71, 68, 94, 9, 15, 75, 13, 83, 11, 2, 8, 11, 85, 96, 86, 1, 4, 51, 83, Ascii.FS, 9, 15, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 79, 44, 32, 81, 17, 15, 14, 11, 102, 81, 68, 13, 51, 0, Ascii.DC2, 71, 9, Ascii.DC2, 45, 12, 65, 68, 82, 8, 4, Ascii.ETB}, "aea2ef"));
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onResultFail();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener
            public void onResultSuccess() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{0, 88, 11, Ascii.EM, 89, 11, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 82, 11, 118, 80, 49, 14, 9, 71, 68, 94, 9, 13, Ascii.EM, 10, 86, 90, 6, 8, 11, 85, 96, 86, 1, 6, 97, 84, Ascii.EM, 88, 11, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 77, 126, 39, 84, SignedBytes.MAX_POWER_OF_TWO, 11, 14, 11, 102, 81, 68, 13, 49, 82, Ascii.NAK, 66, 88, Ascii.SYN, 45, 12, 65, 68, 82, 8, 6, 69}, "c7f74b"));
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onResultSuccess();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{91, 88, 90, Ascii.US, 89, 95, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 76, 82, 90, 112, 80, 101, 14, 9, 71, 68, 94, 9, 86, Ascii.EM, 91, 80, 90, 82, 8, 11, 85, 96, 86, 1, 93, 97, 5, Ascii.US, 88, 95, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.SYN, 126, 118, 82, SignedBytes.MAX_POWER_OF_TWO, 95, 14, 11, 102, 81, 68, 13, 106, 82, 68, 68, 88, 66, 45, 12, 65, 68, 82, 8, 93, 69}, "877146"));
        }

        public static IActionTaskResultListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IActionTaskResultListener)) ? new Proxy(iBinder) : (IActionTaskResultListener) queryLocalInterface;
        }

        public static IActionTaskResultListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IActionTaskResultListener iActionTaskResultListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{67, 92, 65, 39, 1, 87, 0, 16, 94, 68, 126, 11, SignedBytes.MAX_POWER_OF_TWO, 85, Ascii.GS, 74, 68, 82, 0, 9, 94, 85, 83, 70, 68, 78, 92, 0, 1}, "095cd1"));
            }
            if (iActionTaskResultListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iActionTaskResultListener;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i == 1) {
                parcel.enforceInterface(str);
                onActionTaskCreate(parcel.readString());
            } else if (i == 2) {
                parcel.enforceInterface(str);
                onResultSuccess();
            } else {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                onResultFail();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onActionTaskCreate(String str);

    void onResultFail();

    void onResultSuccess();
}
