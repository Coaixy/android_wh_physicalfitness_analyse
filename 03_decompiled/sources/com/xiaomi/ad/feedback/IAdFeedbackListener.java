package com.xiaomi.ad.feedback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IAdFeedbackListener extends IInterface {

    public static class Default implements IAdFeedbackListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.ad.feedback.IAdFeedbackListener
        public void onFinished(int i) {
        }
    }

    public static abstract class Stub extends Binder implements IAdFeedbackListener {
        private static final String DESCRIPTOR = s.d(new byte[]{7, 91, 90, Ascii.ESC, Ascii.GS, 88, 0, 10, 95, 89, Ascii.EM, 7, 0, 26, 81, 80, 0, 85, 3, 4, 81, 91, Ascii.EM, 47, 37, 80, 113, 80, 0, 85, 3, 4, 81, 91, 123, 15, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 82, 91, 0, 67}, "d475e1");
        public static final int TRANSACTION_onFinished = 1;

        public static class Proxy implements IAdFeedbackListener {
            public static IAdFeedbackListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{86, 86, 9, Ascii.US, 78, 95, 0, 10, 95, 89, Ascii.EM, 7, 81, Ascii.ETB, 2, 84, 83, 82, 3, 4, 81, 91, Ascii.EM, 47, 116, 93, 34, 84, 83, 82, 3, 4, 81, 91, 123, 15, 70, 77, 1, 95, 83, 68}, "59d166");
            }

            @Override // com.xiaomi.ad.feedback.IAdFeedbackListener
            public void onFinished(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{82, 87, 89, Ascii.FS, 74, 92, 0, 10, 95, 89, Ascii.EM, 7, 85, Ascii.SYN, 82, 87, 87, 81, 3, 4, 81, 91, Ascii.EM, 47, 112, 92, 114, 87, 87, 81, 3, 4, 81, 91, 123, 15, 66, 76, 81, 92, 87, 71}, "184225"));
                    obtain.writeInt(i);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onFinished(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{80, 92, 84, Ascii.US, Ascii.FS, 92, 0, 10, 95, 89, Ascii.EM, 7, 87, Ascii.GS, 95, 84, 1, 81, 3, 4, 81, 91, Ascii.EM, 47, 114, 87, Byte.MAX_VALUE, 84, 1, 81, 3, 4, 81, 91, 123, 15, SignedBytes.MAX_POWER_OF_TWO, 71, 92, 95, 1, 71}, "3391d5"));
        }

        public static IAdFeedbackListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAdFeedbackListener)) ? new Proxy(iBinder) : (IAdFeedbackListener) queryLocalInterface;
        }

        public static IAdFeedbackListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAdFeedbackListener iAdFeedbackListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{66, 83, Ascii.DC2, 37, 93, 82, 0, 16, 94, 68, 126, 11, 65, 90, 78, 72, Ascii.CAN, 87, 0, 9, 94, 85, 83, 70, 69, 65, 15, 2, 93}, "16fa84"));
            }
            if (iAdFeedbackListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAdFeedbackListener;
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
            onFinished(parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    void onFinished(int i);
}
