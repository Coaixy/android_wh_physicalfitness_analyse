package com.baidu.oauth.sdkbqt.auth;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class l extends com.baidu.oauth.sdkbqt.callback.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f3681a;

    public l(k kVar) {
        this.f3681a = kVar;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(com.baidu.oauth.sdkbqt.result.a aVar) {
        String d;
        d = this.f3681a.f3680a.d(aVar.f3699a);
        this.f3681a.f3680a.loadUrl(d);
    }
}
