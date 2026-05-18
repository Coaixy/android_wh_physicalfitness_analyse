package com.xiaomi.security.devicecredential;

import android.os.IBinder;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class OnRemoteCallFinishedListenerProxy implements IOnRemoteCallFinishedListener {
    private final IBinder mRemote;

    public OnRemoteCallFinishedListenerProxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.xiaomi.security.devicecredential.IOnRemoteCallFinishedListener
    public void onForceReloadFinished(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(s.d(new byte[]{84, 87, 91, 79, SignedBytes.MAX_POWER_OF_TWO, 8, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 82, 91, 67, 19, 81, Ascii.NAK, Ascii.CAN, 75, 86, 85, 65, 15, 84, 93, 85, 19, 93, 5, 4, 11, 70, 89, 86, 10, Ascii.EM, 81, 89, 15, 74, 4, 12, 10, 70, 85, 84, 7, 91, 84, 80, 8, 86, 8, Ascii.DC2, 13, 87, 84, 91, 15, 68, 76, 83, 15, 93, 19, 79, 19, 2}, "786a8a"));
            obtain.writeInt(i);
            this.mRemote.transact(3, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // com.xiaomi.security.devicecredential.IOnRemoteCallFinishedListener
    public void onGetSecurityDeviceIdFinished(int i, String str) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(s.d(new byte[]{86, 14, 95, 79, 72, 94, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 80, 2, 71, 19, 89, 67, Ascii.CAN, 75, 86, 85, 65, 15, 86, 4, 81, 19, 85, 83, 4, 11, 70, 89, 86, 10, Ascii.ESC, 8, 93, 15, 66, 82, 12, 10, 70, 85, 84, 7, 89, 13, 84, 8, 94, 94, Ascii.DC2, 13, 87, 84, 91, 15, 70, Ascii.NAK, 87, 15, 85, 69, 79, 19, 2}, "5a2a07"));
            obtain.writeInt(i);
            obtain.writeString(str);
            this.mRemote.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // com.xiaomi.security.devicecredential.IOnRemoteCallFinishedListener
    public void onSignFinished(int i, byte[] bArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(s.d(new byte[]{6, 9, 14, 72, Ascii.GS, 91, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 0, 5, Ascii.SYN, Ascii.DC4, 12, 70, Ascii.CAN, 75, 86, 85, 65, 15, 6, 3, 0, Ascii.DC4, 0, 86, 4, 11, 70, 89, 86, 10, 75, 15, 12, 8, Ascii.ETB, 87, 12, 10, 70, 85, 84, 7, 9, 10, 5, 15, 11, 91, Ascii.DC2, 13, 87, 84, 91, 15, Ascii.SYN, Ascii.DC2, 6, 8, 0, SignedBytes.MAX_POWER_OF_TWO, 79, 19, 2}, "efcfe2"));
            obtain.writeInt(i);
            obtain.writeByteArray(bArr);
            this.mRemote.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
