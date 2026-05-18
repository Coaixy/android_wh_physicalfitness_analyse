package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class aa extends i.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3663a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(i iVar) {
        super();
        this.f3663a = iVar;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.i.a
    public String a(i.e eVar) {
        i.k kVar;
        i.k kVar2;
        String str = eVar.b().get(0);
        kVar = this.f3663a.e;
        if (kVar == null) {
            return null;
        }
        kVar2 = this.f3663a.e;
        kVar2.a(str);
        return null;
    }
}
