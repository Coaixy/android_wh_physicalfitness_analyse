package com.miui.zeus.auth.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ICheckListener extends IInterface {

    public static class Default implements ICheckListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.zeus.auth.aidl.ICheckListener
        public void onFailure(String str, int i) {
        }

        @Override // com.miui.zeus.auth.aidl.ICheckListener
        public void onSuccess(String str) {
        }
    }

    public static abstract class Stub extends Binder implements ICheckListener {
        private static final String DESCRIPTOR = s.d(new byte[]{82, 90, 89, Ascii.RS, 90, 13, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 66, Ascii.ESC, 85, 69, 67, 12, 79, 4, 91, 84, 91, 72, 120, 118, 92, 85, 84, 15, 45, 12, 65, 68, 82, 8, 84, 71}, "15407d");
        public static final int TRANSACTION_onFailure = 2;
        public static final int TRANSACTION_onSuccess = 1;

        public static class Proxy implements ICheckListener {
            public static ICheckListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{82, 9, 85, 72, 93, 90, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 66, 72, 89, 19, 68, 91, 79, 4, 91, 84, 91, 72, 120, 37, 80, 3, 83, 88, 45, 12, 65, 68, 82, 8, 84, Ascii.DC4}, "1f8f03");
            }

            @Override // com.miui.zeus.auth.aidl.ICheckListener
            public void onFailure(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{82, 90, 15, 72, 93, 8, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 66, Ascii.ESC, 3, 19, 68, 9, 79, 4, 91, 84, 91, 72, 120, 118, 10, 3, 83, 10, 45, 12, 65, 68, 82, 8, 84, 71}, "15bf0a"));
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onFailure(str, i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.zeus.auth.aidl.ICheckListener
            public void onSuccess(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{1, 9, 12, Ascii.US, 92, 91, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 17, 72, 0, 68, 69, 90, 79, 4, 91, 84, 91, 72, 43, 37, 9, 84, 82, 89, 45, 12, 65, 68, 82, 8, 7, Ascii.DC4}, "bfa112"));
                    obtain.writeString(str);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onSuccess(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{81, 14, 84, 77, 14, 93, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 65, 79, 88, Ascii.SYN, Ascii.ETB, 92, 79, 4, 91, 84, 91, 72, 123, 34, 81, 6, 0, 95, 45, 12, 65, 68, 82, 8, 87, 19}, "2a9cc4"));
        }

        public static ICheckListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICheckListener)) ? new Proxy(iBinder) : (ICheckListener) queryLocalInterface;
        }

        public static ICheckListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICheckListener iCheckListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{70, 92, 69, 124, 80, 82, 0, 16, 94, 68, 126, 11, 69, 85, Ascii.EM, 17, Ascii.NAK, 87, 0, 9, 94, 85, 83, 70, 65, 78, 88, 91, 80}, "591854"));
            }
            if (iCheckListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCheckListener;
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
                onSuccess(parcel.readString());
            } else {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                onFailure(parcel.readString(), parcel.readInt());
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onFailure(String str, int i);

    void onSuccess(String str);
}
