package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.http.HttpResponse;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class e extends a {
    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        com.efs.sdk.base.core.f.f fVar;
        com.efs.sdk.base.core.f.f fVar2;
        HttpResponse a2;
        if (!bVar.b.f4081a) {
            b(bVar);
            return;
        }
        com.efs.sdk.base.core.c.d a3 = com.efs.sdk.base.core.c.d.a();
        if (!bVar.b.b || com.efs.sdk.base.core.c.b.a().a(bVar.f4080a.f4079a, bVar.a())) {
            fVar = f.a.f4091a;
            fVar.c.b();
            fVar2 = f.a.f4091a;
            fVar2.c.c();
            a2 = a3.b.a(bVar, false);
        } else {
            a2 = new HttpResponse();
            a2.data = "flow_limit";
        }
        bVar.b.c = a2;
        b(bVar);
    }
}
