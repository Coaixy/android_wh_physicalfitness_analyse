package com.vivo.push.e;

import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class j implements com.vivo.push.restructure.request.c<com.vivo.push.e.a.b> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ IPushRequestCallback f11647a;
    final /* synthetic */ int b;
    final /* synthetic */ d c;

    public j(d dVar, IPushRequestCallback iPushRequestCallback, int i) {
        this.c = dVar;
        this.f11647a = iPushRequestCallback;
        this.b = i;
    }

    @Override // com.vivo.push.restructure.request.c
    public final void a(int i) {
        if (this.f11647a != null) {
            t.b(this.b + " sync err : " + i);
            this.f11647a.onError(i);
        }
    }

    @Override // com.vivo.push.restructure.request.c
    public final /* synthetic */ void a(com.vivo.push.e.a.b bVar) {
        if (this.f11647a != null) {
            t.b(this.b + " sync success");
            this.f11647a.onSuccess(0);
        }
    }
}
