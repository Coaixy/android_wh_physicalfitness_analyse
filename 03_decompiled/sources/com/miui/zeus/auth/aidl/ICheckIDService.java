package com.miui.zeus.auth.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.miui.zeus.auth.aidl.ICheckListener;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ICheckIDService extends IInterface {

    public static class Default implements ICheckIDService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.zeus.auth.aidl.ICheckIDService
        public int checkID(String str, ICheckListener iCheckListener) {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements ICheckIDService {
        private static final String DESCRIPTOR = s.d(new byte[]{87, 86, 89, 72, 8, 12, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 71, Ascii.ETB, 85, 19, 17, 13, 79, 4, 91, 84, 91, 72, 125, 122, 92, 3, 6, 14, 40, 33, 97, 85, 69, 16, 93, 90, 81}, "494fee");
        public static final int TRANSACTION_checkID = 1;

        public static class Proxy implements ICheckIDService {
            public static ICheckIDService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.zeus.auth.aidl.ICheckIDService
            public int checkID(String str, ICheckListener iCheckListener) {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{87, 86, 94, Ascii.RS, 88, 80, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 71, Ascii.ETB, 82, 69, 65, 81, 79, 4, 91, 84, 91, 72, 125, 122, 91, 85, 86, 82, 40, 33, 97, 85, 69, 16, 93, 90, 86}, "493059"));
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iCheckListener != null ? iCheckListener.asBinder() : null);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().checkID(str, iCheckListener);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{83, 14, 14, Ascii.CAN, 14, 8, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 67, 79, 2, 67, Ascii.ETB, 9, 79, 4, 91, 84, 91, 72, 121, 34, 11, 83, 0, 10, 40, 33, 97, 85, 69, 16, 89, 2, 6}, "0ac6ca");
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{82, 11, 12, Ascii.RS, 14, 95, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 66, 74, 0, 69, Ascii.ETB, 94, 79, 4, 91, 84, 91, 72, 120, 39, 9, 85, 0, 93, 40, 33, 97, 85, 69, 16, 88, 7, 4}, "1da0c6"));
        }

        public static ICheckIDService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICheckIDService)) ? new Proxy(iBinder) : (ICheckIDService) queryLocalInterface;
        }

        public static ICheckIDService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICheckIDService iCheckIDService) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{74, 92, 65, 112, 85, 82, 0, 16, 94, 68, 126, 11, 73, 85, Ascii.GS, Ascii.GS, 16, 87, 0, 9, 94, 85, 83, 70, 77, 78, 92, 87, 85}, "995404"));
            }
            if (iCheckIDService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCheckIDService;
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
            int checkID = checkID(parcel.readString(), ICheckListener.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(checkID);
            return true;
        }
    }

    int checkID(String str, ICheckListener iCheckListener);
}
