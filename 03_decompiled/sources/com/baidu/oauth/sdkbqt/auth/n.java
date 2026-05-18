package com.baidu.oauth.sdkbqt.auth;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class n extends com.baidu.oauth.sdkbqt.callback.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f3683a;
    final /* synthetic */ String b;
    final /* synthetic */ i c;

    public n(i iVar, Map map, String str) {
        this.c = iVar;
        this.f3683a = map;
        this.b = str;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(com.baidu.oauth.sdkbqt.result.a aVar) {
        String str;
        str = i.b;
        com.baidu.oauth.sdkbqt.a.d.a(str, "generate sso_hash success, which is " + aVar.f3699a);
        this.f3683a.put("oauth_sso_hash", aVar.f3699a);
        this.c.loadUrl(this.b + i.a((Map<String, String>) this.f3683a, true));
    }
}
