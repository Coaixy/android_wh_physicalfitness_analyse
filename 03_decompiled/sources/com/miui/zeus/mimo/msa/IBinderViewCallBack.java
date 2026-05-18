package com.miui.zeus.mimo.msa;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.z;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IBinderViewCallBack extends IInterface {

    public static class Default implements IBinderViewCallBack {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.zeus.mimo.msa.IBinderViewCallBack
        public void attachView(z zVar) {
        }
    }

    public static abstract class Stub extends Binder implements IBinderViewCallBack {
        private static final String DESCRIPTOR = s.d(new byte[]{5, 86, 91, Ascii.ETB, 9, 92, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, Ascii.NAK, Ascii.ETB, 91, 80, 9, 90, 79, 8, 65, 81, Ascii.EM, 47, 36, 80, 88, 93, 1, 71, 55, 12, 87, 71, 116, 7, 10, 85, 116, 88, 7, 94}, "f969d5");
        public static final int TRANSACTION_attachView = 1;

        public static class Proxy implements IBinderViewCallBack {
            public static IBinderViewCallBack sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.zeus.mimo.msa.IBinderViewCallBack
            public void attachView(z zVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{80, 88, 11, Ascii.RS, 92, 10, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 11, 89, 92, 12, 79, 8, 65, 81, Ascii.EM, 47, 113, 94, 8, 84, 84, 17, 55, 12, 87, 71, 116, 7, 95, 91, 36, 81, 82, 8}, "37f01c"));
                    if (zVar != null) {
                        obtain.writeInt(1);
                        obtain.writeInt(zVar.f6995a);
                        obtain.writeString(zVar.b);
                        obtain.writeString(zVar.c);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().attachView(zVar);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{7, 91, 8, 74, 90, 95, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, Ascii.ETB, 26, 8, 13, 90, 89, 79, 8, 65, 81, Ascii.EM, 47, 38, 93, 11, 0, 82, 68, 55, 12, 87, 71, 116, 7, 8, 88, 39, 5, 84, 93}, "d4ed76");
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{85, 12, 89, Ascii.FS, 90, 91, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 69, 77, 89, 91, 90, 93, 79, 8, 65, 81, Ascii.EM, 47, 116, 10, 90, 86, 82, SignedBytes.MAX_POWER_OF_TWO, 55, 12, 87, 71, 116, 7, 90, 15, 118, 83, 84, 89}, "6c4272"));
        }

        public static IBinderViewCallBack asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBinderViewCallBack)) ? new Proxy(iBinder) : (IBinderViewCallBack) queryLocalInterface;
        }

        public static IBinderViewCallBack getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IBinderViewCallBack iBinderViewCallBack) {
            if (Proxy.sDefaultImpl != null || iBinderViewCallBack == null) {
                return false;
            }
            Proxy.sDefaultImpl = iBinderViewCallBack;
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
            attachView(parcel.readInt() != 0 ? z.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    void attachView(z zVar);
}
