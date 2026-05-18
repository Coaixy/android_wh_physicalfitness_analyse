package com.vivo.push.e;

import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class i implements com.vivo.push.restructure.request.c<com.vivo.push.e.a.b> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f11646a;

    public i(h hVar) {
        this.f11646a = hVar;
    }

    @Override // com.vivo.push.restructure.request.c
    public final void a(int i) {
        if (this.f11646a.f11645a != null) {
            t.b("query err : ".concat(String.valueOf(i)));
            this.f11646a.f11645a.onError(i);
        }
    }

    @Override // com.vivo.push.restructure.request.c
    public final /* synthetic */ void a(com.vivo.push.e.a.b bVar) {
        com.vivo.push.e.a.b bVar2 = bVar;
        if (this.f11646a.f11645a != null) {
            t.b("query success");
            this.f11646a.f11645a.onSuccess(bVar2.a());
        }
    }
}
