package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class m extends i.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3682a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(i iVar) {
        super();
        this.f3682a = iVar;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.i.a
    public String a(i.e eVar) {
        String str;
        i.c cVar;
        i.c cVar2;
        str = i.b;
        com.baidu.oauth.sdkbqt.a.d.a(str, "user has clicked Authorized login");
        cVar = this.f3682a.t;
        if (cVar == null) {
            return null;
        }
        cVar2 = this.f3682a.t;
        cVar2.f3675a.a(eVar.b().get(0));
        return null;
    }
}
