package com.miui.systemAdSolution.landingPageV2.listener;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IInstallListener extends IInterface {

    public static class Default implements IInstallListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IInstallListener
        public void onInstallFail() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IInstallListener
        public void onInstallStart() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IInstallListener
        public void onInstallSuccess() {
        }
    }

    public static abstract class Stub extends Binder implements IInstallListener {
        private static final String DESCRIPTOR = s.d(new byte[]{7, 90, 84, 79, 88, 11, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 16, 80, 84, 32, 81, 49, 14, 9, 71, 68, 94, 9, 10, Ascii.ESC, 85, 0, 91, 6, 8, 11, 85, 96, 86, 1, 1, 99, 11, 79, 89, 11, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 74, 124, 112, 15, 70, Ascii.SYN, 0, 9, 94, 124, 94, Ascii.NAK, 16, 80, 87, 4, 71}, "d59a5b");
        public static final int TRANSACTION_onInstallFail = 3;
        public static final int TRANSACTION_onInstallStart = 1;
        public static final int TRANSACTION_onInstallSuccess = 2;

        public static class Proxy implements IInstallListener {
            public static IInstallListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{7, 10, 84, Ascii.EM, 14, 92, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 16, 0, 84, 118, 7, 102, 14, 9, 71, 68, 94, 9, 10, 75, 85, 86, 13, 81, 8, 11, 85, 96, 86, 1, 1, 51, 11, Ascii.EM, 15, 92, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 74, 44, 112, 89, 16, 65, 0, 9, 94, 124, 94, Ascii.NAK, 16, 0, 87, 82, 17}, "de97c5");
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IInstallListener
            public void onInstallFail() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{91, 88, 90, Ascii.CAN, 15, 8, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 76, 82, 90, 119, 6, 50, 14, 9, 71, 68, 94, 9, 86, Ascii.EM, 91, 87, 12, 5, 8, 11, 85, 96, 86, 1, 93, 97, 5, Ascii.CAN, 14, 8, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.SYN, 126, 126, 88, 17, Ascii.NAK, 0, 9, 94, 124, 94, Ascii.NAK, 76, 82, 89, 83, 16}, "8776ba"));
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onInstallFail();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IInstallListener
            public void onInstallStart() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{85, 89, 88, Ascii.SYN, 94, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 66, 83, 88, 121, 87, 48, 14, 9, 71, 68, 94, 9, 88, Ascii.CAN, 89, 89, 93, 7, 8, 11, 85, 96, 86, 1, 83, 96, 7, Ascii.SYN, 95, 10, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.CAN, Byte.MAX_VALUE, 124, 86, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 0, 9, 94, 124, 94, Ascii.NAK, 66, 83, 91, 93, 65}, "66583c"));
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onInstallStart();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IInstallListener
            public void onInstallSuccess() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{83, 90, 8, 76, 15, 88, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 68, 80, 8, 35, 6, 98, 14, 9, 71, 68, 94, 9, 94, Ascii.ESC, 9, 3, 12, 85, 8, 11, 85, 96, 86, 1, 85, 99, 87, 76, 14, 88, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.RS, 124, 44, 12, 17, 69, 0, 9, 94, 124, 94, Ascii.NAK, 68, 80, 11, 7, 16}, "05ebb1"));
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onInstallSuccess();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{2, 12, 95, 76, 88, 12, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.NAK, 6, 95, 35, 81, 54, 14, 9, 71, 68, 94, 9, 15, 77, 94, 3, 91, 1, 8, 11, 85, 96, 86, 1, 4, 53, 0, 76, 89, 12, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 79, 42, 123, 12, 70, 17, 0, 9, 94, 124, 94, Ascii.NAK, Ascii.NAK, 6, 92, 7, 71}, "ac2b5e"));
        }

        public static IInstallListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IInstallListener)) ? new Proxy(iBinder) : (IInstallListener) queryLocalInterface;
        }

        public static IInstallListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IInstallListener iInstallListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{65, 93, 77, 125, 7, 80, 0, 16, 94, 68, 126, 11, 66, 84, 17, 16, 66, 85, 0, 9, 94, 85, 83, 70, 70, 79, 80, 90, 7}, "2899b6"));
            }
            if (iInstallListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iInstallListener;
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
                onInstallStart();
            } else if (i == 2) {
                parcel.enforceInterface(str);
                onInstallSuccess();
            } else {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                onInstallFail();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onInstallFail();

    void onInstallStart();

    void onInstallSuccess();
}
