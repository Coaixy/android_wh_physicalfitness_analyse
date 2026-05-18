package com.baidu.oauth.sdkbqt.auth;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class o extends com.baidu.oauth.sdkbqt.callback.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3684a;

    public o(i iVar) {
        this.f3684a = iVar;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(com.baidu.oauth.sdkbqt.result.a aVar) {
        String d;
        i iVar = this.f3684a;
        d = iVar.d(aVar.f3699a);
        iVar.loadUrl(d);
    }
}
