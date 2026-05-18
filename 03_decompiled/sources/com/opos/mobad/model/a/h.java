package com.opos.mobad.model.a;

import com.opos.mobad.model.e.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h implements com.opos.mobad.model.e.h {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.model.b.c f8488a;

    public h(com.opos.mobad.model.b.c cVar) {
        this.f8488a = cVar;
    }

    @Override // com.opos.mobad.model.e.h
    public com.opos.mobad.model.e.g a(com.opos.mobad.b bVar, String str, String str2, com.opos.mobad.model.c.c cVar, boolean z, int i, int i2, h.a aVar) {
        return new j(bVar, str, str2, cVar, z, this.f8488a, i, i2, aVar);
    }
}
