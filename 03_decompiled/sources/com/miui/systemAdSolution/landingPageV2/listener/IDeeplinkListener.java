package com.miui.systemAdSolution.landingPageV2.listener;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IDeeplinkListener extends IInterface {

    public static class Default implements IDeeplinkListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDeeplinkListener
        public void onDeeplinkFail() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IDeeplinkListener
        public void onDeeplinkSuccess() {
        }
    }

    public static abstract class Stub extends Binder implements IDeeplinkListener {
        private static final String DESCRIPTOR = s.d(new byte[]{0, 9, 9, Ascii.EM, 84, 94, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 3, 9, 118, 93, 100, 14, 9, 71, 68, 94, 9, 13, 72, 8, 86, 87, 83, 8, 11, 85, 96, 86, 1, 6, 48, 86, Ascii.EM, 85, 94, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 77, 47, 32, 82, 92, 71, 13, 12, 92, 91, 123, 15, 16, Ascii.DC2, 1, 89, 92, 69}, "cfd797");
        public static final int TRANSACTION_onDeeplinkFail = 2;
        public static final int TRANSACTION_onDeeplinkSuccess = 1;

        public static class Proxy implements IDeeplinkListener {
            public static IDeeplinkListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{83, 91, 84, 72, 85, 90, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 68, 81, 84, 39, 92, 96, 14, 9, 71, 68, 94, 9, 94, 26, 85, 7, 86, 87, 8, 11, 85, 96, 86, 1, 85, 98, 11, 72, 84, 90, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.RS, 125, 125, 3, 93, 67, 13, 12, 92, 91, 123, 15, 67, SignedBytes.MAX_POWER_OF_TWO, 92, 8, 93, 65}, "049f83");
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDeeplinkListener
            public void onDeeplinkFail() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{0, 14, 84, 75, 12, 95, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 4, 84, 36, 5, 101, 14, 9, 71, 68, 94, 9, 13, 79, 85, 4, 15, 82, 8, 11, 85, 96, 86, 1, 6, 55, 11, 75, 13, 95, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 77, 40, 125, 0, 4, 70, 13, 12, 92, 91, 123, 15, 16, Ascii.NAK, 92, 11, 4, 68}, "ca9ea6"));
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeeplinkFail();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IDeeplinkListener
            public void onDeeplinkSuccess() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{2, 95, 92, Ascii.RS, 85, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.NAK, 85, 92, 113, 92, 48, 14, 9, 71, 68, 94, 9, 15, Ascii.RS, 93, 81, 86, 7, 8, 11, 85, 96, 86, 1, 4, 102, 3, Ascii.RS, 84, 10, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 79, 121, 117, 85, 93, 19, 13, 12, 92, 91, 123, 15, Ascii.DC2, 68, 84, 94, 93, 17}, "a0108c"));
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeeplinkSuccess();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{84, 91, 88, Ascii.US, 95, 95, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 67, 81, 88, 112, 86, 101, 14, 9, 71, 68, 94, 9, 89, 26, 89, 80, 92, 82, 8, 11, 85, 96, 86, 1, 82, 98, 7, Ascii.US, 94, 95, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.EM, 125, 113, 84, 87, 70, 13, 12, 92, 91, 123, 15, 68, SignedBytes.MAX_POWER_OF_TWO, 80, 95, 87, 68}, "745126"));
        }

        public static IDeeplinkListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IDeeplinkListener)) ? new Proxy(iBinder) : (IDeeplinkListener) queryLocalInterface;
        }

        public static IDeeplinkListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDeeplinkListener iDeeplinkListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{69, 93, 69, 33, 85, 2, 0, 16, 94, 68, 126, 11, 70, 84, Ascii.EM, 76, 16, 7, 0, 9, 94, 85, 83, 70, 66, 79, 88, 6, 85}, "681e0d"));
            }
            if (iDeeplinkListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDeeplinkListener;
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
                onDeeplinkSuccess();
            } else {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                onDeeplinkFail();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onDeeplinkFail();

    void onDeeplinkSuccess();
}
