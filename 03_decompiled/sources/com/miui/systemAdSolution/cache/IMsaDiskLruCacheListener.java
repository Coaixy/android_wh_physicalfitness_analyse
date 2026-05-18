package com.miui.systemAdSolution.cache;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IMsaDiskLruCacheListener extends IInterface {

    public static class Default implements IMsaDiskLruCacheListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.cache.IMsaDiskLruCacheListener
        public int onCopyInput(ParcelFileDescriptor parcelFileDescriptor) {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IMsaDiskLruCacheListener {
        private static final String DESCRIPTOR = s.d(new byte[]{85, 13, 14, Ascii.ESC, 9, 95, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 66, 7, 14, 116, 0, 101, 14, 9, 71, 68, 94, 9, 88, 76, 0, 84, 7, 94, 4, 75, 123, 125, 68, 7, 114, 11, 16, 94, 40, 68, Ascii.DC4, 38, 83, 83, 95, 3, 122, 11, 16, 65, 1, 88, 4, Ascii.ETB}, "6bc5d6");
        public static final int TRANSACTION_onCopyInput = 1;

        public static class Proxy implements IMsaDiskLruCacheListener {
            public static IMsaDiskLruCacheListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{1, 87, 12, 77, 8, 81, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.SYN, 93, 12, 34, 1, 107, 14, 9, 71, 68, 94, 9, 12, Ascii.SYN, 2, 2, 6, 80, 4, 75, 123, 125, 68, 7, 38, 81, Ascii.DC2, 8, 41, 74, Ascii.DC4, 38, 83, 83, 95, 3, 46, 81, Ascii.DC2, Ascii.ETB, 0, 86, 4, Ascii.ETB}, "b8ace8");
            }

            @Override // com.miui.systemAdSolution.cache.IMsaDiskLruCacheListener
            public int onCopyInput(ParcelFileDescriptor parcelFileDescriptor) {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{1, 86, 90, 75, 89, 80, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.SYN, 92, 90, 36, 80, 106, 14, 9, 71, 68, 94, 9, 12, Ascii.ETB, 84, 4, 87, 81, 4, 75, 123, 125, 68, 7, 38, 80, 68, 14, 120, 75, Ascii.DC4, 38, 83, 83, 95, 3, 46, 80, 68, 17, 81, 87, 4, Ascii.ETB}, "b97e49"));
                    if (parcelFileDescriptor != null) {
                        obtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().onCopyInput(parcelFileDescriptor);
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
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{6, 11, 11, 76, 91, 12, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 17, 1, 11, 35, 82, 54, 14, 9, 71, 68, 94, 9, 11, 74, 5, 3, 85, 13, 4, 75, 123, 125, 68, 7, 33, 13, Ascii.NAK, 9, 122, Ascii.ETB, Ascii.DC4, 38, 83, 83, 95, 3, 41, 13, Ascii.NAK, Ascii.SYN, 83, 11, 4, Ascii.ETB}, "edfb6e"));
        }

        public static IMsaDiskLruCacheListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IMsaDiskLruCacheListener)) ? new Proxy(iBinder) : (IMsaDiskLruCacheListener) queryLocalInterface;
        }

        public static IMsaDiskLruCacheListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IMsaDiskLruCacheListener iMsaDiskLruCacheListener) {
            if (Proxy.sDefaultImpl != null || iMsaDiskLruCacheListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iMsaDiskLruCacheListener;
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
            int onCopyInput = onCopyInput(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeInt(onCopyInput);
            return true;
        }
    }

    int onCopyInput(ParcelFileDescriptor parcelFileDescriptor);
}
