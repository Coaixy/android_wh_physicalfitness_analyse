package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import com.baidu.oauth.sdkbqt.auth.BdSsoHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class j extends com.baidu.oauth.sdkbqt.callback.b {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebViewActivity f3713a;

    public j(WebViewActivity webViewActivity) {
        this.f3713a = webViewActivity;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(com.baidu.oauth.sdkbqt.result.b bVar) {
        Intent intent = new Intent();
        intent.putExtra(BdSsoHandler.EXTRA_OAUTH_RESULT_JSON, bVar.f3700a.toString());
        this.f3713a.f = true;
        this.f3713a.setResult(-1, intent);
        this.f3713a.finish();
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onFailure(com.baidu.oauth.sdkbqt.result.b bVar) {
        this.f3713a.setResult(0, com.baidu.oauth.sdkbqt.a.i.a(bVar.getResultCode(), bVar.getResultMsg()));
        this.f3713a.finish();
    }
}
