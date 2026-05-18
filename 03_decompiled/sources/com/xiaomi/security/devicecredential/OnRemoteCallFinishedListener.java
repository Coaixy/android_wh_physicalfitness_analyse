package com.xiaomi.security.devicecredential;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class OnRemoteCallFinishedListener extends Binder implements IOnRemoteCallFinishedListener {
    private static final long REMOTE_CALL_TIMEOUT_DELAY = 300000;
    private CountDownLatch mCountDownLatch = new CountDownLatch(1);
    private int mResultCode;

    public static IOnRemoteCallFinishedListener asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        return new OnRemoteCallFinishedListenerProxy(iBinder);
    }

    private void notifyResultArrive() {
        this.mCountDownLatch.countDown();
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public void checkResultCode() {
        if (this.mResultCode == 0) {
            return;
        }
        final int i = this.mResultCode;
        throw new Exception(i) { // from class: com.xiaomi.security.devicecredential.SecurityDeviceCredentialManager$OperationFailedException
            public static final int ERROR_CODE_EMPTY_DATA = -103;
            public static final int ERROR_CODE_FORCE_RELOAD_REFUSED = -108;
            public static final int ERROR_CODE_KEY_TYPE_NOT_SUPPORTED = -102;
            public static final int ERROR_CODE_NOT_SUPPORTED = -100;
            public static final int ERROR_CODE_RELOAD_FAILURE_INTERNAL = -107;
            public static final int ERROR_CODE_RELOAD_FAILURE_NETWORK = -105;
            public static final int ERROR_CODE_RELOAD_FAILURE_NO_AVAILABLE_KEY_ON_SERVER = -106;
            public static final int ERROR_CODE_SEDC_BIND_SERVICE_NOT_SUPPORTED = -110;
            public static final int ERROR_CODE_SIGN_FAIL = -104;
            public static final int ERROR_CODE_TRUST_ZONE_SERVICE_NOT_AVALIABLE = -101;
            public static final int ERROR_CODE_UNKNOWN = -1;
            public final int errorCode;

            {
                this.errorCode = i;
            }

            @Override // java.lang.Throwable
            public String toString() {
                return s.d(new byte[]{119, 71, 80, Ascii.ETB, 86, Ascii.SYN, 8, 10, 92, 118, 86, 15, 84, 82, 81, 32, 79, 1, 4, Ascii.NAK, 70, 89, 88, 8, 67, 82, 71, Ascii.ETB, 88, 16, 34, 10, 86, 85, 10}, "875e7b") + this.errorCode + s.d(new byte[]{Ascii.FS}, "a879a9");
            }
        };
    }

    public abstract void onForceReloadFinished();

    @Override // com.xiaomi.security.devicecredential.IOnRemoteCallFinishedListener
    public final void onForceReloadFinished(int i) {
        this.mResultCode = i;
        onForceReloadFinished();
        notifyResultArrive();
    }

    @Override // com.xiaomi.security.devicecredential.IOnRemoteCallFinishedListener
    public final void onGetSecurityDeviceIdFinished(int i, String str) {
        this.mResultCode = i;
        onGetSecurityDeviceIdFinished(str);
        notifyResultArrive();
    }

    public abstract void onGetSecurityDeviceIdFinished(String str);

    @Override // com.xiaomi.security.devicecredential.IOnRemoteCallFinishedListener
    public final void onSignFinished(int i, byte[] bArr) {
        this.mResultCode = i;
        onSignFinished(bArr);
        notifyResultArrive();
    }

    public abstract void onSignFinished(byte[] bArr);

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(s.d(new byte[]{90, 88, 12, 76, 26, 91, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 92, 84, Ascii.DC4, 16, 11, 70, Ascii.CAN, 75, 86, 85, 65, 15, 90, 82, 2, 16, 7, 86, 4, 11, 70, 89, 86, 10, Ascii.ETB, 94, 14, 12, 16, 87, 12, 10, 70, 85, 84, 7, 85, 91, 7, 11, 12, 91, Ascii.DC2, 13, 87, 84, 91, 15, 74, 67, 4, 12, 7, SignedBytes.MAX_POWER_OF_TWO, 79, 19, 2}, "97abb2"));
            onGetSecurityDeviceIdFinished(parcel.readInt(), parcel.readString());
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(s.d(new byte[]{85, 93, 14, Ascii.GS, 77, 91, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 83, 81, Ascii.SYN, 65, 92, 70, Ascii.CAN, 75, 86, 85, 65, 15, 85, 87, 0, 65, 80, 86, 4, 11, 70, 89, 86, 10, Ascii.CAN, 91, 12, 93, 71, 87, 12, 10, 70, 85, 84, 7, 90, 94, 5, 90, 91, 91, Ascii.DC2, 13, 87, 84, 91, 15, 69, 70, 6, 93, 80, SignedBytes.MAX_POWER_OF_TWO, 79, 19, 2}, "62c352"));
            onSignFinished(parcel.readInt(), parcel.createByteArray());
            return true;
        }
        if (i == 3) {
            parcel.enforceInterface(s.d(new byte[]{82, 9, 95, Ascii.ETB, 74, 15, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 84, 5, 71, 75, 91, Ascii.DC2, Ascii.CAN, 75, 86, 85, 65, 15, 82, 3, 81, 75, 87, 2, 4, 11, 70, 89, 86, 10, Ascii.US, 15, 93, 87, SignedBytes.MAX_POWER_OF_TWO, 3, 12, 10, 70, 85, 84, 7, 93, 10, 84, 80, 92, 15, Ascii.DC2, 13, 87, 84, 91, 15, 66, Ascii.DC2, 87, 87, 87, Ascii.DC4, 79, 19, 2}, "1f292f"));
            onForceReloadFinished(parcel.readInt());
            return true;
        }
        if (i != 1598968902) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel2.writeString(s.d(new byte[]{1, 93, 12, Ascii.EM, SignedBytes.MAX_POWER_OF_TWO, 15, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 7, 81, Ascii.DC4, 69, 81, Ascii.DC2, Ascii.CAN, 75, 86, 85, 65, 15, 1, 87, 2, 69, 93, 2, 4, 11, 70, 89, 86, 10, 76, 91, 14, 89, 74, 3, 12, 10, 70, 85, 84, 7, 14, 94, 7, 94, 86, 15, Ascii.DC2, 13, 87, 84, 91, 15, 17, 70, 4, 89, 93, Ascii.DC4, 79, 19, 2}, "b2a78f"));
        return true;
    }

    public void waitForResult() {
        if (!this.mCountDownLatch.await(300000L, TimeUnit.MILLISECONDS)) {
            throw new RemoteException(s.d(new byte[]{17, 1, 95, 14, Ascii.SYN, 84, 2, 4, 94, 92, Ascii.ETB, Ascii.DC2, 10, 9, 87, 14, Ascii.ETB, 69, 79}, "cd2ab1"));
        }
    }
}
