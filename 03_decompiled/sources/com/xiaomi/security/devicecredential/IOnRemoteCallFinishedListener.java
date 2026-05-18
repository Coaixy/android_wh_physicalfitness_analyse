package com.xiaomi.security.devicecredential;

import android.os.IInterface;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IOnRemoteCallFinishedListener extends IInterface {
    public static final String DESCRIPTOR = s.d(new byte[]{81, 92, 92, 79, 75, 93, 0, 10, 95, 89, Ascii.EM, Ascii.NAK, 87, 80, 68, 19, 90, SignedBytes.MAX_POWER_OF_TWO, Ascii.CAN, 75, 86, 85, 65, 15, 81, 86, 82, 19, 86, 80, 4, 11, 70, 89, 86, 10, Ascii.FS, 90, 94, 15, 65, 81, 12, 10, 70, 85, 84, 7, 94, 95, 87, 8, 93, 93, Ascii.DC2, 13, 87, 84, 91, 15, 65, 71, 84, 15, 86, 70, 79, 19, 2}, "231a34");
    public static final int TRANSACTION_ON_FORCE_RELOAD = 3;
    public static final int TRANSACTION_ON_GET_SECURITY_DEIVCE_ID_FINISHED = 1;
    public static final int TRANSACTION_ON_SIGN_FINISHED = 2;

    void onForceReloadFinished(int i);

    void onGetSecurityDeviceIdFinished(int i, String str);

    void onSignFinished(int i, byte[] bArr);
}
