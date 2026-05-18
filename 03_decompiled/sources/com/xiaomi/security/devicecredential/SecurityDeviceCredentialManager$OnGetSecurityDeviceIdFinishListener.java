package com.xiaomi.security.devicecredential;

import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SecurityDeviceCredentialManager$OnGetSecurityDeviceIdFinishListener extends OnRemoteCallFinishedListener {
    private String mSecurityDeviceId;

    private SecurityDeviceCredentialManager$OnGetSecurityDeviceIdFinishListener() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSecurityDeviceId() {
        waitForResult();
        checkResultCode();
        return this.mSecurityDeviceId;
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onForceReloadFinished() {
        throw new IllegalStateException(s.d(new byte[]{Ascii.DC4, Ascii.DC4, 10, 88, 84, Ascii.DC2, 2, 4, 94, 92, 85, 7, 0, 13, 68}, "cfe632"));
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onGetSecurityDeviceIdFinished(String str) {
        this.mSecurityDeviceId = str;
    }

    @Override // com.xiaomi.security.devicecredential.OnRemoteCallFinishedListener
    public void onSignFinished(byte[] bArr) {
        throw new IllegalStateException(s.d(new byte[]{69, 69, 91, 8, 80, Ascii.ETB, 2, 4, 94, 92, 85, 7, 81, 92, Ascii.NAK}, "274f77"));
    }
}
