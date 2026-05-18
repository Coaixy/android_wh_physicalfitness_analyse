package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.callback.QrLoginStatusCheckCallback;
import com.baidu.oauth.sdkbqt.result.QrLoginStatusCheckResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class f extends QrLoginStatusCheckCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ QrLoginStatusCheckCallback f3671a;
    final /* synthetic */ c b;

    public f(c cVar, QrLoginStatusCheckCallback qrLoginStatusCheckCallback) {
        this.b = cVar;
        this.f3671a = qrLoginStatusCheckCallback;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(QrLoginStatusCheckResult qrLoginStatusCheckResult) {
        this.f3671a.onSuccess(qrLoginStatusCheckResult);
        this.b.f3668a = null;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onFailure(QrLoginStatusCheckResult qrLoginStatusCheckResult) {
        this.f3671a.onFailure(qrLoginStatusCheckResult);
        this.b.f3668a = null;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    public void onFinish() {
        this.f3671a.onFinish();
    }

    @Override // com.baidu.oauth.sdkbqt.callback.QrLoginStatusCheckCallback
    public void onScanQrCodeDone(QrLoginStatusCheckResult qrLoginStatusCheckResult) {
        this.f3671a.onScanQrCodeDone(qrLoginStatusCheckResult);
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    public void onStart() {
        this.f3671a.onStart();
    }
}
