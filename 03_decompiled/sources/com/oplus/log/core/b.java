package com.oplus.log.core;

import com.oplus.log.core.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    static boolean b = false;

    /* renamed from: a, reason: collision with root package name */
    public d f7131a;

    public final void a(c cVar) {
        this.f7131a = new d(cVar);
    }

    public final void a(e.b bVar) {
        d dVar = this.f7131a;
        if (dVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        dVar.a(bVar);
    }

    public final void a(i iVar) {
        this.f7131a.a(iVar);
    }
}
