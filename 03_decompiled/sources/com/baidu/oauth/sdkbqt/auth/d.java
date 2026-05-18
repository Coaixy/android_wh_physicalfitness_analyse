package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class d implements b.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.baidu.oauth.sdkbqt.callback.a f3669a;
    final /* synthetic */ c b;

    public d(c cVar, com.baidu.oauth.sdkbqt.callback.a aVar) {
        this.b = cVar;
        this.f3669a = aVar;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.b.a
    public void a(long j) {
        com.baidu.oauth.sdkbqt.result.a aVar = new com.baidu.oauth.sdkbqt.result.a();
        aVar.f3699a = new h().a(Long.valueOf(j));
        aVar.setResultCode(0);
        this.f3669a.onSuccess(aVar);
    }
}
