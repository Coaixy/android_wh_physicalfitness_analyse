package com.xiaomi.security.devicecredential;

import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SecurityDeviceCredentialManager$OnSignFinishedListener extends OnRemoteCallFinishedListener {
    private byte[] mSignResult;

    private SecurityDeviceCredentialManager$OnSignFinishedListener() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getSignResult() {
        waitForResult();
        checkResultCode();
        return this.mSignResult;
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onForceReloadFinished() {
        throw new IllegalStateException(s.d(new byte[]{67, 74, 86, 90, 81, Ascii.EM, 2, 4, 94, 92, 85, 7, 87, 83, Ascii.CAN}, "489469"));
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onGetSecurityDeviceIdFinished(String str) {
        throw new IllegalStateException(s.d(new byte[]{Ascii.NAK, 69, 86, 15, 6, 17, 2, 4, 94, 92, 85, 7, 1, 92, Ascii.CAN}, "b79aa1"));
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onSignFinished(byte[] bArr) {
        this.mSignResult = bArr;
    }
}
