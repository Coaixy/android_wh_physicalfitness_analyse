package com.vivo.push.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class o extends ab {
    public o(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.l lVar = (com.vivo.push.b.l) vVar;
        int e = lVar.e();
        int f = lVar.f();
        com.vivo.push.util.ad.c().a("key_dispatch_environment", e);
        com.vivo.push.util.ad.c().a("key_dispatch_area", f);
        com.vivo.push.util.t.d("OnDispatcherReceiveTask", "environment  and area=" + e + "  ; " + f);
    }
}
