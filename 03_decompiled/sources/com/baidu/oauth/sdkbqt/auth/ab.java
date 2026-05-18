package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ab extends i.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3664a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(i iVar) {
        super();
        this.f3664a = iVar;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.i.a
    public String a(i.e eVar) {
        if (this.f3664a.canGoBack()) {
            this.f3664a.goBack();
            return null;
        }
        this.f3664a.c();
        return null;
    }
}
