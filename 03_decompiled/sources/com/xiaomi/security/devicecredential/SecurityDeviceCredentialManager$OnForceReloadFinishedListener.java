package com.xiaomi.security.devicecredential;

import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SecurityDeviceCredentialManager$OnForceReloadFinishedListener extends OnRemoteCallFinishedListener {
    private SecurityDeviceCredentialManager$OnForceReloadFinishedListener() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkReloadResult() {
        waitForResult();
        checkResultCode();
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onForceReloadFinished() {
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onGetSecurityDeviceIdFinished(String str) {
        throw new IllegalStateException(s.d(new byte[]{Ascii.DC2, 67, 94, 11, 6, 69, 2, 4, 94, 92, 85, 7, 6, 90, 16}, "e11eae"));
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onSignFinished(byte[] bArr) {
        throw new IllegalStateException(s.d(new byte[]{71, Ascii.SYN, 11, 88, 5, Ascii.DC4, 2, 4, 94, 92, 85, 7, 83, 15, 69}, "0dd6b4"));
    }
}
