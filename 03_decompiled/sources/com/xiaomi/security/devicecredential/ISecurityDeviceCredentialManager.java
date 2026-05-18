package com.xiaomi.security.devicecredential;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface ISecurityDeviceCredentialManager extends IInterface {
    public static final String DESCRIPTOR = s.d(new byte[]{2, 91, 8, 72, 72, 10, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 4, 87, 16, Ascii.DC4, 89, Ascii.ETB, Ascii.CAN, 75, 86, 85, 65, 15, 2, 81, 6, Ascii.DC4, 85, 7, 4, 11, 70, 89, 86, 10, 79, 125, 54, 3, 83, Ascii.SYN, 19, 12, 70, 73, 115, 3, Ascii.ETB, 93, 6, 3, 115, 17, 4, 1, 87, 94, 67, 15, 0, 88, 40, 7, 94, 2, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "a4ef0c");

    public static class Default implements ISecurityDeviceCredentialManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
        public void forceReload() {
        }

        @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
        public String getSecurityDeviceId() {
            return null;
        }

        @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
        public boolean isThisDeviceSupported() {
            return false;
        }

        @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
        public byte[] sign(int i, byte[] bArr, boolean z) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISecurityDeviceCredentialManager {
        public static final int TRANSACTION_forceReload = 4;
        public static final int TRANSACTION_getSecurityDeviceId = 2;
        public static final int TRANSACTION_isThisDeviceSupported = 1;
        public static final int TRANSACTION_sign = 3;

        public static class Proxy implements ISecurityDeviceCredentialManager {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
            public void forceReload() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{91, 87, 94, 77, 74, 88, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 93, 91, 70, 17, 91, 69, Ascii.CAN, 75, 86, 85, 65, 15, 91, 93, 80, 17, 87, 85, 4, 11, 70, 89, 86, 10, Ascii.SYN, 113, 96, 6, 81, 68, 19, 12, 70, 73, 115, 3, 78, 81, 80, 6, 113, 67, 4, 1, 87, 94, 67, 15, 89, 84, 126, 2, 92, 80, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "883c21"));
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{1, 14, 91, Ascii.FS, 76, 11, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 7, 2, 67, SignedBytes.MAX_POWER_OF_TWO, 93, Ascii.SYN, Ascii.CAN, 75, 86, 85, 65, 15, 1, 4, 85, SignedBytes.MAX_POWER_OF_TWO, 81, 6, 4, 11, 70, 89, 86, 10, 76, 40, 101, 87, 87, Ascii.ETB, 19, 12, 70, 73, 115, 3, Ascii.DC4, 8, 85, 87, 119, 16, 4, 1, 87, 94, 67, 15, 3, 13, 123, 83, 90, 3, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "ba624b");
            }

            @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
            public String getSecurityDeviceId() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{80, 11, 91, 79, 73, 11, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 86, 7, 67, 19, 88, Ascii.SYN, Ascii.CAN, 75, 86, 85, 65, 15, 80, 1, 85, 19, 84, 6, 4, 11, 70, 89, 86, 10, Ascii.GS, 45, 101, 4, 82, Ascii.ETB, 19, 12, 70, 73, 115, 3, 69, 13, 85, 4, 114, 16, 4, 1, 87, 94, 67, 15, 82, 8, 123, 0, 95, 3, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "3d6a1b"));
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
            public boolean isThisDeviceSupported() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{83, 11, 15, 79, 65, 94, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 85, 7, Ascii.ETB, 19, 80, 67, Ascii.CAN, 75, 86, 85, 65, 15, 83, 1, 1, 19, 92, 83, 4, 11, 70, 89, 86, 10, Ascii.RS, 45, 49, 4, 90, 66, 19, 12, 70, 73, 115, 3, 70, 13, 1, 4, 122, 69, 4, 1, 87, 94, 67, 15, 81, 8, 47, 0, 87, 86, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "0dba97"));
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager
            public byte[] sign(int i, byte[] bArr, boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{90, 87, 8, 76, Ascii.RS, 81, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 92, 91, 16, 16, 15, 76, Ascii.CAN, 75, 86, 85, 65, 15, 90, 93, 6, 16, 3, 92, 4, 11, 70, 89, 86, 10, Ascii.ETB, 113, 54, 7, 5, 77, 19, 12, 70, 73, 115, 3, 79, 81, 6, 7, 37, 74, 4, 1, 87, 94, 67, 15, 88, 84, 40, 3, 8, 89, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "98ebf8"));
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createByteArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{81, 10, 85, Ascii.ESC, Ascii.GS, 8, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 87, 6, 77, 71, 12, Ascii.NAK, Ascii.CAN, 75, 86, 85, 65, 15, 81, 0, 91, 71, 0, 5, 4, 11, 70, 89, 86, 10, Ascii.FS, 44, 107, 80, 6, Ascii.DC4, 19, 12, 70, 73, 115, 3, 68, 12, 91, 80, 38, 19, 4, 1, 87, 94, 67, 15, 83, 9, 117, 84, 11, 0, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "2e85ea"));
        }

        public static ISecurityDeviceCredentialManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(s.d(new byte[]{6, 94, 84, Ascii.FS, 79, 81, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 0, 82, 76, SignedBytes.MAX_POWER_OF_TWO, 94, 76, Ascii.CAN, 75, 86, 85, 65, 15, 6, 84, 90, SignedBytes.MAX_POWER_OF_TWO, 82, 92, 4, 11, 70, 89, 86, 10, 75, 120, 106, 87, 84, 77, 19, 12, 70, 73, 115, 3, 19, 88, 90, 87, 116, 74, 4, 1, 87, 94, 67, 15, 4, 93, 116, 83, 89, 89, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "e19278"));
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ISecurityDeviceCredentialManager)) ? new Proxy(iBinder) : (ISecurityDeviceCredentialManager) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String d = s.d(new byte[]{85, 86, 84, Ascii.CAN, 75, 92, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 83, 90, 76, 68, 90, 65, Ascii.CAN, 75, 86, 85, 65, 15, 85, 92, 90, 68, 86, 81, 4, 11, 70, 89, 86, 10, Ascii.CAN, 112, 106, 83, 80, SignedBytes.MAX_POWER_OF_TWO, 19, 12, 70, 73, 115, 3, SignedBytes.MAX_POWER_OF_TWO, 80, 90, 83, 112, 71, 4, 1, 87, 94, 67, 15, 87, 85, 116, 87, 93, 84, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "699635");
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(d);
            }
            if (i == 1598968902) {
                parcel2.writeString(d);
                return true;
            }
            if (i == 1) {
                boolean isThisDeviceSupported = isThisDeviceSupported();
                parcel2.writeNoException();
                parcel2.writeInt(isThisDeviceSupported ? 1 : 0);
            } else if (i == 2) {
                String securityDeviceId = getSecurityDeviceId();
                parcel2.writeNoException();
                parcel2.writeString(securityDeviceId);
            } else if (i == 3) {
                byte[] sign = sign(parcel.readInt(), parcel.createByteArray(), parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeByteArray(sign);
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                forceReload();
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void forceReload();

    String getSecurityDeviceId();

    boolean isThisDeviceSupported();

    byte[] sign(int i, byte[] bArr, boolean z);
}
