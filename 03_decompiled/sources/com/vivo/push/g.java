package com.vivo.push;

import com.vivo.push.restructure.request.a.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class g implements com.vivo.push.restructure.request.a.a.c {

    /* renamed from: a, reason: collision with root package name */
    public static c.a<g> f11649a = new h();
    private int b;
    private String c;

    public g(com.vivo.push.restructure.request.a.a.a aVar) {
        this.b = aVar.a();
        this.c = aVar.c();
    }

    @Override // com.vivo.push.restructure.request.a.a.c
    public final String a() {
        com.vivo.push.restructure.request.a.a.a aVar = new com.vivo.push.restructure.request.a.a.a();
        aVar.a(this.b);
        aVar.a(this.c);
        return aVar.e();
    }

    public final String b() {
        return this.c;
    }
}
