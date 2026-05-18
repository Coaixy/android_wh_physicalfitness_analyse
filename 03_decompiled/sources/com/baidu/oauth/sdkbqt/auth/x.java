package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.i;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class x extends i.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3693a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(i iVar) {
        super();
        this.f3693a = iVar;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.i.a
    public String a(i.e eVar) {
        Map map;
        String str = eVar.b().get(0);
        map = this.f3693a.d;
        return map.containsKey(str) ? "1" : "0";
    }
}
