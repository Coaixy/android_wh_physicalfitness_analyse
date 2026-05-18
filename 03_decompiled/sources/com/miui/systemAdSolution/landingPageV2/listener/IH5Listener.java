package com.miui.systemAdSolution.landingPageV2.listener;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IH5Listener extends IInterface {

    public static class Default implements IH5Listener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IH5Listener
        public void onH5Fail() {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.listener.IH5Listener
        public void onH5Success() {
        }
    }

    public static abstract class Stub extends Binder implements IH5Listener {
        private static final String DESCRIPTOR = s.d(new byte[]{6, 12, 12, Ascii.RS, 92, 80, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 17, 6, 12, 113, 85, 106, 14, 9, 71, 68, 94, 9, 11, 77, 13, 81, 95, 93, 8, 11, 85, 96, 86, 1, 0, 53, 83, Ascii.RS, 93, 80, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 75, 42, 41, 5, 125, 80, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "eca019");
        public static final int TRANSACTION_onH5Fail = 2;
        public static final int TRANSACTION_onH5Success = 1;

        public static class Proxy implements IH5Listener {
            public static IH5Listener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{86, 10, 8, 75, 91, 88, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 65, 0, 8, 36, 82, 98, 14, 9, 71, 68, 94, 9, 91, 75, 9, 4, 88, 85, 8, 11, 85, 96, 86, 1, 80, 51, 87, 75, 90, 88, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.ESC, 44, 45, 80, 122, 88, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "5eee61");
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IH5Listener
            public void onH5Fail() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{6, 10, 15, Ascii.ETB, 15, 12, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 17, 0, 15, 120, 6, 54, 14, 9, 71, 68, 94, 9, 11, 75, 14, 88, 12, 1, 8, 11, 85, 96, 86, 1, 0, 51, 80, Ascii.ETB, 14, 12, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 75, 44, 42, 12, 46, 12, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "eeb9be"));
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onH5Fail();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.listener.IH5Listener
            public void onH5Success() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{1, 12, 8, Ascii.FS, 8, 95, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.SYN, 6, 8, 115, 1, 101, 14, 9, 71, 68, 94, 9, 12, 77, 9, 83, 11, 82, 8, 11, 85, 96, 86, 1, 7, 53, 87, Ascii.FS, 9, 95, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, 76, 42, 45, 7, 41, 95, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "bce2e6"));
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onH5Success();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{83, 89, 14, 79, 84, 93, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 68, 83, 14, 32, 93, 103, 14, 9, 71, 68, 94, 9, 94, Ascii.CAN, 15, 0, 87, 80, 8, 11, 85, 96, 86, 1, 85, 96, 81, 79, 85, 93, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4, Ascii.RS, Byte.MAX_VALUE, 43, 84, 117, 93, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "06ca94"));
        }

        public static IH5Listener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IH5Listener)) ? new Proxy(iBinder) : (IH5Listener) queryLocalInterface;
        }

        public static IH5Listener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IH5Listener iH5Listener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{71, 92, 67, 37, 84, 87, 0, 16, 94, 68, 126, 11, 68, 85, Ascii.US, 72, 17, 82, 0, 9, 94, 85, 83, 70, SignedBytes.MAX_POWER_OF_TWO, 78, 94, 2, 84}, "497a11"));
            }
            if (iH5Listener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iH5Listener;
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
                onH5Success();
            } else {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                onH5Fail();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onH5Fail();

    void onH5Success();
}
