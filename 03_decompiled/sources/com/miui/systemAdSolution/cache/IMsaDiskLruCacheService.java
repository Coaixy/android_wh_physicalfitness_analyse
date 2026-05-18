package com.miui.systemAdSolution.cache;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.common.base.Ascii;
import com.miui.systemAdSolution.cache.IMsaDiskLruCacheListener;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IMsaDiskLruCacheService extends IInterface {

    public static class Default implements IMsaDiskLruCacheService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.cache.IMsaDiskLruCacheService
        public int copyCacheFileFromMimo(String str, ParcelFileDescriptor parcelFileDescriptor) {
            return 0;
        }

        @Override // com.miui.systemAdSolution.cache.IMsaDiskLruCacheService
        public int copyCacheFileToMimo(String str, String str2, IMsaDiskLruCacheListener iMsaDiskLruCacheListener) {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IMsaDiskLruCacheService {
        private static final String DESCRIPTOR = s.d(new byte[]{0, 86, 88, Ascii.ESC, 93, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 92, 88, 116, 84, 48, 14, 9, 71, 68, 94, 9, 13, Ascii.ETB, 86, 84, 83, 11, 4, 75, 123, 125, 68, 7, 39, 80, 70, 94, 124, 17, Ascii.DC4, 38, 83, 83, 95, 3, 48, 92, 71, 67, 89, 0, 4}, "c9550c");
        public static final int TRANSACTION_copyCacheFileFromMimo = 2;
        public static final int TRANSACTION_copyCacheFileToMimo = 1;

        public static class Proxy implements IMsaDiskLruCacheService {
            public static IMsaDiskLruCacheService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.systemAdSolution.cache.IMsaDiskLruCacheService
            public int copyCacheFileFromMimo(String str, ParcelFileDescriptor parcelFileDescriptor) {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{2, 93, 89, Ascii.EM, 14, 8, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.NAK, 87, 89, 118, 7, 50, 14, 9, 71, 68, 94, 9, 15, Ascii.FS, 87, 86, 0, 9, 4, 75, 123, 125, 68, 7, 37, 91, 71, 92, 47, 19, Ascii.DC4, 38, 83, 83, 95, 3, 50, 87, 70, 65, 10, 2, 4}, "a247ca"));
                    obtain.writeString(str);
                    if (parcelFileDescriptor != null) {
                        obtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().copyCacheFileFromMimo(str, parcelFileDescriptor);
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

            @Override // com.miui.systemAdSolution.cache.IMsaDiskLruCacheService
            public int copyCacheFileToMimo(String str, String str2, IMsaDiskLruCacheListener iMsaDiskLruCacheListener) {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{85, 12, 11, Ascii.SYN, 91, 15, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 66, 6, 11, 121, 82, 53, 14, 9, 71, 68, 94, 9, 88, 77, 5, 89, 85, 14, 4, 75, 123, 125, 68, 7, 114, 10, Ascii.NAK, 83, 122, Ascii.DC4, Ascii.DC4, 38, 83, 83, 95, 3, 101, 6, Ascii.DC4, 78, 95, 5, 4}, "6cf86f"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(iMsaDiskLruCacheListener != null ? iMsaDiskLruCacheListener.asBinder() : null);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().copyCacheFileToMimo(str, str2, iMsaDiskLruCacheListener);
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
                return s.d(new byte[]{84, 13, 88, 77, 85, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 67, 7, 88, 34, 92, 48, 14, 9, 71, 68, 94, 9, 89, 76, 86, 2, 91, 11, 4, 75, 123, 125, 68, 7, 115, 11, 70, 8, 116, 17, Ascii.DC4, 38, 83, 83, 95, 3, 100, 7, 71, Ascii.NAK, 81, 0, 4}, "7b5c8c");
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{82, 11, 15, Ascii.SYN, 85, 80, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 69, 1, 15, 121, 92, 106, 14, 9, 71, 68, 94, 9, 95, 74, 1, 89, 91, 81, 4, 75, 123, 125, 68, 7, 117, 13, 17, 83, 116, 75, Ascii.DC4, 38, 83, 83, 95, 3, 98, 1, 16, 78, 81, 90, 4}, "1db889"));
        }

        public static IMsaDiskLruCacheService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IMsaDiskLruCacheService)) ? new Proxy(iBinder) : (IMsaDiskLruCacheService) queryLocalInterface;
        }

        public static IMsaDiskLruCacheService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IMsaDiskLruCacheService iMsaDiskLruCacheService) {
            if (Proxy.sDefaultImpl != null || iMsaDiskLruCacheService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iMsaDiskLruCacheService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            int copyCacheFileToMimo;
            String str = DESCRIPTOR;
            if (i == 1) {
                parcel.enforceInterface(str);
                copyCacheFileToMimo = copyCacheFileToMimo(parcel.readString(), parcel.readString(), IMsaDiskLruCacheListener.Stub.asInterface(parcel.readStrongBinder()));
            } else {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                copyCacheFileToMimo = copyCacheFileFromMimo(parcel.readString(), parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
            }
            parcel2.writeNoException();
            parcel2.writeInt(copyCacheFileToMimo);
            return true;
        }
    }

    int copyCacheFileFromMimo(String str, ParcelFileDescriptor parcelFileDescriptor);

    int copyCacheFileToMimo(String str, String str2, IMsaDiskLruCacheListener iMsaDiskLruCacheListener);
}
