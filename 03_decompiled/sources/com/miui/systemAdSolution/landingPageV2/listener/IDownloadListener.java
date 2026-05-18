package com.miui.systemAdSolution.landingPageV2.listener;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IDownloadListener extends IInterface {

    public static class Default implements IDownloadListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onDownloadCancel() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onDownloadFail() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onDownloadProgress(int i) {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onDownloadStart() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onDownloadSuccess() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onInstallFail() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onInstallStart() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onInstallSuccess() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
        public void onMarketDownloadDenied() {
        }
    }

    public static abstract class Stub extends Binder implements IDownloadListener {
        private static final String DESCRIPTOR = s.d(new byte[]{0, 90, 85, 77, 93, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 80, 85, 34, 84, 48, 14, 9, 71, 68, 94, 9, 13, Ascii.ESC, 84, 2, 94, 7, 8, 11, 85, 96, 86, 1, 6, 99, 10, 77, 92, 10, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 77, 124, 124, 12, 71, 13, 13, 10, 83, 84, 123, 15, 16, 65, 93, 13, 85, 17}, "c58c0c");
        public static final int TRANSACTION_onDownloadCancel = 5;
        public static final int TRANSACTION_onDownloadFail = 4;
        public static final int TRANSACTION_onDownloadProgress = 3;
        public static final int TRANSACTION_onDownloadStart = 1;
        public static final int TRANSACTION_onDownloadSuccess = 2;
        public static final int TRANSACTION_onInstallFail = 7;
        public static final int TRANSACTION_onInstallStart = 8;
        public static final int TRANSACTION_onInstallSuccess = 6;
        public static final int TRANSACTION_onMarketDownloadDenied = 9;

        public static class Proxy implements IDownloadListener {
            public static IDownloadListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{0, 13, 12, Ascii.ETB, 92, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 7, 12, 120, 85, 48, 14, 9, 71, 68, 94, 9, 13, 76, 13, 88, 95, 7, 8, 11, 85, 96, 86, 1, 6, 52, 83, Ascii.ETB, 93, 10, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 77, 43, 37, 86, 70, 13, 13, 10, 83, 84, 123, 15, 16, Ascii.SYN, 4, 87, 84, 17}, "cba91c");
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onDownloadCancel() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{2, 90, 91, Ascii.SYN, 12, 12, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.NAK, 80, 91, 121, 5, 54, 14, 9, 71, 68, 94, 9, 15, Ascii.ESC, 90, 89, 15, 1, 8, 11, 85, 96, 86, 1, 4, 99, 4, Ascii.SYN, 13, 12, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 79, 124, 114, 87, Ascii.SYN, 11, 13, 10, 83, 84, 123, 15, Ascii.DC2, 65, 83, 86, 4, Ascii.ETB}, "a568ae"));
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDownloadCancel();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onDownloadFail() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{0, 12, 90, Ascii.EM, 95, 12, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 6, 90, 118, 86, 54, 14, 9, 71, 68, 94, 9, 13, 77, 91, 86, 92, 1, 8, 11, 85, 96, 86, 1, 6, 53, 5, Ascii.EM, 94, 12, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 77, 42, 115, 88, 69, 11, 13, 10, 83, 84, 123, 15, 16, Ascii.ETB, 82, 89, 87, Ascii.ETB}, "cc772e"));
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDownloadFail();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onDownloadProgress(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{2, 91, 12, Ascii.RS, 93, 80, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.NAK, 81, 12, 113, 84, 106, 14, 9, 71, 68, 94, 9, 15, 26, 13, 81, 94, 93, 8, 11, 85, 96, 86, 1, 4, 98, 83, Ascii.RS, 92, 80, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 79, 125, 37, 95, 71, 87, 13, 10, 83, 84, 123, 15, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 4, 94, 85, 75}, "a4a009"));
                    obtain.writeInt(i);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDownloadProgress(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onDownloadStart() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{81, 86, 95, Ascii.FS, 14, 13, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 70, 92, 95, 115, 7, 55, 14, 9, 71, 68, 94, 9, 92, Ascii.ETB, 94, 83, 13, 0, 8, 11, 85, 96, 86, 1, 87, 111, 0, Ascii.FS, 15, 13, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.FS, 112, 118, 93, Ascii.DC4, 10, 13, 10, 83, 84, 123, 15, 65, 77, 87, 92, 6, Ascii.SYN}, "2922cd"));
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDownloadStart();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onDownloadSuccess() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{5, 87, 9, 77, 8, 88, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.DC2, 93, 9, 34, 1, 98, 14, 9, 71, 68, 94, 9, 8, Ascii.SYN, 8, 2, 11, 85, 8, 11, 85, 96, 86, 1, 3, 110, 86, 77, 9, 88, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 72, 113, 32, 12, Ascii.DC2, 95, 13, 10, 83, 84, 123, 15, Ascii.NAK, 76, 1, 13, 0, 67}, "f8dce1"));
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDownloadSuccess();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onInstallFail() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{81, 89, 89, Ascii.GS, 95, 88, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 70, 83, 89, 114, 86, 98, 14, 9, 71, 68, 94, 9, 92, Ascii.CAN, 88, 82, 92, 85, 8, 11, 85, 96, 86, 1, 87, 96, 6, Ascii.GS, 94, 88, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.FS, Byte.MAX_VALUE, 112, 92, 69, 95, 13, 10, 83, 84, 123, 15, 65, 66, 81, 93, 87, 67}, "264321"));
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onInstallFail();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onInstallStart() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{86, 89, 15, 26, 95, 8, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 65, 83, 15, 117, 86, 50, 14, 9, 71, 68, 94, 9, 91, Ascii.CAN, 14, 85, 92, 5, 8, 11, 85, 96, 86, 1, 80, 96, 80, 26, 94, 8, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.ESC, Byte.MAX_VALUE, 38, 91, 69, 15, 13, 10, 83, 84, 123, 15, 70, 66, 7, 90, 87, 19}, "56b42a"));
                    if (this.mRemote.transact(8, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onInstallStart();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onInstallSuccess() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{6, 9, 91, 77, 84, 8, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 17, 3, 91, 34, 93, 50, 14, 9, 71, 68, 94, 9, 11, 72, 90, 2, 87, 5, 8, 11, 85, 96, 86, 1, 0, 48, 4, 77, 85, 8, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 75, 47, 114, 12, 78, 15, 13, 10, 83, 84, 123, 15, Ascii.SYN, Ascii.DC2, 83, 13, 92, 19}, "ef6c9a"));
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onInstallSuccess();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener
            public void onMarketDownloadDenied() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{82, 13, 85, Ascii.EM, 11, 88, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 69, 7, 85, 118, 2, 98, 14, 9, 71, 68, 94, 9, 95, 76, 84, 86, 8, 85, 8, 11, 85, 96, 86, 1, 84, 52, 10, Ascii.EM, 10, 88, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.US, 43, 124, 88, 17, 95, 13, 10, 83, 84, 123, 15, 66, Ascii.SYN, 93, 89, 3, 67}, "1b87f1"));
                    if (this.mRemote.transact(9, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMarketDownloadDenied();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{6, 87, 15, Ascii.ETB, 84, 89, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 17, 93, 15, 120, 93, 99, 14, 9, 71, 68, 94, 9, 11, Ascii.SYN, 14, 88, 87, 84, 8, 11, 85, 96, 86, 1, 0, 110, 80, Ascii.ETB, 85, 89, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 75, 113, 38, 86, 78, 94, 13, 10, 83, 84, 123, 15, Ascii.SYN, 76, 7, 87, 92, 66}, "e8b990"));
        }

        public static IDownloadListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IDownloadListener)) ? new Proxy(iBinder) : (IDownloadListener) queryLocalInterface;
        }

        public static IDownloadListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDownloadListener iDownloadListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{75, 0, 17, 33, 3, 87, 0, 16, 94, 68, 126, 11, 72, 9, 77, 76, 70, 82, 0, 9, 94, 85, 83, 70, 76, Ascii.DC2, 12, 6, 3}, "8eeef1"));
            }
            if (iDownloadListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDownloadListener;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(str);
                    onDownloadStart();
                    break;
                case 2:
                    parcel.enforceInterface(str);
                    onDownloadSuccess();
                    break;
                case 3:
                    parcel.enforceInterface(str);
                    onDownloadProgress(parcel.readInt());
                    break;
                case 4:
                    parcel.enforceInterface(str);
                    onDownloadFail();
                    break;
                case 5:
                    parcel.enforceInterface(str);
                    onDownloadCancel();
                    break;
                case 6:
                    parcel.enforceInterface(str);
                    onInstallSuccess();
                    break;
                case 7:
                    parcel.enforceInterface(str);
                    onInstallFail();
                    break;
                case 8:
                    parcel.enforceInterface(str);
                    onInstallStart();
                    break;
                case 9:
                    parcel.enforceInterface(str);
                    onMarketDownloadDenied();
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onDownloadCancel();

    void onDownloadFail();

    void onDownloadProgress(int i);

    void onDownloadStart();

    void onDownloadSuccess();

    void onInstallFail();

    void onInstallStart();

    void onInstallSuccess();

    void onMarketDownloadDenied();
}
