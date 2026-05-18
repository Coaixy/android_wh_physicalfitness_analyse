package com.baidu.oauth.sdkbqt.callback;

import com.baidu.oauth.sdkbqt.result.QrLoginStatusCheckResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class QrLoginStatusCheckCallback implements OauthCallback<QrLoginStatusCheckResult> {
    public abstract void onScanQrCodeDone(QrLoginStatusCheckResult qrLoginStatusCheckResult);
}
